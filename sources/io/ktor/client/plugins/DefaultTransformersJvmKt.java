package io.ktor.client.plugins;

import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.statement.HttpResponseContainer;
import io.ktor.client.statement.HttpResponsePipeline;
import io.ktor.http.ContentType;
import io.ktor.http.HttpHeaders;
import io.ktor.http.content.OutgoingContent;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.jvm.javaio.BlockingKt;
import io.ktor.utils.io.jvm.javaio.ReadingKt;
import java.io.IOException;
import java.io.InputStream;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class DefaultTransformersJvmKt {

    public static final class a extends OutgoingContent.ReadChannelContent {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Long f68759b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ContentType f68760c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Object f68761d;

        a(io.ktor.client.request.a aVar, ContentType contentType, Object obj) {
            this.f68761d = obj;
            String str = aVar.getHeaders().get(HttpHeaders.f69372a.getContentLength());
            this.f68759b = str != null ? Long.valueOf(Long.parseLong(str)) : null;
            this.f68760c = contentType == null ? ContentType.a.f69277a.getOctetStream() : contentType;
        }

        @Override // io.ktor.http.content.OutgoingContent
        public Long getContentLength() {
            return this.f68759b;
        }

        @Override // io.ktor.http.content.OutgoingContent
        public ContentType getContentType() {
            return this.f68760c;
        }

        @Override // io.ktor.http.content.OutgoingContent.ReadChannelContent
        public ByteReadChannel readFrom() {
            return ReadingKt.toByteReadChannelWithArrayPool$default((InputStream) this.f68761d, null, null, 3, null);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.DefaultTransformersJvmKt$platformResponseDefaultTransformers$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.DefaultTransformersJvmKt$platformResponseDefaultTransformers$1", f = "DefaultTransformersJvm.kt", i = {}, l = {33}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements oc.q {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX INFO: renamed from: io.ktor.client.plugins.DefaultTransformersJvmKt$platformResponseDefaultTransformers$1$a */
        public static final class a extends InputStream {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ InputStream f68762a;

            a(InputStream inputStream) {
                this.f68762a = inputStream;
            }

            @Override // java.io.InputStream
            public int available() {
                return this.f68762a.available();
            }

            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                super.close();
                this.f68762a.close();
            }

            @Override // java.io.InputStream
            public int read() {
                return this.f68762a.read();
            }

            @Override // java.io.InputStream
            public int read(byte[] b10, int i10, int i11) {
                Intrinsics.checkNotNullParameter(b10, "b");
                return this.f68762a.read(b10, i10, i11);
            }
        }

        AnonymousClass1(jc.c cVar) {
            super(3, cVar);
        }

        @Override // oc.q
        public final Object invoke(io.ktor.util.pipeline.b bVar, HttpResponseContainer httpResponseContainer, jc.c<? super kotlin.m> cVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(cVar);
            anonymousClass1.L$0 = bVar;
            anonymousClass1.L$1 = httpResponseContainer;
            return anonymousClass1.invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                io.ktor.util.pipeline.b bVar = (io.ktor.util.pipeline.b) this.L$0;
                HttpResponseContainer httpResponseContainer = (HttpResponseContainer) this.L$1;
                ua.a aVarComponent1 = httpResponseContainer.component1();
                Object objComponent2 = httpResponseContainer.component2();
                if (!(objComponent2 instanceof ByteReadChannel)) {
                    return kotlin.m.f77947a;
                }
                if (Intrinsics.areEqual(aVarComponent1.getType(), Reflection.getOrCreateKotlinClass(InputStream.class))) {
                    HttpResponseContainer httpResponseContainer2 = new HttpResponseContainer(aVarComponent1, new a(BlockingKt.toInputStream((ByteReadChannel) objComponent2, (Job) ((HttpClientCall) bVar.getContext()).getCoroutineContext().get(Job.Q8))));
                    this.L$0 = null;
                    this.label = 1;
                    if (bVar.proceedWith(httpResponseContainer2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return kotlin.m.f77947a;
        }
    }

    @Nullable
    public static final OutgoingContent platformRequestDefaultTransform(@Nullable ContentType contentType, @NotNull io.ktor.client.request.a context, @NotNull Object body) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(body, "body");
        if (body instanceof InputStream) {
            return new a(context, contentType, body);
        }
        return null;
    }

    public static final void platformResponseDefaultTransformers(@NotNull HttpClient httpClient) {
        Intrinsics.checkNotNullParameter(httpClient, "<this>");
        httpClient.getResponsePipeline().intercept(HttpResponsePipeline.f69214h.getParse(), new AnonymousClass1(null));
    }
}
