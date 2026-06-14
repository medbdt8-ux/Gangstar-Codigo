package io.odeeo.internal.x1;

import com.facebook.gamingservices.cloudgaming.internal.SDKAnalyticsEvents;
import com.ironsource.D5;
import io.odeeo.internal.q2.r;
import io.odeeo.internal.s2.t;
import io.odeeo.internal.s2.u;
import io.odeeo.internal.s2.y;
import io.odeeo.sdk.OdeeoSDK;
import io.odeeo.sdk.advertisement.data.BidRequestData;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface k {

    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object getAppConfig$default(k kVar, String str, String str2, String str3, Map map, String str4, String str5, String str6, String str7, int i10, jc.c cVar, int i11, Object obj) {
            if (obj == null) {
                return kVar.getAppConfig(str, str2, (i11 & 4) != 0 ? "android" : str3, (i11 & 8) != 0 ? null : map, (i11 & 16) != 0 ? OdeeoSDK.INSTANCE.getOdeeoSDKCore$odeeoSdk_release().getPoParameters$odeeoSdk_release().getPersonalInfo().getAppVersion$odeeoSdk_release() : str4, (i11 & 32) != 0 ? io.odeeo.internal.h1.f.f72415a.getEngineName() : str5, (i11 & 64) != 0 ? io.odeeo.internal.h1.f.f72415a.getEngineVersion() : str6, str7, i10, cVar);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAppConfig");
        }

        public static /* synthetic */ Object getBidRequest$default(k kVar, BidRequestData bidRequestData, String str, int i10, String str2, String str3, String str4, String str5, String str6, String str7, jc.c cVar, int i11, Object obj) {
            if (obj == null) {
                return kVar.getBidRequest(bidRequestData, str, i10, str2, str3, (i11 & 32) != 0 ? "android" : str4, str5, str6, (i11 & 256) != 0 ? D5.L : str7, cVar);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getBidRequest");
        }

        public static /* synthetic */ Object getDisplayBidRequest$default(k kVar, BidRequestData bidRequestData, String str, int i10, String str2, String str3, String str4, String str5, String str6, String str7, String str8, jc.c cVar, int i11, Object obj) {
            if (obj == null) {
                return kVar.getDisplayBidRequest(bidRequestData, str, i10, str2, str3, str4, (i11 & 64) != 0 ? "android" : str5, str6, str7, (i11 & 512) != 0 ? D5.L : str8, cVar);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDisplayBidRequest");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object getGlobalConfig$default(k kVar, String str, String str2, String str3, Map map, String str4, String str5, String str6, String str7, String str8, int i10, jc.c cVar, int i11, Object obj) {
            String str9;
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getGlobalConfig");
            }
            String str10 = (i11 & 4) != 0 ? "android" : str3;
            Map map2 = (i11 & 8) != 0 ? null : map;
            if ((i11 & 16) != 0) {
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
                str9 = string;
            } else {
                str9 = str4;
            }
            return kVar.getGlobalConfig(str, str2, str10, map2, str9, (i11 & 32) != 0 ? io.odeeo.internal.h1.f.f72415a.getEngineName() : str5, (i11 & 64) != 0 ? OdeeoSDK.INSTANCE.getOdeeoSDKCore$odeeoSdk_release().getPoParameters$odeeoSdk_release().getPersonalInfo().getAppVersion$odeeoSdk_release() : str6, (i11 & 128) != 0 ? io.odeeo.internal.h1.f.f72415a.getEngineVersion() : str7, str8, i10, cVar);
        }

        public static /* synthetic */ Object updateGeneralConsent$default(k kVar, String str, String str2, String str3, String str4, io.odeeo.internal.j1.c cVar, int i10, jc.c cVar2, int i11, Object obj) {
            if (obj == null) {
                return kVar.updateGeneralConsent(str, str2, str3, (i11 & 8) != 0 ? "android" : str4, cVar, i10, cVar2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateGeneralConsent");
        }
    }

    @io.odeeo.internal.s2.f("v1/config/app")
    @Nullable
    Object getAppConfig(@io.odeeo.internal.s2.i("X-ODEEO-APP-KEY") @NotNull String str, @io.odeeo.internal.s2.i("X-ODEEO-BUNDLE-ID") @NotNull String str2, @io.odeeo.internal.s2.i("X-ODEEO-PLATFORM") @NotNull String str3, @u @Nullable Map<String, String> map, @t("app_version") @NotNull String str4, @t("engine_name") @NotNull String str5, @t("sdk_version") @NotNull String str6, @t("device_volume") @NotNull String str7, @t("event_retry_count") int i10, @NotNull jc.c<? super r<io.odeeo.internal.i1.a>> cVar);

    @io.odeeo.internal.s2.o("v2/bidrequest")
    @Nullable
    Object getBidRequest(@io.odeeo.internal.s2.a @NotNull BidRequestData bidRequestData, @t("id") @NotNull String str, @t("event_retry_count") int i10, @io.odeeo.internal.s2.i("X-ODEEO-APP-KEY") @Nullable String str2, @io.odeeo.internal.s2.i("X-ODEEO-BUNDLE-ID") @Nullable String str3, @io.odeeo.internal.s2.i("X-ODEEO-PLATFORM") @Nullable String str4, @io.odeeo.internal.s2.i("X-ODEEO-PLACEMENT-ID") @Nullable String str5, @io.odeeo.internal.s2.i("X-ODEEO-PLACEMENT-TYPE") @Nullable String str6, @io.odeeo.internal.s2.i("Accept") @NotNull String str7, @NotNull jc.c<? super r<io.odeeo.internal.z1.d>> cVar);

    @io.odeeo.internal.s2.o("v2/bidrequest")
    @Nullable
    Object getDisplayBidRequest(@io.odeeo.internal.s2.a @NotNull BidRequestData bidRequestData, @t("id") @NotNull String str, @t("event_retry_count") int i10, @t("placement_type") @NotNull String str2, @io.odeeo.internal.s2.i("X-ODEEO-APP-KEY") @Nullable String str3, @io.odeeo.internal.s2.i("X-ODEEO-BUNDLE-ID") @Nullable String str4, @io.odeeo.internal.s2.i("X-ODEEO-PLATFORM") @Nullable String str5, @io.odeeo.internal.s2.i("X-ODEEO-PLACEMENT-ID") @Nullable String str6, @io.odeeo.internal.s2.i("X-ODEEO-PLACEMENT-TYPE") @Nullable String str7, @io.odeeo.internal.s2.i("Accept") @NotNull String str8, @NotNull jc.c<? super r<io.odeeo.internal.z1.d>> cVar);

    @io.odeeo.internal.s2.f("v2/initialize")
    @Nullable
    Object getGlobalConfig(@io.odeeo.internal.s2.i("X-ODEEO-APP-KEY") @NotNull String str, @io.odeeo.internal.s2.i("X-ODEEO-BUNDLE-ID") @NotNull String str2, @io.odeeo.internal.s2.i("X-ODEEO-PLATFORM") @NotNull String str3, @u @Nullable Map<String, String> map, @t(SDKAnalyticsEvents.PARAMETER_REQUEST_ID) @NotNull String str4, @t("engine_name") @NotNull String str5, @t("app_version") @NotNull String str6, @t("sdk_version") @NotNull String str7, @t("device_volume") @NotNull String str8, @t("event_retry_count") int i10, @NotNull jc.c<? super r<io.odeeo.internal.i1.b>> cVar);

    @io.odeeo.internal.s2.f
    @Nullable
    Object getImage(@y @Nullable String str, @NotNull jc.c<? super r<ResponseBody>> cVar);

    @io.odeeo.internal.s2.f
    @Nullable
    Object trackExternalEvent(@y @Nullable String str, @NotNull jc.c<? super r<ResponseBody>> cVar);

    @io.odeeo.internal.s2.o
    @Nullable
    Object trackInternalEvent(@y @Nullable String str, @io.odeeo.internal.s2.a @NotNull io.odeeo.internal.c2.c cVar, @t("event_retry_count") int i10, @NotNull jc.c<? super r<ResponseBody>> cVar2);

    @io.odeeo.internal.s2.o
    @Nullable
    Object trackSessionEvent(@y @Nullable String str, @io.odeeo.internal.s2.a @NotNull io.odeeo.internal.c2.h hVar, @t("event_retry_count") int i10, @NotNull jc.c<? super r<ResponseBody>> cVar);

    @io.odeeo.internal.s2.o
    @Nullable
    Object updateGeneralConsent(@y @NotNull String str, @io.odeeo.internal.s2.i("X-ODEEO-APP-KEY") @NotNull String str2, @io.odeeo.internal.s2.i("X-ODEEO-BUNDLE-ID") @NotNull String str3, @io.odeeo.internal.s2.i("X-ODEEO-PLATFORM") @NotNull String str4, @io.odeeo.internal.s2.a @NotNull io.odeeo.internal.j1.c cVar, @t("request_retry_count") int i10, @NotNull jc.c<? super r<io.odeeo.internal.j1.e>> cVar2);
}
