package com.fyber.inneractive.sdk.renderers;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveAdViewUnitController;
import com.fyber.inneractive.sdk.external.InneractiveAdViewVideoContentController;
import com.fyber.inneractive.sdk.external.InneractiveContentController;
import com.fyber.inneractive.sdk.external.InneractiveNativeVideoContentController;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.external.VideoContentListener;
import com.fyber.inneractive.sdk.flow.t0;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.l0;
import com.fyber.inneractive.sdk.util.m0;
import com.fyber.inneractive.sdk.util.n0;

/* JADX INFO: loaded from: classes5.dex */
public class p extends e implements com.fyber.inneractive.sdk.interfaces.d, InneractiveNativeVideoContentController.Renderer, m0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public FrameLayout f18617l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.ui.m f18618m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public VideoContentListener f18619n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ViewGroup f18621p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public d0 f18622q;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public n f18625t;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final m f18620o = new m(this);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f18623r = 0.0f;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Rect f18624s = new Rect();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f18626u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final o f18627v = new o(this);

    public void K() {
        com.fyber.inneractive.sdk.flow.x xVar = this.f15555b;
        if (xVar != null) {
            t0 t0Var = (t0) xVar;
            if (t0Var.f15917j) {
                return;
            }
            t0Var.f15917j = true;
            G();
        }
    }

    @Override // com.fyber.inneractive.sdk.interfaces.d
    public final void a(int i10) {
    }

    public void b(ViewGroup viewGroup) {
        a(viewGroup);
    }

    @Override // com.fyber.inneractive.sdk.flow.b0, com.fyber.inneractive.sdk.external.InneractiveAdRenderer
    public void destroy() {
        this.f18619n = null;
        t();
        super.destroy();
    }

    @Override // com.fyber.inneractive.sdk.interfaces.d
    public final int e() {
        return 0;
    }

    @Override // com.fyber.inneractive.sdk.interfaces.d
    public final void m() {
        com.fyber.inneractive.sdk.ui.controller.b bVar = this.f18594k;
        if (bVar != null) {
            ((com.fyber.inneractive.sdk.player.controller.s) bVar).b(false);
        }
    }

    @Override // com.fyber.inneractive.sdk.interfaces.d
    public final int o() {
        return 0;
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveNativeVideoContentController.Renderer
    public final void pauseVideo() {
        com.fyber.inneractive.sdk.ui.controller.b bVar = this.f18594k;
        if (bVar != null) {
            ((com.fyber.inneractive.sdk.player.controller.s) bVar).z();
        }
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveNativeVideoContentController.Renderer
    public final void playVideo() {
        com.fyber.inneractive.sdk.ui.controller.b bVar = this.f18594k;
        if (bVar != null) {
            ((com.fyber.inneractive.sdk.player.controller.s) bVar).c(0);
        }
    }

    @Override // com.fyber.inneractive.sdk.interfaces.d
    public final void q() {
    }

    @Override // com.fyber.inneractive.sdk.interfaces.d
    public final void r() {
        com.fyber.inneractive.sdk.player.controller.q qVar;
        com.fyber.inneractive.sdk.ui.controller.b bVar = this.f18594k;
        if (bVar != null) {
            com.fyber.inneractive.sdk.player.controller.s sVar = (com.fyber.inneractive.sdk.player.controller.s) bVar;
            IAlog.a("%sfullscreenExited called", IAlog.a(sVar));
            sVar.E = false;
            sVar.j(sVar.D);
            com.fyber.inneractive.sdk.player.f fVar = sVar.f16479a;
            if (fVar == null || (qVar = fVar.f18184a) == null) {
                return;
            }
            sVar.a(qVar.f16458e);
            sVar.a(sVar.f16479a.f18184a.b());
        }
    }

    @Override // com.fyber.inneractive.sdk.interfaces.d
    public final void t() {
        ViewGroup viewGroup;
        n nVar = this.f18625t;
        if (nVar != null && (viewGroup = this.f18621p) != null) {
            viewGroup.removeCallbacks(nVar);
            this.f18625t = null;
        }
        l0.f18811a.a(this.f18621p);
        IAlog.a("%sunbind called. root is %s", IAlog.a(this), this.f18621p);
        if (this.f18594k != null) {
            IAlog.a("%sdestroying video ui controller", IAlog.a(this));
            com.fyber.inneractive.sdk.player.controller.s sVar = (com.fyber.inneractive.sdk.player.controller.s) this.f18594k;
            sVar.getClass();
            sVar.f16485g = null;
            ((com.fyber.inneractive.sdk.player.controller.s) this.f18594k).destroy();
            this.f18594k = null;
        }
        if (this.f18618m != null) {
            this.f18621p.setLayoutTransition(null);
            this.f18621p.removeView(this.f18617l);
            this.f18618m.destroy();
            this.f18618m = null;
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.b0
    public final Context y() {
        return c(this.f18621p);
    }

    @Override // com.fyber.inneractive.sdk.flow.b0
    public View z() {
        return this.f18617l;
    }

    public boolean a(com.fyber.inneractive.sdk.flow.x xVar) {
        return xVar instanceof t0;
    }

    @Override // com.fyber.inneractive.sdk.interfaces.d
    public final boolean b(View view) {
        return view != null && view.equals(this.f18621p);
    }

    public void a(ViewGroup viewGroup) {
        InneractiveAdSpot inneractiveAdSpot = this.f15554a;
        if (inneractiveAdSpot == null) {
            IAlog.f("%sYou must set the spot to render before calling renderAd", IAlog.a(this));
            return;
        }
        this.f18621p = viewGroup;
        InneractiveUnitController selectedUnitController = inneractiveAdSpot.getSelectedUnitController();
        if (!a(selectedUnitController)) {
            IAlog.f("%sWrong type of unit controller found. Expecting InneractiveAdViewUnitController", IAlog.a(this));
        } else {
            this.f18619n = a(selectedUnitController.getSelectedContentController());
        }
        this.f18626u = false;
        this.f18617l = new FrameLayout(viewGroup.getContext());
        com.fyber.inneractive.sdk.flow.x xVar = this.f15555b;
        com.fyber.inneractive.sdk.player.t tVar = xVar != null ? ((t0) xVar).f15916i : null;
        Context context = viewGroup.getContext();
        d0 d0VarA = a(tVar);
        this.f18622q = d0VarA;
        if (d0VarA != null) {
            this.f18618m = d0VarA.a(context, ((t0) this.f15555b).f15970c);
            this.f18594k = (com.fyber.inneractive.sdk.player.controller.s) this.f18622q.a(this.f15554a, (t0) this.f15555b);
            this.f18621p.addView(this.f18617l, new ViewGroup.LayoutParams(-1, -2));
            this.f18621p.setLayoutTransition(null);
            this.f18617l.addView((View) this.f18618m, new FrameLayout.LayoutParams(-2, -2, 17));
            com.fyber.inneractive.sdk.player.controller.s sVar = (com.fyber.inneractive.sdk.player.controller.s) this.f18594k;
            o oVar = this.f18627v;
            sVar.getClass();
            sVar.f16485g = oVar;
            com.fyber.inneractive.sdk.player.controller.s sVar2 = (com.fyber.inneractive.sdk.player.controller.s) this.f18594k;
            this.f18622q.b();
            sVar2.b(false);
            this.f18622q.a(this.f18620o);
            n0 n0Var = l0.f18811a;
            ViewGroup viewGroup2 = this.f18621p;
            n0Var.getClass();
            n0Var.a(viewGroup2.getContext(), viewGroup2, this);
        }
    }

    public boolean a(InneractiveUnitController inneractiveUnitController) {
        return inneractiveUnitController instanceof InneractiveAdViewUnitController;
    }

    public VideoContentListener a(InneractiveContentController inneractiveContentController) {
        if (!(inneractiveContentController instanceof InneractiveAdViewVideoContentController)) {
            IAlog.f("%sContent controller expected to be InneractiveFullscreenVideoContentController and is %s", IAlog.a(this), inneractiveContentController.getClass().getSimpleName());
            return null;
        }
        return (VideoContentListener) ((InneractiveAdViewVideoContentController) inneractiveContentController).getEventsListener();
    }

    @Override // com.fyber.inneractive.sdk.util.m0
    public final void a(float f10, Rect rect) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        if (this.f18623r == f10 && this.f18624s.equals(rect)) {
            return;
        }
        this.f18623r = f10;
        this.f18624s.set(rect);
        com.fyber.inneractive.sdk.ui.controller.b bVar = this.f18594k;
        if (bVar != null) {
            ((com.fyber.inneractive.sdk.player.controller.s) bVar).D = false;
            ((com.fyber.inneractive.sdk.player.ui.e) this.f18618m).e();
            ((com.fyber.inneractive.sdk.player.controller.s) this.f18594k).a(f10);
        }
        if (f10 > 0.0f) {
            n nVar = this.f18625t;
            if (nVar != null && (viewGroup2 = this.f18621p) != null) {
                viewGroup2.removeCallbacks(nVar);
                this.f18625t = null;
            }
            n nVar2 = new n(this);
            this.f18625t = nVar2;
            this.f18621p.postDelayed(nVar2, 100L);
            return;
        }
        n nVar3 = this.f18625t;
        if (nVar3 == null || (viewGroup = this.f18621p) == null) {
            return;
        }
        viewGroup.removeCallbacks(nVar3);
        this.f18625t = null;
    }

    public d0 a(com.fyber.inneractive.sdk.player.t tVar) {
        if (tVar == null || tVar.f18265f == null) {
            return null;
        }
        return new a(tVar);
    }
}
