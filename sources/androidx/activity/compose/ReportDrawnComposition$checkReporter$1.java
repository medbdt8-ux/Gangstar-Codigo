package androidx.activity.compose;

import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.m;
import oc.l;

/* JADX INFO: loaded from: classes.dex */
/* synthetic */ class ReportDrawnComposition$checkReporter$1 extends FunctionReferenceImpl implements l {
    ReportDrawnComposition$checkReporter$1(Object obj) {
        super(1, obj, ReportDrawnComposition.class, "observeReporter", "observeReporter(Lkotlin/jvm/functions/Function0;)V", 0);
    }

    @Override // oc.l
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((oc.a) obj);
        return m.f77947a;
    }

    public final void invoke(oc.a aVar) {
        ((ReportDrawnComposition) this.receiver).observeReporter(aVar);
    }
}
