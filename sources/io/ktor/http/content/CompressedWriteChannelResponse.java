package io.ktor.http.content;

import com.mbridge.msdk.out.MBSupportMuteAdType;
import io.ktor.http.ContentType;
import io.ktor.http.Headers;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.AttributeKey;
import io.ktor.util.ContentEncoder;
import io.ktor.util.StringValuesKt;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.ByteWriteChannelKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.ResultKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.s;
import na.x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class CompressedWriteChannelResponse extends OutgoingContent.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final OutgoingContent.e f69594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CoroutineContext f69595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final kotlin.f f69596d;

    /* JADX INFO: renamed from: io.ktor.http.content.CompressedWriteChannelResponse$writeTo$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.http.content.CompressedWriteChannelResponse$writeTo$2", f = "CompressedContent.kt", i = {0}, l = {MBSupportMuteAdType.REWARD_VIDEO}, m = "invokeSuspend", n = {"$this$use$iv"}, s = {"L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements oc.p {
        final /* synthetic */ ByteWriteChannel $channel;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ByteWriteChannel byteWriteChannel, jc.c cVar) {
            super(2, cVar);
            this.$channel = byteWriteChannel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            AnonymousClass2 anonymousClass2 = CompressedWriteChannelResponse.this.new AnonymousClass2(this.$channel, cVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                s sVar = (s) this.L$0;
                CompressedWriteChannelResponse.this.getEncoder();
                sVar.getCoroutineContext();
                throw null;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ByteWriteChannel byteWriteChannel = (ByteWriteChannel) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                ByteWriteChannelKt.close(byteWriteChannel);
                return kotlin.m.f77947a;
            } finally {
            }
        }

        @Override // oc.p
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((AnonymousClass2) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    public CompressedWriteChannelResponse(@NotNull OutgoingContent.e original, @NotNull ContentEncoder encoder, @NotNull CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(original, "original");
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        this.f69594b = original;
        this.f69595c = coroutineContext;
        this.f69596d = kotlin.g.lazy(LazyThreadSafetyMode.f77506c, new oc.a() { // from class: io.ktor.http.content.g
            @Override // oc.a
            public final Object invoke() {
                return CompressedWriteChannelResponse.c(this.f69628a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Headers c(CompressedWriteChannelResponse compressedWriteChannelResponse) {
        Headers.a aVar = Headers.f69367a;
        StringValuesKt.appendFiltered$default(new x(0, 1, null), compressedWriteChannelResponse.f69594b.getHeaders(), false, new oc.p() { // from class: io.ktor.http.content.h
            @Override // oc.p
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(CompressedWriteChannelResponse.d((String) obj, (String) obj2));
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
        if (this.f69594b.getContentLength() == null) {
            return null;
        }
        throw null;
    }

    @Override // io.ktor.http.content.OutgoingContent
    @Nullable
    public ContentType getContentType() {
        return this.f69594b.getContentType();
    }

    @NotNull
    public final CoroutineContext getCoroutineContext() {
        return this.f69595c;
    }

    @NotNull
    public final ContentEncoder getEncoder() {
        return null;
    }

    @Override // io.ktor.http.content.OutgoingContent
    @NotNull
    public Headers getHeaders() {
        return (Headers) this.f69596d.getValue();
    }

    @NotNull
    public final OutgoingContent.e getOriginal() {
        return this.f69594b;
    }

    @Override // io.ktor.http.content.OutgoingContent
    @Nullable
    public <T> T getProperty(@NotNull AttributeKey<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (T) this.f69594b.getProperty(key);
    }

    @Override // io.ktor.http.content.OutgoingContent
    @Nullable
    public HttpStatusCode getStatus() {
        return this.f69594b.getStatus();
    }

    @Override // io.ktor.http.content.OutgoingContent
    public <T> void setProperty(@NotNull AttributeKey<T> key, @Nullable T t10) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.f69594b.setProperty(key, t10);
    }

    @Override // io.ktor.http.content.OutgoingContent.e
    @Nullable
    public Object writeTo(@NotNull ByteWriteChannel byteWriteChannel, @NotNull jc.c<? super kotlin.m> cVar) {
        Object objWithContext = BuildersKt.withContext(this.f69595c, new AnonymousClass2(byteWriteChannel, null), cVar);
        return objWithContext == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWithContext : kotlin.m.f77947a;
    }
}
