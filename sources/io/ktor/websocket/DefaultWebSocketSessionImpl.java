package io.ktor.websocket;

import com.ironsource.C3411b4;
import io.ktor.util.logging.LoggerJvmKt;
import io.ktor.websocket.CloseReason;
import io.ktor.websocket.DefaultWebSocketSession;
import io.ktor.websocket.Frame;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.ResultKt;
import kotlin.collections.b0;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class DefaultWebSocketSessionImpl implements DefaultWebSocketSession, WebSocketSession {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WebSocketSession f70120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CompletableDeferred f70121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Channel f70122c;

    @NotNull
    private volatile /* synthetic */ int closed;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Channel f70123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final CompletableJob f70124f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f70125g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final CoroutineContext f70126h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f70127i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f70128j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Deferred f70129k;

    @NotNull
    volatile /* synthetic */ Object pinger;

    @NotNull
    private volatile /* synthetic */ int started;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f70115l = new a(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Frame.e f70119p = new Frame.e(new byte[0], io.ktor.websocket.a.f70236a);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final /* synthetic */ AtomicReferenceFieldUpdater f70116m = AtomicReferenceFieldUpdater.newUpdater(DefaultWebSocketSessionImpl.class, Object.class, "pinger");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f70117n = AtomicIntegerFieldUpdater.newUpdater(DefaultWebSocketSessionImpl.class, "closed");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f70118o = AtomicIntegerFieldUpdater.newUpdater(DefaultWebSocketSessionImpl.class, C3411b4.i.f36649d0);

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: io.ktor.websocket.DefaultWebSocketSessionImpl$start$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.websocket.DefaultWebSocketSessionImpl$start$2", f = "DefaultWebSocketSession.kt", i = {}, l = {165, 166}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements oc.p {
        final /* synthetic */ Job $incomingJob;
        final /* synthetic */ Job $outgoingJob;
        int label;
        final /* synthetic */ DefaultWebSocketSessionImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Job job, Job job2, DefaultWebSocketSessionImpl defaultWebSocketSessionImpl, jc.c cVar) {
            super(2, cVar);
            this.$incomingJob = job;
            this.$outgoingJob = job2;
            this.this$0 = defaultWebSocketSessionImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return new AnonymousClass2(this.$incomingJob, this.$outgoingJob, this.this$0, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Job job = this.$incomingJob;
                this.label = 1;
                if (job.join(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    Job.DefaultImpls.cancel$default((Job) this.this$0.f70124f, (CancellationException) null, 1, (Object) null);
                    return kotlin.m.f77947a;
                }
                ResultKt.throwOnFailure(obj);
            }
            Job job2 = this.$outgoingJob;
            this.label = 2;
            if (job2.join(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            Job.DefaultImpls.cancel$default((Job) this.this$0.f70124f, (CancellationException) null, 1, (Object) null);
            return kotlin.m.f77947a;
        }

        @Override // oc.p
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((AnonymousClass2) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    public DefaultWebSocketSessionImpl(@NotNull WebSocketSession raw, long j10, long j11) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        this.f70120a = raw;
        this.pinger = null;
        CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        this.f70121b = completableDeferredCompletableDeferred$default;
        this.f70122c = ChannelKt.Channel$default(8, null, null, 6, null);
        this.f70123e = ChannelKt.Channel$default(UtilsKt.getOUTGOING_CHANNEL_CAPACITY(), null, null, 6, null);
        this.closed = 0;
        CompletableJob completableJobJob = JobKt.Job((Job) raw.getCoroutineContext().get(Job.Q8));
        this.f70124f = completableJobJob;
        this.f70125g = new ArrayList();
        this.started = 0;
        this.f70126h = raw.getCoroutineContext().plus(completableJobJob).plus(new CoroutineName("ws-default"));
        this.f70127i = j10;
        this.f70128j = j11;
        this.f70129k = completableDeferredCompletableDeferred$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(kotlinx.io.Sink r9, io.ktor.websocket.Frame r10, jc.c r11) throws io.ktor.websocket.FrameTooBigException {
        /*
            r8 = this;
            boolean r0 = r11 instanceof io.ktor.websocket.DefaultWebSocketSessionImpl$checkMaxFrameSize$1
            if (r0 == 0) goto L13
            r0 = r11
            io.ktor.websocket.DefaultWebSocketSessionImpl$checkMaxFrameSize$1 r0 = (io.ktor.websocket.DefaultWebSocketSessionImpl$checkMaxFrameSize$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.websocket.DefaultWebSocketSessionImpl$checkMaxFrameSize$1 r0 = new io.ktor.websocket.DefaultWebSocketSessionImpl$checkMaxFrameSize$1
            r0.<init>(r8, r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L2d:
            int r9 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r11)
            goto L82
        L33:
            kotlin.ResultKt.throwOnFailure(r11)
            byte[] r10 = r10.getData()
            int r10 = r10.length
            if (r9 == 0) goto L42
            int r11 = io.ktor.utils.io.core.BytePacketBuilderKt.getSize(r9)
            goto L43
        L42:
            r11 = 0
        L43:
            int r10 = r10 + r11
            long r4 = (long) r10
            long r6 = r8.getMaxFrameSize()
            int r11 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r11 <= 0) goto L89
            if (r9 == 0) goto L52
            r9.close()
        L52:
            io.ktor.websocket.CloseReason r9 = new io.ktor.websocket.CloseReason
            io.ktor.websocket.CloseReason$Codes r11 = io.ktor.websocket.CloseReason.Codes.f70108l
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "Frame is too big: "
            r2.append(r4)
            r2.append(r10)
            java.lang.String r4 = ". Max size is "
            r2.append(r4)
            long r4 = r8.getMaxFrameSize()
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            r9.<init>(r11, r2)
            r0.I$0 = r10
            r0.label = r3
            java.lang.Object r9 = io.ktor.websocket.WebSocketSessionKt.close(r8, r9, r0)
            if (r9 != r1) goto L81
            return r1
        L81:
            r9 = r10
        L82:
            io.ktor.websocket.FrameTooBigException r10 = new io.ktor.websocket.FrameTooBigException
            long r0 = (long) r9
            r10.<init>(r0)
            throw r10
        L89:
            kotlin.m r9 = kotlin.m.f77947a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.DefaultWebSocketSessionImpl.a(kotlinx.io.Sink, io.ktor.websocket.Frame, jc.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00cd -> B:19:0x0053). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(jc.c r14) {
        /*
            Method dump skipped, instruction units count: 211
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.DefaultWebSocketSessionImpl.b(jc.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Frame c(Frame frame) {
        Iterator<T> it = getExtensions().iterator();
        while (it.hasNext()) {
            frame = ((k) it.next()).processIncomingFrame(frame);
        }
        return frame;
    }

    private final Frame d(Frame frame) {
        Iterator<T> it = getExtensions().iterator();
        while (it.hasNext()) {
            frame = ((k) it.next()).processOutgoingFrame(frame);
        }
        return frame;
    }

    private final Job e(SendChannel sendChannel) {
        return BuildersKt__Builders_commonKt.launch$default(this, DefaultWebSocketSessionKt.f70131b.plus(Dispatchers.getUnconfined()), null, new DefaultWebSocketSessionImpl$runIncomingProcessor$1(this, sendChannel, null), 2, null);
    }

    private final void f() {
        long pingIntervalMillis = getPingIntervalMillis();
        SendChannel sendChannelPinger = (this.closed == 0 && pingIntervalMillis > 0) ? PingPongKt.pinger(this, this.f70120a.getOutgoing(), pingIntervalMillis, getTimeoutMillis(), new DefaultWebSocketSessionImpl$runOrCancelPinger$newPinger$1(this, null)) : null;
        SendChannel sendChannel = (SendChannel) f70116m.getAndSet(this, sendChannelPinger);
        if (sendChannel != null) {
            SendChannel.DefaultImpls.close$default(sendChannel, null, 1, null);
        }
        if (sendChannelPinger != null) {
            ChannelResult.m8834isSuccessimpl(sendChannelPinger.mo8115trySendJP2dKIU(f70119p));
        }
        if (this.closed == 0 || sendChannelPinger == null) {
            return;
        }
        f();
    }

    private final Job g() {
        return BuildersKt.launch(this, DefaultWebSocketSessionKt.f70132c.plus(Dispatchers.getUnconfined()), CoroutineStart.f78398e, new DefaultWebSocketSessionImpl$runOutgoingProcessor$1(this, null));
    }

    public static /* synthetic */ Object goingAway$default(DefaultWebSocketSessionImpl defaultWebSocketSessionImpl, String str, jc.c cVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "Server is going down";
        }
        return defaultWebSocketSessionImpl.goingAway(str, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(io.ktor.websocket.CloseReason r6, java.lang.Throwable r7, jc.c r8) {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.DefaultWebSocketSessionImpl.h(io.ktor.websocket.CloseReason, java.lang.Throwable, jc.c):java.lang.Object");
    }

    static /* synthetic */ Object i(DefaultWebSocketSessionImpl defaultWebSocketSessionImpl, CloseReason closeReason, Throwable th, jc.c cVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            th = null;
        }
        return defaultWebSocketSessionImpl.h(closeReason, th, cVar);
    }

    private final boolean j() {
        return f70117n.compareAndSet(this, 0, 1);
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession, io.ktor.websocket.WebSocketSession
    @Nullable
    public Object flush(@NotNull jc.c<? super kotlin.m> cVar) {
        Object objFlush = this.f70120a.flush(cVar);
        return objFlush == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objFlush : kotlin.m.f77947a;
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    @NotNull
    public Deferred getCloseReason() {
        return this.f70129k;
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession, io.ktor.websocket.WebSocketSession, kotlinx.coroutines.s
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.f70126h;
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession, io.ktor.websocket.WebSocketSession
    @NotNull
    public List<k> getExtensions() {
        return this.f70125g;
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession, io.ktor.websocket.WebSocketSession
    @NotNull
    public ReceiveChannel getIncoming() {
        return this.f70122c;
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession, io.ktor.websocket.WebSocketSession
    public boolean getMasking() {
        return this.f70120a.getMasking();
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession, io.ktor.websocket.WebSocketSession
    public long getMaxFrameSize() {
        return this.f70120a.getMaxFrameSize();
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession, io.ktor.websocket.WebSocketSession
    @NotNull
    public SendChannel getOutgoing() {
        return this.f70123e;
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public long getPingIntervalMillis() {
        return this.f70127i;
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public long getTimeoutMillis() {
        return this.f70128j;
    }

    @Nullable
    public final Object goingAway(@NotNull String str, @NotNull jc.c<? super kotlin.m> cVar) {
        Object objI = i(this, new CloseReason(CloseReason.Codes.f70102f, str), null, cVar, 2, null);
        return objI == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objI : kotlin.m.f77947a;
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession, io.ktor.websocket.WebSocketSession
    @Nullable
    public Object send(@NotNull Frame frame, @NotNull jc.c<? super kotlin.m> cVar) {
        return DefaultWebSocketSession.DefaultImpls.send(this, frame, cVar);
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession, io.ktor.websocket.WebSocketSession
    public void setMasking(boolean z10) {
        this.f70120a.setMasking(z10);
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession, io.ktor.websocket.WebSocketSession
    public void setMaxFrameSize(long j10) {
        this.f70120a.setMaxFrameSize(j10);
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public void setPingIntervalMillis(long j10) {
        this.f70127i = j10;
        f();
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public void setTimeoutMillis(long j10) {
        this.f70128j = j10;
        f();
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public void start(@NotNull List<? extends k> negotiatedExtensions) {
        Intrinsics.checkNotNullParameter(negotiatedExtensions, "negotiatedExtensions");
        if (!f70118o.compareAndSet(this, 0, 1)) {
            throw new IllegalStateException(("WebSocket session " + this + " is already started.").toString());
        }
        vd.c logger = DefaultWebSocketSessionKt.getLOGGER();
        if (LoggerJvmKt.isTraceEnabled(logger)) {
            logger.trace("Starting default WebSocketSession(" + this + ") with negotiated extensions: " + b0.joinToString$default(negotiatedExtensions, null, null, null, 0, null, null, 63, null));
        }
        this.f70125g.addAll(negotiatedExtensions);
        f();
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass2(e(PingPongKt.ponger(this, getOutgoing())), g(), this, null), 3, null);
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession, io.ktor.websocket.WebSocketSession
    public void terminate() {
        Job.DefaultImpls.cancel$default((Job) this.f70124f, (CancellationException) null, 1, (Object) null);
        CoroutineScopeKt.cancel$default(this.f70120a, null, 1, null);
    }
}
