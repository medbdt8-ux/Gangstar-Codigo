package com.fyber.inneractive.sdk.player.exoplayer2.audio;

import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16602c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f16603d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f16604e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final short[] f16605f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f16606g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public short[] f16607h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f16608i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public short[] f16609j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f16610k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public short[] f16611l;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f16616q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f16617r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f16618s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f16619t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f16621v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f16622w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f16623x;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f16612m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f16613n = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f16620u = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f16614o = 1.0f;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f16615p = 1.0f;

    public w(int i10, int i11) {
        this.f16600a = i10;
        this.f16601b = i11;
        this.f16602c = i10 / 400;
        int i12 = i10 / 65;
        this.f16603d = i12;
        int i13 = i12 * 2;
        this.f16604e = i13;
        this.f16605f = new short[i13];
        this.f16606g = i13;
        int i14 = i11 * i13;
        this.f16607h = new short[i14];
        this.f16608i = i13;
        this.f16609j = new short[i14];
        this.f16610k = i13;
        this.f16611l = new short[i14];
    }

    public final void a(int i10) {
        int i11 = this.f16616q + i10;
        int i12 = this.f16606g;
        if (i11 > i12) {
            int i13 = (i12 / 2) + i10 + i12;
            this.f16606g = i13;
            this.f16607h = Arrays.copyOf(this.f16607h, i13 * this.f16601b);
        }
    }

    public final void b(int i10) {
        int i11 = this.f16617r + i10;
        int i12 = this.f16608i;
        if (i11 > i12) {
            int i13 = (i12 / 2) + i10 + i12;
            this.f16608i = i13;
            this.f16609j = Arrays.copyOf(this.f16609j, i13 * this.f16601b);
        }
    }

    public final void a(short[] sArr, int i10, int i11) {
        int i12 = this.f16604e / i11;
        int i13 = this.f16601b;
        int i14 = i11 * i13;
        int i15 = i10 * i13;
        for (int i16 = 0; i16 < i12; i16++) {
            int i17 = 0;
            for (int i18 = 0; i18 < i14; i18++) {
                i17 += sArr[(i16 * i14) + i15 + i18];
            }
            this.f16605f[i16] = (short) (i17 / i14);
        }
    }

    public final int a(short[] sArr, int i10, int i11, int i12) {
        int i13 = i10 * this.f16601b;
        int i14 = 255;
        int i15 = 1;
        int i16 = 0;
        int i17 = 0;
        while (i11 <= i12) {
            int i18 = 0;
            for (int i19 = 0; i19 < i11; i19++) {
                short s10 = sArr[i13 + i19];
                short s11 = sArr[i13 + i11 + i19];
                i18 += s10 >= s11 ? s10 - s11 : s11 - s10;
            }
            if (i18 * i16 < i15 * i11) {
                i16 = i11;
                i15 = i18;
            }
            if (i18 * i14 > i17 * i11) {
                i14 = i11;
                i17 = i18;
            }
            i11++;
        }
        this.f16622w = i15 / i16;
        this.f16623x = i17 / i14;
        return i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x024b A[LOOP:4: B:12:0x0045->B:101:0x024b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0172 A[EDGE_INSN: B:109:0x0172->B:64:0x0172 BREAK  A[LOOP:4: B:12:0x0045->B:101:0x024b], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() {
        /*
            Method dump skipped, instruction units count: 590
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fyber.inneractive.sdk.player.exoplayer2.audio.w.a():void");
    }

    public static void a(int i10, int i11, short[] sArr, int i12, short[] sArr2, int i13, short[] sArr3, int i14) {
        for (int i15 = 0; i15 < i11; i15++) {
            int i16 = (i12 * i11) + i15;
            int i17 = (i14 * i11) + i15;
            int i18 = (i13 * i11) + i15;
            for (int i19 = 0; i19 < i10; i19++) {
                sArr[i16] = (short) (((sArr3[i17] * i19) + ((i10 - i19) * sArr2[i18])) / i10);
                i16 += i11;
                i18 += i11;
                i17 += i11;
            }
        }
    }
}
