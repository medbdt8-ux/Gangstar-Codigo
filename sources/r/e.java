package r;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentTransaction;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;
import r.a;

/* JADX INFO: loaded from: classes.dex */
public class e implements a {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f82073v = "e";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f82074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f82075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a.InterfaceC1110a f82076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ByteBuffer f82077d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f82078e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d f82079f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private short[] f82080g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte[] f82081h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte[] f82082i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private byte[] f82083j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int[] f82084k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f82085l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private c f82086m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Bitmap f82087n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f82088o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f82089p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f82090q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f82091r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f82092s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Boolean f82093t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Bitmap.Config f82094u;

    public e(@NonNull a.InterfaceC1110a interfaceC1110a, c cVar, ByteBuffer byteBuffer) {
        this(interfaceC1110a, cVar, byteBuffer, 1);
    }

    private int a(int i10, int i11, int i12) {
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        for (int i18 = i10; i18 < this.f82090q + i10; i18++) {
            byte[] bArr = this.f82083j;
            if (i18 >= bArr.length || i18 >= i11) {
                break;
            }
            int i19 = this.f82074a[bArr[i18] & 255];
            if (i19 != 0) {
                i13 += (i19 >> 24) & 255;
                i14 += (i19 >> 16) & 255;
                i15 += (i19 >> 8) & 255;
                i16 += i19 & 255;
                i17++;
            }
        }
        int i20 = i10 + i12;
        for (int i21 = i20; i21 < this.f82090q + i20; i21++) {
            byte[] bArr2 = this.f82083j;
            if (i21 >= bArr2.length || i21 >= i11) {
                break;
            }
            int i22 = this.f82074a[bArr2[i21] & 255];
            if (i22 != 0) {
                i13 += (i22 >> 24) & 255;
                i14 += (i22 >> 16) & 255;
                i15 += (i22 >> 8) & 255;
                i16 += i22 & 255;
                i17++;
            }
        }
        if (i17 == 0) {
            return 0;
        }
        return ((i13 / i17) << 24) | ((i14 / i17) << 16) | ((i15 / i17) << 8) | (i16 / i17);
    }

