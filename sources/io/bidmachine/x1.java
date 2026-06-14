package io.bidmachine;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.ApiRequest;
import io.bidmachine.core.Logger;
import io.bidmachine.core.NetworkRequest;
import io.bidmachine.utils.BMError;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
class x1 implements z9.b {

    class a implements NetworkRequest.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f65076a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z9.j f65077b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TrackEventType f65078c;

        a(List list, z9.j jVar, TrackEventType trackEventType) {
            this.f65076a = list;
            this.f65077b = jVar;
            this.f65078c = trackEventType;
        }

        @Override // io.bidmachine.core.NetworkRequest.b
        public void onSuccess(@Nullable String str) {
        }

        @Override // io.bidmachine.core.NetworkRequest.b
        public void onFail(@Nullable BMError bMError) {
            if (bMError == null) {
                bMError = BMError.internal("Failed to track URL");
            }
            x1.o(this.f65076a, this.f65077b, this.f65078c.getActionValue(), bMError);
        }
    }

    class b implements NetworkRequest.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f65079a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z9.j f65080b;

        b(List list, z9.j jVar) {
            this.f65079a = list;
            this.f65080b = jVar;
        }

        @Override // io.bidmachine.core.NetworkRequest.b
        public void onSuccess(@Nullable String str) {
        }

        @Override // io.bidmachine.core.NetworkRequest.b
        public void onFail(@Nullable BMError bMError) {
            if (bMError == null) {
                bMError = BMError.internal("Failed to track URL");
            }
            x1.o(this.f65079a, this.f65080b, TrackEventType.Error.getActionValue(), bMError);
        }
    }

    x1() {
    }

    private static List e(z9.k kVar, TrackEventType trackEventType) {
        List listU = g2.e().u(trackEventType);
        ArrayList arrayList = listU != null ? new ArrayList(listU) : null;
        List<String> trackingUrls = kVar.getTrackingUrls(trackEventType);
        if (trackingUrls == null) {
            return arrayList;
        }
        if (arrayList == null) {
            return new ArrayList(trackingUrls);
        }
        arrayList.addAll(trackingUrls);
        return arrayList;
    }

    private static void f(String str, NetworkRequest.b bVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        new ApiRequest.Builder().url(str).setMethod(NetworkRequest.Method.Get).setDataBinder(new ApiRequest.ApiTrackerDataBinder()).setCallback(bVar).request();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String g(int i10, BMError bMError) {
        return String.format("Dispatching error event to server - (%s-%s) - %s", Integer.valueOf(i10), Integer.valueOf(bMError.getCode()), bMError.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String h(TrackEventType trackEventType) {
        return String.format("Dispatching event to server - %s", trackEventType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String i(BMError bMError) {
        return String.format("Dispatching tracking fail to server - %s", bMError);
    }

    private static String j(String str, String str2, Object obj) {
        return str.replace("${" + str2 + "}", String.valueOf(obj)).replace("%24%7B" + str2 + "%7D", String.valueOf(obj));
    }

    private static String k(String str, Map map) {
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getKey();
                Object value = entry.getValue();
                if (!TextUtils.isEmpty(str2) && value != null) {
                    str = j(str, str2, value);
                }
            }
        }
        return str;
    }

    static String l(String str, z9.j jVar, int i10, int i11, z9.a aVar) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strJ = j(j(j(str, Constants.URL_MACROS_BM_EVENT_CODE, Integer.valueOf(i10)), Constants.URL_MACROS_BM_ACTION_CODE, Integer.valueOf(i10)), Constants.URL_MACROS_BM_ERROR_REASON, Integer.valueOf(i11));
        if (aVar != null) {
            String networkName = aVar.getNetworkName();
            if (networkName != null) {
                strJ = j(strJ, Constants.URL_MACROS_AUCTION_SEAT_ID, networkName);
            }
            Double price = aVar.getPrice();
            if (price != null) {
                strJ = j(strJ, Constants.URL_MACROS_AUCTION_PRICE, price);
            }
        }
        return jVar != null ? k(j(j(strJ, Constants.URL_MACROS_BM_ACTION_START, Long.valueOf(jVar.getStartTimeMs())), Constants.URL_MACROS_BM_ACTION_FINISH, Long.valueOf(jVar.getFinishTimeMs())), jVar.getEventParameters()) : strJ;
    }

    private static void m(List list, List list2, z9.j jVar, final int i10, final BMError bMError) {
        if (list != null && bMError.isTrackError()) {
            Logger.d(new ga.b() { // from class: io.bidmachine.u1
                @Override // ga.b
                public final Object get() {
                    return x1.g(i10, bMError);
                }
            });
            Iterator it = list.iterator();
            while (it.hasNext()) {
                f(l((String) it.next(), jVar, i10, bMError.getCode(), null), new b(list2, jVar));
            }
        }
    }

    private static void n(List list, List list2, z9.j jVar, final TrackEventType trackEventType, z9.a aVar) {
        if (list == null) {
            return;
        }
        Logger.d(new ga.b() { // from class: io.bidmachine.v1
            @Override // ga.b
            public final Object get() {
                return x1.h(trackEventType);
            }
        });
        Iterator it = list.iterator();
        while (it.hasNext()) {
            f(l((String) it.next(), jVar, trackEventType.getActionValue(), -1, aVar), new a(list2, jVar, trackEventType));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void o(List list, z9.j jVar, int i10, final BMError bMError) {
        if (list != null && bMError.isTrackError()) {
            Logger.d(new ga.b() { // from class: io.bidmachine.w1
                @Override // ga.b
                public final Object get() {
                    return x1.i(bMError);
                }
            });
            Iterator it = list.iterator();
            while (it.hasNext()) {
                f(l((String) it.next(), jVar, i10, bMError.getCode(), null), null);
            }
        }
    }

    @Override // z9.b
    public void trackEvent(@NonNull z9.k kVar, @NonNull TrackEventType trackEventType, @Nullable z9.j jVar, @Nullable AdsType adsType, @Nullable BMError bMError, @Nullable z9.a aVar) {
        if (bMError != null) {
            m(e(kVar, TrackEventType.Error), e(kVar, TrackEventType.TrackingError), jVar, trackEventType.getActionValue(), bMError);
        } else {
            n(e(kVar, trackEventType), e(kVar, TrackEventType.TrackingError), jVar, trackEventType, aVar);
        }
    }
}
