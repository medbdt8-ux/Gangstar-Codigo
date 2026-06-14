package io.ktor.client.request;

import io.ktor.client.engine.HttpClientEngineCapabilityKt;
import io.ktor.client.engine.e;
import io.ktor.http.Headers;
import io.ktor.http.HttpMethod;
import io.ktor.http.URLUtilsKt;
import io.ktor.http.Url;
import io.ktor.http.content.OutgoingContent;
import io.ktor.http.d;
import io.ktor.util.Attributes;
import io.ktor.util.AttributesJvmKt;
import io.ktor.util.AttributesKt;
import io.ktor.util.StringValuesKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import la.u;
import na.d0;
import na.x;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class a implements d0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0933a f69164g = new C0933a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f69165a = new d(null, null, 0, null, null, null, null, null, false, 511, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HttpMethod f69166b = HttpMethod.f69424b.getGet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x f69167c = new x(0, 1, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f69168d = io.ktor.client.utils.a.f69248b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Job f69169e = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Attributes f69170f = AttributesJvmKt.Attributes(true);

    /* JADX INFO: renamed from: io.ktor.client.request.a$a, reason: collision with other inner class name */
    public static final class C0933a {
        public /* synthetic */ C0933a(l lVar) {
            this();
        }

        private C0933a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map b() {
        return new LinkedHashMap();
    }

    @NotNull
    public final u build() {
        Url urlBuild = this.f69165a.build();
        HttpMethod httpMethod = this.f69166b;
        Headers headersBuild = getHeaders().build();
        Object obj = this.f69168d;
        OutgoingContent outgoingContent = obj instanceof OutgoingContent ? (OutgoingContent) obj : null;
        if (outgoingContent != null) {
            return new u(urlBuild, httpMethod, headersBuild, outgoingContent, this.f69169e, this.f69170f);
        }
        throw new IllegalStateException(("No request transformation found: " + this.f69168d).toString());
    }

    @NotNull
    public final Attributes getAttributes() {
        return this.f69170f;
    }

    @NotNull
    public final Object getBody() {
        return this.f69168d;
    }

    @Nullable
    public final ua.a getBodyType() {
        return (ua.a) this.f69170f.getOrNull(RequestBodyKt.getBodyTypeAttributeKey());
    }

    @Nullable
    public final <T> T getCapabilityOrNull(@NotNull e key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Map map = (Map) this.f69170f.getOrNull(HttpClientEngineCapabilityKt.getENGINE_CAPABILITIES_KEY());
        if (map != null) {
            return (T) map.get(key);
        }
        return null;
    }

    @NotNull
    public final Job getExecutionContext() {
        return this.f69169e;
    }

    @Override // na.d0
    @NotNull
    public x getHeaders() {
        return this.f69167c;
    }

    @NotNull
    public final HttpMethod getMethod() {
        return this.f69166b;
    }

    @NotNull
    public final d getUrl() {
        return this.f69165a;
    }

    public final void setAttributes(@NotNull oc.l block) {
        Intrinsics.checkNotNullParameter(block, "block");
        block.invoke(this.f69170f);
    }

    public final void setBody(@NotNull Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<set-?>");
        this.f69168d = obj;
    }

    public final void setBodyType(@Nullable ua.a aVar) {
        if (aVar != null) {
            this.f69170f.put(RequestBodyKt.getBodyTypeAttributeKey(), aVar);
        } else {
            this.f69170f.remove(RequestBodyKt.getBodyTypeAttributeKey());
        }
    }

    public final <T> void setCapability(@NotNull e key, @NotNull T capability) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(capability, "capability");
        ((Map) this.f69170f.computeIfAbsent(HttpClientEngineCapabilityKt.getENGINE_CAPABILITIES_KEY(), new oc.a() { // from class: la.t
            @Override // oc.a
            public final Object invoke() {
                return io.ktor.client.request.a.b();
            }
        })).put(key, capability);
    }

    public final void setExecutionContext$ktor_client_core(@NotNull Job job) {
        Intrinsics.checkNotNullParameter(job, "<set-?>");
        this.f69169e = job;
    }

    public final void setMethod(@NotNull HttpMethod httpMethod) {
        Intrinsics.checkNotNullParameter(httpMethod, "<set-?>");
        this.f69166b = httpMethod;
    }

    @NotNull
    public final a takeFrom(@NotNull a builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.f69166b = builder.f69166b;
        this.f69168d = builder.f69168d;
        setBodyType(builder.getBodyType());
        URLUtilsKt.takeFrom(this.f69165a, builder.f69165a);
        d dVar = this.f69165a;
        dVar.setEncodedPathSegments(dVar.getEncodedPathSegments());
        StringValuesKt.appendAll(getHeaders(), builder.getHeaders());
        AttributesKt.putAll(this.f69170f, builder.f69170f);
        return this;
    }

    @NotNull
    public final a takeFromWithExecutionContext(@NotNull a builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.f69169e = builder.f69169e;
        return takeFrom(builder);
    }

    public final void url(@NotNull p block) {
        Intrinsics.checkNotNullParameter(block, "block");
        d dVar = this.f69165a;
        block.invoke(dVar, dVar);
    }
}
