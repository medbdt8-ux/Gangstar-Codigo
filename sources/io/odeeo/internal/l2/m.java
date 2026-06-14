package io.odeeo.internal.l2;

import android.animation.ValueAnimator;
import io.odeeo.internal.l2.m;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public ValueAnimator f73278a;

    public static final void a(oc.l updateAction, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(updateAction, "$updateAction");
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        if (animatedValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
        }
        updateAction.invoke((Float) animatedValue);
    }

    public final void setSmoothProgress(float f10, long j10, @NotNull final oc.l updateAction) {
        ValueAnimator valueAnimator;
        Intrinsics.checkNotNullParameter(updateAction, "updateAction");
        ValueAnimator valueAnimator2 = this.f73278a;
        if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = this.f73278a) != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator3 = this.f73278a;
        Object animatedValue = valueAnimator3 == null ? null : valueAnimator3.getAnimatedValue();
        Float f11 = animatedValue instanceof Float ? (Float) animatedValue : null;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f11 == null ? 0.0f : f11.floatValue(), f10);
        this.f73278a = valueAnimatorOfFloat;
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.setDuration(j10 / ((long) 100));
        }
        ValueAnimator valueAnimator4 = this.f73278a;
        if (valueAnimator4 != null) {
            valueAnimator4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ob.d
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator5) {
                    m.a(updateAction, valueAnimator5);
                }
            });
        }
        ValueAnimator valueAnimator5 = this.f73278a;
        if (valueAnimator5 == null) {
            return;
        }
        valueAnimator5.start();
    }
}
