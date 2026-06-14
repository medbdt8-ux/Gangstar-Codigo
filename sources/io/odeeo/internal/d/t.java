package io.odeeo.internal.d;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ads.core.data.model.exception.GatewayException;
import io.odeeo.internal.d.g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes10.dex */
public final class t implements g {
    public static final t G = new b().build();
    public static final g.a<t> H = new g.a() { // from class: za.n1
        @Override // io.odeeo.internal.d.g.a
        public final io.odeeo.internal.d.g fromBundle(Bundle bundle) {
            return io.odeeo.internal.d.t.a(bundle);
        }
    };
    public final int A;
    public final int B;
    public final int C;
    public final int D;
    public final int E;
    public int F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f71237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f71238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f71239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f71240d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f71241e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f71242f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f71243g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f71244h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final String f71245i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final io.odeeo.internal.u.a f71246j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final String f71247k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public final String f71248l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f71249m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final List<byte[]> f71250n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public final io.odeeo.internal.h.e f71251o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final long f71252p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f71253q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f71254r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final float f71255s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f71256t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final float f71257u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    public final byte[] f71258v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f71259w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    public final io.odeeo.internal.t0.b f71260x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f71261y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f71262z;

    public static final class b {
        public int A;
        public int B;
        public int C;
        public int D;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public String f71263a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public String f71264b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public String f71265c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f71266d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f71267e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f71268f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f71269g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @Nullable
        public String f71270h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @Nullable
        public io.odeeo.internal.u.a f71271i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @Nullable
        public String f71272j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @Nullable
        public String f71273k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f71274l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @Nullable
        public List<byte[]> f71275m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        @Nullable
        public io.odeeo.internal.h.e f71276n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public long f71277o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f71278p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f71279q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public float f71280r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f71281s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public float f71282t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        @Nullable
        public byte[] f71283u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f71284v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        @Nullable
        public io.odeeo.internal.t0.b f71285w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f71286x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f71287y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public int f71288z;

        public t build() {
            return new t(this);
        }

        public b setAccessibilityChannel(int i10) {
            this.C = i10;
            return this;
        }

        public b setAverageBitrate(int i10) {
            this.f71268f = i10;
            return this;
        }

        public b setChannelCount(int i10) {
            this.f71286x = i10;
            return this;
        }

        public b setCodecs(@Nullable String str) {
            this.f71270h = str;
            return this;
        }

        public b setColorInfo(@Nullable io.odeeo.internal.t0.b bVar) {
            this.f71285w = bVar;
            return this;
        }

        public b setContainerMimeType(@Nullable String str) {
            this.f71272j = str;
            return this;
        }

        public b setCryptoType(int i10) {
            this.D = i10;
            return this;
        }

        public b setDrmInitData(@Nullable io.odeeo.internal.h.e eVar) {
            this.f71276n = eVar;
            return this;
        }

        public b setEncoderDelay(int i10) {
            this.A = i10;
            return this;
        }

        public b setEncoderPadding(int i10) {
            this.B = i10;
            return this;
        }

        public b setFrameRate(float f10) {
            this.f71280r = f10;
            return this;
        }

        public b setHeight(int i10) {
            this.f71279q = i10;
            return this;
        }

        public b setId(@Nullable String str) {
            this.f71263a = str;
            return this;
        }

        public b setInitializationData(@Nullable List<byte[]> list) {
            this.f71275m = list;
            return this;
        }

        public b setLabel(@Nullable String str) {
            this.f71264b = str;
            return this;
        }

        public b setLanguage(@Nullable String str) {
            this.f71265c = str;
            return this;
        }

        public b setMaxInputSize(int i10) {
            this.f71274l = i10;
            return this;
        }

        public b setMetadata(@Nullable io.odeeo.internal.u.a aVar) {
            this.f71271i = aVar;
            return this;
        }

        public b setPcmEncoding(int i10) {
            this.f71288z = i10;
            return this;
        }

