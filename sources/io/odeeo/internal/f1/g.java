package io.odeeo.internal.f1;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final f f71965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Object f71966b;

    public g(@NotNull f state, @Nullable Object obj) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.f71965a = state;
        this.f71966b = obj;
    }

    public static /* synthetic */ g copy$default(g gVar, f fVar, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            fVar = gVar.f71965a;
        }
        if ((i10 & 2) != 0) {
            obj = gVar.f71966b;
        }
        return gVar.copy(fVar, obj);
    }

    @NotNull
    public final f component1() {
        return this.f71965a;
    }

    @Nullable
    public final Object component2() {
        return this.f71966b;
    }

    @NotNull
    public final g copy(@NotNull f state, @Nullable Object obj) {
        Intrinsics.checkNotNullParameter(state, "state");
        return new g(state, obj);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f71965a == gVar.f71965a && Intrinsics.areEqual(this.f71966b, gVar.f71966b);
    }

    @NotNull
    public final f getState() {
        return this.f71965a;
    }

    @Nullable
    public final Object getStateData() {
        return this.f71966b;
    }

    public int hashCode() {
        int iHashCode = this.f71965a.hashCode() * 31;
        Object obj = this.f71966b;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    @NotNull
    public String toString() {
        return "PlayerStateData(state=" + this.f71965a + ", stateData=" + this.f71966b + ')';
    }

    public /* synthetic */ g(f fVar, Object obj, int i10, l lVar) {
        this(fVar, (i10 & 2) != 0 ? null : obj);
    }
}
