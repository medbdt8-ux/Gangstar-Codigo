package kotlin.text;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class MatchGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f78240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final IntRange f78241b;

    public MatchGroup(@NotNull String value, @NotNull IntRange range) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(range, "range");
        this.f78240a = value;
        this.f78241b = range;
    }

    public static /* synthetic */ MatchGroup copy$default(MatchGroup matchGroup, String str, IntRange intRange, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = matchGroup.f78240a;
        }
        if ((i10 & 2) != 0) {
            intRange = matchGroup.f78241b;
        }
        return matchGroup.copy(str, intRange);
    }

    @NotNull
    public final String component1() {
        return this.f78240a;
    }

    @NotNull
    public final IntRange component2() {
        return this.f78241b;
    }

    @NotNull
    public final MatchGroup copy(@NotNull String value, @NotNull IntRange range) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(range, "range");
        return new MatchGroup(value, range);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MatchGroup)) {
            return false;
        }
        MatchGroup matchGroup = (MatchGroup) obj;
        return Intrinsics.areEqual(this.f78240a, matchGroup.f78240a) && Intrinsics.areEqual(this.f78241b, matchGroup.f78241b);
    }

    @NotNull
    public final IntRange getRange() {
        return this.f78241b;
    }

    @NotNull
    public final String getValue() {
        return this.f78240a;
    }

    public int hashCode() {
        return (this.f78240a.hashCode() * 31) + this.f78241b.hashCode();
    }

    @NotNull
    public String toString() {
        return "MatchGroup(value=" + this.f78240a + ", range=" + this.f78241b + ')';
    }
}
