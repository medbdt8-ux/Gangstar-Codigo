package io.odeeo.internal.k1;

import android.content.Context;
import android.net.ConnectivityManager;
import io.odeeo.internal.q2.s;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f72848a = "https://us-east-1.ingaa.xyz/";

    @NotNull
    public final String getBaseUrl() {
        return this.f72848a;
    }

    @NotNull
    public final io.odeeo.internal.y1.a provideAvailabilityCallback(@NotNull Context context, @NotNull ConnectivityManager connectivityManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(connectivityManager, "connectivityManager");
        return new io.odeeo.internal.y1.c(connectivityManager);
    }

    @NotNull
    public final ConnectivityManager provideConnectivityManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("connectivity");
        if (systemService != null) {
            return (ConnectivityManager) systemService;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.net.ConnectivityManager");
    }

    @NotNull
    public final OkHttpClient provideHttpClient(@NotNull io.odeeo.internal.x1.d loggingInterceptor, @NotNull io.odeeo.internal.x1.a emptyListInterceptor) {
        Intrinsics.checkNotNullParameter(loggingInterceptor, "loggingInterceptor");
        Intrinsics.checkNotNullParameter(emptyListInterceptor, "emptyListInterceptor");
        OkHttpClient.a aVar = new OkHttpClient.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        aVar.readTimeout(10L, timeUnit).writeTimeout(10L, timeUnit).connectTimeout(15L, timeUnit).addInterceptor(io.odeeo.internal.x1.c.f76299a);
        aVar.addInterceptor(emptyListInterceptor);
        OkHttpClient okHttpClientBuild = aVar.build();
        Intrinsics.checkNotNullExpressionValue(okHttpClientBuild, "builder.build()");
        return okHttpClientBuild;
    }

    @NotNull
    public final io.odeeo.internal.x1.k provideOdeeoSDKApi(@NotNull io.odeeo.internal.q2.s retrofit) {
        Intrinsics.checkNotNullParameter(retrofit, "retrofit");
        Object objCreate = retrofit.create(io.odeeo.internal.x1.k.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "retrofit.create(OdeeoSDKApi::class.java)");
        return (io.odeeo.internal.x1.k) objCreate;
    }

    @NotNull
    public final io.odeeo.internal.q2.s provideRetrofit(@NotNull OkHttpClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        io.odeeo.internal.q2.s sVarBuild = new s.b().client(client).baseUrl(this.f72848a).addConverterFactory(io.odeeo.internal.r2.a.create()).build();
        Intrinsics.checkNotNullExpressionValue(sVarBuild, "Builder()\n        .clien…reate())\n        .build()");
        return sVarBuild;
    }
}
