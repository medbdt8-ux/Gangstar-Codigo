package io.bidmachine.ads.networks.gam;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.unity3d.ads.core.domain.AndroidInitializeBoldSDK;
import io.bidmachine.AdsFormat;
import io.bidmachine.NetworkAdUnit;
import io.bidmachine.core.Logger;
import io.bidmachine.utils.BMError;
import io.bidmachine.utils.version.Version;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ea.b f55585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f55586b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r6.b f55587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final j f55588d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f55589e;

    o(Context context, r6.b bVar, String str, Map map, String str2, long j10, boolean z10) {
        this.f55585a = new ea.b(str + AndroidInitializeBoldSDK.MSG_NETWORK);
        this.f55587c = bVar;
        this.f55588d = new j(context, bVar, str, map, str2, j10);
        this.f55589e = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String h(NetworkAdUnit networkAdUnit) {
        return String.format("Fail to load banner (Can't find reserved GAMAd by network ad unit id - %s)", networkAdUnit.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String i(NetworkAdUnit networkAdUnit) {
        return String.format("Fail to load interstitial (Can't find reserved GAMAd by network ad unit id - %s)", networkAdUnit.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String j(NetworkAdUnit networkAdUnit) {
        return String.format("Fail to load rewarded (Can't find reserved GAMAd by network ad unit id - %s)", networkAdUnit.getId());
    }

    private void n(b0 b0Var, InternalGAMAd internalGAMAd, BMError bMError) {
        if (internalGAMAd != null) {
            try {
                internalGAMAd.destroy();
            } catch (Throwable unused) {
            }
        }
        if (bMError == null) {
            bMError = BMError.f65023q;
        }
        b0Var.onAdLoadFailed(bMError);
    }

    void d() {
        this.f55588d.r();
    }

    void e(AdsFormat adsFormat) {
        AdsFormat parent;
        if (this.f55588d.s(adsFormat) || (parent = adsFormat.getParent()) == null) {
            return;
        }
        this.f55588d.s(parent);
    }

    void f(Context context) {
        if (this.f55586b.getAndSet(true)) {
            return;
        }
        try {
            this.f55587c.initialize(context);
        } catch (Throwable unused) {
        }
    }

    boolean g() {
        return this.f55586b.get();
    }

    @NonNull
    public j getGAMLoader() {
        return this.f55588d;
    }

    @Nullable
    public String getVersion() {
        try {
            Version version = this.f55587c.getVersion();
            if (version != null) {
                return version.toString();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public boolean isOverrideCallbacks() {
        return this.f55589e;
    }

    void k(final NetworkAdUnit networkAdUnit, e0 e0Var) {
        InternalGAMAd internalGAMAdK = this.f55588d.k(networkAdUnit);
        if (internalGAMAdK == null) {
            Logger.d(this.f55585a, new ga.b() { // from class: io.bidmachine.ads.networks.gam.n
                @Override // ga.b
                public final Object get() {
                    return o.h(networkAdUnit);
                }
            });
            n(e0Var, null, BMError.internal("Can't find reserved GAMAd by NetworkAdUnit"));
        } else if (!(internalGAMAdK instanceof d0)) {
            n(e0Var, internalGAMAdK, BMError.internal("InternalGAM object has an incompatible ad type"));
        } else {
            internalGAMAdK.setAdPresentListener(e0Var);
            e0Var.onAdLoaded((d0) internalGAMAdK);
        }
    }

    void l(final NetworkAdUnit networkAdUnit, j0 j0Var) {
        InternalGAMAd internalGAMAdK = this.f55588d.k(networkAdUnit);
        if (internalGAMAdK == null) {
            Logger.d(this.f55585a, new ga.b() { // from class: io.bidmachine.ads.networks.gam.m
                @Override // ga.b
                public final Object get() {
                    return o.i(networkAdUnit);
                }
            });
            n(j0Var, null, BMError.internal("Can't find reserved GAMAd by NetworkAdUnit"));
        } else if (!(internalGAMAdK instanceof i0)) {
            n(j0Var, internalGAMAdK, BMError.internal("InternalGAM object has an incompatible ad type"));
        } else {
            internalGAMAdK.setAdPresentListener(j0Var);
            j0Var.onAdLoaded((i0) internalGAMAdK);
        }
    }

    void m(final NetworkAdUnit networkAdUnit, l0 l0Var) {
        InternalGAMAd internalGAMAdK = this.f55588d.k(networkAdUnit);
        if (internalGAMAdK == null) {
            Logger.d(this.f55585a, new ga.b() { // from class: io.bidmachine.ads.networks.gam.l
                @Override // ga.b
                public final Object get() {
                    return o.j(networkAdUnit);
                }
            });
            n(l0Var, null, BMError.internal("Can't find reserved GAMAd by NetworkAdUnit"));
        } else if (!(internalGAMAdK instanceof k0)) {
            n(l0Var, internalGAMAdK, BMError.internal("InternalGAM object has an incompatible ad type"));
        } else {
            internalGAMAdK.setAdPresentListener(l0Var);
            l0Var.onAdLoaded((k0) internalGAMAdK);
        }
    }

    s o(NetworkAdUnit networkAdUnit, String str) {
        return this.f55588d.y(networkAdUnit, str);
    }

    void p(NetworkAdUnit networkAdUnit) {
        this.f55588d.B(networkAdUnit);
    }
}
