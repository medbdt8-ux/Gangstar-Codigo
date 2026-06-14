package io.bidmachine.media3.common;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.google.common.math.DoubleMath;
import com.ironsource.C3411b4;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ads.core.data.model.exception.GatewayException;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.BundleCollectionUtil;
import io.bidmachine.media3.common.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes9.dex */
public final class Format {
    private static final Format P = new b().build();
    private static final String Q = Util.intToStringMaxRadix(0);
    private static final String R = Util.intToStringMaxRadix(1);
    private static final String S = Util.intToStringMaxRadix(2);
    private static final String T = Util.intToStringMaxRadix(3);
    private static final String U = Util.intToStringMaxRadix(4);
    private static final String V = Util.intToStringMaxRadix(5);
    private static final String W = Util.intToStringMaxRadix(6);
    private static final String X = Util.intToStringMaxRadix(7);
    private static final String Y = Util.intToStringMaxRadix(8);
    private static final String Z = Util.intToStringMaxRadix(9);

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static final String f57270a0 = Util.intToStringMaxRadix(10);

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final String f57271b0 = Util.intToStringMaxRadix(11);

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final String f57272c0 = Util.intToStringMaxRadix(12);

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final String f57273d0 = Util.intToStringMaxRadix(13);

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final String f57274e0 = Util.intToStringMaxRadix(14);

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final String f57275f0 = Util.intToStringMaxRadix(15);

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final String f57276g0 = Util.intToStringMaxRadix(16);

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final String f57277h0 = Util.intToStringMaxRadix(17);

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final String f57278i0 = Util.intToStringMaxRadix(18);

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final String f57279j0 = Util.intToStringMaxRadix(19);

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final String f57280k0 = Util.intToStringMaxRadix(20);

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final String f57281l0 = Util.intToStringMaxRadix(21);

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private static final String f57282m0 = Util.intToStringMaxRadix(22);

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private static final String f57283n0 = Util.intToStringMaxRadix(23);

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private static final String f57284o0 = Util.intToStringMaxRadix(24);

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final String f57285p0 = Util.intToStringMaxRadix(25);

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private static final String f57286q0 = Util.intToStringMaxRadix(26);

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private static final String f57287r0 = Util.intToStringMaxRadix(27);

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private static final String f57288s0 = Util.intToStringMaxRadix(28);

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private static final String f57289t0 = Util.intToStringMaxRadix(29);

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private static final String f57290u0 = Util.intToStringMaxRadix(30);

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private static final String f57291v0 = Util.intToStringMaxRadix(31);

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private static final String f57292w0 = Util.intToStringMaxRadix(32);

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private static final String f57293x0 = Util.intToStringMaxRadix(33);

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private static final String f57294y0 = Util.intToStringMaxRadix(34);
    public final byte[] A;
    public final int B;
    public final ColorInfo C;
    public final int D;
    public final int E;
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public final int J;
    public final int K;
    public final int L;
    public final int M;
    public final int N;
    private int O;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f57296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f57297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f57298d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f57299e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f57300f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f57301g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f57302h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f57303i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f57304j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f57305k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final r f57306l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object f57307m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f57308n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f57309o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f57310p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f57311q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final List f57312r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final DrmInitData f57313s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final long f57314t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f57315u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f57316v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f57317w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final float f57318x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f57319y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final float f57320z;

    public static final class b {
        private int A;
        private ColorInfo B;
        private int C;
        private int D;
        private int E;
        private int F;
        private int G;
        private int H;
        private int I;
        private int J;
        private int K;
        private int L;
        private int M;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f57321a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f57322b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List f57323c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f57324d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f57325e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f57326f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f57327g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f57328h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f57329i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f57330j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private r f57331k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private Object f57332l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private String f57333m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private String f57334n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f57335o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f57336p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private List f57337q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private DrmInitData f57338r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private long f57339s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private boolean f57340t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f57341u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f57342v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private float f57343w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private int f57344x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private float f57345y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private byte[] f57346z;

        public Format build() {
            return new Format(this);
        }

        public b setAccessibilityChannel(int i10) {
            this.I = i10;
            return this;
        }

        public b setAuxiliaryTrackType(int i10) {
            this.f57327g = i10;
            return this;
        }

        public b setAverageBitrate(int i10) {
            this.f57328h = i10;
            return this;
        }

