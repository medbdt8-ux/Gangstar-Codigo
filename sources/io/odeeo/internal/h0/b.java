package io.odeeo.internal.h0;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.media3.exoplayer.trackselection.AdaptiveTrackSelection;
import androidx.work.WorkInfo;
import com.vungle.ads.internal.protos.Sdk;
import io.odeeo.internal.f0.a;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.s0.p;
import io.odeeo.internal.s0.w;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f72316h = {0, 7, 8, 15};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final byte[] f72317i = {0, 119, -120, -1};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final byte[] f72318j = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f72319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f72320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Canvas f72321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0969b f72322d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f72323e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f72324f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Bitmap f72325g;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f72326a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f72327b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[] f72328c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int[] f72329d;

        public a(int i10, int[] iArr, int[] iArr2, int[] iArr3) {
            this.f72326a = i10;
            this.f72327b = iArr;
            this.f72328c = iArr2;
            this.f72329d = iArr3;
        }
    }

    /* JADX INFO: renamed from: io.odeeo.internal.h0.b$b, reason: collision with other inner class name */
    public static final class C0969b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f72330a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f72331b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f72332c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f72333d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f72334e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f72335f;

        public C0969b(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f72330a = i10;
            this.f72331b = i11;
            this.f72332c = i12;
            this.f72333d = i13;
            this.f72334e = i14;
            this.f72335f = i15;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f72336a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f72337b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f72338c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f72339d;

        public c(int i10, boolean z10, byte[] bArr, byte[] bArr2) {
            this.f72336a = i10;
            this.f72337b = z10;
            this.f72338c = bArr;
            this.f72339d = bArr2;
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f72340a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f72341b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f72342c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final SparseArray<e> f72343d;

        public d(int i10, int i11, int i12, SparseArray<e> sparseArray) {
            this.f72340a = i10;
            this.f72341b = i11;
            this.f72342c = i12;
            this.f72343d = sparseArray;
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f72344a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f72345b;

        public e(int i10, int i11) {
            this.f72344a = i10;
            this.f72345b = i11;
        }
    }

    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f72346a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f72347b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f72348c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f72349d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f72350e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f72351f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f72352g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f72353h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f72354i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f72355j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final SparseArray<g> f72356k;

        public f(int i10, boolean z10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, SparseArray<g> sparseArray) {
            this.f72346a = i10;
            this.f72347b = z10;
            this.f72348c = i11;
            this.f72349d = i12;
            this.f72350e = i13;
            this.f72351f = i14;
            this.f72352g = i15;
            this.f72353h = i16;
            this.f72354i = i17;
            this.f72355j = i18;
            this.f72356k = sparseArray;
        }

        public void mergeFrom(f fVar) {
            SparseArray<g> sparseArray = fVar.f72356k;
            for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                this.f72356k.put(sparseArray.keyAt(i10), sparseArray.valueAt(i10));
            }
        }
    }

    public static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f72357a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f72358b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f72359c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f72360d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f72361e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f72362f;

        public g(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f72357a = i10;
            this.f72358b = i11;
            this.f72359c = i12;
            this.f72360d = i13;
            this.f72361e = i14;
            this.f72362f = i15;
        }
    }

    public static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f72363a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f72364b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final SparseArray<f> f72365c = new SparseArray<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final SparseArray<a> f72366d = new SparseArray<>();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final SparseArray<c> f72367e = new SparseArray<>();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final SparseArray<a> f72368f = new SparseArray<>();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final SparseArray<c> f72369g = new SparseArray<>();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @Nullable
        public C0969b f72370h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @Nullable
        public d f72371i;

        public h(int i10, int i11) {
            this.f72363a = i10;
            this.f72364b = i11;
        }

        public void reset() {
            this.f72365c.clear();
            this.f72366d.clear();
            this.f72367e.clear();
            this.f72368f.clear();
            this.f72369g.clear();
            this.f72370h = null;
            this.f72371i = null;
        }
    }

    public b(int i10, int i11) {
        Paint paint = new Paint();
        this.f72319a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f72320b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f72321c = new Canvas();
        this.f72322d = new C0969b(AdaptiveTrackSelection.DEFAULT_MAX_HEIGHT_TO_DISCARD, 575, 0, AdaptiveTrackSelection.DEFAULT_MAX_HEIGHT_TO_DISCARD, 0, 575);
        this.f72323e = new a(0, a(), b(), c());
        this.f72324f = new h(i10, i11);
    }

    public static int a(int i10, int i11, int i12, int i13) {
        return (i10 << 24) | (i11 << 16) | (i12 << 8) | i13;
    }

    public static d b(w wVar, int i10) {
        int bits = wVar.readBits(8);
        int bits2 = wVar.readBits(4);
        int bits3 = wVar.readBits(2);
        wVar.skipBits(2);
        int i11 = i10 - 2;
        SparseArray sparseArray = new SparseArray();
        while (i11 > 0) {
            int bits4 = wVar.readBits(8);
            wVar.skipBits(8);
            i11 -= 6;
            sparseArray.put(bits4, new e(wVar.readBits(16), wVar.readBits(16)));
        }
        return new d(bits, bits2, bits3, sparseArray);
    }

    public static f c(w wVar, int i10) {
        int i11;
        int bits;
        int bits2;
        int bits3 = wVar.readBits(8);
        wVar.skipBits(4);
        boolean bit = wVar.readBit();
        wVar.skipBits(3);
        int i12 = 16;
        int bits4 = wVar.readBits(16);
        int bits5 = wVar.readBits(16);
        int bits6 = wVar.readBits(3);
        int bits7 = wVar.readBits(3);
        int i13 = 2;
        wVar.skipBits(2);
        int bits8 = wVar.readBits(8);
        int bits9 = wVar.readBits(8);
        int bits10 = wVar.readBits(4);
        int bits11 = wVar.readBits(2);
        wVar.skipBits(2);
        int i14 = i10 - 10;
        SparseArray sparseArray = new SparseArray();
        while (i14 > 0) {
            int bits12 = wVar.readBits(i12);
            int bits13 = wVar.readBits(i13);
            int bits14 = wVar.readBits(i13);
            int bits15 = wVar.readBits(12);
            int i15 = bits11;
            wVar.skipBits(4);
            int bits16 = wVar.readBits(12);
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
            bits2 = wVar.readBits(8);
            bits = wVar.readBits(8);
            sparseArray.put(bits12, new g(bits13, bits14, bits15, bits16, bits2, bits));
            i13 = i11;
            bits11 = i15;
            i12 = 16;
        }
        return new f(bits3, bit, bits4, bits5, bits6, bits7, bits8, bits9, bits10, bits11, sparseArray);
    }

    public List<io.odeeo.internal.f0.a> decode(byte[] bArr, int i10) {
        int i11;
        SparseArray<g> sparseArray;
        w wVar = new w(bArr, i10);
        while (wVar.bitsLeft() >= 48 && wVar.readBits(8) == 15) {
            a(wVar, this.f72324f);
        }
        h hVar = this.f72324f;
        d dVar = hVar.f72371i;
        if (dVar == null) {
            return Collections.emptyList();
        }
        C0969b c0969b = hVar.f72370h;
        if (c0969b == null) {
            c0969b = this.f72322d;
        }
        Bitmap bitmap = this.f72325g;
        if (bitmap == null || c0969b.f72330a + 1 != bitmap.getWidth() || c0969b.f72331b + 1 != this.f72325g.getHeight()) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(c0969b.f72330a + 1, c0969b.f72331b + 1, Bitmap.Config.ARGB_8888);
            this.f72325g = bitmapCreateBitmap;
            this.f72321c.setBitmap(bitmapCreateBitmap);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray<e> sparseArray2 = dVar.f72343d;
        for (int i12 = 0; i12 < sparseArray2.size(); i12++) {
            this.f72321c.save();
            e eVarValueAt = sparseArray2.valueAt(i12);
            f fVar = this.f72324f.f72365c.get(sparseArray2.keyAt(i12));
            int i13 = eVarValueAt.f72344a + c0969b.f72332c;
            int i14 = eVarValueAt.f72345b + c0969b.f72334e;
            this.f72321c.clipRect(i13, i14, Math.min(fVar.f72348c + i13, c0969b.f72333d), Math.min(fVar.f72349d + i14, c0969b.f72335f));
            a aVar = this.f72324f.f72366d.get(fVar.f72352g);
            if (aVar == null && (aVar = this.f72324f.f72368f.get(fVar.f72352g)) == null) {
                aVar = this.f72323e;
            }
            SparseArray<g> sparseArray3 = fVar.f72356k;
            int i15 = 0;
            while (i15 < sparseArray3.size()) {
                int iKeyAt = sparseArray3.keyAt(i15);
                g gVarValueAt = sparseArray3.valueAt(i15);
                c cVar = this.f72324f.f72367e.get(iKeyAt);
                c cVar2 = cVar == null ? this.f72324f.f72369g.get(iKeyAt) : cVar;
                if (cVar2 != null) {
                    i11 = i15;
                    sparseArray = sparseArray3;
                    a(cVar2, aVar, fVar.f72351f, gVarValueAt.f72359c + i13, i14 + gVarValueAt.f72360d, cVar2.f72337b ? null : this.f72319a, this.f72321c);
                } else {
                    i11 = i15;
                    sparseArray = sparseArray3;
                }
                i15 = i11 + 1;
                sparseArray3 = sparseArray;
            }
            if (fVar.f72347b) {
                int i16 = fVar.f72351f;
                this.f72320b.setColor(i16 == 3 ? aVar.f72329d[fVar.f72353h] : i16 == 2 ? aVar.f72328c[fVar.f72354i] : aVar.f72327b[fVar.f72355j]);
                this.f72321c.drawRect(i13, i14, fVar.f72348c + i13, fVar.f72349d + i14, this.f72320b);
            }
            arrayList.add(new a.b().setBitmap(Bitmap.createBitmap(this.f72325g, i13, i14, fVar.f72348c, fVar.f72349d)).setPosition(i13 / c0969b.f72330a).setPositionAnchor(0).setLine(i14 / c0969b.f72331b, 0).setLineAnchor(0).setSize(fVar.f72348c / c0969b.f72330a).setBitmapHeight(fVar.f72349d / c0969b.f72331b).build());
            this.f72321c.drawColor(0, PorterDuff.Mode.CLEAR);
            this.f72321c.restore();
        }
        return Collections.unmodifiableList(arrayList);
    }

    public void reset() {
        this.f72324f.reset();
    }

    public static void a(w wVar, h hVar) {
        f fVar;
        int bits = wVar.readBits(8);
        int bits2 = wVar.readBits(16);
        int bits3 = wVar.readBits(16);
        int bytePosition = wVar.getBytePosition() + bits3;
        if (bits3 * 8 > wVar.bitsLeft()) {
            p.w("DvbParser", "Data field length exceeds limit");
            wVar.skipBits(wVar.bitsLeft());
            return;
        }
        switch (bits) {
            case 16:
                if (bits2 == hVar.f72363a) {
                    d dVar = hVar.f72371i;
                    d dVarB = b(wVar, bits3);
                    if (dVarB.f72342c != 0) {
                        hVar.f72371i = dVarB;
                        hVar.f72365c.clear();
                        hVar.f72366d.clear();
                        hVar.f72367e.clear();
                    } else if (dVar != null && dVar.f72341b != dVarB.f72341b) {
                        hVar.f72371i = dVarB;
                    }
                }
                break;
            case 17:
                d dVar2 = hVar.f72371i;
                if (bits2 == hVar.f72363a && dVar2 != null) {
                    f fVarC = c(wVar, bits3);
                    if (dVar2.f72342c == 0 && (fVar = hVar.f72365c.get(fVarC.f72346a)) != null) {
                        fVarC.mergeFrom(fVar);
                    }
                    hVar.f72365c.put(fVarC.f72346a, fVarC);
                }
                break;
            case 18:
                if (bits2 == hVar.f72363a) {
                    a aVarA = a(wVar, bits3);
                    hVar.f72366d.put(aVarA.f72326a, aVarA);
                } else if (bits2 == hVar.f72364b) {
                    a aVarA2 = a(wVar, bits3);
                    hVar.f72368f.put(aVarA2.f72326a, aVarA2);
                }
                break;
            case 19:
                if (bits2 == hVar.f72363a) {
                    c cVarB = b(wVar);
                    hVar.f72367e.put(cVarB.f72336a, cVarB);
                } else if (bits2 == hVar.f72364b) {
                    c cVarB2 = b(wVar);
                    hVar.f72369g.put(cVarB2.f72336a, cVarB2);
                }
                break;
            case 20:
                if (bits2 == hVar.f72363a) {
                    hVar.f72370h = a(wVar);
                }
                break;
        }
        wVar.skipBytes(bytePosition - wVar.getBytePosition());
    }

    public static c b(w wVar) {
        byte[] bArr;
        int bits = wVar.readBits(16);
        wVar.skipBits(4);
        int bits2 = wVar.readBits(2);
        boolean bit = wVar.readBit();
        wVar.skipBits(1);
        byte[] bArr2 = g0.f74886f;
        if (bits2 == 1) {
            wVar.skipBits(wVar.readBits(8) * 16);
        } else {
            if (bits2 == 0) {
                int bits3 = wVar.readBits(16);
                int bits4 = wVar.readBits(16);
                if (bits3 > 0) {
                    bArr2 = new byte[bits3];
                    wVar.readBytes(bArr2, 0, bits3);
                }
                if (bits4 > 0) {
                    bArr = new byte[bits4];
                    wVar.readBytes(bArr, 0, bits4);
                }
            }
            return new c(bits, bit, bArr2, bArr);
        }
        bArr = bArr2;
        return new c(bits, bit, bArr2, bArr);
    }

    public static int[] c() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i10 = 0; i10 < 256; i10++) {
            if (i10 < 8) {
                iArr[i10] = a(63, (i10 & 1) != 0 ? 255 : 0, (i10 & 2) != 0 ? 255 : 0, (i10 & 4) == 0 ? 0 : 255);
            } else {
                int i11 = i10 & Sdk.SDKError.Reason.PRIVACY_URL_ERROR_VALUE;
                if (i11 == 0) {
                    iArr[i10] = a(255, ((i10 & 1) != 0 ? 85 : 0) + ((i10 & 16) != 0 ? 170 : 0), ((i10 & 2) != 0 ? 85 : 0) + ((i10 & 32) != 0 ? 170 : 0), ((i10 & 4) == 0 ? 0 : 85) + ((i10 & 64) == 0 ? 0 : 170));
                } else if (i11 == 8) {
                    iArr[i10] = a(127, ((i10 & 1) != 0 ? 85 : 0) + ((i10 & 16) != 0 ? 170 : 0), ((i10 & 2) != 0 ? 85 : 0) + ((i10 & 32) != 0 ? 170 : 0), ((i10 & 4) == 0 ? 0 : 85) + ((i10 & 64) == 0 ? 0 : 170));
                } else if (i11 == 128) {
                    iArr[i10] = a(255, ((i10 & 1) != 0 ? 43 : 0) + 127 + ((i10 & 16) != 0 ? 85 : 0), ((i10 & 2) != 0 ? 43 : 0) + 127 + ((i10 & 32) != 0 ? 85 : 0), ((i10 & 4) == 0 ? 0 : 43) + 127 + ((i10 & 64) == 0 ? 0 : 85));
                } else if (i11 == 136) {
                    iArr[i10] = a(255, ((i10 & 1) != 0 ? 43 : 0) + ((i10 & 16) != 0 ? 85 : 0), ((i10 & 2) != 0 ? 43 : 0) + ((i10 & 32) != 0 ? 85 : 0), ((i10 & 4) == 0 ? 0 : 43) + ((i10 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    public static int[] b() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i10 = 1; i10 < 16; i10++) {
            if (i10 < 8) {
                iArr[i10] = a(255, (i10 & 1) != 0 ? 255 : 0, (i10 & 2) != 0 ? 255 : 0, (i10 & 4) != 0 ? 255 : 0);
            } else {
                iArr[i10] = a(255, (i10 & 1) != 0 ? 127 : 0, (i10 & 2) != 0 ? 127 : 0, (i10 & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    public static int b(w wVar, int[] iArr, @Nullable byte[] bArr, int i10, int i11, @Nullable Paint paint, Canvas canvas) {
        boolean z10;
        int i12;
        int bits;
        int bits2;
        int i13 = i10;
        boolean z11 = false;
        while (true) {
            int bits3 = wVar.readBits(4);
            if (bits3 != 0) {
                z10 = z11;
                i12 = 1;
            } else if (!wVar.readBit()) {
                int bits4 = wVar.readBits(3);
                if (bits4 != 0) {
                    z10 = z11;
                    i12 = bits4 + 2;
                    bits3 = 0;
                } else {
                    z10 = true;
                    bits3 = 0;
                    i12 = 0;
                }
            } else {
                if (!wVar.readBit()) {
                    bits = wVar.readBits(2) + 4;
                    bits2 = wVar.readBits(4);
                } else {
                    int bits5 = wVar.readBits(2);
                    if (bits5 == 0) {
                        z10 = z11;
                        i12 = 1;
                    } else if (bits5 == 1) {
                        z10 = z11;
                        i12 = 2;
                    } else if (bits5 == 2) {
                        bits = wVar.readBits(4) + 9;
                        bits2 = wVar.readBits(4);
                    } else if (bits5 != 3) {
                        z10 = z11;
                        bits3 = 0;
                        i12 = 0;
                    } else {
                        bits = wVar.readBits(8) + 25;
                        bits2 = wVar.readBits(4);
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

    public static int c(w wVar, int[] iArr, @Nullable byte[] bArr, int i10, int i11, @Nullable Paint paint, Canvas canvas) {
        boolean z10;
        int bits;
        int i12 = i10;
        boolean z11 = false;
        while (true) {
            int bits2 = wVar.readBits(8);
            if (bits2 != 0) {
                z10 = z11;
                bits = 1;
            } else if (!wVar.readBit()) {
                int bits3 = wVar.readBits(7);
                if (bits3 != 0) {
                    z10 = z11;
                    bits = bits3;
                    bits2 = 0;
                } else {
                    z10 = true;
                    bits2 = 0;
                    bits = 0;
                }
            } else {
                z10 = z11;
                bits = wVar.readBits(7);
                bits2 = wVar.readBits(8);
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

    public static C0969b a(w wVar) {
        int i10;
        int i11;
        int i12;
        int bits;
        wVar.skipBits(4);
        boolean bit = wVar.readBit();
        wVar.skipBits(3);
        int bits2 = wVar.readBits(16);
        int bits3 = wVar.readBits(16);
        if (bit) {
            int bits4 = wVar.readBits(16);
            int bits5 = wVar.readBits(16);
            int bits6 = wVar.readBits(16);
            bits = wVar.readBits(16);
            i12 = bits5;
            i11 = bits6;
            i10 = bits4;
        } else {
            i10 = 0;
            i11 = 0;
            i12 = bits2;
            bits = bits3;
        }
        return new C0969b(bits2, bits3, i10, i12, i11, bits);
    }

    public static a a(w wVar, int i10) {
        int bits;
        int i11;
        int bits2;
        int bits3;
        int bits4;
        int i12 = 8;
        int bits5 = wVar.readBits(8);
        wVar.skipBits(8);
        int i13 = 2;
        int i14 = i10 - 2;
        int[] iArrA = a();
        int[] iArrB = b();
        int[] iArrC = c();
        while (i14 > 0) {
            int bits6 = wVar.readBits(i12);
            int bits7 = wVar.readBits(i12);
            int[] iArr = (bits7 & 128) != 0 ? iArrA : (bits7 & 64) != 0 ? iArrB : iArrC;
            if ((bits7 & 1) != 0) {
                bits3 = wVar.readBits(i12);
                bits4 = wVar.readBits(i12);
                bits = wVar.readBits(i12);
                bits2 = wVar.readBits(i12);
                i11 = i14 - 6;
            } else {
                int bits8 = wVar.readBits(6) << i13;
                int bits9 = wVar.readBits(4) << 4;
                bits = wVar.readBits(4) << 4;
                i11 = i14 - 4;
                bits2 = wVar.readBits(i13) << 6;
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
            iArr[bits6] = a((byte) (255 - (bits2 & 255)), g0.constrainValue((int) (d10 + (1.402d * d11)), 0, 255), g0.constrainValue((int) ((d10 - (0.34414d * d12)) - (d11 * 0.71414d)), 0, 255), g0.constrainValue((int) (d10 + (d12 * 1.772d)), 0, 255));
            i14 = i11;
            bits5 = bits5;
            i12 = 8;
            i13 = 2;
        }
        return new a(bits5, iArrA, iArrB, iArrC);
    }

    public static int[] a() {
        return new int[]{0, -1, ViewCompat.MEASURED_STATE_MASK, -8421505};
    }

    public static void a(c cVar, a aVar, int i10, int i11, int i12, @Nullable Paint paint, Canvas canvas) {
        int[] iArr;
        if (i10 == 3) {
            iArr = aVar.f72329d;
        } else if (i10 == 2) {
            iArr = aVar.f72328c;
        } else {
            iArr = aVar.f72327b;
        }
        int[] iArr2 = iArr;
        a(cVar.f72338c, iArr2, i10, i11, i12, paint, canvas);
        a(cVar.f72339d, iArr2, i10, i11, i12 + 1, paint, canvas);
    }

    public static void a(byte[] bArr, int[] iArr, int i10, int i11, int i12, @Nullable Paint paint, Canvas canvas) {
        byte[] bArr2;
        byte[] bArr3;
        byte[] bArr4;
        w wVar = new w(bArr);
        int iA = i11;
        int i13 = i12;
        byte[] bArrA = null;
        byte[] bArrA2 = null;
        byte[] bArrA3 = null;
        while (wVar.bitsLeft() != 0) {
            int bits = wVar.readBits(8);
            if (bits != 240) {
                switch (bits) {
                    case 16:
                        if (i10 != 3) {
                            if (i10 != 2) {
                                bArr2 = null;
                            } else if (bArrA3 == null) {
                                bArr3 = f72316h;
                                bArr2 = bArr3;
                            } else {
                                bArr2 = bArrA3;
                            }
                            iA = a(wVar, iArr, bArr2, iA, i13, paint, canvas);
                            wVar.byteAlign();
                        } else if (bArrA == null) {
                            bArr3 = f72317i;
                            bArr2 = bArr3;
                            iA = a(wVar, iArr, bArr2, iA, i13, paint, canvas);
                            wVar.byteAlign();
                        } else {
                            bArr2 = bArrA;
                            iA = a(wVar, iArr, bArr2, iA, i13, paint, canvas);
                            wVar.byteAlign();
                        }
                        break;
                    case 17:
                        if (i10 == 3) {
                            bArr4 = bArrA2 == null ? f72318j : bArrA2;
                        } else {
                            bArr4 = null;
                        }
                        iA = b(wVar, iArr, bArr4, iA, i13, paint, canvas);
                        wVar.byteAlign();
                        break;
                    case 18:
                        iA = c(wVar, iArr, null, iA, i13, paint, canvas);
                        break;
                    default:
                        switch (bits) {
                            case 32:
                                bArrA3 = a(4, 4, wVar);
                                break;
                            case 33:
                                bArrA = a(4, 8, wVar);
                                break;
                            case 34:
                                bArrA2 = a(16, 8, wVar);
                                break;
                        }
                        break;
                }
            } else {
                i13 += 2;
                iA = i11;
            }
        }
    }

    public static int a(w wVar, int[] iArr, @Nullable byte[] bArr, int i10, int i11, @Nullable Paint paint, Canvas canvas) {
        boolean z10;
        int i12;
        int bits;
        int bits2;
        int i13 = i10;
        boolean z11 = false;
        while (true) {
            int bits3 = wVar.readBits(2);
            if (bits3 != 0) {
                z10 = z11;
                i12 = 1;
            } else {
                if (wVar.readBit()) {
                    bits = wVar.readBits(3) + 3;
                    bits2 = wVar.readBits(2);
                } else {
                    if (wVar.readBit()) {
                        z10 = z11;
                        i12 = 1;
                    } else {
                        int bits4 = wVar.readBits(2);
                        if (bits4 == 0) {
                            z10 = true;
                        } else if (bits4 == 1) {
                            z10 = z11;
                            i12 = 2;
                        } else if (bits4 == 2) {
                            bits = wVar.readBits(4) + 12;
                            bits2 = wVar.readBits(2);
                        } else if (bits4 != 3) {
                            z10 = z11;
                        } else {
                            bits = wVar.readBits(8) + 29;
                            bits2 = wVar.readBits(2);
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

    public static byte[] a(int i10, int i11, w wVar) {
        byte[] bArr = new byte[i10];
        for (int i12 = 0; i12 < i10; i12++) {
            bArr[i12] = (byte) wVar.readBits(i11);
        }
        return bArr;
    }
}
