package kotlinx.coroutines.sync;

import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.m;
import kotlinx.coroutines.selects.i;
import oc.q;

/* JADX INFO: loaded from: classes10.dex */
/* synthetic */ class MutexImpl$onLock$1 extends FunctionReferenceImpl implements q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final MutexImpl$onLock$1 f79111e = new MutexImpl$onLock$1();

    MutexImpl$onLock$1() {
        super(3, MutexImpl.class, "onLockRegFunction", "onLockRegFunction(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }

    @Override // oc.q
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((MutexImpl) obj, (i) obj2, obj3);
        return m.f77947a;
    }

    public final void invoke(MutexImpl mutexImpl, i iVar, Object obj) {
        mutexImpl.w(iVar, obj);
    }
}
