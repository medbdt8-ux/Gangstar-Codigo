package io.ktor.client.statement;

import androidx.core.app.NotificationCompat;
import com.ironsource.Ee;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.utils.ExceptionUtilsJvmKt;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpStatement {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final io.ktor.client.request.a f69221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HttpClient f69222b;

    /* JADX INFO: renamed from: io.ktor.client.statement.HttpStatement$cleanup$1, reason: invalid class name */
    @c(c = "io.ktor.client.statement.HttpStatement", f = "HttpStatement.kt", i = {}, l = {185}, m = "cleanup", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpStatement.this.cleanup(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.statement.HttpStatement$execute$1, reason: invalid class name and case insensitive filesystem */
    @c(c = "io.ktor.client.statement.HttpStatement", f = "HttpStatement.kt", i = {0, 1}, l = {54, 57, 59, 59}, m = "execute", n = {"block", Ee.f34789n}, s = {"L$0", "L$0"})
    static final class C40351<T> extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C40351(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpStatement.this.execute(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.statement.HttpStatement$fetchResponse$1, reason: invalid class name and case insensitive filesystem */
    @c(c = "io.ktor.client.statement.HttpStatement", f = "HttpStatement.kt", i = {1, 2}, l = {162, 165, 166}, m = "fetchResponse", n = {NotificationCompat.CATEGORY_CALL, "result"}, s = {"L$0", "L$0"})
    static final class C40361 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C40361(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpStatement.this.fetchResponse(this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.statement.HttpStatement$fetchStreamingResponse$1, reason: invalid class name and case insensitive filesystem */
    @c(c = "io.ktor.client.statement.HttpStatement", f = "HttpStatement.kt", i = {}, l = {150}, m = "fetchStreamingResponse", n = {}, s = {})
    static final class C40371 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C40371(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpStatement.this.fetchStreamingResponse(this);
        }
    }

    public HttpStatement(@NotNull io.ktor.client.request.a builder, @NotNull HttpClient client) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(client, "client");
        this.f69221a = builder;
        this.f69222b = client;
    }

    public static /* synthetic */ void getClient$annotations() {
    }

    public final /* synthetic */ <T> Object body(jc.c<? super T> cVar) throws Throwable {
        try {
            InlineMarker.mark(3);
            InlineMarker.mark(0);
            Object objFetchStreamingResponse = fetchStreamingResponse(null);
            InlineMarker.mark(1);
            HttpResponse httpResponse = (HttpResponse) objFetchStreamingResponse;
            try {
                InlineMarker.mark(3);
                HttpClientCall call = httpResponse.getCall();
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
                try {
                    Intrinsics.reifiedOperationMarker(6, "T");
                } catch (Throwable unused) {
                }
                ua.a aVar = new ua.a(orCreateKotlinClass, null);
                InlineMarker.mark(0);
                Object objBodyNullable = call.bodyNullable(aVar, null);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                return objBodyNullable;
            } finally {
                InlineMarker.finallyStart(1);
                HttpResponseKt.complete(httpResponse);
                InlineMarker.finallyEnd(1);
            }
        } catch (CancellationException e10) {
            throw ExceptionUtilsJvmKt.unwrapCancellationException(e10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object cleanup(@org.jetbrains.annotations.NotNull io.ktor.client.statement.HttpResponse r5, @org.jetbrains.annotations.NotNull jc.c<? super kotlin.m> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof io.ktor.client.statement.HttpStatement.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            io.ktor.client.statement.HttpStatement$cleanup$1 r0 = (io.ktor.client.statement.HttpStatement.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.client.statement.HttpStatement$cleanup$1 r0 = new io.ktor.client.statement.HttpStatement$cleanup$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.L$0
            kotlinx.coroutines.CompletableJob r5 = (kotlinx.coroutines.CompletableJob) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L5c
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlin.coroutines.CoroutineContext r6 = r5.getCoroutineContext()
            kotlinx.coroutines.Job$a r2 = kotlinx.coroutines.Job.Q8
            kotlin.coroutines.CoroutineContext$Element r6 = r6.get(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            kotlinx.coroutines.CompletableJob r6 = (kotlinx.coroutines.CompletableJob) r6
            r6.complete()
            io.ktor.utils.io.ByteReadChannel r5 = r5.getRawContent()     // Catch: java.lang.Throwable -> L51
            io.ktor.utils.io.ByteReadChannelKt.cancel(r5)     // Catch: java.lang.Throwable -> L51
        L51:
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r5 = r6.join(r0)
            if (r5 != r1) goto L5c
            return r1
        L5c:
            kotlin.m r5 = kotlin.m.f77947a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.statement.HttpStatement.cleanup(io.ktor.client.statement.HttpResponse, jc.c):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:55|(1:(1:(1:(1:(2:14|15)(3:16|17|50))(3:21|22|58))(5:24|56|25|41|(1:43)(2:44|45)))(2:29|30))(3:32|33|(1:35))|36|53|37|(1:39)(3:40|41|(0)(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0086, code lost:
    
        r9 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0091, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0083 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0091 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> java.lang.Object execute(@org.jetbrains.annotations.NotNull oc.p r9, @org.jetbrains.annotations.NotNull jc.c<? super T> r10) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r10 instanceof io.ktor.client.statement.HttpStatement.C40351
            if (r0 == 0) goto L13
            r0 = r10
            io.ktor.client.statement.HttpStatement$execute$1 r0 = (io.ktor.client.statement.HttpStatement.C40351) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.client.statement.HttpStatement$execute$1 r0 = new io.ktor.client.statement.HttpStatement$execute$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L5b
            if (r2 == r6) goto L53
            if (r2 == r5) goto L46
            if (r2 == r4) goto L40
            if (r2 == r3) goto L36
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L36:
            java.lang.Object r9 = r0.L$0
            java.lang.Throwable r9 = (java.lang.Throwable) r9
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.util.concurrent.CancellationException -> L3e
            goto L92
        L3e:
            r9 = move-exception
            goto L93
        L40:
            java.lang.Object r9 = r0.L$0
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.util.concurrent.CancellationException -> L3e
            goto L85
        L46:
            java.lang.Object r9 = r0.L$0
            io.ktor.client.statement.HttpResponse r9 = (io.ktor.client.statement.HttpResponse) r9
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L4e
            goto L79
        L4e:
            r10 = move-exception
            r7 = r10
            r10 = r9
            r9 = r7
            goto L87
        L53:
            java.lang.Object r9 = r0.L$0
            oc.p r9 = (oc.p) r9
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.util.concurrent.CancellationException -> L3e
            goto L69
        L5b:
            kotlin.ResultKt.throwOnFailure(r10)
            r0.L$0 = r9     // Catch: java.util.concurrent.CancellationException -> L3e
            r0.label = r6     // Catch: java.util.concurrent.CancellationException -> L3e
            java.lang.Object r10 = r8.fetchStreamingResponse(r0)     // Catch: java.util.concurrent.CancellationException -> L3e
            if (r10 != r1) goto L69
            return r1
        L69:
            io.ktor.client.statement.HttpResponse r10 = (io.ktor.client.statement.HttpResponse) r10     // Catch: java.util.concurrent.CancellationException -> L3e
            r0.L$0 = r10     // Catch: java.lang.Throwable -> L86
            r0.label = r5     // Catch: java.lang.Throwable -> L86
            java.lang.Object r9 = r9.invoke(r10, r0)     // Catch: java.lang.Throwable -> L86
            if (r9 != r1) goto L76
            return r1
        L76:
            r7 = r10
            r10 = r9
            r9 = r7
        L79:
            r0.L$0 = r10     // Catch: java.util.concurrent.CancellationException -> L3e
            r0.label = r4     // Catch: java.util.concurrent.CancellationException -> L3e
            java.lang.Object r9 = r8.cleanup(r9, r0)     // Catch: java.util.concurrent.CancellationException -> L3e
            if (r9 != r1) goto L84
            return r1
        L84:
            r9 = r10
        L85:
            return r9
        L86:
            r9 = move-exception
        L87:
            r0.L$0 = r9     // Catch: java.util.concurrent.CancellationException -> L3e
            r0.label = r3     // Catch: java.util.concurrent.CancellationException -> L3e
            java.lang.Object r10 = r8.cleanup(r10, r0)     // Catch: java.util.concurrent.CancellationException -> L3e
            if (r10 != r1) goto L92
            return r1
        L92:
            throw r9     // Catch: java.util.concurrent.CancellationException -> L3e
        L93:
            java.lang.Throwable r9 = io.ktor.client.utils.ExceptionUtilsJvmKt.unwrapCancellationException(r9)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.statement.HttpStatement.execute(oc.p, jc.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0084 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fetchResponse(@org.jetbrains.annotations.NotNull jc.c<? super io.ktor.client.statement.HttpResponse> r7) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r7 instanceof io.ktor.client.statement.HttpStatement.C40361
            if (r0 == 0) goto L13
            r0 = r7
            io.ktor.client.statement.HttpStatement$fetchResponse$1 r0 = (io.ktor.client.statement.HttpStatement.C40361) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.client.statement.HttpStatement$fetchResponse$1 r0 = new io.ktor.client.statement.HttpStatement$fetchResponse$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L49
            if (r2 == r5) goto L45
            if (r2 == r4) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r0 = r0.L$0
            io.ktor.client.statement.HttpResponse r0 = (io.ktor.client.statement.HttpResponse) r0
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.util.concurrent.CancellationException -> L33
            goto L86
        L33:
            r7 = move-exception
            goto L87
        L35:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L3d:
            java.lang.Object r2 = r0.L$0
            io.ktor.client.call.HttpClientCall r2 = (io.ktor.client.call.HttpClientCall) r2
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.util.concurrent.CancellationException -> L33
            goto L70
        L45:
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.util.concurrent.CancellationException -> L33
            goto L62
        L49:
            kotlin.ResultKt.throwOnFailure(r7)
            io.ktor.client.request.a r7 = new io.ktor.client.request.a     // Catch: java.util.concurrent.CancellationException -> L33
            r7.<init>()     // Catch: java.util.concurrent.CancellationException -> L33
            io.ktor.client.request.a r2 = r6.f69221a     // Catch: java.util.concurrent.CancellationException -> L33
            io.ktor.client.request.a r7 = r7.takeFromWithExecutionContext(r2)     // Catch: java.util.concurrent.CancellationException -> L33
            io.ktor.client.HttpClient r2 = r6.f69222b     // Catch: java.util.concurrent.CancellationException -> L33
            r0.label = r5     // Catch: java.util.concurrent.CancellationException -> L33
            java.lang.Object r7 = r2.execute$ktor_client_core(r7, r0)     // Catch: java.util.concurrent.CancellationException -> L33
            if (r7 != r1) goto L62
            return r1
        L62:
            r2 = r7
            io.ktor.client.call.HttpClientCall r2 = (io.ktor.client.call.HttpClientCall) r2     // Catch: java.util.concurrent.CancellationException -> L33
            r0.L$0 = r2     // Catch: java.util.concurrent.CancellationException -> L33
            r0.label = r4     // Catch: java.util.concurrent.CancellationException -> L33
            java.lang.Object r7 = io.ktor.client.call.SavedCallKt.save(r2, r0)     // Catch: java.util.concurrent.CancellationException -> L33
            if (r7 != r1) goto L70
            return r1
        L70:
            io.ktor.client.call.HttpClientCall r7 = (io.ktor.client.call.HttpClientCall) r7     // Catch: java.util.concurrent.CancellationException -> L33
            io.ktor.client.statement.HttpResponse r7 = r7.getResponse()     // Catch: java.util.concurrent.CancellationException -> L33
            io.ktor.client.statement.HttpResponse r2 = r2.getResponse()     // Catch: java.util.concurrent.CancellationException -> L33
            r0.L$0 = r7     // Catch: java.util.concurrent.CancellationException -> L33
            r0.label = r3     // Catch: java.util.concurrent.CancellationException -> L33
            java.lang.Object r0 = r6.cleanup(r2, r0)     // Catch: java.util.concurrent.CancellationException -> L33
            if (r0 != r1) goto L85
            return r1
        L85:
            r0 = r7
        L86:
            return r0
        L87:
            java.lang.Throwable r7 = io.ktor.client.utils.ExceptionUtilsJvmKt.unwrapCancellationException(r7)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.statement.HttpStatement.fetchResponse(jc.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fetchStreamingResponse(@org.jetbrains.annotations.NotNull jc.c<? super io.ktor.client.statement.HttpResponse> r5) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r5 instanceof io.ktor.client.statement.HttpStatement.C40371
            if (r0 == 0) goto L13
            r0 = r5
            io.ktor.client.statement.HttpStatement$fetchStreamingResponse$1 r0 = (io.ktor.client.statement.HttpStatement.C40371) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.client.statement.HttpStatement$fetchStreamingResponse$1 r0 = new io.ktor.client.statement.HttpStatement$fetchStreamingResponse$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.util.concurrent.CancellationException -> L29
            goto L4f
        L29:
            r5 = move-exception
            goto L56
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L33:
            kotlin.ResultKt.throwOnFailure(r5)
            io.ktor.client.request.a r5 = new io.ktor.client.request.a     // Catch: java.util.concurrent.CancellationException -> L29
            r5.<init>()     // Catch: java.util.concurrent.CancellationException -> L29
            io.ktor.client.request.a r2 = r4.f69221a     // Catch: java.util.concurrent.CancellationException -> L29
            io.ktor.client.request.a r5 = r5.takeFromWithExecutionContext(r2)     // Catch: java.util.concurrent.CancellationException -> L29
            io.ktor.client.plugins.DoubleReceivePluginKt.skipSaveBody(r5)     // Catch: java.util.concurrent.CancellationException -> L29
            io.ktor.client.HttpClient r2 = r4.f69222b     // Catch: java.util.concurrent.CancellationException -> L29
            r0.label = r3     // Catch: java.util.concurrent.CancellationException -> L29
            java.lang.Object r5 = r2.execute$ktor_client_core(r5, r0)     // Catch: java.util.concurrent.CancellationException -> L29
            if (r5 != r1) goto L4f
            return r1
        L4f:
            io.ktor.client.call.HttpClientCall r5 = (io.ktor.client.call.HttpClientCall) r5     // Catch: java.util.concurrent.CancellationException -> L29
            io.ktor.client.statement.HttpResponse r5 = r5.getResponse()     // Catch: java.util.concurrent.CancellationException -> L29
            return r5
        L56:
            java.lang.Throwable r5 = io.ktor.client.utils.ExceptionUtilsJvmKt.unwrapCancellationException(r5)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.statement.HttpStatement.fetchStreamingResponse(jc.c):java.lang.Object");
    }

    @NotNull
    public final HttpClient getClient() {
        return this.f69222b;
    }

    @NotNull
    public String toString() {
        return "HttpStatement[" + this.f69221a.getUrl() + ']';
    }

    @Nullable
    public final Object execute(@NotNull jc.c<? super HttpResponse> cVar) {
        return fetchResponse(cVar);
    }

    public final /* synthetic */ <T, R> Object body(p pVar, jc.c<? super R> cVar) throws Throwable {
        try {
            InlineMarker.mark(3);
            InlineMarker.mark(0);
            Object objFetchStreamingResponse = fetchStreamingResponse(null);
            InlineMarker.mark(1);
            HttpResponse httpResponse = (HttpResponse) objFetchStreamingResponse;
            try {
                InlineMarker.mark(3);
                HttpClientCall call = httpResponse.getCall();
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
                try {
                    Intrinsics.reifiedOperationMarker(6, "T");
                } catch (Throwable unused) {
                }
                ua.a aVar = new ua.a(orCreateKotlinClass, null);
                InlineMarker.mark(0);
                Object objBodyNullable = call.bodyNullable(aVar, null);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                InlineMarker.mark(3);
                return pVar.invoke(objBodyNullable, null);
            } finally {
                InlineMarker.finallyStart(1);
                InlineMarker.mark(3);
                InlineMarker.mark(0);
                cleanup(httpResponse, null);
                InlineMarker.mark(1);
                InlineMarker.finallyEnd(1);
            }
        } catch (CancellationException e10) {
            throw ExceptionUtilsJvmKt.unwrapCancellationException(e10);
        }
    }
}
