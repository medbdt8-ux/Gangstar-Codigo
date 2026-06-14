package kotlinx.coroutines.channels;

import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes10.dex */
/* synthetic */ class BufferedChannel$onSend$1 extends FunctionReferenceImpl implements oc.q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final BufferedChannel$onSend$1 f78499e = new BufferedChannel$onSend$1();

    BufferedChannel$onSend$1() {
        super(3, BufferedChannel.class, "registerSelectForSend", "registerSelectForSend(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }

    @Override // oc.q
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((BufferedChannel<?>) obj, (kotlinx.coroutines.selects.i) obj2, obj3);
        return kotlin.m.f77947a;
    }

    public final void invoke(BufferedChannel<?> bufferedChannel, kotlinx.coroutines.selects.i iVar, Object obj) {
        bufferedChannel.s0(iVar, obj);
    }
}
