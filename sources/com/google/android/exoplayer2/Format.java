package com.google.android.exoplayer2;

import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.facebook.share.internal.ShareConstants;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.BundleableUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.ColorInfo;
import com.google.common.base.Joiner;
import com.ironsource.C3411b4;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ads.BuildConfig;
import com.unity3d.ads.core.data.model.exception.GatewayException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public final class Format implements g {
    private static final Format H = new b().build();
    public static final g.a I = new g.a() { // from class: com.google.android.exoplayer2.c2
        @Override // com.google.android.exoplayer2.g.a
        public final g fromBundle(Bundle bundle) {
            return Format.c(bundle);
        }
    };
    public final int A;
    public final int B;
    public final int C;
    public final int D;
    public final int E;
    public final int F;
    private int G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f21088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f21089c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f21090e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f21091f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f21092g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f21093h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f21094i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f21095j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Metadata f21096k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f21097l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f21098m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f21099n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final List f21100o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final DrmInitData f21101p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final long f21102q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f21103r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f21104s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final float f21105t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f21106u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final float f21107v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final byte[] f21108w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f21109x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ColorInfo f21110y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f21111z;

    public static final class b {
        private int A;
        private int B;
        private int C;
        private int D;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f21112a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f21113b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f21114c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f21115d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f21116e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f21117f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f21118g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f21119h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Metadata f21120i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f21121j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private String f21122k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f21123l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private List f21124m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private DrmInitData f21125n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private long f21126o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f21127p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f21128q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private float f21129r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f21130s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private float f21131t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private byte[] f21132u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f21133v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private ColorInfo f21134w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private int f21135x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private int f21136y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private int f21137z;

        public Format build() {
            return new Format(this);
        }

        public b setAccessibilityChannel(int i10) {
            this.C = i10;
            return this;
        }

        public b setAverageBitrate(int i10) {
            this.f21117f = i10;
            return this;
        }

        public b setChannelCount(int i10) {
            this.f21135x = i10;
            return this;
        }

        public b setCodecs(@Nullable String str) {
            this.f21119h = str;
            return this;
        }

        public b setColorInfo(@Nullable ColorInfo colorInfo) {
            this.f21134w = colorInfo;
            return this;
        }

        public b setContainerMimeType(@Nullable String str) {
            this.f21121j = str;
            return this;
        }

        public b setCryptoType(int i10) {
            this.D = i10;
            return this;
        }

        public b setDrmInitData(@Nullable DrmInitData drmInitData) {
            this.f21125n = drmInitData;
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
            this.f21129r = f10;
            return this;
        }

        public b setHeight(int i10) {
            this.f21128q = i10;
            return this;
        }

        public b setId(@Nullable String str) {
            this.f21112a = str;
            return this;
        }

        public b setInitializationData(@Nullable List<byte[]> list) {
            this.f21124m = list;
            return this;
        }

        public b setLabel(@Nullable String str) {
            this.f21113b = str;
            return this;
        }

        public b setLanguage(@Nullable String str) {
            this.f21114c = str;
            return this;
        }

        public b setMaxInputSize(int i10) {
            this.f21123l = i10;
            return this;
        }

        public b setMetadata(@Nullable Metadata metadata) {
            this.f21120i = metadata;
            return this;
        }

        public b setPcmEncoding(int i10) {
            this.f21137z = i10;
            return this;
        }

        public b setPeakBitrate(int i10) {
            this.f21118g = i10;
            return this;
        }

        public b setPixelWidthHeightRatio(float f10) {
            this.f21131t = f10;
            return this;
        }

        public b setProjectionData(@Nullable byte[] bArr) {
            this.f21132u = bArr;
            return this;
        }

        public b setRoleFlags(int i10) {
            this.f21116e = i10;
            return this;
        }

        public b setRotationDegrees(int i10) {
            this.f21130s = i10;
            return this;
        }

        public b setSampleMimeType(@Nullable String str) {
            this.f21122k = str;
            return this;
        }

        public b setSampleRate(int i10) {
            this.f21136y = i10;
            return this;
        }

        public b setSelectionFlags(int i10) {
            this.f21115d = i10;
            return this;
        }

        public b setStereoMode(int i10) {
            this.f21133v = i10;
            return this;
        }

        public b setSubsampleOffsetUs(long j10) {
            this.f21126o = j10;
            return this;
        }

        public b setWidth(int i10) {
            this.f21127p = i10;
            return this;
        }

        public b() {
            this.f21117f = -1;
            this.f21118g = -1;
            this.f21123l = -1;
            this.f21126o = Long.MAX_VALUE;
            this.f21127p = -1;
            this.f21128q = -1;
            this.f21129r = -1.0f;
            this.f21131t = 1.0f;
            this.f21133v = -1;
            this.f21135x = -1;
            this.f21136y = -1;
            this.f21137z = -1;
            this.C = -1;
            this.D = 0;
        }

        public b setId(int i10) {
            this.f21112a = Integer.toString(i10);
            return this;
        }

        private b(Format format) {
            this.f21112a = format.f21087a;
            this.f21113b = format.f21088b;
            this.f21114c = format.f21089c;
            this.f21115d = format.f21090e;
            this.f21116e = format.f21091f;
            this.f21117f = format.f21092g;
            this.f21118g = format.f21093h;
            this.f21119h = format.f21095j;
            this.f21120i = format.f21096k;
            this.f21121j = format.f21097l;
            this.f21122k = format.f21098m;
            this.f21123l = format.f21099n;
            this.f21124m = format.f21100o;
            this.f21125n = format.f21101p;
            this.f21126o = format.f21102q;
            this.f21127p = format.f21103r;
            this.f21128q = format.f21104s;
            this.f21129r = format.f21105t;
            this.f21130s = format.f21106u;
            this.f21131t = format.f21107v;
            this.f21132u = format.f21108w;
            this.f21133v = format.f21109x;
            this.f21134w = format.f21110y;
            this.f21135x = format.f21111z;
            this.f21136y = format.A;
            this.f21137z = format.B;
            this.A = format.C;
            this.B = format.D;
            this.C = format.E;
            this.D = format.F;
        }
    }

    private static Object b(Object obj, Object obj2) {
        return obj != null ? obj : obj2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Format c(Bundle bundle) {
        b bVar = new b();
        BundleableUtil.ensureClassLoader(bundle);
        int i10 = 0;
        String string = bundle.getString(d(0));
        Format format = H;
        bVar.setId((String) b(string, format.f21087a)).setLabel((String) b(bundle.getString(d(1)), format.f21088b)).setLanguage((String) b(bundle.getString(d(2)), format.f21089c)).setSelectionFlags(bundle.getInt(d(3), format.f21090e)).setRoleFlags(bundle.getInt(d(4), format.f21091f)).setAverageBitrate(bundle.getInt(d(5), format.f21092g)).setPeakBitrate(bundle.getInt(d(6), format.f21093h)).setCodecs((String) b(bundle.getString(d(7)), format.f21095j)).setMetadata((Metadata) b((Metadata) bundle.getParcelable(d(8)), format.f21096k)).setContainerMimeType((String) b(bundle.getString(d(9)), format.f21097l)).setSampleMimeType((String) b(bundle.getString(d(10)), format.f21098m)).setMaxInputSize(bundle.getInt(d(11), format.f21099n));
        ArrayList arrayList = new ArrayList();
        while (true) {
            byte[] byteArray = bundle.getByteArray(e(i10));
            if (byteArray == null) {
                break;
            }
            arrayList.add(byteArray);
            i10++;
        }
        b drmInitData = bVar.setInitializationData(arrayList).setDrmInitData((DrmInitData) bundle.getParcelable(d(13)));
        String strD = d(14);
        Format format2 = H;
        drmInitData.setSubsampleOffsetUs(bundle.getLong(strD, format2.f21102q)).setWidth(bundle.getInt(d(15), format2.f21103r)).setHeight(bundle.getInt(d(16), format2.f21104s)).setFrameRate(bundle.getFloat(d(17), format2.f21105t)).setRotationDegrees(bundle.getInt(d(18), format2.f21106u)).setPixelWidthHeightRatio(bundle.getFloat(d(19), format2.f21107v)).setProjectionData(bundle.getByteArray(d(20))).setStereoMode(bundle.getInt(d(21), format2.f21109x));
        Bundle bundle2 = bundle.getBundle(d(22));
        if (bundle2 != null) {
            bVar.setColorInfo((ColorInfo) ColorInfo.f25396h.fromBundle(bundle2));
        }
        bVar.setChannelCount(bundle.getInt(d(23), format2.f21111z)).setSampleRate(bundle.getInt(d(24), format2.A)).setPcmEncoding(bundle.getInt(d(25), format2.B)).setEncoderDelay(bundle.getInt(d(26), format2.C)).setEncoderPadding(bundle.getInt(d(27), format2.D)).setAccessibilityChannel(bundle.getInt(d(28), format2.E)).setCryptoType(bundle.getInt(d(29), format2.F));
        return bVar.build();
    }

    @Deprecated
    public static Format createAudioSampleFormat(@Nullable String str, @Nullable String str2, @Nullable String str3, int i10, int i11, int i12, int i13, @Nullable List<byte[]> list, @Nullable DrmInitData drmInitData, int i14, @Nullable String str4) {
        return new b().setId(str).setLanguage(str4).setSelectionFlags(i14).setAverageBitrate(i10).setPeakBitrate(i10).setCodecs(str3).setSampleMimeType(str2).setMaxInputSize(i11).setInitializationData(list).setDrmInitData(drmInitData).setChannelCount(i12).setSampleRate(i13).build();
    }

    @Deprecated
    public static Format createContainerFormat(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, int i10, int i11, int i12, @Nullable String str6) {
        return new b().setId(str).setLabel(str2).setLanguage(str6).setSelectionFlags(i11).setRoleFlags(i12).setAverageBitrate(i10).setPeakBitrate(i10).setCodecs(str5).setContainerMimeType(str3).setSampleMimeType(str4).build();
    }

    @Deprecated
    public static Format createSampleFormat(@Nullable String str, @Nullable String str2) {
        return new b().setId(str).setSampleMimeType(str2).build();
    }

    @Deprecated
    public static Format createVideoSampleFormat(@Nullable String str, @Nullable String str2, @Nullable String str3, int i10, int i11, int i12, int i13, float f10, @Nullable List<byte[]> list, @Nullable DrmInitData drmInitData) {
        return new b().setId(str).setAverageBitrate(i10).setPeakBitrate(i10).setCodecs(str3).setSampleMimeType(str2).setMaxInputSize(i11).setInitializationData(list).setDrmInitData(drmInitData).setWidth(i12).setHeight(i13).setFrameRate(f10).build();
    }

    private static String d(int i10) {
        return Integer.toString(i10, 36);
    }

    private static String e(int i10) {
        return d(12) + "_" + Integer.toString(i10, 36);
    }

    public static String toLogString(@Nullable Format format) {
        if (format == null) {
            return "null";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("id=");
        sb2.append(format.f21087a);
        sb2.append(", mimeType=");
        sb2.append(format.f21098m);
        if (format.f21094i != -1) {
            sb2.append(", bitrate=");
            sb2.append(format.f21094i);
        }
        if (format.f21095j != null) {
            sb2.append(", codecs=");
            sb2.append(format.f21095j);
        }
        if (format.f21101p != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i10 = 0;
            while (true) {
                DrmInitData drmInitData = format.f21101p;
                if (i10 >= drmInitData.f21860e) {
                    break;
                }
                UUID uuid = drmInitData.get(i10).f21862b;
                if (uuid.equals(C.f21023b)) {
                    linkedHashSet.add("cenc");
                } else if (uuid.equals(C.f21024c)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(C.f21026e)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(C.f21025d)) {
                    linkedHashSet.add("widevine");
                } else if (uuid.equals(C.f21022a)) {
                    linkedHashSet.add(GatewayException.GATEWAY_RESPONSE_DEPTH_UNIVERSAL);
                } else {
                    linkedHashSet.add("unknown (" + uuid + ")");
                }
                i10++;
            }
            sb2.append(", drm=[");
            Joiner.on(',').appendTo(sb2, (Iterable<? extends Object>) linkedHashSet);
            sb2.append(']');
        }
        if (format.f21103r != -1 && format.f21104s != -1) {
            sb2.append(", res=");
            sb2.append(format.f21103r);
            sb2.append("x");
            sb2.append(format.f21104s);
        }
        if (format.f21105t != -1.0f) {
            sb2.append(", fps=");
            sb2.append(format.f21105t);
        }
        if (format.f21111z != -1) {
            sb2.append(", channels=");
            sb2.append(format.f21111z);
        }
        if (format.A != -1) {
            sb2.append(", sample_rate=");
            sb2.append(format.A);
        }
        if (format.f21089c != null) {
            sb2.append(", language=");
            sb2.append(format.f21089c);
        }
        if (format.f21088b != null) {
            sb2.append(", label=");
            sb2.append(format.f21088b);
        }
        if (format.f21090e != 0) {
            ArrayList arrayList = new ArrayList();
            if ((format.f21090e & 4) != 0) {
                arrayList.add(TtmlNode.TEXT_EMPHASIS_AUTO);
            }
            if ((format.f21090e & 1) != 0) {
                arrayList.add(BuildConfig.FLAVOR);
            }
            if ((format.f21090e & 2) != 0) {
                arrayList.add("forced");
            }
            sb2.append(", selectionFlags=[");
            Joiner.on(',').appendTo(sb2, (Iterable<? extends Object>) arrayList);
            sb2.append(C3411b4.j.f36702e);
        }
        if (format.f21091f != 0) {
            ArrayList arrayList2 = new ArrayList();
            if ((format.f21091f & 1) != 0) {
                arrayList2.add(C3411b4.i.Z);
            }
            if ((format.f21091f & 2) != 0) {
                arrayList2.add("alt");
            }
            if ((format.f21091f & 4) != 0) {
                arrayList2.add("supplementary");
            }
            if ((format.f21091f & 8) != 0) {
                arrayList2.add("commentary");
            }
            if ((format.f21091f & 16) != 0) {
                arrayList2.add("dub");
            }
            if ((format.f21091f & 32) != 0) {
                arrayList2.add("emergency");
            }
            if ((format.f21091f & 64) != 0) {
                arrayList2.add(ShareConstants.FEED_CAPTION_PARAM);
            }
            if ((format.f21091f & 128) != 0) {
                arrayList2.add("subtitle");
            }
            if ((format.f21091f & 256) != 0) {
                arrayList2.add("sign");
            }
            if ((format.f21091f & 512) != 0) {
                arrayList2.add("describes-video");
            }
            if ((format.f21091f & 1024) != 0) {
                arrayList2.add("describes-music");
            }
            if ((format.f21091f & 2048) != 0) {
                arrayList2.add("enhanced-intelligibility");
            }
            if ((format.f21091f & 4096) != 0) {
                arrayList2.add("transcribes-dialog");
            }
            if ((format.f21091f & 8192) != 0) {
                arrayList2.add("easy-read");
            }
            if ((format.f21091f & 16384) != 0) {
                arrayList2.add("trick-play");
            }
            sb2.append(", roleFlags=[");
            Joiner.on(',').appendTo(sb2, (Iterable<? extends Object>) arrayList2);
            sb2.append(C3411b4.j.f36702e);
        }
        return sb2.toString();
    }

    public b buildUpon() {
        return new b();
    }

    @Deprecated
    public Format copyWithBitrate(int i10) {
        return buildUpon().setAverageBitrate(i10).setPeakBitrate(i10).build();
    }

    public Format copyWithCryptoType(int i10) {
        return buildUpon().setCryptoType(i10).build();
    }

    @Deprecated
    public Format copyWithDrmInitData(@Nullable DrmInitData drmInitData) {
        return buildUpon().setDrmInitData(drmInitData).build();
    }

    @Deprecated
    public Format copyWithFrameRate(float f10) {
        return buildUpon().setFrameRate(f10).build();
    }

    @Deprecated
    public Format copyWithGaplessInfo(int i10, int i11) {
        return buildUpon().setEncoderDelay(i10).setEncoderPadding(i11).build();
    }

    @Deprecated
    public Format copyWithLabel(@Nullable String str) {
        return buildUpon().setLabel(str).build();
    }

    @Deprecated
    public Format copyWithManifestFormatInfo(Format format) {
        return withManifestFormatInfo(format);
    }

    @Deprecated
    public Format copyWithMaxInputSize(int i10) {
        return buildUpon().setMaxInputSize(i10).build();
    }

    @Deprecated
    public Format copyWithMetadata(@Nullable Metadata metadata) {
        return buildUpon().setMetadata(metadata).build();
    }

    @Deprecated
    public Format copyWithSubsampleOffsetUs(long j10) {
        return buildUpon().setSubsampleOffsetUs(j10).build();
    }

    @Deprecated
    public Format copyWithVideoSize(int i10, int i11) {
        return buildUpon().setWidth(i10).setHeight(i11).build();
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
        int i11 = this.G;
        if (i11 == 0 || (i10 = format.G) == 0 || i11 == i10) {
            return this.f21090e == format.f21090e && this.f21091f == format.f21091f && this.f21092g == format.f21092g && this.f21093h == format.f21093h && this.f21099n == format.f21099n && this.f21102q == format.f21102q && this.f21103r == format.f21103r && this.f21104s == format.f21104s && this.f21106u == format.f21106u && this.f21109x == format.f21109x && this.f21111z == format.f21111z && this.A == format.A && this.B == format.B && this.C == format.C && this.D == format.D && this.E == format.E && this.F == format.F && Float.compare(this.f21105t, format.f21105t) == 0 && Float.compare(this.f21107v, format.f21107v) == 0 && Util.areEqual(this.f21087a, format.f21087a) && Util.areEqual(this.f21088b, format.f21088b) && Util.areEqual(this.f21095j, format.f21095j) && Util.areEqual(this.f21097l, format.f21097l) && Util.areEqual(this.f21098m, format.f21098m) && Util.areEqual(this.f21089c, format.f21089c) && Arrays.equals(this.f21108w, format.f21108w) && Util.areEqual(this.f21096k, format.f21096k) && Util.areEqual(this.f21110y, format.f21110y) && Util.areEqual(this.f21101p, format.f21101p) && initializationDataEquals(format);
        }
        return false;
    }

    public int getPixelCount() {
        int i10;
        int i11 = this.f21103r;
        if (i11 == -1 || (i10 = this.f21104s) == -1) {
            return -1;
        }
        return i11 * i10;
    }

    public int hashCode() {
        if (this.G == 0) {
            String str = this.f21087a;
            int iHashCode = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f21088b;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.f21089c;
            int iHashCode3 = (((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f21090e) * 31) + this.f21091f) * 31) + this.f21092g) * 31) + this.f21093h) * 31;
            String str4 = this.f21095j;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Metadata metadata = this.f21096k;
            int iHashCode5 = (iHashCode4 + (metadata == null ? 0 : metadata.hashCode())) * 31;
            String str5 = this.f21097l;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.f21098m;
            this.G = ((((((((((((((((((((((((((((((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.f21099n) * 31) + ((int) this.f21102q)) * 31) + this.f21103r) * 31) + this.f21104s) * 31) + Float.floatToIntBits(this.f21105t)) * 31) + this.f21106u) * 31) + Float.floatToIntBits(this.f21107v)) * 31) + this.f21109x) * 31) + this.f21111z) * 31) + this.A) * 31) + this.B) * 31) + this.C) * 31) + this.D) * 31) + this.E) * 31) + this.F;
        }
        return this.G;
    }

    public boolean initializationDataEquals(Format format) {
        if (this.f21100o.size() != format.f21100o.size()) {
            return false;
        }
        for (int i10 = 0; i10 < this.f21100o.size(); i10++) {
            if (!Arrays.equals((byte[]) this.f21100o.get(i10), (byte[]) format.f21100o.get(i10))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.g
    public Bundle toBundle() {
        return toBundle(false);
    }

    public String toString() {
        return "Format(" + this.f21087a + ", " + this.f21088b + ", " + this.f21097l + ", " + this.f21098m + ", " + this.f21095j + ", " + this.f21094i + ", " + this.f21089c + ", [" + this.f21103r + ", " + this.f21104s + ", " + this.f21105t + "], [" + this.f21111z + ", " + this.A + "])";
    }

    public Format withManifestFormatInfo(Format format) {
        String str;
        if (this == format) {
            return this;
        }
        int trackType = MimeTypes.getTrackType(this.f21098m);
        String str2 = format.f21087a;
        String str3 = format.f21088b;
        if (str3 == null) {
            str3 = this.f21088b;
        }
        String str4 = this.f21089c;
        if ((trackType == 3 || trackType == 1) && (str = format.f21089c) != null) {
            str4 = str;
        }
        int i10 = this.f21092g;
        if (i10 == -1) {
            i10 = format.f21092g;
        }
        int i11 = this.f21093h;
        if (i11 == -1) {
            i11 = format.f21093h;
        }
        String str5 = this.f21095j;
        if (str5 == null) {
            String codecsOfType = Util.getCodecsOfType(format.f21095j, trackType);
            if (Util.splitCodecs(codecsOfType).length == 1) {
                str5 = codecsOfType;
            }
        }
        Metadata metadata = this.f21096k;
        Metadata metadataCopyWithAppendedEntriesFrom = metadata == null ? format.f21096k : metadata.copyWithAppendedEntriesFrom(format.f21096k);
        float f10 = this.f21105t;
        if (f10 == -1.0f && trackType == 2) {
            f10 = format.f21105t;
        }
        return buildUpon().setId(str2).setLabel(str3).setLanguage(str4).setSelectionFlags(this.f21090e | format.f21090e).setRoleFlags(this.f21091f | format.f21091f).setAverageBitrate(i10).setPeakBitrate(i11).setCodecs(str5).setMetadata(metadataCopyWithAppendedEntriesFrom).setDrmInitData(DrmInitData.createSessionCreationData(format.f21101p, this.f21101p)).setFrameRate(f10).build();
    }

    private Format(b bVar) {
        this.f21087a = bVar.f21112a;
        this.f21088b = bVar.f21113b;
        this.f21089c = Util.normalizeLanguageCode(bVar.f21114c);
        this.f21090e = bVar.f21115d;
        this.f21091f = bVar.f21116e;
        int i10 = bVar.f21117f;
        this.f21092g = i10;
        int i11 = bVar.f21118g;
        this.f21093h = i11;
        this.f21094i = i11 != -1 ? i11 : i10;
        this.f21095j = bVar.f21119h;
        this.f21096k = bVar.f21120i;
        this.f21097l = bVar.f21121j;
        this.f21098m = bVar.f21122k;
        this.f21099n = bVar.f21123l;
        this.f21100o = bVar.f21124m == null ? Collections.emptyList() : bVar.f21124m;
        DrmInitData drmInitData = bVar.f21125n;
        this.f21101p = drmInitData;
        this.f21102q = bVar.f21126o;
        this.f21103r = bVar.f21127p;
        this.f21104s = bVar.f21128q;
        this.f21105t = bVar.f21129r;
        this.f21106u = bVar.f21130s == -1 ? 0 : bVar.f21130s;
        this.f21107v = bVar.f21131t == -1.0f ? 1.0f : bVar.f21131t;
        this.f21108w = bVar.f21132u;
        this.f21109x = bVar.f21133v;
        this.f21110y = bVar.f21134w;
        this.f21111z = bVar.f21135x;
        this.A = bVar.f21136y;
        this.B = bVar.f21137z;
        this.C = bVar.A == -1 ? 0 : bVar.A;
        this.D = bVar.B != -1 ? bVar.B : 0;
        this.E = bVar.C;
        if (bVar.D != 0 || drmInitData == null) {
            this.F = bVar.D;
        } else {
            this.F = 1;
        }
    }

    public Bundle toBundle(boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putString(d(0), this.f21087a);
        bundle.putString(d(1), this.f21088b);
        bundle.putString(d(2), this.f21089c);
        bundle.putInt(d(3), this.f21090e);
        bundle.putInt(d(4), this.f21091f);
        bundle.putInt(d(5), this.f21092g);
        bundle.putInt(d(6), this.f21093h);
        bundle.putString(d(7), this.f21095j);
        if (!z10) {
            bundle.putParcelable(d(8), this.f21096k);
        }
        bundle.putString(d(9), this.f21097l);
        bundle.putString(d(10), this.f21098m);
        bundle.putInt(d(11), this.f21099n);
        for (int i10 = 0; i10 < this.f21100o.size(); i10++) {
            bundle.putByteArray(e(i10), (byte[]) this.f21100o.get(i10));
        }
        bundle.putParcelable(d(13), this.f21101p);
        bundle.putLong(d(14), this.f21102q);
        bundle.putInt(d(15), this.f21103r);
        bundle.putInt(d(16), this.f21104s);
        bundle.putFloat(d(17), this.f21105t);
        bundle.putInt(d(18), this.f21106u);
        bundle.putFloat(d(19), this.f21107v);
        bundle.putByteArray(d(20), this.f21108w);
        bundle.putInt(d(21), this.f21109x);
        if (this.f21110y != null) {
            bundle.putBundle(d(22), this.f21110y.toBundle());
        }
        bundle.putInt(d(23), this.f21111z);
        bundle.putInt(d(24), this.A);
        bundle.putInt(d(25), this.B);
        bundle.putInt(d(26), this.C);
        bundle.putInt(d(27), this.D);
        bundle.putInt(d(28), this.E);
        bundle.putInt(d(29), this.F);
        return bundle;
    }

    @Deprecated
    public static Format createVideoSampleFormat(@Nullable String str, @Nullable String str2, @Nullable String str3, int i10, int i11, int i12, int i13, float f10, @Nullable List<byte[]> list, int i14, float f11, @Nullable DrmInitData drmInitData) {
        return new b().setId(str).setAverageBitrate(i10).setPeakBitrate(i10).setCodecs(str3).setSampleMimeType(str2).setMaxInputSize(i11).setInitializationData(list).setDrmInitData(drmInitData).setWidth(i12).setHeight(i13).setFrameRate(f10).setRotationDegrees(i14).setPixelWidthHeightRatio(f11).build();
    }

    @Deprecated
    public static Format createAudioSampleFormat(@Nullable String str, @Nullable String str2, @Nullable String str3, int i10, int i11, int i12, int i13, int i14, @Nullable List<byte[]> list, @Nullable DrmInitData drmInitData, int i15, @Nullable String str4) {
        return new b().setId(str).setLanguage(str4).setSelectionFlags(i15).setAverageBitrate(i10).setPeakBitrate(i10).setCodecs(str3).setSampleMimeType(str2).setMaxInputSize(i11).setInitializationData(list).setDrmInitData(drmInitData).setChannelCount(i12).setSampleRate(i13).setPcmEncoding(i14).build();
    }
}
