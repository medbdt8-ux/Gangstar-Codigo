package io.ktor.client.plugins;

import io.ktor.client.request.HttpRequest;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.Headers;
import io.ktor.http.HttpHeaders;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpRequestRetryConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public oc.q f68793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public oc.q f68794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public oc.p f68795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private oc.p f68796d = new AnonymousClass1(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private oc.p f68797e = new oc.p() { // from class: io.ktor.client.plugins.z
        @Override // oc.p
        public final Object invoke(Object obj, Object obj2) {
            return HttpRequestRetryConfig.l((i0) obj, (io.ktor.client.request.a) obj2);
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f68798f;

    /* JADX INFO: renamed from: io.ktor.client.plugins.HttpRequestRetryConfig$delay$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.HttpRequestRetryConfig$delay$1", f = "HttpRequestRetry.kt", i = {}, l = {42}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements oc.p {
        /* synthetic */ long J$0;
        int label;

        AnonymousClass1(jc.c cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(cVar);
            anonymousClass1.J$0 = ((Number) obj).longValue();
            return anonymousClass1;
        }

        public final Object invoke(long j10, jc.c<? super kotlin.m> cVar) {
            return ((AnonymousClass1) create(Long.valueOf(j10), cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                long j10 = this.J$0;
                this.label = 1;
                if (DelayKt.delay(j10, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return kotlin.m.f77947a;
        }

        @Override // oc.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Number) obj).longValue(), (jc.c<? super kotlin.m>) obj2);
        }
    }

    public HttpRequestRetryConfig() {
        retryOnExceptionOrServerErrors(3);
        exponentialDelay$default(this, 0.0d, 0L, 0L, 0L, false, 31, null);
    }

    public static /* synthetic */ void constantDelay$default(HttpRequestRetryConfig httpRequestRetryConfig, long j10, long j11, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = 1000;
        }
        if ((i10 & 2) != 0) {
            j11 = 1000;
        }
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        httpRequestRetryConfig.constantDelay(j10, j11, z10);
    }

    public static /* synthetic */ void delayMillis$default(HttpRequestRetryConfig httpRequestRetryConfig, boolean z10, oc.p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        httpRequestRetryConfig.delayMillis(z10, pVar);
    }

    public static /* synthetic */ void exponentialDelay$default(HttpRequestRetryConfig httpRequestRetryConfig, double d10, long j10, long j11, long j12, boolean z10, int i10, Object obj) {
        httpRequestRetryConfig.exponentialDelay((i10 & 1) != 0 ? 2.0d : d10, (i10 & 2) != 0 ? 1000L : j10, (i10 & 4) != 0 ? 60000L : j11, (i10 & 8) == 0 ? j12 : 1000L, (i10 & 16) != 0 ? true : z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long i(long j10, HttpRequestRetryConfig httpRequestRetryConfig, long j11, g0 delayMillis, int i10) {
        Intrinsics.checkNotNullParameter(delayMillis, "$this$delayMillis");
        return j10 + httpRequestRetryConfig.o(j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long j(boolean z10, oc.p pVar, g0 g0Var, int i10) {
        Headers headers;
        String str;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(g0Var, "<this>");
        if (!z10) {
            return ((Number) pVar.invoke(g0Var, Integer.valueOf(i10))).longValue();
        }
        HttpResponse response = g0Var.getResponse();
        Long lValueOf = (response == null || (headers = response.getHeaders()) == null || (str = headers.get(HttpHeaders.f69372a.getRetryAfter())) == null || (longOrNull = kotlin.text.j.toLongOrNull(str)) == null) ? null : Long.valueOf(longOrNull.longValue() * ((long) 1000));
        return Math.max(((Number) pVar.invoke(g0Var, Integer.valueOf(i10))).longValue(), lValueOf != null ? lValueOf.longValue() : 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long k(double d10, long j10, long j11, HttpRequestRetryConfig httpRequestRetryConfig, long j12, g0 delayMillis, int i10) {
        Intrinsics.checkNotNullParameter(delayMillis, "$this$delayMillis");
        return Math.min((long) (Math.pow(d10, i10 - 1) * j10), j11) + httpRequestRetryConfig.o(j12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m l(i0 i0Var, io.ktor.client.request.a it) {
        Intrinsics.checkNotNullParameter(i0Var, "<this>");
        Intrinsics.checkNotNullParameter(it, "it");
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m(j0 j0Var, HttpRequest httpRequest, HttpResponse httpResponse) {
        Intrinsics.checkNotNullParameter(j0Var, "<this>");
        Intrinsics.checkNotNullParameter(httpRequest, "<unused var>");
        Intrinsics.checkNotNullParameter(httpResponse, "<unused var>");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n(j0 j0Var, io.ktor.client.request.a aVar, Throwable th) {
        Intrinsics.checkNotNullParameter(j0Var, "<this>");
        Intrinsics.checkNotNullParameter(aVar, "<unused var>");
        Intrinsics.checkNotNullParameter(th, "<unused var>");
        return false;
    }

    private final long o(long j10) {
        if (j10 == 0) {
            return 0L;
        }
        return Random.f77961a.nextLong(j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(boolean z10, j0 retryOnExceptionIf, io.ktor.client.request.a aVar, Throwable cause) {
        Intrinsics.checkNotNullParameter(retryOnExceptionIf, "$this$retryOnExceptionIf");
        Intrinsics.checkNotNullParameter(aVar, "<unused var>");
        Intrinsics.checkNotNullParameter(cause, "cause");
        return HttpRequestRetryKt.h(cause) ? z10 : !(cause instanceof CancellationException);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean q(j0 retryIf, HttpRequest httpRequest, HttpResponse response) {
        Intrinsics.checkNotNullParameter(retryIf, "$this$retryIf");
        Intrinsics.checkNotNullParameter(httpRequest, "<unused var>");
        Intrinsics.checkNotNullParameter(response, "response");
        int value = response.getStatus().getValue();
        return 500 <= value && value < 600;
    }

    public static /* synthetic */ void retryIf$default(HttpRequestRetryConfig httpRequestRetryConfig, int i10, oc.q qVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = -1;
        }
        httpRequestRetryConfig.retryIf(i10, qVar);
    }

    public static /* synthetic */ void retryOnException$default(HttpRequestRetryConfig httpRequestRetryConfig, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = -1;
        }
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        httpRequestRetryConfig.retryOnException(i10, z10);
    }

    public static /* synthetic */ void retryOnExceptionIf$default(HttpRequestRetryConfig httpRequestRetryConfig, int i10, oc.q qVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = -1;
        }
        httpRequestRetryConfig.retryOnExceptionIf(i10, qVar);
    }

    public static /* synthetic */ void retryOnExceptionOrServerErrors$default(HttpRequestRetryConfig httpRequestRetryConfig, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = -1;
        }
        httpRequestRetryConfig.retryOnExceptionOrServerErrors(i10);
    }

    public static /* synthetic */ void retryOnServerErrors$default(HttpRequestRetryConfig httpRequestRetryConfig, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = -1;
        }
        httpRequestRetryConfig.retryOnServerErrors(i10);
    }

    public final void constantDelay(final long j10, final long j11, boolean z10) {
        if (j10 <= 0) {
            throw new IllegalStateException("Check failed.");
        }
        if (j11 < 0) {
            throw new IllegalStateException("Check failed.");
        }
        delayMillis(z10, new oc.p() { // from class: io.ktor.client.plugins.a0
            @Override // oc.p
            public final Object invoke(Object obj, Object obj2) {
                return Long.valueOf(HttpRequestRetryConfig.i(j10, this, j11, (g0) obj, ((Integer) obj2).intValue()));
            }
        });
    }

    public final void delay(@NotNull oc.p block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.f68796d = block;
    }

    public final void delayMillis(final boolean z10, @NotNull final oc.p block) {
        Intrinsics.checkNotNullParameter(block, "block");
        setDelayMillis$ktor_client_core(new oc.p() { // from class: io.ktor.client.plugins.b0
            @Override // oc.p
            public final Object invoke(Object obj, Object obj2) {
                return Long.valueOf(HttpRequestRetryConfig.j(z10, block, (g0) obj, ((Integer) obj2).intValue()));
            }
        });
    }

    public final void exponentialDelay(final double d10, final long j10, final long j11, final long j12, boolean z10) {
        if (d10 <= 0.0d) {
            throw new IllegalStateException("Check failed.");
        }
        if (j10 <= 0) {
            throw new IllegalStateException("Check failed.");
        }
        if (j11 <= 0) {
            throw new IllegalStateException("Check failed.");
        }
        if (j12 < 0) {
            throw new IllegalStateException("Check failed.");
        }
        delayMillis(z10, new oc.p() { // from class: io.ktor.client.plugins.c0
            @Override // oc.p
            public final Object invoke(Object obj, Object obj2) {
                return Long.valueOf(HttpRequestRetryConfig.k(d10, j10, j11, this, j12, (g0) obj, ((Integer) obj2).intValue()));
            }
        });
    }

    @NotNull
    public final oc.p getDelay$ktor_client_core() {
        return this.f68796d;
    }

    @NotNull
    public final oc.p getDelayMillis$ktor_client_core() {
        oc.p pVar = this.f68795c;
        if (pVar != null) {
            return pVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("delayMillis");
        return null;
    }

    public final int getMaxRetries() {
        return this.f68798f;
    }

    @NotNull
    public final oc.p getModifyRequest() {
        return this.f68797e;
    }

    @Nullable
    public final oc.q getRetryIf() {
        if (this.f68793a != null) {
            return getShouldRetry$ktor_client_core();
        }
        return null;
    }

    @Nullable
    public final oc.q getRetryOnExceptionIf() {
        if (this.f68794b != null) {
            return getShouldRetryOnException$ktor_client_core();
        }
        return null;
    }

    @NotNull
    public final oc.q getShouldRetry$ktor_client_core() {
        oc.q qVar = this.f68793a;
        if (qVar != null) {
            return qVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("shouldRetry");
        return null;
    }

    @NotNull
    public final oc.q getShouldRetryOnException$ktor_client_core() {
        oc.q qVar = this.f68794b;
        if (qVar != null) {
            return qVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("shouldRetryOnException");
        return null;
    }

    public final void modifyRequest(@NotNull oc.p block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.f68797e = block;
    }

    public final void noRetry() {
        this.f68798f = 0;
        setShouldRetry$ktor_client_core(new oc.q() { // from class: io.ktor.client.plugins.x
            @Override // oc.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return Boolean.valueOf(HttpRequestRetryConfig.m((j0) obj, (HttpRequest) obj2, (HttpResponse) obj3));
            }
        });
        setShouldRetryOnException$ktor_client_core(new oc.q() { // from class: io.ktor.client.plugins.y
            @Override // oc.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return Boolean.valueOf(HttpRequestRetryConfig.n((j0) obj, (io.ktor.client.request.a) obj2, (Throwable) obj3));
            }
        });
    }

    public final void retryIf(int i10, @NotNull oc.q block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (i10 != -1) {
            this.f68798f = i10;
        }
        setShouldRetry$ktor_client_core(block);
    }

    public final void retryOnException(int i10, final boolean z10) {
        retryOnExceptionIf(i10, new oc.q() { // from class: io.ktor.client.plugins.w
            @Override // oc.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return Boolean.valueOf(HttpRequestRetryConfig.p(z10, (j0) obj, (io.ktor.client.request.a) obj2, (Throwable) obj3));
            }
        });
    }

    public final void retryOnExceptionIf(int i10, @NotNull oc.q block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (i10 != -1) {
            this.f68798f = i10;
        }
        setShouldRetryOnException$ktor_client_core(block);
    }

    public final void retryOnExceptionOrServerErrors(int i10) {
        retryOnServerErrors(i10);
        retryOnException$default(this, i10, false, 2, null);
    }

    public final void retryOnServerErrors(int i10) {
        retryIf(i10, new oc.q() { // from class: io.ktor.client.plugins.d0
            @Override // oc.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return Boolean.valueOf(HttpRequestRetryConfig.q((j0) obj, (HttpRequest) obj2, (HttpResponse) obj3));
            }
        });
    }

    public final void setDelay$ktor_client_core(@NotNull oc.p pVar) {
        Intrinsics.checkNotNullParameter(pVar, "<set-?>");
        this.f68796d = pVar;
    }

    public final void setDelayMillis$ktor_client_core(@NotNull oc.p pVar) {
        Intrinsics.checkNotNullParameter(pVar, "<set-?>");
        this.f68795c = pVar;
    }

    public final void setMaxRetries(int i10) {
        this.f68798f = i10;
    }

    public final void setShouldRetry$ktor_client_core(@NotNull oc.q qVar) {
        Intrinsics.checkNotNullParameter(qVar, "<set-?>");
        this.f68793a = qVar;
    }

    public final void setShouldRetryOnException$ktor_client_core(@NotNull oc.q qVar) {
        Intrinsics.checkNotNullParameter(qVar, "<set-?>");
        this.f68794b = qVar;
    }
}
