package io.odeeo.internal.j1;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final Integer f72711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Integer f72712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final Integer f72713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final Integer f72714d;

    public f(@Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4) {
        this.f72711a = num;
        this.f72712b = num2;
        this.f72713c = num3;
        this.f72714d = num4;
    }

    public static /* synthetic */ f copy$default(f fVar, Integer num, Integer num2, Integer num3, Integer num4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = fVar.f72711a;
        }
        if ((i10 & 2) != 0) {
            num2 = fVar.f72712b;
        }
        if ((i10 & 4) != 0) {
            num3 = fVar.f72713c;
        }
        if ((i10 & 8) != 0) {
            num4 = fVar.f72714d;
        }
        return fVar.copy(num, num2, num3, num4);
    }

    @Nullable
    public final Integer component1() {
        return this.f72711a;
    }

    @Nullable
    public final Integer component2() {
        return this.f72712b;
    }

    @Nullable
    public final Integer component3() {
        return this.f72713c;
    }

    @Nullable
    public final Integer component4() {
        return this.f72714d;
    }

    @NotNull
    public final f copy(@Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4) {
        return new f(num, num2, num3, num4);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.areEqual(this.f72711a, fVar.f72711a) && Intrinsics.areEqual(this.f72712b, fVar.f72712b) && Intrinsics.areEqual(this.f72713c, fVar.f72713c) && Intrinsics.areEqual(this.f72714d, fVar.f72714d);
    }

    @Nullable
    public final Integer getCmpGdprApplied() {
        return this.f72714d;
    }

    @Nullable
    public final Integer getCmpSdkId() {
        return this.f72711a;
    }

    @Nullable
    public final Integer getCmpSdkVersion() {
        return this.f72712b;
    }

    @Nullable
    public final Integer getCmpTcfVersion() {
        return this.f72713c;
    }

    public int hashCode() {
        Integer num = this.f72711a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.f72712b;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f72713c;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.f72714d;
        return iHashCode3 + (num4 != null ? num4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "IabTcfMetadata(cmpSdkId=" + this.f72711a + ", cmpSdkVersion=" + this.f72712b + ", cmpTcfVersion=" + this.f72713c + ", cmpGdprApplied=" + this.f72714d + ')';
    }
}