        public b setChannelCount(int i10) {
            this.D = i10;
            return this;
        }

        public b setCodecs(@Nullable String str) {
            this.f57330j = str;
            return this;
        }

        public b setColorInfo(@Nullable ColorInfo colorInfo) {
            this.B = colorInfo;
            return this;
        }

        public b setContainerMimeType(@Nullable String str) {
            this.f57333m = MimeTypes.normalizeMimeType(str);
            return this;
        }

        public b setCryptoType(int i10) {
            this.M = i10;
            return this;
        }

        public b setCueReplacementBehavior(int i10) {
            this.J = i10;
            return this;
        }

        public b setCustomData(@Nullable Object obj) {
            this.f57332l = obj;
            return this;
        }

        public b setDrmInitData(@Nullable DrmInitData drmInitData) {
            this.f57338r = drmInitData;
            return this;
        }

        public b setEncoderDelay(int i10) {
            this.G = i10;
            return this;
        }

        public b setEncoderPadding(int i10) {
            this.H = i10;
            return this;
        }

        public b setFrameRate(float f10) {
            this.f57343w = f10;
            return this;
        }

        public b setHasPrerollSamples(boolean z10) {
            this.f57340t = z10;
            return this;
        }

        public b setHeight(int i10) {
            this.f57342v = i10;
            return this;
        }

        public b setId(@Nullable String str) {
            this.f57321a = str;
            return this;
        }

        public b setInitializationData(@Nullable List<byte[]> list) {
            this.f57337q = list;
            return this;
        }

        public b setLabel(@Nullable String str) {
            this.f57322b = str;
            return this;
        }

        public b setLabels(List<Label> list) {
            this.f57323c = ImmutableList.copyOf((Collection) list);
            return this;
        }

        public b setLanguage(@Nullable String str) {
            this.f57324d = str;
            return this;
        }

        public b setMaxInputSize(int i10) {
            this.f57335o = i10;
            return this;
        }

        public b setMaxNumReorderSamples(int i10) {
            this.f57336p = i10;
            return this;
        }

        public b setMaxSubLayers(int i10) {
            this.C = i10;
            return this;
        }

        public b setMetadata(@Nullable r rVar) {
            this.f57331k = rVar;
            return this;
        }

        public b setPcmEncoding(int i10) {
            this.F = i10;
            return this;
        }

        public b setPeakBitrate(int i10) {
            this.f57329i = i10;
            return this;
        }

        public b setPixelWidthHeightRatio(float f10) {
            this.f57345y = f10;
            return this;
        }

        public b setProjectionData(@Nullable byte[] bArr) {
            this.f57346z = bArr;
            return this;
        }

        public b setRoleFlags(int i10) {
            this.f57326f = i10;
            return this;
        }

        public b setRotationDegrees(int i10) {
            this.f57344x = i10;
            return this;
        }

        public b setSampleMimeType(@Nullable String str) {
            this.f57334n = MimeTypes.normalizeMimeType(str);
            return this;
        }

        public b setSampleRate(int i10) {
            this.E = i10;
            return this;
        }

        public b setSelectionFlags(int i10) {
            this.f57325e = i10;
            return this;
        }

        public b setStereoMode(int i10) {
            this.A = i10;
            return this;
        }

        public b setSubsampleOffsetUs(long j10) {
            this.f57339s = j10;
            return this;
        }

        public b setTileCountHorizontal(int i10) {
            this.K = i10;
            return this;
        }

        public b setTileCountVertical(int i10) {
            this.L = i10;
            return this;
        }

        public b setWidth(int i10) {
            this.f57341u = i10;
            return this;
        }

        public b() {
            this.f57323c = ImmutableList.of();
            this.f57328h = -1;
            this.f57329i = -1;
            this.f57335o = -1;
            this.f57336p = -1;
            this.f57339s = Long.MAX_VALUE;
            this.f57341u = -1;
            this.f57342v = -1;
            this.f57343w = -1.0f;
            this.f57345y = 1.0f;
            this.A = -1;
            this.C = -1;
            this.D = -1;
            this.E = -1;
            this.F = -1;
            this.I = -1;
            this.J = 1;
            this.K = -1;
            this.L = -1;
            this.M = 0;
            this.f57327g = 0;
        }

