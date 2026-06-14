package kotlin.time;

import kotlin.jvm.internal.Intrinsics;
import kotlin.time.ComparableTimeMark;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface TimeSource {

    public static final class Monotonic implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Monotonic f78336a = new Monotonic();

        public static final class ValueTimeMark implements ComparableTimeMark {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final long f78337a;

            private /* synthetic */ ValueTimeMark(long j10) {
                this.f78337a = j10;
            }

            /* JADX INFO: renamed from: box-impl, reason: not valid java name */
            public static final /* synthetic */ ValueTimeMark m8775boximpl(long j10) {
                return new ValueTimeMark(j10);
            }

            /* JADX INFO: renamed from: compareTo-6eNON_k, reason: not valid java name */
            public static final int m8776compareTo6eNON_k(long j10, long j11) {
                return Duration.m8697compareToLRDsOJo(m8785minus6eNON_k(j10, j11), Duration.f78311b.m8763getZEROUwyO8pc());
            }

            /* JADX INFO: renamed from: compareTo-impl, reason: not valid java name */
            public static int m8777compareToimpl(long j10, @NotNull ComparableTimeMark other) {
                Intrinsics.checkNotNullParameter(other, "other");
                return m8775boximpl(j10).compareTo(other);
            }

            /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
            public static long m8778constructorimpl(long j10) {
                return j10;
            }

            /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
            public static boolean m8780equalsimpl(long j10, Object obj) {
                return (obj instanceof ValueTimeMark) && j10 == ((ValueTimeMark) obj).m8792unboximpl();
            }

            /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
            public static final boolean m8781equalsimpl0(long j10, long j11) {
                return j10 == j11;
            }

            /* JADX INFO: renamed from: hasNotPassedNow-impl, reason: not valid java name */
            public static boolean m8782hasNotPassedNowimpl(long j10) {
                return Duration.m8719isNegativeimpl(m8779elapsedNowUwyO8pc(j10));
            }

            /* JADX INFO: renamed from: hasPassedNow-impl, reason: not valid java name */
            public static boolean m8783hasPassedNowimpl(long j10) {
                return !Duration.m8719isNegativeimpl(m8779elapsedNowUwyO8pc(j10));
            }

            /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
            public static int m8784hashCodeimpl(long j10) {
                return Long.hashCode(j10);
            }

            /* JADX INFO: renamed from: minus-6eNON_k, reason: not valid java name */
            public static final long m8785minus6eNON_k(long j10, long j11) {
                return l.f78347a.m8799differenceBetweenfRLX17w(j10, j11);
            }

            /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
            public static String m8789toStringimpl(long j10) {
                return "ValueTimeMark(reading=" + j10 + ')';
            }

            @Override // kotlin.time.ComparableTimeMark, kotlin.time.TimeMark
            /* JADX INFO: renamed from: elapsedNow-UwyO8pc */
            public long mo8691elapsedNowUwyO8pc() {
                return m8779elapsedNowUwyO8pc(this.f78337a);
            }

            @Override // kotlin.time.ComparableTimeMark
            public boolean equals(Object obj) {
                return m8780equalsimpl(this.f78337a, obj);
            }

            @Override // kotlin.time.ComparableTimeMark, kotlin.time.TimeMark
            public boolean hasNotPassedNow() {
                return m8782hasNotPassedNowimpl(this.f78337a);
            }

            @Override // kotlin.time.ComparableTimeMark, kotlin.time.TimeMark
            public boolean hasPassedNow() {
                return m8783hasPassedNowimpl(this.f78337a);
            }

            @Override // kotlin.time.ComparableTimeMark
            public int hashCode() {
                return m8784hashCodeimpl(this.f78337a);
            }

            @Override // kotlin.time.ComparableTimeMark, kotlin.time.TimeMark
            /* JADX INFO: renamed from: minus-LRDsOJo */
            public /* bridge */ /* synthetic */ ComparableTimeMark mo8692minusLRDsOJo(long j10) {
                return m8775boximpl(m8790minusLRDsOJo(j10));
            }

            @Override // kotlin.time.ComparableTimeMark
            /* JADX INFO: renamed from: minus-UwyO8pc */
            public long mo8693minusUwyO8pc(@NotNull ComparableTimeMark other) {
                Intrinsics.checkNotNullParameter(other, "other");
                return m8787minusUwyO8pc(this.f78337a, other);
            }

            @Override // kotlin.time.ComparableTimeMark, kotlin.time.TimeMark
            /* JADX INFO: renamed from: plus-LRDsOJo */
            public /* bridge */ /* synthetic */ ComparableTimeMark mo8694plusLRDsOJo(long j10) {
                return m8775boximpl(m8791plusLRDsOJo(j10));
            }

            public String toString() {
                return m8789toStringimpl(this.f78337a);
            }

            /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
            public final /* synthetic */ long m8792unboximpl() {
                return this.f78337a;
            }

            /* JADX INFO: renamed from: elapsedNow-UwyO8pc, reason: not valid java name */
            public static long m8779elapsedNowUwyO8pc(long j10) {
                return l.f78347a.m8800elapsedFrom6eNON_k(j10);
            }

            /* JADX INFO: renamed from: minus-UwyO8pc, reason: not valid java name */
            public static long m8787minusUwyO8pc(long j10, @NotNull ComparableTimeMark other) {
                Intrinsics.checkNotNullParameter(other, "other");
                if (other instanceof ValueTimeMark) {
                    return m8785minus6eNON_k(j10, ((ValueTimeMark) other).m8792unboximpl());
                }
                throw new IllegalArgumentException("Subtracting or comparing time marks from different time sources is not possible: " + ((Object) m8789toStringimpl(j10)) + " and " + other);
            }

            @Override // java.lang.Comparable
            public int compareTo(@NotNull ComparableTimeMark comparableTimeMark) {
                return ComparableTimeMark.DefaultImpls.compareTo(this, comparableTimeMark);
            }

            @Override // kotlin.time.ComparableTimeMark, kotlin.time.TimeMark
            /* JADX INFO: renamed from: minus-LRDsOJo */
            public /* bridge */ /* synthetic */ TimeMark mo8692minusLRDsOJo(long j10) {
                return m8775boximpl(m8790minusLRDsOJo(j10));
            }

            @Override // kotlin.time.ComparableTimeMark, kotlin.time.TimeMark
            /* JADX INFO: renamed from: plus-LRDsOJo */
            public /* bridge */ /* synthetic */ TimeMark mo8694plusLRDsOJo(long j10) {
                return m8775boximpl(m8791plusLRDsOJo(j10));
            }

            /* JADX INFO: renamed from: minus-LRDsOJo, reason: not valid java name */
            public long m8790minusLRDsOJo(long j10) {
                return m8786minusLRDsOJo(this.f78337a, j10);
            }

            /* JADX INFO: renamed from: plus-LRDsOJo, reason: not valid java name */
            public long m8791plusLRDsOJo(long j10) {
                return m8788plusLRDsOJo(this.f78337a, j10);
            }

            /* JADX INFO: renamed from: minus-LRDsOJo, reason: not valid java name */
            public static long m8786minusLRDsOJo(long j10, long j11) {
                return l.f78347a.m8798adjustReading6QKq23U(j10, Duration.m8737unaryMinusUwyO8pc(j11));
            }

            /* JADX INFO: renamed from: plus-LRDsOJo, reason: not valid java name */
            public static long m8788plusLRDsOJo(long j10, long j11) {
                return l.f78347a.m8798adjustReading6QKq23U(j10, j11);
            }
        }

        private Monotonic() {
        }

        @Override // kotlin.time.TimeSource.a, kotlin.time.TimeSource
        public /* bridge */ /* synthetic */ ComparableTimeMark markNow() {
            return ValueTimeMark.m8775boximpl(m8774markNowz9LOYto());
        }

        /* JADX INFO: renamed from: markNow-z9LOYto, reason: not valid java name */
        public long m8774markNowz9LOYto() {
            return l.f78347a.m8801markNowz9LOYto();
        }

        @NotNull
        public String toString() {
            return l.f78347a.toString();
        }

        @Override // kotlin.time.TimeSource.a, kotlin.time.TimeSource
        public /* bridge */ /* synthetic */ TimeMark markNow() {
            return ValueTimeMark.m8775boximpl(m8774markNowz9LOYto());
        }
    }

    public interface a extends TimeSource {
        @Override // kotlin.time.TimeSource
        @NotNull
        ComparableTimeMark markNow();

        @Override // kotlin.time.TimeSource
        @NotNull
        /* synthetic */ TimeMark markNow();
    }

    @NotNull
    TimeMark markNow();
}
