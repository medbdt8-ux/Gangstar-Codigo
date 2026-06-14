package io.odeeo.sdk;

import io.odeeo.sdk.AdUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class o extends w<o> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final AdPosition f76797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f76798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f76799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f76800d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f76801e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final AdUnit.ActionButtonType f76802f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f76803g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f76804h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f76805i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(@NotNull AdPosition pos, int i10, int i11, int i12, int i13, @NotNull AdUnit.ActionButtonType actionType, float f10, int i14, boolean z10) {
        super(null);
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        this.f76797a = pos;
        this.f76798b = i10;
        this.f76799c = i11;
        this.f76800d = i12;
        this.f76801e = i13;
        this.f76802f = actionType;
        this.f76803g = f10;
        this.f76804h = i14;
        this.f76805i = z10;
    }

    public static /* synthetic */ o copy$default(o oVar, AdPosition adPosition, int i10, int i11, int i12, int i13, AdUnit.ActionButtonType actionButtonType, float f10, int i14, boolean z10, int i15, Object obj) {
        return oVar.copy((i15 & 1) != 0 ? oVar.getPos() : adPosition, (i15 & 2) != 0 ? oVar.getX() : i10, (i15 & 4) != 0 ? oVar.getY() : i11, (i15 & 8) != 0 ? oVar.getSize() : i12, (i15 & 16) != 0 ? oVar.getColor() : i13, (i15 & 32) != 0 ? oVar.getActionType() : actionButtonType, (i15 & 64) != 0 ? oVar.getActionButtonDelayMillis() : f10, (i15 & 128) != 0 ? oVar.getWindowFlags() : i14, (i15 & 256) != 0 ? oVar.getShouldUsePopup() : z10);
    }

    @NotNull
    public final AdPosition component1() {
        return getPos();
    }

    public final int component2() {
        return getX();
    }

    public final int component3() {
        return getY();
    }

    public final int component4() {
        return getSize();
    }

    public final int component5() {
        return getColor();
    }

    @NotNull
    public final AdUnit.ActionButtonType component6() {
        return getActionType();
    }

    public final float component7() {
        return getActionButtonDelayMillis();
    }

    public final int component8() {
        return getWindowFlags();
    }

    public final boolean component9() {
        return getShouldUsePopup();
    }

    @NotNull
    public final o copy(@NotNull AdPosition pos, int i10, int i11, int i12, int i13, @NotNull AdUnit.ActionButtonType actionType, float f10, int i14, boolean z10) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        return new o(pos, i10, i11, i12, i13, actionType, f10, i14, z10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.areEqual(getPos(), oVar.getPos()) && getX() == oVar.getX() && getY() == oVar.getY() && getSize() == oVar.getSize() && getColor() == oVar.getColor() && getActionType() == oVar.getActionType() && Intrinsics.areEqual((Object) Float.valueOf(getActionButtonDelayMillis()), (Object) Float.valueOf(oVar.getActionButtonDelayMillis())) && getWindowFlags() == oVar.getWindowFlags() && getShouldUsePopup() == oVar.getShouldUsePopup();
    }

    @Override // io.odeeo.sdk.w
    public float getActionButtonDelayMillis() {
        return this.f76803g;
    }

    @Override // io.odeeo.sdk.w
    @NotNull
    public AdUnit.ActionButtonType getActionType() {
        return this.f76802f;
    }

    @Override // io.odeeo.sdk.w
    public int getColor() {
        return this.f76801e;
    }

    @Override // io.odeeo.sdk.w
    @NotNull
    public AdPosition getPos() {
        return this.f76797a;
    }

    @Override // io.odeeo.sdk.w
    public boolean getShouldUsePopup() {
        return this.f76805i;
    }

    @Override // io.odeeo.sdk.w
    public int getSize() {
        return this.f76800d;
    }

    @Override // io.odeeo.sdk.w
    public int getWindowFlags() {
        return this.f76804h;
    }

    @Override // io.odeeo.sdk.w
    public int getX() {
        return this.f76798b;
    }

    @Override // io.odeeo.sdk.w
    public int getY() {
        return this.f76799c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v15, types: [int] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    public int hashCode() {
        int iHashCode = ((((((((((((((getPos().hashCode() * 31) + Integer.hashCode(getX())) * 31) + Integer.hashCode(getY())) * 31) + Integer.hashCode(getSize())) * 31) + Integer.hashCode(getColor())) * 31) + getActionType().hashCode()) * 31) + Float.hashCode(getActionButtonDelayMillis())) * 31) + Integer.hashCode(getWindowFlags())) * 31;
        boolean shouldUsePopup = getShouldUsePopup();
        ?? r12 = shouldUsePopup;
        if (shouldUsePopup) {
            r12 = 1;
        }
        return iHashCode + r12;
    }

    @NotNull
    public String toString() {
        return "BannerData(pos=" + getPos() + ", x=" + getX() + ", y=" + getY() + ", size=" + getSize() + ", color=" + getColor() + ", actionType=" + getActionType() + ", actionButtonDelayMillis=" + getActionButtonDelayMillis() + ", windowFlags=" + getWindowFlags() + ", shouldUsePopup=" + getShouldUsePopup() + ')';
    }

    @Override // io.odeeo.sdk.w
    @NotNull
    public o withUpdatedPosition(@NotNull AdPosition pos, int i10, int i11) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        return copy$default(this, pos, i10, i11, 0, 0, null, 0.0f, 0, false, 504, null);
    }
}
