package b7;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.explorestack.protobuf.Any;
import com.explorestack.protobuf.InvalidProtocolBufferException;
import com.explorestack.protobuf.adcom.Ad;
import io.bidmachine.AdContentType;
import io.bidmachine.AdsType;
import io.bidmachine.BidMachineTrackingObject;
import io.bidmachine.ContextProvider;
import io.bidmachine.HeaderBiddingAdRequestParams;
import io.bidmachine.HeaderBiddingAdapter;
import io.bidmachine.HeaderBiddingCollectParamsCallback;
import io.bidmachine.NetworkAdUnit;
import io.bidmachine.NetworkAdapter;
import io.bidmachine.NetworkConfig;
import io.bidmachine.NetworkRegistry;
import io.bidmachine.ProtoExtConstants;
import io.bidmachine.TrackEventType;
import io.bidmachine.core.Logger;
import io.bidmachine.core.Utils;
import io.bidmachine.protobuf.headerbidding.HeaderBiddingAd;
import io.bidmachine.protobuf.headerbidding.HeaderBiddingPlacement;
import io.bidmachine.utils.BMError;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes9.dex */
class g {

    /* JADX INFO: Access modifiers changed from: private */
    static final class a implements Runnable, HeaderBiddingAdRequestParams, HeaderBiddingCollectParamsCallback {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final Executor f4918l = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors() * 2);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContextProvider f4919a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final HeaderBiddingAdapter f4920b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final AdsType f4921c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final AdContentType f4922e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final aa.d f4923f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final NetworkAdUnit f4924g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private CountDownLatch f4926i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private HeaderBiddingPlacement.AdUnit f4927j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f4928k = false;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final z9.k f4925h = new BidMachineTrackingObject();

        a(ContextProvider contextProvider, HeaderBiddingAdapter headerBiddingAdapter, AdsType adsType, AdContentType adContentType, aa.d dVar, NetworkAdUnit networkAdUnit) {
            this.f4919a = contextProvider;
            this.f4920b = headerBiddingAdapter;
            this.f4921c = adsType;
            this.f4922e = adContentType;
            this.f4923f = dVar;
            this.f4924g = networkAdUnit;
        }

