package io.bidmachine.ads.networks.gam;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.AdsFormat;
import io.bidmachine.ExpirationHandler;
import io.bidmachine.core.Logger;
import io.bidmachine.core.Utils;
import io.bidmachine.utils.BMError;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes9.dex */
public abstract class InternalGAMAd implements ExpirationHandler.Listener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ea.b f55525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f55526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AdsFormat f55527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s f55528d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ExpirationHandler f55529e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile Status f55530f = Status.Idle;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private WeakReference f55531g;

    enum Status {
        Idle,
        Loading,
        Loaded,
        Showing,
        Shown,
        Expired
    }

    InternalGAMAd(j jVar, AdsFormat adsFormat, s sVar) {
        this.f55525a = new ea.b(jVar.getNetworkName() + "Ad");
        this.f55526b = jVar;
        this.f55527c = adsFormat;
        this.f55528d = sVar;
        this.f55529e = new ExpirationHandler(jVar.getExpirationTimeMs(), this);
    }

    private void h(boolean z10) {
        Logger.d(this.f55525a, new ga.b() { // from class: io.bidmachine.ads.networks.gam.w
            @Override // ga.b
            public final Object get() {
                return this.f55606a.m();
            }
        });
        WeakReference weakReference = this.f55531g;
        if (weakReference != null) {
            weakReference.clear();
            this.f55531g = null;
        }
        this.f55529e.stop();
        this.f55526b.u(this, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String m() {
        return String.format("destroy (%s)", this.f55528d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String n() {
        return String.format("load (%s)", this.f55528d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(Context context, m0 m0Var) {
        try {
            v(Status.Loading);
            loadAd(context, m0Var);
        } catch (Throwable th) {
            Logger.w(th);
            m0Var.onAdLoadFailed(this, BMError.throwable("Exception loading InternalGAM object", th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String p() {
        return String.format("onAdLoaded (%s)", this.f55528d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String q() {
        return String.format("onAdShown (%s)", this.f55528d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String r() {
        return String.format("onExpired (%s)", this.f55528d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s() {
        try {
            i();
        } catch (Throwable th) {
            Logger.w(th);
        }
    }

    public void destroy() {
        h(l());
    }

    @Nullable
    public c0 getAdPresentListener() {
        WeakReference weakReference = this.f55531g;
        if (weakReference != null) {
            return (c0) weakReference.get();
        }
        return null;
    }

    @NonNull
    public String getAdUnitId() {
        return getGamUnitData().getAdUnitId();
    }

    @NonNull
    public AdsFormat getAdsFormat() {
        return this.f55527c;
    }

    @NonNull
    public j getGamLoader() {
        return this.f55526b;
    }

    @NonNull
    public s getGamUnitData() {
        return this.f55528d;
    }

    public float getScope() {
        return getGamUnitData().getScore();
    }

    protected abstract void i();

    boolean j() {
        return this.f55530f == Status.Expired;
    }

    boolean k() {
        return this.f55530f == Status.Loaded;
    }

    boolean l() {
        Status status = this.f55530f;
        return status != null && status.ordinal() >= Status.Shown.ordinal();
    }

    protected abstract void loadAd(Context context, m0 m0Var);

    public void onAdLoaded() {
        Logger.d(this.f55525a, new ga.b() { // from class: io.bidmachine.ads.networks.gam.x
            @Override // ga.b
            public final Object get() {
                return this.f55607a.p();
            }
        });
        v(Status.Loaded);
        this.f55529e.start();
    }

    public void onAdShown() {
        Logger.d(this.f55525a, new ga.b() { // from class: io.bidmachine.ads.networks.gam.u
            @Override // ga.b
            public final Object get() {
                return this.f55604a.q();
            }
        });
        this.f55526b.v(this);
        v(Status.Shown);
        this.f55529e.stop();
    }

    @Override // io.bidmachine.ExpirationHandler.Listener
    public void onExpired() {
        if (l()) {
            return;
        }
        Logger.d(this.f55525a, new ga.b() { // from class: io.bidmachine.ads.networks.gam.v
            @Override // ga.b
            public final Object get() {
                return this.f55605a.r();
            }
        });
        v(Status.Expired);
        c0 adPresentListener = getAdPresentListener();
        if (adPresentListener != null) {
            adPresentListener.onAdExpired();
        }
        h(true);
        this.f55526b.s(this.f55527c);
    }

    public void setAdPresentListener(@Nullable c0 c0Var) {
        this.f55531g = new WeakReference(c0Var);
    }

    final void t(Context context, final m0 m0Var) {
        Logger.d(this.f55525a, new ga.b() { // from class: io.bidmachine.ads.networks.gam.y
            @Override // ga.b
            public final Object get() {
                return this.f55608a.n();
            }
        });
        final Context applicationContext = context.getApplicationContext();
        Utils.onUiThread(new Runnable() { // from class: io.bidmachine.ads.networks.gam.z
            @Override // java.lang.Runnable
            public final void run() {
                this.f55609a.o(applicationContext, m0Var);
            }
        });
    }

    @NonNull
    public String toString() {
        return this.f55525a + ", " + getGamUnitData();
    }

    final void u() {
        Utils.onUiThread(new Runnable() { // from class: io.bidmachine.ads.networks.gam.a0
            @Override // java.lang.Runnable
            public final void run() {
                this.f55544a.s();
            }
        });
    }

    void v(Status status) {
        this.f55530f = status;
    }
}
