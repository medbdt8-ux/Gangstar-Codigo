package io.didomi.sdk;

import android.content.Context;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.annotation.DimenRes;
import androidx.core.content.ContextCompat;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class lm {

    public static final class a implements Animation.AnimationListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f66512a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ oc.a f66513b;

        a(View view, oc.a aVar) {
            this.f66512a = view;
            this.f66513b = aVar;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(@Nullable Animation animation) {
            oc.a aVar = this.f66513b;
            if (aVar != null) {
                aVar.invoke();
                kotlin.m mVar = kotlin.m.f77947a;
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(@Nullable Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(@Nullable Animation animation) {
            this.f66512a.setVisibility(0);
        }
    }

    public static final class b implements Animation.AnimationListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f66514a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f66515b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ oc.a f66516c;

        b(View view, int i10, oc.a aVar) {
            this.f66514a = view;
            this.f66515b = i10;
            this.f66516c = aVar;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(@Nullable Animation animation) {
            this.f66514a.setVisibility(this.f66515b);
            oc.a aVar = this.f66516c;
            if (aVar != null) {
                aVar.invoke();
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(@Nullable Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(@Nullable Animation animation) {
        }
    }

    public static /* synthetic */ void a(View view, long j10, oc.a aVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            aVar = null;
        }
        a(view, j10, aVar);
    }

    public static final void b(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setAlpha(1.0f);
        view.setEnabled(true);
    }

    public static final void a(@NotNull View view, long j10, @Nullable oc.a aVar) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.clearAnimation();
        if (view.getVisibility() == 0) {
            return;
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(view.getContext(), R.anim.didomi_fade_in);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        animationLoadAnimation.setDuration((long) (j10 * h1.b(context)));
        animationLoadAnimation.setAnimationListener(new a(view, aVar));
        view.startAnimation(animationLoadAnimation);
    }

    public static /* synthetic */ void a(View view, long j10, int i10, oc.a aVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 8;
        }
        if ((i11 & 4) != 0) {
            aVar = null;
        }
        a(view, j10, i10, aVar);
    }

    public static final void a(@NotNull View view, long j10, int i10, @Nullable oc.a aVar) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.clearAnimation();
        if (view.getVisibility() != 0) {
            return;
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(view.getContext(), R.anim.didomi_fade_out);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        animationLoadAnimation.setDuration((long) (j10 * h1.b(context)));
        animationLoadAnimation.setAnimationListener(new b(view, i10, aVar));
        view.startAnimation(animationLoadAnimation);
    }

    public static final void a(@NotNull View view, @NotNull ok themeProvider) {
        int i10;
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(themeProvider, "themeProvider");
        Context context = view.getContext();
        if (themeProvider.t()) {
            i10 = R.color.didomi_dark_bottom_divider;
        } else {
            i10 = R.color.didomi_light_bottom_divider;
        }
        view.setBackgroundColor(ContextCompat.getColor(context, i10));
    }

    public static /* synthetic */ void a(View view, ok okVar, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        a(view, okVar, z10);
    }

    public static final void a(@NotNull View view, @NotNull ok themeProvider, boolean z10) {
        int i10;
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(themeProvider, "themeProvider");
        if (z10) {
            Context context = view.getContext();
            if (themeProvider.t()) {
                i10 = R.color.didomi_dark_divider;
            } else {
                i10 = R.color.didomi_light_divider;
            }
            view.setBackgroundColor(ContextCompat.getColor(context, i10));
            if (view.getVisibility() != 0) {
                view.setVisibility(0);
                return;
            }
            return;
        }
        if (view.getVisibility() != 8) {
            view.setVisibility(8);
        }
    }

    public static final void a(@NotNull View view, @DimenRes int i10, @DimenRes int i11, @DimenRes int i12, @DimenRes int i13) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setPaddingRelative(a(view, i10), a(view, i11), a(view, i12), a(view, i13));
    }

    public static final void a(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setAlpha(0.5f);
        view.setEnabled(false);
    }

    private static final int a(View view, @DimenRes int i10) {
        if (i10 != 0) {
            return view.getResources().getDimensionPixelSize(i10);
        }
        return 0;
    }
}
