package com.moloco.sdk.internal.services.bidtoken.providers;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f49161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f49162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Boolean f49163c;

    public h() {
        this(null, null, null, 7, null);
    }

    @Nullable
    public final Integer a() {
        return this.f49161a;
    }

    @Nullable
    public final Integer b() {
        return this.f49162b;
    }

    @Nullable
    public final Boolean c() {
        return this.f49163c;
    }

    @Nullable
    public final Integer d() {
        return this.f49162b;
    }

    @Nullable
    public final Integer e() {
        return this.f49161a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.areEqual(this.f49161a, hVar.f49161a) && Intrinsics.areEqual(this.f49162b, hVar.f49162b) && Intrinsics.areEqual(this.f49163c, hVar.f49163c);
    }

    @Nullable
    public final Boolean f() {
        return this.f49163c;
    }

    public int hashCode() {
        Integer num = this.f49161a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.f49162b;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.f49163c;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BatteryInfoSignal(maxBatteryLevel=" + this.f49161a + ", batteryStatus=" + this.f49162b + ", isPowerSaveMode=" + this.f49163c + ')';
    }

    public h(@Nullable Integer num, @Nullable Integer num2, @Nullable Boolean bool) {
        this.f49161a = num;
        this.f49162b = num2;
        this.f49163c = bool;
    }

    @NotNull
    public final h a(@Nullable Integer num, @Nullable Integer num2, @Nullable Boolean bool) {
        return new h(num, num2, bool);
    }

    public static /* synthetic */ h a(h hVar, Integer num, Integer num2, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = hVar.f49161a;
        }
        if ((i10 & 2) != 0) {
            num2 = hVar.f49162b;
        }
        if ((i10 & 4) != 0) {
            bool = hVar.f49163c;
        }
        return hVar.a(num, num2, bool);
    }

    public /* synthetic */ h(Integer num, Integer num2, Boolean bool, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : num2, (i10 & 4) != 0 ? null : bool);
    }
}
