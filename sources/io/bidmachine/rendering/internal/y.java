package io.bidmachine.rendering.internal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import io.bidmachine.rendering.a;
import io.bidmachine.rendering.model.Error;
import io.bidmachine.rendering.model.GradientType;
import io.bidmachine.rendering.model.MediaSource;
import io.bidmachine.rendering.model.ScaleType;
import io.bidmachine.rendering.model.ScaleTypeKt;
import io.bidmachine.util.ColorUtils;
import io.bidmachine.util.UtilsKt;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f64408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.bidmachine.rendering.a f64409b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v9.c f64410c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicBoolean f64411d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f64412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final io.bidmachine.rendering.internal.meanbackground.g f64413f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicBoolean f64414g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Animator f64415h;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f64416a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TimeInterpolator f64417b;

        public a(long j10, TimeInterpolator interpolator) {
            Intrinsics.checkNotNullParameter(interpolator, "interpolator");
            this.f64416a = j10;
            this.f64417b = interpolator;
        }

        public final long a() {
            return this.f64416a;
        }

        public final TimeInterpolator b() {
            return this.f64417b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f64416a == aVar.f64416a && Intrinsics.areEqual(this.f64417b, aVar.f64417b);
        }

        public int hashCode() {
            return (Long.hashCode(this.f64416a) * 31) + this.f64417b.hashCode();
        }

        public String toString() {
            return "AnimationConfig(durationMs=" + this.f64416a + ", interpolator=" + this.f64417b + ')';
        }

        public final boolean a(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            return this.f64416a > 0 && view.isLaidOut();
        }

        public /* synthetic */ a(long j10, TimeInterpolator timeInterpolator, int i10, kotlin.jvm.internal.l lVar) {
            this((i10 & 1) != 0 ? 200L : j10, (i10 & 2) != 0 ? new DecelerateInterpolator() : timeInterpolator);
        }
    }

    public final class b implements a.InterfaceC0862a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f64418a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ScaleType f64419b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Integer f64420c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final v9.f f64421d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final WeakReference f64422e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ y f64423f;

        public b(y yVar, View view, boolean z10, ScaleType scaleType, Integer num, v9.f fVar) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.f64423f = yVar;
            this.f64418a = z10;
            this.f64419b = scaleType;
            this.f64420c = num;
            this.f64421d = fVar;
            this.f64422e = new WeakReference(view);
        }

        @Override // io.bidmachine.rendering.a.InterfaceC0862a, io.bidmachine.util.l
        public void onError(Error error) {
            Intrinsics.checkNotNullParameter(error, "error");
        }

        @Override // io.bidmachine.rendering.a.InterfaceC0862a, io.bidmachine.util.l
        public void onSuccess(Bitmap successType) {
            Intrinsics.checkNotNullParameter(successType, "successType");
            y yVar = this.f64423f;
            try {
                View view = (View) this.f64422e.get();
                if (view == null) {
                    return;
                }
                Intrinsics.checkNotNullExpressionValue(view, "weakView.get() ?: return");
                yVar.a(view, this.f64418a, successType, this.f64419b, this.f64420c, this.f64421d);
                kotlin.m mVar = kotlin.m.f77947a;
            } catch (Throwable unused) {
            }
        }
    }

    static final class c extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f64424a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f64425b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ y f64426c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Integer f64427d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ v9.f f64428e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ a f64429f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(View view, boolean z10, y yVar, Integer num, v9.f fVar, a aVar) {
            super(1);
            this.f64424a = view;
            this.f64425b = z10;
            this.f64426c = yVar;
            this.f64427d = num;
            this.f64428e = fVar;
            this.f64429f = aVar;
        }

        public final void a(int i10) {
            y.d(this.f64424a, this.f64426c, this.f64427d, this.f64428e, this.f64429f, this.f64425b, i10);
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(((Number) obj).intValue());
            return kotlin.m.f77947a;
        }
    }

    static final class d extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f64430a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ v9.p f64431b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ y f64432c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Integer f64433d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ v9.f f64434e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ a f64435f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(View view, v9.p pVar, y yVar, Integer num, v9.f fVar, a aVar) {
            super(1);
            this.f64430a = view;
            this.f64431b = pVar;
            this.f64432c = yVar;
            this.f64433d = num;
            this.f64434e = fVar;
            this.f64435f = aVar;
        }

        public final void a(List it) {
            Intrinsics.checkNotNullParameter(it, "it");
            y.e(this.f64430a, this.f64432c, this.f64433d, this.f64434e, this.f64435f, true, new v9.p(this.f64431b.getType(), this.f64431b.getDirection(), it));
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((List) obj);
            return kotlin.m.f77947a;
        }
    }

    static final class e extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f64436a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f64437b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ y f64438c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Integer f64439d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ v9.f f64440e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ a f64441f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(View view, int i10, y yVar, Integer num, v9.f fVar, a aVar) {
            super(0);
            this.f64436a = view;
            this.f64437b = i10;
            this.f64438c = yVar;
            this.f64439d = num;
            this.f64440e = fVar;
            this.f64441f = aVar;
        }

        public final void a() {
            y.d(this.f64436a, this.f64438c, this.f64439d, this.f64440e, this.f64441f, true, this.f64437b);
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return kotlin.m.f77947a;
        }
    }

    static final class f extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f64442a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ v9.p f64443b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ y f64444c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Integer f64445d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ v9.f f64446e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ a f64447f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(View view, v9.p pVar, y yVar, Integer num, v9.f fVar, a aVar) {
            super(0);
            this.f64442a = view;
            this.f64443b = pVar;
            this.f64444c = yVar;
            this.f64445d = num;
            this.f64446e = fVar;
            this.f64447f = aVar;
        }

        public final void a() {
            y.e(this.f64442a, this.f64444c, this.f64445d, this.f64446e, this.f64447f, true, this.f64443b);
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return kotlin.m.f77947a;
        }
    }

    public static final class g extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ WeakReference f64448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Drawable f64449b;

        g(WeakReference weakReference, Drawable drawable) {
            this.f64448a = weakReference;
            this.f64449b = drawable;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            View view = (View) this.f64448a.get();
            if (view == null) {
                return;
            }
            view.setBackground(this.f64449b);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public y(Context context, io.bidmachine.rendering.a repository, v9.c background) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(background, "background");
        this.f64408a = context;
        this.f64409b = repository;
        this.f64410c = background;
        this.f64411d = new AtomicBoolean(false);
        this.f64412e = new AtomicBoolean(false);
        this.f64413f = new io.bidmachine.rendering.internal.meanbackground.g(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        this.f64414g = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(Drawable newDrawable, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(newDrawable, "$newDrawable");
        Intrinsics.checkNotNullParameter(it, "it");
        ColorUtils colorUtils = ColorUtils.f64792a;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        newDrawable.setAlpha(colorUtils.toColorInt(((Float) animatedValue).floatValue()));
    }

    private final void c(View view, final Drawable drawable, a aVar) {
        a();
        if (!this.f64414g.compareAndSet(false, true)) {
            view.setBackground(drawable);
            return;
        }
        WeakReference weakReference = new WeakReference(view);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(aVar.a());
        valueAnimatorOfFloat.setInterpolator(aVar.b());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: io.bidmachine.rendering.internal.g0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                y.b(drawable, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new g(weakReference, drawable));
        this.f64415h = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(View view, y yVar, Integer num, v9.f fVar, a aVar, boolean z10, int i10) {
        yVar.a(view, z10, i10, num, fVar, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(View view, y yVar, Integer num, v9.f fVar, a aVar, boolean z10, v9.p pVar) {
        yVar.a(view, z10, pVar, num, fVar, aVar);
    }

    public final void a(Object assetsHolder, View view, Integer num, v9.f fVar, boolean z10, a aVar) {
        v9.d source;
        v9.z placeholder;
        Intrinsics.checkNotNullParameter(assetsHolder, "assetsHolder");
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.f64412e.compareAndSet(false, true) && (placeholder = this.f64410c.getPlaceholder()) != null) {
            try {
                a(this, assetsHolder, view, placeholder, num, fVar, (a) null, 32, (Object) null);
                kotlin.m mVar = kotlin.m.f77947a;
            } catch (Throwable unused) {
            }
        }
        boolean zIsContextBased = this.f64410c.isContextBased();
        if (((!z10 || zIsContextBased) && (z10 || !zIsContextBased)) || (source = this.f64410c.getSource()) == null) {
            return;
        }
        try {
            a(assetsHolder, view, source, num, fVar, aVar);
            kotlin.m mVar2 = kotlin.m.f77947a;
        } catch (Throwable unused2) {
        }
    }

    public static /* synthetic */ void a(y yVar, Object obj, View view, v9.z zVar, Integer num, v9.f fVar, a aVar, int i10, Object obj2) {
        yVar.a(obj, view, zVar, (i10 & 8) != 0 ? null : num, (i10 & 16) != 0 ? null : fVar, (i10 & 32) != 0 ? null : aVar);
    }

    public final void a(Object assetsHolder, View view, v9.z placeholder, Integer num, v9.f fVar, a aVar) {
        Intrinsics.checkNotNullParameter(assetsHolder, "assetsHolder");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(placeholder, "placeholder");
        v9.a0 source = placeholder.getSource();
        if (source instanceof v9.x) {
            a(this, view, false, h.f63985a.c(((v9.x) source).getName()), (ScaleType) null, num, fVar, 8, (Object) null);
        } else if (source instanceof v9.l) {
            a(view, false, ((v9.l) source).getColor(), num, fVar, aVar);
        } else if (source instanceof v9.u) {
            a(assetsHolder, view, false, ((v9.u) source).getImage(), num, fVar);
        }
    }

    public final void a(Object assetsHolder, View view, v9.d backgroundSource, Integer num, v9.f fVar, a aVar) {
        Intrinsics.checkNotNullParameter(assetsHolder, "assetsHolder");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(backgroundSource, "backgroundSource");
        if (backgroundSource instanceof v9.k) {
            a(view, true, ((v9.k) backgroundSource).getColor(), num, fVar, aVar);
        } else if (backgroundSource instanceof v9.t) {
            a(assetsHolder, view, true, ((v9.t) backgroundSource).getImage(), num, fVar);
        }
    }

    public final void a(View view, boolean z10, v9.j color, Integer num, v9.f fVar, a aVar) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(color, "color");
        boolean zIsContextBased = color.isContextBased();
        v9.m source = color.getSource();
        if (source instanceof v9.y) {
            int color2 = ((v9.y) source).getColor();
            e eVar = new e(view, color2, this, num, fVar, aVar);
            if (!zIsContextBased) {
                eVar.invoke();
                return;
            } else {
                this.f64413f.a(view, Integer.valueOf(color2), eVar, new c(view, z10, this, num, fVar, aVar));
                return;
            }
        }
        if (source instanceof v9.q) {
            v9.p gradient = ((v9.q) source).getGradient();
            f fVar2 = new f(view, gradient, this, num, fVar, aVar);
            if (!zIsContextBased) {
                fVar2.invoke();
            } else {
                this.f64413f.b(view, Integer.valueOf(ViewCompat.MEASURED_STATE_MASK), fVar2, new d(view, gradient, this, num, fVar, aVar));
            }
        }
    }

    public final void a(View view, boolean z10, int i10, Integer num, v9.f fVar, a aVar) {
        Intrinsics.checkNotNullParameter(view, "view");
        i iVar = new i();
        iVar.b(i10);
        if (num != null) {
            iVar.a(num.intValue());
        }
        if (fVar != null) {
            i.a(iVar, fVar.getStrokeWidthPx(), fVar.getStrokeColor(), 0.0f, 0.0f, 12, null);
            view.setPadding(fVar.getStrokeWidthPx(), fVar.getStrokeWidthPx() - UtilsKt.dpToPx(this.f64408a, 2.0f), fVar.getStrokeWidthPx(), fVar.getStrokeWidthPx() + UtilsKt.dpToPx(this.f64408a, 2.0f));
        }
        a(view, z10, iVar, aVar);
    }

    public final void a(View view, boolean z10, v9.p gradient, Integer num, v9.f fVar, a aVar) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(gradient, "gradient");
        int drawableGradientType = gradient.getType().toDrawableGradientType();
        i iVar = new i(gradient.getDirection().toDrawableGradientOrientation(), kotlin.collections.b0.toIntArray(gradient.getColors()));
        iVar.c(drawableGradientType);
        if (gradient.getType() == GradientType.Radial) {
            i.a(iVar, 0.0f, 2, 1, null);
        }
        if (num != null) {
            iVar.a(num.intValue());
        }
        if (fVar != null) {
            i.a(iVar, fVar.getStrokeWidthPx(), fVar.getStrokeColor(), 0.0f, 0.0f, 12, null);
            view.setPadding(fVar.getStrokeWidthPx(), fVar.getStrokeWidthPx() - UtilsKt.dpToPx(this.f64408a, 2.0f), fVar.getStrokeWidthPx(), fVar.getStrokeWidthPx() + UtilsKt.dpToPx(this.f64408a, 2.0f));
        }
        a(view, z10, iVar, aVar);
    }

    public final void a(Object assetsHolder, View view, boolean z10, v9.s image, Integer num, v9.f fVar) {
        Intrinsics.checkNotNullParameter(assetsHolder, "assetsHolder");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(image, "image");
        v9.c0 source = image.getResource().getSource();
        if (source instanceof v9.e) {
            a(view, z10, h.b(((v9.e) source).getBase64()), image.getScaleType(), num, fVar);
            return;
        }
        if (source instanceof v9.e0) {
            MediaSource mediaSourceFromUrls = MediaSource.f64633b.fromUrls(((v9.e0) source).getUrls());
            if (mediaSourceFromUrls != null) {
                this.f64409b.getImage(mediaSourceFromUrls, assetsHolder, new b(this, view, z10, image.getScaleType(), num, fVar));
                return;
            }
            return;
        }
        if (source instanceof v9.r) {
            return;
        }
        boolean z11 = source instanceof v9.g0;
    }

    public static /* synthetic */ void a(y yVar, View view, boolean z10, Bitmap bitmap, ScaleType scaleType, Integer num, v9.f fVar, int i10, Object obj) {
        yVar.a(view, z10, bitmap, (i10 & 8) != 0 ? null : scaleType, (i10 & 16) != 0 ? null : num, (i10 & 32) != 0 ? null : fVar);
    }

    public final void a(View view, boolean z10, Bitmap bitmap, ScaleType scaleType, Integer num, v9.f fVar) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (bitmap == null) {
            return;
        }
        ImageView.ScaleType imageViewScaleType = ScaleTypeKt.toImageViewScaleType(scaleType);
        b0 b0Var = new b0(bitmap);
        b0Var.a(imageViewScaleType);
        if (num != null && num.intValue() > 0) {
            b0Var.b(num.intValue());
        }
        if (fVar != null) {
            b0Var.a(fVar.getStrokeWidthPx());
            b0Var.a(fVar.getStrokeColor());
            view.setPadding(fVar.getStrokeWidthPx(), fVar.getStrokeWidthPx() - UtilsKt.dpToPx(this.f64408a, 2.0f), fVar.getStrokeWidthPx(), fVar.getStrokeWidthPx() + UtilsKt.dpToPx(this.f64408a, 2.0f));
        }
        a(view, z10, b0Var, null);
    }

    public final void a(View view, boolean z10, Drawable drawable, a aVar) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        if (this.f64411d.compareAndSet(false, z10)) {
            drawable.setAlpha((int) UtilsKt.fromRatio(Float.valueOf(this.f64410c.getOpacity()), 255.0f));
            drawable.setBounds(0, 0, view.getWidth(), view.getHeight());
            if (aVar != null && aVar.a(view)) {
                c(view, drawable, aVar);
            } else {
                view.setBackground(drawable);
            }
        }
    }

    public final void a() {
        Animator animator = this.f64415h;
        if (animator != null) {
            animator.cancel();
            animator.removeAllListeners();
        }
        this.f64415h = null;
    }
}
