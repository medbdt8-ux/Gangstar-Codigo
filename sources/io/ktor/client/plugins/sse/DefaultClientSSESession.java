package io.ktor.client.plugins.sse;

import com.facebook.internal.security.CertificateUtil;
import io.ktor.client.HttpClient;
import io.ktor.sse.ServerSentEvent;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelKt;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class DefaultClientSSESession implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ByteReadChannel f69005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CoroutineContext f69006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f69007c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f69008e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f69009f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f69010g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f69011h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f69012i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final io.ktor.client.request.a f69013j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final HttpClient f69014k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private kotlinx.coroutines.flow.e f69015l;

    public DefaultClientSSESession(@NotNull d0 content, @NotNull ByteReadChannel input, @NotNull CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        this.f69005a = input;
        this.f69006b = coroutineContext;
        this.f69008e = Duration.m8709getInWholeMillisecondsimpl(content.m8108getReconnectionTimeUwyO8pc());
        this.f69009f = content.getShowCommentEvents();
        this.f69010g = content.getShowRetryEvents();
        int maxReconnectionAttempts = content.getMaxReconnectionAttempts();
        this.f69011h = maxReconnectionAttempts;
        this.f69012i = maxReconnectionAttempts > 0;
        io.ktor.client.request.a initialRequest = content.getInitialRequest();
        this.f69013j = initialRequest;
        this.f69014k = (HttpClient) initialRequest.getAttributes().get(SSEKt.getSSEClientForReconnectionAttr());
        this.f69015l = FlowKt.onCompletion(FlowKt.m8840catch(FlowKt.flow(new DefaultClientSSESession$_incoming$1(this, null)), new DefaultClientSSESession$_incoming$2(this, null)), new DefaultClientSSESession$_incoming$3(this, null));
        JobKt.getJob(getCoroutineContext()).invokeOnCompletion(new oc.l() { // from class: io.ktor.client.plugins.sse.b0
            @Override // oc.l
            public final Object invoke(Object obj) {
                return DefaultClientSSESession.b(this.f69038a, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m b(DefaultClientSSESession defaultClientSSESession, Throwable th) {
        defaultClientSSESession.d();
        return kotlin.m.f77947a;
    }

    private final void c(StringBuilder sb2, String str) {
        sb2.append(kotlin.text.j.removePrefix(kotlin.text.j.removePrefix(str, (CharSequence) CertificateUtil.DELIMITER), (CharSequence) " "));
        sb2.append("\r\n");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        JobKt__JobKt.cancel$default(getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        ByteReadChannelKt.cancel(this.f69005a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object e(jc.c cVar) {
        Object objWithContext = kotlinx.coroutines.BuildersKt.withContext(getCoroutineContext(), new DefaultClientSSESession$doReconnection$2(this, null), cVar);
        return objWithContext == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWithContext : kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final io.ktor.client.request.a f() {
        io.ktor.client.request.a aVarTakeFrom = new io.ktor.client.request.a().takeFrom(this.f69013j);
        aVarTakeFrom.getAttributes().remove(BuildersKt.getSseRequestAttr());
        aVarTakeFrom.getAttributes().put(SSEKt.getSSEReconnectionRequestAttr(), Boolean.TRUE);
        String str = this.f69007c;
        if (str != null) {
            aVarTakeFrom.getHeaders().append("Last-Event-ID", str);
        }
        return aVarTakeFrom;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean g(ServerSentEvent serverSentEvent) {
        return serverSentEvent.getData() == null && serverSentEvent.getEvent() == null && serverSentEvent.getId() == null && serverSentEvent.getRetry() == null && serverSentEvent.getComments() != null;
    }

    private final boolean h(ServerSentEvent serverSentEvent) {
        return serverSentEvent.getData() == null && serverSentEvent.getId() == null && serverSentEvent.getEvent() == null && serverSentEvent.getRetry() == null && serverSentEvent.getComments() == null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean i(ServerSentEvent serverSentEvent) {
        return serverSentEvent.getData() == null && serverSentEvent.getEvent() == null && serverSentEvent.getId() == null && serverSentEvent.getComments() == null && serverSentEvent.getRetry() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01ff A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x020a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x020b  */
    /* JADX WARN: Type inference failed for: r2v14, types: [T, java.lang.Long] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00e9 -> B:30:0x00ec). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:86:0x0200 -> B:87:0x0206). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(io.ktor.utils.io.ByteReadChannel r25, jc.c r26) {
        /*
            Method dump skipped, instruction units count: 530
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.sse.DefaultClientSSESession.j(io.ktor.utils.io.ByteReadChannel, jc.c):java.lang.Object");
    }

    private final String k(StringBuilder sb2) {
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return kotlin.text.j.removeSuffix(string, (CharSequence) "\r\n");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(io.ktor.utils.io.ByteReadChannel r5, jc.c r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof io.ktor.client.plugins.sse.DefaultClientSSESession$tryParseEvent$1
            if (r0 == 0) goto L13
            r0 = r6
            io.ktor.client.plugins.sse.DefaultClientSSESession$tryParseEvent$1 r0 = (io.ktor.client.plugins.sse.DefaultClientSSESession$tryParseEvent$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.client.plugins.sse.DefaultClientSSESession$tryParseEvent$1 r0 = new io.ktor.client.plugins.sse.DefaultClientSSESession$tryParseEvent$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: io.ktor.utils.io.ClosedByteChannelException -> L40
            goto L3d
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.label = r3     // Catch: io.ktor.utils.io.ClosedByteChannelException -> L40
            java.lang.Object r6 = r4.j(r5, r0)     // Catch: io.ktor.utils.io.ClosedByteChannelException -> L40
            if (r6 != r1) goto L3d
            return r1
        L3d:
            io.ktor.sse.ServerSentEvent r6 = (io.ktor.sse.ServerSentEvent) r6     // Catch: io.ktor.utils.io.ClosedByteChannelException -> L40
            goto L41
        L40:
            r6 = 0
        L41:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.sse.DefaultClientSSESession.l(io.ktor.utils.io.ByteReadChannel, jc.c):java.lang.Object");
    }

    @Override // io.ktor.client.plugins.sse.g0, kotlinx.coroutines.s
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.f69006b;
    }

    @Override // io.ktor.client.plugins.sse.g0
    @NotNull
    public kotlinx.coroutines.flow.e getIncoming() {
        return this.f69015l;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DefaultClientSSESession(@NotNull d0 content, @NotNull ByteReadChannel input) {
        this(content, input, content.getCallContext().plus(JobKt__JobKt.Job$default((Job) null, 1, (Object) null)).plus(new CoroutineName("DefaultClientSSESession")));
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(input, "input");
    }
}
