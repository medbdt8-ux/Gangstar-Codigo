package io.ktor.http;

import io.ktor.http.HttpMethod;
import java.util.Set;
import kotlin.collections.s0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpMethodKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set f69434a;

    static {
        HttpMethod.a aVar = HttpMethod.f69424b;
        f69434a = s0.setOf((Object[]) new HttpMethod[]{aVar.getGet(), aVar.getHead(), aVar.getOptions(), new HttpMethod("TRACE")});
    }

    public static final boolean getSupportsRequestBody(@NotNull HttpMethod httpMethod) {
        Intrinsics.checkNotNullParameter(httpMethod, "<this>");
        return !f69434a.contains(httpMethod);
    }

    public static /* synthetic */ void getSupportsRequestBody$annotations(HttpMethod httpMethod) {
    }
}
