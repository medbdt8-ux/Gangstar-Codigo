package la;

import io.ktor.http.Headers;
import io.ktor.http.HttpProtocolVersion;
import io.ktor.http.HttpStatusCode;
import io.ktor.util.date.DateJvmKt;
import io.ktor.util.date.GMTDate;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HttpStatusCode f79771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final GMTDate f79772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Headers f79773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HttpProtocolVersion f79774d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f79775e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final CoroutineContext f79776f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final GMTDate f79777g;

    public x(@NotNull HttpStatusCode statusCode, @NotNull GMTDate requestTime, @NotNull Headers headers, @NotNull HttpProtocolVersion version, @NotNull Object body, @NotNull CoroutineContext callContext) {
        Intrinsics.checkNotNullParameter(statusCode, "statusCode");
        Intrinsics.checkNotNullParameter(requestTime, "requestTime");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(callContext, "callContext");
        this.f79771a = statusCode;
        this.f79772b = requestTime;
        this.f79773c = headers;
        this.f79774d = version;
        this.f79775e = body;
        this.f79776f = callContext;
        this.f79777g = DateJvmKt.GMTDate$default(null, 1, null);
    }

    @NotNull
    public final Object getBody() {
        return this.f79775e;
    }

    @NotNull
    public final CoroutineContext getCallContext() {
        return this.f79776f;
    }

    @NotNull
    public final Headers getHeaders() {
        return this.f79773c;
    }

    @NotNull
    public final GMTDate getRequestTime() {
        return this.f79772b;
    }

    @NotNull
    public final GMTDate getResponseTime() {
        return this.f79777g;
    }

    @NotNull
    public final HttpStatusCode getStatusCode() {
        return this.f79771a;
    }

    @NotNull
    public final HttpProtocolVersion getVersion() {
        return this.f79774d;
    }

    @NotNull
    public String toString() {
        return "HttpResponseData=(statusCode=" + this.f79771a + ')';
    }
}
