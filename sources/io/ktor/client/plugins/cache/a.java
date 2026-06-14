package io.ktor.client.plugins.cache;

import io.ktor.http.HeaderValue;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f68890a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final HeaderValue f68891b = new HeaderValue("no-store", null, 2, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final HeaderValue f68892c = new HeaderValue("no-cache", null, 2, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final HeaderValue f68893d = new HeaderValue("private", null, 2, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final HeaderValue f68894e = new HeaderValue("only-if-cached", null, 2, null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final HeaderValue f68895f = new HeaderValue("must-revalidate", null, 2, null);

    private a() {
    }

    @NotNull
    public final HeaderValue getMUST_REVALIDATE$ktor_client_core() {
        return f68895f;
    }

    @NotNull
    public final HeaderValue getNO_CACHE$ktor_client_core() {
        return f68892c;
    }

    @NotNull
    public final HeaderValue getNO_STORE$ktor_client_core() {
        return f68891b;
    }

    @NotNull
    public final HeaderValue getONLY_IF_CACHED$ktor_client_core() {
        return f68894e;
    }

    @NotNull
    public final HeaderValue getPRIVATE$ktor_client_core() {
        return f68893d;
    }
}
