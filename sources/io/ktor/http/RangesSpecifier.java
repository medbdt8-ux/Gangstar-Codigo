package io.ktor.http;

import com.ironsource.D5;
import io.ktor.http.ContentRange;
import io.ktor.http.RangesSpecifier;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;
import kotlin.ranges.m;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class RangesSpecifier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f69487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f69488b;

    public RangesSpecifier(@NotNull String unit, @NotNull List<? extends ContentRange> ranges) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        Intrinsics.checkNotNullParameter(ranges, "ranges");
        this.f69487a = unit;
        this.f69488b = ranges;
        if (ranges.isEmpty()) {
            throw new IllegalArgumentException("It should be at least one range");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it, RangeUnits.f69483a.getUnitToken());
    }

    private final List c(Object obj) {
        return obj == null ? b0.emptyList() : b0.listOf(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RangesSpecifier copy$default(RangesSpecifier rangesSpecifier, String str, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = rangesSpecifier.f69487a;
        }
        if ((i10 & 2) != 0) {
            list = rangesSpecifier.f69488b;
        }
        return rangesSpecifier.copy(str, list);
    }

    public static /* synthetic */ boolean isValid$default(RangesSpecifier rangesSpecifier, l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            lVar = new l() { // from class: na.l0
                @Override // oc.l
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(RangesSpecifier.b((String) obj2));
                }
            };
        }
        return rangesSpecifier.isValid(lVar);
    }

    public static /* synthetic */ List merge$default(RangesSpecifier rangesSpecifier, long j10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 50;
        }
        return rangesSpecifier.merge(j10, i10);
    }

    @NotNull
    public final String component1() {
        return this.f69487a;
    }

    @NotNull
    public final List<ContentRange> component2() {
        return this.f69488b;
    }

    @NotNull
    public final RangesSpecifier copy(@NotNull String unit, @NotNull List<? extends ContentRange> ranges) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        Intrinsics.checkNotNullParameter(ranges, "ranges");
        return new RangesSpecifier(unit, ranges);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RangesSpecifier)) {
            return false;
        }
        RangesSpecifier rangesSpecifier = (RangesSpecifier) obj;
        return Intrinsics.areEqual(this.f69487a, rangesSpecifier.f69487a) && Intrinsics.areEqual(this.f69488b, rangesSpecifier.f69488b);
    }

    @NotNull
    public final List<ContentRange> getRanges() {
        return this.f69488b;
    }

    @NotNull
    public final String getUnit() {
        return this.f69487a;
    }

    public int hashCode() {
        return (this.f69487a.hashCode() * 31) + this.f69488b.hashCode();
    }

    public final boolean isValid(@NotNull l rangeUnitPredicate) {
        Intrinsics.checkNotNullParameter(rangeUnitPredicate, "rangeUnitPredicate");
        if (((Boolean) rangeUnitPredicate.invoke(this.f69487a)).booleanValue()) {
            List<ContentRange> list = this.f69488b;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (ContentRange contentRange : list) {
                    if (contentRange instanceof ContentRange.Bounded) {
                        ContentRange.Bounded bounded = (ContentRange.Bounded) contentRange;
                        if (bounded.getFrom() < 0 || bounded.getTo() < bounded.getFrom()) {
                        }
                    } else if (!(contentRange instanceof ContentRange.TailFrom)) {
                        if (!(contentRange instanceof ContentRange.Suffix)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (((ContentRange.Suffix) contentRange).getLastCount() < 0) {
                        }
                    } else if (((ContentRange.TailFrom) contentRange).getFrom() < 0) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @NotNull
    public final List<LongRange> merge(long j10, int i10) {
        return this.f69488b.size() > i10 ? c(mergeToSingle(j10)) : merge(j10);
    }

    @Nullable
    public final LongRange mergeToSingle(long j10) {
        Object next;
        List<LongRange> longRanges = RangesKt.toLongRanges(this.f69488b, j10);
        Object next2 = null;
        if (longRanges.isEmpty()) {
            return null;
        }
        List<LongRange> list = longRanges;
        Iterator<T> it = list.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                long first = ((LongRange) next).getFirst();
                do {
                    Object next3 = it.next();
                    long first2 = ((LongRange) next3).getFirst();
                    if (first > first2) {
                        next = next3;
                        first = first2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Intrinsics.checkNotNull(next);
        long first3 = ((LongRange) next).getFirst();
        Iterator<T> it2 = list.iterator();
        if (it2.hasNext()) {
            next2 = it2.next();
            if (it2.hasNext()) {
                long last = ((LongRange) next2).getLast();
                do {
                    Object next4 = it2.next();
                    long last2 = ((LongRange) next4).getLast();
                    if (last < last2) {
                        next2 = next4;
                        last = last2;
                    }
                } while (it2.hasNext());
            }
        }
        Intrinsics.checkNotNull(next2);
        return new LongRange(first3, m.coerceAtMost(((LongRange) next2).getLast(), j10 - 1));
    }

    @NotNull
    public String toString() {
        return b0.joinToString$default(this.f69488b, ",", this.f69487a + D5.T, null, 0, null, null, 60, null);
    }

    public /* synthetic */ RangesSpecifier(String str, List list, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? RangeUnits.f69483a.getUnitToken() : str, (List<? extends ContentRange>) list);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RangesSpecifier(@NotNull RangeUnits unit, @NotNull List<? extends ContentRange> ranges) {
        this(unit.getUnitToken(), ranges);
        Intrinsics.checkNotNullParameter(unit, "unit");
        Intrinsics.checkNotNullParameter(ranges, "ranges");
    }

    @NotNull
    public final List<LongRange> merge(long j10) {
        return RangesKt.mergeRangesKeepOrder(RangesKt.toLongRanges(this.f69488b, j10));
    }
}
