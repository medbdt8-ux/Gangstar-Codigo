package com.instagram.common.viewpoint.core;

import android.R;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class KE extends AbstractC2476c3 {
    public static byte[] A0k;
    public static String[] A0l = {"fr3Y9tf6ePgTPq", "pEcG", "X6n0DjY1D3c56kEYNT7NkudbHULcUpi8", "xLfqb7j3EStc", "2nglUwJ7J1gVDM", "1eQzmRPEbuFcZFemJlVYaDXjMdIAS51D", "mnsD3rfSZRPYnMaeA3V0PZWjFbonJuRI", "JvQjcWyuZKXxmxTpCuNSfYxSgxmPRmOD"};
    public static final int A0m;
    public static final int A0n;
    public static final int A0o;
    public static final int A0p;
    public static final int A0q;
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public Handler A08;
    public View A09;
    public InputMethodManager A0A;
    public LinearLayout A0B;
    public LinearLayout A0C;
    public TextView A0D;
    public AbstractC2928jd A0E;
    public AbstractRunnableC2250Wc A0F;
    public M6 A0G;
    public C2392ah A0H;
    public M3 A0I;
    public C2480c7 A0J;
    public C2512cd A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public final Handler A0Z;
    public final View A0a;
    public final AbstractC2015Mt A0b;
    public final VI A0c;
    public final InterfaceC2441bU A0d;
    public final InterfaceC2454bh A0e;
    public final C2455bi A0f;
    public final DZ A0g;
    public final Runnable A0h;
    public final boolean A0i;
    public final boolean A0j;

    public static String A0I(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0k, i10, i10 + i11);
        int i13 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A0l;
            if (strArr[3].length() == strArr[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0l;
            strArr2[3] = "BAn7g4Tg6kNh";
            strArr2[1] = "sSvO";
            if (i13 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 34);
            i13++;
        }
    }

    public static void A0W() {
        A0k = new byte[]{75, 68, 65, 75, 67, 119, 91, 71, 93, 90, 75, 77, 86, 81, 79, 74, 75, 96, 82, 90, 75, 87, 80, 91, 107, 109, 123, 108, 125, 114, 119, 125, 117, 65, 120, 119, 114, 106, 123, 108, 123, 122, 98, 124, 123, 113, 122, 98, 65};
    }

    static {
        A0W();
        A0o = XV.A0E;
        A0m = XV.A0I;
        A0q = XV.A0U;
        A0n = P3.A02(-1, 77);
        A0p = XV.A05;
    }

    public KE(C2480c7 c2480c7) {
        super(c2480c7, true);
        this.A02 = 0;
        this.A0L = false;
        this.A0T = false;
        this.A0V = false;
        this.A0W = false;
        this.A0X = false;
        this.A0U = false;
        this.A0Y = false;
        this.A0P = false;
        this.A0R = false;
        this.A0Q = false;
        this.A0O = false;
        this.A07 = 0;
        this.A01 = 0;
        this.A0S = false;
        this.A0Z = new Handler(Looper.getMainLooper());
        this.A0h = new RunnableC2497cO(this);
        this.A0N = false;
        this.A08 = new Handler(Looper.getMainLooper());
        this.A0A = (InputMethodManager) c2480c7.A06().getSystemService(A0I(12, 12, 29));
        this.A0J = c2480c7;
        this.A0E = this.A0J.A05();
        this.A0c = new VI(c2480c7.A05().A2E(), c2480c7.A07());
        this.A0g = this.A0J.A0E();
        if (this.A0g != null) {
            YB.A0K(this.A0g);
        }
        this.A0a = this.A0J.A03();
        this.A0b = C2016Mu.A01(c2480c7.A06(), c2480c7.A07(), c2480c7.A05().A2E(), XB.A00(c2480c7.A05().A29().A0J().A05()), new HashMap(), false, true, this.A0E.A2A());
        this.A0d = new KP(this);
        AbstractC2464br.A00(c2480c7.A06(), this, c2480c7.A05().A29().A0H().A08());
        setupLayoutConfiguration(false);
        A0R();
        A0N();
        this.A0F = new KH(this);
        postDelayed(this.A0F, 1000L);
        A0V();
        this.A0e = new KG(this);
        C1800Ek c1800Ek = this.A0J.A02() instanceof C1800Ek ? (C1800Ek) this.A0J.A02() : null;
        this.A0f = new C2455bi(c2480c7, this.A0E, c1800Ek, this.A0J.A0C(), this.A0e, this.A0D, this.A0K, this.A0g, this.A0a);
        if (c1800Ek != null && C2213Up.A1L(getAdContextWrapper())) {
            AbstractC2423bC.A00(c1800Ek.getVideoImplView(), C2213Up.A1M(getAdContextWrapper()), new ViewOnClickListenerC2498cP(this));
        } else if (c1800Ek == null && this.A09 != null && C2213Up.A1J(getAdContextWrapper())) {
            AbstractC2423bC.A00(this.A09, C2213Up.A1K(getAdContextWrapper()), new ViewOnClickListenerC2499cQ(this));
        }
        this.A0i = c2480c7.A05().A1m();
        this.A0j = c2480c7.A05().A1z();
        getAdContextWrapper().A0F().ACI(this.A0i, this.A0j, c2480c7.A05().A2L());
    }

    public static /* synthetic */ int A03(KE ke) {
        int i10 = ke.A01;
        ke.A01 = i10 + 1;
        return i10;
    }

    public static /* synthetic */ int A05(KE ke) {
        int i10 = ke.A07;
        ke.A07 = i10 + 1;
        return i10;
    }

    private void A0J() {
        YB.A0J(this.A0C);
        this.A0C = new LinearLayout(this.A0J.A06());
        YB.A0U(this.A0C, getAdContextWrapper());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, this.A0L ? this.A03 / 4 : this.A03 / 5);
        layoutParams.addRule(12);
        this.A0C.setLayoutParams(layoutParams);
        addView(this.A0C, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0K() {
        if (this.A0E.A1e() && this.A0N) {
            this.A0N = false;
            A0g(A0I(24, 18, 60));
        }
    }

    private void A0L() {
        if (this.A0E.A1e() && this.A0N) {
            this.A0N = false;
            Map<String, String> mapA05 = new C2420b9().A03(null).A02(null).A05();
            mapA05.put(A0I(0, 12, 10), A0I(24, 18, 60));
            getAdEventManager().AB6(this.A0E.A2E(), mapA05);
        }
    }

    private void A0M() {
        AbstractC2298Yb abstractC2298YbA0B;
        if (this.A0J.A05().A1x() && (abstractC2298YbA0B = this.A0J.A0B()) != null) {
            abstractC2298YbA0B.setProgressSpinnerInvisible(false);
        }
    }

    private void A0N() {
        YB.A0J(this.A0B);
        this.A0B = new LinearLayout(this.A0J.A06());
        this.A0B.setOrientation(1);
        YB.A0K(this.A0B);
        A0T();
        this.A0B.setBackgroundColor(-1);
        addView(this.A0B);
    }

    private void A0O() {
        if (this.A0a != null) {
            YB.A0J(this.A0a);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(AbstractC2476c3.A09, AbstractC2476c3.A09);
            layoutParams.addRule(10);
            layoutParams.addRule(11);
            layoutParams.setMargins(AbstractC2476c3.A08, this.A06, AbstractC2476c3.A08, AbstractC2476c3.A08);
            addView(this.A0a, layoutParams);
        }
    }

    private void A0P() {
        if (this.A0g != null) {
            YB.A0J(this.A0g);
            this.A0g.setPadding(A0p, A0p, A0p, A0p);
            this.A0g.A08(-1, A0n, false);
            this.A0g.setTranslationY(0.0f);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, A0o);
            layoutParams.addRule(12);
            addView(this.A0g, layoutParams);
        }
    }

    private void A0Q() {
        AbstractC2298Yb abstractC2298YbA0B = this.A0J.A0B();
        if (abstractC2298YbA0B == null) {
            return;
        }
        abstractC2298YbA0B.setPageDetailsVisible((this.A0M || abstractC2298YbA0B.A0E()) ? false : true);
    }

    private void A0R() {
        this.A09 = this.A0J.A02();
        if (this.A09 != null) {
            if (this.A0E.A1e()) {
                this.A09.setOnClickListener(new ViewOnClickListenerC2500cR(this));
            }
            YB.A0J(this.A09);
            YB.A0K(this.A09);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(15);
            addView(this.A09, 1, layoutParams);
        }
        this.A0D = new TextView(this.A0J.A06());
        YB.A0K(this.A0D);
        this.A0D.setGravity(17);
        this.A0D.setTextColor(getColors().A06(true));
        this.A0D.setEllipsize(TextUtils.TruncateAt.END);
        this.A0D.setMaxLines(2);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(12);
        layoutParams2.setMargins(A0q, A0q / 2, A0q, this.A0g == null ? A0q : A0o);
        addView(this.A0D, layoutParams2);
        YB.A0K(this.A0D);
        this.A0K = new C2512cd(this.A0J.A06(), getCtaButton(), this.A0J.A05(), this.A0J.A07(), this.A0J.A0C(), this.A0J.A0F(), this.A0J.A0A(), getColors(), this.A0d);
        this.A0K.setAutoClickTime(this.A0J.A05(), this.A0J.A0B());
        YB.A0G(1010, this.A0K);
        addView(this.A0K);
        A0U();
        A0J();
        if (C2213Up.A17(this.A0J.A06())) {
            View.OnClickListener onClickListener = new ViewOnClickListenerC2501cS(this);
            this.A0C.setOnClickListener(onClickListener);
            if (this.A0J.A0B() != null) {
                View.OnClickListener onClickListener2 = new ViewOnClickListenerC2502cT(this);
                this.A0J.A0B().setCTAClickListener(onClickListener2);
            }
        }
    }

    private void A0S() {
        this.A0U = true;
        this.A0K.setVisibility(8);
        YB.A0W(this);
        removeCallbacks(this.A0F);
        YB.A0d(this.A0K);
        YB.A0d(this.A0g, this.A0a, this.A0f, this.A0D, this.A0G, this.A0J.A0B(), this.A0B, this.A0H);
        if (Build.VERSION.SDK_INT >= 35) {
            Object parent = getParent();
            if (parent instanceof View) {
                View parentView = (View) parent;
                parentView.setFitsSystemWindows(false);
                parentView.setPadding(0, 0, 0, 0);
            }
        }
        if (this.A09 instanceof C1800Ek) {
            C1800Ek c1800Ek = (C1800Ek) this.A09;
            Iterator<InterfaceC2651eu> it = c1800Ek.getPlugins().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                InterfaceC2651eu next = it.next();
                if (next instanceof AnonymousClass34) {
                    c1800Ek.A0g(next);
                    break;
                }
            }
        }
        addView(new C2492cJ(this.A0J.A06(), this.A0E, this.A0c, this.A0Z, this.A0J.A0C()).A0C(getRegularCtaForEndCard()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0T() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, this.A04);
        if (A1Q()) {
            layoutParams.setMargins(0, this.A04 / 5, 0, 0);
            layoutParams.addRule(12);
            String[] strArr = A0l;
            if (strArr[6].charAt(18) != strArr[5].charAt(18)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0l;
            strArr2[3] = "lVu96jIJ4wtN";
            strArr2[1] = "vEsO";
            this.A0B.setLayoutParams(layoutParams);
        } else {
            layoutParams.setMargins(0, this.A04 + 1, 0, 0);
        }
        LinearLayout linearLayout = this.A0B;
        String[] strArr3 = A0l;
        if (strArr3[4].length() != strArr3[0].length()) {
            linearLayout.setTranslationY(0.0f);
            this.A0B.setLayoutParams(layoutParams);
            return;
        }
        String[] strArr4 = A0l;
        strArr4[6] = "ao8FhOByUXKbyI2dbjVU10hQSvAA73UK";
        strArr4[5] = "1fPkz4yBU6BXLdgQ7SVXdDzzX5ZOz4LN";
        linearLayout.setTranslationY(0.0f);
        this.A0B.setLayoutParams(layoutParams);
    }

    private void A0U() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, this.A0L ? this.A03 / 4 : this.A03 / 5);
        layoutParams.addRule(14);
        layoutParams.addRule(2, this.A0D.getId());
        layoutParams.setMargins(0, 0, 0, 0);
        this.A0K.setLayoutParams(layoutParams);
        this.A0K.A03();
    }

    private void A0V() {
        if (!this.A0U) {
            A0P();
            A0O();
        }
        A0Q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0f(String str) {
        M3 m32;
        YB.A0J(this.A0I);
        KR kr = new KR(this);
        if (this.A0J.A06().A0E() == null) {
            this.A0J.A06().A0F().A9v();
        }
        if (AbstractC2214Uq.A02(this.A0J.A06()) || this.A0J.A06().A0E() == null) {
            m32 = new M3(this.A0J.A06(), kr);
        } else {
            m32 = new M3(this.A0J.A06(), this.A0J.A06().A0E(), kr);
        }
        this.A0I = m32;
        this.A0I.setOnTouchListener(new ViewOnTouchListenerC2494cL(this));
        setUpBrowserControls(this.A0I);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.weight = 0.9f;
        this.A0B.addView(this.A0I, layoutParams);
        this.A0I.loadUrl(str);
    }

    private void A0g(String str) {
        Map<String, String> mapA05 = new C2420b9().A03(null).A02(null).A05();
        mapA05.put(A0I(0, 12, 10), str);
        this.A0c.A04(VH.A0J, mapA05);
        this.A0J.A0C().A4j(this.A0E.A0w());
        getAdEventManager().ABM(this.A0E.A2E(), mapA05);
        if (C2213Up.A2U(this.A0J.A06())) {
            HashMap map = new HashMap();
            map.put(AbstractC2967kH.A04, Boolean.TRUE.toString());
            map.put(AbstractC2967kH.A05, Boolean.TRUE.toString());
            map.put(AbstractC2967kH.A06, Boolean.TRUE.toString());
            getAdEventManager().ABn(this.A0E.A2E(), map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0h(String str) {
        if (this.A0E.A25() > 0) {
            if (this.A0E.A2O() && this.A0O) {
                return;
            }
            this.A0O = true;
            A0g(str);
            return;
        }
        if (this.A0E.A1d()) {
            A0K();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0i(boolean z10) {
        if (!z10 && A0m()) {
            return;
        }
        this.A0M = z10;
        ObjectAnimator objectAnimatorOfFloat = null;
        if (!z10) {
            this.A08.removeCallbacksAndMessages(null);
        } else {
            this.A01 = 0;
            this.A07 = 0;
            this.A0P = false;
            this.A0Q = false;
            this.A0R = false;
            this.A0O = false;
            A0k(!A0m(), 0);
            A0M();
        }
        if (!this.A0S) {
            postDelayed(new KQ(this, z10), 250L);
        }
        String strA0I = A0I(48, 1, 26);
        if (z10) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.A0K, strA0I, this.A0K.getY(), this.A04 / 5);
        }
        LinearLayout linearLayout = this.A0B;
        float y10 = this.A0B.getY();
        int i10 = this.A04;
        if (z10) {
            i10 /= 5;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(linearLayout, strA0I, y10, i10);
        objectAnimatorOfFloat2.setDuration(500L);
        if (this.A09 != null) {
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.A09, strA0I, this.A09.getY(), 0.0f);
            objectAnimatorOfFloat3.setDuration(500L);
            int height = this.A09.getHeight();
            int i11 = this.A04;
            if (z10) {
                i11 /= 5;
            }
            ValueAnimator duration = ValueAnimator.ofInt(height, i11).setDuration(500L);
            duration.addUpdateListener(new C2495cM(this));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
            animatorSet.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat3, duration);
            if (objectAnimatorOfFloat != null) {
                objectAnimatorOfFloat.setDuration(500L);
                animatorSet.playTogether(objectAnimatorOfFloat);
            }
            animatorSet.addListener(new C2496cN(this, z10));
            if (this.A0j) {
                boolean z11 = this.A09 instanceof C1800Ek;
                String[] strArr = A0l;
                if (strArr[6].charAt(18) != strArr[5].charAt(18)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0l;
                strArr2[3] = "kmPKPZPxIo82";
                strArr2[1] = "o2de";
                if (z11) {
                    ((C1800Ek) this.A09).A0c(animatorSet, z10);
                }
            }
            animatorSet.start();
        }
    }

    private void A0j(boolean z10) {
        RelativeLayout.LayoutParams layoutParams;
        setupLayoutConfiguration(z10);
        YB.A0J(this.A09);
        if (this.A09 == null) {
            this.A09 = this.A0J.A02();
            YB.A0K(this.A09);
        }
        boolean z11 = this.A0M;
        String[] strArr = A0l;
        if (strArr[6].charAt(18) != strArr[5].charAt(18)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0l;
        strArr2[2] = "vsQMzuL85pElT0uyLkCOYkbLp6FYZ6Kp";
        strArr2[7] = "Jg0wEDfumSgIDDBadFZcUW5HjHx0Xq4t";
        if (z11) {
            layoutParams = new RelativeLayout.LayoutParams(-1, this.A04 / 5);
            layoutParams.addRule(14);
            layoutParams.addRule(10);
        } else {
            layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            if (C2213Up.A1J(getAdContextWrapper()) && getResources().getConfiguration().orientation == 2 && !(this.A09 instanceof C1800Ek)) {
                layoutParams = new RelativeLayout.LayoutParams(-2, -1);
            }
            layoutParams.addRule(13);
            A0N();
        }
        if (this.A09 != null) {
            this.A09.setTranslationY(0.0f);
            addView(this.A09, 1, layoutParams);
        }
        A0J();
        A0U();
    }

    private void A0k(boolean z10, int i10) {
        if (this.A0G != null && this.A0i) {
            this.A0G.setCloseButtonVisibility(z10 ? 0 : 4);
            C2763gi adContextWrapper = getAdContextWrapper();
            String[] strArr = A0l;
            if (strArr[4].length() != strArr[0].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0l;
            strArr2[4] = "GBT9VwLYKrAlXj";
            strArr2[0] = "vffPPOX2qjrj4g";
            adContextWrapper.A0F().ACG(!z10, i10);
        }
    }

    private boolean A0l() {
        return this.A0E.A29().A0H().A0B() && this.A0X && !this.A0Y && !this.A0V;
    }

    private boolean A0m() {
        return this.A0i && this.A0W;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2476c3
    public final EnumC2012Mq A1B(String str) {
        return this.A0K.A02(str);
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2476c3
    public final void A1C() {
        this.A0Z.removeCallbacksAndMessages(null);
        A0L();
        super.A1C();
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2476c3
    public final void A1D() {
        AbstractC2298Yb abstractC2298YbA0B = this.A0J.A0B();
        if (abstractC2298YbA0B != null) {
            abstractC2298YbA0B.setPageDetailsVisible((A1Q() || abstractC2298YbA0B.A0E()) ? false : true);
        }
        this.A0X = false;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2476c3
    public final void A1E() {
        if (this.A0J.A0B() != null) {
            this.A0J.A0B().setPageDetailsVisible(false);
        }
        this.A0X = true;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2476c3
    public final void A1F() {
        this.A0V = false;
        this.A0W = false;
        A0k(true, 3);
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2476c3
    public final void A1G() {
        this.A0V = this.A0E.A29().A0H().A04() > 0;
        this.A0W = true;
        A0k(false, 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0033  */
    @Override // com.instagram.common.viewpoint.core.AbstractC2476c3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A1H(com.instagram.common.viewpoint.core.NR r6, java.lang.String r7, double r8, android.os.Bundle r10) {
        /*
            r5 = this;
            super.A1H(r6, r7, r8, r10)
            com.facebook.ads.redexgen.X.cd r4 = r5.A0K
            com.facebook.ads.redexgen.X.jd r0 = r5.A0E
            com.facebook.ads.redexgen.X.NR r0 = r0.A29()
            com.facebook.ads.redexgen.X.Nc r3 = r0.A0J()
            com.facebook.ads.redexgen.X.jd r0 = r5.A0E
            java.lang.String r2 = r0.A2E()
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            com.facebook.ads.redexgen.X.bU r0 = r5.A0d
            r4.setCta(r3, r2, r1, r0)
            com.facebook.ads.redexgen.X.NY r0 = r6.A0I()
            java.lang.String r1 = r0.A0F()
            if (r1 == 0) goto L33
            java.lang.String r0 = r1.trim()
            int r0 = r0.length()
            if (r0 != 0) goto L65
        L33:
            android.widget.LinearLayout r1 = r5.A0C
            r0 = 8
            com.instagram.common.viewpoint.core.YB.A0O(r1, r0)
            com.facebook.ads.redexgen.X.c7 r0 = r5.A0J
            com.facebook.ads.redexgen.X.gi r0 = r0.A06()
            boolean r0 = com.instagram.common.viewpoint.core.C2213Up.A17(r0)
            if (r0 == 0) goto L4c
            android.widget.LinearLayout r1 = r5.A0C
            r0 = 0
            r1.setClickable(r0)
        L4c:
            r1 = 0
            int r0 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r0 <= 0) goto L59
            int r0 = r5.A05
            double r1 = (double) r0
            double r1 = r1 / r8
            int r0 = (int) r1
            r5.A02 = r0
        L59:
            boolean r0 = r5.A0L
            if (r0 == 0) goto L62
            int r0 = r5.A03
        L5f:
            r5.A02 = r0
            return
        L62:
            int r0 = r5.A02
            goto L5f
        L65:
            android.widget.TextView r0 = r5.A0D
            r0.setText(r1)
            com.facebook.ads.redexgen.X.c7 r0 = r5.A0J
            com.facebook.ads.redexgen.X.gi r0 = r0.A06()
            boolean r0 = com.instagram.common.viewpoint.core.C2213Up.A17(r0)
            if (r0 == 0) goto L4c
            android.widget.LinearLayout r4 = r5.A0C
            r3 = 1
            java.lang.String[] r2 = com.instagram.common.viewpoint.core.KE.A0l
            r0 = 2
            r1 = r2[r0]
            r0 = 7
            r2 = r2[r0]
            r0 = 25
            char r1 = r1.charAt(r0)
            char r0 = r2.charAt(r0)
            if (r1 == r0) goto L9d
            java.lang.String[] r2 = com.instagram.common.viewpoint.core.KE.A0l
            java.lang.String r1 = "eomTAZA5kOTO"
            r0 = 3
            r2[r0] = r1
            java.lang.String r1 = "I37n"
            r0 = 1
            r2[r0] = r1
            r4.setClickable(r3)
            goto L4c
        L9d:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.instagram.common.viewpoint.core.KE.A1H(com.facebook.ads.redexgen.X.NR, java.lang.String, double, android.os.Bundle):void");
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2476c3
    public final void A1I(C4K c4k) {
        super.A1I(c4k);
        if (this.A0E.A29().A0K().A04() && !A1Q()) {
            A0S();
        }
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2476c3
    public final boolean A1N() {
        return !A1Q();
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2476c3
    public final boolean A1O() {
        return true;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2476c3
    public final boolean A1P(boolean z10) {
        if (A1Q()) {
            getAdContextWrapper().A0F().ACF();
            A0i(false);
            return true;
        }
        if (A0l()) {
            getAdContextWrapper().A0F().ACJ();
            this.A0f.A07(this);
            return true;
        }
        if (this.A0E.A29().A0K().A04()) {
            getAdContextWrapper().A0F().ACK();
            if (this.A09 instanceof C1800Ek) {
                C1800Ek simpleVideoView = (C1800Ek) this.A09;
                simpleVideoView.A0h(true);
            }
            A0S();
            return true;
        }
        getAdContextWrapper().A0F().ACH();
        return false;
    }

    public final boolean A1Q() {
        return this.A0M;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2476c3
    public int getCloseButtonStyle() {
        if (A1Q()) {
            return A0m() ? 2 : 3;
        }
        if (this.A0E.A29().A0H().A02() >= 0 && A1N() && (this.A0V || this.A0X)) {
            return 8;
        }
        if (this.A0V) {
            return 2;
        }
        if (this.A0E.A29().A0H().A0B()) {
            return 1;
        }
        if (this.A0X) {
            return 4;
        }
        if (this.A0E.A29().A0K().A04()) {
            return 1;
        }
        return super.getCloseButtonStyle();
    }

    private ViewOnClickListenerC1961Kr getRegularCtaForEndCard() {
        ViewOnClickListenerC1961Kr viewOnClickListenerC1961Kr = new ViewOnClickListenerC1961Kr(getAdContextWrapper(), this.A0J.A05().A0w(), this.A0E.A28().A01(), getAdEventManager(), this.A0J.A0C(), (C2708fp) null, this.A0J.A0A(), this.A0E.A2A());
        viewOnClickListenerC1961Kr.setViewShowsOverMedia(true);
        YB.A0K(viewOnClickListenerC1961Kr);
        viewOnClickListenerC1961Kr.setText(this.A0E.A29().A0J().A04());
        YB.A0G(1001, viewOnClickListenerC1961Kr);
        viewOnClickListenerC1961Kr.setCta(this.A0E.A29().A0J(), this.A0E.A2E(), new HashMap(), null);
        return viewOnClickListenerC1961Kr;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2476c3, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        A0j(A1Q());
        A0V();
        setupLayoutConfiguration(A1Q());
        A0T();
        if (this.A0U && Build.VERSION.SDK_INT >= 35) {
            Object parent = getParent();
            if (parent instanceof View) {
                View parentView = (View) parent;
                parentView.setFitsSystemWindows(false);
                parentView.setPadding(0, 0, 0, 0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBrowserProgressBarValue(int i10) {
        if (this.A0H != null) {
            this.A0H.setProgress(i10);
        }
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2476c3
    public void setChainedWatchAndBrowseSkippableStatus(boolean z10) {
        this.A0W = !z10;
        A0k(z10, 4);
    }

    public void setChildChainedAd(boolean z10) {
        this.A0S = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTitleToBrowser(String str) {
        if (this.A0G != null) {
            this.A0G.setTitle(str);
        }
    }

    private void setUpBrowserControls(M3 m32) {
        YB.A0J(this.A0G);
        this.A0G = new M6(this.A0J.A06(), m32, true, this.A0j);
        if (this.A0i) {
            String[] strArr = A0l;
            if (strArr[4].length() != strArr[0].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0l;
            strArr2[4] = "M6ycP1RHJpeE8b";
            strArr2[0] = "ycEZieyXOIyeai";
            A0k(false, 1);
        }
        m32.setBrowserNavigationListener(this.A0G.getBrowserNavigationListener());
        YB.A0K(this.A0G);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.weight = 0.1f;
        this.A0G.setListener(new KS(this));
        this.A0G.setOnTouchListener(new ViewOnTouchListenerC2493cK(this));
        this.A0B.addView(this.A0G, layoutParams);
        YB.A0J(this.A0H);
        this.A0H = new C2392ah(this.A0J.A06(), null, R.attr.progressBarStyleHorizontal);
        this.A0B.addView(this.A0H, new LinearLayout.LayoutParams(-1, A0m));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUrlToBrowser(String str) {
        if (this.A0G != null) {
            this.A0G.setUrl(str);
        }
    }

    private void setupLayoutConfiguration(boolean z10) {
        this.A0L = getResources().getConfiguration().orientation == 2;
        this.A06 = this.A0J.A0B() != null ? this.A0J.A0B().getToolbarHeight() : 0;
        this.A0M = z10;
        this.A03 = Resources.getSystem().getDisplayMetrics().heightPixels;
        this.A05 = Resources.getSystem().getDisplayMetrics().widthPixels;
        Point point = new Point();
        WindowManager windowManager = (WindowManager) getAdContextWrapper().getSystemService(A0I(42, 6, 55));
        if (windowManager != null) {
            if (Build.VERSION.SDK_INT >= 30) {
                WindowMetrics windowMetrics = windowManager.getCurrentWindowMetrics();
                point.y = windowMetrics.getBounds().bottom - windowMetrics.getBounds().top;
            } else {
                windowManager.getDefaultDisplay().getRealSize(point);
            }
        }
        this.A04 = point.y > 0 ? point.y : this.A03;
        this.A02 = this.A03;
    }
}
