package io.odeeo.sdk;

import io.odeeo.sdk.AdUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final AdUnit.RewardType f76943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final AdUnit.PopUpType f76944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f76945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public AdPosition f76946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f76947e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f76948f;

    public x() {
        this(null, null, 0.0f, null, 0, 0, 63, null);
    }

    public static /* synthetic */ x copy$default(x xVar, AdUnit.RewardType rewardType, AdUnit.PopUpType popUpType, float f10, AdPosition adPosition, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            rewardType = xVar.f76943a;
        }
        if ((i12 & 2) != 0) {
            popUpType = xVar.f76944b;
        }
        AdUnit.PopUpType popUpType2 = popUpType;
        if ((i12 & 4) != 0) {
            f10 = xVar.f76945c;
        }
        float f11 = f10;
        if ((i12 & 8) != 0) {
            adPosition = xVar.f76946d;
        }
        AdPosition adPosition2 = adPosition;
        if ((i12 & 16) != 0) {
            i10 = xVar.f76947e;
        }
        int i13 = i10;
        if ((i12 & 32) != 0) {
            i11 = xVar.f76948f;
        }
        return xVar.copy(rewardType, popUpType2, f11, adPosition2, i13, i11);
    }

    @NotNull
    public final AdUnit.RewardType component1() {
        return this.f76943a;
    }

    @Nullable
    public final AdUnit.PopUpType component2() {
        return this.f76944b;
    }

    public final float component3() {
        return this.f76945c;
    }

    @Nullable
    public final AdPosition component4() {
        return this.f76946d;
    }

    public final int component5() {
        return this.f76947e;
    }

    public final int component6() {
        return this.f76948f;
    }

    @NotNull
    public final x copy(@NotNull AdUnit.RewardType type, @Nullable AdUnit.PopUpType popUpType, float f10, @Nullable AdPosition adPosition, int i10, int i11) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new x(type, popUpType, f10, adPosition, i10, i11);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return this.f76943a == xVar.f76943a && this.f76944b == xVar.f76944b && Intrinsics.areEqual((Object) Float.valueOf(this.f76945c), (Object) Float.valueOf(xVar.f76945c)) && Intrinsics.areEqual(this.f76946d, xVar.f76946d) && this.f76947e == xVar.f76947e && this.f76948f == xVar.f76948f;
    }

    public final float getAmount() {
        return this.f76945c;
    }

    @Nullable
    public final AdUnit.PopUpType getPopupType() {
        return this.f76944b;
    }

    @Nullable
    public final AdPosition getRewardedPopupPosition() {
        return this.f76946d;
    }

    @NotNull
    public final AdUnit.RewardType getType() {
        return this.f76943a;
    }

    public final int getXOffset() {
        return this.f76947e;
    }

    public final int getYOffset() {
        return this.f76948f;
    }

    public int hashCode() {
        int iHashCode = this.f76943a.hashCode() * 31;
        AdUnit.PopUpType popUpType = this.f76944b;
        int iHashCode2 = (((iHashCode + (popUpType == null ? 0 : popUpType.hashCode())) * 31) + Float.hashCode(this.f76945c)) * 31;
        AdPosition adPosition = this.f76946d;
        return ((((iHashCode2 + (adPosition != null ? adPosition.hashCode() : 0)) * 31) + Integer.hashCode(this.f76947e)) * 31) + Integer.hashCode(this.f76948f);
    }

    public final boolean isPositionSet() {
        return this.f76946d != null;
    }

    public final void setRewardedPopupPosition(@Nullable AdPosition adPosition) {
        this.f76946d = adPosition;
    }

    public final void setXOffset(int i10) {
        this.f76947e = i10;
    }

    public final void setYOffset(int i10) {
        this.f76948f = i10;
    }

    @NotNull
    public String toString() {
        return "RewardedAdData(type=" + this.f76943a + ", popupType=" + this.f76944b + ", amount=" + this.f76945c + ", rewardedPopupPosition=" + this.f76946d + ", xOffset=" + this.f76947e + ", yOffset=" + this.f76948f + ')';
    }

    public x(@NotNull AdUnit.RewardType type, @Nullable AdUnit.PopUpType popUpType, float f10, @Nullable AdPosition adPosition, int i10, int i11) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.f76943a = type;
        this.f76944b = popUpType;
        this.f76945c = f10;
        this.f76946d = adPosition;
        this.f76947e = i10;
        this.f76948f = i11;
    }

    public /* synthetic */ x(AdUnit.RewardType rewardType, AdUnit.PopUpType popUpType, float f10, AdPosition adPosition, int i10, int i11, int i12, kotlin.jvm.internal.l lVar) {
        this((i12 & 1) != 0 ? AdUnit.RewardType.Undefined : rewardType, (i12 & 2) != 0 ? null : popUpType, (i12 & 4) != 0 ? 0.0f : f10, (i12 & 8) == 0 ? adPosition : null, (i12 & 16) != 0 ? 0 : i10, (i12 & 32) != 0 ? 0 : i11);
    }
}
