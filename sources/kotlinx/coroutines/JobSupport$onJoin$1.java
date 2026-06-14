package kotlinx.coroutines;

import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes10.dex */
/* synthetic */ class JobSupport$onJoin$1 extends FunctionReferenceImpl implements oc.q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final JobSupport$onJoin$1 f78443e = new JobSupport$onJoin$1();

    JobSupport$onJoin$1() {
        super(3, JobSupport.class, "registerSelectForOnJoin", "registerSelectForOnJoin(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }

    @Override // oc.q
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((JobSupport) obj, (kotlinx.coroutines.selects.i) obj2, obj3);
        return kotlin.m.f77947a;
    }

    public final void invoke(JobSupport jobSupport, kotlinx.coroutines.selects.i iVar, Object obj) {
        jobSupport.H(iVar, obj);
    }
}
