package com.ironsource;

import android.content.Context;
import com.ironsource.Ee;
import com.ironsource.V;
import com.ironsource.mediationsdk.config.ConfigFile;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.unity3d.ironsourceads.InitListener;
import com.unity3d.ironsourceads.InitRequest;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class O9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final O9 f35527a = new O9();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final C3501g9 f35528b = new C3501g9();

    public static final class a implements InitListener {
        a() {
        }

        @Override // com.unity3d.ironsourceads.InitListener
        public void onInitFailed(@NotNull IronSourceError error) {
            Intrinsics.checkNotNullParameter(error, "error");
        }

        @Override // com.unity3d.ironsourceads.InitListener
        public void onInitSuccess() {
        }
    }

    private O9() {
    }

    public static final class b implements InterfaceC3556je {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f35529a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C3531i5 f35530b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InitListener f35531c;

        b(Context context, C3531i5 c3531i5, InitListener initListener) {
            this.f35529a = context;
            this.f35530b = c3531i5;
            this.f35531c = initListener;
        }

        @Override // com.ironsource.InterfaceC3556je
        public void a(@NotNull C3455de sdkConfig) {
            Intrinsics.checkNotNullParameter(sdkConfig, "sdkConfig");
            O9.f35527a.a(this.f35529a, sdkConfig.d(), this.f35530b, this.f35531c);
        }

        @Override // com.ironsource.InterfaceC3556je
        public void a(@NotNull C3489fe error) {
            Intrinsics.checkNotNullParameter(error, "error");
            O9.f35527a.a(this.f35531c, this.f35530b, error);
        }
    }

    public final void a(@NotNull final Context context, @NotNull final InitRequest initRequest, @NotNull final InitListener initializationListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(initRequest, "initRequest");
        Intrinsics.checkNotNullParameter(initializationListener, "initializationListener");
        IronLog.API.info("IronSourceAds.init() appkey: " + initRequest.getAppKey() + ", legacyAdFormats: " + initRequest.getLegacyAdFormats() + ", context: " + context.getClass().getSimpleName());
        f35528b.a(new Runnable() { // from class: com.ironsource.oi
            @Override // java.lang.Runnable
            public final void run() {
                O9.a(initRequest, context, initializationListener);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(InitRequest initRequest, Context context, InitListener initializationListener) {
        Intrinsics.checkNotNullParameter(initRequest, "$initRequest");
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(initializationListener, "$initializationListener");
        C3531i5 c3531i5 = new C3531i5();
        C3710se.f39444a.c(context, new C3590le(initRequest.getAppKey(), null, kotlin.collections.n.toMutableList(f35528b.a(initRequest.getLegacyAdFormats())), 2, null), new b(context, c3531i5, initializationListener));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Context context, Ee ee, C3531i5 c3531i5, InitListener initListener) {
        String strT = com.ironsource.mediationsdk.r.m().t();
        Y8 y8G = ee.g();
        Intrinsics.checkNotNullExpressionValue(y8G, "serverResponse.initialConfiguration");
        NetworkSettings networkSettingsB = ee.l().b("IronSource");
        Intrinsics.checkNotNullExpressionValue(networkSettingsB, "serverResponse.providerS…s.IRONSOURCE_CONFIG_NAME)");
        JSONObject interstitialSettings = networkSettingsB.getInterstitialSettings();
        Intrinsics.checkNotNullExpressionValue(interstitialSettings, "networkSettings.interstitialSettings");
        y8G.a(new V.a(interstitialSettings));
        y8G.a(ConfigFile.getConfigFile().getPluginType());
        y8G.b(strT);
        new X(new C3624nc()).a(context, y8G, new a());
        a(ee, c3531i5, initListener);
    }

    private final void a(Ee ee, C3531i5 c3531i5, final InitListener initListener) {
        I1 i1E;
        C3816z1 c3816z1B = ee.c().b();
        new Jb().a((c3816z1B == null || (i1E = c3816z1B.e()) == null) ? null : i1E.b(), true);
        String sessionId = com.ironsource.mediationsdk.r.m().t();
        C3504gc c3504gcA = C3504gc.f37223e.a();
        c3504gcA.a(ee.l());
        c3504gcA.a(ee.c());
        Intrinsics.checkNotNullExpressionValue(sessionId, "sessionId");
        c3504gcA.a(sessionId);
        c3504gcA.g();
        long jA = C3531i5.a(c3531i5);
        C3501g9 c3501g9 = f35528b;
        Ee.a aVarI = ee.i();
        Intrinsics.checkNotNullExpressionValue(aVarI, "serverResponse.origin");
        c3501g9.a(jA, aVarI);
        c3501g9.b(new Runnable() { // from class: com.ironsource.ni
            @Override // java.lang.Runnable
            public final void run() {
                O9.a(initListener);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(InitListener initListener) {
        IronLog.CALLBACK.info("InitListener.onInitSuccess()");
        if (initListener != null) {
            initListener.onInitSuccess();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(final InitListener initListener, C3531i5 c3531i5, final C3489fe c3489fe) {
        long jA = C3531i5.a(c3531i5);
        C3501g9 c3501g9 = f35528b;
        final C3489fe c3489feB = c3501g9.b(c3489fe);
        c3501g9.a(c3489feB, jA);
        c3501g9.b(new Runnable() { // from class: com.ironsource.mi
            @Override // java.lang.Runnable
            public final void run() {
                O9.a(c3489fe, initListener, c3489feB);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(C3489fe error, InitListener initListener, C3489fe eventError) {
        Intrinsics.checkNotNullParameter(error, "$error");
        Intrinsics.checkNotNullParameter(eventError, "$eventError");
        IronLog.CALLBACK.info("InitListener.onInitFailed() error " + error);
        if (initListener != null) {
            initListener.onInitFailed(f35528b.a(eventError));
        }
    }

    public final void a(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ArrayList arrayList = new ArrayList();
        arrayList.add(value);
        com.ironsource.mediationsdk.r.m().a(key, arrayList);
    }
}
