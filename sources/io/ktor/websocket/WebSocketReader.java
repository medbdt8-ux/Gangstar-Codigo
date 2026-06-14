package io.ktor.websocket;

import io.ktor.util.cio.ByteBufferPoolKt;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.pool.ObjectPool;
import kotlin.coroutines.CoroutineContext;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.s;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class WebSocketReader implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteReadChannel f70215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CoroutineContext f70216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f70217c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private State f70218e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final FrameParser f70219f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final e f70220g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Channel f70221h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Job f70222i;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    private static final class State {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final State f70223a = new State("HEADER", 0);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final State f70224b = new State("BODY", 1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final State f70225c = new State("CLOSED", 2);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ State[] f70226e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ kc.a f70227f;

        static {
            State[] stateArrD = d();
            f70226e = stateArrD;
            f70227f = EnumEntriesKt.enumEntries(stateArrD);
        }

        private State(String str, int i10) {
        }

        private static final /* synthetic */ State[] d() {
            return new State[]{f70223a, f70224b, f70225c};
        }

        @NotNull
        public static kc.a getEntries() {
            return f70227f;
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) f70226e.clone();
        }
    }

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[State.values().length];
            try {
                iArr[State.f70223a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[State.f70224b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[State.f70225c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public WebSocketReader(@NotNull ByteReadChannel byteChannel, @NotNull CoroutineContext coroutineContext, long j10, @NotNull ObjectPool pool) {
        Intrinsics.checkNotNullParameter(byteChannel, "byteChannel");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(pool, "pool");
        this.f70215a = byteChannel;
        this.f70216b = coroutineContext;
        this.f70217c = j10;
        this.f70218e = State.f70223a;
        this.f70219f = new FrameParser();
        this.f70220g = new e();
        this.f70221h = ChannelKt.Channel$default(8, null, null, 6, null);
        this.f70222i = BuildersKt.launch(this, new CoroutineName("ws-reader"), CoroutineStart.f78397c, new WebSocketReader$readerJob$1(pool, this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(jc.c r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof io.ktor.websocket.WebSocketReader$handleFrameIfProduced$1
            if (r0 == 0) goto L13
            r0 = r12
            io.ktor.websocket.WebSocketReader$handleFrameIfProduced$1 r0 = (io.ktor.websocket.WebSocketReader$handleFrameIfProduced$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.websocket.WebSocketReader$handleFrameIfProduced$1 r0 = new io.ktor.websocket.WebSocketReader$handleFrameIfProduced$1
            r0.<init>(r11, r12)
        L18:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r12)
            goto L82
        L29:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L31:
            kotlin.ResultKt.throwOnFailure(r12)
            io.ktor.websocket.e r12 = r11.f70220g
            boolean r12 = r12.getHasRemaining()
            if (r12 != 0) goto L87
            io.ktor.websocket.FrameParser r12 = r11.f70219f
            io.ktor.websocket.FrameType r12 = r12.getFrameType()
            io.ktor.websocket.FrameType r2 = io.ktor.websocket.FrameType.f70166g
            if (r12 != r2) goto L49
            io.ktor.websocket.WebSocketReader$State r12 = io.ktor.websocket.WebSocketReader.State.f70225c
            goto L4b
        L49:
            io.ktor.websocket.WebSocketReader$State r12 = io.ktor.websocket.WebSocketReader.State.f70223a
        L4b:
            r11.f70218e = r12
            io.ktor.websocket.FrameParser r12 = r11.f70219f
            io.ktor.websocket.Frame$c r4 = io.ktor.websocket.Frame.f70134i
            boolean r5 = r12.getFin()
            io.ktor.websocket.FrameType r6 = r12.getFrameType()
            io.ktor.websocket.e r2 = r11.f70220g
            java.lang.Integer r7 = r12.getMaskKey()
            java.nio.ByteBuffer r2 = r2.take(r7)
            byte[] r7 = io.ktor.util.NIOKt.moveToByteArray(r2)
            boolean r8 = r12.getRsv1()
            boolean r9 = r12.getRsv2()
            boolean r10 = r12.getRsv3()
            io.ktor.websocket.Frame r12 = r4.byType(r5, r6, r7, r8, r9, r10)
            kotlinx.coroutines.channels.Channel r2 = r11.f70221h
            r0.label = r3
            java.lang.Object r12 = r2.send(r12, r0)
            if (r12 != r1) goto L82
            return r1
        L82:
            io.ktor.websocket.FrameParser r12 = r11.f70219f
            r12.bodyComplete()
        L87:
            kotlin.m r12 = kotlin.m.f77947a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.WebSocketReader.a(jc.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(java.nio.ByteBuffer r10, jc.c r11) throws io.ktor.websocket.FrameTooBigException {
        /*
            r9 = this;
            boolean r0 = r11 instanceof io.ktor.websocket.WebSocketReader$parseLoop$1
            if (r0 == 0) goto L13
            r0 = r11
            io.ktor.websocket.WebSocketReader$parseLoop$1 r0 = (io.ktor.websocket.WebSocketReader$parseLoop$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.websocket.WebSocketReader$parseLoop$1 r0 = new io.ktor.websocket.WebSocketReader$parseLoop$1
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 == r4) goto L28
            if (r2 != r3) goto L2d
        L28:
            java.lang.Object r10 = r0.L$0
            java.nio.ByteBuffer r10 = (java.nio.ByteBuffer) r10
            goto L35
        L2d:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L35:
            kotlin.ResultKt.throwOnFailure(r11)
        L38:
            boolean r11 = r10.hasRemaining()
            if (r11 == 0) goto Lb8
            io.ktor.websocket.WebSocketReader$State r11 = r9.f70218e
            int[] r2 = io.ktor.websocket.WebSocketReader.a.$EnumSwitchMapping$0
            int r11 = r11.ordinal()
            r11 = r2[r11]
            if (r11 == r4) goto L68
            if (r11 == r3) goto L58
            r10 = 3
            if (r11 != r10) goto L52
            kotlin.m r10 = kotlin.m.f77947a
            return r10
        L52:
            kotlin.NoWhenBranchMatchedException r10 = new kotlin.NoWhenBranchMatchedException
            r10.<init>()
            throw r10
        L58:
            io.ktor.websocket.e r11 = r9.f70220g
            r11.handle(r10)
            r0.L$0 = r10
            r0.label = r3
            java.lang.Object r11 = r9.a(r0)
            if (r11 != r1) goto L38
            return r1
        L68:
            io.ktor.websocket.FrameParser r11 = r9.f70219f
            r11.frame(r10)
            io.ktor.websocket.FrameParser r11 = r9.f70219f
            boolean r11 = r11.getBodyReady()
            if (r11 == 0) goto Lb5
            io.ktor.websocket.WebSocketReader$State r11 = io.ktor.websocket.WebSocketReader.State.f70224b
            r9.f70218e = r11
            io.ktor.websocket.FrameParser r11 = r9.f70219f
            long r5 = r11.getLength()
            r7 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r11 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r11 > 0) goto La9
            io.ktor.websocket.FrameParser r11 = r9.f70219f
            long r5 = r11.getLength()
            long r7 = r9.f70217c
            int r11 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r11 > 0) goto La9
            io.ktor.websocket.e r11 = r9.f70220g
            io.ktor.websocket.FrameParser r2 = r9.f70219f
            long r5 = r2.getLength()
            int r2 = (int) r5
            r11.start(r2, r10)
            r0.L$0 = r10
            r0.label = r4
            java.lang.Object r11 = r9.a(r0)
            if (r11 != r1) goto L38
            return r1
        La9:
            io.ktor.websocket.FrameTooBigException r10 = new io.ktor.websocket.FrameTooBigException
            io.ktor.websocket.FrameParser r11 = r9.f70219f
            long r0 = r11.getLength()
            r10.<init>(r0)
            throw r10
        Lb5:
            kotlin.m r10 = kotlin.m.f77947a
            return r10
        Lb8:
            kotlin.m r10 = kotlin.m.f77947a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.WebSocketReader.b(java.nio.ByteBuffer, jc.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0072 -> B:28:0x0075). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(java.nio.ByteBuffer r6, jc.c r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof io.ktor.websocket.WebSocketReader$readLoop$1
            if (r0 == 0) goto L13
            r0 = r7
            io.ktor.websocket.WebSocketReader$readLoop$1 r0 = (io.ktor.websocket.WebSocketReader$readLoop$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.websocket.WebSocketReader$readLoop$1 r0 = new io.ktor.websocket.WebSocketReader$readLoop$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r6 = r0.L$0
            java.nio.ByteBuffer r6 = (java.nio.ByteBuffer) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L75
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            java.lang.Object r6 = r0.L$0
            java.nio.ByteBuffer r6 = (java.nio.ByteBuffer) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L59
        L40:
            kotlin.ResultKt.throwOnFailure(r7)
            r6.clear()
        L46:
            io.ktor.websocket.WebSocketReader$State r7 = r5.f70218e
            io.ktor.websocket.WebSocketReader$State r2 = io.ktor.websocket.WebSocketReader.State.f70225c
            if (r7 == r2) goto L79
            io.ktor.utils.io.ByteReadChannel r7 = r5.f70215a
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r7 = io.ktor.utils.io.ByteReadChannelOperations_jvmKt.readAvailable(r7, r6, r0)
            if (r7 != r1) goto L59
            return r1
        L59:
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            r2 = -1
            if (r7 != r2) goto L67
            io.ktor.websocket.WebSocketReader$State r6 = io.ktor.websocket.WebSocketReader.State.f70225c
            r5.f70218e = r6
            goto L79
        L67:
            r6.flip()
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r7 = r5.b(r6, r0)
            if (r7 != r1) goto L75
            return r1
        L75:
            r6.compact()
            goto L46
        L79:
            kotlin.m r6 = kotlin.m.f77947a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.WebSocketReader.c(java.nio.ByteBuffer, jc.c):java.lang.Object");
    }

    @Override // kotlinx.coroutines.s
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.f70216b;
    }

    @NotNull
    public final ReceiveChannel getIncoming() {
        return this.f70221h;
    }

    public final long getMaxFrameSize() {
        return this.f70217c;
    }

    public final void setMaxFrameSize(long j10) {
        this.f70217c = j10;
    }

    public /* synthetic */ WebSocketReader(ByteReadChannel byteReadChannel, CoroutineContext coroutineContext, long j10, ObjectPool objectPool, int i10, kotlin.jvm.internal.l lVar) {
        this(byteReadChannel, coroutineContext, j10, (i10 & 8) != 0 ? ByteBufferPoolKt.getKtorDefaultPool() : objectPool);
    }
}
