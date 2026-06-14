package com.moloco.sdk.internal.services.bidtoken.providers;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Boolean f49138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Boolean f49139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Boolean f49140c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Float f49141d;

    public a() {
        this(null, null, null, null, 15, null);
    }

    @Nullable
    public final Boolean a() {
        return this.f49138a;
    }

    @Nullable
    public final Boolean b() {
        return this.f49139b;
    }

    @Nullable
    public final Boolean c() {
        return this.f49140c;
    }

    @Nullable
    public final Float d() {
        return this.f49141d;
    }

    @Nullable
    public final Boolean e() {
        return this.f49138a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.f49138a, aVar.f49138a) && Intrinsics.areEqual(this.f49139b, aVar.f49139b) && Intrinsics.areEqual(this.f49140c, aVar.f49140c) && Intrinsics.areEqual((Object) this.f49141d, (Object) aVar.f49141d);
    }

    @Nullable
    public final Boolean f() {
        return this.f49139b;
    }

    @Nullable
    public final Float g() {
        return this.f49141d;
    }

    @Nullable
    public final Boolean h() {
        return this.f49140c;
    }

    public int hashCode() {
        Boolean bool = this.f49138a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.f49139b;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.f49140c;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Float f10 = this.f49141d;
        return iHashCode3 + (f10 != null ? f10.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AccessibilitySignal(accessibilityCaptioningEnabled=" + this.f49138a + ", accessibilityLargePointerIcon=" + this.f49139b + ", reduceBrightColorsActivated=" + this.f49140c + ", fontScale=" + this.f49141d + ')';
    }

    public a(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Float f10) {
        this.f49138a = bool;
        this.f49139b = bool2;
        this.f49140c = bool3;
        this.f49141d = f10;
    }

    @NotNull
    public final a a(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Float f10) {
        return new a(bool, bool2, bool3, f10);
    }

    public static /* synthetic */ a a(a aVar, Boolean bool, Boolean bool2, Boolean bool3, Float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = aVar.f49138a;
        }
        if ((i10 & 2) != 0) {
            bool2 = aVar.f49139b;
        }
        if ((i10 & 4) != 0) {
            bool3 = aVar.f49140c;
        }
        if ((i10 & 8) != 0) {
            f10 = aVar.f49141d;
        }
        return aVar.a(bool, bool2, bool3, f10);
    }

    public /* synthetic */ a(Boolean bool, Boolean bool2, Boolean bool3, Float f10, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? null : bool, (i10 & 2) != 0 ? null : bool2, (i10 & 4) != 0 ? null : bool3, (i10 & 8) != 0 ? null : f10);
    }
}
