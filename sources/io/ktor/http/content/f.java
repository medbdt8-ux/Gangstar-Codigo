package io.ktor.http.content;

import io.ktor.http.ContentType;
import io.ktor.http.Headers;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.AttributeKey;
import io.ktor.util.ContentEncoder;
import io.ktor.util.StringValuesKt;
import io.ktor.utils.io.ByteReadChannel;
import kotlin.LazyThreadSafetyMode;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import na.x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class f extends OutgoingContent.ReadChannelContent {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final OutgoingContent f69624b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final oc.a f69625c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CoroutineContext f69626d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final kotlin.f f69627e;

    public f(@NotNull OutgoingContent original, @NotNull oc.a delegateChannel, @NotNull ContentEncoder encoder, @NotNull CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(original, "original");
        Intrinsics.checkNotNullParameter(delegateChannel, "delegateChannel");
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        this.f69624b = original;
        this.f69625c = delegateChannel;
        this.f69626d = coroutineContext;
        this.f69627e = kotlin.g.lazy(LazyThreadSafetyMode.f77506c, new oc.a() { // from class: io.ktor.http.content.d
            @Override // oc.a
            public final Object invoke() {
                return f.c(this.f69623a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Headers c(f fVar) {
        Headers.a aVar = Headers.f69367a;
        StringValuesKt.appendFiltered$default(new x(0, 1, null), fVar.f69624b.getHeaders(), false, new oc.p() { // from class: io.ktor.http.content.e
            @Override // oc.p
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(f.d((String) obj, (String) obj2));
            }
        }, 2, null);
        HttpHeaders.f69372a.getContentEncoding();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d(String name, String str) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return !kotlin.text.j.equals(name, HttpHeaders.f69372a.getContentLength(), true);
    }

    @Override // io.ktor.http.content.OutgoingContent
    @Nullable
    public Long getContentLength() {
        if (this.f69624b.getContentLength() == null) {
            return null;
        }
        throw null;
    }

    @Override // io.ktor.http.content.OutgoingContent
    @Nullable
    public ContentType getContentType() {
        return this.f69624b.getContentType();
    }

    @NotNull
    public final CoroutineContext getCoroutineContext() {
        return this.f69626d;
    }

    @NotNull
    public final oc.a getDelegateChannel() {
        return this.f69625c;
    }

    @NotNull
    public final ContentEncoder getEncoder() {
        return null;
    }

    @Override // io.ktor.http.content.OutgoingContent
    @NotNull
    public Headers getHeaders() {
        return (Headers) this.f69627e.getValue();
    }

    @NotNull
    public final OutgoingContent getOriginal() {
        return this.f69624b;
    }

    @Override // io.ktor.http.content.OutgoingContent
    @Nullable
    public <T> T getProperty(@NotNull AttributeKey<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (T) this.f69624b.getProperty(key);
    }

    @Override // io.ktor.http.content.OutgoingContent
    @Nullable
    public HttpStatusCode getStatus() {
        return this.f69624b.getStatus();
    }

    @Override // io.ktor.http.content.OutgoingContent.ReadChannelContent
    @NotNull
    public ByteReadChannel readFrom() {
        throw null;
    }

    @Override // io.ktor.http.content.OutgoingContent
    public <T> void setProperty(@NotNull AttributeKey<T> key, @Nullable T t10) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.f69624b.setProperty(key, t10);
    }
}
