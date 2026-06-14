package io.odeeo.internal.l2;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import androidx.annotation.VisibleForTesting;
import androidx.compose.material.MenuKt;
import androidx.core.view.ViewCompat;
import io.odeeo.internal.k2.c0;
import io.odeeo.internal.k2.q;
import io.odeeo.internal.k2.r;
import io.odeeo.sdk.AdPosition;
import io.odeeo.sdk.AdUnit;
import io.odeeo.sdk.OdeeoSDK;
import io.odeeo.sdk.R;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.x1.l f73221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.h1.a f73222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public View f73223c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public PopupWindow f73224d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public oc.l f73225e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f73226f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final kotlinx.coroutines.flow.m f73227g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final kotlinx.coroutines.flow.m f73228h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final kotlinx.coroutines.flow.e f73229i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final s f73230j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final q f73231k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public oc.a f73232l;

    public static final class a extends Lambda implements oc.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ io.odeeo.internal.l2.c<?> f73234b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(io.odeeo.internal.l2.c<?> cVar) {
            super(0);
            this.f73234b = cVar;
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m8200invoke();
            return kotlin.m.f77947a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m8200invoke() {
            i.this.dismiss(AdUnit.CloseReason.UserCancel);
            this.f73234b.getFinishWithError$odeeoSdk_release().invoke(new io.odeeo.internal.f1.e(AdUnit.ERROR_STOPPED_CLOSEBTN, null, 2, null));
        }
    }

    public static final class b extends Lambda implements oc.a {
        public b() {
            super(0);
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m8201invoke();
            return kotlin.m.f77947a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m8201invoke() {
            i.this.dismiss(AdUnit.CloseReason.VolumeChanged);
        }
    }

    public static final class c extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ io.odeeo.sdk.e f73236a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ i f73237b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ io.odeeo.internal.l2.c<?> f73238c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(io.odeeo.sdk.e eVar, i iVar, io.odeeo.internal.l2.c<?> cVar) {
            super(0);
            this.f73236a = eVar;
            this.f73237b = iVar;
            this.f73238c = cVar;
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m8202invoke();
            return kotlin.m.f77947a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m8202invoke() {
            this.f73236a.setMinimRewardVolumeLevel();
            this.f73237b.dismiss(AdUnit.CloseReason.VolumeChanged);
            if (!((Boolean) this.f73236a.getCheckIsCovered$odeeoSdk_release().invoke()).booleanValue() && this.f73236a.resumePlayer$odeeoSdk_release()) {
                this.f73238c.resume$odeeoSdk_release();
            }
            this.f73238c.setVisibility(0);
        }
    }

    public static final class d extends Lambda implements oc.a {

        @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.view.LowVolumePopup$countdownTimer$1$1", f = "LowVolumePopup.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements oc.p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f73240a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ i f73241b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(i iVar, jc.c<? super a> cVar) {
                super(2, cVar);
                this.f73241b = iVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
                return new a(this.f73241b, cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.f73240a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.f73241b.dismiss(AdUnit.CloseReason.RewardedPopupTimeout);
                return kotlin.m.f77947a;
            }

            @Override // oc.p
            @Nullable
            public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
                return ((a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }
        }

        public d() {
            super(0);
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m8203invoke();
            return kotlin.m.f77947a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m8203invoke() {
            BuildersKt__Builders_commonKt.launch$default(i.this.f73230j, OdeeoSDK.INSTANCE.getODEEO_MAIN_THREAD_DISPATCHER$odeeoSdk_release(), null, new a(i.this, null), 2, null);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.view.LowVolumePopup$countdownTimerIsPausedFlow$1", f = "LowVolumePopup.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class e extends SuspendLambda implements oc.q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f73242a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ boolean f73243b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ boolean f73244c;

        public e(jc.c<? super e> cVar) {
            super(3, cVar);
        }

        @Override // oc.q
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke(((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), (jc.c<? super Boolean>) obj3);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f73242a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(this.f73243b || !this.f73244c);
        }

        @Nullable
        public final Object invoke(boolean z10, boolean z11, @Nullable jc.c<? super Boolean> cVar) {
            e eVar = new e(cVar);
            eVar.f73243b = z10;
            eVar.f73244c = z11;
            return eVar.invokeSuspend(kotlin.m.f77947a);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.view.LowVolumePopup$countdownTimerIsPausedFlow$2", f = "LowVolumePopup.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class f extends SuspendLambda implements oc.q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f73245a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ boolean f73246b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ boolean f73247c;

        public f(jc.c<? super f> cVar) {
            super(3, cVar);
        }

        @Override // oc.q
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke(((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), (jc.c<? super Boolean>) obj3);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f73245a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(this.f73246b || this.f73247c);
        }

        @Nullable
        public final Object invoke(boolean z10, boolean z11, @Nullable jc.c<? super Boolean> cVar) {
            f fVar = new f(cVar);
            fVar.f73246b = z10;
            fVar.f73247c = z11;
            return fVar.invokeSuspend(kotlin.m.f77947a);
        }
    }

    public static final class g extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f73248a = new g();

        public g() {
            super(1);
        }

        public final void invoke(@NotNull AdUnit.CloseReason it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((AdUnit.CloseReason) obj);
            return kotlin.m.f77947a;
        }
    }

    public static final class h extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f73249a = new h();

        public h() {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m8204invoke() {
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m8204invoke();
            return kotlin.m.f77947a;
        }
    }

    public i(@NotNull io.odeeo.internal.x1.l imageController, @NotNull io.odeeo.internal.h1.a configManager) {
        Intrinsics.checkNotNullParameter(imageController, "imageController");
        Intrinsics.checkNotNullParameter(configManager, "configManager");
        this.f73221a = imageController;
        this.f73222b = configManager;
        this.f73225e = g.f73248a;
        this.f73226f = -1;
        Boolean bool = Boolean.FALSE;
        kotlinx.coroutines.flow.m mVarMutableStateFlow = StateFlowKt.MutableStateFlow(bool);
        this.f73227g = mVarMutableStateFlow;
        kotlinx.coroutines.flow.m mVarMutableStateFlow2 = StateFlowKt.MutableStateFlow(bool);
        this.f73228h = mVarMutableStateFlow2;
        OdeeoSDK odeeoSDK = OdeeoSDK.INSTANCE;
        kotlinx.coroutines.flow.e eVarFlowCombine = FlowKt.flowCombine(FlowKt.flowCombine(odeeoSDK.isPausedFlow$odeeoSdk_release(), mVarMutableStateFlow, new e(null)), mVarMutableStateFlow2, new f(null));
        this.f73229i = eVarFlowCombine;
        s sVarCoroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(odeeoSDK.getODEEO_MAIN_THREAD_DISPATCHER$odeeoSdk_release()));
        this.f73230j = sVarCoroutineScope;
        this.f73231k = new q(configManager.getGlobalConfig().getRewardPopupTimeoutMs(), 0L, eVarFlowCombine, sVarCoroutineScope, new d(), 2, null);
        this.f73232l = h.f73249a;
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getCountdownTimerIsPausedFlow$odeeoSdk_release$annotations() {
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void get_isShowed$odeeoSdk_release$annotations() {
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void get_isSuspended$odeeoSdk_release$annotations() {
    }

    public final void buildView(@NotNull io.odeeo.internal.l2.c<?> adView, @NotNull io.odeeo.sdk.e audioAd) {
        Intrinsics.checkNotNullParameter(adView, "adView");
        Intrinsics.checkNotNullParameter(audioAd, "audioAd");
        FrameLayout frameLayout = new FrameLayout(adView.getContext());
        frameLayout.setBackground(new ColorDrawable(0));
        frameLayout.setSystemUiVisibility(adView.getPlacementData$odeeoSdk_release().getWindowFlags());
        frameLayout.setVisibility(0);
        AdUnit.PopUpType popupType = adView.getRewardedData().getPopupType();
        AdUnit.PopUpType popUpType = AdUnit.PopUpType.IconPopUp;
        View viewInflate = LayoutInflater.from(adView.getContext()).inflate(popupType == popUpType ? R.layout.skip_reward_btn_icon : R.layout.skip_reward_btn_banner, (ViewGroup) null, false);
        this.f73223c = viewInflate;
        Intrinsics.checkNotNull(viewInflate);
        viewInflate.setVisibility(8);
        View view = this.f73223c;
        Intrinsics.checkNotNull(view);
        o.setDebounceClickListener$default(view, 0L, new a(adView), 1, null);
        ImageView imageView = new ImageView(adView.getContext());
        r rVar = r.f72921a;
        int iDensityPixelsToPixels = rVar.densityPixelsToPixels(adView.getDensityPixelsToPixelScale$odeeoSdk_release(), imageView.getMinimumWidth());
        int iDensityPixelsToPixels2 = rVar.densityPixelsToPixels(adView.getDensityPixelsToPixelScale$odeeoSdk_release(), imageView.getMinimumHeight());
        AdUnit.PopUpType popupType2 = adView.getRewardedData().getPopupType();
        AdUnit.PopUpType popUpType2 = AdUnit.PopUpType.BannerPopUp;
        if (popupType2 == popUpType2) {
            this.f73221a.showImage(this.f73222b.getGlobalConfig().getRewardEndlevelPopup(), imageView, R.drawable.endlevel_popup, audioAd.getViewModel$odeeoSdk_release().getLifecycleOwner(), adView.getRewardedData().getPopupType());
            iDensityPixelsToPixels = rVar.densityPixelsToPixels(adView.getDensityPixelsToPixelScale$odeeoSdk_release(), 320);
            iDensityPixelsToPixels2 = rVar.densityPixelsToPixels(adView.getDensityPixelsToPixelScale$odeeoSdk_release(), 50);
            adView.getRewardedData().setXOffset(0);
            adView.getRewardedData().setYOffset(0);
        } else if (adView.getRewardedData().getPopupType() == popUpType) {
            this.f73221a.showImage(this.f73222b.getGlobalConfig().getRewardInlevelPopup(), imageView, R.drawable.icon_popup_bckg, audioAd.getViewModel$odeeoSdk_release().getLifecycleOwner(), adView.getRewardedData().getPopupType());
            int iDensityPixelsToPixels3 = rVar.densityPixelsToPixels(adView.getDensityPixelsToPixelScale$odeeoSdk_release(), MenuKt.InTransitionDuration);
            iDensityPixelsToPixels2 = rVar.densityPixelsToPixels(adView.getDensityPixelsToPixelScale$odeeoSdk_release(), MenuKt.InTransitionDuration);
            iDensityPixelsToPixels = iDensityPixelsToPixels3;
        }
        this.f73232l = new b();
        o.setDebounceClickListener$default(imageView, 0L, new c(audioAd, this, adView), 1, null);
        frameLayout.addView(imageView);
        frameLayout.addView(this.f73223c, new FrameLayout.LayoutParams(-2, adView.getRewardedData().getPopupType() == popUpType2 ? -1 : -2, 5));
        boolean z10 = !this.f73222b.getAppConfig().getAllowUnsafeZone() || adView.getRewardedData().getPopupType() == popUpType2;
        PopupWindow popupWindow = new PopupWindow(frameLayout, iDensityPixelsToPixels, iDensityPixelsToPixels2);
        this.f73224d = popupWindow;
        View contentView = popupWindow.getContentView();
        if (contentView != null) {
            contentView.setSystemUiVisibility(adView.getPlacementData$odeeoSdk_release().getWindowFlags());
        }
        rVar.setPopUpWindowLayoutType(this.f73224d, 1002);
        PopupWindow popupWindow2 = this.f73224d;
        if (popupWindow2 != null) {
            popupWindow2.setTouchable(true);
        }
        PopupWindow popupWindow3 = this.f73224d;
        if (popupWindow3 == null) {
            return;
        }
        popupWindow3.setClippingEnabled(z10);
    }

    public final void dismiss(@NotNull AdUnit.CloseReason closeReason) {
        Intrinsics.checkNotNullParameter(closeReason, "closeReason");
        if (Intrinsics.areEqual(isShowing(), Boolean.TRUE)) {
            this.f73225e.invoke(closeReason);
        }
        this.f73227g.setValue(Boolean.FALSE);
        PopupWindow popupWindow = this.f73224d;
        if (popupWindow == null) {
            return;
        }
        popupWindow.dismiss();
    }

    @NotNull
    public final kotlinx.coroutines.flow.e getCountdownTimerIsPausedFlow$odeeoSdk_release() {
        return this.f73229i;
    }

    @NotNull
    public final oc.l getDismissed$odeeoSdk_release() {
        return this.f73225e;
    }

    @NotNull
    public final io.odeeo.internal.x1.l getImageController() {
        return this.f73221a;
    }

    @NotNull
    public final oc.a getOnClose() {
        return this.f73232l;
    }

    @Nullable
    public final PopupWindow getPopUp$odeeoSdk_release() {
        return this.f73224d;
    }

    @Nullable
    public final View getSkipBtn$odeeoSdk_release() {
        return this.f73223c;
    }

    public final int getXPopupOffset$odeeoSdk_release(@NotNull io.odeeo.internal.l2.c<?> adView, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(adView, "adView");
        Intrinsics.checkNotNullParameter(context, "context");
        return io.odeeo.internal.k2.s.dpToPx(adView.getRewardedData().isPositionSet() ? adView.getRewardedData().getXOffset() : adView.getPlacementData$odeeoSdk_release().getX(), context);
    }

    public final int getYPopupOffset$odeeoSdk_release(@NotNull io.odeeo.internal.l2.c<?> adView, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(adView, "adView");
        Intrinsics.checkNotNullParameter(context, "context");
        return io.odeeo.internal.k2.s.dpToPx(adView.getRewardedData().isPositionSet() ? adView.getRewardedData().getYOffset() : adView.getPlacementData$odeeoSdk_release().getY(), context);
    }

    @NotNull
    public final kotlinx.coroutines.flow.m get_isShowed$odeeoSdk_release() {
        return this.f73227g;
    }

    @NotNull
    public final kotlinx.coroutines.flow.m get_isSuspended$odeeoSdk_release() {
        return this.f73228h;
    }

    @Nullable
    public final Boolean isShowing() {
        PopupWindow popupWindow = this.f73224d;
        if (popupWindow == null) {
            return null;
        }
        return Boolean.valueOf(popupWindow.isShowing());
    }

    public final void release() {
        this.f73231k.cancel();
        CoroutineScopeKt.cancel$default(this.f73230j, null, 1, null);
    }

    public final void resumePopup() {
        if (this.f73226f == 0) {
            PopupWindow popupWindow = this.f73224d;
            View contentView = popupWindow == null ? null : popupWindow.getContentView();
            if (contentView != null) {
                contentView.setVisibility(0);
            }
        }
        this.f73228h.setValue(Boolean.FALSE);
    }

    public final void setDismissed$odeeoSdk_release(@NotNull oc.l lVar) {
        Intrinsics.checkNotNullParameter(lVar, "<set-?>");
        this.f73225e = lVar;
    }

    public final void setOnClose(@NotNull oc.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.f73232l = aVar;
    }

    public final void setPopUp$odeeoSdk_release(@Nullable PopupWindow popupWindow) {
        this.f73224d = popupWindow;
    }

    public final void setSkipBtn$odeeoSdk_release(@Nullable View view) {
        this.f73223c = view;
    }

    public final void show(boolean z10, @NotNull io.odeeo.internal.l2.c<?> adView, @NotNull View rootView, @NotNull AdPosition adPosition) {
        int width;
        int height;
        Intrinsics.checkNotNullParameter(adView, "adView");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(adPosition, "adPosition");
        View view = this.f73223c;
        if (view != null) {
            view.setVisibility(!z10 ? 0 : 8);
        }
        PopupWindow popupWindow = this.f73224d;
        if (popupWindow != null) {
            Intrinsics.checkNotNull(popupWindow);
            width = popupWindow.getWidth();
        } else {
            width = adView.getWidth();
        }
        int i10 = width;
        PopupWindow popupWindow2 = this.f73224d;
        if (popupWindow2 != null) {
            Intrinsics.checkNotNull(popupWindow2);
            height = popupWindow2.getHeight();
        } else {
            height = adView.getHeight();
        }
        int i11 = height;
        boolean allowUnsafeZone = this.f73222b.getAppConfig().getAllowUnsafeZone();
        int width2 = rootView.getWidth();
        int height2 = rootView.getHeight();
        Context context = rootView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "rootView.context");
        int xPopupOffset$odeeoSdk_release = getXPopupOffset$odeeoSdk_release(adView, context);
        Context context2 = rootView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "rootView.context");
        Pair<Integer, Integer> pairPositionByAdPosition = c0.positionByAdPosition(width2, height2, i10, i11, adPosition, xPopupOffset$odeeoSdk_release, getYPopupOffset$odeeoSdk_release(adView, context2), ViewCompat.getRootWindowInsets(rootView), allowUnsafeZone);
        int iIntValue = pairPositionByAdPosition.component1().intValue();
        int iIntValue2 = pairPositionByAdPosition.component2().intValue();
        PopupWindow popupWindow3 = this.f73224d;
        if (popupWindow3 != null) {
            popupWindow3.showAtLocation(rootView, 0, iIntValue, iIntValue2);
        }
        this.f73227g.setValue(Boolean.TRUE);
    }

    public final void suspendPopup() {
        View contentView;
        PopupWindow popupWindow = this.f73224d;
        this.f73226f = (popupWindow == null || (contentView = popupWindow.getContentView()) == null) ? 8 : contentView.getVisibility();
        PopupWindow popupWindow2 = this.f73224d;
        View contentView2 = popupWindow2 == null ? null : popupWindow2.getContentView();
        if (contentView2 != null) {
            contentView2.setVisibility(8);
        }
        this.f73228h.setValue(Boolean.TRUE);
    }
}
