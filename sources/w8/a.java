package w8;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import androidx.core.view.ViewCompat;
import androidx.media3.exoplayer.trackselection.AdaptiveTrackSelection;
import androidx.work.WorkInfo;
import com.google.common.collect.ImmutableList;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.media3.common.text.Cue;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.u;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.extractor.text.SubtitleParser;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements SubtitleParser {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final byte[] f83105h = {0, 7, 8, 15};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final byte[] f83106i = {0, 119, -120, -1};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final byte[] f83107j = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f83108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f83109b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Canvas f83110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f83111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C1128a f83112e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final h f83113f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Bitmap f83114g;

    /* JADX INFO: renamed from: w8.a$a, reason: collision with other inner class name */
    private static final class C1128a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f83115a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f83116b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[] f83117c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int[] f83118d;

        public C1128a(int i10, int[] iArr, int[] iArr2, int[] iArr3) {
            this.f83115a = i10;
            this.f83116b = iArr;
            this.f83117c = iArr2;
            this.f83118d = iArr3;
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f83119a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f83120b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f83121c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f83122d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f83123e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f83124f;

        public b(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f83119a = i10;
            this.f83120b = i11;
            this.f83121c = i12;
            this.f83122d = i13;
            this.f83123e = i14;
            this.f83124f = i15;
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f83125a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f83126b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f83127c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f83128d;

        public c(int i10, boolean z10, byte[] bArr, byte[] bArr2) {
            this.f83125a = i10;
            this.f83126b = z10;
            this.f83127c = bArr;
            this.f83128d = bArr2;
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f83129a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f83130b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f83131c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final SparseArray f83132d;

        public d(int i10, int i11, int i12, SparseArray<e> sparseArray) {
            this.f83129a = i10;
            this.f83130b = i11;
            this.f83131c = i12;
            this.f83132d = sparseArray;
        }
    }

    private static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f83133a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f83134b;

        public e(int i10, int i11) {
            this.f83133a = i10;
            this.f83134b = i11;
        }
    }

    private static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f83135a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f83136b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f83137c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f83138d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f83139e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f83140f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f83141g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f83142h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f83143i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f83144j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final SparseArray f83145k;

        public f(int i10, boolean z10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, SparseArray<g> sparseArray) {
            this.f83135a = i10;
            this.f83136b = z10;
            this.f83137c = i11;
            this.f83138d = i12;
            this.f83139e = i13;
            this.f83140f = i14;
            this.f83141g = i15;
            this.f83142h = i16;
            this.f83143i = i17;
            this.f83144j = i18;
            this.f83145k = sparseArray;
        }

        public void mergeFrom(f fVar) {
            SparseArray sparseArray = fVar.f83145k;
            for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                this.f83145k.put(sparseArray.keyAt(i10), (g) sparseArray.valueAt(i10));
            }
        }
    }

    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f83146a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f83147b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f83148c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f83149d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f83150e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f83151f;

        public g(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f83146a = i10;
            this.f83147b = i11;
            this.f83148c = i12;
            this.f83149d = i13;
            this.f83150e = i14;
            this.f83151f = i15;
        }
    }

    private static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f83152a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f83153b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final SparseArray f83154c = new SparseArray();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final SparseArray f83155d = new SparseArray();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final SparseArray f83156e = new SparseArray();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final SparseArray f83157f = new SparseArray();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final SparseArray f83158g = new SparseArray();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public b f83159h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public d f83160i;

        public h(int i10, int i11) {
            this.f83152a = i10;
            this.f83153b = i11;
        }

        public void reset() {
            this.f83154c.clear();
            this.f83155d.clear();
            this.f83156e.clear();
            this.f83157f.clear();
            this.f83158g.clear();
            this.f83159h = null;
            this.f83160i = null;
        }
    }

    public a(List<byte[]> list) {
        v vVar = new v(list.get(0));
        int unsignedShort = vVar.readUnsignedShort();
        int unsignedShort2 = vVar.readUnsignedShort();
        Paint paint = new Paint();
        this.f83108a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f83109b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f83110c = new Canvas();
        this.f83111d = new b(AdaptiveTrackSelection.DEFAULT_MAX_HEIGHT_TO_DISCARD, 575, 0, AdaptiveTrackSelection.DEFAULT_MAX_HEIGHT_TO_DISCARD, 0, 575);
        this.f83112e = new C1128a(0, b(), c(), d());
        this.f83113f = new h(unsignedShort, unsignedShort2);
    }

    private static byte[] a(int i10, int i11, u uVar) {
        byte[] bArr = new byte[i10];
        for (int i12 = 0; i12 < i10; i12++) {
            bArr[i12] = (byte) uVar.readBits(i11);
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

    private static int f(u uVar, int[] iArr, byte[] bArr, int i10, int i11, Paint paint, Canvas canvas) {
        boolean z10;
        int i12;
        int bits;
        int bits2;
        int i13 = i10;
        boolean z11 = false;
        while (true) {
            int bits3 = uVar.readBits(2);
            if (bits3 != 0) {
                z10 = z11;
                i12 = 1;
            } else {
                if (uVar.readBit()) {
                    bits = uVar.readBits(3) + 3;
                    bits2 = uVar.readBits(2);
                } else {
                    if (uVar.readBit()) {
                        z10 = z11;
                        i12 = 1;
                    } else {
                        int bits4 = uVar.readBits(2);
                        if (bits4 == 0) {
                            z10 = true;
                        } else if (bits4 == 1) {
                            z10 = z11;
                            i12 = 2;
                        } else if (bits4 == 2) {
                            bits = uVar.readBits(4) + 12;
                            bits2 = uVar.readBits(2);
                        } else if (bits4 != 3) {
                            z10 = z11;
                        } else {
                            bits = uVar.readBits(8) + 29;
                            bits2 = uVar.readBits(2);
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

    private static int g(u uVar, int[] iArr, byte[] bArr, int i10, int i11, Paint paint, Canvas canvas) {
        boolean z10;
        int i12;
        int bits;
        int bits2;
        int i13 = i10;
        boolean z11 = false;
        while (true) {
            int bits3 = uVar.readBits(4);
            if (bits3 != 0) {
                z10 = z11;
                i12 = 1;
            } else if (uVar.readBit()) {
                if (uVar.readBit()) {
                    int bits4 = uVar.readBits(2);
                    if (bits4 == 0) {
                        z10 = z11;
                        i12 = 1;
                    } else if (bits4 == 1) {
                        z10 = z11;
                        i12 = 2;
                    } else if (bits4 == 2) {
                        bits = uVar.readBits(4) + 9;
                        bits2 = uVar.readBits(4);
                    } else if (bits4 != 3) {
                        z10 = z11;
                        bits3 = 0;
                        i12 = 0;
                    } else {
                        bits = uVar.readBits(8) + 25;
                        bits2 = uVar.readBits(4);
                    }
                    bits3 = 0;
                } else {
                    bits = uVar.readBits(2) + 4;
                    bits2 = uVar.readBits(4);
                }
                z10 = z11;
                i12 = bits;
                bits3 = bits2;
            } else {
                int bits5 = uVar.readBits(3);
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

    private static int h(u uVar, int[] iArr, byte[] bArr, int i10, int i11, Paint paint, Canvas canvas) {
        boolean z10;
        int bits;
        int i12 = i10;
        boolean z11 = false;
        while (true) {
            int bits2 = uVar.readBits(8);
            if (bits2 != 0) {
                z10 = z11;
                bits = 1;
            } else if (uVar.readBit()) {
                z10 = z11;
                bits = uVar.readBits(7);
                bits2 = uVar.readBits(8);
            } else {
                int bits3 = uVar.readBits(7);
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
        u uVar = new u(bArr);
        int iF = i11;
        int i13 = i12;
        byte[] bArrA = null;
        byte[] bArrA2 = null;
        byte[] bArrA3 = null;
        while (uVar.bitsLeft() != 0) {
            int bits = uVar.readBits(8);
            if (bits != 240) {
                switch (bits) {
                    case 16:
                        if (i10 == 3) {
                            bArr3 = bArrA == null ? f83106i : bArrA;
                        } else if (i10 != 2) {
                            bArr2 = null;
                            iF = f(uVar, iArr, bArr2, iF, i13, paint, canvas);
                            uVar.byteAlign();
                        } else {
                            bArr3 = bArrA3 == null ? f83105h : bArrA3;
                        }
                        bArr2 = bArr3;
                        iF = f(uVar, iArr, bArr2, iF, i13, paint, canvas);
                        uVar.byteAlign();
                        break;
                    case 17:
                        iF = g(uVar, iArr, i10 == 3 ? bArrA2 == null ? f83107j : bArrA2 : null, iF, i13, paint, canvas);
                        uVar.byteAlign();
                        break;
                    case 18:
                        iF = h(uVar, iArr, null, iF, i13, paint, canvas);
                        break;
                    default:
                        switch (bits) {
                            case 32:
                                bArrA3 = a(4, 4, uVar);
                                break;
                            case 33:
                                bArrA = a(4, 8, uVar);
                                break;
                            case 34:
                                bArrA2 = a(16, 8, uVar);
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

    private static void j(c cVar, C1128a c1128a, int i10, int i11, int i12, Paint paint, Canvas canvas) {
        int[] iArr = i10 == 3 ? c1128a.f83118d : i10 == 2 ? c1128a.f83117c : c1128a.f83116b;
        i(cVar.f83127c, iArr, i10, i11, i12, paint, canvas);
        i(cVar.f83128d, iArr, i10, i11, i12 + 1, paint, canvas);
    }

    private v8.d k(u uVar) {
        int i10;
        SparseArray sparseArray;
        while (uVar.bitsLeft() >= 48 && uVar.readBits(8) == 15) {
            q(uVar, this.f83113f);
        }
        h hVar = this.f83113f;
        d dVar = hVar.f83160i;
        if (dVar == null) {
            return new v8.d(ImmutableList.of(), -9223372036854775807L, -9223372036854775807L);
        }
        b bVar = hVar.f83159h;
        if (bVar == null) {
            bVar = this.f83111d;
        }
        Bitmap bitmap = this.f83114g;
        if (bitmap == null || bVar.f83119a + 1 != bitmap.getWidth() || bVar.f83120b + 1 != this.f83114g.getHeight()) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bVar.f83119a + 1, bVar.f83120b + 1, Bitmap.Config.ARGB_8888);
            this.f83114g = bitmapCreateBitmap;
            this.f83110c.setBitmap(bitmapCreateBitmap);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray sparseArray2 = dVar.f83132d;
        for (int i11 = 0; i11 < sparseArray2.size(); i11++) {
            this.f83110c.save();
            e eVar = (e) sparseArray2.valueAt(i11);
            f fVar = (f) this.f83113f.f83154c.get(sparseArray2.keyAt(i11));
            int i12 = eVar.f83133a + bVar.f83121c;
            int i13 = eVar.f83134b + bVar.f83123e;
            this.f83110c.clipRect(i12, i13, Math.min(fVar.f83137c + i12, bVar.f83122d), Math.min(fVar.f83138d + i13, bVar.f83124f));
            C1128a c1128a = (C1128a) this.f83113f.f83155d.get(fVar.f83141g);
            if (c1128a == null && (c1128a = (C1128a) this.f83113f.f83157f.get(fVar.f83141g)) == null) {
                c1128a = this.f83112e;
            }
            SparseArray sparseArray3 = fVar.f83145k;
            int i14 = 0;
            while (i14 < sparseArray3.size()) {
                int iKeyAt = sparseArray3.keyAt(i14);
                g gVar = (g) sparseArray3.valueAt(i14);
                c cVar = (c) this.f83113f.f83156e.get(iKeyAt);
                c cVar2 = cVar == null ? (c) this.f83113f.f83158g.get(iKeyAt) : cVar;
                if (cVar2 != null) {
                    i10 = i14;
                    sparseArray = sparseArray3;
                    j(cVar2, c1128a, fVar.f83140f, gVar.f83148c + i12, i13 + gVar.f83149d, cVar2.f83126b ? null : this.f83108a, this.f83110c);
                } else {
                    i10 = i14;
                    sparseArray = sparseArray3;
                }
                i14 = i10 + 1;
                sparseArray3 = sparseArray;
            }
            if (fVar.f83136b) {
                int i15 = fVar.f83140f;
                this.f83109b.setColor(i15 == 3 ? c1128a.f83118d[fVar.f83142h] : i15 == 2 ? c1128a.f83117c[fVar.f83143i] : c1128a.f83116b[fVar.f83144j]);
                this.f83110c.drawRect(i12, i13, fVar.f83137c + i12, fVar.f83138d + i13, this.f83109b);
            }
            arrayList.add(new Cue.b().setBitmap(Bitmap.createBitmap(this.f83114g, i12, i13, fVar.f83137c, fVar.f83138d)).setPosition(i12 / bVar.f83119a).setPositionAnchor(0).setLine(i13 / bVar.f83120b, 0).setLineAnchor(0).setSize(fVar.f83137c / bVar.f83119a).setBitmapHeight(fVar.f83138d / bVar.f83120b).build());
            this.f83110c.drawColor(0, PorterDuff.Mode.CLEAR);
            this.f83110c.restore();
        }
        return new v8.d(arrayList, -9223372036854775807L, -9223372036854775807L);
    }

    private static C1128a l(u uVar, int i10) {
        int bits;
        int i11;
        int bits2;
        int bits3;
        int bits4;
        int i12 = 8;
        int bits5 = uVar.readBits(8);
        uVar.skipBits(8);
        int i13 = 2;
        int i14 = i10 - 2;
        int[] iArrB = b();
        int[] iArrC = c();
        int[] iArrD = d();
        while (i14 > 0) {
            int bits6 = uVar.readBits(i12);
            int bits7 = uVar.readBits(i12);
            int[] iArr = (bits7 & 128) != 0 ? iArrB : (bits7 & 64) != 0 ? iArrC : iArrD;
            if ((bits7 & 1) != 0) {
                bits3 = uVar.readBits(i12);
                bits4 = uVar.readBits(i12);
                bits = uVar.readBits(i12);
                bits2 = uVar.readBits(i12);
                i11 = i14 - 6;
            } else {
                int bits8 = uVar.readBits(6) << i13;
                int bits9 = uVar.readBits(4) << 4;
                bits = uVar.readBits(4) << 4;
                i11 = i14 - 4;
                bits2 = uVar.readBits(i13) << 6;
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
        return new C1128a(bits5, iArrB, iArrC, iArrD);
    }

    private static b m(u uVar) {
        int i10;
        int i11;
        int i12;
        int bits;
        uVar.skipBits(4);
        boolean bit = uVar.readBit();
        uVar.skipBits(3);
        int bits2 = uVar.readBits(16);
        int bits3 = uVar.readBits(16);
        if (bit) {
            int bits4 = uVar.readBits(16);
            int bits5 = uVar.readBits(16);
            int bits6 = uVar.readBits(16);
            bits = uVar.readBits(16);
            i12 = bits5;
            i11 = bits6;
            i10 = bits4;
        } else {
            i10 = 0;
            i11 = 0;
            i12 = bits2;
            bits = bits3;
        }
        return new b(bits2, bits3, i10, i12, i11, bits);
    }

    private static c n(u uVar) {
        byte[] bArr;
        int bits = uVar.readBits(16);
        uVar.skipBits(4);
        int bits2 = uVar.readBits(2);
        boolean bit = uVar.readBit();
        uVar.skipBits(1);
        byte[] bArr2 = Util.f58031f;
        if (bits2 != 1) {
            if (bits2 == 0) {
                int bits3 = uVar.readBits(16);
                int bits4 = uVar.readBits(16);
                if (bits3 > 0) {
                    bArr2 = new byte[bits3];
                    uVar.readBytes(bArr2, 0, bits3);
                }
                if (bits4 > 0) {
                    bArr = new byte[bits4];
                    uVar.readBytes(bArr, 0, bits4);
                }
            }
            return new c(bits, bit, bArr2, bArr);
        }
        uVar.skipBits(uVar.readBits(8) * 16);
        bArr = bArr2;
        return new c(bits, bit, bArr2, bArr);
    }

    private static d o(u uVar, int i10) {
        int bits = uVar.readBits(8);
        int bits2 = uVar.readBits(4);
        int bits3 = uVar.readBits(2);
        uVar.skipBits(2);
        int i11 = i10 - 2;
        SparseArray sparseArray = new SparseArray();
        while (i11 > 0) {
            int bits4 = uVar.readBits(8);
            uVar.skipBits(8);
            i11 -= 6;
            sparseArray.put(bits4, new e(uVar.readBits(16), uVar.readBits(16)));
        }
        return new d(bits, bits2, bits3, sparseArray);
    }

    private static f p(u uVar, int i10) {
        int i11;
        int bits;
        int bits2;
        int bits3 = uVar.readBits(8);
        uVar.skipBits(4);
        boolean bit = uVar.readBit();
        uVar.skipBits(3);
        int i12 = 16;
        int bits4 = uVar.readBits(16);
        int bits5 = uVar.readBits(16);
        int bits6 = uVar.readBits(3);
        int bits7 = uVar.readBits(3);
        int i13 = 2;
        uVar.skipBits(2);
        int bits8 = uVar.readBits(8);
        int bits9 = uVar.readBits(8);
        int bits10 = uVar.readBits(4);
        int bits11 = uVar.readBits(2);
        uVar.skipBits(2);
        int i14 = i10 - 10;
        SparseArray sparseArray = new SparseArray();
        while (i14 > 0) {
            int bits12 = uVar.readBits(i12);
            int bits13 = uVar.readBits(i13);
            int bits14 = uVar.readBits(i13);
            int bits15 = uVar.readBits(12);
            int i15 = bits11;
            uVar.skipBits(4);
            int bits16 = uVar.readBits(12);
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
            bits2 = uVar.readBits(8);
            bits = uVar.readBits(8);
            sparseArray.put(bits12, new g(bits13, bits14, bits15, bits16, bits2, bits));
            i13 = i11;
            bits11 = i15;
            i12 = 16;
        }
        return new f(bits3, bit, bits4, bits5, bits6, bits7, bits8, bits9, bits10, bits11, sparseArray);
    }

    private static void q(u uVar, h hVar) {
        f fVar;
        int bits = uVar.readBits(8);
        int bits2 = uVar.readBits(16);
        int bits3 = uVar.readBits(16);
        int bytePosition = uVar.getBytePosition() + bits3;
        if (bits3 * 8 > uVar.bitsLeft()) {
            Log.w("DvbParser", "Data field length exceeds limit");
            uVar.skipBits(uVar.bitsLeft());
            return;
        }
        switch (bits) {
            case 16:
                if (bits2 == hVar.f83152a) {
                    d dVar = hVar.f83160i;
                    d dVarO = o(uVar, bits3);
                    if (dVarO.f83131c != 0) {
                        hVar.f83160i = dVarO;
                        hVar.f83154c.clear();
                        hVar.f83155d.clear();
                        hVar.f83156e.clear();
                    } else if (dVar != null && dVar.f83130b != dVarO.f83130b) {
                        hVar.f83160i = dVarO;
                    }
                }
                break;
            case 17:
                d dVar2 = hVar.f83160i;
                if (bits2 == hVar.f83152a && dVar2 != null) {
                    f fVarP = p(uVar, bits3);
                    if (dVar2.f83131c == 0 && (fVar = (f) hVar.f83154c.get(fVarP.f83135a)) != null) {
                        fVarP.mergeFrom(fVar);
                    }
                    hVar.f83154c.put(fVarP.f83135a, fVarP);
                }
                break;
            case 18:
                if (bits2 == hVar.f83152a) {
                    C1128a c1128aL = l(uVar, bits3);
                    hVar.f83155d.put(c1128aL.f83115a, c1128aL);
                } else if (bits2 == hVar.f83153b) {
                    C1128a c1128aL2 = l(uVar, bits3);
                    hVar.f83157f.put(c1128aL2.f83115a, c1128aL2);
                }
                break;
            case 19:
                if (bits2 == hVar.f83152a) {
                    c cVarN = n(uVar);
                    hVar.f83156e.put(cVarN.f83125a, cVarN);
                } else if (bits2 == hVar.f83153b) {
                    c cVarN2 = n(uVar);
                    hVar.f83158g.put(cVarN2.f83125a, cVarN2);
                }
                break;
            case 20:
                if (bits2 == hVar.f83152a) {
                    hVar.f83159h = m(uVar);
                }
                break;
        }
        uVar.skipBytes(bytePosition - uVar.getBytePosition());
    }

    @Override // io.bidmachine.media3.extractor.text.SubtitleParser
    public int getCueReplacementBehavior() {
        return 2;
    }

    @Override // io.bidmachine.media3.extractor.text.SubtitleParser
    public /* bridge */ /* synthetic */ void parse(byte[] bArr, SubtitleParser.OutputOptions outputOptions, io.bidmachine.media3.common.util.h hVar) {
        super.parse(bArr, outputOptions, hVar);
    }

    @Override // io.bidmachine.media3.extractor.text.SubtitleParser
    public /* bridge */ /* synthetic */ v8.h parseToLegacySubtitle(byte[] bArr, int i10, int i11) {
        return super.parseToLegacySubtitle(bArr, i10, i11);
    }

    @Override // io.bidmachine.media3.extractor.text.SubtitleParser
    public void reset() {
        this.f83113f.reset();
    }

    @Override // io.bidmachine.media3.extractor.text.SubtitleParser
    public void parse(byte[] bArr, int i10, int i11, SubtitleParser.OutputOptions outputOptions, io.bidmachine.media3.common.util.h hVar) {
        u uVar = new u(bArr, i11 + i10);
        uVar.setPosition(i10);
        hVar.accept(k(uVar));
    }
}
