package kotlinx.coroutines.selects;

import oc.l;
import oc.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface SelectBuilder {

    public static final class DefaultImpls {
        public static <R, P, Q> void invoke(@NotNull SelectBuilder selectBuilder, @NotNull f fVar, @NotNull p pVar) {
            selectBuilder.invoke(fVar, null, pVar);
        }

        public static <R> void onTimeout(@NotNull SelectBuilder selectBuilder, long j10, @NotNull l lVar) {
            OnTimeoutKt.onTimeout(selectBuilder, j10, lVar);
        }
    }

    void invoke(@NotNull b bVar, @NotNull l lVar);

    <Q> void invoke(@NotNull d dVar, @NotNull p pVar);

    <P, Q> void invoke(@NotNull f fVar, P p10, @NotNull p pVar);

    <P, Q> void invoke(@NotNull f fVar, @NotNull p pVar);

    void onTimeout(long j10, @NotNull l lVar);
}