    private void b(b bVar) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int[] iArr = this.f82084k;
        int i15 = bVar.f82048d;
        int i16 = this.f82090q;
        int i17 = i15 / i16;
        int i18 = bVar.f82046b / i16;
        int i19 = bVar.f82047c / i16;
        int i20 = bVar.f82045a / i16;
        boolean z10 = this.f82085l == 0;
        int i21 = this.f82092s;
        int i22 = this.f82091r;
        byte[] bArr = this.f82083j;
        int[] iArr2 = this.f82074a;
        Boolean bool = this.f82093t;
        int i23 = 8;
        int i24 = 0;
        int i25 = 0;
        int i26 = 1;
        while (i25 < i17) {
            Boolean bool2 = bool;
            if (bVar.f82049e) {
                if (i24 >= i17) {
                    int i27 = i26 + 1;
                    i10 = i17;
                    if (i27 == 2) {
                        i24 = 4;
                    } else if (i27 == 3) {
                        i23 = 4;
                        i26 = i27;
                        i24 = 2;
                    } else if (i27 == 4) {
                        i26 = i27;
                        i24 = 1;
                        i23 = 2;
                    }
                    i26 = i27;
                } else {
                    i10 = i17;
                }
                i11 = i24 + i23;
            } else {
                i10 = i17;
                i11 = i24;
                i24 = i25;
            }
            int i28 = i24 + i18;
            boolean z11 = i16 == 1;
            if (i28 < i22) {
                int i29 = i28 * i21;
                int i30 = i29 + i20;
                int i31 = i30 + i19;
                int i32 = i29 + i21;
                if (i32 < i31) {
                    i31 = i32;
                }
                i12 = i11;
                int i33 = i25 * i16 * bVar.f82047c;
                if (z11) {
                    int i34 = i30;
                    while (i34 < i31) {
                        int i35 = i18;
                        int i36 = iArr2[bArr[i33] & 255];
                        if (i36 != 0) {
                            iArr[i34] = i36;
                        } else if (z10 && bool2 == null) {
                            bool2 = Boolean.TRUE;
                        }
                        i33 += i16;
                        i34++;
                        i18 = i35;
                    }
                } else {
                    i14 = i18;
                    int i37 = ((i31 - i30) * i16) + i33;
                    int i38 = i30;
                    while (true) {
                        i13 = i19;
                        if (i38 >= i31) {
                            break;
                        }
                        int iA = a(i33, i37, bVar.f82047c);
                        if (iA != 0) {
                            iArr[i38] = iA;
                        } else if (z10 && bool2 == null) {
                            bool2 = Boolean.TRUE;
                        }
                        i33 += i16;
                        i38++;
                        i19 = i13;
                    }
                    bool = bool2;
                    i25++;
                    i18 = i14;
                    i17 = i10;
                    i19 = i13;
                    i24 = i12;
                }
            } else {
                i12 = i11;
            }
            i14 = i18;
            i13 = i19;
            bool = bool2;
            i25++;
            i18 = i14;
            i17 = i10;
            i19 = i13;
            i24 = i12;
        }
        Boolean bool3 = bool;
        if (this.f82093t == null) {
            this.f82093t = Boolean.valueOf(bool3 == null ? false : bool3.booleanValue());
        }
    }

    private void c(b bVar) {
        b bVar2 = bVar;
        int[] iArr = this.f82084k;
        int i10 = bVar2.f82048d;
        int i11 = bVar2.f82046b;
        int i12 = bVar2.f82047c;
        int i13 = bVar2.f82045a;
        boolean z10 = this.f82085l == 0;
        int i14 = this.f82092s;
        byte[] bArr = this.f82083j;
        int[] iArr2 = this.f82074a;
        int i15 = 0;
        byte b10 = -1;
        while (i15 < i10) {
            int i16 = (i15 + i11) * i14;
            int i17 = i16 + i13;
            int i18 = i17 + i12;
            int i19 = i16 + i14;
            if (i19 < i18) {
                i18 = i19;
            }
            int i20 = bVar2.f82047c * i15;
            int i21 = i17;
            while (i21 < i18) {
                byte b11 = bArr[i20];
                int i22 = i10;
                int i23 = b11 & 255;
                if (i23 != b10) {
                    int i24 = iArr2[i23];
                    if (i24 != 0) {
                        iArr[i21] = i24;
                    } else {
                        b10 = b11;
                    }
                }
                i20++;
                i21++;
                i10 = i22;
            }
            i15++;
            bVar2 = bVar;
        }
        Boolean bool = this.f82093t;
        this.f82093t = Boolean.valueOf((bool != null && bool.booleanValue()) || (this.f82093t == null && z10 && b10 != -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v15, types: [short] */
    /* JADX WARN: Type inference failed for: r7v17 */
    private void d(b bVar) {
        int i10;
        int i11;
        short s10;
        e eVar = this;
        if (bVar != null) {
            eVar.f82077d.position(bVar.f82054j);
        }
        if (bVar == null) {
            c cVar = eVar.f82086m;
            i10 = cVar.f82061f;
            i11 = cVar.f82062g;
        } else {
            i10 = bVar.f82047c;
            i11 = bVar.f82048d;
        }
        int i12 = i10 * i11;
        byte[] bArr = eVar.f82083j;
        if (bArr == null || bArr.length < i12) {
            eVar.f82083j = eVar.f82076c.obtainByteArray(i12);
        }
        byte[] bArr2 = eVar.f82083j;
        if (eVar.f82080g == null) {
            eVar.f82080g = new short[4096];
        }
        short[] sArr = eVar.f82080g;
        if (eVar.f82081h == null) {
            eVar.f82081h = new byte[4096];
        }
        byte[] bArr3 = eVar.f82081h;
        if (eVar.f82082i == null) {
            eVar.f82082i = new byte[FragmentTransaction.TRANSIT_FRAGMENT_OPEN];
        }
        byte[] bArr4 = eVar.f82082i;
        int iH = h();
        int i13 = 1 << iH;
        int i14 = i13 + 1;
        int i15 = i13 + 2;
        int i16 = iH + 1;
        int i17 = (1 << i16) - 1;
        int i18 = 0;
        for (int i19 = 0; i19 < i13; i19++) {
            sArr[i19] = 0;
            bArr3[i19] = (byte) i19;
        }
        byte[] bArr5 = eVar.f82078e;
        int i20 = i16;
        int i21 = i15;
        int i22 = i17;
        int iG = 0;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        int i28 = 0;
        int i29 = -1;
        while (true) {
            if (i18 >= i12) {
                break;
            }
            if (iG == 0) {
                iG = g();
                if (iG <= 0) {
                    eVar.f82089p = 3;
                    break;
                }
                i23 = 0;
            }
            i25 += (bArr5[i23] & 255) << i24;
            i23++;
            iG--;
            int i30 = i24 + 8;
            int i31 = i21;
            int i32 = i20;
            int i33 = i29;
            int i34 = i16;
            int i35 = i27;
            while (true) {
                if (i30 < i32) {
                    i29 = i33;
                    i21 = i31;
                    i24 = i30;
                    eVar = this;
                    i27 = i35;
                    i16 = i34;
                    i20 = i32;
                    break;
                }
                int i36 = i15;
                int i37 = i25 & i22;
                i25 >>= i32;
                i30 -= i32;
                if (i37 == i13) {
                    i22 = i17;
                    i32 = i34;
                    i31 = i36;
                    i15 = i31;
                    i33 = -1;
                } else {
                    if (i37 == i14) {
                        i24 = i30;
                        i27 = i35;
                        i21 = i31;
                        i16 = i34;
                        i15 = i36;
                        i29 = i33;
                        i20 = i32;
                        eVar = this;
                        break;
                    }
                    if (i33 == -1) {
                        bArr2[i26] = bArr3[i37];
                        i26++;
                        i18++;
                        i33 = i37;
                        i35 = i33;
                        i15 = i36;
                        i30 = i30;
                    } else {
                        if (i37 >= i31) {
                            bArr4[i28] = (byte) i35;
                            i28++;
                            s10 = i33;
                        } else {
                            s10 = i37;
                        }
                        while (s10 >= i13) {
                            bArr4[i28] = bArr3[s10];
                            i28++;
                            s10 = sArr[s10];
                        }
                        i35 = bArr3[s10] & 255;
                        byte b10 = (byte) i35;
                        bArr2[i26] = b10;
                        while (true) {
                            i26++;
                            i18++;
                            if (i28 <= 0) {
                                break;
                            }
                            i28--;
                            bArr2[i26] = bArr4[i28];
                        }
                        byte[] bArr6 = bArr4;
                        if (i31 < 4096) {
                            sArr[i31] = (short) i33;
                            bArr3[i31] = b10;
                            i31++;
                            if ((i31 & i22) == 0 && i31 < 4096) {
                                i32++;
                                i22 += i31;
                            }
                        }
                        i33 = i37;
                        i15 = i36;
                        i30 = i30;
                        bArr4 = bArr6;
                    }
                }
            }
        }
        Arrays.fill(bArr2, i26, i12, (byte) 0);
    }

    private d e() {
        if (this.f82079f == null) {
            this.f82079f = new d();
        }
        return this.f82079f;
    }

    private Bitmap f() {
        Boolean bool = this.f82093t;
        Bitmap bitmapObtain = this.f82076c.obtain(this.f82092s, this.f82091r, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.f82094u);
        bitmapObtain.setHasAlpha(true);
        return bitmapObtain;
    }

    private int g() {
        int iH = h();
        if (iH <= 0) {
            return iH;
        }
        ByteBuffer byteBuffer = this.f82077d;
        byteBuffer.get(this.f82078e, 0, Math.min(iH, byteBuffer.remaining()));
        return iH;
    }

    private int h() {
        return this.f82077d.get() & 255;
    }

    private Bitmap i(b bVar, b bVar2) {
        int i10;
        int i11;
        Bitmap bitmap;
        int[] iArr = this.f82084k;
        int i12 = 0;
        if (bVar2 == null) {
            Bitmap bitmap2 = this.f82087n;
            if (bitmap2 != null) {
                this.f82076c.release(bitmap2);
            }
            this.f82087n = null;
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && bVar2.f82051g == 3 && this.f82087n == null) {
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && (i11 = bVar2.f82051g) > 0) {
            if (i11 == 2) {
                if (!bVar.f82050f) {
                    c cVar = this.f82086m;
                    int i13 = cVar.f82067l;
                    if (bVar.f82055k == null || cVar.f82065j != bVar.f82052h) {
                        i12 = i13;
                    }
                }
                int i14 = bVar2.f82048d;
                int i15 = this.f82090q;
                int i16 = i14 / i15;
                int i17 = bVar2.f82046b / i15;
                int i18 = bVar2.f82047c / i15;
                int i19 = bVar2.f82045a / i15;
                int i20 = this.f82092s;
                int i21 = (i17 * i20) + i19;
                int i22 = (i16 * i20) + i21;
                while (i21 < i22) {
                    int i23 = i21 + i18;
                    for (int i24 = i21; i24 < i23; i24++) {
                        iArr[i24] = i12;
                    }
                    i21 += this.f82092s;
                }
            } else if (i11 == 3 && (bitmap = this.f82087n) != null) {
                int i25 = this.f82092s;
                bitmap.getPixels(iArr, 0, i25, 0, 0, i25, this.f82091r);
            }
        }
        d(bVar);
        if (bVar.f82049e || this.f82090q != 1) {
            b(bVar);
        } else {
            c(bVar);
        }
        if (this.f82088o && ((i10 = bVar.f82051g) == 0 || i10 == 1)) {
            if (this.f82087n == null) {
                this.f82087n = f();
            }
            Bitmap bitmap3 = this.f82087n;
            int i26 = this.f82092s;
            bitmap3.setPixels(iArr, 0, i26, 0, 0, i26, this.f82091r);
        }
        Bitmap bitmapF = f();
        int i27 = this.f82092s;
        bitmapF.setPixels(iArr, 0, i27, 0, 0, i27, this.f82091r);
        return bitmapF;
    }

    @Override // r.a
    public void advance() {
        this.f82085l = (this.f82085l + 1) % this.f82086m.f82058c;
    }

    @Override // r.a
    public void clear() {
        this.f82086m = null;
        byte[] bArr = this.f82083j;
        if (bArr != null) {
            this.f82076c.release(bArr);
        }
        int[] iArr = this.f82084k;
        if (iArr != null) {
            this.f82076c.release(iArr);
        }
        Bitmap bitmap = this.f82087n;
        if (bitmap != null) {
            this.f82076c.release(bitmap);
        }
        this.f82087n = null;
        this.f82077d = null;
        this.f82093t = null;
        byte[] bArr2 = this.f82078e;
        if (bArr2 != null) {
            this.f82076c.release(bArr2);
        }
    }

    @Override // r.a
    public int getByteSize() {
        return this.f82077d.limit() + this.f82083j.length + (this.f82084k.length * 4);
    }

    @Override // r.a
    public int getCurrentFrameIndex() {
        return this.f82085l;
    }

    @Override // r.a
    @NonNull
    public ByteBuffer getData() {
        return this.f82077d;
    }

    @Override // r.a
    public int getDelay(int i10) {
        if (i10 >= 0) {
            c cVar = this.f82086m;
            if (i10 < cVar.f82058c) {
                return ((b) cVar.f82060e.get(i10)).f82053i;
            }
        }
        return -1;
    }

    @Override // r.a
    public int getFrameCount() {
        return this.f82086m.f82058c;
    }

    @Override // r.a
    public int getHeight() {
        return this.f82086m.f82062g;
    }

    @Override // r.a
    @Deprecated
    public int getLoopCount() {
        int i10 = this.f82086m.f82068m;
        if (i10 == -1) {
            return 1;
        }
        return i10;
    }

    @Override // r.a
    public int getNetscapeLoopCount() {
        return this.f82086m.f82068m;
    }

    @Override // r.a
    public int getNextDelay() {
        int i10;
        if (this.f82086m.f82058c <= 0 || (i10 = this.f82085l) < 0) {
            return 0;
        }
        return getDelay(i10);
    }

    @Override // r.a
    @Nullable
    public synchronized Bitmap getNextFrame() {
        try {
            if (this.f82086m.f82058c <= 0 || this.f82085l < 0) {
                String str = f82073v;
                if (Log.isLoggable(str, 3)) {
                    Log.d(str, "Unable to decode frame, frameCount=" + this.f82086m.f82058c + ", framePointer=" + this.f82085l);
                }
                this.f82089p = 1;
            }
            int i10 = this.f82089p;
            if (i10 != 1 && i10 != 2) {
                this.f82089p = 0;
                if (this.f82078e == null) {
                    this.f82078e = this.f82076c.obtainByteArray(255);
                }
                b bVar = (b) this.f82086m.f82060e.get(this.f82085l);
                int i11 = this.f82085l - 1;
                b bVar2 = i11 >= 0 ? (b) this.f82086m.f82060e.get(i11) : null;
                int[] iArr = bVar.f82055k;
                if (iArr == null) {
                    iArr = this.f82086m.f82056a;
                }
                this.f82074a = iArr;
                if (iArr == null) {
                    String str2 = f82073v;
                    if (Log.isLoggable(str2, 3)) {
                        Log.d(str2, "No valid color table found for frame #" + this.f82085l);
                    }
                    this.f82089p = 1;
                    return null;
                }
                if (bVar.f82050f) {
                    System.arraycopy(iArr, 0, this.f82075b, 0, iArr.length);
                    int[] iArr2 = this.f82075b;
                    this.f82074a = iArr2;
                    iArr2[bVar.f82052h] = 0;
                    if (bVar.f82051g == 2 && this.f82085l == 0) {
                        this.f82093t = Boolean.TRUE;
                    }
                }
                return i(bVar, bVar2);
            }
            String str3 = f82073v;
            if (Log.isLoggable(str3, 3)) {
                Log.d(str3, "Unable to decode frame, status=" + this.f82089p);
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // r.a
    public int getStatus() {
        return this.f82089p;
    }

    @Override // r.a
    public int getTotalIterationCount() {
        int i10 = this.f82086m.f82068m;
        if (i10 == -1) {
            return 1;
        }
        if (i10 == 0) {
            return 0;
        }
        return i10 + 1;
    }

    @Override // r.a
    public int getWidth() {
        return this.f82086m.f82061f;
    }

    @Override // r.a
    public int read(@Nullable InputStream inputStream, int i10) {
        if (inputStream != null) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i10 > 0 ? i10 + 4096 : 16384);
                byte[] bArr = new byte[16384];
                while (true) {
                    int i11 = inputStream.read(bArr, 0, 16384);
                    if (i11 == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i11);
                }
                byteArrayOutputStream.flush();
                read(byteArrayOutputStream.toByteArray());
            } catch (IOException e10) {
                Log.w(f82073v, "Error reading data from stream", e10);
            }
        } else {
            this.f82089p = 2;
        }
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e11) {
                Log.w(f82073v, "Error closing stream", e11);
            }
        }
        return this.f82089p;
    }

    @Override // r.a
    public void resetFrameIndex() {
        this.f82085l = -1;
    }

    @Override // r.a
    public synchronized void setData(@NonNull c cVar, @NonNull byte[] bArr) {
        setData(cVar, ByteBuffer.wrap(bArr));
    }

    @Override // r.a
    public void setDefaultBitmapConfig(@NonNull Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config == config3 || config == (config2 = Bitmap.Config.RGB_565)) {
            this.f82094u = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config3 + " or " + config2);
    }

    public e(@NonNull a.InterfaceC1110a interfaceC1110a, c cVar, ByteBuffer byteBuffer, int i10) {
        this(interfaceC1110a);
        setData(cVar, byteBuffer, i10);
    }

    @Override // r.a
    public synchronized void setData(@NonNull c cVar, @NonNull ByteBuffer byteBuffer) {
        setData(cVar, byteBuffer, 1);
    }

    public e(@NonNull a.InterfaceC1110a interfaceC1110a) {
        this.f82075b = new int[256];
        this.f82094u = Bitmap.Config.ARGB_8888;
        this.f82076c = interfaceC1110a;
        this.f82086m = new c();
    }

    @Override // r.a
    public synchronized void setData(@NonNull c cVar, @NonNull ByteBuffer byteBuffer, int i10) {
        try {
            if (i10 > 0) {
                int iHighestOneBit = Integer.highestOneBit(i10);
                this.f82089p = 0;
                this.f82086m = cVar;
                this.f82085l = -1;
                ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                this.f82077d = byteBufferAsReadOnlyBuffer;
                byteBufferAsReadOnlyBuffer.position(0);
                this.f82077d.order(ByteOrder.LITTLE_ENDIAN);
                this.f82088o = false;
                Iterator it = cVar.f82060e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (((b) it.next()).f82051g == 3) {
                        this.f82088o = true;
                        break;
                    }
                }
                this.f82090q = iHighestOneBit;
                int i11 = cVar.f82061f;
                this.f82092s = i11 / iHighestOneBit;
                int i12 = cVar.f82062g;
                this.f82091r = i12 / iHighestOneBit;
                this.f82083j = this.f82076c.obtainByteArray(i11 * i12);
                this.f82084k = this.f82076c.obtainIntArray(this.f82092s * this.f82091r);
            } else {
                throw new IllegalArgumentException("Sample size must be >=0, not: " + i10);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // r.a
    public synchronized int read(@Nullable byte[] bArr) {
        try {
            c header = e().setData(bArr).parseHeader();
            this.f82086m = header;
            if (bArr != null) {
                setData(header, bArr);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f82089p;
    }
}
