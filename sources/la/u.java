package la;

import io.ktor.client.engine.HttpClientEngineCapabilityKt;
import io.ktor.http.Headers;
import io.ktor.http.HttpMethod;
import io.ktor.http.Url;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.Attributes;
import java.util.Map;
import java.util.Set;
import kotlin.collections.s0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Url f79764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HttpMethod f79765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Headers f79766c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final OutgoingContent f79767d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Job f79768e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Attributes f79769f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Set f79770g;

    public u(@NotNull Url url, @NotNull HttpMethod method, @NotNull Headers headers, @NotNull OutgoingContent body, @NotNull Job executionContext, @NotNull Attributes attributes) {
        Set setKeySet;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(executionContext, "executionContext");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        this.f79764a = url;
        this.f79765b = method;
        this.f79766c = headers;
        this.f79767d = body;
        this.f79768e = executionContext;
        this.f79769f = attributes;
        Map map = (Map) attributes.getOrNull(HttpClientEngineCapabilityKt.getENGINE_CAPABILITIES_KEY());
        this.f79770g = (map == null || (setKeySet = map.keySet()) == null) ? s0.emptySet() : setKeySet;
    }

    @NotNull
    public final Attributes getAttributes() {
        return this.f79769f;
    }

    @NotNull
    public final OutgoingContent getBody() {
        return this.f79767d;
    }

    @Nullable
    public final <T> T getCapabilityOrNull(@NotNull io.ktor.client.engine.e key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Map map = (Map) this.f79769f.getOrNull(HttpClientEngineCapabilityKt.getENGINE_CAPABILITIES_KEY());
        if (map != null) {
            return (T) map.get(key);
        }
        return null;
    }

    @NotNull
    public final Job getExecutionContext() {
        return this.f79768e;
    }

    @NotNull
    public final Headers getHeaders() {
        return this.f79766c;
    }

    @NotNull
    public final HttpMethod getMethod() {
        return this.f79765b;
    }

    @NotNull
    public final Set<io.ktor.client.engine.e> getRequiredCapabilities$ktor_client_core() {
        return this.f79770g;
    }

    @NotNull
    public final Url getUrl() {
        return this.f79764a;
    }

    @NotNull
    public String toString() {
        return "HttpRequestData(url=" + this.f79764a + ", method=" + this.f79765b + ')';
    }
}
