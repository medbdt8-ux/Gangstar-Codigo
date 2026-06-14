package com.bytedance.adsdk.ugeno.mo;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.Scroller;
import com.bytedance.adsdk.ugeno.jpc.lnr;
import com.singular.sdk.internal.Constants;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
public abstract class qdl<T> extends FrameLayout implements lnr.mml {
    private static final Interpolator bqt = new Interpolator() { // from class: com.bytedance.adsdk.ugeno.mo.qdl.1
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    };
    private int aaj;
    private C0176qdl bch;
    private boolean bjy;
    private int exc;
    private boolean exu;
    private boolean fs;
    private int jl;
    private int jpc;
    private boolean jtx;
    private int jyq;
    private final Runnable koa;
    private com.bytedance.adsdk.ugeno.mo.qdl.qdl ljh;
    protected Context lnr;
    private int mml;
    private int mo;
    private int mzz;
    private FrameLayout oth;
    protected List<T> qdl;
    private boolean rdp;
    private float rq;
    private String to;
    private int tvp;

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    protected com.bytedance.adsdk.ugeno.jpc.lnr f11850ud;
    private com.bytedance.adsdk.ugeno.mo.lnr uw;
    private final Runnable vu;

    /* JADX INFO: renamed from: wd, reason: collision with root package name */
    private int f11851wd;
    private Scroller xmv;
    private boolean yt;

    public class lnr extends com.bytedance.adsdk.ugeno.jpc.lnr {
        public lnr(Context context) {
            super(context);
        }

        private MotionEvent qdl(MotionEvent motionEvent) {
            float width = getWidth();
            float height = getHeight();
            motionEvent.setLocation((motionEvent.getY() / height) * width, (motionEvent.getX() / width) * height);
            return motionEvent;
        }

