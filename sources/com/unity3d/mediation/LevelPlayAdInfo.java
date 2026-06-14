package com.unity3d.mediation;

import com.ironsource.C3595m2;
import com.ironsource.C3633o4;
import com.ironsource.C3809yb;
import com.ironsource.mediationsdk.d;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.sequences.i;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class LevelPlayAdInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f53947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f53948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final String f53949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private final C3595m2 f53950d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private final LevelPlayAdSize f53951e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private final String f53952f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final Map<String, Object> f53953g;

    public LevelPlayAdInfo(@NotNull String adId, @NotNull String adUnitId, @NotNull String adFormat, @Nullable C3595m2 c3595m2, @Nullable LevelPlayAdSize levelPlayAdSize, @Nullable String str, @NotNull Map<String, ? extends Object> adapterData) {
        Intrinsics.checkNotNullParameter(adId, "adId");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        Intrinsics.checkNotNullParameter(adapterData, "adapterData");
        this.f53947a = adId;
        this.f53948b = adUnitId;
        this.f53949c = adFormat;
        this.f53950d = c3595m2;
        this.f53951e = levelPlayAdSize;
        this.f53952f = str;
        this.f53953g = adapterData;
    }

    private final String a() {
        return this.f53947a;
    }

    private final String b() {
        return this.f53948b;
    }

    private final String c() {
        return this.f53949c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LevelPlayAdInfo copy$default(LevelPlayAdInfo levelPlayAdInfo, String str, String str2, String str3, C3595m2 c3595m2, LevelPlayAdSize levelPlayAdSize, String str4, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = levelPlayAdInfo.f53947a;
        }
        if ((i10 & 2) != 0) {
            str2 = levelPlayAdInfo.f53948b;
        }
        String str5 = str2;
        if ((i10 & 4) != 0) {
            str3 = levelPlayAdInfo.f53949c;
        }
        String str6 = str3;
        if ((i10 & 8) != 0) {
            c3595m2 = levelPlayAdInfo.f53950d;
        }
        C3595m2 c3595m22 = c3595m2;
        if ((i10 & 16) != 0) {
            levelPlayAdSize = levelPlayAdInfo.f53951e;
        }
        LevelPlayAdSize levelPlayAdSize2 = levelPlayAdSize;
        if ((i10 & 32) != 0) {
            str4 = levelPlayAdInfo.f53952f;
        }
        String str7 = str4;
        if ((i10 & 64) != 0) {
            map = levelPlayAdInfo.f53953g;
        }
        return levelPlayAdInfo.copy(str, str5, str6, c3595m22, levelPlayAdSize2, str7, map);
    }

    private final C3595m2 d() {
        return this.f53950d;
    }

    private final LevelPlayAdSize e() {
        return this.f53951e;
    }

    private final String f() {
        return this.f53952f;
    }

    private final Map<String, Object> g() {
        return this.f53953g;
    }

    @NotNull
    public final LevelPlayAdInfo copy(@NotNull String adId, @NotNull String adUnitId, @NotNull String adFormat, @Nullable C3595m2 c3595m2, @Nullable LevelPlayAdSize levelPlayAdSize, @Nullable String str, @NotNull Map<String, ? extends Object> adapterData) {
        Intrinsics.checkNotNullParameter(adId, "adId");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        Intrinsics.checkNotNullParameter(adapterData, "adapterData");
        return new LevelPlayAdInfo(adId, adUnitId, adFormat, c3595m2, levelPlayAdSize, str, adapterData);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LevelPlayAdInfo)) {
            return false;
        }
        LevelPlayAdInfo levelPlayAdInfo = (LevelPlayAdInfo) obj;
        return Intrinsics.areEqual(this.f53947a, levelPlayAdInfo.f53947a) && Intrinsics.areEqual(this.f53948b, levelPlayAdInfo.f53948b) && Intrinsics.areEqual(this.f53949c, levelPlayAdInfo.f53949c) && Intrinsics.areEqual(this.f53950d, levelPlayAdInfo.f53950d) && Intrinsics.areEqual(this.f53951e, levelPlayAdInfo.f53951e) && Intrinsics.areEqual(this.f53952f, levelPlayAdInfo.f53952f) && Intrinsics.areEqual(this.f53953g, levelPlayAdInfo.f53953g);
    }

    @NotNull
    public final String getAb() {
        JSONObject jSONObjectM;
        C3595m2 c3595m2 = this.f53950d;
        Object objOpt = (c3595m2 == null || (jSONObjectM = c3595m2.m()) == null) ? null : jSONObjectM.opt("ab");
        String str = (String) (objOpt instanceof String ? objOpt : null);
        return str == null ? "" : str;
    }

    @NotNull
    public final String getAdFormat() {
        JSONObject jSONObjectM;
        C3595m2 c3595m2 = this.f53950d;
        Object objOpt = (c3595m2 == null || (jSONObjectM = c3595m2.m()) == null) ? null : jSONObjectM.opt("adFormat");
        String str = (String) (objOpt instanceof String ? objOpt : null);
        return str == null ? this.f53949c : str;
    }

    @NotNull
    public final String getAdId() {
        return this.f53947a;
    }

    @NotNull
    public final String getAdNetwork() {
        JSONObject jSONObjectM;
        C3595m2 c3595m2 = this.f53950d;
        Object objOpt = (c3595m2 == null || (jSONObjectM = c3595m2.m()) == null) ? null : jSONObjectM.opt("adNetwork");
        String str = (String) (objOpt instanceof String ? objOpt : null);
        return str == null ? "" : str;
    }

    @Nullable
    public final LevelPlayAdSize getAdSize() {
        return this.f53951e;
    }

    @NotNull
    public final String getAdUnitId() {
        JSONObject jSONObjectM;
        C3595m2 c3595m2 = this.f53950d;
        Object objOpt = (c3595m2 == null || (jSONObjectM = c3595m2.m()) == null) ? null : jSONObjectM.opt("mediationAdUnitId");
        String str = (String) (objOpt instanceof String ? objOpt : null);
        return str == null ? this.f53948b : str;
    }

    @NotNull
    public final String getAdUnitName() {
        JSONObject jSONObjectM;
        C3595m2 c3595m2 = this.f53950d;
        Object objOpt = (c3595m2 == null || (jSONObjectM = c3595m2.m()) == null) ? null : jSONObjectM.opt("mediationAdUnitName");
        String str = (String) (objOpt instanceof String ? objOpt : null);
        return str == null ? "" : str;
    }

    @NotNull
    public final String getAuctionId() {
        JSONObject jSONObjectM;
        C3595m2 c3595m2 = this.f53950d;
        Object objOpt = (c3595m2 == null || (jSONObjectM = c3595m2.m()) == null) ? null : jSONObjectM.opt("auctionId");
        String str = (String) (objOpt instanceof String ? objOpt : null);
        return str == null ? "" : str;
    }

    @NotNull
    public final String getCountry() {
        JSONObject jSONObjectM;
        C3595m2 c3595m2 = this.f53950d;
        Object objOpt = (c3595m2 == null || (jSONObjectM = c3595m2.m()) == null) ? null : jSONObjectM.opt("country");
        String str = (String) (objOpt instanceof String ? objOpt : null);
        return str == null ? "" : str;
    }

    @NotNull
    public final String getCreativeId() {
        JSONObject jSONObjectM;
        C3595m2 c3595m2 = this.f53950d;
        Object objOpt = (c3595m2 == null || (jSONObjectM = c3595m2.m()) == null) ? null : jSONObjectM.opt("creativeId");
        if (!(objOpt instanceof String)) {
            objOpt = null;
        }
        String str = (String) objOpt;
        if (str != null) {
            return str;
        }
        Object obj = this.f53953g.get("creativeId");
        String str2 = obj instanceof String ? (String) obj : null;
        return str2 == null ? "" : str2;
    }

    @NotNull
    public final String getEncryptedCPM() {
        JSONObject jSONObjectM;
        C3595m2 c3595m2 = this.f53950d;
        Object objOpt = (c3595m2 == null || (jSONObjectM = c3595m2.m()) == null) ? null : jSONObjectM.opt("encryptedCPM");
        String str = (String) (objOpt instanceof String ? objOpt : null);
        return str == null ? "" : str;
    }

    @NotNull
    public final String getImpressionPrecision$mediationsdk_release() {
        JSONObject jSONObjectM;
        C3595m2 c3595m2 = this.f53950d;
        Object objOpt = (c3595m2 == null || (jSONObjectM = c3595m2.m()) == null) ? null : jSONObjectM.opt("precision");
        String str = (String) (objOpt instanceof String ? objOpt : null);
        return str == null ? "" : str;
    }

    public final double getImpressionRevenue$mediationsdk_release() {
        JSONObject jSONObjectM;
        C3595m2 c3595m2 = this.f53950d;
        Double dValueOf = (c3595m2 == null || (jSONObjectM = c3595m2.m()) == null) ? null : Double.valueOf(jSONObjectM.optDouble("revenue"));
        if (Intrinsics.areEqual(dValueOf, Double.NaN) || dValueOf == null) {
            return 0.0d;
        }
        return dValueOf.doubleValue();
    }

    @NotNull
    public final String getInstanceId() {
        JSONObject jSONObjectM;
        C3595m2 c3595m2 = this.f53950d;
        Object objOpt = (c3595m2 == null || (jSONObjectM = c3595m2.m()) == null) ? null : jSONObjectM.opt("instanceId");
        String str = (String) (objOpt instanceof String ? objOpt : null);
        return str == null ? "" : str;
    }

    @NotNull
    public final String getInstanceName() {
        JSONObject jSONObjectM;
        C3595m2 c3595m2 = this.f53950d;
        Object objOpt = (c3595m2 == null || (jSONObjectM = c3595m2.m()) == null) ? null : jSONObjectM.opt("instanceName");
        String str = (String) (objOpt instanceof String ? objOpt : null);
        return str == null ? "" : str;
    }

    @NotNull
    public final String getPlacementName() {
        String str = this.f53952f;
        return str == null ? "" : str;
    }

    @NotNull
    public final String getPrecision() {
        C3809yb c3809ybD;
        String strC;
        C3595m2 c3595m2 = this.f53950d;
        return (c3595m2 == null || (c3809ybD = c3595m2.d()) == null || (strC = c3809ybD.c()) == null) ? getImpressionPrecision$mediationsdk_release() : strC;
    }

    public final double getRevenue() {
        C3809yb c3809ybD;
        C3595m2 c3595m2 = this.f53950d;
        return (c3595m2 == null || (c3809ybD = c3595m2.d()) == null) ? getImpressionRevenue$mediationsdk_release() : c3809ybD.d();
    }

    @NotNull
    public final String getSegmentName() {
        JSONObject jSONObjectM;
        C3595m2 c3595m2 = this.f53950d;
        Object objOpt = (c3595m2 == null || (jSONObjectM = c3595m2.m()) == null) ? null : jSONObjectM.opt("segmentName");
        String str = (String) (objOpt instanceof String ? objOpt : null);
        return str == null ? "" : str;
    }

    public int hashCode() {
        int iHashCode = ((((this.f53947a.hashCode() * 31) + this.f53948b.hashCode()) * 31) + this.f53949c.hashCode()) * 31;
        C3595m2 c3595m2 = this.f53950d;
        int iHashCode2 = (iHashCode + (c3595m2 == null ? 0 : c3595m2.hashCode())) * 31;
        LevelPlayAdSize levelPlayAdSize = this.f53951e;
        int iHashCode3 = (iHashCode2 + (levelPlayAdSize == null ? 0 : levelPlayAdSize.hashCode())) * 31;
        String str = this.f53952f;
        return ((iHashCode3 + (str != null ? str.hashCode() : 0)) * 31) + this.f53953g.hashCode();
    }

    @NotNull
    public final JSONObject impressionData$mediationsdk_release() {
        JSONObject jSONObject;
        String str;
        JSONObject jSONObjectM;
        try {
            C3595m2 c3595m2 = this.f53950d;
            if (c3595m2 == null || (jSONObjectM = c3595m2.m()) == null) {
                jSONObject = new JSONObject();
            } else {
                Iterator<String> itKeys = jSONObjectM.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "it.keys()");
                jSONObject = new JSONObject(jSONObjectM, (String[]) i.toList(i.asSequence(itKeys)).toArray(new String[0]));
            }
        } catch (Exception e10) {
            IronLog.INTERNAL.error("failed to copy impression JSON", e10);
            C3633o4.d().a(e10);
            jSONObject = new JSONObject();
        }
        try {
            String placement = jSONObject.optString("placement");
            Intrinsics.checkNotNullExpressionValue(placement, "placement");
            if (placement.length() > 0 && (str = this.f53952f) != null) {
                jSONObject.put("placement", j.replace$default(placement, d.f37866r, str, false, 4, (Object) null));
            }
            if (getCreativeId().length() > 0) {
                jSONObject.put("creativeId", getCreativeId());
            }
        } catch (Exception e11) {
            IronLog.INTERNAL.error("failed to put impression values", e11);
            C3633o4.d().a(e11);
        }
        return jSONObject;
    }

    @NotNull
    public String toString() {
        return "adId: " + getAdId() + ", adUnitId: " + getAdUnitId() + ", adUnitName: " + getAdUnitName() + ", adSize: " + this.f53951e + ", adFormat: " + getAdFormat() + ", placementName: " + getPlacementName() + ", auctionId: " + getAuctionId() + ", country: " + getCountry() + ", ab: " + getAb() + ", segmentName: " + getSegmentName() + ", adNetwork: " + getAdNetwork() + ", instanceName: " + getInstanceName() + ", instanceId: " + getInstanceId() + ", revenue: " + getRevenue() + ", precision: " + getPrecision() + ", encryptedCPM: " + getEncryptedCPM() + ", creativeId: " + getCreativeId();
    }

    private final /* synthetic */ <T> T a(String str) {
        JSONObject jSONObjectM;
        C3595m2 c3595m2 = this.f53950d;
        T t10 = (c3595m2 == null || (jSONObjectM = c3595m2.m()) == null) ? null : (T) jSONObjectM.opt(str);
        Intrinsics.reifiedOperationMarker(2, "T");
        return t10;
    }

    public /* synthetic */ LevelPlayAdInfo(String str, String str2, String str3, C3595m2 c3595m2, LevelPlayAdSize levelPlayAdSize, String str4, Map map, int i10, l lVar) {
        this(str, str2, str3, (i10 & 8) != 0 ? null : c3595m2, (i10 & 16) != 0 ? null : levelPlayAdSize, (i10 & 32) != 0 ? null : str4, (i10 & 64) != 0 ? o0.emptyMap() : map);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LevelPlayAdInfo(@NotNull LevelPlayAdInfo adInfo, @Nullable String str) {
        this(adInfo.f53947a, adInfo.f53948b, adInfo.f53949c, adInfo.f53950d, adInfo.f53951e, str, adInfo.f53953g);
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
    }
}
