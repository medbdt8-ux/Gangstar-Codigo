package kotlinx.coroutines.flow.internal;

import kotlin.jvm.internal.FunctionReferenceImpl;
import oc.q;

/* JADX INFO: loaded from: classes10.dex */
/* synthetic */ class SafeCollectorKt$emitFun$1 extends FunctionReferenceImpl implements q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final SafeCollectorKt$emitFun$1 f78871e = new SafeCollectorKt$emitFun$1();

    SafeCollectorKt$emitFun$1() {
        super(3, kotlinx.coroutines.flow.f.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // oc.q
    public final Object invoke(kotlinx.coroutines.flow.f fVar, Object obj, jc.c<? super kotlin.m> cVar) {
        return fVar.emit(obj, cVar);
    }
}
