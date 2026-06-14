package io.odeeo.internal.x1;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.mbridge.msdk.foundation.download.Command;
import io.odeeo.internal.k2.a0;
import io.odeeo.internal.w1.a;
import java.io.IOException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class c implements okhttp3.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f76299a = new c();

    @Override // okhttp3.m
    @NotNull
    public Response intercept(@NotNull m.a chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        try {
            Response responseProceed = chain.proceed(chain.request().newBuilder().header(Command.HTTP_HEADER_USER_AGENT, a0.f72862a.getUserAgentString()).build());
            Intrinsics.checkNotNullExpressionValue(responseProceed, "{\n            chain.proc…)\n            )\n        }");
            return responseProceed;
        } catch (Exception e10) {
            a.C1045a.w$default(io.odeeo.internal.w1.b.f76269a, e10, null, 2, null);
            Response responseBuild = new Response.a().request(chain.request()).protocol(Protocol.HTTP_1_1).code(e10 instanceof SocketException ? true : e10 instanceof SocketTimeoutException ? true : e10 instanceof UnknownHostException ? true : e10 instanceof IOException ? 901 : TypedValues.Custom.TYPE_INT).message("").body(ResponseBody.create((MediaType) null, JsonUtils.EMPTY_JSON)).build();
            Intrinsics.checkNotNullExpressionValue(responseBuild, "{\n            TimberLogg…       .build()\n        }");
            return responseBuild;
        }
    }
}
