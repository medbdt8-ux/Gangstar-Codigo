package io.odeeo.internal.l2;

import android.animation.LayoutTransition;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.transition.TransitionManager;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.material.MenuKt;
import androidx.core.view.ViewCompat;
import io.odeeo.internal.k2.r;
import io.odeeo.internal.k2.s;
import io.odeeo.internal.l2.c;
import io.odeeo.sdk.AdPosition;
import io.odeeo.sdk.AdUnit;
import io.odeeo.sdk.advertisement.data.AdInfo;
import io.odeeo.sdk.q;
import io.odeeo.sdk.v;
import io.odeeo.sdk.x;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class e extends io.odeeo.internal.l2.c<q> {

    @NotNull
    public static final a E = new a(null);

    @NotNull
    public final kotlin.f A;

    @Nullable
    public LinearLayout B;

    @Nullable
    public TextView C;
    public int D;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NotNull
    public final n f73195x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.l2.a f73196y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.l2.a f73197z;

    public static final class a {
        public a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f73198a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f73199b;

        static {
            int[] iArr = new int[AdUnit.ActionButtonPosition.values().length];
            iArr[AdUnit.ActionButtonPosition.TopLeft.ordinal()] = 1;
            iArr[AdUnit.ActionButtonPosition.TopRight.ordinal()] = 2;
            iArr[AdUnit.ActionButtonPosition.BottomLeft.ordinal()] = 3;
            iArr[AdUnit.ActionButtonPosition.BottomRight.ordinal()] = 4;
            f73198a = iArr;
            int[] iArr2 = new int[AdUnit.ActionButtonType.values().length];
            iArr2[AdUnit.ActionButtonType.Mute.ordinal()] = 1;
            iArr2[AdUnit.ActionButtonType.Close.ordinal()] = 2;
            iArr2[AdUnit.ActionButtonType.None.ordinal()] = 3;
            f73199b = iArr2;
        }
    }

    public static final class c extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ q f73200a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(q qVar) {
            super(0);
            this.f73200a = qVar;
        }

        @Override // oc.a
        @NotNull
        public final Integer invoke() {
            return Integer.valueOf(Math.max(70, Math.min(MenuKt.InTransitionDuration, this.f73200a.getSize())));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e(@NotNull Activity context, @NotNull q placementData) {
        this(context, placementData, null, null, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(placementData, "placementData");
    }

    public final boolean a(AdUnit.ActionButtonPosition actionButtonPosition) {
        return actionButtonPosition == AdUnit.ActionButtonPosition.TopLeft || actionButtonPosition == AdUnit.ActionButtonPosition.TopRight;
    }

    @NotNull
    /* JADX INFO: renamed from: buildIconView-I42uRZk, reason: not valid java name */
    public final FrameLayout m8199buildIconViewI42uRZk(@NotNull AdInfo ad2, @NotNull v.b webViewListener, @NotNull io.odeeo.internal.v1.b iconAdType, boolean z10, @NotNull String placementId, @NotNull oc.a onPageLoaded) {
        Intrinsics.checkNotNullParameter(ad2, "ad");
        Intrinsics.checkNotNullParameter(webViewListener, "webViewListener");
        Intrinsics.checkNotNullParameter(iconAdType, "iconAdType");
        Intrinsics.checkNotNullParameter(placementId, "placementId");
        Intrinsics.checkNotNullParameter(onPageLoaded, "onPageLoaded");
        boolean z11 = getSize() > 80;
        int size = getSize();
        int i10 = size - 10;
        int i11 = size - 12;
        AdUnit.ActionButtonType actionType = getPlacementData$odeeoSdk_release().getActionType();
        AdUnit.ActionButtonType actionButtonType = AdUnit.ActionButtonType.None;
        AdUnit.ActionButtonPosition actionButtonPosition = actionType != actionButtonType ? getPlacementData$odeeoSdk_release().getActionButtonPosition() : AdUnit.ActionButtonPosition.TopLeft;
        setSystemUiVisibility(getPlacementData$odeeoSdk_release().getWindowFlags());
        setVisibility(io.odeeo.internal.l2.c.f73155p.getAdViewVisibility(iconAdType, z10) ? 0 : 8);
        getWebView$odeeoSdk_release().showAd$odeeoSdk_release(ad2, i11, i11, iconAdType, 3, onPageLoaded);
        getWebView$odeeoSdk_release().setListener(webViewListener);
        int i12 = z11 ? 13 : 5;
        getWebView$odeeoSdk_release().setWebViewCornerRadius(i12);
        getWebView$odeeoSdk_release().getAudioOnlyVisualizer$odeeoSdk_release().setLines(3);
        f.setAudioOnlySize(getWebView$odeeoSdk_release(), z11 ? this.f73196y : this.f73197z);
        getWebView$odeeoSdk_release().setLayoutDirection(0);
        setLayoutDirection(0);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        this.C = a((FrameLayout) getWebView$odeeoSdk_release(), a(actionButtonPosition, s.dpToPx(i12, context)), true);
        this.f73195x.setRoundedCorners(z11 ? 15 : 8);
        this.f73195x.setColor(getPlacementData$odeeoSdk_release().getColor());
        this.f73195x.setCenterline(true);
        this.f73195x.setWidthInDp(2);
        this.f73195x.setProgress(0.0f);
        if (getWebView$odeeoSdk_release().getAdInfo().getVisualiserEnabled$odeeoSdk_release()) {
            if (z11) {
                i12 = 12;
            }
            a(i12, z11, actionButtonPosition);
        }
        FrameLayout.LayoutParams layoutParamsA = a(getPlacementData$odeeoSdk_release().getActionType(), i10);
        addView(getWebView$odeeoSdk_release(), layoutParamsA);
        addView(this.f73195x, layoutParamsA);
        setBackground(new ColorDrawable(0));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(ViewCompat.MEASURED_STATE_MASK);
        gradientDrawable.setShape(1);
        if (actionType != actionButtonType) {
            int gravity$odeeoSdk_release = actionButtonPosition.getGravity$odeeoSdk_release();
            int i13 = b.f73199b[actionType.ordinal()];
            if (i13 == 1 || i13 == 2) {
                a(gradientDrawable, gravity$odeeoSdk_release, placementId);
            }
        }
        return this;
    }

    @Override // io.odeeo.internal.l2.c
    @NotNull
    public AdPosition getAdPosition$odeeoSdk_release() {
        return getPlacementData$odeeoSdk_release().getPos();
    }

    public final int getLastTick$odeeoSdk_release() {
        return this.D;
    }

    @NotNull
    public final n getProgressSquareView$odeeoSdk_release() {
        return this.f73195x;
    }

    public final int getSize() {
        return ((Number) this.A.getValue()).intValue();
    }

    public final void setActionButtonPosition(@NotNull AdUnit.ActionButtonPosition actionButtonPosition) {
        Intrinsics.checkNotNullParameter(actionButtonPosition, "actionButtonPosition");
        if (getRewardedData().getType() != AdUnit.RewardType.Undefined) {
            return;
        }
        TransitionManager.beginDelayedTransition(this);
        setPlacementData$odeeoSdk_release(q.copy$default(getPlacementData$odeeoSdk_release(), null, 0, 0, 0, 0, null, 0.0f, 0, actionButtonPosition, false, 767, null));
        if (getPlacementData$odeeoSdk_release().getActionType() != AdUnit.ActionButtonType.None) {
            LinearLayout linearLayout = this.B;
            if (linearLayout != null) {
                int gravity$odeeoSdk_release = actionButtonPosition.getGravity$odeeoSdk_release();
                ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.gravity = gravity$odeeoSdk_release;
                linearLayout.setLayoutParams(layoutParams2);
            }
            FrameLayout.LayoutParams layoutParamsA = a(getPlacementData$odeeoSdk_release().getActionType(), getSize() - 10);
            getWebView$odeeoSdk_release().setLayoutParams(layoutParamsA);
            this.f73195x.setLayoutParams(layoutParamsA);
        }
        if (getWebView$odeeoSdk_release().getAdInfo().getVisualiserEnabled$odeeoSdk_release()) {
            boolean z10 = getSize() > 80;
            getLineBarVisualizer$odeeoSdk_release().setLayoutParams(a(z10, actionButtonPosition));
            TextView textView = this.C;
            if (textView == null) {
                return;
            }
            int i10 = z10 ? 13 : 5;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            textView.setLayoutParams(a(actionButtonPosition, s.dpToPx(i10, context)));
        }
    }

    public final void setLastTick$odeeoSdk_release(int i10) {
        this.D = i10;
    }

    @Override // io.odeeo.internal.l2.c
    public void timerTick(int i10, long j10) {
        if (this.D != i10) {
            this.f73195x.setProgressAnimated(i10, j10);
            this.D = i10;
        }
        getWebView$odeeoSdk_release().timerTick();
        super.timerTick(i10, j10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e(@NotNull Activity context, @NotNull q placementData, @NotNull x rewardedAdData) {
        this(context, placementData, rewardedAdData, null, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(placementData, "placementData");
        Intrinsics.checkNotNullParameter(rewardedAdData, "rewardedAdData");
    }

    public final FrameLayout.LayoutParams a(AdUnit.ActionButtonPosition actionButtonPosition, int i10) {
        int i11;
        int i12 = b.f73198a[actionButtonPosition.ordinal()];
        if (i12 == 1 || i12 == 2) {
            i11 = 8388691;
        } else {
            if (i12 != 3 && i12 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            i11 = 8388659;
        }
        r rVar = r.f72921a;
        float densityPixelsToPixelScale$odeeoSdk_release = getDensityPixelsToPixelScale$odeeoSdk_release();
        c.b bVar = io.odeeo.internal.l2.c.f73155p;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(rVar.densityPixelsToPixels(densityPixelsToPixelScale$odeeoSdk_release, bVar.getAD_MARK_LAYOUT_SIZE$odeeoSdk_release()), rVar.densityPixelsToPixels(getDensityPixelsToPixelScale$odeeoSdk_release(), bVar.getAD_MARK_LAYOUT_SIZE$odeeoSdk_release()), i11);
        int i13 = a(actionButtonPosition) ? i10 : 0;
        if (a(actionButtonPosition)) {
            i10 = 0;
        }
        layoutParams.setMargins(0, i10, 0, i13);
        return layoutParams;
    }

    public /* synthetic */ e(Activity activity, q qVar, x xVar, AttributeSet attributeSet, int i10, kotlin.jvm.internal.l lVar) {
        this(activity, qVar, (i10 & 4) != 0 ? new x(null, null, 0.0f, null, 0, 0, 63, null) : xVar, (i10 & 8) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(@NotNull Activity context, @NotNull q placementData, @NotNull x rewardedAdData, @Nullable AttributeSet attributeSet) {
        super(context, placementData, rewardedAdData, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(placementData, "placementData");
        Intrinsics.checkNotNullParameter(rewardedAdData, "rewardedAdData");
        this.f73195x = new n(context);
        this.f73196y = new io.odeeo.internal.l2.a(36, 6, 6);
        this.f73197z = new io.odeeo.internal.l2.a(24, 4, 4);
        this.A = kotlin.g.lazy(new c(placementData));
        this.D = -1;
    }

    public final void a(int i10, boolean z10, AdUnit.ActionButtonPosition actionButtonPosition) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(ViewCompat.MEASURED_STATE_MASK);
        gradientDrawable.setCornerRadius(r.f72921a.densityPixelsToPixels(getDensityPixelsToPixelScale$odeeoSdk_release(), i10));
        ViewGroup.LayoutParams layoutParamsA = a(z10, actionButtonPosition);
        getLineBarVisualizer$odeeoSdk_release().setLines(3);
        a(gradientDrawable);
        getWebView$odeeoSdk_release().addView(getLineBarVisualizer$odeeoSdk_release(), layoutParamsA);
    }

    public final ViewGroup.LayoutParams a(boolean z10, AdUnit.ActionButtonPosition actionButtonPosition) {
        r rVar = r.f72921a;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(rVar.densityPixelsToPixels(getDensityPixelsToPixelScale$odeeoSdk_release(), 24), rVar.densityPixelsToPixels(getDensityPixelsToPixelScale$odeeoSdk_release(), 24), a(actionButtonPosition) ? 8388693 : 8388661);
        int iDensityPixelsToPixels = z10 ? rVar.densityPixelsToPixels(getDensityPixelsToPixelScale$odeeoSdk_release(), 2) : 0;
        layoutParams.setMargins(0, a(getPlacementData$odeeoSdk_release().getActionButtonPosition()) ? 0 : iDensityPixelsToPixels, iDensityPixelsToPixels, a(getPlacementData$odeeoSdk_release().getActionButtonPosition()) ? iDensityPixelsToPixels : 0);
        return layoutParams;
    }

    public final FrameLayout.LayoutParams a(AdUnit.ActionButtonType actionButtonType, int i10) {
        int i11 = b.f73199b[actionButtonType.ordinal()];
        if (i11 == 1) {
            r rVar = r.f72921a;
            return new FrameLayout.LayoutParams(rVar.densityPixelsToPixels(getDensityPixelsToPixelScale$odeeoSdk_release(), i10), rVar.densityPixelsToPixels(getDensityPixelsToPixelScale$odeeoSdk_release(), i10), getPlacementData$odeeoSdk_release().getActionButtonPosition().getReverseGravity$odeeoSdk_release());
        }
        if (i11 == 2) {
            r rVar2 = r.f72921a;
            return new FrameLayout.LayoutParams(rVar2.densityPixelsToPixels(getDensityPixelsToPixelScale$odeeoSdk_release(), i10), rVar2.densityPixelsToPixels(getDensityPixelsToPixelScale$odeeoSdk_release(), i10), getPlacementData$odeeoSdk_release().getActionButtonPosition().getReverseGravity$odeeoSdk_release());
        }
        if (i11 == 3) {
            r rVar3 = r.f72921a;
            return new FrameLayout.LayoutParams(rVar3.densityPixelsToPixels(getDensityPixelsToPixelScale$odeeoSdk_release(), getSize()), rVar3.densityPixelsToPixels(getDensityPixelsToPixelScale$odeeoSdk_release(), getSize()));
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void a(GradientDrawable gradientDrawable, int i10, String str) {
        LinearLayout linearLayout = new LinearLayout(getWebView$odeeoSdk_release().getContext());
        this.B = linearLayout;
        linearLayout.setLayoutTransition(new LayoutTransition());
        linearLayout.setOrientation(0);
        m8195addActionButtonR6A4vtM$odeeoSdk_release(linearLayout, ((q) getPlacementData$odeeoSdk_release()).getActionType(), ((q) getPlacementData$odeeoSdk_release()).getActionButtonDelayMillis(), gradientDrawable, str);
        r rVar = r.f72921a;
        float densityPixelsToPixelScale$odeeoSdk_release = getDensityPixelsToPixelScale$odeeoSdk_release();
        c.b bVar = io.odeeo.internal.l2.c.f73155p;
        addView(linearLayout, new FrameLayout.LayoutParams(rVar.densityPixelsToPixels(densityPixelsToPixelScale$odeeoSdk_release, bVar.getACTION_BUTTON_SIZE$odeeoSdk_release()), rVar.densityPixelsToPixels(getDensityPixelsToPixelScale$odeeoSdk_release(), bVar.getACTION_BUTTON_SIZE$odeeoSdk_release()), i10));
    }
}
