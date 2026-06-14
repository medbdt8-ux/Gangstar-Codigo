package io.bidmachine.rendering.internal.animation;

import android.animation.TimeInterpolator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import io.bidmachine.rendering.model.AnimationEventType;
import io.bidmachine.rendering.model.AnimationFunctionType;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f63671a;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f63672a;

        static {
            int[] iArr = new int[AnimationFunctionType.values().length];
            try {
                iArr[AnimationFunctionType.EaseIn.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AnimationFunctionType.EaseOut.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AnimationFunctionType.EaseInOut.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f63672a = iArr;
        }
    }

    public k(Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.f63671a = params;
    }

    private final TimeInterpolator b(AnimationFunctionType animationFunctionType) {
        int i10 = animationFunctionType == null ? -1 : a.f63672a[animationFunctionType.ordinal()];
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? new LinearInterpolator() : new AccelerateDecelerateInterpolator() : new DecelerateInterpolator() : new AccelerateInterpolator();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c() {
    }

    public final ViewPropertyAnimator a(View view, AnimationEventType eventType, f targetValues) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(targetValues, "targetValues");
        v9.b bVar = (v9.b) this.f63671a.get(eventType);
        if (bVar == null) {
            return null;
        }
        ViewPropertyAnimator viewPropertyAnimatorWithStartAction = view.animate().alpha(targetValues.a()).translationX(targetValues.b()).translationY(targetValues.c()).setDuration(bVar.getDuration()).withStartAction(new Runnable() { // from class: io.bidmachine.rendering.internal.animation.j
            @Override // java.lang.Runnable
            public final void run() {
                k.c();
            }
        });
        viewPropertyAnimatorWithStartAction.setInterpolator(b(bVar.getFunction()));
        return viewPropertyAnimatorWithStartAction;
    }
}
