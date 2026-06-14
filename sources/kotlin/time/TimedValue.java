package kotlin.time;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class TimedValue<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f78338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f78339b;

    public /* synthetic */ TimedValue(Object obj, long j10, kotlin.jvm.internal.l lVar) {
        this(obj, j10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: copy-RFiDyg4$default, reason: not valid java name */
    public static /* synthetic */ TimedValue m8793copyRFiDyg4$default(TimedValue timedValue, Object obj, long j10, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            obj = timedValue.f78338a;
        }
        if ((i10 & 2) != 0) {
            j10 = timedValue.f78339b;
        }
        return timedValue.m8795copyRFiDyg4(obj, j10);
    }

    public final T component1() {
        return (T) this.f78338a;
    }

    /* JADX INFO: renamed from: component2-UwyO8pc, reason: not valid java name */
    public final long m8794component2UwyO8pc() {
        return this.f78339b;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-RFiDyg4, reason: not valid java name */
    public final TimedValue<T> m8795copyRFiDyg4(T t10, long j10) {
        return new TimedValue<>(t10, j10, null);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TimedValue)) {
            return false;
        }
        TimedValue timedValue = (TimedValue) obj;
        return Intrinsics.areEqual(this.f78338a, timedValue.f78338a) && Duration.m8703equalsimpl0(this.f78339b, timedValue.f78339b);
    }

    /* JADX INFO: renamed from: getDuration-UwyO8pc, reason: not valid java name */
    public final long m8796getDurationUwyO8pc() {
        return this.f78339b;
    }

    public final T getValue() {
        return (T) this.f78338a;
    }

    public int hashCode() {
        Object obj = this.f78338a;
        return ((obj == null ? 0 : obj.hashCode()) * 31) + Duration.m8716hashCodeimpl(this.f78339b);
    }

    @NotNull
    public String toString() {
        return "TimedValue(value=" + this.f78338a + ", duration=" + ((Object) Duration.m8733toStringimpl(this.f78339b)) + ')';
    }

    private TimedValue(Object obj, long j10) {
        this.f78338a = obj;
        this.f78339b = j10;
    }
}
