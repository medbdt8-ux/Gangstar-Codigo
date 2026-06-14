package io.bidmachine;

import android.content.Context;
import com.explorestack.protobuf.adcom.Context;
import io.bidmachine.core.Utils;
import io.bidmachine.protobuf.sdk.App;
import io.bidmachine.utils.ProtoUtils;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class AppParams {

    @NotNull
    private final y0 appReleaseParams;

    public AppParams(@NotNull y0 appReleaseParams) {
        Intrinsics.checkNotNullParameter(appReleaseParams, "appReleaseParams");
        this.appReleaseParams = appReleaseParams;
    }

    public final void build(@NotNull Context context, @NotNull Context.App.Builder contextAppBuilder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contextAppBuilder, "contextAppBuilder");
        String packageName = context.getPackageName();
        if (packageName != null && packageName.length() != 0) {
            contextAppBuilder.setBundle(packageName);
        }
        String appVersion = Utils.getAppVersion(context);
        if (appVersion != null && appVersion.length() != 0) {
            contextAppBuilder.setVer(appVersion);
        }
        String appName = Utils.getAppName(context);
        if (appName != null && appName.length() != 0) {
            contextAppBuilder.setName(appName);
        }
        this.appReleaseParams.a(context, contextAppBuilder);
    }

    public final void build(@NotNull android.content.Context context, @NotNull App.Builder appBuilder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appBuilder, "appBuilder");
        g2 g2VarE = g2.e();
        Intrinsics.checkNotNullExpressionValue(g2VarE, "get()");
        String appVersion = Utils.getAppVersion(context);
        if (appVersion != null && appVersion.length() != 0) {
            appBuilder.setAppVer(appVersion);
        }
        String appName = Utils.getAppName(context);
        if (appName != null && appName.length() != 0) {
            appBuilder.setAppName(appName);
        }
        g2VarE.l().fill(appBuilder);
        long jK = g2VarE.K(context);
        if (jK > 0) {
            appBuilder.setFirstLaunchTime(ProtoUtils.msToTimestamp(jK));
        }
        long jQ = g2VarE.q(context);
        if (jQ > 0) {
            appBuilder.setSdkInstallTime(ProtoUtils.msToTimestamp(jQ));
        }
        this.appReleaseParams.b(context, appBuilder);
    }
}
