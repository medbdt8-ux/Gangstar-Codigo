package io.bidmachine.rendering.internal.animation;

import android.view.View;
import android.view.ViewPropertyAnimator;
import io.bidmachine.rendering.internal.n;
import io.bidmachine.rendering.model.AnimationEventType;
import io.bidmachine.util.Tag;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Tag f63587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f63588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f63589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ViewPropertyAnimator f63590d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f63591e;

    public c(Tag tag, k animatorFactory, h valuesCalculator) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(animatorFactory, "animatorFactory");
        Intrinsics.checkNotNullParameter(valuesCalculator, "valuesCalculator");
        this.f63587a = tag;
        this.f63588b = animatorFactory;
        this.f63589c = valuesCalculator;
        this.f63591e = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(c this$0, Runnable runnable) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f63591e.set(false);
        if (runnable != null) {
            runnable.run();
        }
    }

    public final boolean b() {
        return this.f63591e.get();
    }

    private final void b(View view, f fVar) {
        view.setAlpha(fVar.a());
        view.setTranslationX(fVar.b());
        view.setTranslationY(fVar.c());
    }

    public final void a(View view, AnimationEventType eventType) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        f fVarB = this.f63589c.b(view, eventType);
        b(view, fVarB);
        n.b(this.f63587a, "Prepare animation for event: " + eventType + "; initial values: " + fVarB, new Object[0]);
    }

    public final void a(View view, AnimationEventType eventType, Runnable runnable, final Runnable runnable2, boolean z10) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (runnable != null) {
            runnable.run();
        }
        if (view == null) {
            n.b(this.f63587a, "Animation not started for event: " + eventType + "; view is null", new Object[0]);
            if (runnable2 != null) {
                runnable2.run();
                return;
            }
            return;
        }
        if (!b() && !z10) {
            f fVarA = this.f63589c.a(view, eventType);
            ViewPropertyAnimator viewPropertyAnimatorA = this.f63588b.a(view, eventType, fVarA);
            if (viewPropertyAnimatorA == null) {
                b(view, fVarA);
                n.b(this.f63587a, "Apply values without animation for event: " + eventType + "; target values: " + fVarA, new Object[0]);
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            }
            n.b(this.f63587a, "Start animation for event: " + eventType + "; target values: " + fVarA, new Object[0]);
            this.f63591e.set(true);
            ViewPropertyAnimator viewPropertyAnimatorWithEndAction = viewPropertyAnimatorA.withEndAction(new Runnable() { // from class: io.bidmachine.rendering.internal.animation.a
                @Override // java.lang.Runnable
                public final void run() {
                    c.c(this.f63585a, runnable2);
                }
            });
            viewPropertyAnimatorWithEndAction.start();
            this.f63590d = viewPropertyAnimatorWithEndAction;
            return;
        }
        n.b(this.f63587a, "Animation is already running for event: " + eventType, new Object[0]);
        if (runnable2 != null) {
            runnable2.run();
        }
    }

    public final void a() {
        n.b(this.f63587a, "Cancel animation", new Object[0]);
        ViewPropertyAnimator viewPropertyAnimator = this.f63590d;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            viewPropertyAnimator.setListener(null);
            viewPropertyAnimator.setUpdateListener(null);
        }
        this.f63590d = null;
        this.f63591e.set(false);
    }
}
