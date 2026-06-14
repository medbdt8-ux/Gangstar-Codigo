package io.ktor.client.plugins;

import com.fyber.inneractive.sdk.bidder.TokenParametersOuterClass$TokenParameters;
import com.vungle.ads.internal.protos.Sdk;
import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestPipeline;
import io.ktor.client.statement.HttpResponseContainer;
import io.ktor.client.statement.HttpResponsePipeline;
import io.ktor.http.ContentType;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.logging.KtorSimpleLoggerJvmKt;
import io.ktor.utils.io.ByteReadChannel;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CompletableJob;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class DefaultTransformKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final vd.c f68752a = KtorSimpleLoggerJvmKt.KtorSimpleLogger("io.ktor.client.plugins.defaultTransformers");

    /* JADX INFO: renamed from: io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$1", f = "DefaultTransform.kt", i = {}, l = {61}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements oc.q {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX INFO: renamed from: io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$1$a */
        public static final class a extends OutgoingContent.a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final ContentType f68753b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final long f68754c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Object f68755d;

            a(ContentType contentType, Object obj) {
                this.f68755d = obj;
                this.f68753b = contentType == null ? ContentType.a.f69277a.getOctetStream() : contentType;
                this.f68754c = ((byte[]) obj).length;
            }

            @Override // io.ktor.http.content.OutgoingContent.a
            public byte[] bytes() {
                return (byte[]) this.f68755d;
            }

            @Override // io.ktor.http.content.OutgoingContent
            public Long getContentLength() {
                return Long.valueOf(this.f68754c);
            }

            @Override // io.ktor.http.content.OutgoingContent
            public ContentType getContentType() {
                return this.f68753b;
            }
        }

        /* JADX INFO: renamed from: io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$1$b */
        public static final class b extends OutgoingContent.ReadChannelContent {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Long f68756b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final ContentType f68757c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Object f68758d;

            b(io.ktor.util.pipeline.b bVar, ContentType contentType, Object obj) {
                this.f68758d = obj;
                String str = ((io.ktor.client.request.a) bVar.getContext()).getHeaders().get(HttpHeaders.f69372a.getContentLength());
                this.f68756b = str != null ? Long.valueOf(Long.parseLong(str)) : null;
                this.f68757c = contentType == null ? ContentType.a.f69277a.getOctetStream() : contentType;
            }

            @Override // io.ktor.http.content.OutgoingContent
            public Long getContentLength() {
                return this.f68756b;
            }

            @Override // io.ktor.http.content.OutgoingContent
            public ContentType getContentType() {
                return this.f68757c;
            }

            @Override // io.ktor.http.content.OutgoingContent.ReadChannelContent
            public ByteReadChannel readFrom() {
                return (ByteReadChannel) this.f68758d;
            }
        }

        AnonymousClass1(jc.c cVar) {
            super(3, cVar);
        }

        @Override // oc.q
        public final Object invoke(io.ktor.util.pipeline.b bVar, Object obj, jc.c<? super kotlin.m> cVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(cVar);
            anonymousClass1.L$0 = bVar;
            anonymousClass1.L$1 = obj;
            return anonymousClass1.invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            OutgoingContent aVar;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                io.ktor.util.pipeline.b bVar = (io.ktor.util.pipeline.b) this.L$0;
                Object obj2 = this.L$1;
                na.x headers = ((io.ktor.client.request.a) bVar.getContext()).getHeaders();
                HttpHeaders httpHeaders = HttpHeaders.f69372a;
                if (headers.get(httpHeaders.getAccept()) == null) {
                    ((io.ktor.client.request.a) bVar.getContext()).getHeaders().append(httpHeaders.getAccept(), "*/*");
                }
                ContentType contentType = HttpMessagePropertiesKt.contentType((na.d0) bVar.getContext());
                if (obj2 instanceof String) {
                    String str = (String) obj2;
                    if (contentType == null) {
                        contentType = ContentType.e.f69317a.getPlain();
                    }
                    aVar = new io.ktor.http.content.p(str, contentType, null, 4, null);
                } else {
                    aVar = obj2 instanceof byte[] ? new a(contentType, obj2) : obj2 instanceof ByteReadChannel ? new b(bVar, contentType, obj2) : obj2 instanceof OutgoingContent ? (OutgoingContent) obj2 : DefaultTransformersJvmKt.platformRequestDefaultTransform(contentType, (io.ktor.client.request.a) bVar.getContext(), obj2);
                }
                if ((aVar != null ? aVar.getContentType() : null) != null) {
                    ((io.ktor.client.request.a) bVar.getContext()).getHeaders().remove(httpHeaders.getContentType());
                    DefaultTransformKt.f68752a.trace("Transformed with default transformers request body for " + ((io.ktor.client.request.a) bVar.getContext()).getUrl() + " from " + Reflection.getOrCreateKotlinClass(obj2.getClass()));
                    this.L$0 = null;
                    this.label = 1;
                    if (bVar.proceedWith(aVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$2", f = "DefaultTransform.kt", i = {0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 5, 5, 6, 6, 7, 7, 8, 8, 9, 9}, l = {TokenParametersOuterClass$TokenParameters.MEDIAMUTED_FIELD_NUMBER, TokenParametersOuterClass$TokenParameters.ADSERVICESVERSION_FIELD_NUMBER, TokenParametersOuterClass$TokenParameters.ADSERVICESVERSION_FIELD_NUMBER, 81, 81, 85, 92, 116, Sdk.SDKError.Reason.TPAT_ERROR_VALUE, Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE}, m = "invokeSuspend", n = {"$this$intercept", "info", "$this$intercept", "info", "$this$intercept", "info", "$this$intercept", "info", "$this$intercept", "info", "$this$intercept", "info", "$this$intercept", "info", "$this$intercept", "info", "$this$intercept", "info", "$this$intercept", "info"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
    static final class AnonymousClass2 extends SuspendLambda implements oc.q {
        final /* synthetic */ HttpClient $this_defaultTransformers;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(HttpClient httpClient, jc.c cVar) {
            super(3, cVar);
            this.$this_defaultTransformers = httpClient;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.m b(CompletableJob completableJob, Throwable th) {
            completableJob.complete();
            return kotlin.m.f77947a;
        }

        @Override // oc.q
        public final Object invoke(io.ktor.util.pipeline.b bVar, HttpResponseContainer httpResponseContainer, jc.c<? super kotlin.m> cVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$this_defaultTransformers, cVar);
            anonymousClass2.L$0 = bVar;
            anonymousClass2.L$1 = httpResponseContainer;
            return anonymousClass2.invokeSuspend(kotlin.m.f77947a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:36:0x015a A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:37:0x015b  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x01ce A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:54:0x01cf  */
        /* JADX WARN: Removed duplicated region for block: B:94:0x032f A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:95:0x0330  */
        /* JADX WARN: Removed duplicated region for block: B:98:0x0338  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r21) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 904
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.DefaultTransformKt.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final void defaultTransformers(@NotNull HttpClient httpClient) {
        Intrinsics.checkNotNullParameter(httpClient, "<this>");
        httpClient.getRequestPipeline().intercept(HttpRequestPipeline.f69149h.getRender(), new AnonymousClass1(null));
        httpClient.getResponsePipeline().intercept(HttpResponsePipeline.f69214h.getParse(), new AnonymousClass2(httpClient, null));
        DefaultTransformersJvmKt.platformResponseDefaultTransformers(httpClient);
    }
}
