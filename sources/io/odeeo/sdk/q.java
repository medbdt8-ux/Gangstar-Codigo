package io.odeeo.sdk;

import io.odeeo.sdk.AdUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class q extends w<q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final AdPosition f76832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f76833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f76834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f76835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f76836e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final AdUnit.ActionButtonType f76837f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f76838g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f76839h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final AdUnit.ActionButtonPosition f76840i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f76841j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(@NotNull AdPosition pos, int i10, int i11, int i12, int i13, @NotNull AdUnit.ActionButtonType actionType, float f10, int i14, @NotNull AdUnit.ActionButtonPosition actionButtonPosition, boolean z10) {
        super(null);
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(actionButtonPosition, "actionButtonPosition");
        this.f76832a = pos;
        this.f76833b = i10;
        this.f76834c = i11;
        this.f76835d = i12;
        this.f76836e = i13;
        this.f76837f = actionType;
        this.f76838g = f10;
        this.f76839h = i14;
        this.f76840i = actionButtonPosition;
        this.f76841j = z10;
    }

    public static /* synthetic */ q copy$default(q qVar, AdPosition adPosition, int i10, int i11, int i12, int i13, AdUnit.ActionButtonType actionButtonType, float f10, int i14, AdUnit.ActionButtonPosition actionButtonPosition, boolean z10, int i15, Object obj) {
        return qVar.copy((i15 & 1) != 0 ? qVar.getPos() : adPosition, (i15 & 2) != 0 ? qVar.getX() : i10, (i15 & 4) != 0 ? qVar.getY() : i11, (i15 & 8) != 0 ? qVar.getSize() : i12, (i15 & 16) != 0 ? qVar.getColor() : i13, (i15 & 32) != 0 ? qVar.getActionType() : actionButtonType, (i15 & 64) != 0 ? qVar.getActionButtonDelayMillis() : f10, (i15 & 128) != 0 ? qVar.getWindowFlags() : i14, (i15 & 256) != 0 ? qVar.f76840i : actionButtonPosition, (i15 & 512) != 0 ? qVar.getShouldUsePopup() : z10);
    }

    @NotNull
    public final AdPosition component1() {
        return getPos();
    }

    public final boolean component10() {
        return getShouldUsePopup();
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

    @NotNull
    public final AdUnit.ActionButtonPosition component9() {
        return this.f76840i;
    }

    @NotNull
    public final q copy(@NotNull AdPosition pos, int i10, int i11, int i12, int i13, @NotNull AdUnit.ActionButtonType actionType, float f10, int i14, @NotNull AdUnit.ActionButtonPosition actionButtonPosition, boolean z10) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(actionButtonPosition, "actionButtonPosition");
        return new q(pos, i10, i11, i12, i13, actionType, f10, i14, actionButtonPosition, z10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Intrinsics.areEqual(getPos(), qVar.getPos()) && getX() == qVar.getX() && getY() == qVar.getY() && getSize() == qVar.getSize() && getColor() == qVar.getColor() && getActionType() == qVar.getActionType() && Intrinsics.areEqual((Object) Float.valueOf(getActionButtonDelayMillis()), (Object) Float.valueOf(qVar.getActionButtonDelayMillis())) && getWindowFlags() == qVar.getWindowFlags() && this.f76840i == qVar.f76840i && getShouldUsePopup() == qVar.getShouldUsePopup();
    }

    @Override // io.odeeo.sdk.w
    public float getActionButtonDelayMillis() {
        return this.f76838g;
    }

    @NotNull
    public final AdUnit.ActionButtonPosition getActionButtonPosition() {
        return this.f76840i;
    }

    @Override // io.odeeo.sdk.w
    @NotNull
    public AdUnit.ActionButtonType getActionType() {
        return this.f76837f;
    }

    @Override // io.odeeo.sdk.w
    public int getColor() {
        return this.f76836e;
    }

    @Override // io.odeeo.sdk.w
    @NotNull
    public AdPosition getPos() {
        return this.f76832a;
    }

    @Override // io.odeeo.sdk.w
    public boolean getShouldUsePopup() {
        return this.f76841j;
    }

    @Override // io.odeeo.sdk.w
    public int getSize() {
        return this.f76835d;
    }

    @Override // io.odeeo.sdk.w
    public int getWindowFlags() {
        return this.f76839h;
    }

    @Override // io.odeeo.sdk.w
    public int getX() {
        return this.f76833b;
    }

    @Override // io.odeeo.sdk.w
    public int getY() {
        return this.f76834c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v17, types: [int] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    public int hashCode() {
        int iHashCode = ((((((((((((((((getPos().hashCode() * 31) + Integer.hashCode(getX())) * 31) + Integer.hashCode(getY())) * 31) + Integer.hashCode(getSize())) * 31) + Integer.hashCode(getColor())) * 31) + getActionType().hashCode()) * 31) + Float.hashCode(getActionButtonDelayMillis())) * 31) + Integer.hashCode(getWindowFlags())) * 31) + this.f76840i.hashCode()) * 31;
        boolean shouldUsePopup = getShouldUsePopup();
        ?? r12 = shouldUsePopup;
        if (shouldUsePopup) {
            r12 = 1;
        }
        return iHashCode + r12;
    }

    @NotNull
    public String toString() {
        return "IconData(pos=" + getPos() + ", x=" + getX() + ", y=" + getY() + ", size=" + getSize() + ", color=" + getColor() + ", actionType=" + getActionType() + ", actionButtonDelayMillis=" + getActionButtonDelayMillis() + ", windowFlags=" + getWindowFlags() + ", actionButtonPosition=" + this.f76840i + ", shouldUsePopup=" + getShouldUsePopup() + ')';
    }

    @Override // io.odeeo.sdk.w
    @NotNull
    public q withUpdatedPosition(@NotNull AdPosition pos, int i10, int i11) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        return copy$default(this, pos, i10, i11, 0, 0, null, 0.0f, 0, null, false, 1016, null);
    }
}
