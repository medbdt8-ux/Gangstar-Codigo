package com.ironsource;

import android.app.Activity;
import com.ironsource.AbstractC3649p3;
import com.ironsource.I0;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.tapjoy.TJAdUnitConstants;
import java.util.Locale;

/* JADX INFO: renamed from: com.ironsource.l3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC3579l3<Listener extends I0> extends AbstractC3649p3<Listener> implements AdapterAdInteractionListener {

    /* JADX INFO: renamed from: com.ironsource.l3$a */
    class a extends AbstractRunnableC3403ae {
        a() {
        }

        @Override // com.ironsource.AbstractRunnableC3403ae
        public void a() {
            AbstractC3579l3.this.P();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.l3$b */
    class b extends AbstractRunnableC3403ae {
        b() {
        }

        @Override // com.ironsource.AbstractRunnableC3403ae
        public void a() {
            AbstractC3579l3.this.S();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.l3$c */
    class c extends AbstractRunnableC3403ae {
        c() {
        }

        @Override // com.ironsource.AbstractRunnableC3403ae
        public void a() {
            AbstractC3579l3.this.Q();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.l3$d */
    class d extends AbstractRunnableC3403ae {
        d() {
        }

        @Override // com.ironsource.AbstractRunnableC3403ae
        public void a() {
            AbstractC3579l3.this.T();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.l3$e */
    class e extends AbstractRunnableC3403ae {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f37575b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f37576c;

        e(int i10, String str) {
            this.f37575b = i10;
            this.f37576c = str;
        }

        @Override // com.ironsource.AbstractRunnableC3403ae
        public void a() {
            AbstractC3579l3.this.b(this.f37575b, this.f37576c);
        }
    }

    public AbstractC3579l3(InterfaceC3606md interfaceC3606md, C3576l0 c3576l0, BaseAdAdapter<?, ?> baseAdAdapter, C3408b1 c3408b1, C3595m2 c3595m2, Listener listener) {
        super(interfaceC3606md, c3576l0, baseAdAdapter, c3408b1, c3595m2, listener);
    }

    @Override // com.ironsource.AbstractC3649p3
    public boolean B() {
        Object obj;
        if (this.f38636k == null || !y()) {
            return false;
        }
        try {
            obj = this.f38628c;
        } catch (Throwable th) {
            C3633o4.d().a(th);
            String str = "isReadyToShow - exception = " + th.getMessage() + " - state = " + this.f38630e;
            IronLog.INTERNAL.error(a(str));
            D0 d02 = this.f38629d;
            if (d02 != null) {
                d02.f34530j.g(str);
            }
        }
        if (obj instanceof AdapterAdFullScreenInterface) {
            return ((AdapterAdFullScreenInterface) obj).isAdAvailable(this.f38636k);
        }
        IronLog.INTERNAL.error(a("isReadyToShow - adapter not instance of AdapterAdFullScreenInterface"));
        D0 d03 = this.f38629d;
        if (d03 != null) {
            d03.f34530j.g("isReadyToShow - adapter not instance of AdapterAdFullScreenInterface");
        }
        return false;
    }

    public void a(Activity activity, C3454dd c3454dd) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a("placementName = " + c3454dd.c()));
        try {
            this.f38632g = c3454dd;
            a(AbstractC3649p3.h.SHOWING);
            this.f38629d.f34529i.a(activity, j());
            Object obj = this.f38628c;
            if (obj instanceof AdapterAdFullScreenInterface) {
                ((AdapterAdFullScreenInterface) obj).showAd(this.f38636k, activity, this);
            } else {
                ironLog.error(a("showAd - adapter not instance of AdapterAdFullScreenInterface"));
                D0 d02 = this.f38629d;
                if (d02 != null) {
                    d02.f34530j.g("showAd - adapter not instance of AdapterAdFullScreenInterface");
                }
            }
        } catch (Throwable th) {
            C3633o4.d().a(th);
            a(AbstractC3649p3.h.FAILED);
            String str = "showAd - exception = " + th.getMessage() + " - state = " + this.f38630e;
            IronLog.INTERNAL.error(a(str));
            D0 d03 = this.f38629d;
            if (d03 != null) {
                d03.f34530j.g(str);
            }
            onAdShowFailed(C3815z0.h(this.f38626a.a()), str);
        }
    }

    public void b(boolean z10) {
        D0 d02 = this.f38629d;
        if (d02 != null) {
            d02.f34529i.a(z10);
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdClosed() {
        if (u().e()) {
            u().a(new a());
        } else {
            P();
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdEnded() {
        if (u().e()) {
            u().a(new c());
        } else {
            Q();
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdShowFailed(int i10, String str) {
        if (u().e()) {
            u().a(new e(i10, str));
        } else {
            b(i10, str);
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdStarted() {
        if (u().e()) {
            u().a(new b());
        } else {
            S();
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdVisible() {
        if (u().e()) {
            u().a(new d());
        } else {
            T();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P() {
        String str;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(d());
        synchronized (this.f38642q) {
            try {
                if (this.f38630e != AbstractC3649p3.h.SHOWING) {
                    ironLog.error("unexpected ad closed for " + k() + " - state = " + this.f38630e);
                    D0 d02 = this.f38629d;
                    if (d02 != null) {
                        d02.f34530j.l("unexpected ad closed - state = " + this.f38630e);
                    }
                    return;
                }
                a(AbstractC3649p3.h.NONE);
                if (this.f38629d != null) {
                    String string = "";
                    if (this.f38626a.a() == IronSource.a.REWARDED_VIDEO) {
                        String strF = ((I0) this.f38627b).f();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("otherInstanceAvailable = ");
                        if (strF.length() > 0) {
                            str = "true|" + strF;
                        } else {
                            str = TJAdUnitConstants.String.FALSE;
                        }
                        sb2.append(str);
                        string = sb2.toString();
                    }
                    this.f38629d.f34529i.a(j(), string);
                }
                ((I0) this.f38627b).a((AbstractC3579l3<?>) this);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q() {
        IronLog.INTERNAL.verbose(d());
        D0 d02 = this.f38629d;
        if (d02 != null) {
            d02.f34529i.d(j());
        }
        ((I0) this.f38627b).c(this);
    }

    private void R() {
        IronLog.INTERNAL.verbose(d());
        ((I0) this.f38627b).b(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S() {
        IronLog.INTERNAL.verbose(d());
        D0 d02 = this.f38629d;
        if (d02 != null) {
            d02.f34529i.i(j());
        }
        ((I0) this.f38627b).d((AbstractC3579l3<?>) this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T() {
        IronLog.INTERNAL.verbose(d());
        D0 d02 = this.f38629d;
        if (d02 != null) {
            d02.f34529i.k(j());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i10, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a("error = " + i10 + ", " + str));
        AbstractC3649p3.h hVar = this.f38630e;
        if (hVar == AbstractC3649p3.h.SHOWING) {
            a(AbstractC3649p3.h.FAILED);
            D0 d02 = this.f38629d;
            if (d02 != null) {
                d02.f34529i.a(j(), i10, str, "");
            }
            ((I0) this.f38627b).a(new IronSourceError(i10, str), (AbstractC3579l3<?>) this);
            return;
        }
        String strA = a(hVar, i10, str);
        ironLog.error(a(strA));
        D0 d03 = this.f38629d;
        if (d03 != null) {
            d03.f34530j.t(strA);
        }
    }

    static String a(AbstractC3649p3.h hVar, int i10, String str) {
        return String.format(Locale.ENGLISH, "unexpected show failed, state - %s, error - %d %s", hVar, Integer.valueOf(i10), str);
    }
}
