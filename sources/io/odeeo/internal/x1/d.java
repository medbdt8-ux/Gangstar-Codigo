package io.odeeo.internal.x1;

import com.facebook.gamingservices.cloudgaming.internal.SDKAnalyticsEvents;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class d implements okhttp3.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final AtomicLong f76300a = new AtomicLong(0);

    @Override // okhttp3.m
    @NotNull
    public Response intercept(@NotNull m.a chain) throws IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        long jIncrementAndGet = this.f76300a.incrementAndGet();
        Request requestBuild = chain.request().newBuilder().build();
        io.odeeo.internal.w1.b bVar = io.odeeo.internal.w1.b.f76269a;
        bVar.d("request (" + jIncrementAndGet + ") = " + requestBuild);
        String urlPath = requestBuild.url().encodedPath();
        Intrinsics.checkNotNullExpressionValue(urlPath, "urlPath");
        if (kotlin.text.j.endsWith$default(urlPath, "v2/initialize", false, 2, (Object) null) || kotlin.text.j.endsWith$default(urlPath, "v2/bidrequest", false, 2, (Object) null)) {
            String strQueryParameter = requestBuild.url().queryParameter(SDKAnalyticsEvents.PARAMETER_REQUEST_ID);
            if (strQueryParameter == null) {
                strQueryParameter = requestBuild.url().queryParameter("id");
            }
            bVar.i(Intrinsics.stringPlus("Request ID: ", strQueryParameter));
        }
        Response response = chain.proceed(requestBuild);
        bVar.i("response (" + jIncrementAndGet + ") = " + response);
        Intrinsics.checkNotNullExpressionValue(response, "response");
        return response;
    }
}
