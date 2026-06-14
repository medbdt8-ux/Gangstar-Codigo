package io.bidmachine.ads.networks.gam_dynamic;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.unity3d.ads.core.domain.AndroidInitializeBoldSDK;
import io.bidmachine.AdsFormat;
import io.bidmachine.NetworkAdUnit;
import io.bidmachine.core.Logger;
import io.bidmachine.protobuf.Waterfall;
import io.bidmachine.utils.BMError;
import io.bidmachine.utils.version.Version;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
class s implements o {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Map f55724f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Object f55725g = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ea.b f55726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f55727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v6.b f55728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final g f55729d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Map f55730e;

    s(Context context, r0 r0Var, Waterfall.Context context2, v6.b bVar) {
        this(context, r0Var, context2, bVar, g(r0Var.getNetworkKey()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String d(NetworkAdUnit networkAdUnit) {
        return String.format("Fail to load banner (Can't find reserved ad by network ad unit id - %s)", networkAdUnit.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String e(NetworkAdUnit networkAdUnit) {
        return String.format("Fail to load interstitial (Can't find reserved ad by network ad unit id - %s)", networkAdUnit.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String f(NetworkAdUnit networkAdUnit) {
        return String.format("Fail to load rewarded (Can't find reserved ad by network ad unit id - %s)", networkAdUnit.getId());
    }

    private static g g(String str) {
        Map map = f55724f;
        g gVar = (g) map.get(str);
        if (gVar != null) {
            return gVar;
        }
        synchronized (f55725g) {
            try {
                g gVar2 = (g) map.get(str);
                if (gVar2 != null) {
                    return gVar2;
                }
                g gVar3 = new g(str);
                map.put(str, gVar3);
                return gVar3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.o
    public void cache() {
        for (AdsFormat adsFormat : AdsFormat.values()) {
            cacheWaterfall(adsFormat, false);
        }
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.o
    public boolean cacheWaterfall(@NonNull AdsFormat adsFormat, boolean z10) {
        d1 d1Var = (d1) this.f55730e.get(adsFormat);
        if (d1Var == null) {
            return false;
        }
        d1Var.load(z10);
        return true;
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.o
    @Nullable
    public String getVersion() {
        try {
            Version version = this.f55728c.getVersion();
            if (version != null) {
                return version.toString();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    void h(f0 f0Var, InternalAd internalAd, BMError bMError) {
        if (internalAd != null) {
            internalAd.destroy();
        }
        if (bMError == null) {
            bMError = BMError.f65023q;
        }
        f0Var.onAdLoadFailed(bMError);
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.o
    @SuppressLint({"MissingPermission"})
    public void init(@NonNull Context context) {
        if (this.f55727b.getAndSet(true)) {
            return;
        }
        try {
            this.f55728c.initialize(context);
        } catch (Throwable unused) {
        }
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.o
    public boolean isInitialized() {
        return this.f55727b.get();
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.o
    public void loadBanner(@NonNull final NetworkAdUnit networkAdUnit, @NonNull i0 i0Var) {
        InternalAd internalAdK = this.f55729d.k(networkAdUnit);
        if (internalAdK == null) {
            Logger.d(this.f55726a, new ga.b() { // from class: io.bidmachine.ads.networks.gam_dynamic.q
                @Override // ga.b
                public final Object get() {
                    return s.d(networkAdUnit);
                }
            });
            h(i0Var, null, BMError.internal("Can't find reserved InternalAd by NetworkAdUnit"));
        } else if (!(internalAdK instanceof h0)) {
            h(i0Var, internalAdK, BMError.internal("InternalAd object has an incompatible ad type"));
        } else {
            internalAdK.setAdPresentListener(i0Var);
            i0Var.onAdLoaded((h0) internalAdK);
        }
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.o
    public void loadInterstitial(@NonNull final NetworkAdUnit networkAdUnit, @NonNull n0 n0Var) {
        InternalAd internalAdK = this.f55729d.k(networkAdUnit);
        if (internalAdK == null) {
            Logger.d(this.f55726a, new ga.b() { // from class: io.bidmachine.ads.networks.gam_dynamic.p
                @Override // ga.b
                public final Object get() {
                    return s.e(networkAdUnit);
                }
            });
            h(n0Var, null, BMError.internal("Can't find reserved InternalAd by NetworkAdUnit"));
        } else if (!(internalAdK instanceof m0)) {
            h(n0Var, internalAdK, BMError.internal("InternalAd object has an incompatible ad type"));
        } else {
            internalAdK.setAdPresentListener(n0Var);
            n0Var.onAdLoaded((m0) internalAdK);
        }
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.o
    public void loadRewarded(@NonNull final NetworkAdUnit networkAdUnit, @NonNull q0 q0Var) {
        InternalAd internalAdK = this.f55729d.k(networkAdUnit);
        if (internalAdK == null) {
            Logger.d(this.f55726a, new ga.b() { // from class: io.bidmachine.ads.networks.gam_dynamic.r
                @Override // ga.b
                public final Object get() {
                    return s.f(networkAdUnit);
                }
            });
            h(q0Var, null, BMError.internal("Can't find reserved InternalAd by NetworkAdUnit"));
        } else if (!(internalAdK instanceof p0)) {
            h(q0Var, internalAdK, BMError.internal("InternalAd object has an incompatible ad type"));
        } else {
            internalAdK.setAdPresentListener(q0Var);
            q0Var.onAdLoaded((p0) internalAdK);
        }
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.o
    @Nullable
    public c0 reserveMostExpensiveAd(@NonNull NetworkAdUnit networkAdUnit, @NonNull AdsFormat adsFormat) {
        AdsFormat parent;
        c0 c0VarV = this.f55729d.v(networkAdUnit, adsFormat);
        return (c0VarV != null || (parent = adsFormat.getParent()) == null) ? c0VarV : this.f55729d.v(networkAdUnit, parent);
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.o
    public void unReserveAd(@NonNull NetworkAdUnit networkAdUnit) {
        this.f55729d.z(networkAdUnit);
    }

    s(Context context, r0 r0Var, Waterfall.Context context2, v6.b bVar, g gVar) {
        s sVar = this;
        sVar.f55726a = new ea.b(r0Var.getNetworkName() + AndroidInitializeBoldSDK.MSG_NETWORK);
        sVar.f55727b = new AtomicBoolean(false);
        sVar.f55728c = bVar;
        sVar.f55729d = gVar;
        sVar.f55730e = new EnumMap(AdsFormat.class);
        k kVar = new k(context2.getEventConfig());
        u0 u0Var = new u0();
        for (Waterfall.Configuration configuration : context2.getConfigurationsList()) {
            AdsFormat adsFormatByRemoteName = AdsFormat.byRemoteName(configuration.getFormat());
            if (adsFormatByRemoteName != null) {
                sVar.f55730e.put(adsFormatByRemoteName, new d1(context, r0Var, adsFormatByRemoteName, configuration, bVar, this, gVar, kVar, u0Var));
                sVar = this;
            }
        }
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.o
    public void cache(@NonNull AdsFormat adsFormat) {
        AdsFormat parent;
        if (cacheWaterfall(adsFormat, false) || (parent = adsFormat.getParent()) == null) {
            return;
        }
        cacheWaterfall(parent, false);
    }
}
