package com.ironsource;

import android.content.Context;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ironsourceads.InitListener;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class X implements W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final InterfaceC3605mc f36017a;

    public static final class a implements Jc {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Y8 f36018a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InitListener f36019b;

        a(Y8 y82, InitListener initListener) {
            this.f36018a = y82;
            this.f36019b = initListener;
        }

        @Override // com.ironsource.Jc
        public void onFail(@NotNull C3687r8 error) {
            Intrinsics.checkNotNullParameter(error, "error");
            IronLog.ADAPTER_API.verbose("initSDKWithNetworkConfigurations error: " + error);
            this.f36019b.onInitFailed(C3769w5.f39730a.a(new IronSourceError(error.a(), error.b())));
        }

        @Override // com.ironsource.Jc
        public void onSuccess() {
            IronLog ironLog = IronLog.ADAPTER_API;
            ironLog.verbose("initSDKWithNetworkConfigurations success");
            V vE = this.f36018a.e();
            ironLog.verbose("controllerURL = " + (vE != null ? vE.c() : null));
            V vE2 = this.f36018a.e();
            ironLog.verbose("controllerConfig = " + (vE2 != null ? vE2.a() : null));
            V vE3 = this.f36018a.e();
            ironLog.verbose("debugMode = " + (vE3 != null ? Integer.valueOf(vE3.b()) : null));
            ironLog.verbose("applicationKey = " + this.f36018a.d());
            ironLog.verbose("userId = " + this.f36018a.h());
            this.f36019b.onInitSuccess();
        }
    }

    public X(@NotNull InterfaceC3605mc networkInitApi) {
        Intrinsics.checkNotNullParameter(networkInitApi, "networkInitApi");
        this.f36017a = networkInitApi;
    }

    @Override // com.ironsource.W
    public void a(@NotNull Context context, @NotNull Y8 initConfig, @NotNull InitListener initListener) {
        JSONObject jSONObjectA;
        String strC;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(initConfig, "initConfig");
        Intrinsics.checkNotNullParameter(initListener, "initListener");
        InterfaceC3605mc interfaceC3605mc = this.f36017a;
        V vE = initConfig.e();
        interfaceC3605mc.a(vE != null ? vE.b() : 0);
        V vE2 = initConfig.e();
        if (vE2 != null && (strC = vE2.c()) != null) {
            this.f36017a.b(strC);
        }
        V vE3 = initConfig.e();
        if (vE3 != null && (jSONObjectA = vE3.a()) != null) {
            InterfaceC3605mc interfaceC3605mc2 = this.f36017a;
            String string = jSONObjectA.toString();
            Intrinsics.checkNotNullExpressionValue(string, "applicationConfig.toString()");
            interfaceC3605mc2.a(string);
        }
        Map<String, String> mapA = new C3571kc().a();
        this.f36017a.a(new a(initConfig, initListener));
        this.f36017a.a(context, initConfig.d(), initConfig.h(), mapA);
    }
}
