package com.jeremykenedy.grandhearth;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaPlayer;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.GLUtils;
import android.preference.PreferenceManager;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.HashMap;
import java.util.Random;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

public final class GrandSceneView extends GLSurfaceView implements GLSurfaceView.Renderer {
  private final GrandOptions options;
  private static final float[][] OPENINGS = {
    {301, 303, 1371, 884},
    {300, 416, 1371, 862},
    {320, 307, 1349, 852},
    {148, 414, 1528, 655},
    {535, 347, 1137, 721}
  };
  private final FloatBuffer vertices =
      ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
  private final HashMap<String, Integer> uniforms = new HashMap<>();
  private int position;
  private volatile boolean active;

  private final Runnable tick =
      new Runnable() {
        @Override
        public void run() {
          if (!active) return;
          requestRender();
          postDelayed(this, 1000 / options.frameRate);
        }
      };
  private MediaPlayer sound;
  private boolean soundStarted;
  private int program, noise, frame;
  private int width, height;
  private long started;

  public GrandSceneView(Context context) {
    super(context);
    SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(context);
    String[] values = new String[GrandOptions.SCHEMA.length];
    for (int i = 0; i < values.length; i++)
      values[i] = prefs.getString(GrandOptions.SCHEMA[i][0], GrandOptions.SCHEMA[i][2]);
    options = new GrandOptions(values, new Random(), prefs.getBoolean("randomize_all", false));
    vertices.put(new float[] {-1, -1, 1, -1, -1, 1, 1, 1}).position(0);
    setEGLContextClientVersion(2);
    setRenderer(this);
    setRenderMode(RENDERMODE_WHEN_DIRTY);
  }

  public void start() {
    if (active) return;
    active = true;
    onResume();
    post(tick);
  }

  public void stop() {
    if (!active) return;
    active = false;
    removeCallbacks(tick);
    queueEvent(
        new Runnable() {
          @Override
          public void run() {
            dispose();
          }
        });
    onPause();
  }

  public void release() {
    stop();
  }

  private void dispose() {
    soundStarted = false;
    if (sound != null) {
      sound.release();
      sound = null;
    }
  }

  private String readShader() {
    try (java.io.InputStream input = getContext().getAssets().open("hearth.frag")) {
      java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
      byte[] bytes = new byte[4096];
      int count;
      while ((count = input.read(bytes)) != -1) out.write(bytes, 0, count);
      return out.toString("UTF-8");
    } catch (java.io.IOException e) {
      throw new IllegalStateException(e);
    }
  }

  private int shader(int type, String source) {
    int shader = GLES20.glCreateShader(type);
    GLES20.glShaderSource(shader, source);
    GLES20.glCompileShader(shader);
    int[] ok = new int[1];
    GLES20.glGetShaderiv(shader, GLES20.GL_COMPILE_STATUS, ok, 0);
    if (ok[0] == 0) throw new IllegalStateException(GLES20.glGetShaderInfoLog(shader));
    return shader;
  }

  @Override
  public void onSurfaceCreated(GL10 gl, EGLConfig config) {
    dispose();
    int vertex =
        shader(
            GLES20.GL_VERTEX_SHADER,
            "attribute vec2 position; varying vec2 uv; void"
                + " main(){uv=position*.5+.5;gl_Position=vec4(position,0.,1.);}");
    int fragment = shader(GLES20.GL_FRAGMENT_SHADER, readShader());
    program = GLES20.glCreateProgram();
    GLES20.glAttachShader(program, vertex);
    GLES20.glAttachShader(program, fragment);
    GLES20.glLinkProgram(program);
    int[] ok = new int[1];
    GLES20.glGetProgramiv(program, GLES20.GL_LINK_STATUS, ok, 0);
    if (ok[0] == 0) throw new IllegalStateException(GLES20.glGetProgramInfoLog(program));
    uniforms.clear();
    for (String name :
        new String[] {
          "frame",
          "noiseMap",
          "resolution",
          "time",
          "opening",
          "mode",
          "color",
          "brightness",
          "thickness",
          "size",
          "interior",
          "fuel",
          "turbulence",
          "embers",
          "logStyle",
          "detail",
          "modernFinish",
          "modernShape",
          "drift"
        }) {
      uniforms.put(name, GLES20.glGetUniformLocation(program, name));
    }
    position = GLES20.glGetAttribLocation(program, "position");
    GLES20.glDeleteShader(vertex);
    GLES20.glDeleteShader(fragment);
    int[] textures = new int[1];
    GLES20.glGenTextures(1, textures, 0);
    noise = textures[0];
    loadTexture(noise, "flame-noise.png", true);
    GLES20.glGenTextures(1, textures, 0);
    frame = textures[0];
    loadTexture(frame, GrandOptions.SCHEMA[0][options.scene + 3] + ".png", false);
    started = System.nanoTime();
    if (options.volume > 0f) {
      sound = MediaPlayer.create(getContext(), R.raw.crackle);
      sound.setLooping(true);
      float volume = options.volume;
      sound.setVolume(volume, volume);
    }
  }

