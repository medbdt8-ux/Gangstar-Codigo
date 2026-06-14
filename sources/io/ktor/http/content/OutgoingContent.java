package io.ktor.http.content;

import io.ktor.http.ContentType;
import io.ktor.http.Headers;
import io.ktor.http.HttpStatusCode;
import io.ktor.util.AttributeKey;
import io.ktor.util.Attributes;
import io.ktor.util.AttributesJvmKt;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.h0;
import kotlinx.coroutines.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class OutgoingContent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Attributes f69605a;

    public static abstract class ReadChannelContent extends OutgoingContent {
        public ReadChannelContent() {
            super(null);
        }

        @NotNull
        public abstract ByteReadChannel readFrom();

        @NotNull
        public ByteReadChannel readFrom(@NotNull LongRange range) {
            Intrinsics.checkNotNullParameter(range, "range");
            return range.isEmpty() ? ByteReadChannel.f70023a.getEmpty() : ByteWriteChannelOperationsKt.writer((s) h0.f78910a, (CoroutineContext) Dispatchers.getUnconfined(), true, (oc.p) new OutgoingContent$ReadChannelContent$readFrom$1(this, range, null)).getChannel();
        }
    }

    public static abstract class a extends OutgoingContent {
        public a() {
            super(null);
        }

        @NotNull
        public abstract byte[] bytes();
    }

    public static abstract class b extends OutgoingContent {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final OutgoingContent f69606b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull OutgoingContent delegate) {
            super(null);
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            this.f69606b = delegate;
        }

        @NotNull
        public abstract b copy(@NotNull OutgoingContent outgoingContent);

        @NotNull
        public final OutgoingContent delegate() {
            return this.f69606b;
        }

        @Override // io.ktor.http.content.OutgoingContent
        @Nullable
        public Long getContentLength() {
            return this.f69606b.getContentLength();
        }

        @Override // io.ktor.http.content.OutgoingContent
        @Nullable
        public ContentType getContentType() {
            return this.f69606b.getContentType();
        }

        @Override // io.ktor.http.content.OutgoingContent
        @NotNull
        public Headers getHeaders() {
            return this.f69606b.getHeaders();
        }

        @Override // io.ktor.http.content.OutgoingContent
        @Nullable
        public <T> T getProperty(@NotNull AttributeKey<T> key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return (T) this.f69606b.getProperty(key);
        }

        @Override // io.ktor.http.content.OutgoingContent
        @Nullable
        public HttpStatusCode getStatus() {
            return this.f69606b.getStatus();
        }

        @Override // io.ktor.http.content.OutgoingContent
        public <T> void setProperty(@NotNull AttributeKey<T> key, @Nullable T t10) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.f69606b.setProperty(key, t10);
        }
    }

    public static abstract class c extends OutgoingContent {
        public c() {
            super(null);
        }
    }

    public static abstract class d extends OutgoingContent {
        public d() {
            super(null);
        }

        @Override // io.ktor.http.content.OutgoingContent
        @NotNull
        public final HttpStatusCode getStatus() {
            return HttpStatusCode.f69446c.getSwitchingProtocols();
        }

        @Nullable
        public abstract Object upgrade(@NotNull ByteReadChannel byteReadChannel, @NotNull ByteWriteChannel byteWriteChannel, @NotNull CoroutineContext coroutineContext, @NotNull CoroutineContext coroutineContext2, @NotNull jc.c<? super Job> cVar);
    }

    public static abstract class e extends OutgoingContent {
        public e() {
            super(null);
        }

        @Nullable
        public abstract Object writeTo(@NotNull ByteWriteChannel byteWriteChannel, @NotNull jc.c<? super kotlin.m> cVar);
    }

    public /* synthetic */ OutgoingContent(kotlin.jvm.internal.l lVar) {
        this();
    }

    @Nullable
    public Long getContentLength() {
        return null;
    }

    @Nullable
    public ContentType getContentType() {
        return null;
    }

    @NotNull
    public Headers getHeaders() {
        return Headers.f69367a.getEmpty();
    }

    @Nullable
    public <T> T getProperty(@NotNull AttributeKey<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Attributes attributes = this.f69605a;
        if (attributes != null) {
            return (T) attributes.getOrNull(key);
        }
        return null;
    }

    @Nullable
    public HttpStatusCode getStatus() {
        return null;
    }

    public <T> void setProperty(@NotNull AttributeKey<T> key, @Nullable T t10) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (t10 == null && this.f69605a == null) {
            return;
        }
        if (t10 == null) {
            Attributes attributes = this.f69605a;
            if (attributes != null) {
                attributes.remove(key);
                return;
            }
            return;
        }
        Attributes attributesAttributes$default = this.f69605a;
        if (attributesAttributes$default == null) {
            attributesAttributes$default = AttributesJvmKt.Attributes$default(false, 1, null);
        }
        this.f69605a = attributesAttributes$default;
        attributesAttributes$default.put(key, t10);
    }

    @Nullable
    public Headers trailers() {
        return null;
    }

    private OutgoingContent() {
    }
}
