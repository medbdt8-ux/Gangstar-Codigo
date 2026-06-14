package com.google.android.exoplayer2.util;

import android.content.Context;
import android.opengl.GLES20;
import com.google.android.exoplayer2.util.GlUtil;
import java.io.IOException;
import java.io.InputStream;
import java.nio.Buffer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class GlProgram {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f25205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Attribute[] f25206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Uniform[] f25207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f25208d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f25209e;

    private static final class Attribute {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f25210a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f25211b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f25212c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Buffer f25213d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f25214e;

        private Attribute(String str, int i10, int i11) {
            this.f25210a = str;
            this.f25211b = i10;
            this.f25212c = i11;
        }

        public static Attribute create(int i10, int i11) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i10, 35722, iArr, 0);
            int i12 = iArr[0];
            byte[] bArr = new byte[i12];
            GLES20.glGetActiveAttrib(i10, i11, i12, new int[1], 0, new int[1], 0, new int[1], 0, bArr, 0);
            String str = new String(bArr, 0, GlProgram.g(bArr));
            return new Attribute(str, i11, GlProgram.e(i10, str));
        }

        public void bind() throws GlUtil.GlException {
            Buffer buffer = (Buffer) Assertions.checkNotNull(this.f25213d, "call setBuffer before bind");
            GLES20.glBindBuffer(34962, 0);
            GLES20.glVertexAttribPointer(this.f25212c, this.f25214e, 5126, false, 0, buffer);
            GLES20.glEnableVertexAttribArray(this.f25211b);
            GlUtil.checkGlError();
        }

        public void setBuffer(float[] fArr, int i10) {
            this.f25213d = GlUtil.createBuffer(fArr);
            this.f25214e = i10;
        }
    }

    private static final class Uniform {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f25215a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f25216b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f25217c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float[] f25218d = new float[16];

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f25219e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f25220f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f25221g;

        private Uniform(String str, int i10, int i11) {
            this.f25215a = str;
            this.f25216b = i10;
            this.f25217c = i11;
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

        public void bind() throws GlUtil.GlException {
            switch (this.f25217c) {
                case 5124:
                    GLES20.glUniform1i(this.f25216b, this.f25219e);
                    return;
                case 5126:
                    GLES20.glUniform1fv(this.f25216b, 1, this.f25218d, 0);
                    GlUtil.checkGlError();
                    return;
                case 35664:
                    GLES20.glUniform2fv(this.f25216b, 1, this.f25218d, 0);
                    GlUtil.checkGlError();
                    return;
                case 35665:
                    GLES20.glUniform3fv(this.f25216b, 1, this.f25218d, 0);
                    GlUtil.checkGlError();
                    return;
                case 35675:
                    GLES20.glUniformMatrix3fv(this.f25216b, 1, false, this.f25218d, 0);
                    GlUtil.checkGlError();
                    return;
                case 35676:
                    GLES20.glUniformMatrix4fv(this.f25216b, 1, false, this.f25218d, 0);
                    GlUtil.checkGlError();
                    return;
                case 35678:
                case 35815:
                case 36198:
                    if (this.f25220f == 0) {
                        throw new IllegalStateException("No call to setSamplerTexId() before bind.");
                    }
                    GLES20.glActiveTexture(this.f25221g + 33984);
                    GlUtil.checkGlError();
                    GlUtil.bindTexture(this.f25217c == 35678 ? 3553 : 36197, this.f25220f);
                    GLES20.glUniform1i(this.f25216b, this.f25221g);
                    GlUtil.checkGlError();
                    return;
                default:
                    throw new IllegalStateException("Unexpected uniform type: " + this.f25217c);
            }
        }

        public void setFloat(float f10) {
            this.f25218d[0] = f10;
        }

        public void setFloats(float[] fArr) {
            System.arraycopy(fArr, 0, this.f25218d, 0, fArr.length);
        }

        public void setInt(int i10) {
            this.f25219e = i10;
        }

        public void setSamplerTexId(int i10, int i11) {
            this.f25220f = i10;
            this.f25221g = i11;
        }
    }

    public GlProgram(Context context, String str, String str2) throws GlUtil.GlException, IOException {
        this(loadAsset(context, str), loadAsset(context, str2));
    }

    private static void d(int i10, int i11, String str) throws GlUtil.GlException {
        int iGlCreateShader = GLES20.glCreateShader(i11);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        GlUtil.checkGlException(iArr[0] == 1, GLES20.glGetShaderInfoLog(iGlCreateShader) + ", source: " + str);
        GLES20.glAttachShader(i10, iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        GlUtil.checkGlError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int e(int i10, String str) {
        return GLES20.glGetAttribLocation(i10, str);
    }

    private int f(String str) {
        return e(this.f25205a, str);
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

    public static String loadAsset(Context context, String str) throws IOException {
        InputStream inputStreamOpen = null;
        try {
            inputStreamOpen = context.getAssets().open(str);
            return Util.fromUtf8Bytes(Util.toByteArray(inputStreamOpen));
        } finally {
            Util.closeQuietly(inputStreamOpen);
        }
    }

    public void bindAttributesAndUniforms() throws GlUtil.GlException {
        for (Attribute attribute : this.f25206b) {
            attribute.bind();
        }
        for (Uniform uniform : this.f25207c) {
            uniform.bind();
        }
    }

    public void delete() throws GlUtil.GlException {
        GLES20.glDeleteProgram(this.f25205a);
        GlUtil.checkGlError();
    }

    public int getAttributeArrayLocationAndEnable(String str) throws GlUtil.GlException {
        int iF = f(str);
        GLES20.glEnableVertexAttribArray(iF);
        GlUtil.checkGlError();
        return iF;
    }

    public int getUniformLocation(String str) {
        return h(this.f25205a, str);
    }

    public void setBufferAttribute(String str, float[] fArr, int i10) {
        ((Attribute) Assertions.checkNotNull((Attribute) this.f25208d.get(str))).setBuffer(fArr, i10);
    }

    public void setFloatUniform(String str, float f10) {
        ((Uniform) Assertions.checkNotNull((Uniform) this.f25209e.get(str))).setFloat(f10);
    }

    public void setFloatsUniform(String str, float[] fArr) {
        ((Uniform) Assertions.checkNotNull((Uniform) this.f25209e.get(str))).setFloats(fArr);
    }

    public void setIntUniform(String str, int i10) {
        ((Uniform) Assertions.checkNotNull((Uniform) this.f25209e.get(str))).setInt(i10);
    }

    public void setSamplerTexIdUniform(String str, int i10, int i11) {
        ((Uniform) Assertions.checkNotNull((Uniform) this.f25209e.get(str))).setSamplerTexId(i10, i11);
    }

    public void use() throws GlUtil.GlException {
        GLES20.glUseProgram(this.f25205a);
        GlUtil.checkGlError();
    }

    public GlProgram(String str, String str2) throws GlUtil.GlException {
        int iGlCreateProgram = GLES20.glCreateProgram();
        this.f25205a = iGlCreateProgram;
        GlUtil.checkGlError();
        d(iGlCreateProgram, 35633, str);
        d(iGlCreateProgram, 35632, str2);
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        GlUtil.checkGlException(iArr[0] == 1, "Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(iGlCreateProgram));
        GLES20.glUseProgram(iGlCreateProgram);
        this.f25208d = new HashMap();
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35721, iArr2, 0);
        this.f25206b = new Attribute[iArr2[0]];
        for (int i10 = 0; i10 < iArr2[0]; i10++) {
            Attribute attributeCreate = Attribute.create(this.f25205a, i10);
            this.f25206b[i10] = attributeCreate;
            this.f25208d.put(attributeCreate.f25210a, attributeCreate);
        }
        this.f25209e = new HashMap();
        int[] iArr3 = new int[1];
        GLES20.glGetProgramiv(this.f25205a, 35718, iArr3, 0);
        this.f25207c = new Uniform[iArr3[0]];
        for (int i11 = 0; i11 < iArr3[0]; i11++) {
            Uniform uniformCreate = Uniform.create(this.f25205a, i11);
            this.f25207c[i11] = uniformCreate;
            this.f25209e.put(uniformCreate.f25215a, uniformCreate);
        }
        GlUtil.checkGlError();
    }
}
