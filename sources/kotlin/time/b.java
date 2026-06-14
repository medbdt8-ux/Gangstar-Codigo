package kotlin.time;

import kotlin.jvm.internal.Intrinsics;
import kotlin.time.TimeMark;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class b implements TimeMark {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TimeMark f78341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f78342b;

    public /* synthetic */ b(TimeMark timeMark, long j10, kotlin.jvm.internal.l lVar) {
        this(timeMark, j10);
    }

    @Override // kotlin.time.TimeMark
    /* JADX INFO: renamed from: elapsedNow-UwyO8pc */
    public long mo8691elapsedNowUwyO8pc() {
        return Duration.m8721minusLRDsOJo(this.f78341a.mo8691elapsedNowUwyO8pc(), this.f78342b);
    }

    /* JADX INFO: renamed from: getAdjustment-UwyO8pc, reason: not valid java name */
    public final long m8797getAdjustmentUwyO8pc() {
        return this.f78342b;
    }

    @NotNull
    public final TimeMark getMark() {
        return this.f78341a;
    }

    @Override // kotlin.time.TimeMark
    public boolean hasNotPassedNow() {
        return TimeMark.DefaultImpls.hasNotPassedNow(this);
    }

    @Override // kotlin.time.TimeMark
    public boolean hasPassedNow() {
        return TimeMark.DefaultImpls.hasPassedNow(this);
    }

    @Override // kotlin.time.TimeMark
    @NotNull
    /* JADX INFO: renamed from: minus-LRDsOJo */
    public TimeMark mo8692minusLRDsOJo(long j10) {
        return TimeMark.DefaultImpls.m8772minusLRDsOJo(this, j10);
    }

    @Override // kotlin.time.TimeMark
    @NotNull
    /* JADX INFO: renamed from: plus-LRDsOJo */
    public TimeMark mo8694plusLRDsOJo(long j10) {
        return new b(this.f78341a, Duration.m8722plusLRDsOJo(this.f78342b, j10), null);
    }

    private b(TimeMark mark, long j10) {
        Intrinsics.checkNotNullParameter(mark, "mark");
        this.f78341a = mark;
        this.f78342b = j10;
    }
}
