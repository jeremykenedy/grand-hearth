package com.jeremykenedy.grandhearth;

import java.util.Random;

public final class GrandOptions {
  public static final String[][] SCHEMA = {
    {"scene", "Scene", "gothic", "gothic", "castle", "marble", "linear", "campfire"},
    {
      "thickness",
      "Mantel thickness",
      "classic",
      "slim",
      "light",
      "classic",
      "deep",
      "grand",
      "none"
    },
    {"speed", "Burn speed", "steady", "slow", "steady", "fast"},
    {"brightness", "Lighting", "warm", "dim", "warm", "bright"},
    {"size", "Flame size", "medium", "small", "medium", "large"},
    {"color", "Flame color", "natural", "natural", "amber", "blue"},
    {"crackle", "Crackle", "off", "off", "quiet", "full"},
    {
      "interior",
      "Firebox interior",
      "charcoal",
      "charcoal",
      "herringbone",
      "brick",
      "slate",
      "steel",
      "ceramic"
    },
    {"fuel", "Fuel bed", "scene", "scene", "wood", "embers", "gas", "glass", "stones"},
    {"turbulence", "Flame turbulence", "natural", "calm", "natural", "lively"},
    {"embers", "Rising sparks", "subtle", "off", "subtle", "many"},
    {"log_style", "Wood arrangement", "stacked", "stacked", "crossed", "single"},
    {"detail", "Flame detail", "balanced", "efficient", "balanced", "high"},
    {"frame_rate", "Frame rate", "30", "24", "30", "60"},
    {"motion", "Camera drift", "gentle", "off", "gentle"},
    {
      "modern_finish",
      "Modern surround finish",
      "limestone",
      "limestone",
      "travertine",
      "concrete",
      "white",
      "oak",
      "graphite"
    },
    {"modern_shape", "Modern firebox shape", "ultrawide", "ultrawide", "cinema", "classic"}
  };
  public final int scene,
      color,
      interior,
      fuel,
      logStyle,
      detail,
      frameRate,
      modernFinish,
      modernShape;
  public final float speed, brightness, thickness, size, volume, turbulence, embers, drift;

  public GrandOptions(String[] values, Random random, boolean randomize) {
    int[] choice = new int[SCHEMA.length];
    for (int i = 0; i < choice.length; i++)
      choice[i] =
          index(
              i,
              randomize && i != 6
                  ? "random"
                  : (values != null && i < values.length ? values[i] : null),
              random);
    scene = choice[0];
    color = choice[5];
    thickness = new float[] {.64f, .82f, 1f, 1.105f, 1.21f, 0f}[choice[1]];
    speed = new float[] {.78f, 1f, 1.19f}[choice[2]];
    brightness = new float[] {.66f, 1f, 1.16f}[choice[3]];
    size = new float[] {.8f, 1f, 1.18f}[choice[4]];
    volume = new float[] {0f, .15f, .45f}[choice[6]];
    interior = choice[7];
    fuel = choice[8] == 0 ? (scene == 3 ? 3 : 0) : choice[8] - 1;
    turbulence = new float[] {.5f, 1f, 1.7f}[choice[9]];
    embers = new float[] {0f, .5f, 1f}[choice[10]];
    logStyle = choice[11];
    detail = new int[] {12, 18, 24}[choice[12]];
    frameRate = new int[] {24, 30, 60}[choice[13]];
    drift = choice[14] == 0 ? 0f : 1f;
    modernFinish = choice[15];
    modernShape = choice[16];
  }

  private static int index(int row, String value, Random random) {
    String[] spec = SCHEMA[row];
    if ("random".equals(value)) return random.nextInt(spec.length - 3);
    for (int i = 3; i < spec.length; i++) if (spec[i].equals(value)) return i - 3;
    return java.util.Arrays.asList(spec).subList(3, spec.length).indexOf(spec[2]);
  }

  public static int row(String key) {
    for (int i = 0; i < SCHEMA.length; i++) if (SCHEMA[i][0].equals(key)) return i;
    return -1;
  }

  public static boolean supported(String key, String value) {
    if ("randomize_all".equals(key)) return "true".equals(value) || "false".equals(value);
    int row = row(key);
    if (row < 0 || value == null) return false;
    if ("random".equals(value)) return true;
    for (int i = 3; i < SCHEMA[row].length; i++) if (SCHEMA[row][i].equals(value)) return true;
    return false;
  }
}
