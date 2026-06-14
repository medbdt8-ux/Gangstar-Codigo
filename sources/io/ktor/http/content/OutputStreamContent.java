package io.ktor.http.content;

import io.ktor.http.ContentType;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.content.OutgoingContent;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.jvm.javaio.BlockingKt;
import java.io.Closeable;
import java.io.OutputStream;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class OutputStreamContent extends OutgoingContent.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final oc.p f69607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ContentType f69608c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HttpStatusCode f69609d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Long f69610e;

    /* JADX INFO: renamed from: io.ktor.http.content.OutputStreamContent$writeTo$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.http.content.OutputStreamContent$writeTo$2", f = "OutputStreamContent.kt", i = {}, l = {30}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements oc.l {
        final /* synthetic */ ByteWriteChannel $channel;
        Object L$0;
        int label;
        final /* synthetic */ OutputStreamContent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ByteWriteChannel byteWriteChannel, OutputStreamContent outputStreamContent, jc.c cVar) {
            super(1, cVar);
            this.$channel = byteWriteChannel;
            this.this$0 = outputStreamContent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(jc.c<?> cVar) {
            return new AnonymousClass2(this.$channel, this.this$0, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Closeable closeable;
            Throwable th;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                OutputStream outputStream = BlockingKt.toOutputStream(this.$channel);
                try {
                    oc.p pVar = this.this$0.f69607b;
                    this.L$0 = outputStream;
                    this.label = 1;
                    if (pVar.invoke(outputStream, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    closeable = outputStream;
                } catch (Throwable th2) {
                    closeable = outputStream;
                    th = th2;
                    throw th;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                closeable = (Closeable) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        throw th;
                    } catch (Throwable th4) {
                        CloseableKt.closeFinally(closeable, th);
                        throw th4;
                    }
                }
            }
            kotlin.m mVar = kotlin.m.f77947a;
            CloseableKt.closeFinally(closeable, null);
            return kotlin.m.f77947a;
        }

        @Override // oc.l
        public final Object invoke(jc.c<? super kotlin.m> cVar) {
            return ((AnonymousClass2) create(cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    public /* synthetic */ OutputStreamContent(oc.p pVar, ContentType contentType, HttpStatusCode httpStatusCode, Long l10, int i10, kotlin.jvm.internal.l lVar) {
        this(pVar, contentType, (i10 & 4) != 0 ? null : httpStatusCode, (i10 & 8) != 0 ? null : l10);
    }

    @Override // io.ktor.http.content.OutgoingContent
    @Nullable
    public Long getContentLength() {
        return this.f69610e;
    }

    @Override // io.ktor.http.content.OutgoingContent
    @NotNull
    public ContentType getContentType() {
        return this.f69608c;
    }

    @Override // io.ktor.http.content.OutgoingContent
    @Nullable
    public HttpStatusCode getStatus() {
        return this.f69609d;
    }

    @Override // io.ktor.http.content.OutgoingContent.e
    @Nullable
    public Object writeTo(@NotNull ByteWriteChannel byteWriteChannel, @NotNull jc.c<? super kotlin.m> cVar) {
        Object objWithBlocking = BlockingBridgeKt.withBlocking(new AnonymousClass2(byteWriteChannel, this, null), cVar);
        return objWithBlocking == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWithBlocking : kotlin.m.f77947a;
    }

    public OutputStreamContent(@NotNull oc.p body, @NotNull ContentType contentType, @Nullable HttpStatusCode httpStatusCode, @Nullable Long l10) {
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        this.f69607b = body;
        this.f69608c = contentType;
        this.f69609d = httpStatusCode;
        this.f69610e = l10;
    }
}
