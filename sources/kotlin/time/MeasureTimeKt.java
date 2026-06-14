package kotlin.time;

import kotlin.jvm.internal.Intrinsics;
import kotlin.time.TimeSource;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class MeasureTimeKt {
    public static final long measureTime(@NotNull oc.a block) {
        Intrinsics.checkNotNullParameter(block, "block");
        long jM8774markNowz9LOYto = TimeSource.Monotonic.f78336a.m8774markNowz9LOYto();
        block.invoke();
        return TimeSource.Monotonic.ValueTimeMark.m8779elapsedNowUwyO8pc(jM8774markNowz9LOYto);
    }

    @NotNull
    public static final <T> TimedValue<T> measureTimedValue(@NotNull oc.a block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return new TimedValue<>(block.invoke(), TimeSource.Monotonic.ValueTimeMark.m8779elapsedNowUwyO8pc(TimeSource.Monotonic.f78336a.m8774markNowz9LOYto()), null);
    }

    public static final long measureTime(@NotNull TimeSource timeSource, @NotNull oc.a block) {
        Intrinsics.checkNotNullParameter(timeSource, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        TimeMark timeMarkMarkNow = timeSource.markNow();
        block.invoke();
        return timeMarkMarkNow.mo8691elapsedNowUwyO8pc();
    }

    @NotNull
    public static final <T> TimedValue<T> measureTimedValue(@NotNull TimeSource timeSource, @NotNull oc.a block) {
        Intrinsics.checkNotNullParameter(timeSource, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        return new TimedValue<>(block.invoke(), timeSource.markNow().mo8691elapsedNowUwyO8pc(), null);
    }

    public static final long measureTime(@NotNull TimeSource.Monotonic monotonic, @NotNull oc.a block) {
        Intrinsics.checkNotNullParameter(monotonic, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        long jM8774markNowz9LOYto = monotonic.m8774markNowz9LOYto();
        block.invoke();
        return TimeSource.Monotonic.ValueTimeMark.m8779elapsedNowUwyO8pc(jM8774markNowz9LOYto);
    }

    @NotNull
    public static final <T> TimedValue<T> measureTimedValue(@NotNull TimeSource.Monotonic monotonic, @NotNull oc.a block) {
        Intrinsics.checkNotNullParameter(monotonic, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        return new TimedValue<>(block.invoke(), TimeSource.Monotonic.ValueTimeMark.m8779elapsedNowUwyO8pc(monotonic.m8774markNowz9LOYto()), null);
    }
}