        public b setId(int i10) {
            this.f57321a = Integer.toString(i10);
            return this;
        }

        private b(Format format) {
            this.f57321a = format.f57295a;
            this.f57322b = format.f57296b;
            this.f57323c = format.f57297c;
            this.f57324d = format.f57298d;
            this.f57325e = format.f57299e;
            this.f57326f = format.f57300f;
            this.f57328h = format.f57302h;
            this.f57329i = format.f57303i;
            this.f57330j = format.f57305k;
            this.f57331k = format.f57306l;
            this.f57332l = format.f57307m;
            this.f57333m = format.f57308n;
            this.f57334n = format.f57309o;
            this.f57335o = format.f57310p;
            this.f57336p = format.f57311q;
            this.f57337q = format.f57312r;
            this.f57338r = format.f57313s;
            this.f57339s = format.f57314t;
            this.f57340t = format.f57315u;
            this.f57341u = format.f57316v;
            this.f57342v = format.f57317w;
            this.f57343w = format.f57318x;
            this.f57344x = format.f57319y;
            this.f57345y = format.f57320z;
            this.f57346z = format.A;
            this.A = format.B;
            this.B = format.C;
            this.C = format.D;
            this.D = format.E;
            this.E = format.F;
            this.F = format.G;
            this.G = format.H;
            this.H = format.I;
            this.I = format.J;
            this.J = format.K;
            this.K = format.L;
            this.L = format.M;
            this.M = format.N;
        }
    }

    private static Object b(Object obj, Object obj2) {
        return obj != null ? obj : obj2;
    }

