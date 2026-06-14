package kotlinx.coroutines.channels;

import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes10.dex */
/* synthetic */ class LazyActorCoroutine$onSend$1 extends FunctionReferenceImpl implements oc.q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final LazyActorCoroutine$onSend$1 f78528e = new LazyActorCoroutine$onSend$1();

    LazyActorCoroutine$onSend$1() {
        super(3, LazyActorCoroutine.class, "onSendRegFunction", "onSendRegFunction(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }

    @Override // oc.q
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        invoke((LazyActorCoroutine<?>) obj, (kotlinx.coroutines.selects.i) obj2, obj3);
        return kotlin.m.f77947a;
    }

    public final void invoke(LazyActorCoroutine<?> lazyActorCoroutine, kotlinx.coroutines.selects.i iVar, Object obj) throws Throwable {
        lazyActorCoroutine.T(iVar, obj);
    }
}
