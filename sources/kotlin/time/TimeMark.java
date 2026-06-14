package kotlin.time;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface TimeMark {

    public static final class DefaultImpls {
        public static boolean hasNotPassedNow(@NotNull TimeMark timeMark) {
            return Duration.m8719isNegativeimpl(timeMark.mo8691elapsedNowUwyO8pc());
        }

        public static boolean hasPassedNow(@NotNull TimeMark timeMark) {
            return !Duration.m8719isNegativeimpl(timeMark.mo8691elapsedNowUwyO8pc());
        }

        @NotNull
        /* JADX INFO: renamed from: minus-LRDsOJo, reason: not valid java name */
        public static TimeMark m8772minusLRDsOJo(@NotNull TimeMark timeMark, long j10) {
            return timeMark.mo8694plusLRDsOJo(Duration.m8737unaryMinusUwyO8pc(j10));
        }

        @NotNull
        /* JADX INFO: renamed from: plus-LRDsOJo, reason: not valid java name */
        public static TimeMark m8773plusLRDsOJo(@NotNull TimeMark timeMark, long j10) {
            return new b(timeMark, j10, null);
        }
    }

    /* JADX INFO: renamed from: elapsedNow-UwyO8pc */
    long mo8691elapsedNowUwyO8pc();

    boolean hasNotPassedNow();

    boolean hasPassedNow();

    @NotNull
    /* JADX INFO: renamed from: minus-LRDsOJo */
    TimeMark mo8692minusLRDsOJo(long j10);

    @NotNull
    /* JADX INFO: renamed from: plus-LRDsOJo */
    TimeMark mo8694plusLRDsOJo(long j10);
}
