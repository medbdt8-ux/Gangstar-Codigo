package androidx.compose.foundation.lazy.grid;

import kotlin.jvm.internal.FunctionReferenceImpl;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
/* synthetic */ class LazySemanticsKt$lazyGridSemantics$1$indexForKeyMapping$1$key$1 extends FunctionReferenceImpl implements l {
    LazySemanticsKt$lazyGridSemantics$1$indexForKeyMapping$1$key$1(Object obj) {
        super(1, obj, LazyGridItemProvider.class, "getKey", "getKey(I)Ljava/lang/Object;", 0);
    }

    @NotNull
    public final Object invoke(int i10) {
        return ((LazyGridItemProvider) this.receiver).getKey(i10);
    }

    @Override // oc.l
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).intValue());
    }
}
