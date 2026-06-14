package io.bidmachine.ads.networks.gam_dynamic;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.explorestack.protobuf.StringValue;
import io.bidmachine.AdsFormat;
import io.bidmachine.TrackEventType;
import io.bidmachine.core.Logger;
import io.bidmachine.protobuf.Waterfall;
import io.bidmachine.utils.BMError;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
class k1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ea.b f55698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f55699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r0 f55700c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AdsFormat f55701e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final v6.b f55702f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final g f55703g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final j f55704h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final o f55705i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final t0 f55706j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f55707k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final Queue f55708l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final int f55710n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final c f55711o;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final Queue f55709m = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final AtomicBoolean f55712p = new AtomicBoolean(false);

    class a implements d0 {
        a() {
        }

        @Override // io.bidmachine.ads.networks.gam_dynamic.d0
        public void onAdDestroyed(@NonNull InternalAd internalAd, boolean z10) {
            if (z10) {
                k1.this.w(internalAd);
            } else {
                k1.this.f55703g.A(internalAd);
            }
        }

        @Override // io.bidmachine.ads.networks.gam_dynamic.d0
        public void onAdExpired(@NonNull InternalAd internalAd) {
            k1.this.y(TrackEventType.AdUnitExpired, internalAd);
        }

        @Override // io.bidmachine.ads.networks.gam_dynamic.d0
        public void onAdShown(@NonNull InternalAd internalAd) {
            k1.this.w(internalAd);
            k1.this.y(TrackEventType.AdUnitShown, internalAd);
        }

        @Override // io.bidmachine.ads.networks.gam_dynamic.d0
        public void onPaidEvent(@NonNull InternalAd internalAd) {
            k1.this.y(TrackEventType.AdUnitPaidEvent, internalAd);
        }
    }

    class b implements o0 {
        b() {
        }

        @Override // io.bidmachine.ads.networks.gam_dynamic.o0
        public void onAdLoadFailed(@NonNull InternalAd internalAd, @NonNull BMError bMError) {
            Waterfall.Configuration.AdUnit adUnit = internalAd.getAdUnit();
            k1.this.z(TrackEventType.AdUnitLoadFinish, adUnit, internalAd, bMError);
            k1.this.y(TrackEventType.AdUnitLoss, internalAd);
            k1.this.i(adUnit, Waterfall.Result.AdUnit.Status.STATUS_ERROR, null, bMError);
            internalAd.destroy();
            k1 k1Var = k1.this;
            k1Var.u(Long.valueOf(k1Var.l(adUnit)));
        }

        @Override // io.bidmachine.ads.networks.gam_dynamic.o0
        public void onAdLoaded(@NonNull InternalAd internalAd, @Nullable e0 e0Var) {
            k1.this.y(TrackEventType.AdUnitLoadFinish, internalAd);
            k1.this.y(TrackEventType.AdUnitWin, internalAd);
            k1.this.i(internalAd.getAdUnit(), Waterfall.Result.AdUnit.Status.STATUS_SUCCESS, e0Var, null);
            InternalAd internalAdY = k1.this.f55703g.y(internalAd, k1.this.f55710n);
            if (internalAdY != null) {
                k1.this.y(TrackEventType.AdUnitCheapestDequeued, internalAdY);
                internalAdY.destroy();
            }
            k1.this.f55711o.onAdLoaded();
            k1.this.u(null);
        }
    }

    public interface c {
        void onAdLoaded();

        void onWaterfallLoadCompleted(@NonNull Queue<Waterfall.Result.AdUnit> queue);
    }

    public k1(@NonNull Context context, @NonNull r0 r0Var, @NonNull AdsFormat adsFormat, @NonNull v6.b bVar, @NonNull o oVar, @NonNull g gVar, @NonNull j jVar, @NonNull t0 t0Var, @Nullable String str, @NonNull List<Waterfall.Configuration.AdUnit> list, int i10, @NonNull c cVar) {
        this.f55698a = new ea.b(r0Var.getNetworkName() + "WaterfallLoader");
        this.f55699b = context.getApplicationContext();
        this.f55700c = r0Var;
        this.f55701e = adsFormat;
        this.f55702f = bVar;
        this.f55705i = oVar;
        this.f55703g = gVar;
        this.f55704h = jVar;
        this.f55706j = t0Var;
        this.f55707k = str;
        this.f55708l = new ConcurrentLinkedQueue(list);
        this.f55710n = i10;
        this.f55711o = cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String n() {
        return String.format("(%s) Polling started (waterfallId - %s, ad unit count - %s)", this.f55701e, this.f55707k, Integer.valueOf(this.f55708l.size()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String o(long j10) {
        return String.format("(%s) Execution ad unit load started after %s ms", this.f55701e, Long.valueOf(j10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String p() {
        return String.format("(%s) Stop polling. Waterfall already filled with expensive ads", this.f55701e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String q() {
        return String.format("(%s) Can't create InternalAd", this.f55701e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(Waterfall.Configuration.AdUnit adUnit) {
        InternalAd internalAdG = this.f55703g.g(this.f55701e);
        if (internalAdG != null && adUnit.getPrice() <= internalAdG.getAdUnit().getPrice() && this.f55703g.j(this.f55701e) >= this.f55710n) {
            Logger.d(this.f55698a, new ga.b() { // from class: io.bidmachine.ads.networks.gam_dynamic.i1
                @Override // ga.b
                public final Object get() {
                    return this.f55693a.p();
                }
            });
            i(adUnit, Waterfall.Result.AdUnit.Status.STATUS_SKIPPED, null, null);
            Iterator it = this.f55708l.iterator();
            while (it.hasNext()) {
                i((Waterfall.Configuration.AdUnit) it.next(), Waterfall.Result.AdUnit.Status.STATUS_SKIPPED, null, null);
            }
            v();
            return;
        }
        try {
            InternalAd internalAdCreateAd = this.f55702f.createAd(this.f55700c, this.f55706j, this.f55701e, adUnit, new a());
            if (internalAdCreateAd == null) {
                Logger.d(this.f55698a, new ga.b() { // from class: io.bidmachine.ads.networks.gam_dynamic.j1
                    @Override // ga.b
                    public final Object get() {
                        return this.f55697a.q();
                    }
                });
                i(adUnit, Waterfall.Result.AdUnit.Status.STATUS_SKIPPED, null, BMError.internal("Can't create InternalAd"));
                u(null);
            } else {
                if (!TextUtils.isEmpty(this.f55707k)) {
                    internalAdCreateAd.setCustomParam("gam_waterfall_id", this.f55707k);
                    internalAdCreateAd.setCustomParam("gam_ad_unit_id", adUnit.getAdUnitId());
                }
                internalAdCreateAd.v(this.f55699b, new b());
                y(TrackEventType.AdUnitLoadStart, internalAdCreateAd);
            }
        } catch (Throwable th) {
            Logger.w(th);
            i(adUnit, Waterfall.Result.AdUnit.Status.STATUS_SKIPPED, null, BMError.throwable("Exception loading InternalAd object", th));
            u(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String s() {
        StringBuilder sb2 = new StringBuilder(String.format("(%s) Polling completed (waterfallId - %s, ad unit count - %s)", this.f55701e, this.f55707k, Integer.valueOf(this.f55709m.size())));
        Iterator it = this.f55709m.iterator();
        while (it.hasNext()) {
            sb2.append(String.format("\n> %s", GAMUtils.toString((Waterfall.Result.AdUnit) it.next())));
        }
        return sb2.toString();
    }

    void i(Waterfall.Configuration.AdUnit adUnit, Waterfall.Result.AdUnit.Status status, e0 e0Var, BMError bMError) {
        this.f55709m.add(k(adUnit, status, e0Var, bMError));
    }

    long j(Waterfall.Configuration.AdUnit adUnit, Long l10) {
        long jM = m(adUnit);
        return l10 != null ? jM + l10.longValue() : jM;
    }

    Waterfall.Result.AdUnit k(Waterfall.Configuration.AdUnit adUnit, Waterfall.Result.AdUnit.Status status, e0 e0Var, BMError bMError) {
        Waterfall.Result.AdUnit.Builder price = Waterfall.Result.AdUnit.newBuilder().setStatus(status).setPrice(adUnit.getPrice());
        if (adUnit.getAdUnitId() != null) {
            price.setAdUnitId(adUnit.getAdUnitId());
        }
        StringValue serverParams = adUnit.getServerParams();
        if (serverParams != null) {
            price.setServerParams(serverParams);
        }
        if (e0Var != null) {
            Waterfall.Result.EstimatedPrice price2 = e0Var.getPrice();
            if (price2 != null) {
                price.setEstimatedPrice(price2);
            }
            String adResponse = e0Var.getAdResponse();
            if (!TextUtils.isEmpty(adResponse)) {
                price.setAdResponse(StringValue.newBuilder().setValue(adResponse).build());
            }
        }
        if (bMError != null) {
            price.setError(Waterfall.Result.AdUnit.Error.newBuilder().setCode(bMError.getCode()).setDescription(bMError.getMessage()));
        }
        return price.build();
    }

    long l(Waterfall.Configuration.AdUnit adUnit) {
        if ((adUnit.hasSleepTimeAfter() ? adUnit.getSleepTimeAfter() : null) != null) {
            return r3.getValue();
        }
        return 0L;
    }

    long m(Waterfall.Configuration.AdUnit adUnit) {
        if ((adUnit.hasSleepTimeBefore() ? adUnit.getSleepTimeBefore() : null) != null) {
            return r3.getValue();
        }
        return 0L;
    }

    @Override // java.lang.Runnable
    public void run() {
        t();
    }

    void t() {
        if (this.f55712p.compareAndSet(false, true)) {
            Logger.d(this.f55698a, new ga.b() { // from class: io.bidmachine.ads.networks.gam_dynamic.e1
                @Override // ga.b
                public final Object get() {
                    return this.f55677a.n();
                }
            });
            x(TrackEventType.WaterfallLoadStart);
            u(null);
        }
    }

    void u(Long l10) {
        if (this.f55708l.isEmpty()) {
            v();
            return;
        }
        final Waterfall.Configuration.AdUnit adUnit = (Waterfall.Configuration.AdUnit) this.f55708l.poll();
        if (adUnit == null) {
            u(l10);
            return;
        }
        final long j10 = j(adUnit, l10);
        Logger.d(this.f55698a, new ga.b() { // from class: io.bidmachine.ads.networks.gam_dynamic.f1
            @Override // ga.b
            public final Object get() {
                return this.f55678a.o(j10);
            }
        });
        if (this.f55706j.execute(new Runnable() { // from class: io.bidmachine.ads.networks.gam_dynamic.g1
            @Override // java.lang.Runnable
            public final void run() {
                this.f55685a.r(adUnit);
            }
        }, j10)) {
            return;
        }
        v();
    }

    void v() {
        Logger.d(this.f55698a, new ga.b() { // from class: io.bidmachine.ads.networks.gam_dynamic.h1
            @Override // ga.b
            public final Object get() {
                return this.f55691a.s();
            }
        });
        x(TrackEventType.WaterfallLoadFinish);
        this.f55712p.set(false);
        this.f55711o.onWaterfallLoadCompleted(this.f55709m);
    }

    void w(InternalAd internalAd) {
        if (this.f55703g.t(internalAd)) {
            this.f55705i.cacheWaterfall(internalAd.getAdsFormat(), true);
        }
    }

    void x(TrackEventType trackEventType) {
        z(trackEventType, null, null, null);
    }

    void y(TrackEventType trackEventType, InternalAd internalAd) {
        z(trackEventType, internalAd.getAdUnit(), internalAd, null);
    }

    void z(TrackEventType trackEventType, Waterfall.Configuration.AdUnit adUnit, InternalAd internalAd, BMError bMError) {
        z9.a networkName = new z9.a().setNetworkName(this.f55700c.getNetworkKey());
        if (adUnit != null) {
            networkName.setPrice(Double.valueOf(adUnit.getPrice()));
        }
        if (internalAd != null) {
            networkName.setCustomParams(internalAd.getCustomParamsMap());
        }
        if (!TextUtils.isEmpty(this.f55707k)) {
            networkName.setCustomParam("gam_waterfall_id", this.f55707k);
        }
        this.f55704h.trackEvent(trackEventType, this.f55701e, networkName, bMError);
    }
}
