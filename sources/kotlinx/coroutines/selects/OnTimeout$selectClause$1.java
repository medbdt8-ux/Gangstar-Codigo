package kotlinx.coroutines.selects;

import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.m;
import oc.q;

/* JADX INFO: loaded from: classes10.dex */
/* synthetic */ class OnTimeout$selectClause$1 extends FunctionReferenceImpl implements q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final OnTimeout$selectClause$1 f79055e = new OnTimeout$selectClause$1();

    OnTimeout$selectClause$1() {
        super(3, OnTimeout.class, "register", "register(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }

    @Override // oc.q
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((OnTimeout) obj, (i) obj2, obj3);
        return m.f77947a;
    }

    public final void invoke(OnTimeout onTimeout, i iVar, Object obj) {
        onTimeout.b(iVar, obj);
    }
}