        public b setPeakBitrate(int i10) {
            this.f71269g = i10;
            return this;
        }

        public b setPixelWidthHeightRatio(float f10) {
            this.f71282t = f10;
            return this;
        }

        public b setProjectionData(@Nullable byte[] bArr) {
            this.f71283u = bArr;
            return this;
        }

        public b setRoleFlags(int i10) {
            this.f71267e = i10;
            return this;
        }

        public b setRotationDegrees(int i10) {
            this.f71281s = i10;
            return this;
        }

        public b setSampleMimeType(@Nullable String str) {
            this.f71273k = str;
            return this;
        }

        public b setSampleRate(int i10) {
            this.f71287y = i10;
            return this;
        }

        public b setSelectionFlags(int i10) {
            this.f71266d = i10;
            return this;
        }

        public b setStereoMode(int i10) {
            this.f71284v = i10;
            return this;
        }

        public b setSubsampleOffsetUs(long j10) {
            this.f71277o = j10;
            return this;
        }

        public b setWidth(int i10) {
            this.f71278p = i10;
            return this;
        }

        public b() {
            this.f71268f = -1;
            this.f71269g = -1;
            this.f71274l = -1;
            this.f71277o = Long.MAX_VALUE;
            this.f71278p = -1;
            this.f71279q = -1;
            this.f71280r = -1.0f;
            this.f71282t = 1.0f;
            this.f71284v = -1;
            this.f71286x = -1;
            this.f71287y = -1;
            this.f71288z = -1;
            this.C = -1;
            this.D = 0;
        }

        public b setId(int i10) {
            this.f71263a = Integer.toString(i10);
            return this;
        }

        public b(t tVar) {
            this.f71263a = tVar.f71237a;
            this.f71264b = tVar.f71238b;
            this.f71265c = tVar.f71239c;
            this.f71266d = tVar.f71240d;
            this.f71267e = tVar.f71241e;
            this.f71268f = tVar.f71242f;
            this.f71269g = tVar.f71243g;
            this.f71270h = tVar.f71245i;
            this.f71271i = tVar.f71246j;
            this.f71272j = tVar.f71247k;
            this.f71273k = tVar.f71248l;
            this.f71274l = tVar.f71249m;
            this.f71275m = tVar.f71250n;
            this.f71276n = tVar.f71251o;
            this.f71277o = tVar.f71252p;
            this.f71278p = tVar.f71253q;
            this.f71279q = tVar.f71254r;
            this.f71280r = tVar.f71255s;
            this.f71281s = tVar.f71256t;
            this.f71282t = tVar.f71257u;
            this.f71283u = tVar.f71258v;
            this.f71284v = tVar.f71259w;
            this.f71285w = tVar.f71260x;
            this.f71286x = tVar.f71261y;
            this.f71287y = tVar.f71262z;
            this.f71288z = tVar.A;
            this.A = tVar.B;
            this.B = tVar.C;
            this.C = tVar.D;
            this.D = tVar.E;
        }
    }

    @Nullable
    public static <T> T a(@Nullable T t10, @Nullable T t11) {
        return t10 != null ? t10 : t11;
    }

    public static String b(int i10) {
        return a(12) + "_" + Integer.toString(i10, 36);
    }

    @Deprecated
    public static t createAudioSampleFormat(@Nullable String str, @Nullable String str2, @Nullable String str3, int i10, int i11, int i12, int i13, @Nullable List<byte[]> list, @Nullable io.odeeo.internal.h.e eVar, int i14, @Nullable String str4) {
        return new b().setId(str).setLanguage(str4).setSelectionFlags(i14).setAverageBitrate(i10).setPeakBitrate(i10).setCodecs(str3).setSampleMimeType(str2).setMaxInputSize(i11).setInitializationData(list).setDrmInitData(eVar).setChannelCount(i12).setSampleRate(i13).build();
    }

