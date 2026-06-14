package z9;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.explorestack.protobuf.StringValue;
import com.explorestack.protobuf.Struct;
import io.bidmachine.AdsType;
import io.bidmachine.ApiRequest;
import io.bidmachine.TrackEventType;
import io.bidmachine.core.Logger;
import io.bidmachine.core.NetworkRequest;
import io.bidmachine.protobuf.AdExtension;
import io.bidmachine.protobuf.analytics.events.SDKEvent;
import io.bidmachine.protobuf.sdk.Error;
import io.bidmachine.utils.BMError;
import io.bidmachine.utils.ProtoUtils;

/* JADX INFO: loaded from: classes9.dex */
public class e implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AdExtension.EventConfiguration f83566a;

    public e() {
        this(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String c(int i10) {
        return String.format("Sending event to server - %s", Integer.valueOf(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String d(int i10, BMError bMError) {
        return String.format("Sending error event to server - %s, error - %s", Integer.valueOf(i10), bMError);
    }

    private static Error.Data e(BMError bMError) {
        return Error.Data.newBuilder().setCode(bMError.getCode()).setDescription(bMError.getMessage()).build();
    }

    private static boolean f(AdExtension.EventConfiguration eventConfiguration, final int i10, long j10, long j11, AdsType adsType, String str, Double d10, Struct struct, final BMError bMError) {
        if (eventConfiguration != null) {
            try {
                if (eventConfiguration.getActionsList().contains(Integer.valueOf(i10))) {
                    String url = eventConfiguration.getUrl();
                    if (TextUtils.isEmpty(url)) {
                        return false;
                    }
                    if (bMError == null) {
                        Logger.d(new ga.b() { // from class: z9.c
                            @Override // ga.b
                            public final Object get() {
                                return e.c(i10);
                            }
                        });
                    } else {
                        Logger.d(new ga.b() { // from class: z9.d
                            @Override // ga.b
                            public final Object get() {
                                return e.d(i10, bMError);
                            }
                        });
                    }
                    SDKEvent.Builder finishTime = SDKEvent.newBuilder().setAction(i10).setContext(eventConfiguration.getContext()).setStartTime(ProtoUtils.msToTimestamp(j10)).setFinishTime(ProtoUtils.msToTimestamp(j11));
                    if (adsType != null) {
                        finishTime.setAdType(StringValue.newBuilder().setValue(adsType.getName()).build());
                    }
                    if (!TextUtils.isEmpty(str)) {
                        finishTime.setNetwork(StringValue.newBuilder().setValue(str).build());
                    }
                    if (d10 != null) {
                        finishTime.setPrice(d10.doubleValue());
                    }
                    if (struct != null) {
                        finishTime.setCustomParams(struct);
                    }
                    if (bMError != null) {
                        Error.Builder error = Error.newBuilder().setError(e(bMError));
                        BMError errorExtension = bMError.getErrorExtension();
                        if (errorExtension != null) {
                            error.setReason(e(errorExtension));
                        }
                        finishTime.setError(error);
                    }
                    new ApiRequest.Builder().url(url).setMethod(NetworkRequest.Method.Post).setDataBinder(new ApiRequest.ApiEventDataBinder()).setRequestData(finishTime.build()).request();
                    return true;
                }
            } catch (Throwable th) {
                Logger.w(th);
            }
        }
        return false;
    }

    public void setDefaultEventConfiguration(@Nullable AdExtension.EventConfiguration eventConfiguration) {
        if (eventConfiguration != null && eventConfiguration.equals(AdExtension.EventConfiguration.getDefaultInstance())) {
            eventConfiguration = null;
        }
        this.f83566a = eventConfiguration;
    }

    @Override // z9.b
    public void trackEvent(@NonNull k kVar, @NonNull TrackEventType trackEventType, @Nullable j jVar, @Nullable AdsType adsType, @Nullable BMError bMError, @Nullable a aVar) {
        long jCurrentTimeMillis;
        long finishTimeMs;
        String networkName;
        Double price;
        Struct customParams;
        if (bMError == null || bMError.isTrackError()) {
            if (jVar != null) {
                jCurrentTimeMillis = jVar.getStartTimeMs();
                finishTimeMs = jVar.getFinishTimeMs();
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
                finishTimeMs = jCurrentTimeMillis;
            }
            if (aVar != null) {
                networkName = aVar.getNetworkName();
                price = aVar.getPrice();
                customParams = aVar.getCustomParams();
            } else {
                networkName = null;
                price = null;
                customParams = null;
            }
            int actionValue = trackEventType.getActionValue();
            if (f(kVar.getEventConfiguration(), actionValue, jCurrentTimeMillis, finishTimeMs, adsType, networkName, price, customParams, bMError)) {
                return;
            }
            f(this.f83566a, actionValue, jCurrentTimeMillis, finishTimeMs, adsType, networkName, price, customParams, bMError);
        }
    }

    public e(@Nullable AdExtension.EventConfiguration eventConfiguration) {
        setDefaultEventConfiguration(eventConfiguration);
    }
}
