package com.ironsource;

import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.unity3d.mediation.LevelPlay;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.qd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3676qd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final V0 f38750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final List<C3759vc> f38751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final AbstractC3747v0 f38752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final IronSource.a f38753d;

    /* JADX INFO: renamed from: com.ironsource.qd$a */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f38754a;

        static {
            int[] iArr = new int[LevelPlay.AdFormat.values().length];
            try {
                iArr[LevelPlay.AdFormat.REWARDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LevelPlay.AdFormat.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LevelPlay.AdFormat.BANNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LevelPlay.AdFormat.NATIVE_AD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f38754a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.ironsource.qd$b */
    public static final class b extends AbstractRunnableC3403ae {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ NetworkSettings f38756c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AdapterBaseInterface f38757d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ AdData f38758e;

        b(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface, AdData adData) {
            this.f38756c = networkSettings;
            this.f38757d = adapterBaseInterface;
            this.f38758e = adData;
        }

        @Override // com.ironsource.AbstractRunnableC3403ae
        public void a() {
            C3676qd c3676qd = C3676qd.this;
            NetworkSettings networkSettings = this.f38756c;
            AdapterBaseInterface networkAdapter = this.f38757d;
            Intrinsics.checkNotNullExpressionValue(networkAdapter, "networkAdapter");
            c3676qd.a(networkSettings, networkAdapter, this.f38758e);
        }

        @Override // com.ironsource.AbstractRunnableC3403ae
        public void a(@NotNull Throwable t10) {
            Intrinsics.checkNotNullParameter(t10, "t");
            C3676qd.this.f38750a.e().h().g("initProvider - exception while calling networkAdapter.init with " + this.f38756c.getProviderName() + " - " + t10);
        }
    }

    public C3676qd(@NotNull V0 adUnitTools, @NotNull LevelPlay.AdFormat adFormat, @NotNull List<C3759vc> providers, @NotNull AbstractC3747v0 adUnitData) {
        Intrinsics.checkNotNullParameter(adUnitTools, "adUnitTools");
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        Intrinsics.checkNotNullParameter(providers, "providers");
        Intrinsics.checkNotNullParameter(adUnitData, "adUnitData");
        this.f38750a = adUnitTools;
        this.f38751b = providers;
        this.f38752c = adUnitData;
        this.f38753d = a(adFormat);
    }

    public final void a() {
        IronLog.INTERNAL.verbose(C3612n0.a(this.f38750a, (String) null, (String) null, 3, (Object) null));
        UUID uuidRandomUUID = UUID.randomUUID();
        Iterator<C3759vc> it = this.f38751b.iterator();
        while (it.hasNext()) {
            NetworkSettings networkSettingsF = it.next().f();
            AdapterBaseInterface adapterBaseInterfaceB = com.ironsource.mediationsdk.c.b().b(networkSettingsF, this.f38753d, uuidRandomUUID);
            if (a(networkSettingsF, adapterBaseInterfaceB)) {
                C3644of.a(C3644of.f38593a, new b(networkSettingsF, adapterBaseInterfaceB, this.f38752c.a(networkSettingsF)), 0L, 2, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface, AdData adData) {
        a("Start initializing provider %s on thread %s", networkSettings);
        adapterBaseInterface.init(adData, ContextProvider.getInstance().getApplicationContext(), null);
        a("Done initializing provider %s on thread %s", networkSettings);
    }

    private final void a(String str, NetworkSettings networkSettings) {
        IronLog ironLog = IronLog.INTERNAL;
        V0 v02 = this.f38750a;
        kotlin.jvm.internal.r rVar = kotlin.jvm.internal.r.f77944a;
        String str2 = String.format(str, Arrays.copyOf(new Object[]{networkSettings.getProviderInstanceName(), Thread.currentThread().getName()}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
        ironLog.verbose(C3612n0.a(v02, str2, (String) null, 2, (Object) null));
    }

    private final boolean a(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface) {
        if (adapterBaseInterface == null) {
            return false;
        }
        V0 v02 = this.f38750a;
        IronSource.a aVar = this.f38753d;
        String providerInstanceName = networkSettings.getProviderInstanceName();
        Intrinsics.checkNotNullExpressionValue(providerInstanceName, "providerSettings.providerInstanceName");
        if (v02.a(adapterBaseInterface, aVar, providerInstanceName)) {
            return false;
        }
        return networkSettings.shouldEarlyInit() || networkSettings.isIronSource() || networkSettings.isBidder(this.f38753d);
    }

    private final IronSource.a a(LevelPlay.AdFormat adFormat) {
        int i10 = a.f38754a[adFormat.ordinal()];
        if (i10 == 1) {
            return IronSource.a.REWARDED_VIDEO;
        }
        if (i10 == 2) {
            return IronSource.a.INTERSTITIAL;
        }
        if (i10 == 3) {
            return IronSource.a.BANNER;
        }
        if (i10 == 4) {
            return IronSource.a.NATIVE_AD;
        }
        throw new NoWhenBranchMatchedException();
    }
}
