package com.moloco.sdk.common_adapter_internal;

import androidx.compose.runtime.internal.StabilityInferred;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
public final class ScreenData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f47867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f47868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f47869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f47870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f47871e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f47872f;

    public ScreenData(int i10, int i11, float f10, float f11, int i12, float f12) {
        this.f47867a = i10;
        this.f47868b = i11;
        this.f47869c = f10;
        this.f47870d = f11;
        this.f47871e = i12;
        this.f47872f = f12;
    }

    public static /* synthetic */ ScreenData copy$default(ScreenData screenData, int i10, int i11, float f10, float f11, int i12, float f12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i10 = screenData.f47867a;
        }
        if ((i13 & 2) != 0) {
            i11 = screenData.f47868b;
        }
        int i14 = i11;
        if ((i13 & 4) != 0) {
            f10 = screenData.f47869c;
        }
        float f13 = f10;
        if ((i13 & 8) != 0) {
            f11 = screenData.f47870d;
        }
        float f14 = f11;
        if ((i13 & 16) != 0) {
            i12 = screenData.f47871e;
        }
        int i15 = i12;
        if ((i13 & 32) != 0) {
            f12 = screenData.f47872f;
        }
        return screenData.copy(i10, i14, f13, f14, i15, f12);
    }

    public final int component1() {
        return this.f47867a;
    }

    public final int component2() {
        return this.f47868b;
    }

    public final float component3() {
        return this.f47869c;
    }

    public final float component4() {
        return this.f47870d;
    }

    public final int component5() {
        return this.f47871e;
    }

    public final float component6() {
        return this.f47872f;
    }

    @NotNull
    public final ScreenData copy(int i10, int i11, float f10, float f11, int i12, float f12) {
        return new ScreenData(i10, i11, f10, f11, i12, f12);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScreenData)) {
            return false;
        }
        ScreenData screenData = (ScreenData) obj;
        return this.f47867a == screenData.f47867a && this.f47868b == screenData.f47868b && Float.compare(this.f47869c, screenData.f47869c) == 0 && Float.compare(this.f47870d, screenData.f47870d) == 0 && this.f47871e == screenData.f47871e && Float.compare(this.f47872f, screenData.f47872f) == 0;
    }

    public final int getDpi() {
        return this.f47871e;
    }

    public final float getHeightDp() {
        return this.f47870d;
    }

    public final int getHeightPx() {
        return this.f47868b;
    }

    public final float getPxRatio() {
        return this.f47872f;
    }

    public final float getWidthDp() {
        return this.f47869c;
    }

    public final int getWidthPx() {
        return this.f47867a;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.f47867a) * 31) + Integer.hashCode(this.f47868b)) * 31) + Float.hashCode(this.f47869c)) * 31) + Float.hashCode(this.f47870d)) * 31) + Integer.hashCode(this.f47871e)) * 31) + Float.hashCode(this.f47872f);
    }

    @NotNull
    public String toString() {
        return "ScreenData(widthPx=" + this.f47867a + ", heightPx=" + this.f47868b + ", widthDp=" + this.f47869c + ", heightDp=" + this.f47870d + ", dpi=" + this.f47871e + ", pxRatio=" + this.f47872f + ')';
    }
}
