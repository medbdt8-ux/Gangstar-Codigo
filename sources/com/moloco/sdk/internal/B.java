package com.moloco.sdk.internal;

import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryController;
import androidx.savedstate.SavedStateRegistryOwner;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class B implements a, LifecycleOwner, SavedStateRegistryOwner {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f47873c = new b(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f47874e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LifecycleRegistry f47875a = new LifecycleRegistry(this);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SavedStateRegistryController f47876b = SavedStateRegistryController.Companion.create(this);

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
            this();
        }

        public b() {
        }
    }

    public static final class c implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f47877a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ B f47878b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ View f47879c;

        public c(View view, B b10, View view2) {
            this.f47877a = view;
            this.f47878b = b10;
            this.f47879c = view2;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.f47877a.removeOnAttachStateChangeListener(this);
            this.f47878b.f(this.f47879c);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "view");
        }
    }

    @Override // com.moloco.sdk.internal.a
    public void b(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View rootView = view.getRootView();
        if (rootView == null) {
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "ViewLifecycleOwner", "RootView is absent, skipping", null, false, 12, null);
            return;
        }
        if (Intrinsics.areEqual(ViewTreeSavedStateRegistryOwner.get(rootView), this)) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "ViewLifecycleOwner", "Removing ViewTreeSavedStateRegistryOwner", null, false, 12, null);
            ViewTreeSavedStateRegistryOwner.set(rootView, null);
        }
        if (e(rootView)) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "ViewLifecycleOwner", "Removing ViewTreeLifecycleOwner", null, false, 12, null);
            ViewTreeLifecycleOwner.set(rootView, null);
        }
    }

    @Override // com.moloco.sdk.internal.a
    public void c(@NotNull View view) {
        Object objM8231constructorimpl;
        Intrinsics.checkNotNullParameter(view, "view");
        View rootView = view.getRootView();
        Intrinsics.checkNotNull(rootView);
        if (e(rootView)) {
            try {
                Result.a aVar = Result.f77513a;
                this.f47875a.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
                objM8231constructorimpl = Result.m8231constructorimpl(kotlin.m.f77947a);
            } catch (Throwable th) {
                Result.a aVar2 = Result.f77513a;
                objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
            }
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "ViewLifecycleOwner", "lifecycle pause success " + Result.m8237isSuccessimpl(objM8231constructorimpl), Result.m8234exceptionOrNullimpl(objM8231constructorimpl), false, 8, null);
        }
    }

    @Override // com.moloco.sdk.internal.a
    public void d(@NotNull View view) {
        Object objM8231constructorimpl;
        Intrinsics.checkNotNullParameter(view, "view");
        View rootView = view.getRootView();
        Intrinsics.checkNotNull(rootView);
        if (e(rootView)) {
            try {
                Result.a aVar = Result.f77513a;
                this.f47875a.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
                objM8231constructorimpl = Result.m8231constructorimpl(kotlin.m.f77947a);
            } catch (Throwable th) {
                Result.a aVar2 = Result.f77513a;
                objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m8237isSuccessimpl(objM8231constructorimpl)) {
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "ViewLifecycleOwner", "lifecycle resume success", null, false, 12, null);
            }
            Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(objM8231constructorimpl);
            if (thM8234exceptionOrNullimpl != null) {
                MolocoLogger.warn$default(MolocoLogger.INSTANCE, "ViewLifecycleOwner", "lifecycle resume failure", thM8234exceptionOrNullimpl, false, 8, null);
            }
        }
    }

    public final boolean e(View view) {
        return Intrinsics.areEqual(ViewTreeLifecycleOwner.get(view), this);
    }

    public final void f(View view) {
        View rootView = view.getRootView();
        if (rootView == null) {
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "ViewLifecycleOwner", "RootView is absent, skipping", null, false, 12, null);
            return;
        }
        if (ViewTreeSavedStateRegistryOwner.get(rootView) == null) {
            ViewTreeSavedStateRegistryOwner.set(rootView, this);
            try {
                Result.a aVar = Result.f77513a;
                this.f47876b.performRestore(null);
                Result.m8231constructorimpl(kotlin.m.f77947a);
            } catch (Throwable th) {
                Result.a aVar2 = Result.f77513a;
                Result.m8231constructorimpl(ResultKt.createFailure(th));
            }
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "ViewLifecycleOwner", "ViewTreeSavedStateRegistryOwner is absent, setting custom one", null, false, 12, null);
        }
        if (ViewTreeLifecycleOwner.get(rootView) == null) {
            ViewTreeLifecycleOwner.set(rootView, this);
            this.f47875a.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
            this.f47875a.handleLifecycleEvent(Lifecycle.Event.ON_START);
            this.f47875a.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "ViewLifecycleOwner", "ViewTreeLifecycleOwner is absent, setting custom one", null, false, 12, null);
        }
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NotNull
    public Lifecycle getLifecycle() {
        return this.f47875a;
    }

    @Override // androidx.savedstate.SavedStateRegistryOwner
    @NotNull
    public SavedStateRegistry getSavedStateRegistry() {
        return this.f47876b.getSavedStateRegistry();
    }

    @Override // com.moloco.sdk.internal.a
    public void a(@NotNull final View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        com.moloco.sdk.internal.scheduling.d.a(new oc.a() { // from class: com.moloco.sdk.internal.c
            @Override // oc.a
            public final Object invoke() {
                return B.a(view, this);
            }
        });
    }

    public static final kotlin.m a(View view, B b10) {
        if (ViewCompat.isAttachedToWindow(view)) {
            b10.f(view);
        } else {
            view.addOnAttachStateChangeListener(new c(view, b10, view));
        }
        return kotlin.m.f77947a;
    }
}
