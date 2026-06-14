package kotlinx.coroutines.time;

import j$.time.Duration;
import j$.time.temporal.ChronoUnit;
import jc.c;
import kotlin.coroutines.intrinsics.a;
import kotlin.m;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.e;
import kotlinx.coroutines.selects.OnTimeoutKt;
import kotlinx.coroutines.selects.SelectBuilder;
import oc.l;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class TimeKt {
    private static final long a(Duration duration) {
        if (duration.compareTo(Duration.ZERO) <= 0) {
            return 0L;
        }
        if (duration.compareTo(ChronoUnit.MILLIS.getDuration()) <= 0) {
            return 1L;
        }
        if (duration.getSeconds() < 9223372036854775L || (duration.getSeconds() == 9223372036854775L && duration.getNano() < 807000000)) {
            return duration.toMillis();
        }
        return Long.MAX_VALUE;
    }

    @NotNull
    public static final <T> e debounce(@NotNull e eVar, @NotNull Duration duration) {
        return FlowKt.debounce(eVar, a(duration));
    }

    @Nullable
    public static final Object delay(@NotNull Duration duration, @NotNull c<? super m> cVar) {
        Object objDelay = DelayKt.delay(a(duration), cVar);
        return objDelay == a.getCOROUTINE_SUSPENDED() ? objDelay : m.f77947a;
    }

    public static final <R> void onTimeout(@NotNull SelectBuilder selectBuilder, @NotNull Duration duration, @NotNull l lVar) {
        OnTimeoutKt.onTimeout(selectBuilder, a(duration), lVar);
    }

    @NotNull
    public static final <T> e sample(@NotNull e eVar, @NotNull Duration duration) {
        return FlowKt.sample(eVar, a(duration));
    }

    @Nullable
    public static final <T> Object withTimeout(@NotNull Duration duration, @NotNull p pVar, @NotNull c<? super T> cVar) {
        return TimeoutKt.withTimeout(a(duration), pVar, cVar);
    }

    @Nullable
    public static final <T> Object withTimeoutOrNull(@NotNull Duration duration, @NotNull p pVar, @NotNull c<? super T> cVar) {
        return TimeoutKt.withTimeoutOrNull(a(duration), pVar, cVar);
    }
}
