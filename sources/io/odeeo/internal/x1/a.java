package io.odeeo.internal.x1;

import java.io.IOException;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class a implements okhttp3.m {
    @Override // okhttp3.m
    @NotNull
    public Response intercept(@NotNull m.a chain) throws IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        HttpUrl httpUrlUrl = request.url();
        HttpUrl.Builder builderNewBuilder = httpUrlUrl.newBuilder();
        Set<String> setQueryParameterNames = httpUrlUrl.queryParameterNames();
        Intrinsics.checkNotNullExpressionValue(setQueryParameterNames, "originalUrl.queryParameterNames()");
        for (String str : setQueryParameterNames) {
            String strQueryParameter = httpUrlUrl.queryParameter(str);
            if (strQueryParameter == null || strQueryParameter.length() == 0) {
                builderNewBuilder.removeAllQueryParameters(str);
            }
        }
        Response responseProceed = chain.proceed(request.newBuilder().url(builderNewBuilder.build()).build());
        Intrinsics.checkNotNullExpressionValue(responseProceed, "chain.proceed(newRequest)");
        return responseProceed;
    }
}
