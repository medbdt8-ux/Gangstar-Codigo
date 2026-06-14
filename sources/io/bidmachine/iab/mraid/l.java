package io.bidmachine.iab.mraid;

import android.content.Context;
import android.graphics.Rect;
import io.bidmachine.util.DeviceUtilsKt;
import io.bidmachine.util.UtilsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f56654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Rect f56655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Rect f56656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f56657d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Rect f56658e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Rect f56659f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Rect f56660g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Rect f56661h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Rect f56662i;

    public l(float f10, @NotNull Rect screenRectPx, @NotNull Rect screenRectDp, @NotNull Rect rootViewRectPx, @NotNull Rect rootViewRectDp, @NotNull Rect currentAdRectPx, @NotNull Rect currentAdRectDp, @NotNull Rect defaultAdRectPx, @NotNull Rect defaultAdRectDp) {
        Intrinsics.checkNotNullParameter(screenRectPx, "screenRectPx");
        Intrinsics.checkNotNullParameter(screenRectDp, "screenRectDp");
        Intrinsics.checkNotNullParameter(rootViewRectPx, "rootViewRectPx");
        Intrinsics.checkNotNullParameter(rootViewRectDp, "rootViewRectDp");
        Intrinsics.checkNotNullParameter(currentAdRectPx, "currentAdRectPx");
        Intrinsics.checkNotNullParameter(currentAdRectDp, "currentAdRectDp");
        Intrinsics.checkNotNullParameter(defaultAdRectPx, "defaultAdRectPx");
        Intrinsics.checkNotNullParameter(defaultAdRectDp, "defaultAdRectDp");
        this.f56654a = f10;
        this.f56655b = screenRectPx;
        this.f56656c = screenRectDp;
        this.f56657d = rootViewRectPx;
        this.f56658e = rootViewRectDp;
        this.f56659f = currentAdRectPx;
        this.f56660g = currentAdRectDp;
        this.f56661h = defaultAdRectPx;
        this.f56662i = defaultAdRectDp;
    }

    private final boolean a(Rect rect, Rect rect2, int i10, int i11, int i12, int i13) {
        if (rect.left == i10 && rect.top == i11 && i10 + i12 == rect.right && i11 + i13 == rect.bottom) {
            return false;
        }
        rect.set(i10, i11, i12 + i10, i13 + i11);
        UtilsKt.setDpFromPx(rect2, rect, this.f56654a);
        return true;
    }

    private final boolean b(Rect rect, Rect rect2, Rect rect3) {
        if (Intrinsics.areEqual(rect, rect3)) {
            return false;
        }
        rect.set(rect3);
        UtilsKt.setDpFromPx(rect2, rect, this.f56654a);
        return true;
    }

    @NotNull
    public final Rect getCurrentAdRectDp() {
        return this.f56660g;
    }

    @NotNull
    public final Rect getCurrentAdRectPx() {
        return this.f56659f;
    }

    @NotNull
    public final Rect getDefaultAdRectDp() {
        return this.f56662i;
    }

    @NotNull
    public final Rect getDefaultAdRectPx() {
        return this.f56661h;
    }

    public final float getDensity() {
        return this.f56654a;
    }

    @NotNull
    public final Rect getRootViewRectDp() {
        return this.f56658e;
    }

    @NotNull
    public final Rect getRootViewRectPx() {
        return this.f56657d;
    }

    @NotNull
    public final Rect getScreenRectDp() {
        return this.f56656c;
    }

    @NotNull
    public final Rect getScreenRectPx() {
        return this.f56655b;
    }

    public final boolean setCurrentAdPosition(int i10, int i11, int i12, int i13) {
        return a(this.f56659f, this.f56660g, i10, i11, i12, i13);
    }

    public final boolean setDefaultAdPosition(int i10, int i11, int i12, int i13) {
        return a(this.f56661h, this.f56662i, i10, i11, i12, i13);
    }

    public final boolean setRootViewPosition(int i10, int i11, int i12, int i13) {
        return a(this.f56657d, this.f56658e, i10, i11, i12, i13);
    }

    public final boolean setScreenSize(int i10, int i11) {
        if (this.f56655b.width() == i10 && this.f56655b.height() == i11) {
            return false;
        }
        this.f56655b.set(0, 0, i10, i11);
        UtilsKt.setDpFromPx(this.f56656c, this.f56655b, this.f56654a);
        return true;
    }

    public final boolean setCurrentAdPosition(@NotNull Rect rectPx) {
        Intrinsics.checkNotNullParameter(rectPx, "rectPx");
        return b(this.f56659f, this.f56660g, rectPx);
    }

    public final boolean setDefaultAdPosition(@NotNull Rect rectPx) {
        Intrinsics.checkNotNullParameter(rectPx, "rectPx");
        return b(this.f56661h, this.f56662i, rectPx);
    }

    public /* synthetic */ l(float f10, Rect rect, Rect rect2, Rect rect3, Rect rect4, Rect rect5, Rect rect6, Rect rect7, Rect rect8, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? 0.0f : f10, rect, rect2, rect3, rect4, rect5, rect6, rect7, rect8);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public l(@NotNull Context context) {
        this(DeviceUtilsKt.getScreenDensity(context), new Rect(), new Rect(), new Rect(), new Rect(), new Rect(), new Rect(), new Rect(), new Rect());
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
