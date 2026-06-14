package com.google.android.exoplayer2.ui;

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

/* JADX INFO: loaded from: classes5.dex */
final class i0 {
    private boolean A;
    private boolean B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f24757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View f24758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ViewGroup f24759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ViewGroup f24760d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ViewGroup f24761e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ViewGroup f24762f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ViewGroup f24763g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ViewGroup f24764h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ViewGroup f24765i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final View f24766j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final View f24767k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final AnimatorSet f24768l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final AnimatorSet f24769m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final AnimatorSet f24770n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final AnimatorSet f24771o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final AnimatorSet f24772p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ValueAnimator f24773q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ValueAnimator f24774r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Runnable f24775s = new Runnable() { // from class: com.google.android.exoplayer2.ui.v
        @Override // java.lang.Runnable
        public final void run() {
            this.f24915a.Q();
        }
    };

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Runnable f24776t = new Runnable() { // from class: com.google.android.exoplayer2.ui.b0
        @Override // java.lang.Runnable
        public final void run() {
            this.f24715a.B();
        }
    };

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Runnable f24777u = new Runnable() { // from class: com.google.android.exoplayer2.ui.c0
        @Override // java.lang.Runnable
        public final void run() {
            this.f24722a.E();
        }
    };

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Runnable f24778v = new Runnable() { // from class: com.google.android.exoplayer2.ui.d0
        @Override // java.lang.Runnable
        public final void run() {
            this.f24723a.D();
        }
    };

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Runnable f24779w = new Runnable() { // from class: com.google.android.exoplayer2.ui.e0
        @Override // java.lang.Runnable
        public final void run() {
            this.f24725a.C();
        }
    };

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final View.OnLayoutChangeListener f24780x = new View.OnLayoutChangeListener() { // from class: com.google.android.exoplayer2.ui.f0
        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            this.f24727a.K(view, i10, i11, i12, i13, i14, i15, i16, i17);
        }
    };
    private boolean C = true;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f24782z = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final List f24781y = new ArrayList();

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (i0.this.f24758b != null) {
                i0.this.f24758b.setVisibility(4);
            }
            if (i0.this.f24759c != null) {
                i0.this.f24759c.setVisibility(4);
            }
            if (i0.this.f24761e != null) {
                i0.this.f24761e.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (!(i0.this.f24766j instanceof com.google.android.exoplayer2.ui.g) || i0.this.A) {
                return;
            }
            ((com.google.android.exoplayer2.ui.g) i0.this.f24766j).hideScrubber(250L);
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (i0.this.f24758b != null) {
                i0.this.f24758b.setVisibility(0);
            }
            if (i0.this.f24759c != null) {
                i0.this.f24759c.setVisibility(0);
            }
            if (i0.this.f24761e != null) {
                i0.this.f24761e.setVisibility(i0.this.A ? 0 : 4);
            }
            if (!(i0.this.f24766j instanceof com.google.android.exoplayer2.ui.g) || i0.this.A) {
                return;
            }
            ((com.google.android.exoplayer2.ui.g) i0.this.f24766j).showScrubber(250L);
        }
    }

    class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p f24785a;

        c(p pVar) {
            this.f24785a = pVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            i0.this.O(1);
            if (i0.this.B) {
                this.f24785a.post(i0.this.f24775s);
                i0.this.B = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            i0.this.O(3);
        }
    }

    class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p f24787a;

        d(p pVar) {
            this.f24787a = pVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            i0.this.O(2);
            if (i0.this.B) {
                this.f24787a.post(i0.this.f24775s);
                i0.this.B = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            i0.this.O(3);
        }
    }

    class e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p f24789a;

        e(p pVar) {
            this.f24789a = pVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            i0.this.O(2);
            if (i0.this.B) {
                this.f24789a.post(i0.this.f24775s);
                i0.this.B = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            i0.this.O(3);
        }
    }

    class f extends AnimatorListenerAdapter {
        f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            i0.this.O(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            i0.this.O(4);
        }
    }

    class g extends AnimatorListenerAdapter {
        g() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            i0.this.O(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            i0.this.O(4);
        }
    }

    class h extends AnimatorListenerAdapter {
        h() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (i0.this.f24762f != null) {
                i0.this.f24762f.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (i0.this.f24764h != null) {
                i0.this.f24764h.setVisibility(0);
                i0.this.f24764h.setTranslationX(i0.this.f24764h.getWidth());
                i0.this.f24764h.scrollTo(i0.this.f24764h.getWidth(), 0);
            }
        }
    }

    class i extends AnimatorListenerAdapter {
        i() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (i0.this.f24764h != null) {
                i0.this.f24764h.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (i0.this.f24762f != null) {
                i0.this.f24762f.setVisibility(0);
            }
        }
    }

    public i0(p pVar) {
        this.f24757a = pVar;
        this.f24758b = pVar.findViewById(R$id.f24543l);
        this.f24759c = (ViewGroup) pVar.findViewById(R$id.f24538g);
        this.f24761e = (ViewGroup) pVar.findViewById(R$id.f24553v);
        ViewGroup viewGroup = (ViewGroup) pVar.findViewById(R$id.f24536e);
        this.f24760d = viewGroup;
        this.f24765i = (ViewGroup) pVar.findViewById(R$id.T);
        View viewFindViewById = pVar.findViewById(R$id.H);
        this.f24766j = viewFindViewById;
        this.f24762f = (ViewGroup) pVar.findViewById(R$id.f24535d);
        this.f24763g = (ViewGroup) pVar.findViewById(R$id.f24546o);
        this.f24764h = (ViewGroup) pVar.findViewById(R$id.f24547p);
        View viewFindViewById2 = pVar.findViewById(R$id.f24557z);
        this.f24767k = viewFindViewById2;
        View viewFindViewById3 = pVar.findViewById(R$id.f24556y);
        if (viewFindViewById2 != null && viewFindViewById3 != null) {
            viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.g0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f24753a.M(view);
                }
            });
            viewFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.g0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f24753a.M(view);
                }
            });
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.exoplayer2.ui.h0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f24755a.F(valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new a());
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.exoplayer2.ui.w
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f24916a.G(valueAnimator);
            }
        });
        valueAnimatorOfFloat2.addListener(new b());
        Resources resources = pVar.getResources();
        float dimension = resources.getDimension(R$dimen.f24509b) - resources.getDimension(R$dimen.f24510c);
        float dimension2 = resources.getDimension(R$dimen.f24509b);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f24768l = animatorSet;
        animatorSet.setDuration(250L);
        animatorSet.addListener(new c(pVar));
        animatorSet.play(valueAnimatorOfFloat).with(J(0.0f, dimension, viewFindViewById)).with(J(0.0f, dimension, viewGroup));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f24769m = animatorSet2;
        animatorSet2.setDuration(250L);
        animatorSet2.addListener(new d(pVar));
        animatorSet2.play(J(dimension, dimension2, viewFindViewById)).with(J(dimension, dimension2, viewGroup));
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.f24770n = animatorSet3;
        animatorSet3.setDuration(250L);
        animatorSet3.addListener(new e(pVar));
        animatorSet3.play(valueAnimatorOfFloat).with(J(0.0f, dimension2, viewFindViewById)).with(J(0.0f, dimension2, viewGroup));
        AnimatorSet animatorSet4 = new AnimatorSet();
        this.f24771o = animatorSet4;
        animatorSet4.setDuration(250L);
        animatorSet4.addListener(new f());
        animatorSet4.play(valueAnimatorOfFloat2).with(J(dimension, 0.0f, viewFindViewById)).with(J(dimension, 0.0f, viewGroup));
        AnimatorSet animatorSet5 = new AnimatorSet();
        this.f24772p = animatorSet5;
        animatorSet5.setDuration(250L);
        animatorSet5.addListener(new g());
        animatorSet5.play(valueAnimatorOfFloat2).with(J(dimension2, 0.0f, viewFindViewById)).with(J(dimension2, 0.0f, viewGroup));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f24773q = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.setDuration(250L);
        valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.exoplayer2.ui.z
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f24919a.H(valueAnimator);
            }
        });
        valueAnimatorOfFloat3.addListener(new h());
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.f24774r = valueAnimatorOfFloat4;
        valueAnimatorOfFloat4.setDuration(250L);
        valueAnimatorOfFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.exoplayer2.ui.a0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f24714a.I(valueAnimator);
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
        this.f24770n.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C() {
        O(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D() {
        this.f24768l.start();
        N(this.f24777u, 2000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E() {
        this.f24769m.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        View view = this.f24758b;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup = this.f24759c;
        if (viewGroup != null) {
            viewGroup.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup2 = this.f24761e;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(fFloatValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        View view = this.f24758b;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup = this.f24759c;
        if (viewGroup != null) {
            viewGroup.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup2 = this.f24761e;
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
            view.post(new Runnable() { // from class: com.google.android.exoplayer2.ui.x
                @Override // java.lang.Runnable
                public final void run() {
                    this.f24917a.R();
                }
            });
        }
        boolean z10 = i12 - i10 != i16 - i14;
        if (this.A || !z10) {
            return;
        }
        view.post(new Runnable() { // from class: com.google.android.exoplayer2.ui.y
            @Override // java.lang.Runnable
            public final void run() {
                this.f24918a.L();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L() {
        int i10;
        if (this.f24762f == null || this.f24763g == null) {
            return;
        }
        int width = (this.f24757a.getWidth() - this.f24757a.getPaddingLeft()) - this.f24757a.getPaddingRight();
        while (true) {
            if (this.f24763g.getChildCount() <= 1) {
                break;
            }
            int childCount = this.f24763g.getChildCount() - 2;
            View childAt = this.f24763g.getChildAt(childCount);
            this.f24763g.removeViewAt(childCount);
            this.f24762f.addView(childAt, 0);
        }
        View view = this.f24767k;
        if (view != null) {
            view.setVisibility(8);
        }
        int iA = A(this.f24765i);
        int childCount2 = this.f24762f.getChildCount() - 1;
        for (int i11 = 0; i11 < childCount2; i11++) {
            iA += A(this.f24762f.getChildAt(i11));
        }
        if (iA <= width) {
            ViewGroup viewGroup = this.f24764h;
            if (viewGroup == null || viewGroup.getVisibility() != 0 || this.f24774r.isStarted()) {
                return;
            }
            this.f24773q.cancel();
            this.f24774r.start();
            return;
        }
        View view2 = this.f24767k;
        if (view2 != null) {
            view2.setVisibility(0);
            iA += A(this.f24767k);
        }
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = this.f24762f.getChildAt(i12);
            iA -= A(childAt2);
            arrayList.add(childAt2);
            if (iA <= width) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.f24762f.removeViews(0, arrayList.size());
        for (i10 = 0; i10 < arrayList.size(); i10++) {
            this.f24763g.addView((View) arrayList.get(i10), this.f24763g.getChildCount() - 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M(View view) {
        resetHideCallbacks();
        if (view.getId() == R$id.f24557z) {
            this.f24773q.start();
        } else if (view.getId() == R$id.f24556y) {
            this.f24774r.start();
        }
    }

    private void N(Runnable runnable, long j10) {
        if (j10 >= 0) {
            this.f24757a.postDelayed(runnable, j10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O(int i10) {
        int i11 = this.f24782z;
        this.f24782z = i10;
        if (i10 == 2) {
            this.f24757a.setVisibility(8);
        } else if (i11 == 2) {
            this.f24757a.setVisibility(0);
        }
        if (i11 != i10) {
            this.f24757a.c0();
        }
    }

    private boolean P(View view) {
        int id2 = view.getId();
        return id2 == R$id.f24536e || id2 == R$id.G || id2 == R$id.f24555x || id2 == R$id.K || id2 == R$id.L || id2 == R$id.f24548q || id2 == R$id.f24549r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q() {
        if (!this.C) {
            O(0);
            resetHideCallbacks();
            return;
        }
        int i10 = this.f24782z;
        if (i10 == 1) {
            this.f24771o.start();
        } else if (i10 == 2) {
            this.f24772p.start();
        } else if (i10 == 3) {
            this.B = true;
        } else if (i10 == 4) {
            return;
        }
        resetHideCallbacks();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R() {
        ViewGroup viewGroup = this.f24761e;
        if (viewGroup != null) {
            viewGroup.setVisibility(this.A ? 0 : 4);
        }
        if (this.f24766j != null) {
            int dimensionPixelSize = this.f24757a.getResources().getDimensionPixelSize(R$dimen.f24511d);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f24766j.getLayoutParams();
            if (marginLayoutParams != null) {
                if (this.A) {
                    dimensionPixelSize = 0;
                }
                marginLayoutParams.bottomMargin = dimensionPixelSize;
                this.f24766j.setLayoutParams(marginLayoutParams);
            }
            View view = this.f24766j;
            if (view instanceof com.google.android.exoplayer2.ui.g) {
                com.google.android.exoplayer2.ui.g gVar = (com.google.android.exoplayer2.ui.g) view;
                if (this.A) {
                    gVar.hideScrubber(true);
                } else {
                    int i10 = this.f24782z;
                    if (i10 == 1) {
                        gVar.hideScrubber(false);
                    } else if (i10 != 3) {
                        gVar.showScrubber();
                    }
                }
            }
        }
        for (View view2 : this.f24781y) {
            view2.setVisibility((this.A && P(view2)) ? 4 : 0);
        }
    }

    private boolean S() {
        int width = (this.f24757a.getWidth() - this.f24757a.getPaddingLeft()) - this.f24757a.getPaddingRight();
        int height = (this.f24757a.getHeight() - this.f24757a.getPaddingBottom()) - this.f24757a.getPaddingTop();
        int iA = A(this.f24759c);
        ViewGroup viewGroup = this.f24759c;
        int paddingLeft = iA - (viewGroup != null ? viewGroup.getPaddingLeft() + this.f24759c.getPaddingRight() : 0);
        int iZ = z(this.f24759c);
        ViewGroup viewGroup2 = this.f24759c;
        return width <= Math.max(paddingLeft, A(this.f24765i) + A(this.f24767k)) || height <= (iZ - (viewGroup2 != null ? viewGroup2.getPaddingTop() + this.f24759c.getPaddingBottom() : 0)) + (z(this.f24760d) * 2);
    }

    private void y(float f10) {
        if (this.f24764h != null) {
            this.f24764h.setTranslationX((int) (r0.getWidth() * (1.0f - f10)));
        }
        ViewGroup viewGroup = this.f24765i;
        if (viewGroup != null) {
            viewGroup.setAlpha(1.0f - f10);
        }
        ViewGroup viewGroup2 = this.f24762f;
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
        return view != null && this.f24781y.contains(view);
    }

    public void hide() {
        int i10 = this.f24782z;
        if (i10 == 3 || i10 == 2) {
            return;
        }
        removeHideCallbacks();
        if (!this.C) {
            C();
        } else if (this.f24782z == 1) {
            E();
        } else {
            B();
        }
    }

    public void hideImmediately() {
        int i10 = this.f24782z;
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
        return this.f24782z == 0 && this.f24757a.isVisible();
    }

    public void onAttachedToWindow() {
        this.f24757a.addOnLayoutChangeListener(this.f24780x);
    }

    public void onDetachedFromWindow() {
        this.f24757a.removeOnLayoutChangeListener(this.f24780x);
    }

    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        View view = this.f24758b;
        if (view != null) {
            view.layout(0, 0, i12 - i10, i13 - i11);
        }
    }

    public void removeHideCallbacks() {
        this.f24757a.removeCallbacks(this.f24779w);
        this.f24757a.removeCallbacks(this.f24776t);
        this.f24757a.removeCallbacks(this.f24778v);
        this.f24757a.removeCallbacks(this.f24777u);
    }

    public void resetHideCallbacks() {
        if (this.f24782z == 3) {
            return;
        }
        removeHideCallbacks();
        int showTimeoutMs = this.f24757a.getShowTimeoutMs();
        if (showTimeoutMs > 0) {
            if (!this.C) {
                N(this.f24779w, showTimeoutMs);
            } else if (this.f24782z == 1) {
                N(this.f24777u, 2000L);
            } else {
                N(this.f24778v, showTimeoutMs);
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
            this.f24781y.remove(view);
            return;
        }
        if (this.A && P(view)) {
            view.setVisibility(4);
        } else {
            view.setVisibility(0);
        }
        this.f24781y.add(view);
    }

    public void show() {
        if (!this.f24757a.isVisible()) {
            this.f24757a.setVisibility(0);
            this.f24757a.k0();
            this.f24757a.g0();
        }
        Q();
    }
}
