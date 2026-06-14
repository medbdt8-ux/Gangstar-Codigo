package io.bidmachine.media3.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
final class c0 {
    private boolean A;
    private boolean B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f63144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View f63145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ViewGroup f63146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ViewGroup f63147d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ViewGroup f63148e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ViewGroup f63149f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ViewGroup f63150g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ViewGroup f63151h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ViewGroup f63152i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final View f63153j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final View f63154k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final AnimatorSet f63155l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final AnimatorSet f63156m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final AnimatorSet f63157n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final AnimatorSet f63158o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final AnimatorSet f63159p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ValueAnimator f63160q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ValueAnimator f63161r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Runnable f63162s = new Runnable() { // from class: io.bidmachine.media3.ui.p
        @Override // java.lang.Runnable
        public final void run() {
            this.f63301a.Q();
        }
    };

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Runnable f63163t = new Runnable() { // from class: io.bidmachine.media3.ui.v
        @Override // java.lang.Runnable
        public final void run() {
            this.f63333a.B();
        }
    };

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Runnable f63164u = new Runnable() { // from class: io.bidmachine.media3.ui.w
        @Override // java.lang.Runnable
        public final void run() {
            this.f63334a.E();
        }
    };

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Runnable f63165v = new Runnable() { // from class: io.bidmachine.media3.ui.x
        @Override // java.lang.Runnable
        public final void run() {
            this.f63336a.D();
        }
    };

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Runnable f63166w = new Runnable() { // from class: io.bidmachine.media3.ui.y
        @Override // java.lang.Runnable
        public final void run() {
            this.f63346a.C();
        }
    };

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final View.OnLayoutChangeListener f63167x = new View.OnLayoutChangeListener() { // from class: io.bidmachine.media3.ui.z
        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            this.f63347a.K(view, i10, i11, i12, i13, i14, i15, i16, i17);
        }
    };
    private boolean C = true;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f63169z = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final List f63168y = new ArrayList();

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (c0.this.f63145b != null) {
                c0.this.f63145b.setVisibility(4);
            }
            if (c0.this.f63146c != null) {
                c0.this.f63146c.setVisibility(4);
            }
            if (c0.this.f63148e != null) {
                c0.this.f63148e.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (!(c0.this.f63153j instanceof io.bidmachine.media3.ui.e) || c0.this.A) {
                return;
            }
            ((io.bidmachine.media3.ui.e) c0.this.f63153j).hideScrubber(250L);
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (c0.this.f63145b != null) {
                c0.this.f63145b.setVisibility(0);
            }
            if (c0.this.f63146c != null) {
                c0.this.f63146c.setVisibility(0);
            }
            if (c0.this.f63148e != null) {
                c0.this.f63148e.setVisibility(c0.this.A ? 0 : 4);
            }
            if (!(c0.this.f63153j instanceof io.bidmachine.media3.ui.e) || c0.this.A) {
                return;
            }
            ((io.bidmachine.media3.ui.e) c0.this.f63153j).showScrubber(250L);
        }
    }

    class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j f63172a;

        c(j jVar) {
            this.f63172a = jVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            c0.this.O(1);
            if (c0.this.B) {
                this.f63172a.post(c0.this.f63162s);
                c0.this.B = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c0.this.O(3);
        }
    }

    class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j f63174a;

        d(j jVar) {
            this.f63174a = jVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            c0.this.O(2);
            if (c0.this.B) {
                this.f63174a.post(c0.this.f63162s);
                c0.this.B = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c0.this.O(3);
        }
    }

    class e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j f63176a;

        e(j jVar) {
            this.f63176a = jVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            c0.this.O(2);
            if (c0.this.B) {
                this.f63176a.post(c0.this.f63162s);
                c0.this.B = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c0.this.O(3);
        }
    }

    class f extends AnimatorListenerAdapter {
        f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            c0.this.O(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c0.this.O(4);
        }
    }

    class g extends AnimatorListenerAdapter {
        g() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            c0.this.O(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c0.this.O(4);
        }
    }

    class h extends AnimatorListenerAdapter {
        h() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (c0.this.f63149f != null) {
                c0.this.f63149f.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (c0.this.f63151h != null) {
                c0.this.f63151h.setVisibility(0);
                c0.this.f63151h.setTranslationX(c0.this.f63151h.getWidth());
                c0.this.f63151h.scrollTo(c0.this.f63151h.getWidth(), 0);
            }
        }
    }

    class i extends AnimatorListenerAdapter {
        i() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (c0.this.f63151h != null) {
                c0.this.f63151h.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (c0.this.f63149f != null) {
                c0.this.f63149f.setVisibility(0);
            }
        }
    }

    public c0(j jVar) {
        this.f63144a = jVar;
        this.f63145b = jVar.findViewById(R$id.f63002l);
        this.f63146c = (ViewGroup) jVar.findViewById(R$id.f62997g);
        this.f63148e = (ViewGroup) jVar.findViewById(R$id.f63013w);
        ViewGroup viewGroup = (ViewGroup) jVar.findViewById(R$id.f62995e);
        this.f63147d = viewGroup;
        this.f63152i = (ViewGroup) jVar.findViewById(R$id.S);
        View viewFindViewById = jVar.findViewById(R$id.G);
        this.f63153j = viewFindViewById;
        this.f63149f = (ViewGroup) jVar.findViewById(R$id.f62994d);
        this.f63150g = (ViewGroup) jVar.findViewById(R$id.f63005o);
        this.f63151h = (ViewGroup) jVar.findViewById(R$id.f63006p);
        View viewFindViewById2 = jVar.findViewById(R$id.A);
        this.f63154k = viewFindViewById2;
        View viewFindViewById3 = jVar.findViewById(R$id.f63016z);
        if (viewFindViewById2 != null && viewFindViewById3 != null) {
            viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: io.bidmachine.media3.ui.a0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f63141a.M(view);
                }
            });
            viewFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: io.bidmachine.media3.ui.a0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f63141a.M(view);
                }
            });
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: io.bidmachine.media3.ui.b0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f63142a.F(valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new a());
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: io.bidmachine.media3.ui.q
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f63302a.G(valueAnimator);
            }
        });
        valueAnimatorOfFloat2.addListener(new b());
        Resources resources = jVar.getResources();
        float dimension = resources.getDimension(R$dimen.f62968b) - resources.getDimension(R$dimen.f62969c);
        float dimension2 = resources.getDimension(R$dimen.f62968b);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f63155l = animatorSet;
        animatorSet.setDuration(250L);
        animatorSet.addListener(new c(jVar));
        animatorSet.play(valueAnimatorOfFloat).with(J(0.0f, dimension, viewFindViewById)).with(J(0.0f, dimension, viewGroup));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f63156m = animatorSet2;
        animatorSet2.setDuration(250L);
        animatorSet2.addListener(new d(jVar));
        animatorSet2.play(J(dimension, dimension2, viewFindViewById)).with(J(dimension, dimension2, viewGroup));
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.f63157n = animatorSet3;
        animatorSet3.setDuration(250L);
        animatorSet3.addListener(new e(jVar));
        animatorSet3.play(valueAnimatorOfFloat).with(J(0.0f, dimension2, viewFindViewById)).with(J(0.0f, dimension2, viewGroup));
        AnimatorSet animatorSet4 = new AnimatorSet();
        this.f63158o = animatorSet4;
        animatorSet4.setDuration(250L);
        animatorSet4.addListener(new f());
        animatorSet4.play(valueAnimatorOfFloat2).with(J(dimension, 0.0f, viewFindViewById)).with(J(dimension, 0.0f, viewGroup));
        AnimatorSet animatorSet5 = new AnimatorSet();
        this.f63159p = animatorSet5;
        animatorSet5.setDuration(250L);
        animatorSet5.addListener(new g());
        animatorSet5.play(valueAnimatorOfFloat2).with(J(dimension2, 0.0f, viewFindViewById)).with(J(dimension2, 0.0f, viewGroup));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f63160q = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.setDuration(250L);
        valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: io.bidmachine.media3.ui.t
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f63331a.H(valueAnimator);
            }
        });
        valueAnimatorOfFloat3.addListener(new h());
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.f63161r = valueAnimatorOfFloat4;
        valueAnimatorOfFloat4.setDuration(250L);
        valueAnimatorOfFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: io.bidmachine.media3.ui.u
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f63332a.I(valueAnimator);
            }
        });
        valueAnimatorOfFloat4.addListener(new i());
    }

    private static int A(View view) {
        if (view == null) {
            return 0;
        }
        int width = view.getWidth();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return width;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return width + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B() {
        this.f63157n.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C() {
        O(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D() {
        this.f63155l.start();
        N(this.f63164u, 2000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E() {
        this.f63156m.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        View view = this.f63145b;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup = this.f63146c;
        if (viewGroup != null) {
            viewGroup.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup2 = this.f63148e;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(fFloatValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        View view = this.f63145b;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup = this.f63146c;
        if (viewGroup != null) {
            viewGroup.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup2 = this.f63148e;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(fFloatValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(ValueAnimator valueAnimator) {
        y(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(ValueAnimator valueAnimator) {
        y(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    private static ObjectAnimator J(float f10, float f11, View view) {
        return ObjectAnimator.ofFloat(view, "translationY", f10, f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        boolean zS = S();
        if (this.A != zS) {
            this.A = zS;
            view.post(new Runnable() { // from class: io.bidmachine.media3.ui.r
                @Override // java.lang.Runnable
                public final void run() {
                    this.f63303a.R();
                }
            });
        }
        boolean z10 = i12 - i10 != i16 - i14;
        if (this.A || !z10) {
            return;
        }
        view.post(new Runnable() { // from class: io.bidmachine.media3.ui.s
            @Override // java.lang.Runnable
            public final void run() {
                this.f63330a.L();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L() {
        int i10;
        if (this.f63149f == null || this.f63150g == null) {
            return;
        }
        int width = (this.f63144a.getWidth() - this.f63144a.getPaddingLeft()) - this.f63144a.getPaddingRight();
        while (true) {
            if (this.f63150g.getChildCount() <= 1) {
                break;
            }
            int childCount = this.f63150g.getChildCount() - 2;
            View childAt = this.f63150g.getChildAt(childCount);
            this.f63150g.removeViewAt(childCount);
            this.f63149f.addView(childAt, 0);
        }
        View view = this.f63154k;
        if (view != null) {
            view.setVisibility(8);
        }
        int iA = A(this.f63152i);
        int childCount2 = this.f63149f.getChildCount() - 1;
        for (int i11 = 0; i11 < childCount2; i11++) {
            iA += A(this.f63149f.getChildAt(i11));
        }
        if (iA <= width) {
            ViewGroup viewGroup = this.f63151h;
            if (viewGroup == null || viewGroup.getVisibility() != 0 || this.f63161r.isStarted()) {
                return;
            }
            this.f63160q.cancel();
            this.f63161r.start();
            return;
        }
        View view2 = this.f63154k;
        if (view2 != null) {
            view2.setVisibility(0);
            iA += A(this.f63154k);
        }
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = this.f63149f.getChildAt(i12);
            iA -= A(childAt2);
            arrayList.add(childAt2);
            if (iA <= width) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.f63149f.removeViews(0, arrayList.size());
        for (i10 = 0; i10 < arrayList.size(); i10++) {
            this.f63150g.addView((View) arrayList.get(i10), this.f63150g.getChildCount() - 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M(View view) {
        resetHideCallbacks();
        if (view.getId() == R$id.A) {
            this.f63160q.start();
        } else if (view.getId() == R$id.f63016z) {
            this.f63161r.start();
        }
    }

    private void N(Runnable runnable, long j10) {
        if (j10 >= 0) {
            this.f63144a.postDelayed(runnable, j10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O(int i10) {
        int i11 = this.f63169z;
        this.f63169z = i10;
        if (i10 == 2) {
            this.f63144a.setVisibility(8);
        } else if (i11 == 2) {
            this.f63144a.setVisibility(0);
        }
        if (i11 != i10) {
            this.f63144a.Z();
        }
    }

    private boolean P(View view) {
        int id2 = view.getId();
        return id2 == R$id.f62995e || id2 == R$id.F || id2 == R$id.f63015y || id2 == R$id.J || id2 == R$id.K || id2 == R$id.f63007q || id2 == R$id.f63008r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q() {
        if (!this.C) {
            O(0);
            resetHideCallbacks();
            return;
        }
        int i10 = this.f63169z;
        if (i10 == 1) {
            this.f63158o.start();
        } else if (i10 == 2) {
            this.f63159p.start();
        } else if (i10 == 3) {
            this.B = true;
        } else if (i10 == 4) {
            return;
        }
        resetHideCallbacks();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R() {
        ViewGroup viewGroup = this.f63148e;
        if (viewGroup != null) {
            viewGroup.setVisibility(this.A ? 0 : 4);
        }
        if (this.f63153j != null) {
            int dimensionPixelSize = this.f63144a.getResources().getDimensionPixelSize(R$dimen.f62970d);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f63153j.getLayoutParams();
            if (marginLayoutParams != null) {
                if (this.A) {
                    dimensionPixelSize = 0;
                }
                marginLayoutParams.bottomMargin = dimensionPixelSize;
                this.f63153j.setLayoutParams(marginLayoutParams);
            }
            View view = this.f63153j;
            if (view instanceof io.bidmachine.media3.ui.e) {
                io.bidmachine.media3.ui.e eVar = (io.bidmachine.media3.ui.e) view;
                if (this.A) {
                    eVar.hideScrubber(true);
                } else {
                    int i10 = this.f63169z;
                    if (i10 == 1) {
                        eVar.hideScrubber(false);
                    } else if (i10 != 3) {
                        eVar.showScrubber();
                    }
                }
            }
        }
        for (View view2 : this.f63168y) {
            view2.setVisibility((this.A && P(view2)) ? 4 : 0);
        }
    }

    private boolean S() {
        int width = (this.f63144a.getWidth() - this.f63144a.getPaddingLeft()) - this.f63144a.getPaddingRight();
        int height = (this.f63144a.getHeight() - this.f63144a.getPaddingBottom()) - this.f63144a.getPaddingTop();
        int iA = A(this.f63146c);
        ViewGroup viewGroup = this.f63146c;
        int paddingLeft = iA - (viewGroup != null ? viewGroup.getPaddingLeft() + this.f63146c.getPaddingRight() : 0);
        int iZ = z(this.f63146c);
        ViewGroup viewGroup2 = this.f63146c;
        return width <= Math.max(paddingLeft, A(this.f63152i) + A(this.f63154k)) || height <= (iZ - (viewGroup2 != null ? viewGroup2.getPaddingTop() + this.f63146c.getPaddingBottom() : 0)) + (z(this.f63147d) * 2);
    }

    private void y(float f10) {
        if (this.f63151h != null) {
            this.f63151h.setTranslationX((int) (r0.getWidth() * (1.0f - f10)));
        }
        ViewGroup viewGroup = this.f63152i;
        if (viewGroup != null) {
            viewGroup.setAlpha(1.0f - f10);
        }
        ViewGroup viewGroup2 = this.f63149f;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(1.0f - f10);
        }
    }

    private static int z(View view) {
        if (view == null) {
            return 0;
        }
        int height = view.getHeight();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return height;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return height + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public boolean getShowButton(@Nullable View view) {
        return view != null && this.f63168y.contains(view);
    }

    public void hide() {
        int i10 = this.f63169z;
        if (i10 == 3 || i10 == 2) {
            return;
        }
        removeHideCallbacks();
        if (!this.C) {
            C();
        } else if (this.f63169z == 1) {
            E();
        } else {
            B();
        }
    }

    public void hideImmediately() {
        int i10 = this.f63169z;
        if (i10 == 3 || i10 == 2) {
            return;
        }
        removeHideCallbacks();
        C();
    }

    public boolean isAnimationEnabled() {
        return this.C;
    }

    public boolean isFullyVisible() {
        return this.f63169z == 0 && this.f63144a.isVisible();
    }

    public void onAttachedToWindow() {
        this.f63144a.addOnLayoutChangeListener(this.f63167x);
    }

    public void onDetachedFromWindow() {
        this.f63144a.removeOnLayoutChangeListener(this.f63167x);
    }

    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        View view = this.f63145b;
        if (view != null) {
            view.layout(0, 0, i12 - i10, i13 - i11);
        }
    }

    public void removeHideCallbacks() {
        this.f63144a.removeCallbacks(this.f63166w);
        this.f63144a.removeCallbacks(this.f63163t);
        this.f63144a.removeCallbacks(this.f63165v);
        this.f63144a.removeCallbacks(this.f63164u);
    }

    public void resetHideCallbacks() {
        if (this.f63169z == 3) {
            return;
        }
        removeHideCallbacks();
        int showTimeoutMs = this.f63144a.getShowTimeoutMs();
        if (showTimeoutMs > 0) {
            if (!this.C) {
                N(this.f63166w, showTimeoutMs);
            } else if (this.f63169z == 1) {
                N(this.f63164u, 2000L);
            } else {
                N(this.f63165v, showTimeoutMs);
            }
        }
    }

    public void setAnimationEnabled(boolean z10) {
        this.C = z10;
    }

    public void setShowButton(@Nullable View view, boolean z10) {
        if (view == null) {
            return;
        }
        if (!z10) {
            view.setVisibility(8);
            this.f63168y.remove(view);
            return;
        }
        if (this.A && P(view)) {
            view.setVisibility(4);
        } else {
            view.setVisibility(0);
        }
        this.f63168y.add(view);
    }

    public void show() {
        if (!this.f63144a.isVisible()) {
            this.f63144a.setVisibility(0);
            this.f63144a.f0();
            this.f63144a.d0();
        }
        Q();
    }
}
