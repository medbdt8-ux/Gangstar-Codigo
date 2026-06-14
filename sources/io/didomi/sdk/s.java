package io.didomi.sdk;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tapjoy.TJAdUnitConstants;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public abstract class s extends AppCompatActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67577a = kotlin.g.lazy(new a());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67578b = kotlin.g.lazy(new b());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected View f67579c;

    static final class a extends Lambda implements oc.a {
        a() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Float invoke() {
            TypedValue typedValue = new TypedValue();
            s.this.getResources().getValue(R.dimen.didomi_tv_colored_background_alpha, typedValue, true);
            return Float.valueOf(typedValue.getFloat());
        }
    }

    static final class b extends Lambda implements oc.a {
        b() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            return Long.valueOf(s.this.getResources().getInteger(R.integer.didomi_fragment_slide_animation_time));
        }
    }

    public static final class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f67582a;

        c(View view) {
            this.f67582a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            this.f67582a.setVisibility(8);
        }
    }

    private final float j() {
        return ((Number) this.f67577a.getValue()).floatValue();
    }

    private final long k() {
        return ((Number) this.f67578b.getValue()).longValue();
    }

    protected final void a(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.f67579c = view;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(@NotNull KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return super.dispatchKeyEvent(event);
    }

    protected final void g() {
        View viewI = i();
        viewI.clearAnimation();
        if (viewI.getAlpha() == j() && viewI.getVisibility() == 0) {
            return;
        }
        viewI.setAlpha(0.0f);
        viewI.setVisibility(0);
        viewI.animate().alpha(j()).setDuration(k()).setListener(null);
    }

    protected final void h() {
        View viewI = i();
        viewI.clearAnimation();
        viewI.setAlpha(j());
        if (viewI.getAlpha() == 0.0f && viewI.getVisibility() == 8) {
            return;
        }
        viewI.animate().alpha(0.0f).setDuration(k()).setListener(new c(viewI));
    }

    @NotNull
    protected final View i() {
        View view = this.f67579c;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException(TJAdUnitConstants.String.BACKGROUND);
        return null;
    }
}
