package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.fullscreen;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.OnBackPressedDispatcherKt;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C3845a;
import java.lang.ref.WeakReference;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.m;
import kotlinx.coroutines.flow.u;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class FullscreenWebviewActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f50741q = new a(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f50742r = 8;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f50743s = "FullscreenWebviewActivity";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static WeakReference f50744t = new WeakReference(null);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static WeakReference f50745u = new WeakReference(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static m f50746v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static m f50747w;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public OnBackPressedCallback f50748p;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        public final void a(@NotNull Context context, @NotNull m isAdDisplayingEvent, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.a webviewAd, @NotNull m isAdForciblyClosed) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(isAdDisplayingEvent, "isAdDisplayingEvent");
            Intrinsics.checkNotNullParameter(webviewAd, "webviewAd");
            Intrinsics.checkNotNullParameter(isAdForciblyClosed, "isAdForciblyClosed");
            a aVar = FullscreenWebviewActivity.f50741q;
            FullscreenWebviewActivity.f50744t = new WeakReference(webviewAd);
            FullscreenWebviewActivity.f50746v = isAdDisplayingEvent;
            FullscreenWebviewActivity.f50747w = isAdForciblyClosed;
            Intent intent = new Intent(context, (Class<?>) FullscreenWebviewActivity.class);
            intent.setFlags(268435456);
            context.startActivity(intent);
        }

        public a() {
        }

        public final void a() {
            FullscreenWebviewActivity.f50744t.clear();
            m mVar = FullscreenWebviewActivity.f50746v;
            if (mVar != null) {
                mVar.setValue(Boolean.FALSE);
            }
            FullscreenWebviewActivity.f50746v = null;
            FullscreenWebviewActivity fullscreenWebviewActivity = (FullscreenWebviewActivity) FullscreenWebviewActivity.f50745u.get();
            if (fullscreenWebviewActivity != null && !fullscreenWebviewActivity.isFinishing() && !fullscreenWebviewActivity.isDestroyed()) {
                fullscreenWebviewActivity.finish();
            }
            FullscreenWebviewActivity.f50745u.clear();
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f50749a;

        static {
            int[] iArr = new int[com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.a.values().length];
            try {
                iArr[com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.a.f50530b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.a.f50531c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.a.f50532e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f50749a = iArr;
        }
    }

    public /* synthetic */ class c extends AdaptedFunctionReference implements p {
        public c(Object obj) {
            super(2, obj, FullscreenWebviewActivity.class, "setOrientation", "setOrientation(Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/internal/templates/ad/orientation/OrientationSettings;)V", 4);
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.b bVar, jc.c<? super kotlin.m> cVar) {
            return FullscreenWebviewActivity.b((FullscreenWebviewActivity) this.receiver, bVar, cVar);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        OnBackPressedDispatcher onBackPressedDispatcher = getOnBackPressedDispatcher();
        Intrinsics.checkNotNullExpressionValue(onBackPressedDispatcher, "<get-onBackPressedDispatcher>(...)");
        this.f50748p = OnBackPressedDispatcherKt.addCallback$default(onBackPressedDispatcher, this, false, new oc.l() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.fullscreen.a
            @Override // oc.l
            public final Object invoke(Object obj) {
                return FullscreenWebviewActivity.a((OnBackPressedCallback) obj);
            }
        }, 2, null);
        f50745u = new WeakReference(this);
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.a aVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.a) f50744t.get();
        if (aVar == null) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, f50743s, "WebviewAd is null, something went wrong", null, false, 12, null);
            finish();
            return;
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.b bVarP = aVar.p();
        if (bVarP.getParent() != null) {
            ViewParent parent = bVarP.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeView(bVarP);
        }
        setContentView(bVarP);
        m mVar = f50746v;
        if (mVar != null) {
            mVar.setValue(Boolean.TRUE);
        }
        a(aVar);
        C3845a.a(this);
        a(this, aVar.x(), null, 2, null);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m mVar = f50747w;
        if (mVar != null) {
            mVar.setValue(Boolean.TRUE);
        }
        f50747w = null;
        OnBackPressedCallback onBackPressedCallback = this.f50748p;
        if (onBackPressedCallback != null && onBackPressedCallback.isEnabled()) {
            onBackPressedCallback.remove();
        }
        f50741q.a();
    }

    public static final /* synthetic */ Object b(FullscreenWebviewActivity fullscreenWebviewActivity, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.b bVar, jc.c cVar) {
        fullscreenWebviewActivity.a(bVar);
        return kotlin.m.f77947a;
    }

    public static /* synthetic */ void a(FullscreenWebviewActivity fullscreenWebviewActivity, u uVar, s sVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            sVar = CoroutineScopeKt.CoroutineScope(com.moloco.sdk.internal.scheduling.b.a().getMain());
        }
        fullscreenWebviewActivity.a(uVar, sVar);
    }

    public final void a(u uVar, s sVar) {
        a((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.b) uVar.getValue());
        FlowKt.launchIn(FlowKt.onEach(uVar, new c(this)), sVar);
    }

    public final void a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.b bVar) {
        if (bVar.d() == com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.a.f50532e) {
            MolocoLogger.debug$default(MolocoLogger.INSTANCE, f50743s, "Orientation is none, not setting requested orientation", false, 4, null);
            return;
        }
        Integer numA = a(bVar.d());
        if (numA != null) {
            setRequestedOrientation(numA.intValue());
        }
    }

    public final Integer a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.a aVar) {
        int i10 = b.f50749a[aVar.ordinal()];
        if (i10 == 1) {
            return 1;
        }
        if (i10 == 2) {
            return 0;
        }
        if (i10 == 3) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final kotlin.m a(OnBackPressedCallback addCallback) {
        Intrinsics.checkNotNullParameter(addCallback, "$this$addCallback");
        MolocoLogger.debug$default(MolocoLogger.INSTANCE, f50743s, "Back press detected, but disabled", false, 4, null);
        return kotlin.m.f77947a;
    }

    public final void a(final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.a aVar) {
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.b bVarP = aVar.p();
        aVar.s().a();
        LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(bVarP);
        Lifecycle lifecycle = lifecycleOwner != null ? lifecycleOwner.getLifecycle() : null;
        if (lifecycle != null) {
            lifecycle.addObserver(new DefaultLifecycleObserver() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.fullscreen.FullscreenWebviewActivity$subscribeWebviewBridgeToLifecycleEvents$1$1
                @Override // androidx.lifecycle.DefaultLifecycleObserver
                public void onPause(LifecycleOwner owner) {
                    Intrinsics.checkNotNullParameter(owner, "owner");
                    super.onPause(owner);
                    FullscreenWebviewActivity fullscreenWebviewActivity = this.f50750a;
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.a aVar2 = aVar;
                    if (fullscreenWebviewActivity.isFinishing() || fullscreenWebviewActivity.isDestroyed()) {
                        return;
                    }
                    aVar2.s().a(false);
                }

                @Override // androidx.lifecycle.DefaultLifecycleObserver
                public void onResume(LifecycleOwner owner) {
                    Intrinsics.checkNotNullParameter(owner, "owner");
                    super.onResume(owner);
                    aVar.s().a(true);
                }
            });
        }
    }
}
