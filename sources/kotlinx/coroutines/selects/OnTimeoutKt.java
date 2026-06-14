package kotlinx.coroutines.selects;

import kotlinx.coroutines.DelayKt;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class OnTimeoutKt {
    public static final <R> void onTimeout(@NotNull SelectBuilder selectBuilder, long j10, @NotNull l lVar) {
        selectBuilder.invoke(new OnTimeout(j10).getSelectClause(), lVar);
    }

    /* JADX INFO: renamed from: onTimeout-8Mi8wO0, reason: not valid java name */
    public static final <R> void m8876onTimeout8Mi8wO0(@NotNull SelectBuilder selectBuilder, long j10, @NotNull l lVar) {
        onTimeout(selectBuilder, DelayKt.m8806toDelayMillisLRDsOJo(j10), lVar);
    }
}
