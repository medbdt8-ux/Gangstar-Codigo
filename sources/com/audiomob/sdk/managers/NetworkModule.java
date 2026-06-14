package com.audiomob.sdk.managers;

import android.content.Context;
import com.audiomob.sdk.interfaces.utility.IAMDebug;
import com.audiomob.sdk.interfaces.utility.IAudiomobApi;
import com.audiomob.sdk.services.WebUserAgentProvider;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.ironsource.D5;
import com.mbridge.msdk.foundation.download.Command;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.m;
import org.jetbrains.annotations.NotNull;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: loaded from: classes3.dex */
public final class NetworkModule {

    @NotNull
    private final Map<String, IAudiomobApi> apiCache;
    private final Gson gson;

    @NotNull
    private final OkHttpClient okHttpClient;

    @NotNull
    private final String sessionBaseUrl;

    @NotNull
    private String userAgent;

    public NetworkModule(@NotNull Context context, @NotNull IAMDebug amDebug) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(amDebug, "amDebug");
        this.userAgent = WebUserAgentProvider.Companion.getWebUserAgent(context, amDebug);
        this.sessionBaseUrl = "https://sdk.ammnlth.net/";
        this.gson = new GsonBuilder().setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES).create();
        OkHttpClient.a aVar = new OkHttpClient.a();
        aVar.addInterceptor(new okhttp3.m() { // from class: com.audiomob.sdk.managers.NetworkModule$okHttpClient$lambda$2$$inlined$-addInterceptor$1
            @Override // okhttp3.m
            @NotNull
            public final Response intercept(@NotNull m.a chain) {
                Intrinsics.checkNotNullParameter(chain, "chain");
                Request.Builder builderNewBuilder = chain.request().newBuilder();
                builderNewBuilder.addHeader("Accept", D5.L);
                if (this.this$0.userAgent.length() > 0) {
                    builderNewBuilder.addHeader(Command.HTTP_HEADER_USER_AGENT, this.this$0.userAgent);
                }
                return chain.proceed(builderNewBuilder.build());
            }
        });
        this.okHttpClient = aVar.build();
        this.apiCache = new LinkedHashMap();
    }

    @NotNull
    public final String getSessionBaseUrl() {
        return this.sessionBaseUrl;
    }

    @NotNull
    public final IAudiomobApi provideAdsApi(@NotNull String baseUrl, long j10) {
        IAudiomobApi iAudiomobApi;
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        String str = baseUrl + ':' + j10;
        synchronized (this.apiCache) {
            try {
                Map<String, IAudiomobApi> map = this.apiCache;
                IAudiomobApi iAudiomobApi2 = map.get(str);
                if (iAudiomobApi2 == null) {
                    OkHttpClient.a aVarNewBuilder = this.okHttpClient.newBuilder();
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    OkHttpClient okHttpClientBuild = aVarNewBuilder.connectTimeout(j10, timeUnit).readTimeout(j10, timeUnit).build();
                    if (!kotlin.text.j.endsWith$default(baseUrl, "/", false, 2, (Object) null)) {
                        baseUrl = baseUrl + '/';
                    }
                    Object objCreate = new Retrofit.Builder().baseUrl(baseUrl).client(okHttpClientBuild).addConverterFactory(GsonConverterFactory.create(this.gson)).build().create(IAudiomobApi.class);
                    Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
                    iAudiomobApi2 = (IAudiomobApi) objCreate;
                    map.put(str, iAudiomobApi2);
                }
                iAudiomobApi = iAudiomobApi2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iAudiomobApi;
    }
}
