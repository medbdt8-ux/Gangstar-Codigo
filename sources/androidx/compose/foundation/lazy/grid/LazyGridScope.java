package androidx.compose.foundation.lazy.grid;

import oc.l;
import oc.p;
import oc.q;
import oc.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@LazyGridScopeMarker
public interface LazyGridScope {
    static /* synthetic */ void item$default(LazyGridScope lazyGridScope, Object obj, l lVar, Object obj2, q qVar, int i10, Object obj3) {
        if (obj3 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: item");
        }
        if ((i10 & 1) != 0) {
            obj = null;
        }
        if ((i10 & 2) != 0) {
            lVar = null;
        }
        if ((i10 & 4) != 0) {
            obj2 = null;
        }
        lazyGridScope.item(obj, lVar, obj2, qVar);
    }

    static /* synthetic */ void items$default(LazyGridScope lazyGridScope, int i10, l lVar, p pVar, l lVar2, r rVar, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: items");
        }
        l lVar3 = (i11 & 2) != 0 ? null : lVar;
        p pVar2 = (i11 & 4) != 0 ? null : pVar;
        if ((i11 & 8) != 0) {
            lVar2 = new l() { // from class: androidx.compose.foundation.lazy.grid.LazyGridScope.items.1
                @Nullable
                public final Void invoke(int i12) {
                    return null;
                }

                @Override // oc.l
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    return invoke(((Number) obj2).intValue());
                }
            };
        }
        lazyGridScope.items(i10, lVar3, pVar2, lVar2, rVar);
    }

    void item(@Nullable Object obj, @Nullable l lVar, @Nullable Object obj2, @NotNull q qVar);

    void items(int i10, @Nullable l lVar, @Nullable p pVar, @NotNull l lVar2, @NotNull r rVar);
}
