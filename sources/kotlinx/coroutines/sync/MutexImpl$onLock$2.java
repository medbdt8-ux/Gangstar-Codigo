package kotlinx.coroutines.sync;

import kotlin.jvm.internal.FunctionReferenceImpl;
import oc.q;

/* JADX INFO: loaded from: classes10.dex */
/* synthetic */ class MutexImpl$onLock$2 extends FunctionReferenceImpl implements q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final MutexImpl$onLock$2 f79112e = new MutexImpl$onLock$2();

    MutexImpl$onLock$2() {
        super(3, MutexImpl.class, "onLockProcessResult", "onLockProcessResult(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
    }

    @Override // oc.q
    public final Object invoke(MutexImpl mutexImpl, Object obj, Object obj2) {
        return mutexImpl.v(obj, obj2);
    }
}
