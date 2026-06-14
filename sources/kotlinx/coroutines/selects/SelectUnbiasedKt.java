package kotlinx.coroutines.selects;

import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class SelectUnbiasedKt {
    @Nullable
    public static final <R> Object selectUnbiased(@NotNull l lVar, @NotNull jc.c<? super R> cVar) {
        k kVar = new k(cVar.getContext());
        lVar.invoke(kVar);
        return kVar.doSelect(cVar);
    }
}