    @Deprecated
    public static t createContainerFormat(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, int i10, int i11, int i12, @Nullable String str6) {
        return new b().setId(str).setLabel(str2).setLanguage(str6).setSelectionFlags(i11).setRoleFlags(i12).setAverageBitrate(i10).setPeakBitrate(i10).setCodecs(str5).setContainerMimeType(str3).setSampleMimeType(str4).build();
    }

    @Deprecated
    public static t createSampleFormat(@Nullable String str, @Nullable String str2) {
        return new b().setId(str).setSampleMimeType(str2).build();
    }

    @Deprecated
    public static t createVideoSampleFormat(@Nullable String str, @Nullable String str2, @Nullable String str3, int i10, int i11, int i12, int i13, float f10, @Nullable List<byte[]> list, @Nullable io.odeeo.internal.h.e eVar) {
        return new b().setId(str).setAverageBitrate(i10).setPeakBitrate(i10).setCodecs(str3).setSampleMimeType(str2).setMaxInputSize(i11).setInitializationData(list).setDrmInitData(eVar).setWidth(i12).setHeight(i13).setFrameRate(f10).build();
    }

    public static String toLogString(@Nullable t tVar) {
        if (tVar == null) {
            return "null";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("id=");
        sb2.append(tVar.f71237a);
        sb2.append(", mimeType=");
        sb2.append(tVar.f71248l);
        if (tVar.f71244h != -1) {
            sb2.append(", bitrate=");
            sb2.append(tVar.f71244h);
        }
        if (tVar.f71245i != null) {
            sb2.append(", codecs=");
            sb2.append(tVar.f71245i);
        }
        if (tVar.f71251o != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i10 = 0;
            while (true) {
                io.odeeo.internal.h.e eVar = tVar.f71251o;
                if (i10 >= eVar.f72274d) {
                    break;
                }
                UUID uuid = eVar.get(i10).f72276b;
                if (uuid.equals(h.f70987b)) {
                    linkedHashSet.add("cenc");
                } else if (uuid.equals(h.f70988c)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(h.f70990e)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(h.f70989d)) {
                    linkedHashSet.add("widevine");
                } else if (uuid.equals(h.f70986a)) {
                    linkedHashSet.add(GatewayException.GATEWAY_RESPONSE_DEPTH_UNIVERSAL);
                } else {
                    linkedHashSet.add("unknown (" + uuid + ")");
                }
                i10++;
            }
            sb2.append(", drm=[");
            sb2.append(io.odeeo.internal.v0.n.on(',').join(linkedHashSet));
            sb2.append(']');
        }
        if (tVar.f71253q != -1 && tVar.f71254r != -1) {
            sb2.append(", res=");
            sb2.append(tVar.f71253q);
            sb2.append("x");
            sb2.append(tVar.f71254r);
        }
        if (tVar.f71255s != -1.0f) {
            sb2.append(", fps=");
            sb2.append(tVar.f71255s);
        }
        if (tVar.f71261y != -1) {
            sb2.append(", channels=");
            sb2.append(tVar.f71261y);
        }
        if (tVar.f71262z != -1) {
            sb2.append(", sample_rate=");
            sb2.append(tVar.f71262z);
        }
        if (tVar.f71239c != null) {
            sb2.append(", language=");
            sb2.append(tVar.f71239c);
        }
        if (tVar.f71238b != null) {
            sb2.append(", label=");
            sb2.append(tVar.f71238b);
        }
        if ((tVar.f71241e & 16384) != 0) {
            sb2.append(", trick-play-track");
        }
        return sb2.toString();
    }

    public b buildUpon() {
        return new b();
    }

    @Deprecated
    public t copyWithBitrate(int i10) {
        return buildUpon().setAverageBitrate(i10).setPeakBitrate(i10).build();
    }

    public t copyWithCryptoType(int i10) {
        return buildUpon().setCryptoType(i10).build();
    }

    @Deprecated
    public t copyWithDrmInitData(@Nullable io.odeeo.internal.h.e eVar) {
        return buildUpon().setDrmInitData(eVar).build();
    }

    @Deprecated
    public t copyWithFrameRate(float f10) {
        return buildUpon().setFrameRate(f10).build();
    }

    @Deprecated
    public t copyWithGaplessInfo(int i10, int i11) {
        return buildUpon().setEncoderDelay(i10).setEncoderPadding(i11).build();
    }

    @Deprecated
    public t copyWithLabel(@Nullable String str) {
        return buildUpon().setLabel(str).build();
    }

    @Deprecated
    public t copyWithManifestFormatInfo(t tVar) {
        return withManifestFormatInfo(tVar);
    }

    @Deprecated
    public t copyWithMaxInputSize(int i10) {
        return buildUpon().setMaxInputSize(i10).build();
    }

    @Deprecated
    public t copyWithMetadata(@Nullable io.odeeo.internal.u.a aVar) {
        return buildUpon().setMetadata(aVar).build();
    }

    @Deprecated
    public t copyWithSubsampleOffsetUs(long j10) {
        return buildUpon().setSubsampleOffsetUs(j10).build();
    }

    @Deprecated
    public t copyWithVideoSize(int i10, int i11) {
        return buildUpon().setWidth(i10).setHeight(i11).build();
    }

    public boolean equals(@Nullable Object obj) {
        int i10;
        if (this == obj) {
            return true;
        }
        if (obj == null || t.class != obj.getClass()) {
            return false;
        }
        t tVar = (t) obj;
        int i11 = this.F;
        if (i11 == 0 || (i10 = tVar.F) == 0 || i11 == i10) {
            return this.f71240d == tVar.f71240d && this.f71241e == tVar.f71241e && this.f71242f == tVar.f71242f && this.f71243g == tVar.f71243g && this.f71249m == tVar.f71249m && this.f71252p == tVar.f71252p && this.f71253q == tVar.f71253q && this.f71254r == tVar.f71254r && this.f71256t == tVar.f71256t && this.f71259w == tVar.f71259w && this.f71261y == tVar.f71261y && this.f71262z == tVar.f71262z && this.A == tVar.A && this.B == tVar.B && this.C == tVar.C && this.D == tVar.D && this.E == tVar.E && Float.compare(this.f71255s, tVar.f71255s) == 0 && Float.compare(this.f71257u, tVar.f71257u) == 0 && io.odeeo.internal.s0.g0.areEqual(this.f71237a, tVar.f71237a) && io.odeeo.internal.s0.g0.areEqual(this.f71238b, tVar.f71238b) && io.odeeo.internal.s0.g0.areEqual(this.f71245i, tVar.f71245i) && io.odeeo.internal.s0.g0.areEqual(this.f71247k, tVar.f71247k) && io.odeeo.internal.s0.g0.areEqual(this.f71248l, tVar.f71248l) && io.odeeo.internal.s0.g0.areEqual(this.f71239c, tVar.f71239c) && Arrays.equals(this.f71258v, tVar.f71258v) && io.odeeo.internal.s0.g0.areEqual(this.f71246j, tVar.f71246j) && io.odeeo.internal.s0.g0.areEqual(this.f71260x, tVar.f71260x) && io.odeeo.internal.s0.g0.areEqual(this.f71251o, tVar.f71251o) && initializationDataEquals(tVar);
        }
        return false;
    }

    public int getPixelCount() {
        int i10;
        int i11 = this.f71253q;
        if (i11 == -1 || (i10 = this.f71254r) == -1) {
            return -1;
        }
        return i11 * i10;
    }

    public int hashCode() {
        if (this.F == 0) {
            String str = this.f71237a;
            int iHashCode = ((str == null ? 0 : str.hashCode()) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31;
            String str2 = this.f71238b;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.f71239c;
            int iHashCode3 = (((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f71240d) * 31) + this.f71241e) * 31) + this.f71242f) * 31) + this.f71243g) * 31;
            String str4 = this.f71245i;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            io.odeeo.internal.u.a aVar = this.f71246j;
            int iHashCode5 = (iHashCode4 + (aVar == null ? 0 : aVar.hashCode())) * 31;
            String str5 = this.f71247k;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.f71248l;
            this.F = ((((((((((((((((((((((((((((((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.f71249m) * 31) + ((int) this.f71252p)) * 31) + this.f71253q) * 31) + this.f71254r) * 31) + Float.floatToIntBits(this.f71255s)) * 31) + this.f71256t) * 31) + Float.floatToIntBits(this.f71257u)) * 31) + this.f71259w) * 31) + this.f71261y) * 31) + this.f71262z) * 31) + this.A) * 31) + this.B) * 31) + this.C) * 31) + this.D) * 31) + this.E;
        }
        return this.F;
    }

