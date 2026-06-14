package io.bidmachine.ads.networks.gam_dynamic;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.AdsFormat;
import io.bidmachine.ExpirationHandler;
import io.bidmachine.core.Logger;
import io.bidmachine.core.Utils;
import io.bidmachine.protobuf.Waterfall;
import io.bidmachine.utils.BMError;
import io.bidmachine.utils.ProtoUtils;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes9.dex */
public abstract class InternalAd implements c0, ExpirationHandler.Listener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ea.b f55613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t0 f55614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AdsFormat f55615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Waterfall.Configuration.AdUnit f55616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d0 f55617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ExpirationHandler f55618f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private WeakReference f55621i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private e0 f55622j;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile Status f55620h = Status.Idle;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map f55619g = new ConcurrentHashMap();

    enum Status {
        Idle,
        Loading,
        Loaded,
        Showing,
        Shown,
        Expired
    }

    InternalAd(r0 r0Var, t0 t0Var, AdsFormat adsFormat, Waterfall.Configuration.AdUnit adUnit, d0 d0Var) {
        this.f55613a = new ea.b(r0Var.getNetworkName() + "Ad");
        this.f55614b = t0Var;
        this.f55615c = adsFormat;
        this.f55616d = adUnit;
        this.f55617e = d0Var;
        this.f55618f = new ExpirationHandler(adUnit.getExpirationTime(), this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String n() {
        return String.format("destroy (%s)", GAMUtils.toString(this.f55616d));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String o() {
        return String.format("load (%s)", GAMUtils.toString(this.f55616d));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(Context context, o0 o0Var) {
        try {
            y(Status.Loading);
            loadAd(context, o0Var);
        } catch (Throwable th) {
            Logger.w(th);
            o0Var.onAdLoadFailed(this, BMError.throwable("Exception loading InternalAd object", th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String q(Waterfall.Result.EstimatedPrice estimatedPrice) {
        return String.format("onAdLoaded (%s, %s)", GAMUtils.toString(this.f55616d), GAMUtils.toString(estimatedPrice));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String r() {
        return String.format("onAdShown (%s)", GAMUtils.toString(this.f55616d));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String s() {
        return String.format("onExpired (%s)", GAMUtils.toString(this.f55616d));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String t(Waterfall.Result.EstimatedPrice estimatedPrice) {
        return String.format("onPaidEvent (%s, %s)", GAMUtils.toString(this.f55616d), GAMUtils.toString(estimatedPrice));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u() {
        try {
            j();
        } catch (Throwable th) {
            Logger.w(th);
        }
    }

    public void destroy() {
        i(m());
    }

    @Nullable
    public g0 getAdPresentListener() {
        WeakReference weakReference = this.f55621i;
        if (weakReference != null) {
            return (g0) weakReference.get();
        }
        return null;
    }

    @NonNull
    public Waterfall.Configuration.AdUnit getAdUnit() {
        return this.f55616d;
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.c0
    @NonNull
    public String getAdUnitId() {
        return getAdUnit().getAdUnitId();
    }

    @NonNull
    public AdsFormat getAdsFormat() {
        return this.f55615c;
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.c0
    @NonNull
    public Map<String, Object> getCustomParamsMap() {
        return this.f55619g;
    }

    @Nullable
    public e0 getInternalAdLoadData() {
        return this.f55622j;
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.c0
    public double getPrice() {
        return getAdUnit().getPrice();
    }

    void i(boolean z10) {
        try {
            Logger.d(this.f55613a, new ga.b() { // from class: io.bidmachine.ads.networks.gam_dynamic.x
                @Override // ga.b
                public final Object get() {
                    return this.f55743a.n();
                }
            });
            WeakReference weakReference = this.f55621i;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.f55621i = null;
            if (z10) {
                x();
            }
            this.f55617e.onAdDestroyed(this, z10);
        } catch (Throwable th) {
            Logger.w(th);
        }
    }

    protected abstract void j();

    boolean k() {
        return this.f55620h == Status.Expired;
    }

    boolean l() {
        return this.f55620h == Status.Loaded;
    }

    protected abstract void loadAd(Context context, o0 o0Var);

    boolean m() {
        Status status = this.f55620h;
        return status != null && status.ordinal() >= Status.Shown.ordinal();
    }

    public void onAdLoaded(@Nullable e0 e0Var) {
        this.f55622j = e0Var;
        final Waterfall.Result.EstimatedPrice price = e0Var != null ? e0Var.getPrice() : null;
        Logger.d(this.f55613a, new ga.b() { // from class: io.bidmachine.ads.networks.gam_dynamic.v
            @Override // ga.b
            public final Object get() {
                return this.f55738a.q(price);
            }
        });
        String strEncodeToString = ProtoUtils.encodeToString(price);
        if (strEncodeToString != null) {
            setCustomParam("gam_estimated_price", strEncodeToString);
        }
        y(Status.Loaded);
        this.f55618f.start();
    }

    public void onAdShown() {
        Logger.d(this.f55613a, new ga.b() { // from class: io.bidmachine.ads.networks.gam_dynamic.y
            @Override // ga.b
            public final Object get() {
                return this.f55745a.r();
            }
        });
        this.f55617e.onAdShown(this);
        y(Status.Shown);
        this.f55618f.stop();
    }

    @Override // io.bidmachine.ExpirationHandler.Listener
    public void onExpired() {
        if (m()) {
            return;
        }
        Logger.d(this.f55613a, new ga.b() { // from class: io.bidmachine.ads.networks.gam_dynamic.w
            @Override // ga.b
            public final Object get() {
                return this.f55740a.s();
            }
        });
        this.f55617e.onAdExpired(this);
        y(Status.Expired);
        g0 adPresentListener = getAdPresentListener();
        if (adPresentListener != null) {
            adPresentListener.onAdExpired();
        }
        i(true);
    }

    public void onPaidEvent(@NonNull final Waterfall.Result.EstimatedPrice estimatedPrice) {
        Logger.d(this.f55613a, new ga.b() { // from class: io.bidmachine.ads.networks.gam_dynamic.u
            @Override // ga.b
            public final Object get() {
                return this.f55734a.t(estimatedPrice);
            }
        });
        String strEncodeToString = ProtoUtils.encodeToString(estimatedPrice);
        if (strEncodeToString != null) {
            setCustomParam("gam_estimated_price", strEncodeToString);
        }
        this.f55617e.onPaidEvent(this);
    }

    public void setAdPresentListener(@Nullable g0 g0Var) {
        this.f55621i = new WeakReference(g0Var);
    }

    public void setCustomParam(@NonNull String str, @NonNull Object obj) {
        this.f55619g.put(str, obj);
    }

    @NonNull
    public String toString() {
        return this.f55613a + ", " + GAMUtils.toString(this.f55616d);
    }

    final void v(Context context, final o0 o0Var) {
        Logger.d(this.f55613a, new ga.b() { // from class: io.bidmachine.ads.networks.gam_dynamic.a0
            @Override // ga.b
            public final Object get() {
                return this.f55633a.o();
            }
        });
        final Context applicationContext = context.getApplicationContext();
        Utils.onUiThread(new Runnable() { // from class: io.bidmachine.ads.networks.gam_dynamic.b0
            @Override // java.lang.Runnable
            public final void run() {
                this.f55638a.p(applicationContext, o0Var);
            }
        });
    }

    protected void w(Runnable runnable) {
        this.f55614b.execute(runnable);
    }

    void x() {
        this.f55618f.stop();
        Utils.onUiThread(new Runnable() { // from class: io.bidmachine.ads.networks.gam_dynamic.z
            @Override // java.lang.Runnable
            public final void run() {
                this.f55746a.u();
            }
        });
    }

    void y(Status status) {
        this.f55620h = status;
    }
}
