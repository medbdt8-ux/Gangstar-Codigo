package com.ironsource;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.AbstractC3649p3;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBannerInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBindAdViewInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.BannerAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class J2 extends AbstractC3649p3<InterfaceC3679r0> implements BannerAdListener, C0 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f35167t = "bannerLayout";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String f35168u = "bannerSize";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final com.ironsource.mediationsdk.q f35169r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f35170s;

    class a extends AbstractRunnableC3403ae {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f35171b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ FrameLayout.LayoutParams f35172c;

        a(View view, FrameLayout.LayoutParams layoutParams) {
            this.f35171b = view;
            this.f35172c = layoutParams;
        }

        @Override // com.ironsource.AbstractRunnableC3403ae
        public void a() {
            J2.this.a(this.f35171b, this.f35172c);
        }
    }

    class b extends AbstractRunnableC3403ae {
        b() {
        }

        @Override // com.ironsource.AbstractRunnableC3403ae
        public void a() {
            J2.this.J();
        }
    }

    public J2(InterfaceC3606md interfaceC3606md, C3576l0 c3576l0, BaseAdAdapter<?, AdapterAdViewListener> baseAdAdapter, com.ironsource.mediationsdk.q qVar, C3454dd c3454dd, boolean z10, C3595m2 c3595m2, InterfaceC3679r0 interfaceC3679r0) {
        super(interfaceC3606md, c3576l0, baseAdAdapter, new C3408b1(c3576l0.g(), c3576l0.g().getBannerSettings(), IronSource.a.BANNER), c3595m2, interfaceC3679r0);
        this.f35169r = qVar;
        this.f38632g = c3454dd;
        this.f35170s = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(d());
        if (y()) {
            super.onAdOpened();
            return;
        }
        if (this.f38630e == AbstractC3649p3.h.FAILED) {
            return;
        }
        ironLog.error(String.format("unexpected onAdOpened for %s, state - %s", k(), this.f38630e));
        if (this.f38629d != null) {
            this.f38629d.f34530j.q(String.format("unexpected onAdOpened, state - %s", this.f38630e));
        }
    }

    @Override // com.ironsource.AbstractC3649p3
    protected void G() {
        Object obj = this.f38628c;
        if (obj instanceof AdapterBannerInterface) {
            ((AdapterBannerInterface) obj).loadAd(this.f38636k, ContextProvider.getInstance().getCurrentActiveActivity(), this.f35169r.getSize(), this);
        } else {
            IronLog.INTERNAL.error(a("adapter not instance of AdapterBannerInterface"));
        }
    }

    @Override // com.ironsource.AbstractC3649p3
    protected boolean O() {
        return false;
    }

    public void R() {
        Object obj = this.f38628c;
        if (obj instanceof AdapterBindAdViewInterface) {
            ((AdapterBindAdViewInterface) obj).onAdViewWillBind(this.f38636k);
        }
    }

    @Override // com.ironsource.AbstractC3649p3
    protected AdData a(String str, Map<String, Object> map) {
        return new AdData(str, q(), a(map));
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
    public void onAdLeftApplication() {
        D0 d02;
        C3454dd c3454dd = this.f38632g;
        if (c3454dd != null && (d02 = this.f38629d) != null) {
            d02.f34529i.f(c3454dd.c());
        }
        Listener listener = this.f38627b;
        if (listener != 0) {
            ((InterfaceC3679r0) listener).c(this);
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
    public void onAdLoadSuccess(@NotNull View view, @NotNull FrameLayout.LayoutParams layoutParams) {
        if (u().e()) {
            u().a(new a(view, layoutParams));
        } else {
            a(view, layoutParams);
        }
    }

    @Override // com.ironsource.AbstractC3649p3, com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdOpened() {
        if (u().e()) {
            u().a(new b());
        } else {
            J();
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
    public void onAdScreenDismissed() {
        D0 d02;
        C3454dd c3454dd = this.f38632g;
        if (c3454dd != null && (d02 = this.f38629d) != null) {
            d02.f34529i.c(c3454dd.c());
        }
        Listener listener = this.f38627b;
        if (listener != 0) {
            ((InterfaceC3679r0) listener).b(this);
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
    public void onAdScreenPresented() {
        D0 d02;
        C3454dd c3454dd = this.f38632g;
        if (c3454dd != null && (d02 = this.f38629d) != null) {
            d02.f34529i.h(c3454dd.c());
        }
        Listener listener = this.f38627b;
        if (listener != 0) {
            ((InterfaceC3679r0) listener).f(this);
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdShowFailed(int i10, String str) {
    }

    @Override // com.ironsource.AbstractC3649p3
    protected boolean v() {
        return this.f35170s;
    }

    public void P() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(k());
        a(AbstractC3649p3.h.NONE);
        Object obj = this.f38628c;
        if (obj == null) {
            ironLog.warning("mAdapter == null");
            return;
        }
        try {
            if (obj instanceof AdapterBannerInterface) {
                ((AdapterBannerInterface) obj).destroyAd(this.f38636k);
            } else {
                ironLog.error(a("adapter not instance of AdapterBannerInterface"));
            }
        } catch (Throwable th) {
            C3633o4.d().a(th);
            String str = "destroyBanner - exception = " + th.getLocalizedMessage() + " state = " + this.f38630e;
            IronLog.INTERNAL.error(a(str));
            D0 d02 = this.f38629d;
            if (d02 != null) {
                d02.f34530j.g(str);
            }
        }
        D0 d03 = this.f38629d;
        if (d03 != null) {
            d03.f34526f.a(r().intValue());
        }
    }

    public void Q() {
        Object obj = this.f38628c;
        if (obj instanceof AdapterBindAdViewInterface) {
            ((AdapterBindAdViewInterface) obj).onAdViewBound(this.f38636k);
        }
    }

    @Override // com.ironsource.AbstractC3649p3
    protected Map<String, Object> a(Map<String, Object> map) {
        Map<String, Object> mapA = super.a(map);
        C3576l0 c3576l0 = this.f38626a;
        if (c3576l0 != null && this.f35169r != null && TextUtils.isEmpty(c3576l0.g().getCustomNetwork())) {
            mapA.put(f35167t, this.f35169r);
        }
        return mapA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(@NotNull View view, @NotNull FrameLayout.LayoutParams layoutParams) {
        Listener listener;
        super.onAdLoadSuccess();
        if (!y() || (listener = this.f38627b) == 0) {
            return;
        }
        ((InterfaceC3679r0) listener).a(this, view, layoutParams);
    }

    @Override // com.ironsource.AbstractC3649p3, com.ironsource.C0
    public Map<String, Object> a(A0 a02) {
        Map<String, Object> mapA = super.a(a02);
        com.ironsource.mediationsdk.q qVar = this.f35169r;
        if (qVar != null && !qVar.b()) {
            com.ironsource.mediationsdk.l.a(mapA, this.f35169r.getSize());
        }
        if (this.f38632g != null) {
            mapA.put("placement", j());
        }
        return mapA;
    }
}
