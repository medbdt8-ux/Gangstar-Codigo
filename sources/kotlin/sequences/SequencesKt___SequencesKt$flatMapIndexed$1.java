package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
final /* synthetic */ class SequencesKt___SequencesKt$flatMapIndexed$1 extends FunctionReferenceImpl implements oc.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final SequencesKt___SequencesKt$flatMapIndexed$1 f78087e = new SequencesKt___SequencesKt$flatMapIndexed$1();

    SequencesKt___SequencesKt$flatMapIndexed$1() {
        super(1, Iterable.class, "iterator", "iterator()Ljava/util/Iterator;", 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // oc.l
    public final Iterator<R> invoke(Iterable<? extends R> p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        return p02.iterator();
    }
}
