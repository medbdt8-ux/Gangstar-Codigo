package com.moloco.sdk.acm;

import android.content.Context;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class InitConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f47692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f47693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f47694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f47695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f47696e;

    public InitConfig(@NotNull String appId, @NotNull String postAnalyticsUrl, @NotNull Context context, long j10, @NotNull Map<String, String> clientOptions) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(postAnalyticsUrl, "postAnalyticsUrl");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clientOptions, "clientOptions");
        this.f47692a = appId;
        this.f47693b = postAnalyticsUrl;
        this.f47694c = context;
        this.f47695d = j10;
        this.f47696e = clientOptions;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InitConfig copy$default(InitConfig initConfig, String str, String str2, Context context, long j10, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = initConfig.f47692a;
        }
        if ((i10 & 2) != 0) {
            str2 = initConfig.f47693b;
        }
        String str3 = str2;
        if ((i10 & 4) != 0) {
            context = initConfig.f47694c;
        }
        Context context2 = context;
        if ((i10 & 8) != 0) {
            j10 = initConfig.f47695d;
        }
        long j11 = j10;
        if ((i10 & 16) != 0) {
            map = initConfig.f47696e;
        }
        return initConfig.copy(str, str3, context2, j11, map);
    }

    @NotNull
    public final String component1() {
        return this.f47692a;
    }

    @NotNull
    public final String component2() {
        return this.f47693b;
    }

    @NotNull
    public final Context component3() {
        return this.f47694c;
    }

    public final long component4() {
        return this.f47695d;
    }

    @NotNull
    public final Map<String, String> component5() {
        return this.f47696e;
    }

    @NotNull
    public final InitConfig copy(@NotNull String appId, @NotNull String postAnalyticsUrl, @NotNull Context context, long j10, @NotNull Map<String, String> clientOptions) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(postAnalyticsUrl, "postAnalyticsUrl");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clientOptions, "clientOptions");
        return new InitConfig(appId, postAnalyticsUrl, context, j10, clientOptions);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InitConfig)) {
            return false;
        }
        InitConfig initConfig = (InitConfig) obj;
        return Intrinsics.areEqual(this.f47692a, initConfig.f47692a) && Intrinsics.areEqual(this.f47693b, initConfig.f47693b) && Intrinsics.areEqual(this.f47694c, initConfig.f47694c) && this.f47695d == initConfig.f47695d && Intrinsics.areEqual(this.f47696e, initConfig.f47696e);
    }

    @NotNull
    public final String getAppId() {
        return this.f47692a;
    }

    @NotNull
    public final Map<String, String> getClientOptions() {
        return this.f47696e;
    }

    @NotNull
    public final Context getContext() {
        return this.f47694c;
    }

    @NotNull
    public final String getPostAnalyticsUrl() {
        return this.f47693b;
    }

    public final long getRequestPeriodSeconds() {
        return this.f47695d;
    }

    public int hashCode() {
        return (((((((this.f47692a.hashCode() * 31) + this.f47693b.hashCode()) * 31) + this.f47694c.hashCode()) * 31) + Long.hashCode(this.f47695d)) * 31) + this.f47696e.hashCode();
    }

    @NotNull
    public String toString() {
        return "InitConfig(appId=" + this.f47692a + ", postAnalyticsUrl=" + this.f47693b + ", context=" + this.f47694c + ", requestPeriodSeconds=" + this.f47695d + ", clientOptions=" + this.f47696e + ')';
    }

    public /* synthetic */ InitConfig(String str, String str2, Context context, long j10, Map map, int i10, l lVar) {
        this(str, str2, context, (i10 & 8) != 0 ? 600L : j10, map);
    }
}
