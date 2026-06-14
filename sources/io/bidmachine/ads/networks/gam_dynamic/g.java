package io.bidmachine.ads.networks.gam_dynamic;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.explorestack.protobuf.StringValue;
import io.bidmachine.AdsFormat;
import io.bidmachine.NetworkAdUnit;
import io.bidmachine.core.Logger;
import io.bidmachine.protobuf.Waterfall;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes9.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ea.b f55680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final List f55681b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f55682c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Map f55683d = new WeakHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f55684e = new Object();

    public g(@NonNull String str) {
        this.f55680a = new ea.b(str + "AdManager");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String n(InternalAd internalAd) {
        return String.format("Remove ad from caches (%s, size - %s)", internalAd, Integer.valueOf(j(internalAd.getAdsFormat())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String o(NetworkAdUnit networkAdUnit, InternalAd internalAd) {
        return String.format("Reserve ad (networkAdUnitId - %s, %s, %s / %s)", networkAdUnit.getId(), internalAd, Integer.valueOf(l(internalAd.getAdsFormat())), Integer.valueOf(j(internalAd.getAdsFormat())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int p(InternalAd internalAd, InternalAd internalAd2) {
        return -Double.compare(internalAd.getPrice(), internalAd2.getPrice());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String q(InternalAd internalAd) {
        return String.format("Store ad (%s, size - %s)", internalAd, Integer.valueOf(j(internalAd.getAdsFormat())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String r(InternalAd internalAd) {
        return String.format("Remove cheapest ad (%s)", internalAd);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String s(NetworkAdUnit networkAdUnit, InternalAd internalAd) {
        return String.format("UnReserve ad (networkAdUnitId - %s, %s, %s / %s)", networkAdUnit.getId(), internalAd, Integer.valueOf(l(internalAd.getAdsFormat())), Integer.valueOf(j(internalAd.getAdsFormat())));
    }

    void A(InternalAd internalAd) {
        synchronized (this.f55684e) {
            try {
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : this.f55683d.entrySet()) {
                    if (((InternalAd) entry.getValue()).equals(internalAd)) {
                        arrayList.add((NetworkAdUnit) entry.getKey());
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    z((NetworkAdUnit) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    InternalAd g(AdsFormat adsFormat) {
        synchronized (this.f55682c) {
            try {
                for (int size = this.f55681b.size() - 1; size >= 0; size--) {
                    InternalAd internalAd = (InternalAd) this.f55681b.get(size);
                    if (internalAd.getAdsFormat() == adsFormat && !m(internalAd)) {
                        return internalAd;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    InternalAd h(AdsFormat adsFormat) {
        synchronized (this.f55682c) {
            try {
                for (InternalAd internalAd : this.f55681b) {
                    if (internalAd.getAdsFormat() == adsFormat && !m(internalAd)) {
                        return internalAd;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    List i(AdsFormat adsFormat) {
        synchronized (this.f55682c) {
            try {
                if (this.f55681b.isEmpty()) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (InternalAd internalAd : this.f55681b) {
                    if (internalAd.getAdsFormat() == adsFormat) {
                        Waterfall.Configuration.AdUnit adUnit = internalAd.getAdUnit();
                        Waterfall.Result.CachedAdUnit.Builder frozen = Waterfall.Result.CachedAdUnit.newBuilder().setPrice(adUnit.getPrice()).setFrozen(m(internalAd));
                        if (adUnit.getAdUnitId() != null) {
                            frozen.setAdUnitId(adUnit.getAdUnitId());
                        }
                        StringValue serverParams = adUnit.getServerParams();
                        if (serverParams != null) {
                            frozen.setServerParams(serverParams);
                        }
                        e0 internalAdLoadData = internalAd.getInternalAdLoadData();
                        if (internalAdLoadData != null) {
                            Waterfall.Result.EstimatedPrice price = internalAdLoadData.getPrice();
                            if (price != null) {
                                frozen.setEstimatedPrice(price);
                            }
                            String adResponse = internalAdLoadData.getAdResponse();
                            if (!TextUtils.isEmpty(adResponse)) {
                                frozen.setAdResponse(StringValue.newBuilder().setValue(adResponse).build());
                            }
                        }
                        arrayList.add(frozen.build());
                    }
                }
                return arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    int j(AdsFormat adsFormat) {
        int i10;
        synchronized (this.f55682c) {
            try {
                Iterator it = this.f55681b.iterator();
                i10 = 0;
                while (it.hasNext()) {
                    if (((InternalAd) it.next()).getAdsFormat() == adsFormat) {
                        i10++;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i10;
    }

    InternalAd k(NetworkAdUnit networkAdUnit) {
        InternalAd internalAd;
        synchronized (this.f55684e) {
            internalAd = (InternalAd) this.f55683d.get(networkAdUnit);
        }
        return internalAd;
    }

    int l(AdsFormat adsFormat) {
        int i10;
        synchronized (this.f55684e) {
            try {
                Iterator it = this.f55683d.values().iterator();
                i10 = 0;
                while (it.hasNext()) {
                    if (((InternalAd) it.next()).getAdsFormat() == adsFormat) {
                        i10++;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i10;
    }

    boolean m(InternalAd internalAd) {
        boolean zContainsValue;
        synchronized (this.f55684e) {
            zContainsValue = this.f55683d.containsValue(internalAd);
        }
        return zContainsValue;
    }

    boolean t(final InternalAd internalAd) {
        boolean zRemove;
        synchronized (this.f55682c) {
            try {
                zRemove = this.f55681b.remove(internalAd);
                if (zRemove) {
                    Logger.d(this.f55680a, new ga.b() { // from class: io.bidmachine.ads.networks.gam_dynamic.d
                        @Override // ga.b
                        public final Object get() {
                            return this.f55645a.n(internalAd);
                        }
                    });
                }
                A(internalAd);
            } catch (Throwable th) {
                throw th;
            }
        }
        return zRemove;
    }

    void u(final NetworkAdUnit networkAdUnit, final InternalAd internalAd) {
        synchronized (this.f55684e) {
            Logger.d(this.f55680a, new ga.b() { // from class: io.bidmachine.ads.networks.gam_dynamic.a
                @Override // ga.b
                public final Object get() {
                    return this.f55630a.o(networkAdUnit, internalAd);
                }
            });
            this.f55683d.put(networkAdUnit, internalAd);
        }
    }

    c0 v(NetworkAdUnit networkAdUnit, AdsFormat adsFormat) {
        synchronized (this.f55682c) {
            try {
                InternalAd internalAdH = h(adsFormat);
                if (internalAdH == null) {
                    return null;
                }
                u(networkAdUnit, internalAdH);
                return internalAdH;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void w(List list) {
        Collections.sort(list, new Comparator() { // from class: io.bidmachine.ads.networks.gam_dynamic.f
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return g.p((InternalAd) obj, (InternalAd) obj2);
            }
        });
    }

    void x(final InternalAd internalAd) {
        synchronized (this.f55682c) {
            try {
                if (this.f55681b.contains(internalAd)) {
                    return;
                }
                this.f55681b.add(internalAd);
                w(this.f55681b);
                Logger.d(this.f55680a, new ga.b() { // from class: io.bidmachine.ads.networks.gam_dynamic.e
                    @Override // ga.b
                    public final Object get() {
                        return this.f55673a.q(internalAd);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    InternalAd y(InternalAd internalAd, int i10) {
        synchronized (this.f55682c) {
            try {
                AdsFormat adsFormat = internalAd.getAdsFormat();
                InternalAd internalAd2 = null;
                if (j(adsFormat) >= i10) {
                    final InternalAd internalAdG = g(adsFormat);
                    if (internalAdG != null && internalAdG.getPrice() <= internalAd.getPrice()) {
                        Logger.d(this.f55680a, new ga.b() { // from class: io.bidmachine.ads.networks.gam_dynamic.c
                            @Override // ga.b
                            public final Object get() {
                                return g.r(internalAdG);
                            }
                        });
                        t(internalAdG);
                        internalAd2 = internalAdG;
                    }
                    return null;
                }
                x(internalAd);
                return internalAd2;
            } finally {
            }
        }
    }

    void z(final NetworkAdUnit networkAdUnit) {
        synchronized (this.f55684e) {
            try {
                final InternalAd internalAd = (InternalAd) this.f55683d.remove(networkAdUnit);
                if (internalAd != null) {
                    Logger.d(this.f55680a, new ga.b() { // from class: io.bidmachine.ads.networks.gam_dynamic.b
                        @Override // ga.b
                        public final Object get() {
                            return this.f55635a.s(networkAdUnit, internalAd);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