        @Override // com.bytedance.adsdk.ugeno.jpc.lnr, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (!qdl.this.bjy) {
                return false;
            }
            try {
                if (qdl.this.jyq != 1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(qdl(motionEvent));
                qdl(motionEvent);
                return zOnInterceptTouchEvent;
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }

        @Override // com.bytedance.adsdk.ugeno.jpc.lnr, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            if (!qdl.this.bjy) {
                return false;
            }
            try {
                return qdl.this.jyq == 1 ? super.onTouchEvent(qdl(motionEvent)) : super.onTouchEvent(motionEvent);
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.mo.qdl$qdl, reason: collision with other inner class name */
    class C0176qdl extends com.bytedance.adsdk.ugeno.jpc.ud {
        C0176qdl() {
        }

        @Override // com.bytedance.adsdk.ugeno.jpc.ud
        public int qdl(Object obj) {
            return -2;
        }

        @Override // com.bytedance.adsdk.ugeno.jpc.ud
        public boolean qdl(View view, Object obj) {
            return view == obj;
        }

        @Override // com.bytedance.adsdk.ugeno.jpc.ud
        public int qdl() {
            if (qdl.this.rdp) {
                return 1024;
            }
            return qdl.this.qdl.size();
        }

        @Override // com.bytedance.adsdk.ugeno.jpc.ud
        public Object qdl(ViewGroup viewGroup, int i10) {
            View viewQdl = qdl.this.qdl(i10, mml.qdl(qdl.this.rdp, i10, qdl.this.qdl.size()));
            viewGroup.addView(viewQdl);
            return viewQdl;
        }

        @Override // com.bytedance.adsdk.ugeno.jpc.ud
        public void qdl(ViewGroup viewGroup, int i10, Object obj) {
            viewGroup.removeView((View) obj);
        }

        @Override // com.bytedance.adsdk.ugeno.jpc.ud
        public float qdl(int i10) {
            if (qdl.this.rq <= 0.0f) {
                return 1.0f;
            }
            return 1.0f / qdl.this.rq;
        }
    }

    private class ud extends Scroller {
        public ud(Context context, Interpolator interpolator) {
            super(context, interpolator);
        }

        @Override // android.widget.Scroller
        public void startScroll(int i10, int i11, int i12, int i13, int i14) {
            super.startScroll(i10, i11, i12, i13, qdl.this.mo);
        }

        @Override // android.widget.Scroller
        public void startScroll(int i10, int i11, int i12, int i13) {
            super.startScroll(i10, i11, i12, i13, qdl.this.mo);
        }
    }

    public qdl(Context context) {
        super(context);
        this.qdl = new CopyOnWriteArrayList();
        this.mml = 2000;
        this.mzz = 500;
        this.mo = 500;
        this.f11851wd = 0;
        this.jpc = -1;
        this.tvp = -1;
        this.to = Constants.NORMAL;
        this.rq = 1.0f;
        this.fs = true;
        this.exu = true;
        this.rdp = true;
        this.bjy = true;
        this.jl = 0;
        this.exc = 0;
        this.aaj = 0;
        this.jyq = 0;
        this.koa = new Runnable() { // from class: com.bytedance.adsdk.ugeno.mo.qdl.2
            @Override // java.lang.Runnable
            public void run() {
                int currentItem = qdl.this.f11850ud.getCurrentItem() + 1;
                if (qdl.this.rdp) {
                    if (currentItem >= 1024) {
                        qdl.this.f11850ud.qdl(512, false);
                        return;
                    } else {
                        qdl.this.f11850ud.qdl(currentItem, true);
                        return;
                    }
                }
                com.bytedance.adsdk.ugeno.jpc.ud adapter = qdl.this.f11850ud.getAdapter();
                if (adapter != null) {
                    if (currentItem >= adapter.qdl()) {
                        qdl.this.f11850ud.qdl(0, false);
                    } else {
                        qdl.this.f11850ud.qdl(currentItem, true);
                    }
                }
            }
        };
        this.vu = new Runnable() { // from class: com.bytedance.adsdk.ugeno.mo.qdl.3
            @Override // java.lang.Runnable
            public void run() {
                if (qdl.this.exu) {
                    int currentItem = qdl.this.f11850ud.getCurrentItem() + 1;
                    if (qdl.this.rdp) {
                        if (currentItem >= 1024) {
                            qdl.this.f11850ud.qdl(512, false);
                        } else {
                            qdl.this.f11850ud.qdl(currentItem, true);
                        }
                        qdl qdlVar = qdl.this;
                        qdlVar.postDelayed(qdlVar.vu, qdl.this.mml);
                        return;
                    }
                    com.bytedance.adsdk.ugeno.jpc.ud adapter = qdl.this.f11850ud.getAdapter();
                    if (adapter != null) {
                        if (currentItem >= adapter.qdl()) {
                            qdl.this.f11850ud.qdl(0, false);
                            qdl qdlVar2 = qdl.this;
                            qdlVar2.postDelayed(qdlVar2.vu, qdl.this.mml);
                        } else {
                            qdl.this.f11850ud.qdl(currentItem, true);
                            qdl qdlVar3 = qdl.this;
                            qdlVar3.postDelayed(qdlVar3.vu, qdl.this.mml);
                        }
                    }
                }
            }
        };
        this.lnr = context;
        this.oth = new FrameLayout(context);
        this.f11850ud = qdl();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        this.oth.addView(this.f11850ud, layoutParams);
        addView(this.oth);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.exu) {
            int action = motionEvent.getAction();
            if (action == 1 || action == 3 || action == 4) {
                if (!this.jtx) {
                    mzz();
                }
            } else if (action == 0) {
                mo();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void exu(int i10) {
        qdl(this.to, this.f11851wd, this.jpc, this.tvp, true);
        if (this.bch == null) {
            this.bch = new C0176qdl();
            this.f11850ud.qdl((lnr.mml) this);
            this.f11850ud.setAdapter(this.bch);
        }
        if (this.rdp) {
            if (i10 >= 1024) {
                this.f11850ud.qdl(512, false);
                return;
            } else {
                this.f11850ud.qdl(i10, true);
                return;
            }
        }
        if (i10 < 0 || i10 >= this.qdl.size()) {
            return;
        }
        this.f11850ud.qdl(i10, true);
    }

    @Override // com.bytedance.adsdk.ugeno.jpc.lnr.mml
    public void fs(int i10) {
        if (i10 == 1 && this.jtx) {
            mo();
        }
        com.bytedance.adsdk.ugeno.mo.lnr lnrVar = this.uw;
        if (lnrVar != null) {
            lnrVar.qdl(this.rdp, i10);
        }
    }

    public com.bytedance.adsdk.ugeno.jpc.ud getAdapter() {
        return this.f11850ud.getAdapter();
    }

    public int getCurrentItem() {
        return this.f11850ud.getCurrentItem();
    }

    public com.bytedance.adsdk.ugeno.jpc.lnr getViewPager() {
        return this.f11850ud;
    }

    @Override // com.bytedance.adsdk.ugeno.jpc.lnr.mml
    public void rq(int i10) {
        if (this.uw != null) {
            int iQdl = mml.qdl(this.rdp, i10, this.qdl.size());
            this.uw.qdl(this.rdp, iQdl, i10, iQdl == 0, iQdl == this.qdl.size() - 1);
        }
        if (this.fs) {
            this.ljh.qdl(i10);
        }
    }

    public void setOnPageChangeListener(com.bytedance.adsdk.ugeno.mo.lnr lnrVar) {
        this.uw = lnrVar;
    }

    public void setTwoItems(boolean z10) {
        this.yt = z10;
    }

    public abstract View to(int i10);

    public qdl tvp(int i10) {
        this.tvp = i10;
        qdl(this.to, this.f11851wd, this.jpc, i10, true);
        return this;
    }

    public qdl<T> jpc(int i10) {
        this.jpc = i10;
        qdl(this.to, this.f11851wd, i10, this.tvp, true);
        return this;
    }

    public qdl lnr(float f10) {
        this.ljh.setIndicatorX(f10);
        return this;
    }

    public qdl mml(float f10) {
        this.ljh.setIndicatorY(f10);
        return this;
    }

    public qdl mo(int i10) {
        this.ljh.setUnSelectedColor(i10);
        return this;
    }

    public qdl mzz(int i10) {
        this.ljh.setSelectedColor(i10);
        return this;
    }

    public com.bytedance.adsdk.ugeno.jpc.lnr qdl() {
        return new lnr(getContext());
    }

    public qdl ud(float f10) {
        this.ljh.setIndicatorHeight((int) f10);
        return this;
    }

    public qdl wd(int i10) {
        this.f11851wd = i10;
        qdl(this.to, i10, this.jpc, this.tvp, true);
        return this;
    }

    public qdl lnr(int i10) {
        this.mo = i10;
        if (this.xmv == null) {
            this.xmv = new ud(this.lnr, bqt);
        }
        this.f11850ud.setScroller(this.xmv);
        return this;
    }

    public qdl mml(int i10) {
        this.mml = i10;
        mzz();
        return this;
    }

    public void mo() {
        removeCallbacks(this.vu);
    }

    public qdl mzz(float f10) {
        this.rq = f10;
        return this;
    }

    public qdl qdl(String str) {
        if (TextUtils.equals(str, "rectangle")) {
            this.ljh = new com.bytedance.adsdk.ugeno.mo.qdl.lnr(this.lnr);
        } else {
            this.ljh = new com.bytedance.adsdk.ugeno.mo.qdl.ud(this.lnr);
        }
        addView(this.ljh, new FrameLayout.LayoutParams(-2, -2));
        return this;
    }

    public qdl ud() {
        this.ljh.qdl();
        return this;
    }

    private boolean wd() {
        return this.qdl.size() <= 2 && this.rdp;
    }

    public qdl mzz(boolean z10) {
        this.jtx = z10;
        return this;
    }

    public qdl ud(String str) {
        this.ljh.setIndicatorDirection(str);
        return this;
    }

    public qdl mml(boolean z10) {
        this.ljh.setLoop(z10);
        if (this.rdp != z10) {
            int iQdl = mml.qdl(z10, this.f11850ud.getCurrentItem(), this.qdl.size());
            this.rdp = z10;
            C0176qdl c0176qdl = this.bch;
            if (c0176qdl != null) {
                c0176qdl.lnr();
                this.f11850ud.setCurrentItem(iQdl);
            }
        }
        return this;
    }

    public void mzz() {
        removeCallbacks(this.vu);
        postDelayed(this.vu, this.mml);
    }

    public qdl ud(int i10) {
        this.mzz = i10;
        return this;
    }

    public qdl ud(boolean z10) {
        this.bjy = z10;
        return this;
    }

    public qdl lnr(boolean z10) {
        this.fs = z10;
        return this;
    }

    public qdl qdl(float f10) {
        this.ljh.setIndicatorWidth((int) f10);
        return this;
    }

    public qdl lnr(String str) {
        this.to = str;
        qdl(str, this.f11851wd, this.jpc, this.tvp, true);
        return this;
    }

    public qdl qdl(int i10) {
        this.jyq = i10;
        return this;
    }

    public qdl qdl(boolean z10) {
        this.exu = z10;
        mzz();
        return this;
    }

    public void lnr() {
        int i10;
        qdl(this.to, this.f11851wd, this.jpc, this.tvp, true);
        if (this.bch == null) {
            this.bch = new C0176qdl();
            this.f11850ud.qdl((lnr.mml) this);
            this.f11850ud.setAdapter(this.bch);
        }
        int i11 = this.jl;
        if (i11 < 0 || i11 >= this.qdl.size()) {
            this.jl = 0;
        }
        if (this.rdp) {
            i10 = this.jl + 512;
        } else {
            i10 = this.jl;
        }
        this.f11850ud.qdl(i10, true);
        if (!this.rdp) {
            rq(i10);
        }
        if (this.exu) {
            mzz();
        }
    }

    public void qdl(String str, int i10, int i11, int i12, boolean z10) {
        C0176qdl c0176qdl = this.bch;
        if (c0176qdl != null) {
            c0176qdl.lnr();
        }
        this.f11850ud.setPageMargin(i10);
        if (i11 > 0 || i12 > 0) {
            if (this.jyq == 1) {
                this.f11850ud.setPadding(0, i11 + i10, 0, i12 + i10);
            } else {
                this.f11850ud.setPadding(i11 + i10, 0, i12 + i10, 0);
            }
            this.oth.setClipChildren(false);
            this.f11850ud.setClipChildren(false);
            this.f11850ud.setClipToPadding(false);
        }
        if (this.jyq == 1) {
            com.bytedance.adsdk.ugeno.mo.ud.mml mmlVar = new com.bytedance.adsdk.ugeno.mo.ud.mml();
            mmlVar.qdl(str);
            this.f11850ud.qdl(true, (lnr.mzz) mmlVar);
            this.f11850ud.setOverScrollMode(2);
        } else if (TextUtils.equals(str, "linear")) {
            this.f11850ud.qdl(false, (lnr.mzz) new com.bytedance.adsdk.ugeno.mo.ud.lnr());
        } else if (TextUtils.equals(str, "cube")) {
            this.f11850ud.qdl(false, (lnr.mzz) new com.bytedance.adsdk.ugeno.mo.ud.qdl());
        } else if (TextUtils.equals(str, "fade")) {
            this.f11850ud.qdl(false, (lnr.mzz) new com.bytedance.adsdk.ugeno.mo.ud.ud());
        } else {
            this.f11850ud.qdl(false, (lnr.mzz) null);
        }
        this.f11850ud.setOffscreenPageLimit((int) this.rq);
    }

    public void mml() {
        mo();
        if (this.bch != null) {
            this.f11850ud.ud((lnr.mml) this);
            this.f11850ud.setAdapter(null);
            this.bch = null;
            this.f11850ud.removeAllViews();
            this.qdl.clear();
            this.ljh.lnr();
        }
    }

    public View qdl(int i10, int i11) {
        if (this.qdl.size() == 0) {
            return new View(getContext());
        }
        View view = to(i11);
        FrameLayout frameLayout = new FrameLayout(getContext());
        if (view instanceof ViewGroup) {
            frameLayout.setClipChildren(true);
        }
        if (wd()) {
            view.setTag("two_items_tag");
        }
        if (view.getParent() instanceof ViewGroup) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        frameLayout.addView(view, layoutParams);
        frameLayout.addView(new View(getContext()), new FrameLayout.LayoutParams(-1, -1));
        if (wd()) {
            frameLayout.setTag(Integer.valueOf(i10));
        }
        return frameLayout;
    }

    public qdl<T> qdl(T t10) {
        if (t10 != null) {
            this.qdl.add(t10);
            if (this.fs) {
                this.ljh.ud();
            }
        }
        C0176qdl c0176qdl = this.bch;
        if (c0176qdl != null) {
            c0176qdl.lnr();
            this.ljh.qdl(this.jl, this.f11850ud.getCurrentItem());
        }
        return this;
    }

    @Override // com.bytedance.adsdk.ugeno.jpc.lnr.mml
    public void qdl(int i10, float f10, int i11) {
        com.bytedance.adsdk.ugeno.mo.lnr lnrVar = this.uw;
        if (lnrVar != null) {
            boolean z10 = this.rdp;
            lnrVar.qdl(z10, mml.qdl(z10, i10, this.qdl.size()), f10, i11);
        }
        if (wd()) {
            qdl(i10, findViewWithTag(Integer.valueOf(i10)));
            if (f10 > 0.0f) {
                int i12 = i10 + 1;
                qdl(i12, findViewWithTag(Integer.valueOf(i12)));
            }
        }
    }

    private void qdl(int i10, View view) {
        View viewFindViewWithTag;
        if ((view instanceof ViewGroup) && (viewFindViewWithTag = view.findViewWithTag("two_items_tag")) == null) {
            T t10 = this.qdl.get(mml.qdl(true, i10, this.qdl.size()));
            if (t10 == null) {
                return;
            }
            if (t10 instanceof com.bytedance.adsdk.ugeno.ud.lnr) {
                viewFindViewWithTag = ((com.bytedance.adsdk.ugeno.ud.lnr) t10).rq();
            } else if (t10 instanceof View) {
                viewFindViewWithTag = (View) t10;
            }
            if (viewFindViewWithTag == null) {
                return;
            }
            if (viewFindViewWithTag.getParent() instanceof ViewGroup) {
                ((ViewGroup) viewFindViewWithTag.getParent()).removeView(viewFindViewWithTag);
            }
            ((ViewGroup) view).addView(viewFindViewWithTag);
        }
    }
}
