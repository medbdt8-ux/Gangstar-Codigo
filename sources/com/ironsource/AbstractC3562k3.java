package com.ironsource;

import android.app.Activity;
import com.facebook.internal.security.CertificateUtil;
import com.ironsource.AbstractC3579l3;
import com.ironsource.AbstractC3596m3;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener;
import com.ironsource.mediationsdk.h;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.k3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC3562k3<Smash extends AbstractC3579l3<?>, Listener extends AdapterAdInteractionListener> extends AbstractC3596m3<Smash, Listener> implements I0 {

    /* JADX INFO: renamed from: com.ironsource.k3$a */
    class a extends AbstractRunnableC3403ae {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Activity f37476b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C3454dd f37477c;

        a(Activity activity, C3454dd c3454dd) {
            this.f37476b = activity;
            this.f37477c = c3454dd;
        }

        @Override // com.ironsource.AbstractRunnableC3403ae
        public void a() {
            AbstractC3562k3.this.b(this.f37476b, this.f37477c);
        }
    }

    protected AbstractC3562k3(U u10, C3603ma c3603ma, C3417ba c3417ba) {
        super(u10, c3603ma, c3417ba);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void b(Activity activity, C3454dd c3454dd) {
        AbstractC3579l3 abstractC3579l3;
        IronSourceError ironSourceError;
        IronLog.INTERNAL.verbose(b("state = " + this.f37694p));
        synchronized (this.f37702x) {
            try {
                this.f37687i = c3454dd;
                this.f37697s.f34529i.a(activity, n());
                AbstractC3596m3.f fVar = this.f37694p;
                AbstractC3596m3.f fVar2 = AbstractC3596m3.f.SHOWING;
                abstractC3579l3 = null;
                if (fVar == fVar2) {
                    ironSourceError = new IronSourceError(C3815z0.g(this.f37693o.b()), "can't show ad while an ad is already showing");
                } else if (fVar != AbstractC3596m3.f.READY_TO_SHOW) {
                    ironSourceError = new IronSourceError(509, "show called while no ads are available");
                } else if (c3454dd == null) {
                    ironSourceError = new IronSourceError(C3815z0.b(this.f37693o.b()), "empty default placement");
                } else if (this.E.c(ContextProvider.getInstance().getApplicationContext(), c3454dd, this.f37693o.b())) {
                    ironSourceError = new IronSourceError(C3815z0.f(this.f37693o.b()), "placement " + c3454dd.c() + " is capped");
                } else {
                    ironSourceError = null;
                }
                if (ironSourceError != null) {
                    IronLog.API.error(b(ironSourceError.getErrorMessage()));
                    a(ironSourceError, "");
                } else {
                    List listB = this.f37679a.b();
                    vg vgVar = new vg(this.f37693o);
                    abstractC3579l3 = (AbstractC3579l3) vgVar.c(listB);
                    a(abstractC3579l3, (List<AbstractC3579l3>) vgVar.b(listB));
                    if (abstractC3579l3 != null) {
                        a(fVar2);
                        i(abstractC3579l3);
                    } else {
                        a(ErrorBuilder.buildNoAdsToShowError(this.f37693o.b().toString()), a(listB));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (abstractC3579l3 != null) {
            a(activity, (AbstractC3579l3<?>) abstractC3579l3, this.f37687i);
        }
    }

    public void a(Activity activity, C3454dd c3454dd) {
        if (e()) {
            a(new a(activity, c3454dd));
        } else {
            b(activity, c3454dd);
        }
    }

    @Override // com.ironsource.I0
    public void c(AbstractC3579l3<?> abstractC3579l3) {
        IronLog.INTERNAL.verbose(b(abstractC3579l3.k()));
        this.f37698t.a();
    }

    @Override // com.ironsource.I0
    public void d(AbstractC3579l3<?> abstractC3579l3) {
        IronLog.INTERNAL.verbose(b(abstractC3579l3.k()));
        this.f37698t.b();
    }

    @Override // com.ironsource.I0
    public String f() {
        StringBuilder sb2 = new StringBuilder();
        if (this.f37694p == AbstractC3596m3.f.READY_TO_SHOW) {
            for (AbstractC3579l3 abstractC3579l3 : this.f37679a.b()) {
                if (abstractC3579l3.y()) {
                    sb2.append(abstractC3579l3.c());
                    sb2.append(";");
                }
            }
        }
        return sb2.toString();
    }

    @Override // com.ironsource.AbstractC3596m3
    public boolean u() {
        if (!x()) {
            return false;
        }
        if (this.f37688j && !IronSourceUtils.g(ContextProvider.getInstance().getApplicationContext())) {
            return false;
        }
        Iterator it = this.f37679a.b().iterator();
        while (it.hasNext()) {
            if (((AbstractC3579l3) it.next()).B()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ironsource.AbstractC3596m3
    protected boolean v() {
        return false;
    }

    AbstractC3562k3(I7 i72, H7 h72, U u10, C3603ma c3603ma, C3417ba c3417ba) {
        super(i72, h72, u10, c3603ma, c3417ba);
    }

    private void a(@Nullable Smash smash, List<Smash> list) {
        for (Smash smash2 : list) {
            if (smash != null && smash2 == smash) {
                smash.b(true);
                return;
            }
            smash2.b(false);
            IronLog.INTERNAL.verbose(b(smash2.k() + " - not ready to show"));
        }
    }

    private String a(List<Smash> list) {
        StringBuilder sb2 = new StringBuilder();
        for (Smash smash : list) {
            if (smash.e() != null) {
                sb2.append(smash.c());
                sb2.append(CertificateUtil.DELIMITER);
                sb2.append(smash.e());
                sb2.append(",");
            }
        }
        return sb2.toString();
    }

    private void a(Activity activity, AbstractC3579l3<?> abstractC3579l3, C3454dd c3454dd) {
        if (this.f37693o.h().e()) {
            this.f37696r.a();
        }
        abstractC3579l3.a(activity, c3454dd);
    }

    private void a(IronSourceError ironSourceError, String str) {
        a(ironSourceError, (AbstractC3579l3<?>) null, str);
    }

    private void a(IronSourceError ironSourceError, AbstractC3579l3<?> abstractC3579l3, String str) {
        this.f37697s.f34529i.a(n(), ironSourceError.getErrorCode(), ironSourceError.getErrorMessage(), str);
        this.f37695q.g();
        this.f37698t.a(ironSourceError, abstractC3579l3 != null ? abstractC3579l3.f() : null);
        if (this.f37693o.h().e()) {
            b(false);
        }
    }

    @Override // com.ironsource.I0
    public void a(IronSourceError ironSourceError, AbstractC3579l3<?> abstractC3579l3) {
        IronLog.INTERNAL.verbose(b(abstractC3579l3.k() + " - error = " + ironSourceError));
        this.f37680b.put(abstractC3579l3.c(), h.a.ISAuctionPerformanceFailedToShow);
        a(AbstractC3596m3.f.READY_TO_LOAD);
        a(ironSourceError, abstractC3579l3, "");
    }

    @Override // com.ironsource.I0
    public void a(AbstractC3579l3<?> abstractC3579l3) {
        IronLog.INTERNAL.verbose(b(abstractC3579l3.k()));
        if (this.f37694p == AbstractC3596m3.f.SHOWING) {
            a(AbstractC3596m3.f.READY_TO_LOAD);
        }
        this.f37695q.f();
        this.f37698t.a(abstractC3579l3.f());
    }

    @Override // com.ironsource.I0
    public void b(AbstractC3579l3<?> abstractC3579l3) {
        IronLog.INTERNAL.verbose(b(abstractC3579l3.k()));
        this.f37698t.g(abstractC3579l3.f());
    }
}
