package kotlinx.coroutines.selects;

import oc.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface h {
    @NotNull
    Object getClauseObject();

    @Nullable
    q getOnCancellationConstructor();

    @NotNull
    q getProcessResFunc();

    @NotNull
    q getRegFunc();
}