  private void loadTexture(int textureId, String filename, boolean repeat) {
    try (java.io.InputStream stream = getContext().getAssets().open(filename)) {
      Bitmap bitmap = BitmapFactory.decodeStream(stream);
      GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, textureId);
      GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MIN_FILTER, GLES20.GL_LINEAR);
      GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MAG_FILTER, GLES20.GL_LINEAR);
      GLES20.glTexParameteri(
          GLES20.GL_TEXTURE_2D,
          GLES20.GL_TEXTURE_WRAP_S,
          repeat ? GLES20.GL_REPEAT : GLES20.GL_CLAMP_TO_EDGE);
      GLES20.glTexParameteri(
          GLES20.GL_TEXTURE_2D,
          GLES20.GL_TEXTURE_WRAP_T,
          repeat ? GLES20.GL_REPEAT : GLES20.GL_CLAMP_TO_EDGE);
      GLUtils.texImage2D(GLES20.GL_TEXTURE_2D, 0, bitmap, 0);
      bitmap.recycle();
    } catch (java.io.IOException error) {
      throw new IllegalStateException("The bundled material could not load", error);
    }
  }

  @Override
  public void onSurfaceChanged(GL10 gl, int w, int h) {

    width = w;
    height = h;
    GLES20.glViewport(0, 0, w, h);
  }

  private void uniform(String name, float value) {
    GLES20.glUniform1f(uniforms.get(name), value);
  }

  @Override
  public void onDrawFrame(GL10 gl) {
    GLES20.glClearColor(0, 0, 0, 1);
    GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT);
    if (!active) return;
    if (sound != null && !soundStarted) {
      sound.start();
      soundStarted = true;
    }
    GLES20.glUseProgram(program);
    GLES20.glActiveTexture(GLES20.GL_TEXTURE1);
    GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, frame);
    GLES20.glUniform1i(uniforms.get("frame"), 1);
    GLES20.glActiveTexture(GLES20.GL_TEXTURE0);
    GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, noise);
    GLES20.glUniform1i(uniforms.get("noiseMap"), 0);
    GLES20.glUniform2f(uniforms.get("resolution"), width, height);
    GLES20.glUniform4fv(uniforms.get("opening"), 1, OPENINGS[options.scene], 0);
    uniform("time", (System.nanoTime() - started) * 1e-9f * options.speed);
    uniform("mode", options.scene);
    uniform("color", options.color);
    uniform("brightness", options.brightness);
    uniform("thickness", options.thickness);
    uniform("size", options.size);
    uniform("interior", options.interior);
    uniform("fuel", options.fuel);
    uniform("turbulence", options.turbulence);
    uniform("embers", options.embers);
    uniform("logStyle", options.logStyle);
    uniform("detail", options.detail);
    uniform("drift", options.drift);
    uniform("modernFinish", options.modernFinish);
    uniform("modernShape", options.modernShape);
    GLES20.glEnableVertexAttribArray(position);
    GLES20.glVertexAttribPointer(position, 2, GLES20.GL_FLOAT, false, 0, vertices);
    GLES20.glDrawArrays(GLES20.GL_TRIANGLE_STRIP, 0, 4);
  }
}
