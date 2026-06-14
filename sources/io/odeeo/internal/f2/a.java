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
public final class a extends io.odeeo.internal.d2.a<BidRequestData, Throwable, C0960a> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.j2.a f71967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.a2.b f71968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.e1.d f71969d;

    /* JADX INFO: renamed from: io.odeeo.internal.f2.a$a, reason: collision with other inner class name */
    public static final class C0960a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final AdUnit.RequestType f71970a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final String f71971b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final String f71972c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f71973d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f71974e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @NotNull
        public final C4089r.c f71975f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final double f71976g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final double f71977h;

        public /* synthetic */ C0960a(AdUnit.RequestType requestType, String str, String str2, long j10, int i10, C4089r.c cVar, double d10, double d11, l lVar) {
            this(requestType, str, str2, j10, i10, cVar, d10, d11);
        }

        @NotNull
        public final AdUnit.RequestType component1() {
            return this.f71970a;
        }

        @Nullable
        public final String component2() {
            return this.f71971b;
        }

        @NotNull
        /* JADX INFO: renamed from: component3-aRVDu34, reason: not valid java name */
        public final String m8173component3aRVDu34() {
            return this.f71972c;
        }

        public final long component4() {
            return this.f71973d;
        }

        public final int component5() {
            return this.f71974e;
        }

        @NotNull
        public final C4089r.c component6() {
            return this.f71975f;
        }

        public final double component7() {
            return this.f71976g;
        }

        public final double component8() {
            return this.f71977h;
        }

        @NotNull
        /* JADX INFO: renamed from: copy-9ypOLlU, reason: not valid java name */
        public final C0960a m8174copy9ypOLlU(@NotNull AdUnit.RequestType requestType, @Nullable String str, @NotNull String placementId, long j10, int i10, @NotNull C4089r.c headphoneStatus, double d10, double d11) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(placementId, "placementId");
            Intrinsics.checkNotNullParameter(headphoneStatus, "headphoneStatus");
            return new C0960a(requestType, str, placementId, j10, i10, headphoneStatus, d10, d11, null);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0960a)) {
                return false;
            }
            C0960a c0960a = (C0960a) obj;
            return this.f71970a == c0960a.f71970a && Intrinsics.areEqual(this.f71971b, c0960a.f71971b) && PlacementId.m8224equalsimpl0(this.f71972c, c0960a.f71972c) && this.f71973d == c0960a.f71973d && this.f71974e == c0960a.f71974e && this.f71975f == c0960a.f71975f && Intrinsics.areEqual((Object) Double.valueOf(this.f71976g), (Object) Double.valueOf(c0960a.f71976g)) && Intrinsics.areEqual((Object) Double.valueOf(this.f71977h), (Object) Double.valueOf(c0960a.f71977h));
        }

        @Nullable
        public final String getCustomTag() {
            return this.f71971b;
        }

        @NotNull
        public final C4089r.c getHeadphoneStatus() {
            return this.f71975f;
        }

        public final double getLat() {
            return this.f71976g;
        }

        public final double getLon() {
            return this.f71977h;
        }

        @NotNull
        /* JADX INFO: renamed from: getPlacementId-aRVDu34, reason: not valid java name */
        public final String m8175getPlacementIdaRVDu34() {
            return this.f71972c;
        }

        @NotNull
        public final AdUnit.RequestType getRequestType() {
            return this.f71970a;
        }

        public final int getRetryAmount() {
            return this.f71974e;
        }

        public final long getRetryDelay() {
            return this.f71973d;
        }

        public int hashCode() {
            int iHashCode = this.f71970a.hashCode() * 31;
            String str = this.f71971b;
            return ((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + PlacementId.m8225hashCodeimpl(this.f71972c)) * 31) + Long.hashCode(this.f71973d)) * 31) + Integer.hashCode(this.f71974e)) * 31) + this.f71975f.hashCode()) * 31) + Double.hashCode(this.f71976g)) * 31) + Double.hashCode(this.f71977h);
        }

        @NotNull
        public String toString() {
            return "Params(requestType=" + this.f71970a + ", customTag=" + ((Object) this.f71971b) + ", placementId=" + ((Object) PlacementId.m8226toStringimpl(this.f71972c)) + ", retryDelay=" + this.f71973d + ", retryAmount=" + this.f71974e + ", headphoneStatus=" + this.f71975f + ", lat=" + this.f71976g + ", lon=" + this.f71977h + ')';
        }

        public C0960a(AdUnit.RequestType requestType, String str, String str2, long j10, int i10, C4089r.c cVar, double d10, double d11) {
            this.f71970a = requestType;
            this.f71971b = str;
            this.f71972c = str2;
            this.f71973d = j10;
            this.f71974e = i10;
            this.f71975f = cVar;
            this.f71976g = d10;
            this.f71977h = d11;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull io.odeeo.internal.j2.a personalInfo, @NotNull io.odeeo.internal.a2.b clientMetadata, @NotNull io.odeeo.internal.e1.d sessionManager) {
        super(Dispatchers.getIO());
        Intrinsics.checkNotNullParameter(personalInfo, "personalInfo");
        Intrinsics.checkNotNullParameter(clientMetadata, "clientMetadata");
        Intrinsics.checkNotNullParameter(sessionManager, "sessionManager");
        this.f71967b = personalInfo;
        this.f71968c = clientMetadata;
        this.f71969d = sessionManager;
    }

    @Override // io.odeeo.internal.d2.a
    @Nullable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Object execute(@NotNull C0960a c0960a, @NotNull jc.c<? super io.odeeo.internal.c.c<BidRequestData, ? extends Throwable>> cVar) {
        String generalConsentPayload;
        User user = new User(getPersonalInfo().getAdvertiserIdentifier$odeeoSdk_release(), getPersonalInfo().getOdeeoSDKIdentifier$odeeoSdk_release(), getPersonalInfo().getPublisherUserID$odeeoSdk_release(), "", g.f72418a.getAll());
        Request request = new Request(getSessionManager().getSessionID$odeeoSdk_release(), c0960a.getRequestType().getValue(), c0960a.getRetryAmount(), c0960a.getRetryDelay());
        io.odeeo.internal.h1.f fVar = io.odeeo.internal.h1.f.f72415a;
        Application application = new Application(fVar.getEngineVersion(), fVar.getEngineName(), getPersonalInfo().getAppVersion$odeeoSdk_release(), "1.5.2", null, null, null, 112, null);
        Integer intOrNull = j.toIntOrNull(c0960a.m8175getPlacementIdaRVDu34());
        int iIntValue = intOrNull == null ? 0 : intOrNull.intValue();
        String customTag = c0960a.getCustomTag();
        String str = "";
        if (customTag == null) {
            customTag = "";
        }
        Placement placement = new Placement(iIntValue, customTag);
        b0.emptyList();
        b0.emptyList();
        Device device = new Device(getClientMetadata().getCurrentLanguage(), getClientMetadata().getDeviceManufacturer(), getClientMetadata().getDeviceModel(), getClientMetadata().getDeviceOsVersion(), getClientMetadata().getActiveNetworkType().name(), getClientMetadata().getSimOperatorName(), getClientMetadata().getDeviceInputInfo(), getClientMetadata().getDeviceOutputInfo(), n.toList(getClientMetadata().getDeviceInputLanguages()), getClientMetadata().getOrientationString(), String.valueOf(getClientMetadata().getDeviceBatteryLevel()), getClientMetadata().getDeviceBatteryState(), null, null, null, io.odeeo.internal.k2.e.f72877a.getDeviceTime(), c0960a.getHeadphoneStatus().getIntValue(), 28672, null);
        Geo geo = new Geo(getPersonalInfo().getCountry$odeeoSdk_release(), c0960a.getLat(), c0960a.getLon());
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
        return this.f71968c;
    }

    @NotNull
    public final io.odeeo.internal.j2.a getPersonalInfo() {
        return this.f71967b;
    }

    @NotNull
    public final io.odeeo.internal.e1.d getSessionManager() {
        return this.f71969d;
    }
}
