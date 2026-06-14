package io.odeeo.internal.f2;

import io.odeeo.internal.h1.g;
import io.odeeo.sdk.AdUnit;
import io.odeeo.sdk.C4089r;
import io.odeeo.sdk.advertisement.data.Application;
import io.odeeo.sdk.advertisement.data.BidRequestData;
import io.odeeo.sdk.advertisement.data.Device;
import io.odeeo.sdk.advertisement.data.Geo;
import io.odeeo.sdk.advertisement.data.Placement;
import io.odeeo.sdk.advertisement.data.Regulations;
import io.odeeo.sdk.advertisement.data.Request;
import io.odeeo.sdk.advertisement.data.User;
import io.odeeo.sdk.advertisement.data.Volume;
import io.odeeo.sdk.domain.PlacementId;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.b0;
import kotlin.collections.n;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.ranges.m;
import kotlin.text.j;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class b extends io.odeeo.internal.d2.a<BidRequestData, Throwable, a> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.j2.a f71978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.a2.b f71979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.e1.d f71980d;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final AdUnit.RequestType f71981a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final String f71982b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final String f71983c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f71984d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f71985e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @NotNull
        public final C4089r.c f71986f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final double f71987g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final double f71988h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @Nullable
        public final Integer f71989i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @Nullable
        public final Integer f71990j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @Nullable
        public final Float f71991k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @Nullable
        public final String f71992l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @Nullable
        public final String f71993m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        @Nullable
        public final String f71994n;

        public /* synthetic */ a(AdUnit.RequestType requestType, String str, String str2, long j10, int i10, C4089r.c cVar, double d10, double d11, Integer num, Integer num2, Float f10, String str3, String str4, String str5, l lVar) {
            this(requestType, str, str2, j10, i10, cVar, d10, d11, num, num2, f10, str3, str4, str5);
        }

        @NotNull
        public final AdUnit.RequestType component1() {
            return this.f71981a;
        }

        @Nullable
        public final Integer component10() {
            return this.f71990j;
        }

        @Nullable
        public final Float component11() {
            return this.f71991k;
        }

        @Nullable
        public final String component12() {
            return this.f71992l;
        }

        @Nullable
        public final String component13() {
            return this.f71993m;
        }

        @Nullable
        public final String component14() {
            return this.f71994n;
        }

        @Nullable
        public final String component2() {
            return this.f71982b;
        }

        @NotNull
        /* JADX INFO: renamed from: component3-aRVDu34, reason: not valid java name */
        public final String m8177component3aRVDu34() {
            return this.f71983c;
        }

        public final long component4() {
            return this.f71984d;
        }

        public final int component5() {
            return this.f71985e;
        }

        @NotNull
        public final C4089r.c component6() {
            return this.f71986f;
        }

        public final double component7() {
            return this.f71987g;
        }

        public final double component8() {
            return this.f71988h;
        }

        @Nullable
        public final Integer component9() {
            return this.f71989i;
        }

        @NotNull
        /* JADX INFO: renamed from: copy-GBbU4o4, reason: not valid java name */
        public final a m8178copyGBbU4o4(@NotNull AdUnit.RequestType requestType, @Nullable String str, @NotNull String placementId, long j10, int i10, @NotNull C4089r.c headphoneStatus, double d10, double d11, @Nullable Integer num, @Nullable Integer num2, @Nullable Float f10, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(placementId, "placementId");
            Intrinsics.checkNotNullParameter(headphoneStatus, "headphoneStatus");
            return new a(requestType, str, placementId, j10, i10, headphoneStatus, d10, d11, num, num2, f10, str2, str3, str4, null);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f71981a == aVar.f71981a && Intrinsics.areEqual(this.f71982b, aVar.f71982b) && PlacementId.m8224equalsimpl0(this.f71983c, aVar.f71983c) && this.f71984d == aVar.f71984d && this.f71985e == aVar.f71985e && this.f71986f == aVar.f71986f && Intrinsics.areEqual((Object) Double.valueOf(this.f71987g), (Object) Double.valueOf(aVar.f71987g)) && Intrinsics.areEqual((Object) Double.valueOf(this.f71988h), (Object) Double.valueOf(aVar.f71988h)) && Intrinsics.areEqual(this.f71989i, aVar.f71989i) && Intrinsics.areEqual(this.f71990j, aVar.f71990j) && Intrinsics.areEqual((Object) this.f71991k, (Object) aVar.f71991k) && Intrinsics.areEqual(this.f71992l, aVar.f71992l) && Intrinsics.areEqual(this.f71993m, aVar.f71993m) && Intrinsics.areEqual(this.f71994n, aVar.f71994n);
        }

        @Nullable
        public final String getAdapterVersion() {
            return this.f71994n;
        }

        @Nullable
        public final String getCustomTag() {
            return this.f71982b;
        }

        @NotNull
        public final C4089r.c getHeadphoneStatus() {
            return this.f71986f;
        }

        public final double getLat() {
            return this.f71987g;
        }

        public final double getLon() {
            return this.f71988h;
        }

        @Nullable
        public final String getMediationName() {
            return this.f71992l;
        }

        @Nullable
        public final String getMediationVersion() {
            return this.f71993m;
        }

        @NotNull
        /* JADX INFO: renamed from: getPlacementId-aRVDu34, reason: not valid java name */
        public final String m8179getPlacementIdaRVDu34() {
            return this.f71983c;
        }

        @NotNull
        public final AdUnit.RequestType getRequestType() {
            return this.f71981a;
        }

        public final int getRetryAmount() {
            return this.f71985e;
        }

        public final long getRetryDelay() {
            return this.f71984d;
        }

        @Nullable
        public final Float getScreenDpr() {
            return this.f71991k;
        }

        @Nullable
        public final Integer getScreenHeight() {
            return this.f71990j;
        }

        @Nullable
        public final Integer getScreenWidth() {
            return this.f71989i;
        }

        public int hashCode() {
            int iHashCode = this.f71981a.hashCode() * 31;
            String str = this.f71982b;
            int iHashCode2 = (((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + PlacementId.m8225hashCodeimpl(this.f71983c)) * 31) + Long.hashCode(this.f71984d)) * 31) + Integer.hashCode(this.f71985e)) * 31) + this.f71986f.hashCode()) * 31) + Double.hashCode(this.f71987g)) * 31) + Double.hashCode(this.f71988h)) * 31;
            Integer num = this.f71989i;
            int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.f71990j;
            int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
            Float f10 = this.f71991k;
            int iHashCode5 = (iHashCode4 + (f10 == null ? 0 : f10.hashCode())) * 31;
            String str2 = this.f71992l;
            int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f71993m;
            int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f71994n;
            return iHashCode7 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Params(requestType=" + this.f71981a + ", customTag=" + ((Object) this.f71982b) + ", placementId=" + ((Object) PlacementId.m8226toStringimpl(this.f71983c)) + ", retryDelay=" + this.f71984d + ", retryAmount=" + this.f71985e + ", headphoneStatus=" + this.f71986f + ", lat=" + this.f71987g + ", lon=" + this.f71988h + ", screenWidth=" + this.f71989i + ", screenHeight=" + this.f71990j + ", screenDpr=" + this.f71991k + ", mediationName=" + ((Object) this.f71992l) + ", mediationVersion=" + ((Object) this.f71993m) + ", adapterVersion=" + ((Object) this.f71994n) + ')';
        }

        public a(AdUnit.RequestType requestType, String str, String str2, long j10, int i10, C4089r.c cVar, double d10, double d11, Integer num, Integer num2, Float f10, String str3, String str4, String str5) {
            this.f71981a = requestType;
            this.f71982b = str;
            this.f71983c = str2;
            this.f71984d = j10;
            this.f71985e = i10;
            this.f71986f = cVar;
            this.f71987g = d10;
            this.f71988h = d11;
            this.f71989i = num;
            this.f71990j = num2;
            this.f71991k = f10;
            this.f71992l = str3;
            this.f71993m = str4;
            this.f71994n = str5;
        }

        public /* synthetic */ a(AdUnit.RequestType requestType, String str, String str2, long j10, int i10, C4089r.c cVar, double d10, double d11, Integer num, Integer num2, Float f10, String str3, String str4, String str5, int i11, l lVar) {
            this(requestType, str, str2, j10, i10, cVar, d10, d11, (i11 & 256) != 0 ? null : num, (i11 & 512) != 0 ? null : num2, (i11 & 1024) != 0 ? null : f10, (i11 & 2048) != 0 ? null : str3, (i11 & 4096) != 0 ? null : str4, (i11 & 8192) != 0 ? null : str5, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull io.odeeo.internal.j2.a personalInfo, @NotNull io.odeeo.internal.a2.b clientMetadata, @NotNull io.odeeo.internal.e1.d sessionManager) {
        super(Dispatchers.getIO());
        Intrinsics.checkNotNullParameter(personalInfo, "personalInfo");
        Intrinsics.checkNotNullParameter(clientMetadata, "clientMetadata");
        Intrinsics.checkNotNullParameter(sessionManager, "sessionManager");
        this.f71978b = personalInfo;
        this.f71979c = clientMetadata;
        this.f71980d = sessionManager;
    }

    @Override // io.odeeo.internal.d2.a
    @Nullable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Object execute(@NotNull a aVar, @NotNull jc.c<? super io.odeeo.internal.c.c<BidRequestData, ? extends Throwable>> cVar) {
        String generalConsentPayload;
        User user = new User(getPersonalInfo().getAdvertiserIdentifier$odeeoSdk_release(), getPersonalInfo().getOdeeoSDKIdentifier$odeeoSdk_release(), getPersonalInfo().getPublisherUserID$odeeoSdk_release(), "", g.f72418a.getAll());
        Request request = new Request(getSessionManager().getSessionID$odeeoSdk_release(), aVar.getRequestType().getValue(), aVar.getRetryAmount(), aVar.getRetryDelay());
        io.odeeo.internal.h1.f fVar = io.odeeo.internal.h1.f.f72415a;
        Application application = new Application(fVar.getEngineVersion(), fVar.getEngineName(), getPersonalInfo().getAppVersion$odeeoSdk_release(), "1.5.2", aVar.getMediationName(), aVar.getMediationVersion(), aVar.getAdapterVersion());
        Integer intOrNull = j.toIntOrNull(aVar.m8179getPlacementIdaRVDu34());
        int iIntValue = intOrNull == null ? 0 : intOrNull.intValue();
        String customTag = aVar.getCustomTag();
        String str = "";
        if (customTag == null) {
            customTag = "";
        }
        Placement placement = new Placement(iIntValue, customTag);
        b0.emptyList();
        b0.emptyList();
        Device device = new Device(getClientMetadata().getCurrentLanguage(), getClientMetadata().getDeviceManufacturer(), getClientMetadata().getDeviceModel(), getClientMetadata().getDeviceOsVersion(), getClientMetadata().getActiveNetworkType().name(), getClientMetadata().getSimOperatorName(), getClientMetadata().getDeviceInputInfo(), getClientMetadata().getDeviceOutputInfo(), n.toList(getClientMetadata().getDeviceInputLanguages()), getClientMetadata().getOrientationString(), String.valueOf(getClientMetadata().getDeviceBatteryLevel()), getClientMetadata().getDeviceBatteryState(), aVar.getScreenWidth(), aVar.getScreenHeight(), aVar.getScreenDpr(), io.odeeo.internal.k2.e.f72877a.getDeviceTime(), aVar.getHeadphoneStatus().getIntValue());
        Geo geo = new Geo(getPersonalInfo().getCountry$odeeoSdk_release(), aVar.getLat(), aVar.getLon());
        Volume volume = new Volume(null, null, getClientMetadata().getDeviceVolumeLevel(), 3, null);
        io.odeeo.internal.j1.e generalConsentData$odeeoSdk_release = getPersonalInfo().getConsentDataManager$odeeoSdk_release().getGeneralConsentData$odeeoSdk_release();
        if (generalConsentData$odeeoSdk_release != null && (generalConsentPayload = generalConsentData$odeeoSdk_release.getGeneralConsentPayload()) != null) {
            str = generalConsentPayload;
        }
        Regulations regulations = new Regulations(str);
        List<Map.Entry<String, String>> allAttributes = io.odeeo.internal.h1.e.f72412a.getAllAttributes();
        LinkedHashMap linkedHashMap = new LinkedHashMap(m.coerceAtLeast(o0.mapCapacity(b0.collectionSizeOrDefault(allAttributes, 10)), 16));
        Iterator<T> it = allAttributes.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Pair pair = TuplesKt.to(entry.getKey(), entry.getValue());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return new io.odeeo.internal.c.b(new BidRequestData(user, request, application, placement, device, geo, volume, regulations, linkedHashMap));
    }

    @NotNull
    public final io.odeeo.internal.a2.b getClientMetadata() {
        return this.f71979c;
    }

    @NotNull
    public final io.odeeo.internal.j2.a getPersonalInfo() {
        return this.f71978b;
    }

    @NotNull
    public final io.odeeo.internal.e1.d getSessionManager() {
        return this.f71980d;
    }
}