    private static String c(List list, String str) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Label label = (Label) it.next();
            if (TextUtils.equals(label.f57353a, str)) {
                return label.f57354b;
            }
        }
        return ((Label) list.get(0)).f57354b;
    }

    private static boolean d(b bVar) {
        if (bVar.f57323c.isEmpty() && bVar.f57322b == null) {
            return true;
        }
        for (int i10 = 0; i10 < bVar.f57323c.size(); i10++) {
            if (((Label) bVar.f57323c.get(i10)).f57354b.equals(bVar.f57322b)) {
                return true;
            }
        }
        return false;
    }

    private static String e(int i10) {
        return f57272c0 + "_" + Integer.toString(i10, 36);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String f(Label label) {
        return label.f57353a + ": " + label.f57354b;
    }

    public static Format fromBundle(Bundle bundle) {
        b bVar = new b();
        BundleCollectionUtil.ensureClassLoader(bundle);
        String string = bundle.getString(Q);
        Format format = P;
        bVar.setId((String) b(string, format.f57295a)).setLabel((String) b(bundle.getString(R), format.f57296b));
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f57292w0);
        bVar.setLabels(parcelableArrayList == null ? ImmutableList.of() : BundleCollectionUtil.fromBundleList(new com.google.common.base.d() { // from class: io.bidmachine.media3.common.k
            @Override // com.google.common.base.d
            public final Object apply(Object obj) {
                return Label.fromBundle((Bundle) obj);
            }
        }, parcelableArrayList)).setLanguage((String) b(bundle.getString(S), format.f57298d)).setSelectionFlags(bundle.getInt(T, format.f57299e)).setRoleFlags(bundle.getInt(U, format.f57300f)).setAuxiliaryTrackType(bundle.getInt(f57293x0, format.f57301g)).setAverageBitrate(bundle.getInt(V, format.f57302h)).setPeakBitrate(bundle.getInt(W, format.f57303i)).setCodecs((String) b(bundle.getString(X), format.f57305k)).setContainerMimeType((String) b(bundle.getString(Z), format.f57308n)).setSampleMimeType((String) b(bundle.getString(f57270a0), format.f57309o)).setMaxInputSize(bundle.getInt(f57271b0, format.f57310p));
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (true) {
            byte[] byteArray = bundle.getByteArray(e(i10));
            if (byteArray == null) {
                break;
            }
            arrayList.add(byteArray);
            i10++;
        }
        b drmInitData = bVar.setInitializationData(arrayList).setDrmInitData((DrmInitData) bundle.getParcelable(f57273d0));
        String str = f57274e0;
        Format format2 = P;
        drmInitData.setSubsampleOffsetUs(bundle.getLong(str, format2.f57314t)).setWidth(bundle.getInt(f57275f0, format2.f57316v)).setHeight(bundle.getInt(f57276g0, format2.f57317w)).setFrameRate(bundle.getFloat(f57277h0, format2.f57318x)).setRotationDegrees(bundle.getInt(f57278i0, format2.f57319y)).setPixelWidthHeightRatio(bundle.getFloat(f57279j0, format2.f57320z)).setProjectionData(bundle.getByteArray(f57280k0)).setStereoMode(bundle.getInt(f57281l0, format2.B)).setMaxSubLayers(bundle.getInt(f57294y0, format2.D));
        Bundle bundle2 = bundle.getBundle(f57282m0);
        if (bundle2 != null) {
            bVar.setColorInfo(ColorInfo.fromBundle(bundle2));
        }
        bVar.setChannelCount(bundle.getInt(f57283n0, format2.E)).setSampleRate(bundle.getInt(f57284o0, format2.F)).setPcmEncoding(bundle.getInt(f57285p0, format2.G)).setEncoderDelay(bundle.getInt(f57286q0, format2.H)).setEncoderPadding(bundle.getInt(f57287r0, format2.I)).setAccessibilityChannel(bundle.getInt(f57288s0, format2.J)).setTileCountHorizontal(bundle.getInt(f57290u0, format2.L)).setTileCountVertical(bundle.getInt(f57291v0, format2.M)).setCryptoType(bundle.getInt(f57289t0, format2.N));
        return bVar.build();
    }

    public static String toLogString(@Nullable Format format) {
        if (format == null) {
            return "null";
        }
        Joiner joinerOn = Joiner.on(',');
        StringBuilder sb2 = new StringBuilder();
        sb2.append("id=");
        sb2.append(format.f57295a);
        sb2.append(", mimeType=");
        sb2.append(format.f57309o);
        if (format.f57308n != null) {
            sb2.append(", container=");
            sb2.append(format.f57308n);
        }
        if (format.f57304j != -1) {
            sb2.append(", bitrate=");
            sb2.append(format.f57304j);
        }
        if (format.f57305k != null) {
            sb2.append(", codecs=");
            sb2.append(format.f57305k);
        }
        if (format.f57313s != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i10 = 0;
            while (true) {
                DrmInitData drmInitData = format.f57313s;
                if (i10 >= drmInitData.f57264e) {
                    break;
                }
                UUID uuid = drmInitData.get(i10).f57266b;
                if (uuid.equals(C.f57223b)) {
                    linkedHashSet.add("cenc");
                } else if (uuid.equals(C.f57224c)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(C.f57226e)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(C.f57225d)) {
                    linkedHashSet.add("widevine");
                } else if (uuid.equals(C.f57222a)) {
                    linkedHashSet.add(GatewayException.GATEWAY_RESPONSE_DEPTH_UNIVERSAL);
                } else {
                    linkedHashSet.add("unknown (" + uuid + ")");
                }
                i10++;
            }
            sb2.append(", drm=[");
            joinerOn.appendTo(sb2, (Iterable<? extends Object>) linkedHashSet);
            sb2.append(']');
        }
        if (format.f57316v != -1 && format.f57317w != -1) {
            sb2.append(", res=");
            sb2.append(format.f57316v);
            sb2.append("x");
            sb2.append(format.f57317w);
        }
        if (!DoubleMath.fuzzyEquals(format.f57320z, 1.0d, 0.001d)) {
            sb2.append(", par=");
            sb2.append(Util.formatInvariant("%.3f", Float.valueOf(format.f57320z)));
        }
        ColorInfo colorInfo = format.C;
        if (colorInfo != null && colorInfo.isValid()) {
            sb2.append(", color=");
            sb2.append(format.C.toLogString());
        }
        if (format.f57318x != -1.0f) {
            sb2.append(", fps=");
            sb2.append(format.f57318x);
        }
        if (format.D != -1) {
            sb2.append(", maxSubLayers=");
            sb2.append(format.D);
        }
        if (format.E != -1) {
            sb2.append(", channels=");
            sb2.append(format.E);
        }
        if (format.F != -1) {
            sb2.append(", sample_rate=");
            sb2.append(format.F);
        }
        if (format.f57298d != null) {
            sb2.append(", language=");
            sb2.append(format.f57298d);
        }
        if (!format.f57297c.isEmpty()) {
            sb2.append(", labels=[");
            joinerOn.appendTo(sb2, (Iterable<? extends Object>) Lists.transform(format.f57297c, new com.google.common.base.d() { // from class: io.bidmachine.media3.common.l
                @Override // com.google.common.base.d
                public final Object apply(Object obj) {
                    return Format.f((Label) obj);
                }
            }));
            sb2.append(C3411b4.j.f36702e);
        }
        if (format.f57299e != 0) {
            sb2.append(", selectionFlags=[");
            joinerOn.appendTo(sb2, (Iterable<? extends Object>) Util.getSelectionFlagStrings(format.f57299e));
            sb2.append(C3411b4.j.f36702e);
        }
        if (format.f57300f != 0) {
            sb2.append(", roleFlags=[");
            joinerOn.appendTo(sb2, (Iterable<? extends Object>) Util.getRoleFlagStrings(format.f57300f));
            sb2.append(C3411b4.j.f36702e);
        }
        if (format.f57307m != null) {
            sb2.append(", customData=");
            sb2.append(format.f57307m);
        }
        if ((format.f57300f & 32768) != 0) {
            sb2.append(", auxiliaryTrackType=");
            sb2.append(Util.getAuxiliaryTrackTypeString(format.f57301g));
        }
        return sb2.toString();
    }

    public b buildUpon() {
        return new b();
    }

    public Format copyWithCryptoType(int i10) {
        return buildUpon().setCryptoType(i10).build();
    }

    public boolean equals(@Nullable Object obj) {
        int i10;
        if (this == obj) {
            return true;
        }
        if (obj == null || Format.class != obj.getClass()) {
            return false;
        }
        Format format = (Format) obj;
        int i11 = this.O;
        if (i11 == 0 || (i10 = format.O) == 0 || i11 == i10) {
            return this.f57299e == format.f57299e && this.f57300f == format.f57300f && this.f57301g == format.f57301g && this.f57302h == format.f57302h && this.f57303i == format.f57303i && this.f57310p == format.f57310p && this.f57314t == format.f57314t && this.f57316v == format.f57316v && this.f57317w == format.f57317w && this.f57319y == format.f57319y && this.B == format.B && this.D == format.D && this.E == format.E && this.F == format.F && this.G == format.G && this.H == format.H && this.I == format.I && this.J == format.J && this.L == format.L && this.M == format.M && this.N == format.N && Float.compare(this.f57318x, format.f57318x) == 0 && Float.compare(this.f57320z, format.f57320z) == 0 && Objects.equals(this.f57295a, format.f57295a) && Objects.equals(this.f57296b, format.f57296b) && this.f57297c.equals(format.f57297c) && Objects.equals(this.f57305k, format.f57305k) && Objects.equals(this.f57308n, format.f57308n) && Objects.equals(this.f57309o, format.f57309o) && Objects.equals(this.f57298d, format.f57298d) && Arrays.equals(this.A, format.A) && Objects.equals(this.f57306l, format.f57306l) && Objects.equals(this.C, format.C) && Objects.equals(this.f57313s, format.f57313s) && initializationDataEquals(format) && Objects.equals(this.f57307m, format.f57307m);
        }
        return false;
    }

    public int getPixelCount() {
        int i10;
        int i11 = this.f57316v;
        if (i11 == -1 || (i10 = this.f57317w) == -1) {
            return -1;
        }
        return i11 * i10;
    }

    public int hashCode() {
        if (this.O == 0) {
            String str = this.f57295a;
            int iHashCode = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f57296b;
            int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f57297c.hashCode()) * 31;
            String str3 = this.f57298d;
            int iHashCode3 = (((((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f57299e) * 31) + this.f57300f) * 31) + this.f57301g) * 31) + this.f57302h) * 31) + this.f57303i) * 31;
            String str4 = this.f57305k;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            r rVar = this.f57306l;
            int iHashCode5 = (iHashCode4 + (rVar == null ? 0 : rVar.hashCode())) * 31;
            Object obj = this.f57307m;
            int iHashCode6 = (iHashCode5 + (obj == null ? 0 : obj.hashCode())) * 31;
            String str5 = this.f57308n;
            int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.f57309o;
            this.O = ((((((((((((((((((((((((((((((((((((iHashCode7 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.f57310p) * 31) + ((int) this.f57314t)) * 31) + this.f57316v) * 31) + this.f57317w) * 31) + Float.floatToIntBits(this.f57318x)) * 31) + this.f57319y) * 31) + Float.floatToIntBits(this.f57320z)) * 31) + this.B) * 31) + this.D) * 31) + this.E) * 31) + this.F) * 31) + this.G) * 31) + this.H) * 31) + this.I) * 31) + this.J) * 31) + this.L) * 31) + this.M) * 31) + this.N;
        }
        return this.O;
    }

    public boolean initializationDataEquals(Format format) {
        if (this.f57312r.size() != format.f57312r.size()) {
            return false;
        }
        for (int i10 = 0; i10 < this.f57312r.size(); i10++) {
            if (!Arrays.equals((byte[]) this.f57312r.get(i10), (byte[]) format.f57312r.get(i10))) {
                return false;
            }
        }
        return true;
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putString(Q, this.f57295a);
        bundle.putString(R, this.f57296b);
        bundle.putParcelableArrayList(f57292w0, BundleCollectionUtil.toBundleArrayList(this.f57297c, new com.google.common.base.d() { // from class: io.bidmachine.media3.common.m
            @Override // com.google.common.base.d
            public final Object apply(Object obj) {
                return ((Label) obj).toBundle();
            }
        }));
        bundle.putString(S, this.f57298d);
        bundle.putInt(T, this.f57299e);
        bundle.putInt(U, this.f57300f);
        int i10 = this.f57301g;
        if (i10 != P.f57301g) {
            bundle.putInt(f57293x0, i10);
        }
        bundle.putInt(V, this.f57302h);
        bundle.putInt(W, this.f57303i);
        bundle.putString(X, this.f57305k);
        bundle.putString(Z, this.f57308n);
        bundle.putString(f57270a0, this.f57309o);
        bundle.putInt(f57271b0, this.f57310p);
        for (int i11 = 0; i11 < this.f57312r.size(); i11++) {
            bundle.putByteArray(e(i11), (byte[]) this.f57312r.get(i11));
        }
        bundle.putParcelable(f57273d0, this.f57313s);
        bundle.putLong(f57274e0, this.f57314t);
        bundle.putInt(f57275f0, this.f57316v);
        bundle.putInt(f57276g0, this.f57317w);
        bundle.putFloat(f57277h0, this.f57318x);
        bundle.putInt(f57278i0, this.f57319y);
        bundle.putFloat(f57279j0, this.f57320z);
        bundle.putByteArray(f57280k0, this.A);
        bundle.putInt(f57281l0, this.B);
        ColorInfo colorInfo = this.C;
        if (colorInfo != null) {
            bundle.putBundle(f57282m0, colorInfo.toBundle());
        }
        bundle.putInt(f57294y0, this.D);
        bundle.putInt(f57283n0, this.E);
        bundle.putInt(f57284o0, this.F);
        bundle.putInt(f57285p0, this.G);
        bundle.putInt(f57286q0, this.H);
        bundle.putInt(f57287r0, this.I);
        bundle.putInt(f57288s0, this.J);
        bundle.putInt(f57290u0, this.L);
        bundle.putInt(f57291v0, this.M);
        bundle.putInt(f57289t0, this.N);
        return bundle;
    }

    public String toString() {
        return "Format(" + this.f57295a + ", " + this.f57296b + ", " + this.f57308n + ", " + this.f57309o + ", " + this.f57305k + ", " + this.f57304j + ", " + this.f57298d + ", [" + this.f57316v + ", " + this.f57317w + ", " + this.f57318x + ", " + this.C + "], [" + this.E + ", " + this.F + "])";
    }

    public Format withManifestFormatInfo(Format format) {
        String str;
        if (this == format) {
            return this;
        }
        int trackType = MimeTypes.getTrackType(this.f57309o);
        String str2 = format.f57295a;
        int i10 = format.L;
        int i11 = format.M;
        String str3 = format.f57296b;
        if (str3 == null) {
            str3 = this.f57296b;
        }
        List<Label> list = !format.f57297c.isEmpty() ? format.f57297c : this.f57297c;
        String str4 = this.f57298d;
        if ((trackType == 3 || trackType == 1) && (str = format.f57298d) != null) {
            str4 = str;
        }
        int i12 = this.f57302h;
        if (i12 == -1) {
            i12 = format.f57302h;
        }
        int i13 = this.f57303i;
        if (i13 == -1) {
            i13 = format.f57303i;
        }
        String str5 = this.f57305k;
        if (str5 == null) {
            String codecsOfType = Util.getCodecsOfType(format.f57305k, trackType);
            if (Util.splitCodecs(codecsOfType).length == 1) {
                str5 = codecsOfType;
            }
        }
        r rVar = this.f57306l;
        r rVarCopyWithAppendedEntriesFrom = rVar == null ? format.f57306l : rVar.copyWithAppendedEntriesFrom(format.f57306l);
        float f10 = this.f57318x;
        if (f10 == -1.0f && trackType == 2) {
            f10 = format.f57318x;
        }
        return buildUpon().setId(str2).setLabel(str3).setLabels(list).setLanguage(str4).setSelectionFlags(this.f57299e | format.f57299e).setRoleFlags(this.f57300f | format.f57300f).setAverageBitrate(i12).setPeakBitrate(i13).setCodecs(str5).setMetadata(rVarCopyWithAppendedEntriesFrom).setDrmInitData(DrmInitData.createSessionCreationData(format.f57313s, this.f57313s)).setFrameRate(f10).setTileCountHorizontal(i10).setTileCountVertical(i11).build();
    }

    private Format(b bVar) {
        this.f57295a = bVar.f57321a;
        String strNormalizeLanguageCode = Util.normalizeLanguageCode(bVar.f57324d);
        this.f57298d = strNormalizeLanguageCode;
        if (bVar.f57323c.isEmpty() && bVar.f57322b != null) {
            this.f57297c = ImmutableList.of(new Label(strNormalizeLanguageCode, bVar.f57322b));
            this.f57296b = bVar.f57322b;
        } else if (bVar.f57323c.isEmpty() || bVar.f57322b != null) {
            Assertions.checkState(d(bVar));
            this.f57297c = bVar.f57323c;
            this.f57296b = bVar.f57322b;
        } else {
            this.f57297c = bVar.f57323c;
            this.f57296b = c(bVar.f57323c, strNormalizeLanguageCode);
        }
        this.f57299e = bVar.f57325e;
        Assertions.checkState(bVar.f57327g == 0 || (bVar.f57326f & 32768) != 0, "Auxiliary track type must only be set to a value other than AUXILIARY_TRACK_TYPE_UNDEFINED only when ROLE_FLAG_AUXILIARY is set");
        this.f57300f = bVar.f57326f;
        this.f57301g = bVar.f57327g;
        int i10 = bVar.f57328h;
        this.f57302h = i10;
        int i11 = bVar.f57329i;
        this.f57303i = i11;
        this.f57304j = i11 != -1 ? i11 : i10;
        this.f57305k = bVar.f57330j;
        this.f57306l = bVar.f57331k;
        this.f57307m = bVar.f57332l;
        this.f57308n = bVar.f57333m;
        this.f57309o = bVar.f57334n;
        this.f57310p = bVar.f57335o;
        this.f57311q = bVar.f57336p;
        this.f57312r = bVar.f57337q == null ? Collections.emptyList() : bVar.f57337q;
        DrmInitData drmInitData = bVar.f57338r;
        this.f57313s = drmInitData;
        this.f57314t = bVar.f57339s;
        this.f57315u = bVar.f57340t;
        this.f57316v = bVar.f57341u;
        this.f57317w = bVar.f57342v;
        this.f57318x = bVar.f57343w;
        this.f57319y = bVar.f57344x == -1 ? 0 : bVar.f57344x;
        this.f57320z = bVar.f57345y == -1.0f ? 1.0f : bVar.f57345y;
        this.A = bVar.f57346z;
        this.B = bVar.A;
        this.C = bVar.B;
        this.D = bVar.C;
        this.E = bVar.D;
        this.F = bVar.E;
        this.G = bVar.F;
        this.H = bVar.G == -1 ? 0 : bVar.G;
        this.I = bVar.H != -1 ? bVar.H : 0;
        this.J = bVar.I;
        this.K = bVar.J;
        this.L = bVar.K;
        this.M = bVar.L;
        if (bVar.M != 0 || drmInitData == null) {
            this.N = bVar.M;
        } else {
            this.N = 1;
        }
    }
}
