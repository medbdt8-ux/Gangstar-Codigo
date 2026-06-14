package io.ktor.websocket;

import com.vungle.ads.internal.protos.Sdk;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.websocket.WebSocketSession;
import java.util.List;
import kotlin.collections.b0;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class RawWebSocketCommon implements WebSocketSession {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteReadChannel f70173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ByteWriteChannel f70174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f70175c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f70176e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final CompletableJob f70177f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Channel f70178g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Channel f70179h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f70180i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final CoroutineContext f70181j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Job f70182k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Job f70183l;

    /* JADX INFO: Access modifiers changed from: private */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CompletableJob f70184a;

        public a(@Nullable Job job) {
            this.f70184a = JobKt.Job(job);
        }

        @Nullable
        public final Object await(@NotNull jc.c<? super kotlin.m> cVar) {
            Object objJoin = this.f70184a.join(cVar);
            return objJoin == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objJoin : kotlin.m.f77947a;
        }

        public final boolean complete() {
            return this.f70184a.complete();
        }
    }

    /* JADX INFO: renamed from: io.ktor.websocket.RawWebSocketCommon$flush$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.websocket.RawWebSocketCommon", f = "RawWebSocketCommon.kt", i = {0}, l = {Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 134, 139}, m = "flush", n = {"it"}, s = {"L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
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
            return RawWebSocketCommon.this.flush(this);
        }
    }

    public RawWebSocketCommon(@NotNull ByteReadChannel input, @NotNull ByteWriteChannel output, long j10, boolean z10, @NotNull CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        this.f70173a = input;
        this.f70174b = output;
        this.f70175c = j10;
        this.f70176e = z10;
        CompletableJob completableJobJob = JobKt.Job((Job) coroutineContext.get(Job.Q8));
        this.f70177f = completableJobJob;
        this.f70178g = ChannelKt.Channel$default(8, null, null, 6, null);
        this.f70179h = ChannelKt.Channel$default(8, null, null, 6, null);
        this.f70181j = coroutineContext.plus(completableJobJob).plus(new CoroutineName("raw-ws"));
        CoroutineName coroutineName = new CoroutineName("ws-writer");
        CoroutineStart coroutineStart = CoroutineStart.f78397c;
        this.f70182k = BuildersKt.launch(this, coroutineName, coroutineStart, new RawWebSocketCommon$writerJob$1(this, null));
        this.f70183l = BuildersKt.launch(this, new CoroutineName("ws-reader"), coroutineStart, new RawWebSocketCommon$readerJob$1(this, null));
        completableJobJob.complete();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0088 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0097 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int, io.ktor.websocket.RawWebSocketCommon$a] */
    @Override // io.ktor.websocket.WebSocketSession
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object flush(@org.jetbrains.annotations.NotNull jc.c<? super kotlin.m> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof io.ktor.websocket.RawWebSocketCommon.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r9
            io.ktor.websocket.RawWebSocketCommon$flush$1 r0 = (io.ktor.websocket.RawWebSocketCommon.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.websocket.RawWebSocketCommon$flush$1 r0 = new io.ktor.websocket.RawWebSocketCommon$flush$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L4e
            if (r2 == r5) goto L40
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            kotlin.ResultKt.throwOnFailure(r9)
            goto L98
        L30:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L38:
            java.lang.Object r2 = r0.L$0
            io.ktor.websocket.RawWebSocketCommon$a r2 = (io.ktor.websocket.RawWebSocketCommon.a) r2
            kotlin.ResultKt.throwOnFailure(r9)
            goto L8a
        L40:
            java.lang.Object r2 = r0.L$1
            io.ktor.websocket.RawWebSocketCommon$a r2 = (io.ktor.websocket.RawWebSocketCommon.a) r2
            java.lang.Object r5 = r0.L$0
            io.ktor.websocket.RawWebSocketCommon$a r5 = (io.ktor.websocket.RawWebSocketCommon.a) r5
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L4c kotlinx.coroutines.channels.ClosedSendChannelException -> L77
            goto L8b
        L4c:
            r9 = move-exception
            goto L73
        L4e:
            kotlin.ResultKt.throwOnFailure(r9)
            io.ktor.websocket.RawWebSocketCommon$a r2 = new io.ktor.websocket.RawWebSocketCommon$a
            kotlin.coroutines.CoroutineContext r9 = r8.getCoroutineContext()
            kotlinx.coroutines.Job$a r7 = kotlinx.coroutines.Job.Q8
            kotlin.coroutines.CoroutineContext$Element r9 = r9.get(r7)
            kotlinx.coroutines.Job r9 = (kotlinx.coroutines.Job) r9
            r2.<init>(r9)
            kotlinx.coroutines.channels.Channel r9 = r8.f70179h     // Catch: java.lang.Throwable -> L4c kotlinx.coroutines.channels.ClosedSendChannelException -> L71
            r0.L$0 = r2     // Catch: java.lang.Throwable -> L4c kotlinx.coroutines.channels.ClosedSendChannelException -> L71
            r0.L$1 = r2     // Catch: java.lang.Throwable -> L4c kotlinx.coroutines.channels.ClosedSendChannelException -> L71
            r0.label = r5     // Catch: java.lang.Throwable -> L4c kotlinx.coroutines.channels.ClosedSendChannelException -> L71
            java.lang.Object r9 = r9.send(r2, r0)     // Catch: java.lang.Throwable -> L4c kotlinx.coroutines.channels.ClosedSendChannelException -> L71
            if (r9 != r1) goto L8a
            return r1
        L71:
            r5 = r2
            goto L77
        L73:
            r2.complete()
            throw r9
        L77:
            r2.complete()
            kotlinx.coroutines.Job r9 = r8.f70182k
            r0.L$0 = r5
            r0.L$1 = r6
            r0.label = r4
            java.lang.Object r9 = r9.join(r0)
            if (r9 != r1) goto L89
            return r1
        L89:
            r2 = r5
        L8a:
            r5 = r2
        L8b:
            r0.L$0 = r6
            r0.L$1 = r6
            r0.label = r3
            java.lang.Object r9 = r5.await(r0)
            if (r9 != r1) goto L98
            return r1
        L98:
            kotlin.m r9 = kotlin.m.f77947a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.RawWebSocketCommon.flush(jc.c):java.lang.Object");
    }

    @Override // io.ktor.websocket.WebSocketSession, kotlinx.coroutines.s
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.f70181j;
    }

    @Override // io.ktor.websocket.WebSocketSession
    @NotNull
    public List<k> getExtensions() {
        return b0.emptyList();
    }

    @Override // io.ktor.websocket.WebSocketSession
    @NotNull
    public ReceiveChannel getIncoming() {
        return this.f70178g;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public boolean getMasking() {
        return this.f70176e;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public long getMaxFrameSize() {
        return this.f70175c;
    }

    @Override // io.ktor.websocket.WebSocketSession
    @NotNull
    public SendChannel getOutgoing() {
        return this.f70179h;
    }

    @Override // io.ktor.websocket.WebSocketSession
    @Nullable
    public Object send(@NotNull Frame frame, @NotNull jc.c<? super kotlin.m> cVar) {
        return WebSocketSession.DefaultImpls.send(this, frame, cVar);
    }

    @Override // io.ktor.websocket.WebSocketSession
    public void setMasking(boolean z10) {
        this.f70176e = z10;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public void setMaxFrameSize(long j10) {
        this.f70175c = j10;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public void terminate() {
        SendChannel.DefaultImpls.close$default(getOutgoing(), null, 1, null);
        this.f70177f.complete();
    }

    public /* synthetic */ RawWebSocketCommon(ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, long j10, boolean z10, CoroutineContext coroutineContext, int i10, kotlin.jvm.internal.l lVar) {
        this(byteReadChannel, byteWriteChannel, (i10 & 4) != 0 ? 2147483647L : j10, (i10 & 8) != 0 ? false : z10, coroutineContext);
    }
}
