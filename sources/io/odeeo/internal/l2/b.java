package io.odeeo.internal.l2;

import android.animation.LayoutTransition;
import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import io.odeeo.internal.k2.r;
import io.odeeo.internal.k2.s;
import io.odeeo.internal.l2.c;
import io.odeeo.sdk.AdPosition;
import io.odeeo.sdk.AdUnit;
import io.odeeo.sdk.R;
import io.odeeo.sdk.advertisement.data.AdInfo;
import io.odeeo.sdk.v;
import io.odeeo.sdk.x;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class b extends c<io.odeeo.sdk.o> {

    @NotNull
    public static final a A = new a(null);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    public h f73151x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.l2.a f73152y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f73153z;

    public static final class a {
        public a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: io.odeeo.internal.l2.b$b, reason: collision with other inner class name */
    public /* synthetic */ class C0985b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f73154a;

        static {
            int[] iArr = new int[AdPosition.BannerPosition.values().length];
            iArr[AdPosition.BannerPosition.TopCenter.ordinal()] = 1;
            iArr[AdPosition.BannerPosition.BottomCenter.ordinal()] = 2;
            f73154a = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(@NotNull Activity context, @NotNull io.odeeo.sdk.o placementData) {
        this(context, placementData, null, null, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(placementData, "placementData");
    }

    @Nullable
    /* JADX INFO: renamed from: buildBanner-I42uRZk, reason: not valid java name */
    public final FrameLayout m8194buildBannerI42uRZk(@NotNull AdInfo ad2, @Nullable v.b bVar, @NotNull io.odeeo.internal.v1.b bannerAdType, boolean z10, @NotNull String placementId, @NotNull oc.a onPageLoaded) {
        Intrinsics.checkNotNullParameter(ad2, "ad");
        Intrinsics.checkNotNullParameter(bannerAdType, "bannerAdType");
        Intrinsics.checkNotNullParameter(placementId, "placementId");
        Intrinsics.checkNotNullParameter(onPageLoaded, "onPageLoaded");
        setBackground(new ColorDrawable(0));
        setSystemUiVisibility(((io.odeeo.sdk.o) getPlacementData$odeeoSdk_release()).getWindowFlags());
        c.b bVar2 = c.f73155p;
        setVisibility(bVar2.getAdViewVisibility(bannerAdType, z10) ? 0 : 8);
        if (ad2.getMimeType() == null) {
            getFinishWithError$odeeoSdk_release().invoke(new io.odeeo.internal.f1.e(AdUnit.ERROR_UNSUPPORTED_MIME_TYPE, null, 2, null));
            return null;
        }
        v.showAd$odeeoSdk_release$default(getWebView$odeeoSdk_release(), ad2, 320, 50, bannerAdType, 0, onPageLoaded, 16, null);
        getWebView$odeeoSdk_release().setListener(bVar);
        getWebView$odeeoSdk_release().getAudioOnlyVisualizer$odeeoSdk_release().setLines(7);
        f.setAudioOnlySize(getWebView$odeeoSdk_release(), this.f73152y);
        getWebView$odeeoSdk_release().getAudioOnlyVisualizer$odeeoSdk_release().setSpeed(1.3f);
        getWebView$odeeoSdk_release().setLayoutDirection(0);
        setLayoutDirection(0);
        r rVar = r.f72921a;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(rVar.densityPixelsToPixels(getDensityPixelsToPixelScale$odeeoSdk_release(), bVar2.getAD_MARK_LAYOUT_SIZE$odeeoSdk_release()), rVar.densityPixelsToPixels(getDensityPixelsToPixelScale$odeeoSdk_release(), bVar2.getAD_MARK_LAYOUT_SIZE$odeeoSdk_release()), 8388693);
        layoutParams.setMargins(0, 0, 0, rVar.densityPixelsToPixels(getDensityPixelsToPixelScale$odeeoSdk_release(), 2));
        a(getWebView$odeeoSdk_release(), layoutParams, false);
        addView(getWebView$odeeoSdk_release(), new FrameLayout.LayoutParams(-1, -1, 17));
        float fDensityPixelsToPixels = rVar.densityPixelsToPixels(getDensityPixelsToPixelScale$odeeoSdk_release(), 4);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(ViewCompat.MEASURED_STATE_MASK);
        gradientDrawable.setAlpha(bVar2.getLINEBAR_CORNER_TRANSPARENCY$odeeoSdk_release());
        gradientDrawable.setCornerRadii(new float[]{fDensityPixelsToPixels, fDensityPixelsToPixels, 0.0f, 0.0f, 0.0f, 0.0f, fDensityPixelsToPixels, fDensityPixelsToPixels});
        LinearLayout linearLayout = new LinearLayout(getWebView$odeeoSdk_release().getContext());
        linearLayout.setLayoutTransition(new LayoutTransition());
        linearLayout.setOrientation(0);
        linearLayout.setBackground(gradientDrawable);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(0);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setColor(0);
        ViewGroup.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(rVar.densityPixelsToPixels(getDensityPixelsToPixelScale$odeeoSdk_release(), bVar2.getACTION_BUTTON_SIZE$odeeoSdk_release()), rVar.densityPixelsToPixels(getDensityPixelsToPixelScale$odeeoSdk_release(), bVar2.getACTION_BUTTON_SIZE$odeeoSdk_release()));
        a(gradientDrawable2);
        if (ad2.getVisualiserEnabled$odeeoSdk_release()) {
            linearLayout.addView(getLineBarVisualizer$odeeoSdk_release(), layoutParams2);
        }
        m8195addActionButtonR6A4vtM$odeeoSdk_release(linearLayout, ((io.odeeo.sdk.o) getPlacementData$odeeoSdk_release()).getActionType(), ((io.odeeo.sdk.o) getPlacementData$odeeoSdk_release()).getActionButtonDelayMillis(), gradientDrawable3, placementId);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2, 8388661);
        layoutParams3.setMargins(0, rVar.densityPixelsToPixels(getDensityPixelsToPixelScale$odeeoSdk_release(), 2), 0, 0);
        addView(linearLayout, layoutParams3);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        int iDpToPx = s.dpToPx(320, context);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        int iDpToPx2 = s.dpToPx(50, context2);
        this.f73151x = getProgressBar$odeeoSdk_release();
        ViewGroup.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(rVar.densityPixelsToPixels(getDensityPixelsToPixelScale$odeeoSdk_release(), 320), rVar.densityPixelsToPixels(getDensityPixelsToPixelScale$odeeoSdk_release(), 2), 48);
        int i10 = C0985b.f73154a[((AdPosition.BannerPosition) ((io.odeeo.sdk.o) getPlacementData$odeeoSdk_release()).getPos()).ordinal()];
        if (i10 == 1) {
            layoutParams4 = new FrameLayout.LayoutParams(rVar.densityPixelsToPixels(getDensityPixelsToPixelScale$odeeoSdk_release(), 320), rVar.densityPixelsToPixels(getDensityPixelsToPixelScale$odeeoSdk_release(), 2), 80);
        } else if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        addView(this.f73151x, layoutParams4);
        setLayoutParams(new FrameLayout.LayoutParams(iDpToPx, iDpToPx2, 49));
        return this;
    }

    @Override // io.odeeo.internal.l2.c
    @NotNull
    public AdPosition getAdPosition$odeeoSdk_release() {
        return getPlacementData$odeeoSdk_release().getPos();
    }

    public final int getLastTick$odeeoSdk_release() {
        return this.f73153z;
    }

    @Nullable
    public final h getMProgressBar$odeeoSdk_release() {
        return this.f73151x;
    }

    @NotNull
    public final h getProgressBar$odeeoSdk_release() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        h hVar = new h(context, null, 0, null, 14, null);
        hVar.setProgressDrawable(ContextCompat.getDrawable(hVar.getContext(), R.drawable.linear_progress_bar_drawable));
        Drawable progressDrawable = hVar.getProgressDrawable();
        LayerDrawable layerDrawable = progressDrawable instanceof LayerDrawable ? (LayerDrawable) progressDrawable : null;
        if (layerDrawable != null) {
            Drawable drawable = layerDrawable.getDrawable(0);
            Drawable drawable2 = layerDrawable.getDrawable(1);
            drawable.setAlpha(c.f73155p.getLINEBAR_CORNER_TRANSPARENCY$odeeoSdk_release());
            drawable2.setColorFilter(getPlacementData$odeeoSdk_release().getColor(), PorterDuff.Mode.SRC_IN);
        } else {
            Drawable progressDrawable2 = hVar.getProgressDrawable();
            if (progressDrawable2 != null) {
                progressDrawable2.setColorFilter(getPlacementData$odeeoSdk_release().getColor(), PorterDuff.Mode.SRC_IN);
            }
        }
        hVar.setMax(10000);
        return hVar;
    }

    public final void setLastTick$odeeoSdk_release(int i10) {
        this.f73153z = i10;
    }

    public final void setMProgressBar$odeeoSdk_release(@Nullable h hVar) {
        this.f73151x = hVar;
    }

    @Override // io.odeeo.internal.l2.c
    public void timerTick(int i10, long j10) {
        if (this.f73153z != i10) {
            h hVar = this.f73151x;
            if (hVar != null) {
                hVar.setSmoothProgress(i10 * 100, j10);
            }
            this.f73153z = i10;
        }
        getWebView$odeeoSdk_release().timerTick();
        super.timerTick(i10, j10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(@NotNull Activity context, @NotNull io.odeeo.sdk.o placementData, @NotNull x rewardedAdData) {
        this(context, placementData, rewardedAdData, null, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(placementData, "placementData");
        Intrinsics.checkNotNullParameter(rewardedAdData, "rewardedAdData");
    }

    public /* synthetic */ b(Activity activity, io.odeeo.sdk.o oVar, x xVar, AttributeSet attributeSet, int i10, kotlin.jvm.internal.l lVar) {
        this(activity, oVar, (i10 & 4) != 0 ? new x(null, null, 0.0f, null, 0, 0, 63, null) : xVar, (i10 & 8) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull Activity context, @NotNull io.odeeo.sdk.o placementData, @NotNull x rewardedAdData, @Nullable AttributeSet attributeSet) {
        super(context, placementData, rewardedAdData, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(placementData, "placementData");
        Intrinsics.checkNotNullParameter(rewardedAdData, "rewardedAdData");
        this.f73152y = new io.odeeo.internal.l2.a(24, 6, 6);
        this.f73153z = -1;
    }
}
