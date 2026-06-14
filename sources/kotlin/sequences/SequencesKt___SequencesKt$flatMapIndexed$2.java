package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
final /* synthetic */ class SequencesKt___SequencesKt$flatMapIndexed$2 extends FunctionReferenceImpl implements oc.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final SequencesKt___SequencesKt$flatMapIndexed$2 f78088e = new SequencesKt___SequencesKt$flatMapIndexed$2();

    SequencesKt___SequencesKt$flatMapIndexed$2() {
        super(1, f.class, "iterator", "iterator()Ljava/util/Iterator;", 0);
    }

    @Override // oc.l
    public final Iterator<R> invoke(f p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        return p02.iterator();
    }
}
