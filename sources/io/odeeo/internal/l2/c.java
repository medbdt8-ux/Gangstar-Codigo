package io.odeeo.internal.l2;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.transition.Fade;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import io.odeeo.internal.k2.r;
import io.odeeo.sdk.AdPosition;
import io.odeeo.sdk.AdUnit;
import io.odeeo.sdk.R;
import io.odeeo.sdk.advertisement.data.AdInfo;
import io.odeeo.sdk.v;
import io.odeeo.sdk.w;
import io.odeeo.sdk.x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class c<T extends w<T>> extends FrameLayout {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public static final b f73155p = new b(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f73156q = Color.rgb(249, 0, 243);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static int f73157r = Color.rgb(130, 1, 241);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f73158s = 14;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f73159t = 102;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f73160u = 24;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f73161v = 180;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f73162w = 6;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public T f73163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final x f73164b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.l2.g f73165c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f73166d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f73167e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f73168f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final v f73169g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public ImageButton f73170h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public ImageButton f73171i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public ImageButton f73172j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final kotlin.f f73173k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f73174l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public oc.l f73175m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public oc.l f73176n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public a f73177o;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f73178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f73179b;

        /* JADX WARN: Illegal instructions before constructor call */
        public a() {
            int i10 = 0;
            this(i10, i10, 3, null);
        }

        public static /* synthetic */ a copy$default(a aVar, int i10, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i10 = aVar.f73178a;
            }
            if ((i12 & 2) != 0) {
                i11 = aVar.f73179b;
            }
            return aVar.copy(i10, i11);
        }

        public final int component1() {
            return this.f73178a;
        }

        public final int component2() {
            return this.f73179b;
        }

        @NotNull
        public final a copy(int i10, int i11) {
            return new a(i10, i11);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f73178a == aVar.f73178a && this.f73179b == aVar.f73179b;
        }

        public final int getMuteBtnVisibility() {
            return this.f73178a;
        }

        public final int getUnmuteBtnVisibility() {
            return this.f73179b;
        }

        public int hashCode() {
            return (Integer.hashCode(this.f73178a) * 31) + Integer.hashCode(this.f73179b);
        }

        public final void setMuteBtnVisibility(int i10) {
            this.f73178a = i10;
        }

        public final void setUnmuteBtnVisibility(int i10) {
            this.f73179b = i10;
        }

        @NotNull
        public String toString() {
            return "ButtonsVisibilityState(muteBtnVisibility=" + this.f73178a + ", unmuteBtnVisibility=" + this.f73179b + ')';
        }

        public a(int i10, int i11) {
            this.f73178a = i10;
            this.f73179b = i11;
        }

        public /* synthetic */ a(int i10, int i11, int i12, kotlin.jvm.internal.l lVar) {
            this((i12 & 1) != 0 ? 8 : i10, (i12 & 2) != 0 ? 8 : i11);
        }
    }

    public static final class b {

        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f73180a;

            static {
                int[] iArr = new int[io.odeeo.internal.v1.b.values().length];
                iArr[io.odeeo.internal.v1.b.RewardedAudioIconAd.ordinal()] = 1;
                iArr[io.odeeo.internal.v1.b.RewardedAudioBannerAd.ordinal()] = 2;
                f73180a = iArr;
            }
        }

        public b() {
        }

        public final int getACTION_BUTTON_SIZE$odeeoSdk_release() {
            return c.f73160u;
        }

        public final int getAD_MARK_LAYOUT_SIZE$odeeoSdk_release() {
            return c.f73158s;
        }

        public final int getAD_MARK_TEXT_SIZE$odeeoSdk_release() {
            return c.f73162w;
        }

        public final int getAD_MARK_TRANSPARENCY$odeeoSdk_release() {
            return c.f73161v;
        }

        public final boolean getAdViewVisibility(@NotNull io.odeeo.internal.v1.b iconAdType, boolean z10) {
            Intrinsics.checkNotNullParameter(iconAdType, "iconAdType");
            int i10 = a.f73180a[iconAdType.ordinal()];
            return ((i10 == 1 || i10 == 2) && z10) ? false : true;
        }

        public final int getCOLOR_DEFAULT_FROM$odeeoSdk_release() {
            return c.f73156q;
        }

        public final int getCOLOR_DEFAULT_TO$odeeoSdk_release() {
            return c.f73157r;
        }

        public final int getLINEBAR_CORNER_TRANSPARENCY$odeeoSdk_release() {
            return c.f73159t;
        }

        public final boolean getVisualizerVisibility(@NotNull AdInfo ad2) {
            String companionHtml$odeeoSdk_release;
            Intrinsics.checkNotNullParameter(ad2, "ad");
            String companionUrl$odeeoSdk_release = ad2.getCompanionUrl$odeeoSdk_release();
            return ((companionUrl$odeeoSdk_release == null || companionUrl$odeeoSdk_release.length() == 0) && ((companionHtml$odeeoSdk_release = ad2.getCompanionHtml$odeeoSdk_release()) == null || companionHtml$odeeoSdk_release.length() == 0)) ? false : true;
        }

        public final void setCOLOR_DEFAULT_TO$odeeoSdk_release(int i10) {
            c.f73157r = i10;
        }

        public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: io.odeeo.internal.l2.c$c, reason: collision with other inner class name */
    public /* synthetic */ class C0986c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f73181a;

        static {
            int[] iArr = new int[AdUnit.ActionButtonType.values().length];
            iArr[AdUnit.ActionButtonType.Mute.ordinal()] = 1;
            iArr[AdUnit.ActionButtonType.Close.ordinal()] = 2;
            f73181a = iArr;
        }
    }

    public static final class d extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c<T> f73182a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(c<T> cVar) {
            super(0);
            this.f73182a = cVar;
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m8196invoke();
            return kotlin.m.f77947a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m8196invoke() {
            this.f73182a.getSetMuteEnabled$odeeoSdk_release().invoke(Boolean.TRUE);
        }
    }

    public static final class e extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c<T> f73183a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(c<T> cVar) {
            super(0);
            this.f73183a = cVar;
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m8197invoke();
            return kotlin.m.f77947a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m8197invoke() {
            this.f73183a.getSetMuteEnabled$odeeoSdk_release().invoke(Boolean.FALSE);
        }
    }

    public static final class f extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c<T> f73184a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(c<T> cVar) {
            super(0);
            this.f73184a = cVar;
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m8198invoke();
            return kotlin.m.f77947a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m8198invoke() {
            this.f73184a.getFinishWithError$odeeoSdk_release().invoke(new io.odeeo.internal.f1.e(AdUnit.ERROR_STOPPED_CLOSEBTN, null, 2, null));
        }
    }

    public static final class g extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Activity f73185a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Activity activity) {
            super(0);
            this.f73185a = activity;
        }

        @Override // oc.a
        @NotNull
        public final Float invoke() {
            return Float.valueOf(r.f72921a.getDeviceDensityPixelScale(this.f73185a));
        }
    }

    public static final class h extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f73186a = new h();

        public h() {
            super(1);
        }

        public final void invoke(@NotNull io.odeeo.internal.f1.e it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((io.odeeo.internal.f1.e) obj);
            return kotlin.m.f77947a;
        }
    }

    public static final class i implements Transition.TransitionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f73187a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ c<T> f73188b;

        public i(boolean z10, c<T> cVar) {
            this.f73187a = z10;
            this.f73188b = cVar;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(@NotNull Transition transition) {
            Intrinsics.checkNotNullParameter(transition, "transition");
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(@NotNull Transition transition) {
            Intrinsics.checkNotNullParameter(transition, "transition");
            if (this.f73187a) {
                this.f73188b.getMuteBtn$odeeoSdk_release().setVisibility(this.f73188b.getButtonsVisibilityState$odeeoSdk_release().getMuteBtnVisibility());
                this.f73188b.getUnmuteBtn$odeeoSdk_release().setVisibility(this.f73188b.getButtonsVisibilityState$odeeoSdk_release().getUnmuteBtnVisibility());
            } else {
                c<T> cVar = this.f73188b;
                cVar.setButtonsVisibilityState$odeeoSdk_release(new a(cVar.getMuteBtn$odeeoSdk_release().getVisibility(), this.f73188b.getUnmuteBtn$odeeoSdk_release().getVisibility()));
                this.f73188b.getMuteBtn$odeeoSdk_release().setVisibility(8);
                this.f73188b.getUnmuteBtn$odeeoSdk_release().setVisibility(8);
            }
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(@NotNull Transition transition) {
            Intrinsics.checkNotNullParameter(transition, "transition");
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(@NotNull Transition transition) {
            Intrinsics.checkNotNullParameter(transition, "transition");
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(@NotNull Transition transition) {
            Intrinsics.checkNotNullParameter(transition, "transition");
        }
    }

    public static final class j implements Transition.TransitionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f73189a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ c<T> f73190b;

        public j(boolean z10, c<T> cVar) {
            this.f73189a = z10;
            this.f73190b = cVar;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(@NotNull Transition transition) {
            Intrinsics.checkNotNullParameter(transition, "transition");
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(@NotNull Transition transition) {
            Intrinsics.checkNotNullParameter(transition, "transition");
            if (this.f73189a) {
                this.f73190b.getUnmuteBtn$odeeoSdk_release().setVisibility(0);
                this.f73190b.getMuteBtn$odeeoSdk_release().setVisibility(8);
            } else {
                this.f73190b.getMuteBtn$odeeoSdk_release().setVisibility(0);
                this.f73190b.getUnmuteBtn$odeeoSdk_release().setVisibility(8);
            }
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(@NotNull Transition transition) {
            Intrinsics.checkNotNullParameter(transition, "transition");
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(@NotNull Transition transition) {
            Intrinsics.checkNotNullParameter(transition, "transition");
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(@NotNull Transition transition) {
            Intrinsics.checkNotNullParameter(transition, "transition");
        }
    }

    public static final class k extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final k f73191a = new k();

        public k() {
            super(1);
        }

        public final void invoke(boolean z10) {
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Boolean) obj).booleanValue());
            return kotlin.m.f77947a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(@NotNull Activity context, @NotNull T placementData, @NotNull x rewardedData) {
        this(context, placementData, rewardedData, null, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(placementData, "placementData");
        Intrinsics.checkNotNullParameter(rewardedData, "rewardedData");
    }

    public static final void a(c this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f73169g.onPause();
        this$0.f73165c.pause$odeeoSdk_release();
    }

    public static final void b(c this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f73169g.release();
    }

    public static final void c(c this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f73169g.onResume();
        this$0.f73165c.resume$odeeoSdk_release();
    }

    /* JADX INFO: renamed from: addActionButton-R6A4vtM$odeeoSdk_release, reason: not valid java name */
    public final void m8195addActionButtonR6A4vtM$odeeoSdk_release(@NotNull LinearLayout frame, @NotNull AdUnit.ActionButtonType actionType, float f10, @NotNull GradientDrawable backgroundDrawable, @NotNull String placementId) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(backgroundDrawable, "backgroundDrawable");
        Intrinsics.checkNotNullParameter(placementId, "placementId");
        io.odeeo.internal.i1.c cVarM8191getPlacementConfig00XPtyU = io.odeeo.internal.h1.j.f72437a.m8191getPlacementConfig00XPtyU(placementId);
        int i10 = C0986c.f73181a[actionType.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                return;
            }
            this.f73174l = Math.max(cVarM8191getPlacementConfig00XPtyU.getActionDelayMs(), f10);
            this.f73172j.setBackground(backgroundDrawable);
            this.f73172j.setVisibility(8);
            o.setDebounceClickListener$default(this.f73172j, 0L, new f(this), 1, null);
            Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.odeeo_skip_template);
            Intrinsics.checkNotNull(drawable);
            Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(context, R.d…le.odeeo_skip_template)!!");
            this.f73172j.setImageDrawable(drawable);
            this.f73172j.setAdjustViewBounds(true);
            this.f73172j.setScaleType(ImageView.ScaleType.CENTER_CROP);
            r rVar = r.f72921a;
            int iDensityPixelsToPixels = rVar.densityPixelsToPixels(getDensityPixelsToPixelScale$odeeoSdk_release(), 4);
            this.f73172j.setPadding(iDensityPixelsToPixels, iDensityPixelsToPixels, iDensityPixelsToPixels, iDensityPixelsToPixels);
            ImageButton imageButton = this.f73172j;
            float densityPixelsToPixelScale$odeeoSdk_release = getDensityPixelsToPixelScale$odeeoSdk_release();
            int i11 = f73160u;
            frame.addView(imageButton, new LinearLayout.LayoutParams(rVar.densityPixelsToPixels(densityPixelsToPixelScale$odeeoSdk_release, i11), rVar.densityPixelsToPixels(getDensityPixelsToPixelScale$odeeoSdk_release(), i11)));
            return;
        }
        this.f73174l = Math.max(cVarM8191getPlacementConfig00XPtyU.getActionDelayMs(), f10);
        this.f73171i.setBackground(backgroundDrawable);
        this.f73171i.setVisibility(8);
        o.setDebounceClickListener$default(this.f73171i, 0L, new d(this), 1, null);
        Drawable drawable2 = ContextCompat.getDrawable(getContext(), R.drawable.odeeo_mute_template);
        Intrinsics.checkNotNull(drawable2);
        Intrinsics.checkNotNullExpressionValue(drawable2, "getDrawable(context, R.d…le.odeeo_mute_template)!!");
        this.f73171i.setImageDrawable(drawable2);
        this.f73171i.setAdjustViewBounds(true);
        ImageButton imageButton2 = this.f73171i;
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        imageButton2.setScaleType(scaleType);
        r rVar2 = r.f72921a;
        int iDensityPixelsToPixels2 = rVar2.densityPixelsToPixels(getDensityPixelsToPixelScale$odeeoSdk_release(), 4);
        this.f73171i.setPadding(iDensityPixelsToPixels2, iDensityPixelsToPixels2, iDensityPixelsToPixels2, iDensityPixelsToPixels2);
        ImageButton imageButton3 = this.f73171i;
        float densityPixelsToPixelScale$odeeoSdk_release2 = getDensityPixelsToPixelScale$odeeoSdk_release();
        int i12 = f73160u;
        frame.addView(imageButton3, new LinearLayout.LayoutParams(rVar2.densityPixelsToPixels(densityPixelsToPixelScale$odeeoSdk_release2, i12), rVar2.densityPixelsToPixels(getDensityPixelsToPixelScale$odeeoSdk_release(), i12)));
        this.f73170h.setBackground(backgroundDrawable);
        this.f73170h.setVisibility(8);
        o.setDebounceClickListener$default(this.f73170h, 0L, new e(this), 1, null);
        Drawable drawable3 = ContextCompat.getDrawable(getContext(), R.drawable.odeeo_unmute_template);
        Intrinsics.checkNotNull(drawable3);
        Intrinsics.checkNotNullExpressionValue(drawable3, "getDrawable(context, R.d….odeeo_unmute_template)!!");
        this.f73170h.setImageDrawable(drawable3);
        this.f73170h.setAdjustViewBounds(true);
        this.f73170h.setScaleType(scaleType);
        this.f73170h.setPadding(iDensityPixelsToPixels2, iDensityPixelsToPixels2, iDensityPixelsToPixels2, iDensityPixelsToPixels2);
        frame.addView(this.f73170h, new LinearLayout.LayoutParams(rVar2.densityPixelsToPixels(getDensityPixelsToPixelScale$odeeoSdk_release(), i12), rVar2.densityPixelsToPixels(getDensityPixelsToPixelScale$odeeoSdk_release(), i12)));
    }

    public final float getActionButtonDelayMillis$odeeoSdk_release() {
        return this.f73174l;
    }

    @NotNull
    public abstract AdPosition getAdPosition$odeeoSdk_release();

    @NotNull
    public final a getButtonsVisibilityState$odeeoSdk_release() {
        return this.f73177o;
    }

    public final float getDensityPixelsToPixelScale$odeeoSdk_release() {
        return ((Number) this.f73173k.getValue()).floatValue();
    }

    @NotNull
    public final oc.l getFinishWithError$odeeoSdk_release() {
        return this.f73176n;
    }

    @NotNull
    public final io.odeeo.internal.l2.g getLineBarVisualizer$odeeoSdk_release() {
        return this.f73165c;
    }

    @NotNull
    public final ImageButton getMuteBtn$odeeoSdk_release() {
        return this.f73171i;
    }

    @NotNull
    public final T getPlacementData$odeeoSdk_release() {
        return this.f73163a;
    }

    @NotNull
    public final x getRewardedData() {
        return this.f73164b;
    }

    @NotNull
    public final oc.l getSetMuteEnabled$odeeoSdk_release() {
        return this.f73175m;
    }

    @NotNull
    public final ImageButton getSkipBtn$odeeoSdk_release() {
        return this.f73172j;
    }

    @NotNull
    public final ImageButton getUnmuteBtn$odeeoSdk_release() {
        return this.f73170h;
    }

    @NotNull
    public final v getWebView$odeeoSdk_release() {
        return this.f73169g;
    }

    public final void pause$odeeoSdk_release() {
        post(new Runnable() { // from class: ob.c
            @Override // java.lang.Runnable
            public final void run() {
                io.odeeo.internal.l2.c.a(this.f80119a);
            }
        });
    }

    public final void release$odeeoSdk_release() {
        post(new Runnable() { // from class: ob.b
            @Override // java.lang.Runnable
            public final void run() {
                io.odeeo.internal.l2.c.b(this.f80118a);
            }
        });
    }

    public final void resume$odeeoSdk_release() {
        post(new Runnable() { // from class: ob.a
            @Override // java.lang.Runnable
            public final void run() {
                io.odeeo.internal.l2.c.c(this.f80117a);
            }
        });
    }

    public final void setActionButtonDelayMillis$odeeoSdk_release(float f10) {
        this.f73174l = f10;
    }

    public final void setButtonsVisibilityState$odeeoSdk_release(@NotNull a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.f73177o = aVar;
    }

    public final void setButtonsVisible$odeeoSdk_release(boolean z10) {
        Fade fade = new Fade();
        fade.setDuration(400L);
        fade.addTarget(getMuteBtn$odeeoSdk_release());
        Fade fade2 = new Fade();
        fade2.setDuration(400L);
        fade2.addTarget(getUnmuteBtn$odeeoSdk_release());
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.setOrdering(0);
        transitionSet.addTransition(fade);
        transitionSet.addTransition(fade2);
        fade.addListener(new i(z10, this));
        TransitionManager.beginDelayedTransition(this, transitionSet);
    }

    public final void setFinishWithError$odeeoSdk_release(@NotNull oc.l lVar) {
        Intrinsics.checkNotNullParameter(lVar, "<set-?>");
        this.f73176n = lVar;
    }

    public final void setMuteBtn$odeeoSdk_release(@NotNull ImageButton imageButton) {
        Intrinsics.checkNotNullParameter(imageButton, "<set-?>");
        this.f73171i = imageButton;
    }

    public final void setMuteButtonEnabled(boolean z10) {
        Fade fade = new Fade();
        fade.setDuration(400L);
        fade.addTarget(this.f73171i);
        Fade fade2 = new Fade();
        fade2.setDuration(400L);
        fade2.addTarget(this.f73170h);
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.setOrdering(0);
        transitionSet.addTransition(fade);
        transitionSet.addTransition(fade2);
        fade2.addListener(new j(z10, this));
        TransitionManager.beginDelayedTransition(this, transitionSet);
        if (z10) {
            this.f73170h.setVisibility(0);
            this.f73171i.setVisibility(8);
        } else {
            this.f73171i.setVisibility(0);
            this.f73170h.setVisibility(8);
        }
    }

    public final void setPlacementData$odeeoSdk_release(@NotNull T t10) {
        Intrinsics.checkNotNullParameter(t10, "<set-?>");
        this.f73163a = t10;
    }

    public final void setSetMuteEnabled$odeeoSdk_release(@NotNull oc.l lVar) {
        Intrinsics.checkNotNullParameter(lVar, "<set-?>");
        this.f73175m = lVar;
    }

    public final void setSkipBtn$odeeoSdk_release(@NotNull ImageButton imageButton) {
        Intrinsics.checkNotNullParameter(imageButton, "<set-?>");
        this.f73172j = imageButton;
    }

    public final void setUnmuteBtn$odeeoSdk_release(@NotNull ImageButton imageButton) {
        Intrinsics.checkNotNullParameter(imageButton, "<set-?>");
        this.f73170h = imageButton;
    }

    public final void setVisualizationColor(int i10, int i11, int i12) {
        this.f73166d = i10;
        this.f73167e = i11;
        this.f73168f = i12;
        this.f73169g.setAudioOnlyVisualizerColor(i10);
        this.f73169g.setGradientBackgroundColor(i11, i12);
    }

    public void timerTick(int i10, long j10) {
        this.f73165c.invalidate();
    }

    public final void turnOnSkipButton() {
        Fade fade = new Fade();
        fade.setDuration(400L);
        fade.addTarget(this.f73172j);
        TransitionManager.beginDelayedTransition(this, fade);
        this.f73172j.setVisibility(0);
    }

    public /* synthetic */ c(Activity activity, w wVar, x xVar, AttributeSet attributeSet, int i10, kotlin.jvm.internal.l lVar) {
        this(activity, wVar, xVar, (i10 & 8) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull Activity context, @NotNull T placementData, @NotNull x rewardedData, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(placementData, "placementData");
        Intrinsics.checkNotNullParameter(rewardedData, "rewardedData");
        this.f73163a = placementData;
        this.f73164b = rewardedData;
        this.f73165c = new io.odeeo.internal.l2.g(context);
        this.f73166d = -1;
        this.f73167e = f73156q;
        this.f73168f = f73157r;
        this.f73169g = new v(context, null, 0, null, null, 30, null);
        this.f73170h = new ImageButton(context);
        this.f73171i = new ImageButton(context);
        this.f73172j = new ImageButton(context);
        this.f73173k = kotlin.g.lazy(new g(context));
        this.f73174l = 5000.0f;
        this.f73175m = k.f73191a;
        this.f73176n = h.f73186a;
        int i10 = 0;
        this.f73177o = new a(i10, i10, 3, null);
    }

    @NotNull
    public final TextView a(@NotNull FrameLayout frame, @NotNull FrameLayout.LayoutParams layoutParams, boolean z10) {
        float[] fArr;
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        float fDensityPixelsToPixels = r.f72921a.densityPixelsToPixels(getDensityPixelsToPixelScale$odeeoSdk_release(), 2);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(ViewCompat.MEASURED_STATE_MASK);
        gradientDrawable.setAlpha(f73161v);
        if (z10) {
            fArr = new float[]{0.0f, 0.0f, fDensityPixelsToPixels, fDensityPixelsToPixels, fDensityPixelsToPixels, fDensityPixelsToPixels, 0.0f, 0.0f};
        } else {
            fArr = new float[]{fDensityPixelsToPixels, fDensityPixelsToPixels, 0.0f, 0.0f, 0.0f, 0.0f, fDensityPixelsToPixels, fDensityPixelsToPixels};
        }
        gradientDrawable.setCornerRadii(fArr);
        TextView textView = new TextView(this.f73169g.getContext());
        textView.setTextSize(1, f73162w);
        textView.setText("AD");
        textView.setTypeface(null, 1);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setBackground(gradientDrawable);
        textView.getPaint().setFakeBoldText(true);
        textView.setLetterSpacing(0.05f);
        frame.addView(textView, layoutParams);
        return textView;
    }

    public final void a(@NotNull GradientDrawable backgroundDrawable) {
        Intrinsics.checkNotNullParameter(backgroundDrawable, "backgroundDrawable");
        if (this.f73169g.getAdInfo().getVisualiserEnabled$odeeoSdk_release()) {
            this.f73165c.setLines(3);
            this.f73165c.setWidth(2);
            this.f73165c.setSpace(1);
            this.f73165c.setLength(10);
            backgroundDrawable.setAlpha(f73159t);
            this.f73165c.setBackground(backgroundDrawable);
        }
    }
}
