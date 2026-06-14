package io.odeeo.internal.f1;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f71957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Exception f71958b;

    public e(int i10, @Nullable Exception exc) {
        this.f71957a = i10;
        this.f71958b = exc;
    }

    public static /* synthetic */ e copy$default(e eVar, int i10, Exception exc, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = eVar.f71957a;
        }
        if ((i11 & 2) != 0) {
            exc = eVar.f71958b;
        }
        return eVar.copy(i10, exc);
    }

    public final int component1() {
        return this.f71957a;
    }

    @Nullable
    public final Exception component2() {
        return this.f71958b;
    }

    @NotNull
    public final e copy(int i10, @Nullable Exception exc) {
        return new e(i10, exc);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f71957a == eVar.f71957a && Intrinsics.areEqual(this.f71958b, eVar.f71958b);
    }

    @Nullable
    public final Exception getError() {
        return this.f71958b;
    }

    public final int getErrorCode() {
        return this.f71957a;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f71957a) * 31;
        Exception exc = this.f71958b;
        return iHashCode + (exc == null ? 0 : exc.hashCode());
    }

    @NotNull
    public String toString() {
        return "PlayerErrorData(errorCode=" + this.f71957a + ", error=" + this.f71958b + ')';
    }

    public /* synthetic */ e(int i10, Exception exc, int i11, l lVar) {
        this(i10, (i11 & 2) != 0 ? null : exc);
    }
}
