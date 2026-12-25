#extension GL_OES_EGL_image_external : require
precision highp float;
varying vec2 uv;
uniform samplerExternalOES fire;
uniform sampler2D frame;
uniform mat4 videoMatrix;
uniform vec4 opening;
uniform float time,mode,color,brightness,thickness,size;

vec3 tint(vec3 c) {
    if (color > 1.5) return vec3(c.g*.48+c.b*.4,c.g*.64+c.r*.37,c.r*1.1);
    if (color > .5) return vec3(c.r*1.1,c.g*.76+c.r*.11,c.b*.53);
    return c;
}

void main() {
    vec2 p=vec2(uv.x,1.-uv.y);
    vec4 box=opening/vec4(1672.,941.,1672.,941.);
    bool outside=mode>3.5;
    bool linear=mode>2.5 && !outside;
    vec2 k=outside?vec2(1.):vec2(thickness,linear?mix(1.,thickness,.44):thickness);
    vec2 a=box.xy*k, b=1.-(1.-box.zw)*k;
    vec2 q=(p-a)/(b-a);
    // Keep carved edges outside the firebox, including the four corners.
    vec2 plate=mix(box.xy,box.zw,clamp(q,0.,1.))+(min(p-a,0.)+max(p-b,0.))/k;
    vec3 base=texture2D(frame,plate).rgb;
    vec2 border=min(q,1.-q);
    float edge=min(border.x,border.y);
    float glow=.68+.12*sin(time*5.4)+.08*sin(time*12.6)+.1*sin(time*2.71);
    vec2 delta=p-vec2(.50,outside?.756:.71);
    float weight=outside?exp(-dot(delta*delta,vec2(52.,185.))):exp(min(0.,edge)*6.);
    vec3 result=base*(.87+weight*glow*.23)+tint(vec3(.14,.046,.009))*weight*glow;
    if (edge>=0.) {
        vec2 t=q;
        if (outside) {
            t=(t-vec2(.5,1.))/size+vec2(.5,.72);
        } else if(linear) {
            t.y=(q.y-1.)*.67/size+.89;
        } else {
            // Crop around the coals without squashing the bricks in wider openings.
            float aspect=(b.x-a.x)/(b.y-a.y);
            vec2 span=min(vec2(1.),vec2(aspect,1./aspect))/size;
            t.x=(q.x-.5)*min(1.,span.x)+.5;
            t.y=(q.y-1.)*span.y+1.;
        }
        vec2 tc=(videoMatrix*vec4(t.x,1.-max(.001,t.y),0.,1.)).xy;
        vec3 flame=texture2D(fire,tc).rgb;
        if (outside) {
            float key=smoothstep(.09,.43,flame.g+.15*flame.r);
            float fade=smoothstep(0.,.14,border.x)*smoothstep(0.,.075,border.y);
            result+=tint(flame)*key*fade;
        } else {
            if (!linear) {
                float brick=1.-smoothstep(.04,.26,flame.g);
                flame=mix(flame,flame*vec3(.64,.84,.87),.75*brick);
            }
            float bevel=smoothstep(0.,.012,edge);
            float shade=.44+.56*smoothstep(0.,.18,edge);
            vec3 lit=tint(flame)*shade*smoothstep(-.19,.12,t.y);
            result=mix(vec3(.009,.004,.002),lit,bevel);
        }
    }
    gl_FragColor=vec4(result*brightness,1.);
}
