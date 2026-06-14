package kotlinx.coroutines.channels;

import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.internal.SystemPropsKt__SystemProps_commonKt;
import kotlinx.coroutines.internal.u;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class BufferedChannelKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final h f78501a = new h(-1, null, null, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f78502b = SystemPropsKt__SystemProps_commonKt.systemProp$default("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12, (Object) null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f78503c = SystemPropsKt__SystemProps_commonKt.systemProp$default("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 0, 0, 12, (Object) null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u f78504d = new u("BUFFERED");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final u f78505e = new u("SHOULD_BUFFER");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final u f78506f = new u("S_RESUMING_BY_RCV");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final u f78507g = new u("RESUMING_BY_EB");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final u f78508h = new u("POISONED");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final u f78509i = new u("DONE_RCV");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final u f78510j = new u("INTERRUPTED_SEND");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final u f78511k = new u("INTERRUPTED_RCV");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final u f78512l = new u("CHANNEL_CLOSED");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final u f78513m = new u("SUSPEND");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final u f78514n = new u("SUSPEND_NO_WAITER");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final u f78515o = new u("FAILED");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final u f78516p = new u("NO_RECEIVE_RESULT");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final u f78517q = new u("CLOSE_HANDLER_CLOSED");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final u f78518r = new u("CLOSE_HANDLER_INVOKED");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final u f78519s = new u("NO_CLOSE_CAUSE");

    /* JADX INFO: renamed from: kotlinx.coroutines.channels.BufferedChannelKt$createSegmentFunction$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements oc.p {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final AnonymousClass1 f78520e = new AnonymousClass1();

        AnonymousClass1() {
            super(2, BufferedChannelKt.class, "createSegment", "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", 1);
        }

        @Override // oc.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Number) obj).longValue(), (h) obj2);
        }

        public final h invoke(long j10, h hVar) {
            return BufferedChannelKt.c(j10, hVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long a(long j10, boolean z10) {
        return (z10 ? 4611686018427387904L : 0L) + j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long b(long j10, int i10) {
        return (((long) i10) << 60) + j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h c(long j10, h hVar) {
        return new h(j10, hVar, hVar.getChannel(), 0);
    }

    @NotNull
    public static final <E> KFunction<h> createSegmentFunction() {
        return AnonymousClass1.f78520e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long d(int i10) {
        if (i10 == 0) {
            return 0L;
        }
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        return Long.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e(CancellableContinuation cancellableContinuation, Object obj, oc.q qVar) {
        Object objTryResume = cancellableContinuation.tryResume(obj, null, qVar);
        if (objTryResume == null) {
            return false;
        }
        cancellableContinuation.completeResume(objTryResume);
        return true;
    }

    static /* synthetic */ boolean f(CancellableContinuation cancellableContinuation, Object obj, oc.q qVar, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            qVar = null;
        }
        return e(cancellableContinuation, obj, qVar);
    }

    @NotNull
    public static final u getCHANNEL_CLOSED() {
        return f78512l;
    }
}
