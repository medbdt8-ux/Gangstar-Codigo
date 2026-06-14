package com.ironsource;

import com.unity3d.mediation.LevelPlayAdInfo;
import java.text.DecimalFormat;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class W8 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f35986c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final String f35987d = "auctionId";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final String f35988e = "adUnit";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final String f35989f = "adFormat";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final String f35990g = "mediationAdUnitName";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static final String f35991h = "mediationAdUnitId";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static final String f35992i = "country";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public static final String f35993j = "ab";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public static final String f35994k = "segmentName";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public static final String f35995l = "placement";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public static final String f35996m = "adNetwork";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public static final String f35997n = "instanceName";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public static final String f35998o = "instanceId";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public static final String f35999p = "revenue";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public static final String f36000q = "precision";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public static final String f36001r = "encryptedCPM";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    public static final String f36002s = "creativeId";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final LevelPlayAdInfo f36003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final DecimalFormat f36004b;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    public W8(@NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f36003a = adInfo;
        this.f36004b = new DecimalFormat("#.#####");
    }

    @NotNull
    public final String a() {
        return this.f36003a.getAb();
    }

    @NotNull
    public final String b() {
        return this.f36003a.getAdFormat();
    }

    @NotNull
    public final String c() {
        return this.f36003a.getAdNetwork();
    }

    @NotNull
    public final JSONObject d() {
        return this.f36003a.impressionData$mediationsdk_release();
    }

    @NotNull
    public final String e() {
        return this.f36003a.getAuctionId();
    }

    @NotNull
    public final String f() {
        return this.f36003a.getCountry();
    }

    @NotNull
    public final String g() {
        return this.f36003a.getCreativeId();
    }

    @NotNull
    public final String h() {
        return this.f36003a.getEncryptedCPM();
    }

    @NotNull
    public final String i() {
        return this.f36003a.getInstanceId();
    }

    @NotNull
    public final String j() {
        return this.f36003a.getInstanceName();
    }

    @NotNull
    public final String k() {
        return this.f36003a.getAdUnitId();
    }

    @NotNull
    public final String l() {
        return this.f36003a.getAdUnitName();
    }

    @NotNull
    public final String m() {
        return this.f36003a.getPlacementName();
    }

    @NotNull
    public final String n() {
        return this.f36003a.getImpressionPrecision$mediationsdk_release();
    }

    public final double o() {
        return this.f36003a.getImpressionRevenue$mediationsdk_release();
    }

    @NotNull
    public final String p() {
        return this.f36003a.getSegmentName();
    }

    @NotNull
    public String toString() {
        String strE = e();
        String strL = l();
        String strK = k();
        String strB = b();
        String strF = f();
        String strA = a();
        String strP = p();
        String strM = m();
        String strC = c();
        String strJ = j();
        String strI = i();
        o();
        return "auctionId: '" + strE + "', mediationAdUnitName: '" + strL + "', mediationAdUnitId: '" + strK + "', adFormat: '" + strB + "', country: '" + strF + "', ab: '" + strA + "', segmentName: '" + strP + "', placement: '" + strM + "', adNetwork: '" + strC + "', instanceName: '" + strJ + "', instanceId: '" + strI + "', revenue: " + this.f36004b.format(o()) + ", precision: '" + n() + "', encryptedCPM: '" + h() + "', creativeId: '" + g() + "'";
    }
}
