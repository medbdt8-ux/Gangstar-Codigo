package io.bidmachine.rendering.model;

import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class EventTaskParams {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f64555e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EventTaskType f64556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f64557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f64558c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f64559d;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    public EventTaskParams(@NotNull EventTaskType eventTaskType, @NotNull String target, @Nullable Object obj, @NotNull List<String> stateGroups) {
        Intrinsics.checkNotNullParameter(eventTaskType, "eventTaskType");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(stateGroups, "stateGroups");
        this.f64556a = eventTaskType;
        this.f64557b = target;
        this.f64558c = obj;
        this.f64559d = stateGroups;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EventTaskParams copy$default(EventTaskParams eventTaskParams, EventTaskType eventTaskType, String str, Object obj, List list, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            eventTaskType = eventTaskParams.f64556a;
        }
        if ((i10 & 2) != 0) {
            str = eventTaskParams.f64557b;
        }
        if ((i10 & 4) != 0) {
            obj = eventTaskParams.f64558c;
        }
        if ((i10 & 8) != 0) {
            list = eventTaskParams.f64559d;
        }
        return eventTaskParams.copy(eventTaskType, str, obj, list);
    }

    @NotNull
    public final EventTaskType component1() {
        return this.f64556a;
    }

    @NotNull
    public final String component2() {
        return this.f64557b;
    }

    @Nullable
    public final Object component3() {
        return this.f64558c;
    }

    @NotNull
    public final List<String> component4() {
        return this.f64559d;
    }

    @NotNull
    public final EventTaskParams copy(@NotNull EventTaskType eventTaskType, @NotNull String target, @Nullable Object obj, @NotNull List<String> stateGroups) {
        Intrinsics.checkNotNullParameter(eventTaskType, "eventTaskType");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(stateGroups, "stateGroups");
        return new EventTaskParams(eventTaskType, target, obj, stateGroups);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EventTaskParams)) {
            return false;
        }
        EventTaskParams eventTaskParams = (EventTaskParams) obj;
        return this.f64556a == eventTaskParams.f64556a && Intrinsics.areEqual(this.f64557b, eventTaskParams.f64557b) && Intrinsics.areEqual(this.f64558c, eventTaskParams.f64558c) && Intrinsics.areEqual(this.f64559d, eventTaskParams.f64559d);
    }

    @NotNull
    public final EventTaskType getEventTaskType() {
        return this.f64556a;
    }

    @NotNull
    public final List<String> getStateGroups() {
        return this.f64559d;
    }

    @NotNull
    public final String getTarget() {
        return this.f64557b;
    }

    @Nullable
    public final Object getValue() {
        return this.f64558c;
    }

    public int hashCode() {
        int iHashCode = ((this.f64556a.hashCode() * 31) + this.f64557b.hashCode()) * 31;
        Object obj = this.f64558c;
        return ((iHashCode + (obj == null ? 0 : obj.hashCode())) * 31) + this.f64559d.hashCode();
    }

    @NotNull
    public String toString() {
        return "EventTaskParams(eventTaskType=" + this.f64556a + ", target=" + this.f64557b + ", value=" + this.f64558c + ", stateGroups=" + this.f64559d + ')';
    }

    public /* synthetic */ EventTaskParams(EventTaskType eventTaskType, String str, Object obj, List list, int i10, l lVar) {
        this(eventTaskType, str, (i10 & 4) != 0 ? null : obj, (i10 & 8) != 0 ? b0.emptyList() : list);
    }
}
