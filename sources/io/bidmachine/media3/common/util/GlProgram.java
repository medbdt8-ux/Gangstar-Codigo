package io.bidmachine.media3.common.util;

import android.content.Context;
import android.opengl.GLES20;
import io.bidmachine.media3.common.util.GlUtil;
import java.io.IOException;
import java.nio.Buffer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public final class GlProgram {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f57983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Attribute[] f57984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Uniform[] f57985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f57986d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f57987e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f57988f;

    private static final class Attribute {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f57989a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f57990b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Buffer f57991c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f57992d;

        private Attribute(String str, int i10) {
            this.f57989a = str;
            this.f57990b = i10;
        }

        public static Attribute create(int i10, int i11) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i10, 35722, iArr, 0);
            int i12 = iArr[0];
            byte[] bArr = new byte[i12];
            GLES20.glGetActiveAttrib(i10, i11, i12, new int[1], 0, new int[1], 0, new int[1], 0, bArr, 0);
            String str = new String(bArr, 0, GlProgram.g(bArr));
            return new Attribute(str, GlProgram.e(i10, str));
        }

        public void bind() throws GlUtil.GlException {
            Buffer buffer = (Buffer) Assertions.checkNotNull(this.f57991c, "call setBuffer before bind");
            GLES20.glBindBuffer(34962, 0);
            GLES20.glVertexAttribPointer(this.f57990b, this.f57992d, 5126, false, 0, buffer);
            GLES20.glEnableVertexAttribArray(this.f57990b);
            GlUtil.checkGlError();
        }

        public void setBuffer(float[] fArr, int i10) {
            this.f57991c = GlUtil.createBuffer(fArr);
            this.f57992d = i10;
        }
    }

    private static final class Uniform {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f57993a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f57994b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f57995c;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f57998f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f57999g;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float[] f57996d = new float[16];

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f57997e = new int[4];

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f58000h = 9729;

        private Uniform(String str, int i10, int i11) {
            this.f57993a = str;
            this.f57994b = i10;
            this.f57995c = i11;
        }

        public static Uniform create(int i10, int i11) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i10, 35719, iArr, 0);
            int[] iArr2 = new int[1];
            int i12 = iArr[0];
            byte[] bArr = new byte[i12];
            GLES20.glGetActiveUniform(i10, i11, i12, new int[1], 0, new int[1], 0, iArr2, 0, bArr, 0);
            String str = new String(bArr, 0, GlProgram.g(bArr));
            return new Uniform(str, GlProgram.h(i10, str), iArr2[0]);
        }

        public void bind(boolean z10) throws GlUtil.GlException {
            int i10 = this.f57995c;
            if (i10 == 5124) {
                GLES20.glUniform1iv(this.f57994b, 1, this.f57997e, 0);
                GlUtil.checkGlError();
                return;
            }
            if (i10 == 5126) {
                GLES20.glUniform1fv(this.f57994b, 1, this.f57996d, 0);
                GlUtil.checkGlError();
                return;
            }
            if (i10 == 35678 || i10 == 35815 || i10 == 36198) {
                if (this.f57998f == 0) {
                    throw new IllegalStateException("No call to setSamplerTexId() before bind.");
                }
                GLES20.glActiveTexture(this.f57999g + 33984);
                GlUtil.checkGlError();
                int i11 = this.f57995c;
                GlUtil.bindTexture(i11 == 35678 ? 3553 : 36197, this.f57998f, (i11 == 35678 || !z10) ? 9729 : 9728);
                if (this.f57995c == 35678) {
                    if (this.f58000h == 9987) {
                        GLES20.glGenerateMipmap(3553);
                        GlUtil.checkGlError();
                    }
                    GLES20.glTexParameteri(3553, 10241, this.f58000h);
                    GlUtil.checkGlError();
                }
                GLES20.glUniform1i(this.f57994b, this.f57999g);
                GlUtil.checkGlError();
                return;
            }
            switch (i10) {
                case 35664:
                    GLES20.glUniform2fv(this.f57994b, 1, this.f57996d, 0);
                    GlUtil.checkGlError();
                    return;
                case 35665:
                    GLES20.glUniform3fv(this.f57994b, 1, this.f57996d, 0);
                    GlUtil.checkGlError();
                    return;
                case 35666:
                    GLES20.glUniform4fv(this.f57994b, 1, this.f57996d, 0);
                    GlUtil.checkGlError();
                    return;
                case 35667:
                    GLES20.glUniform2iv(this.f57994b, 1, this.f57997e, 0);
                    GlUtil.checkGlError();
                    return;
                case 35668:
                    GLES20.glUniform3iv(this.f57994b, 1, this.f57997e, 0);
                    GlUtil.checkGlError();
                    return;
                case 35669:
                    GLES20.glUniform4iv(this.f57994b, 1, this.f57997e, 0);
                    GlUtil.checkGlError();
                    return;
                default:
                    switch (i10) {
                        case 35675:
                            GLES20.glUniformMatrix3fv(this.f57994b, 1, false, this.f57996d, 0);
                            GlUtil.checkGlError();
                            return;
                        case 35676:
                            GLES20.glUniformMatrix4fv(this.f57994b, 1, false, this.f57996d, 0);
                            GlUtil.checkGlError();
                            return;
                        default:
                            throw new IllegalStateException("Unexpected uniform type: " + this.f57995c);
                    }
            }
        }

        public void setFloat(float f10) {
            this.f57996d[0] = f10;
        }

        public void setFloats(float[] fArr) {
            System.arraycopy(fArr, 0, this.f57996d, 0, fArr.length);
        }

        public void setInt(int i10) {
            this.f57997e[0] = i10;
        }

        public void setInts(int[] iArr) {
            System.arraycopy(iArr, 0, this.f57997e, 0, iArr.length);
        }

        public void setSamplerTexId(int i10, int i11) {
            this.f57998f = i10;
            this.f57999g = i11;
        }

        public void setTexMinFilter(int i10) {
            this.f58000h = i10;
        }
    }

    public GlProgram(Context context, String str, String str2) throws GlUtil.GlException, IOException {
        this(Util.loadAsset(context, str), Util.loadAsset(context, str2));
    }

    private static void d(int i10, int i11, String str) throws GlUtil.GlException {
        int iGlCreateShader = GLES20.glCreateShader(i11);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        GlUtil.checkGlException(iArr[0] == 1, GLES20.glGetShaderInfoLog(iGlCreateShader) + ", source: \n" + str);
        GLES20.glAttachShader(i10, iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        GlUtil.checkGlError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int e(int i10, String str) {
        return GLES20.glGetAttribLocation(i10, str);
    }

    private int f(String str) {
        return e(this.f57983a, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int g(byte[] bArr) {
        for (int i10 = 0; i10 < bArr.length; i10++) {
            if (bArr[i10] == 0) {
                return i10;
            }
        }
        return bArr.length;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int h(int i10, String str) {
        return GLES20.glGetUniformLocation(i10, str);
    }

    public void bindAttributesAndUniforms() throws GlUtil.GlException {
        for (Attribute attribute : this.f57984b) {
            attribute.bind();
        }
        for (Uniform uniform : this.f57985c) {
            uniform.bind(this.f57988f);
        }
    }

    public void delete() throws GlUtil.GlException {
        GLES20.glDeleteProgram(this.f57983a);
        GlUtil.checkGlError();
    }

    public int getAttributeArrayLocationAndEnable(String str) throws GlUtil.GlException {
        int iF = f(str);
        GLES20.glEnableVertexAttribArray(iF);
        GlUtil.checkGlError();
        return iF;
    }

    public int getUniformLocation(String str) {
        return h(this.f57983a, str);
    }

    public void setBufferAttribute(String str, float[] fArr, int i10) {
        ((Attribute) Assertions.checkNotNull((Attribute) this.f57986d.get(str))).setBuffer(fArr, i10);
    }

    public void setExternalTexturesRequireNearestSampling(boolean z10) {
        this.f57988f = z10;
    }

    public void setFloatUniform(String str, float f10) {
        ((Uniform) Assertions.checkNotNull((Uniform) this.f57987e.get(str))).setFloat(f10);
    }

    public void setFloatsUniform(String str, float[] fArr) {
        ((Uniform) Assertions.checkNotNull((Uniform) this.f57987e.get(str))).setFloats(fArr);
    }

    public void setFloatsUniformIfPresent(String str, float[] fArr) {
        Uniform uniform = (Uniform) this.f57987e.get(str);
        if (uniform == null) {
            return;
        }
        uniform.setFloats(fArr);
    }

    public void setIntUniform(String str, int i10) {
        ((Uniform) Assertions.checkNotNull((Uniform) this.f57987e.get(str))).setInt(i10);
    }

    public void setIntsUniform(String str, int[] iArr) {
        ((Uniform) Assertions.checkNotNull((Uniform) this.f57987e.get(str))).setInts(iArr);
    }

    public void setSamplerTexIdUniform(String str, int i10, int i11) {
        ((Uniform) Assertions.checkNotNull((Uniform) this.f57987e.get(str))).setSamplerTexId(i10, i11);
    }

    public void use() throws GlUtil.GlException {
        GLES20.glUseProgram(this.f57983a);
        GlUtil.checkGlError();
    }

    public void setSamplerTexIdUniform(String str, int i10, int i11, int i12) {
        Uniform uniform = (Uniform) Assertions.checkNotNull((Uniform) this.f57987e.get(str));
        uniform.setSamplerTexId(i10, i11);
        uniform.setTexMinFilter(i12);
    }

    public GlProgram(String str, String str2) throws GlUtil.GlException {
        int iGlCreateProgram = GLES20.glCreateProgram();
        this.f57983a = iGlCreateProgram;
        GlUtil.checkGlError();
        d(iGlCreateProgram, 35633, str);
        d(iGlCreateProgram, 35632, str2);
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        GlUtil.checkGlException(iArr[0] == 1, "Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(iGlCreateProgram));
        GLES20.glUseProgram(iGlCreateProgram);
        this.f57986d = new HashMap();
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35721, iArr2, 0);
        this.f57984b = new Attribute[iArr2[0]];
        for (int i10 = 0; i10 < iArr2[0]; i10++) {
            Attribute attributeCreate = Attribute.create(this.f57983a, i10);
            this.f57984b[i10] = attributeCreate;
            this.f57986d.put(attributeCreate.f57989a, attributeCreate);
        }
        this.f57987e = new HashMap();
        int[] iArr3 = new int[1];
        GLES20.glGetProgramiv(this.f57983a, 35718, iArr3, 0);
        this.f57985c = new Uniform[iArr3[0]];
        for (int i11 = 0; i11 < iArr3[0]; i11++) {
            Uniform uniformCreate = Uniform.create(this.f57983a, i11);
            this.f57985c[i11] = uniformCreate;
            this.f57987e.put(uniformCreate.f57993a, uniformCreate);
        }
        GlUtil.checkGlError();
    }
}
