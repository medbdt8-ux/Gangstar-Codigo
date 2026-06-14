package kotlin.time;

import kotlin.jvm.internal.Intrinsics;
import kotlin.time.ComparableTimeMark;
import kotlin.time.TimeSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractLongTimeSource implements TimeSource.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DurationUnit f78304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final kotlin.f f78305b;

    private static final class a implements ComparableTimeMark {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f78306a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AbstractLongTimeSource f78307b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f78308c;

        public /* synthetic */ a(long j10, AbstractLongTimeSource abstractLongTimeSource, long j11, kotlin.jvm.internal.l lVar) {
            this(j10, abstractLongTimeSource, j11);
        }

        @Override // kotlin.time.ComparableTimeMark, kotlin.time.TimeMark
        /* JADX INFO: renamed from: elapsedNow-UwyO8pc, reason: not valid java name */
        public long mo8691elapsedNowUwyO8pc() {
            return Duration.m8721minusLRDsOJo(LongSaturatedMathKt.saturatingOriginsDiff(this.f78307b.b(), this.f78306a, this.f78307b.c()), this.f78308c);
        }

        @Override // kotlin.time.ComparableTimeMark
        public boolean equals(@Nullable Object obj) {
            return (obj instanceof a) && Intrinsics.areEqual(this.f78307b, ((a) obj).f78307b) && Duration.m8703equalsimpl0(mo8693minusUwyO8pc((ComparableTimeMark) obj), Duration.f78311b.m8763getZEROUwyO8pc());
        }

        @Override // kotlin.time.ComparableTimeMark, kotlin.time.TimeMark
        public boolean hasNotPassedNow() {
            return ComparableTimeMark.DefaultImpls.hasNotPassedNow(this);
        }

        @Override // kotlin.time.ComparableTimeMark, kotlin.time.TimeMark
        public boolean hasPassedNow() {
            return ComparableTimeMark.DefaultImpls.hasPassedNow(this);
        }

        @Override // kotlin.time.ComparableTimeMark
        public int hashCode() {
            return (Duration.m8716hashCodeimpl(this.f78308c) * 37) + Long.hashCode(this.f78306a);
        }

        @Override // kotlin.time.ComparableTimeMark, kotlin.time.TimeMark
        @NotNull
        /* JADX INFO: renamed from: minus-LRDsOJo, reason: not valid java name */
        public ComparableTimeMark mo8692minusLRDsOJo(long j10) {
            return ComparableTimeMark.DefaultImpls.m8695minusLRDsOJo(this, j10);
        }

        @Override // kotlin.time.ComparableTimeMark
        /* JADX INFO: renamed from: minus-UwyO8pc, reason: not valid java name */
        public long mo8693minusUwyO8pc(@NotNull ComparableTimeMark other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (other instanceof a) {
                a aVar = (a) other;
                if (Intrinsics.areEqual(this.f78307b, aVar.f78307b)) {
                    return Duration.m8722plusLRDsOJo(LongSaturatedMathKt.saturatingOriginsDiff(this.f78306a, aVar.f78306a, this.f78307b.c()), Duration.m8721minusLRDsOJo(this.f78308c, aVar.f78308c));
                }
            }
            throw new IllegalArgumentException("Subtracting or comparing time marks from different time sources is not possible: " + this + " and " + other);
        }

        @NotNull
        public String toString() {
            return "LongTimeMark(" + this.f78306a + DurationUnitKt__DurationUnitKt.shortName(this.f78307b.c()) + " + " + ((Object) Duration.m8733toStringimpl(this.f78308c)) + ", " + this.f78307b + ')';
        }

        private a(long j10, AbstractLongTimeSource timeSource, long j11) {
            Intrinsics.checkNotNullParameter(timeSource, "timeSource");
            this.f78306a = j10;
            this.f78307b = timeSource;
            this.f78308c = j11;
        }

        @Override // java.lang.Comparable
        public int compareTo(@NotNull ComparableTimeMark comparableTimeMark) {
            return ComparableTimeMark.DefaultImpls.compareTo(this, comparableTimeMark);
        }

        @Override // kotlin.time.ComparableTimeMark, kotlin.time.TimeMark
        @NotNull
        /* JADX INFO: renamed from: plus-LRDsOJo, reason: not valid java name */
        public ComparableTimeMark mo8694plusLRDsOJo(long j10) {
            DurationUnit durationUnitC = this.f78307b.c();
            if (Duration.m8718isInfiniteimpl(j10)) {
                return new a(LongSaturatedMathKt.m8771saturatingAddNuflL3o(this.f78306a, durationUnitC, j10), this.f78307b, Duration.f78311b.m8763getZEROUwyO8pc(), null);
            }
            long jM8736truncateToUwyO8pc$kotlin_stdlib = Duration.m8736truncateToUwyO8pc$kotlin_stdlib(j10, durationUnitC);
            long jM8722plusLRDsOJo = Duration.m8722plusLRDsOJo(Duration.m8721minusLRDsOJo(j10, jM8736truncateToUwyO8pc$kotlin_stdlib), this.f78308c);
            long jM8771saturatingAddNuflL3o = LongSaturatedMathKt.m8771saturatingAddNuflL3o(this.f78306a, durationUnitC, jM8736truncateToUwyO8pc$kotlin_stdlib);
            long jM8736truncateToUwyO8pc$kotlin_stdlib2 = Duration.m8736truncateToUwyO8pc$kotlin_stdlib(jM8722plusLRDsOJo, durationUnitC);
            long jM8771saturatingAddNuflL3o2 = LongSaturatedMathKt.m8771saturatingAddNuflL3o(jM8771saturatingAddNuflL3o, durationUnitC, jM8736truncateToUwyO8pc$kotlin_stdlib2);
            long jM8721minusLRDsOJo = Duration.m8721minusLRDsOJo(jM8722plusLRDsOJo, jM8736truncateToUwyO8pc$kotlin_stdlib2);
            long jM8711getInWholeNanosecondsimpl = Duration.m8711getInWholeNanosecondsimpl(jM8721minusLRDsOJo);
            if (jM8771saturatingAddNuflL3o2 != 0 && jM8711getInWholeNanosecondsimpl != 0 && (jM8771saturatingAddNuflL3o2 ^ jM8711getInWholeNanosecondsimpl) < 0) {
                long duration = DurationKt.toDuration(kotlin.math.b.getSign(jM8711getInWholeNanosecondsimpl), durationUnitC);
                jM8771saturatingAddNuflL3o2 = LongSaturatedMathKt.m8771saturatingAddNuflL3o(jM8771saturatingAddNuflL3o2, durationUnitC, duration);
                jM8721minusLRDsOJo = Duration.m8721minusLRDsOJo(jM8721minusLRDsOJo, duration);
            }
            if ((1 | (jM8771saturatingAddNuflL3o2 - 1)) == Long.MAX_VALUE) {
                jM8721minusLRDsOJo = Duration.f78311b.m8763getZEROUwyO8pc();
            }
            return new a(jM8771saturatingAddNuflL3o2, this.f78307b, jM8721minusLRDsOJo, null);
        }
    }

    public AbstractLongTimeSource(@NotNull DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        this.f78304a = unit;
        this.f78305b = kotlin.g.lazy(new oc.a() { // from class: kotlin.time.a
            @Override // oc.a
            public final Object invoke() {
                return Long.valueOf(AbstractLongTimeSource.f(this.f78340a));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long b() {
        return e() - d();
    }

    private final long d() {
        return ((Number) this.f78305b.getValue()).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long f(AbstractLongTimeSource abstractLongTimeSource) {
        return abstractLongTimeSource.e();
    }

    protected final DurationUnit c() {
        return this.f78304a;
    }

    protected abstract long e();

    @Override // kotlin.time.TimeSource.a, kotlin.time.TimeSource
    @NotNull
    public ComparableTimeMark markNow() {
        return new a(b(), this, Duration.f78311b.m8763getZEROUwyO8pc(), null);
    }
}