    public boolean initializationDataEquals(t tVar) {
        if (this.f71250n.size() != tVar.f71250n.size()) {
            return false;
        }
        for (int i10 = 0; i10 < this.f71250n.size(); i10++) {
            if (!Arrays.equals(this.f71250n.get(i10), tVar.f71250n.get(i10))) {
                return false;
            }
        }
        return true;
    }

    @Override // io.odeeo.internal.d.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putString(a(0), this.f71237a);
        bundle.putString(a(1), this.f71238b);
        bundle.putString(a(2), this.f71239c);
        bundle.putInt(a(3), this.f71240d);
        bundle.putInt(a(4), this.f71241e);
        bundle.putInt(a(5), this.f71242f);
        bundle.putInt(a(6), this.f71243g);
        bundle.putString(a(7), this.f71245i);
        bundle.putParcelable(a(8), this.f71246j);
        bundle.putString(a(9), this.f71247k);
        bundle.putString(a(10), this.f71248l);
        bundle.putInt(a(11), this.f71249m);
        for (int i10 = 0; i10 < this.f71250n.size(); i10++) {
            bundle.putByteArray(b(i10), this.f71250n.get(i10));
        }
        bundle.putParcelable(a(13), this.f71251o);
        bundle.putLong(a(14), this.f71252p);
        bundle.putInt(a(15), this.f71253q);
        bundle.putInt(a(16), this.f71254r);
        bundle.putFloat(a(17), this.f71255s);
        bundle.putInt(a(18), this.f71256t);
        bundle.putFloat(a(19), this.f71257u);
        bundle.putByteArray(a(20), this.f71258v);
        bundle.putInt(a(21), this.f71259w);
        bundle.putBundle(a(22), io.odeeo.internal.s0.c.toNullableBundle(this.f71260x));
        bundle.putInt(a(23), this.f71261y);
        bundle.putInt(a(24), this.f71262z);
        bundle.putInt(a(25), this.A);
        bundle.putInt(a(26), this.B);
        bundle.putInt(a(27), this.C);
        bundle.putInt(a(28), this.D);
        bundle.putInt(a(29), this.E);
        return bundle;
    }

    public String toString() {
        return "Format(" + this.f71237a + ", " + this.f71238b + ", " + this.f71247k + ", " + this.f71248l + ", " + this.f71245i + ", " + this.f71244h + ", " + this.f71239c + ", [" + this.f71253q + ", " + this.f71254r + ", " + this.f71255s + "], [" + this.f71261y + ", " + this.f71262z + "])";
    }

    public t withManifestFormatInfo(t tVar) {
        String str;
        if (this == tVar) {
            return this;
        }
        int trackType = io.odeeo.internal.s0.t.getTrackType(this.f71248l);
        String str2 = tVar.f71237a;
        String str3 = tVar.f71238b;
        if (str3 == null) {
            str3 = this.f71238b;
        }
        String str4 = this.f71239c;
        if ((trackType == 3 || trackType == 1) && (str = tVar.f71239c) != null) {
            str4 = str;
        }
        int i10 = this.f71242f;
        if (i10 == -1) {
            i10 = tVar.f71242f;
        }
        int i11 = this.f71243g;
        if (i11 == -1) {
            i11 = tVar.f71243g;
        }
        String str5 = this.f71245i;
        if (str5 == null) {
            String codecsOfType = io.odeeo.internal.s0.g0.getCodecsOfType(tVar.f71245i, trackType);
            if (io.odeeo.internal.s0.g0.splitCodecs(codecsOfType).length == 1) {
                str5 = codecsOfType;
            }
        }
        io.odeeo.internal.u.a aVar = this.f71246j;
        io.odeeo.internal.u.a aVarCopyWithAppendedEntriesFrom = aVar == null ? tVar.f71246j : aVar.copyWithAppendedEntriesFrom(tVar.f71246j);
        float f10 = this.f71255s;
        if (f10 == -1.0f && trackType == 2) {
            f10 = tVar.f71255s;
        }
        return buildUpon().setId(str2).setLabel(str3).setLanguage(str4).setSelectionFlags(this.f71240d | tVar.f71240d).setRoleFlags(this.f71241e | tVar.f71241e).setAverageBitrate(i10).setPeakBitrate(i11).setCodecs(str5).setMetadata(aVarCopyWithAppendedEntriesFrom).setDrmInitData(io.odeeo.internal.h.e.createSessionCreationData(tVar.f71251o, this.f71251o)).setFrameRate(f10).build();
    }

    public t(b bVar) {
        this.f71237a = bVar.f71263a;
        this.f71238b = bVar.f71264b;
        this.f71239c = io.odeeo.internal.s0.g0.normalizeLanguageCode(bVar.f71265c);
        this.f71240d = bVar.f71266d;
        this.f71241e = bVar.f71267e;
        int i10 = bVar.f71268f;
        this.f71242f = i10;
        int i11 = bVar.f71269g;
        this.f71243g = i11;
        this.f71244h = i11 != -1 ? i11 : i10;
        this.f71245i = bVar.f71270h;
        this.f71246j = bVar.f71271i;
        this.f71247k = bVar.f71272j;
        this.f71248l = bVar.f71273k;
        this.f71249m = bVar.f71274l;
        this.f71250n = bVar.f71275m == null ? Collections.emptyList() : bVar.f71275m;
        io.odeeo.internal.h.e eVar = bVar.f71276n;
        this.f71251o = eVar;
        this.f71252p = bVar.f71277o;
        this.f71253q = bVar.f71278p;
        this.f71254r = bVar.f71279q;
        this.f71255s = bVar.f71280r;
        this.f71256t = bVar.f71281s == -1 ? 0 : bVar.f71281s;
        this.f71257u = bVar.f71282t == -1.0f ? 1.0f : bVar.f71282t;
        this.f71258v = bVar.f71283u;
        this.f71259w = bVar.f71284v;
        this.f71260x = bVar.f71285w;
        this.f71261y = bVar.f71286x;
        this.f71262z = bVar.f71287y;
        this.A = bVar.f71288z;
        this.B = bVar.A == -1 ? 0 : bVar.A;
        this.C = bVar.B != -1 ? bVar.B : 0;
        this.D = bVar.C;
        if (bVar.D != 0 || eVar == null) {
            this.E = bVar.D;
        } else {
            this.E = 1;
        }
    }

    public static t a(Bundle bundle) {
        b bVar = new b();
        io.odeeo.internal.s0.c.ensureClassLoader(bundle);
        int i10 = 0;
        String string = bundle.getString(a(0));
        t tVar = G;
        bVar.setId((String) a(string, tVar.f71237a)).setLabel((String) a(bundle.getString(a(1)), tVar.f71238b)).setLanguage((String) a(bundle.getString(a(2)), tVar.f71239c)).setSelectionFlags(bundle.getInt(a(3), tVar.f71240d)).setRoleFlags(bundle.getInt(a(4), tVar.f71241e)).setAverageBitrate(bundle.getInt(a(5), tVar.f71242f)).setPeakBitrate(bundle.getInt(a(6), tVar.f71243g)).setCodecs((String) a(bundle.getString(a(7)), tVar.f71245i)).setMetadata((io.odeeo.internal.u.a) a((io.odeeo.internal.u.a) bundle.getParcelable(a(8)), tVar.f71246j)).setContainerMimeType((String) a(bundle.getString(a(9)), tVar.f71247k)).setSampleMimeType((String) a(bundle.getString(a(10)), tVar.f71248l)).setMaxInputSize(bundle.getInt(a(11), tVar.f71249m));
        ArrayList arrayList = new ArrayList();
        while (true) {
            byte[] byteArray = bundle.getByteArray(b(i10));
            if (byteArray == null) {
                b drmInitData = bVar.setInitializationData(arrayList).setDrmInitData((io.odeeo.internal.h.e) bundle.getParcelable(a(13)));
                String strA = a(14);
                t tVar2 = G;
                drmInitData.setSubsampleOffsetUs(bundle.getLong(strA, tVar2.f71252p)).setWidth(bundle.getInt(a(15), tVar2.f71253q)).setHeight(bundle.getInt(a(16), tVar2.f71254r)).setFrameRate(bundle.getFloat(a(17), tVar2.f71255s)).setRotationDegrees(bundle.getInt(a(18), tVar2.f71256t)).setPixelWidthHeightRatio(bundle.getFloat(a(19), tVar2.f71257u)).setProjectionData(bundle.getByteArray(a(20))).setStereoMode(bundle.getInt(a(21), tVar2.f71259w)).setColorInfo((io.odeeo.internal.t0.b) io.odeeo.internal.s0.c.fromNullableBundle(io.odeeo.internal.t0.b.f75140f, bundle.getBundle(a(22)))).setChannelCount(bundle.getInt(a(23), tVar2.f71261y)).setSampleRate(bundle.getInt(a(24), tVar2.f71262z)).setPcmEncoding(bundle.getInt(a(25), tVar2.A)).setEncoderDelay(bundle.getInt(a(26), tVar2.B)).setEncoderPadding(bundle.getInt(a(27), tVar2.C)).setAccessibilityChannel(bundle.getInt(a(28), tVar2.D)).setCryptoType(bundle.getInt(a(29), tVar2.E));
                return bVar.build();
            }
            arrayList.add(byteArray);
            i10++;
        }
    }

    @Deprecated
    public static t createVideoSampleFormat(@Nullable String str, @Nullable String str2, @Nullable String str3, int i10, int i11, int i12, int i13, float f10, @Nullable List<byte[]> list, int i14, float f11, @Nullable io.odeeo.internal.h.e eVar) {
        return new b().setId(str).setAverageBitrate(i10).setPeakBitrate(i10).setCodecs(str3).setSampleMimeType(str2).setMaxInputSize(i11).setInitializationData(list).setDrmInitData(eVar).setWidth(i12).setHeight(i13).setFrameRate(f10).setRotationDegrees(i14).setPixelWidthHeightRatio(f11).build();
    }

    @Deprecated
    public static t createAudioSampleFormat(@Nullable String str, @Nullable String str2, @Nullable String str3, int i10, int i11, int i12, int i13, int i14, @Nullable List<byte[]> list, @Nullable io.odeeo.internal.h.e eVar, int i15, @Nullable String str4) {
        return new b().setId(str).setLanguage(str4).setSelectionFlags(i15).setAverageBitrate(i10).setPeakBitrate(i10).setCodecs(str3).setSampleMimeType(str2).setMaxInputSize(i11).setInitializationData(list).setDrmInitData(eVar).setChannelCount(i12).setSampleRate(i13).setPcmEncoding(i14).build();
    }

    public static String a(int i10) {
        return Integer.toString(i10, 36);
    }
}
