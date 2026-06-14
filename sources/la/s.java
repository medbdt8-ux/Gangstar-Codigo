package la;

import io.ktor.client.call.HttpClientCall;
import io.ktor.client.request.HttpRequest;
import io.ktor.http.Headers;
import io.ktor.http.HttpMethod;
import io.ktor.http.Url;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.Attributes;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public class s implements HttpRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HttpClientCall f79758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HttpMethod f79759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Url f79760c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final OutgoingContent f79761e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Headers f79762f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Attributes f79763g;

    public s(@NotNull HttpClientCall call, @NotNull u data) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f79758a = call;
        this.f79759b = data.getMethod();
        this.f79760c = data.getUrl();
        this.f79761e = data.getBody();
        this.f79762f = data.getHeaders();
        this.f79763g = data.getAttributes();
    }

    @Override // io.ktor.client.request.HttpRequest
    @NotNull
    public Attributes getAttributes() {
        return this.f79763g;
    }

    @Override // io.ktor.client.request.HttpRequest
    @NotNull
    public HttpClientCall getCall() {
        return this.f79758a;
    }

    @Override // io.ktor.client.request.HttpRequest
    @NotNull
    public OutgoingContent getContent() {
        return this.f79761e;
    }

    @Override // io.ktor.client.request.HttpRequest, kotlinx.coroutines.s
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return getCall().getCoroutineContext();
    }

    @Override // io.ktor.client.request.HttpRequest, na.c0
    @NotNull
    public Headers getHeaders() {
        return this.f79762f;
    }

    @Override // io.ktor.client.request.HttpRequest
    @NotNull
    public HttpMethod getMethod() {
        return this.f79759b;
    }

    @Override // io.ktor.client.request.HttpRequest
    @NotNull
    public Url getUrl() {
        return this.f79760c;
    }
}
