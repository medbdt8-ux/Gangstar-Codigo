package a3;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import androidx.core.view.ViewCompat;
import androidx.media3.exoplayer.trackselection.AdaptiveTrackSelection;
import androidx.work.WorkInfo;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.p;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import z2.b;

/* JADX INFO: loaded from: classes5.dex */
final class b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final byte[] f3242h = {0, 7, 8, 15};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final byte[] f3243i = {0, 119, -120, -1};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final byte[] f3244j = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f3245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f3246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Canvas f3247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C0000b f3248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f3249e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final h f3250f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Bitmap f3251g;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3252a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f3253b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[] f3254c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int[] f3255d;

        public a(int i10, int[] iArr, int[] iArr2, int[] iArr3) {
            this.f3252a = i10;
            this.f3253b = iArr;
            this.f3254c = iArr2;
            this.f3255d = iArr3;
        }
    }

    /* JADX INFO: renamed from: a3.b$b, reason: collision with other inner class name */
    private static final class C0000b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3256a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3257b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f3258c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f3259d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f3260e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f3261f;

        public C0000b(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f3256a = i10;
            this.f3257b = i11;
            this.f3258c = i12;
            this.f3259d = i13;
            this.f3260e = i14;
            this.f3261f = i15;
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3262a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f3263b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f3264c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f3265d;

        public c(int i10, boolean z10, byte[] bArr, byte[] bArr2) {
            this.f3262a = i10;
            this.f3263b = z10;
            this.f3264c = bArr;
            this.f3265d = bArr2;
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3267b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f3268c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final SparseArray f3269d;

        public d(int i10, int i11, int i12, SparseArray<e> sparseArray) {
            this.f3266a = i10;
            this.f3267b = i11;
            this.f3268c = i12;
            this.f3269d = sparseArray;
        }
    }

    private static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3270a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3271b;

        public e(int i10, int i11) {
            this.f3270a = i10;
            this.f3271b = i11;
        }
    }

    private static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3272a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f3273b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f3274c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f3275d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f3276e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f3277f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f3278g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f3279h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f3280i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f3281j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final SparseArray f3282k;

        public f(int i10, boolean z10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, SparseArray<g> sparseArray) {
            this.f3272a = i10;
            this.f3273b = z10;
            this.f3274c = i11;
            this.f3275d = i12;
            this.f3276e = i13;
            this.f3277f = i14;
            this.f3278g = i15;
            this.f3279h = i16;
            this.f3280i = i17;
            this.f3281j = i18;
            this.f3282k = sparseArray;
        }

        public void mergeFrom(f fVar) {
            SparseArray sparseArray = fVar.f3282k;
            for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                this.f3282k.put(sparseArray.keyAt(i10), (g) sparseArray.valueAt(i10));
            }
        }
    }

    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3283a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3284b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f3285c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f3286d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f3287e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f3288f;

        public g(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f3283a = i10;
            this.f3284b = i11;
            this.f3285c = i12;
            this.f3286d = i13;
            this.f3287e = i14;
            this.f3288f = i15;
        }
    }

    private static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3289a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3290b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final SparseArray f3291c = new SparseArray();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final SparseArray f3292d = new SparseArray();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final SparseArray f3293e = new SparseArray();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final SparseArray f3294f = new SparseArray();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final SparseArray f3295g = new SparseArray();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public C0000b f3296h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public d f3297i;

        public h(int i10, int i11) {
            this.f3289a = i10;
            this.f3290b = i11;
        }

        public void reset() {
            this.f3291c.clear();
            this.f3292d.clear();
            this.f3293e.clear();
            this.f3294f.clear();
            this.f3295g.clear();
            this.f3296h = null;
            this.f3297i = null;
        }
    }

    public b(int i10, int i11) {
        Paint paint = new Paint();
        this.f3245a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f3246b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f3247c = new Canvas();
        this.f3248d = new C0000b(AdaptiveTrackSelection.DEFAULT_MAX_HEIGHT_TO_DISCARD, 575, 0, AdaptiveTrackSelection.DEFAULT_MAX_HEIGHT_TO_DISCARD, 0, 575);
        this.f3249e = new a(0, b(), c(), d());
        this.f3250f = new h(i10, i11);
    }

    private static byte[] a(int i10, int i11, p pVar) {
        byte[] bArr = new byte[i10];
        for (int i12 = 0; i12 < i10; i12++) {
            bArr[i12] = (byte) pVar.readBits(i11);
        }
        return bArr;
    }

    private static int[] b() {
        return new int[]{0, -1, ViewCompat.MEASURED_STATE_MASK, -8421505};
    }

    private static int[] c() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i10 = 1; i10 < 16; i10++) {
            if (i10 < 8) {
                iArr[i10] = e(255, (i10 & 1) != 0 ? 255 : 0, (i10 & 2) != 0 ? 255 : 0, (i10 & 4) != 0 ? 255 : 0);
            } else {
                iArr[i10] = e(255, (i10 & 1) != 0 ? 127 : 0, (i10 & 2) != 0 ? 127 : 0, (i10 & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    private static int[] d() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i10 = 0; i10 < 256; i10++) {
            if (i10 < 8) {
                iArr[i10] = e(63, (i10 & 1) != 0 ? 255 : 0, (i10 & 2) != 0 ? 255 : 0, (i10 & 4) == 0 ? 0 : 255);
            } else {
                int i11 = i10 & Sdk.SDKError.Reason.PRIVACY_URL_ERROR_VALUE;
                if (i11 == 0) {
                    iArr[i10] = e(255, ((i10 & 1) != 0 ? 85 : 0) + ((i10 & 16) != 0 ? 170 : 0), ((i10 & 2) != 0 ? 85 : 0) + ((i10 & 32) != 0 ? 170 : 0), ((i10 & 4) == 0 ? 0 : 85) + ((i10 & 64) == 0 ? 0 : 170));
                } else if (i11 == 8) {
                    iArr[i10] = e(127, ((i10 & 1) != 0 ? 85 : 0) + ((i10 & 16) != 0 ? 170 : 0), ((i10 & 2) != 0 ? 85 : 0) + ((i10 & 32) != 0 ? 170 : 0), ((i10 & 4) == 0 ? 0 : 85) + ((i10 & 64) == 0 ? 0 : 170));
                } else if (i11 == 128) {
                    iArr[i10] = e(255, ((i10 & 1) != 0 ? 43 : 0) + 127 + ((i10 & 16) != 0 ? 85 : 0), ((i10 & 2) != 0 ? 43 : 0) + 127 + ((i10 & 32) != 0 ? 85 : 0), ((i10 & 4) == 0 ? 0 : 43) + 127 + ((i10 & 64) == 0 ? 0 : 85));
                } else if (i11 == 136) {
                    iArr[i10] = e(255, ((i10 & 1) != 0 ? 43 : 0) + ((i10 & 16) != 0 ? 85 : 0), ((i10 & 2) != 0 ? 43 : 0) + ((i10 & 32) != 0 ? 85 : 0), ((i10 & 4) == 0 ? 0 : 43) + ((i10 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    private static int e(int i10, int i11, int i12, int i13) {
        return (i10 << 24) | (i11 << 16) | (i12 << 8) | i13;
    }

    private static int f(p pVar, int[] iArr, byte[] bArr, int i10, int i11, Paint paint, Canvas canvas) {
        boolean z10;
        int i12;
        int bits;
        int bits2;
        int i13 = i10;
        boolean z11 = false;
        while (true) {
            int bits3 = pVar.readBits(2);
            if (bits3 != 0) {
                z10 = z11;
                i12 = 1;
            } else {
                if (pVar.readBit()) {
                    bits = pVar.readBits(3) + 3;
                    bits2 = pVar.readBits(2);
                } else {
                    if (pVar.readBit()) {
                        z10 = z11;
                        i12 = 1;
                    } else {
                        int bits4 = pVar.readBits(2);
                        if (bits4 == 0) {
                            z10 = true;
                        } else if (bits4 == 1) {
                            z10 = z11;
                            i12 = 2;
                        } else if (bits4 == 2) {
                            bits = pVar.readBits(4) + 12;
                            bits2 = pVar.readBits(2);
                        } else if (bits4 != 3) {
                            z10 = z11;
                        } else {
                            bits = pVar.readBits(8) + 29;
                            bits2 = pVar.readBits(2);
                        }
                        bits3 = 0;
                        i12 = 0;
                    }
                    bits3 = 0;
                }
                z10 = z11;
                i12 = bits;
                bits3 = bits2;
            }
            if (i12 != 0 && paint != null) {
                if (bArr != null) {
                    bits3 = bArr[bits3];
                }
                paint.setColor(iArr[bits3]);
                canvas.drawRect(i13, i11, i13 + i12, i11 + 1, paint);
            }
            i13 += i12;
            if (z10) {
                return i13;
            }
            z11 = z10;
        }
    }

    private static int g(p pVar, int[] iArr, byte[] bArr, int i10, int i11, Paint paint, Canvas canvas) {
        boolean z10;
        int i12;
        int bits;
        int bits2;
        int i13 = i10;
        boolean z11 = false;
        while (true) {
            int bits3 = pVar.readBits(4);
            if (bits3 != 0) {
                z10 = z11;
                i12 = 1;
            } else if (pVar.readBit()) {
                if (pVar.readBit()) {
                    int bits4 = pVar.readBits(2);
                    if (bits4 == 0) {
                        z10 = z11;
                        i12 = 1;
                    } else if (bits4 == 1) {
                        z10 = z11;
                        i12 = 2;
                    } else if (bits4 == 2) {
                        bits = pVar.readBits(4) + 9;
                        bits2 = pVar.readBits(4);
                    } else if (bits4 != 3) {
                        z10 = z11;
                        bits3 = 0;
                        i12 = 0;
                    } else {
                        bits = pVar.readBits(8) + 25;
                        bits2 = pVar.readBits(4);
                    }
                    bits3 = 0;
                } else {
                    bits = pVar.readBits(2) + 4;
                    bits2 = pVar.readBits(4);
                }
                z10 = z11;
                i12 = bits;
                bits3 = bits2;
            } else {
                int bits5 = pVar.readBits(3);
                if (bits5 != 0) {
                    z10 = z11;
                    i12 = bits5 + 2;
                    bits3 = 0;
                } else {
                    z10 = true;
                    bits3 = 0;
                    i12 = 0;
                }
            }
            if (i12 != 0 && paint != null) {
                if (bArr != null) {
                    bits3 = bArr[bits3];
                }
                paint.setColor(iArr[bits3]);
                canvas.drawRect(i13, i11, i13 + i12, i11 + 1, paint);
            }
            i13 += i12;
            if (z10) {
                return i13;
            }
            z11 = z10;
        }
    }

    private static int h(p pVar, int[] iArr, byte[] bArr, int i10, int i11, Paint paint, Canvas canvas) {
        boolean z10;
        int bits;
        int i12 = i10;
        boolean z11 = false;
        while (true) {
            int bits2 = pVar.readBits(8);
            if (bits2 != 0) {
                z10 = z11;
                bits = 1;
            } else if (pVar.readBit()) {
                z10 = z11;
                bits = pVar.readBits(7);
                bits2 = pVar.readBits(8);
            } else {
                int bits3 = pVar.readBits(7);
                if (bits3 != 0) {
                    z10 = z11;
                    bits = bits3;
                    bits2 = 0;
                } else {
                    z10 = true;
                    bits2 = 0;
                    bits = 0;
                }
            }
            if (bits != 0 && paint != null) {
                if (bArr != null) {
                    bits2 = bArr[bits2];
                }
                paint.setColor(iArr[bits2]);
                canvas.drawRect(i12, i11, i12 + bits, i11 + 1, paint);
            }
            i12 += bits;
            if (z10) {
                return i12;
            }
            z11 = z10;
        }
    }

    private static void i(byte[] bArr, int[] iArr, int i10, int i11, int i12, Paint paint, Canvas canvas) {
        byte[] bArr2;
        byte[] bArr3;
        p pVar = new p(bArr);
        int iF = i11;
        int i13 = i12;
        byte[] bArrA = null;
        byte[] bArrA2 = null;
        byte[] bArrA3 = null;
        while (pVar.bitsLeft() != 0) {
            int bits = pVar.readBits(8);
            if (bits != 240) {
                switch (bits) {
                    case 16:
                        if (i10 == 3) {
                            bArr3 = bArrA == null ? f3243i : bArrA;
                        } else if (i10 != 2) {
                            bArr2 = null;
                            iF = f(pVar, iArr, bArr2, iF, i13, paint, canvas);
                            pVar.byteAlign();
                        } else {
                            bArr3 = bArrA3 == null ? f3242h : bArrA3;
                        }
                        bArr2 = bArr3;
                        iF = f(pVar, iArr, bArr2, iF, i13, paint, canvas);
                        pVar.byteAlign();
                        break;
                    case 17:
                        iF = g(pVar, iArr, i10 == 3 ? bArrA2 == null ? f3244j : bArrA2 : null, iF, i13, paint, canvas);
                        pVar.byteAlign();
                        break;
                    case 18:
                        iF = h(pVar, iArr, null, iF, i13, paint, canvas);
                        break;
                    default:
                        switch (bits) {
                            case 32:
                                bArrA3 = a(4, 4, pVar);
                                break;
                            case 33:
                                bArrA = a(4, 8, pVar);
                                break;
                            case 34:
                                bArrA2 = a(16, 8, pVar);
                                break;
                        }
                        break;
                }
            } else {
                i13 += 2;
                iF = i11;
            }
        }
    }

    private static void j(c cVar, a aVar, int i10, int i11, int i12, Paint paint, Canvas canvas) {
        int[] iArr = i10 == 3 ? aVar.f3255d : i10 == 2 ? aVar.f3254c : aVar.f3253b;
        i(cVar.f3264c, iArr, i10, i11, i12, paint, canvas);
        i(cVar.f3265d, iArr, i10, i11, i12 + 1, paint, canvas);
    }

    private static a k(p pVar, int i10) {
        int bits;
        int i11;
        int bits2;
        int bits3;
        int bits4;
        int i12 = 8;
        int bits5 = pVar.readBits(8);
        pVar.skipBits(8);
        int i13 = 2;
        int i14 = i10 - 2;
        int[] iArrB = b();
        int[] iArrC = c();
        int[] iArrD = d();
        while (i14 > 0) {
            int bits6 = pVar.readBits(i12);
            int bits7 = pVar.readBits(i12);
            int[] iArr = (bits7 & 128) != 0 ? iArrB : (bits7 & 64) != 0 ? iArrC : iArrD;
            if ((bits7 & 1) != 0) {
                bits3 = pVar.readBits(i12);
                bits4 = pVar.readBits(i12);
                bits = pVar.readBits(i12);
                bits2 = pVar.readBits(i12);
                i11 = i14 - 6;
            } else {
                int bits8 = pVar.readBits(6) << i13;
                int bits9 = pVar.readBits(4) << 4;
                bits = pVar.readBits(4) << 4;
                i11 = i14 - 4;
                bits2 = pVar.readBits(i13) << 6;
                bits3 = bits8;
                bits4 = bits9;
            }
            if (bits3 == 0) {
                bits2 = 255;
                bits4 = 0;
                bits = 0;
            }
            double d10 = bits3;
            double d11 = bits4 + WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT;
            double d12 = bits + WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT;
            iArr[bits6] = e((byte) (255 - (bits2 & 255)), Util.constrainValue((int) (d10 + (1.402d * d11)), 0, 255), Util.constrainValue((int) ((d10 - (0.34414d * d12)) - (d11 * 0.71414d)), 0, 255), Util.constrainValue((int) (d10 + (d12 * 1.772d)), 0, 255));
            i14 = i11;
            bits5 = bits5;
            i12 = 8;
            i13 = 2;
        }
        return new a(bits5, iArrB, iArrC, iArrD);
    }

    private static C0000b l(p pVar) {
        int i10;
        int i11;
        int i12;
        int bits;
        pVar.skipBits(4);
        boolean bit = pVar.readBit();
        pVar.skipBits(3);
        int bits2 = pVar.readBits(16);
        int bits3 = pVar.readBits(16);
        if (bit) {
            int bits4 = pVar.readBits(16);
            int bits5 = pVar.readBits(16);
            int bits6 = pVar.readBits(16);
            bits = pVar.readBits(16);
            i12 = bits5;
            i11 = bits6;
            i10 = bits4;
        } else {
            i10 = 0;
            i11 = 0;
            i12 = bits2;
            bits = bits3;
        }
        return new C0000b(bits2, bits3, i10, i12, i11, bits);
    }

    private static c m(p pVar) {
        byte[] bArr;
        int bits = pVar.readBits(16);
        pVar.skipBits(4);
        int bits2 = pVar.readBits(2);
        boolean bit = pVar.readBit();
        pVar.skipBits(1);
        byte[] bArr2 = Util.f25292f;
        if (bits2 != 1) {
            if (bits2 == 0) {
                int bits3 = pVar.readBits(16);
                int bits4 = pVar.readBits(16);
                if (bits3 > 0) {
                    bArr2 = new byte[bits3];
                    pVar.readBytes(bArr2, 0, bits3);
                }
                if (bits4 > 0) {
                    bArr = new byte[bits4];
                    pVar.readBytes(bArr, 0, bits4);
                }
            }
            return new c(bits, bit, bArr2, bArr);
        }
        pVar.skipBits(pVar.readBits(8) * 16);
        bArr = bArr2;
        return new c(bits, bit, bArr2, bArr);
    }

    private static d n(p pVar, int i10) {
        int bits = pVar.readBits(8);
        int bits2 = pVar.readBits(4);
        int bits3 = pVar.readBits(2);
        pVar.skipBits(2);
        int i11 = i10 - 2;
        SparseArray sparseArray = new SparseArray();
        while (i11 > 0) {
            int bits4 = pVar.readBits(8);
            pVar.skipBits(8);
            i11 -= 6;
            sparseArray.put(bits4, new e(pVar.readBits(16), pVar.readBits(16)));
        }
        return new d(bits, bits2, bits3, sparseArray);
    }

    private static f o(p pVar, int i10) {
        int i11;
        int bits;
        int bits2;
        int bits3 = pVar.readBits(8);
        pVar.skipBits(4);
        boolean bit = pVar.readBit();
        pVar.skipBits(3);
        int i12 = 16;
        int bits4 = pVar.readBits(16);
        int bits5 = pVar.readBits(16);
        int bits6 = pVar.readBits(3);
        int bits7 = pVar.readBits(3);
        int i13 = 2;
        pVar.skipBits(2);
        int bits8 = pVar.readBits(8);
        int bits9 = pVar.readBits(8);
        int bits10 = pVar.readBits(4);
        int bits11 = pVar.readBits(2);
        pVar.skipBits(2);
        int i14 = i10 - 10;
        SparseArray sparseArray = new SparseArray();
        while (i14 > 0) {
            int bits12 = pVar.readBits(i12);
            int bits13 = pVar.readBits(i13);
            int bits14 = pVar.readBits(i13);
            int bits15 = pVar.readBits(12);
            int i15 = bits11;
            pVar.skipBits(4);
            int bits16 = pVar.readBits(12);
            int i16 = i14 - 6;
            if (bits13 != 1) {
                i11 = 2;
                if (bits13 != 2) {
                    bits2 = 0;
                    bits = 0;
                    i14 = i16;
                }
                sparseArray.put(bits12, new g(bits13, bits14, bits15, bits16, bits2, bits));
                i13 = i11;
                bits11 = i15;
                i12 = 16;
            } else {
                i11 = 2;
            }
            i14 -= 8;
            bits2 = pVar.readBits(8);
            bits = pVar.readBits(8);
            sparseArray.put(bits12, new g(bits13, bits14, bits15, bits16, bits2, bits));
            i13 = i11;
            bits11 = i15;
            i12 = 16;
        }
        return new f(bits3, bit, bits4, bits5, bits6, bits7, bits8, bits9, bits10, bits11, sparseArray);
    }

    private static void p(p pVar, h hVar) {
        f fVar;
        int bits = pVar.readBits(8);
        int bits2 = pVar.readBits(16);
        int bits3 = pVar.readBits(16);
        int bytePosition = pVar.getBytePosition() + bits3;
        if (bits3 * 8 > pVar.bitsLeft()) {
            Log.w("DvbParser", "Data field length exceeds limit");
            pVar.skipBits(pVar.bitsLeft());
            return;
        }
        switch (bits) {
            case 16:
                if (bits2 == hVar.f3289a) {
                    d dVar = hVar.f3297i;
                    d dVarN = n(pVar, bits3);
                    if (dVarN.f3268c != 0) {
                        hVar.f3297i = dVarN;
                        hVar.f3291c.clear();
                        hVar.f3292d.clear();
                        hVar.f3293e.clear();
                    } else if (dVar != null && dVar.f3267b != dVarN.f3267b) {
                        hVar.f3297i = dVarN;
                    }
                }
                break;
            case 17:
                d dVar2 = hVar.f3297i;
                if (bits2 == hVar.f3289a && dVar2 != null) {
                    f fVarO = o(pVar, bits3);
                    if (dVar2.f3268c == 0 && (fVar = (f) hVar.f3291c.get(fVarO.f3272a)) != null) {
                        fVarO.mergeFrom(fVar);
                    }
                    hVar.f3291c.put(fVarO.f3272a, fVarO);
                }
                break;
            case 18:
                if (bits2 == hVar.f3289a) {
                    a aVarK = k(pVar, bits3);
                    hVar.f3292d.put(aVarK.f3252a, aVarK);
                } else if (bits2 == hVar.f3290b) {
                    a aVarK2 = k(pVar, bits3);
                    hVar.f3294f.put(aVarK2.f3252a, aVarK2);
                }
                break;
            case 19:
                if (bits2 == hVar.f3289a) {
                    c cVarM = m(pVar);
                    hVar.f3293e.put(cVarM.f3262a, cVarM);
                } else if (bits2 == hVar.f3290b) {
                    c cVarM2 = m(pVar);
                    hVar.f3295g.put(cVarM2.f3262a, cVarM2);
                }
                break;
            case 20:
                if (bits2 == hVar.f3289a) {
                    hVar.f3296h = l(pVar);
                }
                break;
        }
        pVar.skipBytes(bytePosition - pVar.getBytePosition());
    }

    public List<z2.b> decode(byte[] bArr, int i10) {
        int i11;
        SparseArray sparseArray;
        p pVar = new p(bArr, i10);
        while (pVar.bitsLeft() >= 48 && pVar.readBits(8) == 15) {
            p(pVar, this.f3250f);
        }
        h hVar = this.f3250f;
        d dVar = hVar.f3297i;
        if (dVar == null) {
            return Collections.emptyList();
        }
        C0000b c0000b = hVar.f3296h;
        if (c0000b == null) {
            c0000b = this.f3248d;
        }
        Bitmap bitmap = this.f3251g;
        if (bitmap == null || c0000b.f3256a + 1 != bitmap.getWidth() || c0000b.f3257b + 1 != this.f3251g.getHeight()) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(c0000b.f3256a + 1, c0000b.f3257b + 1, Bitmap.Config.ARGB_8888);
            this.f3251g = bitmapCreateBitmap;
            this.f3247c.setBitmap(bitmapCreateBitmap);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray sparseArray2 = dVar.f3269d;
        for (int i12 = 0; i12 < sparseArray2.size(); i12++) {
            this.f3247c.save();
            e eVar = (e) sparseArray2.valueAt(i12);
            f fVar = (f) this.f3250f.f3291c.get(sparseArray2.keyAt(i12));
            int i13 = eVar.f3270a + c0000b.f3258c;
            int i14 = eVar.f3271b + c0000b.f3260e;
            this.f3247c.clipRect(i13, i14, Math.min(fVar.f3274c + i13, c0000b.f3259d), Math.min(fVar.f3275d + i14, c0000b.f3261f));
            a aVar = (a) this.f3250f.f3292d.get(fVar.f3278g);
            if (aVar == null && (aVar = (a) this.f3250f.f3294f.get(fVar.f3278g)) == null) {
                aVar = this.f3249e;
            }
            SparseArray sparseArray3 = fVar.f3282k;
            int i15 = 0;
            while (i15 < sparseArray3.size()) {
                int iKeyAt = sparseArray3.keyAt(i15);
                g gVar = (g) sparseArray3.valueAt(i15);
                c cVar = (c) this.f3250f.f3293e.get(iKeyAt);
                c cVar2 = cVar == null ? (c) this.f3250f.f3295g.get(iKeyAt) : cVar;
                if (cVar2 != null) {
                    i11 = i15;
                    sparseArray = sparseArray3;
                    j(cVar2, aVar, fVar.f3277f, gVar.f3285c + i13, i14 + gVar.f3286d, cVar2.f3263b ? null : this.f3245a, this.f3247c);
                } else {
                    i11 = i15;
                    sparseArray = sparseArray3;
                }
                i15 = i11 + 1;
                sparseArray3 = sparseArray;
            }
            if (fVar.f3273b) {
                int i16 = fVar.f3277f;
                this.f3246b.setColor(i16 == 3 ? aVar.f3255d[fVar.f3279h] : i16 == 2 ? aVar.f3254c[fVar.f3280i] : aVar.f3253b[fVar.f3281j]);
                this.f3247c.drawRect(i13, i14, fVar.f3274c + i13, fVar.f3275d + i14, this.f3246b);
            }
            arrayList.add(new b.C1140b().setBitmap(Bitmap.createBitmap(this.f3251g, i13, i14, fVar.f3274c, fVar.f3275d)).setPosition(i13 / c0000b.f3256a).setPositionAnchor(0).setLine(i14 / c0000b.f3257b, 0).setLineAnchor(0).setSize(fVar.f3274c / c0000b.f3256a).setBitmapHeight(fVar.f3275d / c0000b.f3257b).build());
            this.f3247c.drawColor(0, PorterDuff.Mode.CLEAR);
            this.f3247c.restore();
        }
        return Collections.unmodifiableList(arrayList);
    }

    public void reset() {
        this.f3250f.reset();
    }
}