        private void f() {
            this.f4928k = true;
            this.f4926i.countDown();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ String i() {
            return String.format("%s (%s) - Header bidding collect fail: timeout", this.f4921c, this.f4922e);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ String j(BMError bMError) {
            return String.format("%s (%s) - Header bidding collect fail - %s", this.f4921c, this.f4922e, bMError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ String k() {
            return String.format("%s (%s) - Header bidding collect finished", this.f4921c, this.f4922e);
        }

        void d() {
            if (this.f4928k) {
                return;
            }
            Logger.d(this.f4920b.getKey(), new ga.b() { // from class: b7.d
                @Override // ga.b
                public final Object get() {
                    return this.f4914a.i();
                }
            });
            f();
        }

        void e(CountDownLatch countDownLatch) {
            this.f4925h.eventStart(TrackEventType.HeaderBiddingNetworkPrepare, new z9.j().withParameter("HB_NETWORK", this.f4920b.getKey()).withParameter("BM_AD_TYPE", this.f4921c.getName()));
            this.f4926i = countDownLatch;
            f4918l.execute(this);
        }

        HeaderBiddingPlacement.AdUnit g() {
            return this.f4927j;
        }

        @Override // io.bidmachine.HeaderBiddingAdRequestParams
        @NonNull
        public AdContentType getAdContentType() {
            return this.f4922e;
        }

        @Override // io.bidmachine.HeaderBiddingAdRequestParams
        @NonNull
        public AdsType getAdsType() {
            return this.f4921c;
        }

        boolean h() {
            return this.f4928k;
        }

        @Override // io.bidmachine.HeaderBiddingCollectParamsCallback
        public void onCollectFail(@NonNull final BMError bMError) {
            if (this.f4928k) {
                return;
            }
            Logger.d(this.f4920b.getKey(), new ga.b() { // from class: b7.f
                @Override // ga.b
                public final Object get() {
                    return this.f4916a.j(bMError);
                }
            });
            f();
            this.f4925h.eventFinish(TrackEventType.HeaderBiddingNetworkPrepare, this.f4921c, new z9.a().setNetworkName(this.f4920b.getKey()), bMError);
        }

        @Override // io.bidmachine.HeaderBiddingCollectParamsCallback
        public void onCollectFinished(@Nullable Map<String, String> map) {
            if (this.f4928k) {
                return;
            }
            this.f4927j = HeaderBiddingPlacement.AdUnit.newBuilder().setBidder(this.f4920b.getKey()).setBidderSdkver(this.f4920b.obtainNetworkSdkVersion()).putClientParams(ProtoExtConstants.AD_UNIT_ID, this.f4924g.getId()).putAllClientParams(this.f4924g.getMediationConfig()).putAllClientParams(map).build();
            Logger.d(this.f4920b.getKey(), new ga.b() { // from class: b7.e
                @Override // ga.b
                public final Object get() {
                    return this.f4915a.k();
                }
            });
            f();
            this.f4925h.eventFinish(TrackEventType.HeaderBiddingNetworkPrepare, this.f4921c, new z9.a().setNetworkName(this.f4920b.getKey()), null);
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f4920b.collectHeaderBiddingParams(this.f4919a, this.f4923f, this.f4924g, this, this);
            } catch (Throwable th) {
                Logger.w(th);
                onCollectFail(BMError.throwable("Exception collecting header bidding parameters", th));
            }
        }
    }

    g() {
    }

    private HeaderBiddingAd d(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Any any = (Any) it.next();
            if (any.is(HeaderBiddingAd.class)) {
                try {
                    return (HeaderBiddingAd) any.unpack(HeaderBiddingAd.class);
                } catch (InvalidProtocolBufferException e10) {
                    Logger.w(e10);
                }
            }
        }
        return null;
    }

    b9.b a(Ad ad2) {
        HeaderBiddingAd headerBiddingAdC = c(ad2);
        if (headerBiddingAdC != null) {
            return new c(ad2, headerBiddingAdC);
        }
        return null;
    }

    HeaderBiddingPlacement.Builder b(ContextProvider contextProvider, aa.d dVar, AdsType adsType, AdContentType adContentType, Collection collection, List list, int i10) {
        ArrayList<a> arrayList = new ArrayList();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            NetworkConfig networkConfig = (NetworkConfig) it.next();
            NetworkAdapter adapter = NetworkRegistry.getAdapter(networkConfig.getNetworkKey());
            if ((adapter instanceof HeaderBiddingAdapter) && adapter.isInitialized(contextProvider)) {
                for (NetworkAdUnit networkAdUnit : networkConfig.createNetworkAdUnitList(adsType, dVar, adContentType, adapter)) {
                    list.add(networkAdUnit);
                    arrayList.add(new a(contextProvider, (HeaderBiddingAdapter) adapter, adsType, adContentType, dVar, networkAdUnit));
                    it = it;
                }
            }
            it = it;
        }
        if (!arrayList.isEmpty()) {
            BidMachineTrackingObject bidMachineTrackingObject = new BidMachineTrackingObject();
            bidMachineTrackingObject.eventStart(TrackEventType.HeaderBiddingNetworksPrepare);
            try {
                CountDownLatch countDownLatch = new CountDownLatch(arrayList.size());
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((a) it2.next()).e(countDownLatch);
                }
                try {
                    countDownLatch.await(i10 > 0 ? i10 : 10L, TimeUnit.SECONDS);
                } catch (InterruptedException e10) {
                    Logger.w(e10);
                }
                ArrayList arrayList2 = null;
                for (a aVar : arrayList) {
                    HeaderBiddingPlacement.AdUnit adUnitG = aVar.g();
                    if (adUnitG != null) {
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(adUnitG);
                    } else if (!aVar.h()) {
                        aVar.d();
                    }
                }
                if (!Utils.isEmpty(arrayList2)) {
                    HeaderBiddingPlacement.Builder builderNewBuilder = HeaderBiddingPlacement.newBuilder();
                    builderNewBuilder.addAllAdUnits(arrayList2);
                    return builderNewBuilder;
                }
            } finally {
                bidMachineTrackingObject.eventFinish(TrackEventType.HeaderBiddingNetworksPrepare, adsType, (z9.a) null, (BMError) null);
            }
        }
        return null;
    }

    HeaderBiddingAd c(Ad ad2) {
        if (ad2.hasDisplay()) {
            Ad.Display display = ad2.getDisplay();
            headerBiddingAdD = display.hasBanner() ? d(display.getBanner().getExtProtoList()) : null;
            if (headerBiddingAdD == null && display.hasNative()) {
                headerBiddingAdD = d(display.getNative().getExtProtoList());
            }
        }
        return (headerBiddingAdD == null && ad2.hasVideo()) ? d(ad2.getVideo().getExtProtoList()) : headerBiddingAdD;
    }
}
