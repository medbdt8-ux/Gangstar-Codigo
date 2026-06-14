package kotlin.time;

import kotlin.jvm.internal.Intrinsics;
import kotlin.time.TimeMark;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface ComparableTimeMark extends TimeMark, Comparable {

    public static final class DefaultImpls {
        public static int compareTo(@NotNull ComparableTimeMark comparableTimeMark, @NotNull ComparableTimeMark other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Duration.m8697compareToLRDsOJo(comparableTimeMark.mo8693minusUwyO8pc(other), Duration.f78311b.m8763getZEROUwyO8pc());
        }

        public static boolean hasNotPassedNow(@NotNull ComparableTimeMark comparableTimeMark) {
            return TimeMark.DefaultImpls.hasNotPassedNow(comparableTimeMark);
        }

        public static boolean hasPassedNow(@NotNull ComparableTimeMark comparableTimeMark) {
            return TimeMark.DefaultImpls.hasPassedNow(comparableTimeMark);
        }

        @NotNull
        /* JADX INFO: renamed from: minus-LRDsOJo, reason: not valid java name */
        public static ComparableTimeMark m8695minusLRDsOJo(@NotNull ComparableTimeMark comparableTimeMark, long j10) {
            return comparableTimeMark.mo8694plusLRDsOJo(Duration.m8737unaryMinusUwyO8pc(j10));
        }
    }

    int compareTo(@NotNull ComparableTimeMark comparableTimeMark);

    @Override // kotlin.time.TimeMark
    /* JADX INFO: renamed from: elapsedNow-UwyO8pc */
    /* synthetic */ long mo8691elapsedNowUwyO8pc();

    boolean equals(@Nullable Object obj);

    @Override // kotlin.time.TimeMark
    /* synthetic */ boolean hasNotPassedNow();

    @Override // kotlin.time.TimeMark
    /* synthetic */ boolean hasPassedNow();

    int hashCode();

    @Override // kotlin.time.TimeMark
    @NotNull
    /* JADX INFO: renamed from: minus-LRDsOJo */
    ComparableTimeMark mo8692minusLRDsOJo(long j10);

    @Override // kotlin.time.TimeMark
    @NotNull
    /* JADX INFO: renamed from: minus-LRDsOJo */
    /* synthetic */ TimeMark mo8692minusLRDsOJo(long j10);

    /* JADX INFO: renamed from: minus-UwyO8pc */
    long mo8693minusUwyO8pc(@NotNull ComparableTimeMark comparableTimeMark);

    @Override // kotlin.time.TimeMark
    @NotNull
    /* JADX INFO: renamed from: plus-LRDsOJo */
    ComparableTimeMark mo8694plusLRDsOJo(long j10);

    @Override // kotlin.time.TimeMark
    @NotNull
    /* JADX INFO: renamed from: plus-LRDsOJo */
    /* synthetic */ TimeMark mo8694plusLRDsOJo(long j10);
}
