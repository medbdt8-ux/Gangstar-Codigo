package kotlin.time;

import kotlin.time.TimeSource;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class l implements TimeSource.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f78347a = new l();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f78348b = System.nanoTime();

    private l() {
    }

    private final long a() {
        return System.nanoTime() - f78348b;
    }

    /* JADX INFO: renamed from: adjustReading-6QKq23U, reason: not valid java name */
    public final long m8798adjustReading6QKq23U(long j10, long j11) {
        return TimeSource.Monotonic.ValueTimeMark.m8778constructorimpl(LongSaturatedMathKt.m8771saturatingAddNuflL3o(j10, DurationUnit.f78318a, j11));
    }

    /* JADX INFO: renamed from: differenceBetween-fRLX17w, reason: not valid java name */
    public final long m8799differenceBetweenfRLX17w(long j10, long j11) {
        return LongSaturatedMathKt.saturatingOriginsDiff(j10, j11, DurationUnit.f78318a);
    }

    /* JADX INFO: renamed from: elapsedFrom-6eNON_k, reason: not valid java name */
    public final long m8800elapsedFrom6eNON_k(long j10) {
        return LongSaturatedMathKt.saturatingDiff(a(), j10, DurationUnit.f78318a);
    }

    @Override // kotlin.time.TimeSource.a, kotlin.time.TimeSource
    public /* bridge */ /* synthetic */ ComparableTimeMark markNow() {
        return TimeSource.Monotonic.ValueTimeMark.m8775boximpl(m8801markNowz9LOYto());
    }

    /* JADX INFO: renamed from: markNow-z9LOYto, reason: not valid java name */
    public long m8801markNowz9LOYto() {
        return TimeSource.Monotonic.ValueTimeMark.m8778constructorimpl(a());
    }

    @NotNull
    public String toString() {
        return "TimeSource(System.nanoTime())";
    }

    @Override // kotlin.time.TimeSource.a, kotlin.time.TimeSource
    public /* bridge */ /* synthetic */ TimeMark markNow() {
        return TimeSource.Monotonic.ValueTimeMark.m8775boximpl(m8801markNowz9LOYto());
    }
}
