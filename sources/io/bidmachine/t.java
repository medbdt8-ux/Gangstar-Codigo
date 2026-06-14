package io.bidmachine;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.explorestack.protobuf.Struct;
import com.explorestack.protobuf.Value;
import com.explorestack.protobuf.adcom.Ad;
import com.explorestack.protobuf.openrtb.Response;
import com.facebook.AuthenticationTokenClaims;
import com.facebook.gamingservices.cloudgaming.internal.SDKAnalyticsEvents;
import io.bidmachine.ExpirationHandler;
import io.bidmachine.core.Logger;
import io.bidmachine.core.Utils;
import io.bidmachine.core.VisibilitySource;
import io.bidmachine.protobuf.AdCacheControl;
import io.bidmachine.protobuf.AdExtension;
import io.bidmachine.t;
import io.bidmachine.utils.BMError;
import io.bidmachine.utils.ProtoUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
class t implements ExpirationHandler.Listener {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final long f64734y = TimeUnit.MINUTES.toSeconds(29);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ea.b f64735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f64736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AdRequestParameters f64737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final NetworkAdUnitManager f64738d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Struct f64739e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f64740f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Ad f64741g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final b9.c f64742h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AdExtension.EventConfiguration f64743i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final AdCacheControl f64744j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f64745k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final BidMachineTrackingObject f64746l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final NetworkAdUnit f64747m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ExpirationHandler f64748n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final String f64749o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final Map f64750p = new EnumMap(TrackEventType.class);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AtomicBoolean f64751q = new AtomicBoolean(false);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final List f64752r = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private volatile AdResponseStatus f64753s = AdResponseStatus.Idle;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final c f64754t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private volatile b9.a f64755u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    ExpirationHandler f64756v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final boolean f64757w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final AtomicBoolean f64758x;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                b9.a adObject = t.this.getAdObject();
                if (adObject != null) {
                    adObject.onDestroy();
                }
            } catch (Throwable th) {
                Logger.w(th);
            }
            t.this.f64755u = null;
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f64760a;

        static {
            int[] iArr = new int[VisibilitySource.values().length];
            f64760a = iArr;
            try {
                iArr[VisibilitySource.BidMachine.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f64760a[VisibilitySource.Network.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f64760a[VisibilitySource.All.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static class c implements AdProcessCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference f64761a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map f64762b = new WeakHashMap();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Object f64763c = new Object();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicBoolean f64764d = new AtomicBoolean(false);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicBoolean f64765e = new AtomicBoolean(false);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final AtomicBoolean f64766f = new AtomicBoolean(false);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final AtomicBoolean f64767g = new AtomicBoolean(false);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final AtomicBoolean f64768h = new AtomicBoolean(false);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final AtomicBoolean f64769i = new AtomicBoolean(false);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final AtomicBoolean f64770j = new AtomicBoolean(false);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final AtomicBoolean f64771k = new AtomicBoolean(false);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private volatile boolean f64772l = false;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private volatile VisibilitySource f64773m = VisibilitySource.Network;

        c(t tVar) {
            this.f64761a = new WeakReference(tVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String A(t tVar) {
            return String.format("processClicked - %s", tVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ String B(t tVar) {
            return String.format("processClosed (%s) - %s", Boolean.valueOf(this.f64772l), tVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String C(t tVar) {
            return String.format("processDestroy - %s", tVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String D(t tVar) {
            return String.format("processExpired - %s", tVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String E(t tVar) {
            return String.format("processFillAd - %s", tVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String F(t tVar) {
            return String.format("processFinished - %s", tVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String G(BMError bMError) {
            return String.format("processLoadFail - %s", bMError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String I(t tVar) {
            return String.format("processLoadSuccess - %s", tVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String J(t tVar) {
            return String.format("processShown - %s", tVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String K(BMError bMError) {
            return String.format("processShowFail - %s", bMError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String M(t tVar) {
            return String.format("processImpression - %s", tVar);
        }

        private boolean r() {
            int i10 = b.f64760a[this.f64773m.ordinal()];
            if (i10 == 1) {
                return w();
            }
            if (i10 == 2) {
                return y();
            }
            if (i10 != 3) {
                return false;
            }
            return w() && y();
        }

        private List u() {
            return new ArrayList(this.f64762b.keySet());
        }

        private t v() {
            return (t) this.f64761a.get();
        }

        private boolean w() {
            return !this.f64768h.get() || this.f64769i.get();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean x() {
            return this.f64765e.get();
        }

        private boolean y() {
            return this.f64767g.get();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String z(t tVar) {
            return String.format("onBrokenCreativeEvent - %s", tVar);
        }

        void N() {
            if (this.f64770j.compareAndSet(false, true)) {
                final t tVarV = v();
                if (tVarV != null) {
                    Logger.d(tVarV.f64735a, new ga.b() { // from class: io.bidmachine.e0
                        @Override // ga.b
                        public final Object get() {
                            return t.c.J(tVarV);
                        }
                    });
                    tVarV.E();
                    b9.a adObject = tVarV.getAdObject();
                    if (adObject != null) {
                        adObject.onShown();
                    }
                    tVarV.o(TrackEventType.Show);
                }
                t(new Executable() { // from class: io.bidmachine.g0
                    @Override // io.bidmachine.Executable
                    public final void execute(Object obj) {
                        ((AdProcessCallback) obj).processShown();
                    }
                });
            }
        }

        void O(AdProcessCallback adProcessCallback) {
            synchronized (this.f64763c) {
                this.f64762b.remove(adProcessCallback);
            }
        }

        @Override // io.bidmachine.AdProcessCallback
        public void onBrokenCreativeEvent(@Nullable Map<String, Object> map) {
            final t tVarV = v();
            if (tVarV != null) {
                Logger.d(tVarV.f64735a, new ga.b() { // from class: io.bidmachine.p0
                    @Override // ga.b
                    public final Object get() {
                        return t.c.z(tVarV);
                    }
                });
                tVarV.r(TrackEventType.BrokenCreativeDetector, map);
            }
        }

        @Override // io.bidmachine.AdProcessCallback
        public void processClicked() {
            final t tVarV = v();
            if (tVarV != null) {
                Logger.d(tVarV.f64735a, new ga.b() { // from class: io.bidmachine.c0
                    @Override // ga.b
                    public final Object get() {
                        return t.c.A(tVarV);
                    }
                });
                b9.a adObject = tVarV.getAdObject();
                if (adObject != null) {
                    adObject.onClicked();
                }
                tVarV.o(TrackEventType.Click);
            }
            t(new Executable() { // from class: io.bidmachine.d0
                @Override // io.bidmachine.Executable
                public final void execute(Object obj) {
                    ((AdProcessCallback) obj).processClicked();
                }
            });
        }

        @Override // io.bidmachine.AdProcessCallback
        public void processClosed() {
            final t tVarV = v();
            if (tVarV != null) {
                Logger.d(tVarV.f64735a, new ga.b() { // from class: io.bidmachine.j0
                    @Override // ga.b
                    public final Object get() {
                        return this.f57100a.B(tVarV);
                    }
                });
                b9.a adObject = tVarV.getAdObject();
                if (adObject != null) {
                    adObject.onClosed(this.f64772l);
                }
                tVarV.o(TrackEventType.Close);
            }
            t(new Executable() { // from class: io.bidmachine.k0
                @Override // io.bidmachine.Executable
                public final void execute(Object obj) {
                    ((AdProcessCallback) obj).processClosed();
                }
            });
        }

        @Override // io.bidmachine.AdProcessCallback
        public void processDestroy() {
            t(new Executable() { // from class: io.bidmachine.w
                @Override // io.bidmachine.Executable
                public final void execute(Object obj) {
                    ((AdProcessCallback) obj).processDestroy();
                }
            });
            final t tVarV = v();
            if (tVarV != null) {
                Logger.d(tVarV.f64735a, new ga.b() { // from class: io.bidmachine.x
                    @Override // ga.b
                    public final Object get() {
                        return t.c.C(tVarV);
                    }
                });
                tVarV.n();
            }
        }

        @Override // io.bidmachine.AdProcessCallback
        public void processExpired() {
            final t tVarV = v();
            if (tVarV != null) {
                Logger.d(tVarV.f64735a, new ga.b() { // from class: io.bidmachine.a0
                    @Override // ga.b
                    public final Object get() {
                        return t.c.D(tVarV);
                    }
                });
                b9.a adObject = tVarV.getAdObject();
                if (adObject != null) {
                    adObject.onExpired();
                    tVarV.o(TrackEventType.Expired);
                }
            }
            t(new Executable() { // from class: io.bidmachine.b0
                @Override // io.bidmachine.Executable
                public final void execute(Object obj) {
                    ((AdProcessCallback) obj).processExpired();
                }
            });
            if (tVarV != null) {
                tVarV.D(false);
            }
            processDestroy();
        }

        @Override // io.bidmachine.AdProcessCallback
        public void processFillAd() {
            final t tVarV = v();
            if (tVarV != null) {
                Logger.d(tVarV.f64735a, new ga.b() { // from class: io.bidmachine.l0
                    @Override // ga.b
                    public final Object get() {
                        return t.c.E(tVarV);
                    }
                });
                if (tVarV.getAdsType().isFullscreen()) {
                    tVarV.E();
                }
                tVarV.o(TrackEventType.FillAd);
            }
            t(new Executable() { // from class: io.bidmachine.m0
                @Override // io.bidmachine.Executable
                public final void execute(Object obj) {
                    ((AdProcessCallback) obj).processFillAd();
                }
            });
        }

        @Override // io.bidmachine.AdProcessCallback
        public void processFinished() {
            final t tVarV = v();
            if (tVarV != null) {
                Logger.d(tVarV.f64735a, new ga.b() { // from class: io.bidmachine.n0
                    @Override // ga.b
                    public final Object get() {
                        return t.c.F(tVarV);
                    }
                });
                b9.a adObject = tVarV.getAdObject();
                if (adObject != null) {
                    adObject.onFinished();
                }
                this.f64772l = true;
            }
            t(new Executable() { // from class: io.bidmachine.o0
                @Override // io.bidmachine.Executable
                public final void execute(Object obj) {
                    ((AdProcessCallback) obj).processFinished();
                }
            });
        }

        @Override // io.bidmachine.AdProcessCallback
        public void processLoadFail(@NonNull final BMError bMError) {
            if (this.f64766f.getAndSet(true)) {
                return;
            }
            this.f64764d.set(false);
            this.f64765e.set(false);
            t tVarV = v();
            if (tVarV != null) {
                Logger.d(tVarV.f64735a, new ga.b() { // from class: io.bidmachine.q0
                    @Override // ga.b
                    public final Object get() {
                        return t.c.G(bMError);
                    }
                });
                tVarV.l();
                tVarV.p(TrackEventType.Load, bMError);
            }
            t(new Executable() { // from class: io.bidmachine.v
                @Override // io.bidmachine.Executable
                public final void execute(Object obj) {
                    ((AdProcessCallback) obj).processLoadFail(bMError);
                }
            });
            processDestroy();
        }

        @Override // io.bidmachine.AdProcessCallback
        public void processLoadSuccess() {
            if (this.f64766f.getAndSet(true)) {
                return;
            }
            this.f64764d.set(true);
            this.f64765e.set(false);
            final t tVarV = v();
            if (tVarV != null) {
                Logger.d(tVarV.f64735a, new ga.b() { // from class: io.bidmachine.y
                    @Override // ga.b
                    public final Object get() {
                        return t.c.I(tVarV);
                    }
                });
                tVarV.l();
                tVarV.o(TrackEventType.Load);
            }
            UserAgentManager.updateWebViewUserAgent();
            t(new Executable() { // from class: io.bidmachine.z
                @Override // io.bidmachine.Executable
                public final void execute(Object obj) {
                    ((AdProcessCallback) obj).processLoadSuccess();
                }
            });
        }

        @Override // io.bidmachine.AdProcessCallback
        public void processShowFail(@NonNull final BMError bMError) {
            t tVarV = v();
            if (tVarV != null) {
                Logger.d(tVarV.f64735a, new ga.b() { // from class: io.bidmachine.h0
                    @Override // ga.b
                    public final Object get() {
                        return t.c.K(bMError);
                    }
                });
                b9.a adObject = tVarV.getAdObject();
                if (adObject != null) {
                    adObject.onShowFailed();
                }
                tVarV.p(TrackEventType.Show, bMError);
            }
            t(new Executable() { // from class: io.bidmachine.i0
                @Override // io.bidmachine.Executable
                public final void execute(Object obj) {
                    ((AdProcessCallback) obj).processShowFail(bMError);
                }
            });
        }

        @Override // io.bidmachine.AdProcessCallback
        public void processShown() {
            this.f64767g.set(true);
            if (r()) {
                N();
            }
        }

        @Override // io.bidmachine.AdProcessCallback
        public void processStartVisibilityTracker() {
            this.f64768h.set(true);
        }

        @Override // io.bidmachine.AdProcessCallback
        public void processVisibilityTrackerImpression() {
            if (this.f64771k.getAndSet(true)) {
                return;
            }
            final t tVarV = v();
            if (tVarV != null) {
                Logger.d(tVarV.f64735a, new ga.b() { // from class: io.bidmachine.u
                    @Override // ga.b
                    public final Object get() {
                        return t.c.M(tVarV);
                    }
                });
                b9.a adObject = tVarV.getAdObject();
                if (adObject != null) {
                    adObject.onImpression();
                }
                tVarV.o(TrackEventType.Impression);
            }
            t(new Executable() { // from class: io.bidmachine.f0
                @Override // io.bidmachine.Executable
                public final void execute(Object obj) {
                    ((AdProcessCallback) obj).processVisibilityTrackerImpression();
                }
            });
        }

        @Override // io.bidmachine.AdProcessCallback
        public boolean processVisibilityTrackerShown() {
            this.f64769i.set(true);
            if (!r()) {
                return false;
            }
            N();
            return true;
        }

        void q(AdProcessCallback adProcessCallback) {
            synchronized (this.f64763c) {
                this.f64762b.put(adProcessCallback, Boolean.TRUE);
            }
        }

        void s() {
            this.f64761a.clear();
            synchronized (this.f64763c) {
                this.f64762b.clear();
            }
        }

        @Override // io.bidmachine.AdProcessCallback
        public void setVisibilitySource(@NonNull VisibilitySource visibilitySource) {
            this.f64773m = visibilitySource;
        }

        void t(Executable executable) {
            synchronized (this.f64763c) {
                try {
                    for (AdProcessCallback adProcessCallback : u()) {
                        if (adProcessCallback != null) {
                            executable.execute(adProcessCallback);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    static class d implements ExpirationHandler.Listener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AdProcessCallback f64774a;

        public d(@NonNull AdProcessCallback adProcessCallback) {
            this.f64774a = adProcessCallback;
        }

        @Override // io.bidmachine.ExpirationHandler.Listener
        public void onExpired() {
            this.f64774a.processLoadFail(new BMError(BMError.f65012f, -1, "Creative loading timeout reached"));
        }
    }

    public t(@NonNull AdRequestParameters adRequestParameters, @NonNull NetworkAdUnitManager networkAdUnitManager, @NonNull Response response, @NonNull Response.Seatbid seatbid, @NonNull Response.Seatbid.Bid bid, @NonNull Ad ad2, @NonNull NetworkAdapter networkAdapter) {
        boolean z10 = false;
        c cVar = new c(this);
        this.f64754t = cVar;
        this.f64758x = new AtomicBoolean(false);
        this.f64735a = new ea.b("AdResponse");
        this.f64736b = System.currentTimeMillis();
        this.f64737c = adRequestParameters;
        this.f64738d = networkAdUnitManager;
        this.f64749o = response.getId();
        this.f64739e = seatbid.getExt();
        this.f64740f = bid.getId();
        this.f64741g = ad2;
        AdExtension adExtensionFindFirstAdExtension = ProtoUtils.findFirstAdExtension(ad2);
        z0 z0Var = new z0(adRequestParameters.getAdsType(), seatbid, bid, ad2, networkAdapter, adExtensionFindFirstAdExtension);
        this.f64742h = z0Var;
        this.f64743i = v(adExtensionFindFirstAdExtension);
        this.f64744j = u(adExtensionFindFirstAdExtension);
        long orDefault = Utils.getOrDefault(bid.getExp(), Response.Seatbid.Bid.getDefaultInstance().getExp(), f64734y) * 1000;
        this.f64745k = orDefault;
        BidMachineTrackingObject bidMachineTrackingObject = new BidMachineTrackingObject(z0Var.getId());
        this.f64746l = bidMachineTrackingObject;
        bidMachineTrackingObject.setAdResponse(this);
        this.f64747m = networkAdUnitManager.findOrAddWinnerNetworkAdUnit(networkAdapter, adRequestParameters.getAdsFormat(), z0Var.getNetworkParams());
        this.f64748n = new ExpirationHandler(orDefault, this);
        int creativeLoadingTimeout = adExtensionFindFirstAdExtension != null ? adExtensionFindFirstAdExtension.getCreativeLoadingTimeout() : 0;
        this.f64756v = creativeLoadingTimeout > 0 ? new ExpirationHandler(creativeLoadingTimeout, new d(cVar)) : null;
        if (adExtensionFindFirstAdExtension != null && adExtensionFindFirstAdExtension.getCridMonitoringEnabled()) {
            z10 = true;
        }
        this.f64757w = z10;
        t(bid);
        H();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String A() {
        return String.format("onLoadStart - %s", this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String B() {
        return String.format("release - %s", this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C() {
        try {
            b9.a adObject = getAdObject();
            if (adObject != null) {
                adObject.hide();
            }
        } catch (Throwable th) {
            Logger.w(th);
        }
    }

    private void H() {
        this.f64748n.start();
    }

    private boolean j() {
        return (wasShown() || isExpired()) ? false : true;
    }

    private void t(Response.Seatbid.Bid bid) {
        ProtoUtils.addEvent(this.f64750p, TrackEventType.MediationWin, bid.getPurl());
        ProtoUtils.addEvent(this.f64750p, TrackEventType.MediationLoss, bid.getLurl());
    }

    private AdCacheControl u(AdExtension adExtension) {
        AdCacheControl adCacheControl;
        if (adExtension == null || (adCacheControl = adExtension.getAdCacheControl()) == AdCacheControl.UNRECOGNIZED) {
            return null;
        }
        return adCacheControl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String w() {
        return String.format("attachRequest - %s", this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String x() {
        return String.format("destroy - %s", this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String y() {
        return String.format("detachRequest - %s", this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String z() {
        return String.format("notifyExpired - %s", this);
    }

    void D(boolean z10) {
        Logger.d(this.f64735a, new ga.b() { // from class: io.bidmachine.q
            @Override // ga.b
            public final Object get() {
                return this.f63509a.z();
            }
        });
        this.f64751q.set(true);
        I();
        s(null);
        if (z10) {
            n();
        }
    }

    void E() {
        I();
        AdResponseManager.get().m(this);
    }

    void F() {
        Logger.d(this.f64735a, new ga.b() { // from class: io.bidmachine.o
            @Override // ga.b
            public final Object get() {
                return this.f63497a.B();
            }
        });
        AdResponseManager adResponseManager = AdResponseManager.get();
        if (!j() || !adResponseManager.d(this)) {
            n();
            return;
        }
        k();
        setStatus(AdResponseStatus.Idle);
        Utils.onUiThread(new Runnable() { // from class: io.bidmachine.p
            @Override // java.lang.Runnable
            public final void run() {
                this.f63503a.C();
            }
        });
    }

    void G() {
        ExpirationHandler expirationHandler = this.f64756v;
        if (expirationHandler != null) {
            expirationHandler.start();
        }
    }

    void I() {
        this.f64748n.stop();
    }

    public void attachAdRequest(@Nullable AdRequest<?, ?, ?> adRequest) {
        if (adRequest == null) {
            return;
        }
        Logger.d(this.f64735a, new ga.b() { // from class: io.bidmachine.n
            @Override // ga.b
            public final Object get() {
                return this.f63348a.w();
            }
        });
        this.f64752r.add(new WeakReference(adRequest));
    }

    public long calculateExpirationLeftMs() {
        return this.f64745k - (System.currentTimeMillis() - this.f64736b);
    }

    public boolean canCache() {
        return this.f64744j == AdCacheControl.AD_CACHE_CONTROL_ENABLED;
    }

    public void detachAdRequest(@Nullable AdRequest<?, ?, ?> adRequest) {
        if (adRequest == null) {
            return;
        }
        Logger.d(this.f64735a, new ga.b() { // from class: io.bidmachine.l
            @Override // ga.b
            public final Object get() {
                return this.f57116a.y();
            }
        });
        ArrayList arrayList = new ArrayList();
        for (WeakReference weakReference : this.f64752r) {
            AdRequest<?, ?, ?> adRequest2 = (AdRequest) weakReference.get();
            if (adRequest2 == null || adRequest2 == adRequest) {
                arrayList.add(weakReference);
            }
        }
        this.f64752r.removeAll(arrayList);
        if (this.f64752r.isEmpty()) {
            F();
        }
    }

    @NonNull
    public Ad getAd() {
        return this.f64741g;
    }

    @Nullable
    public b9.a getAdObject() {
        return this.f64755u;
    }

    @NonNull
    public AdRequestParameters getAdRequestParameters() {
        return this.f64737c;
    }

    @NonNull
    public AdsType getAdsType() {
        return this.f64737c.getAdsType();
    }

    @NonNull
    public b9.c getAuctionResult() {
        return this.f64742h;
    }

    @Nullable
    public CreativeFormat getCreativeFormat() {
        return this.f64742h.getCreativeFormat();
    }

    @Nullable
    public AdExtension.EventConfiguration getEventConfiguration() {
        return this.f64743i;
    }

    public double getPrice() {
        return this.f64742h.getPrice();
    }

    public synchronized AdResponseStatus getStatus() {
        return this.f64753s;
    }

    @Nullable
    public List<String> getTrackUrlListByEvent(@NonNull TrackEventType trackEventType) {
        return (List) this.f64750p.get(trackEventType);
    }

    @Nullable
    public List<String> getTrackUrls(@NonNull TrackEventType trackEventType) {
        b9.a adObject = getAdObject();
        b9.b params = adObject != null ? adObject.getParams() : null;
        if (params != null) {
            return params.getTrackUrls(trackEventType);
        }
        return null;
    }

    @NonNull
    public NetworkAdUnit getWinnerNetworkAdUnit() {
        return this.f64747m;
    }

    public boolean isAdLoaded() {
        return getAdObject() != null && this.f64754t.f64764d.get();
    }

    public boolean isCached() {
        return this.f64758x.get();
    }

    public boolean isExpired() {
        return this.f64751q.get();
    }

    void k() {
        Iterator it = this.f64752r.iterator();
        while (it.hasNext()) {
            ((WeakReference) it.next()).clear();
        }
        this.f64752r.clear();
    }

    void l() {
        ExpirationHandler expirationHandler = this.f64756v;
        if (expirationHandler != null) {
            expirationHandler.stop();
        }
        this.f64756v = null;
    }

    public synchronized void loadAdObject(@NonNull ContextProvider contextProvider, @NonNull AdRequest adRequest, @NonNull BidMachineAd bidMachineAd, @NonNull AdProcessCallback adProcessCallback) {
        NetworkAdapter networkAdapterFindNetworkAdapter;
        onAdLoadStart(adRequest);
        this.f64754t.q(adProcessCallback);
        if (isAdLoaded()) {
            adProcessCallback.processLoadSuccess();
            return;
        }
        if (this.f64754t.f64765e.getAndSet(true)) {
            return;
        }
        this.f64746l.eventStart(TrackEventType.Load);
        if (isExpired()) {
            this.f64754t.processLoadFail(BMError.f65017k);
            return;
        }
        if (wasShown()) {
            this.f64754t.processLoadFail(BMError.f65018l);
            return;
        }
        try {
            networkAdapterFindNetworkAdapter = adRequest.getAdsType().findNetworkAdapter(this.f64741g);
        } catch (Throwable th) {
            Logger.w(th);
            this.f64754t.processLoadFail(BMError.throwable("Exception processing response", th));
        }
        if (networkAdapterFindNetworkAdapter == null) {
            this.f64754t.processLoadFail(BMError.incorrectContent("Failed to get adapter by response"));
            return;
        }
        b9.b bVarCreateAdObjectParams = adRequest.getAdsType().createAdObjectParams(this.f64741g);
        if (bVarCreateAdObjectParams != null && bVarCreateAdObjectParams.isValid()) {
            b9.a aVarCreateAdObject = bidMachineAd.createAdObject(contextProvider, adRequest, networkAdapterFindNetworkAdapter, bVarCreateAdObjectParams, this.f64754t);
            if (aVarCreateAdObject == null) {
                this.f64754t.processLoadFail(BMError.incorrectContent("Failed to create ad object by response"));
                return;
            }
            this.f64755u = aVarCreateAdObject;
            G();
            aVarCreateAdObject.load(contextProvider, adRequest.obtainUnifiedRequestParams(), this.f64747m);
            return;
        }
        this.f64754t.processLoadFail(BMError.incorrectContent("Failed to get parameters by response"));
    }

    Value m() {
        Struct.Builder builderPutFields = Struct.newBuilder().putFields("price", Value.newBuilder().setNumberValue(this.f64742h.getPrice()).build()).putFields(AuthenticationTokenClaims.JSON_KEY_EXP, Value.newBuilder().setNumberValue(calculateExpirationLeftMs()).build()).putFields(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, Value.newBuilder().setStringValue(this.f64749o).build()).putFields("bid_id", Value.newBuilder().setStringValue(this.f64740f).build());
        if (this.f64739e.getFieldsCount() > 0) {
            builderPutFields.putFields("seat", Value.newBuilder().setStructValue(this.f64739e).build());
        }
        return Value.newBuilder().setStructValue(builderPutFields).build();
    }

    void n() {
        Logger.d(this.f64735a, new ga.b() { // from class: io.bidmachine.s
            @Override // ga.b
            public final Object get() {
                return this.f64725a.x();
            }
        });
        AdResponseManager.get().m(this);
        l();
        k();
        I();
        this.f64754t.s();
        this.f64750p.clear();
        this.f64738d.notifyNetworkClearAuction();
        if (this.f64754t.x()) {
            p(TrackEventType.Load, BMError.f65021o);
        }
        if (this.f64755u != null) {
            o(TrackEventType.Destroy);
        }
        this.f64746l.clear();
        Utils.onUiThread(new a());
    }

    void o(TrackEventType trackEventType) {
        q(trackEventType, null, null);
    }

    public void onAdLoadStart(@Nullable AdRequest<?, ?, ?> adRequest) {
        Logger.d(this.f64735a, new ga.b() { // from class: io.bidmachine.m
            @Override // ga.b
            public final Object get() {
                return this.f57126a.A();
            }
        });
        s(adRequest);
    }

    @Override // io.bidmachine.ExpirationHandler.Listener
    public void onExpired() {
        this.f64754t.processExpired();
    }

    void p(TrackEventType trackEventType, BMError bMError) {
        q(trackEventType, bMError, null);
    }

    void q(TrackEventType trackEventType, BMError bMError, Map map) {
        this.f64746l.eventFinish(trackEventType, getAdsType(), this, bMError, map);
    }

    void r(TrackEventType trackEventType, Map map) {
        q(trackEventType, null, map);
    }

    public void removeCallback(@NonNull AdProcessCallback adProcessCallback) {
        this.f64754t.O(adProcessCallback);
    }

    void s(AdRequest adRequest) {
        Iterator it = this.f64752r.iterator();
        while (it.hasNext()) {
            AdRequest adRequest2 = (AdRequest) ((WeakReference) it.next()).get();
            if (adRequest2 != null && adRequest2 != adRequest) {
                adRequest2.processExpired();
            }
        }
    }

    public synchronized void setCached(boolean z10) {
        this.f64758x.set(z10);
    }

    public synchronized void setStatus(@NonNull AdResponseStatus adResponseStatus) {
        this.f64753s = adResponseStatus;
    }

    @NonNull
    public String toString() {
        return this.f64742h.toString();
    }

    AdExtension.EventConfiguration v(AdExtension adExtension) {
        AdExtension.EventConfiguration eventConfiguration;
        if (adExtension == null || (eventConfiguration = adExtension.getEventConfiguration()) == AdExtension.EventConfiguration.getDefaultInstance()) {
            return null;
        }
        return eventConfiguration;
    }

    public boolean wasShown() {
        return this.f64754t.f64770j.get();
    }
}
