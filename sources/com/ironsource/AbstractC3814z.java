package com.ironsource;

import com.ironsource.C3646p0;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.NetworkInitializationListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdapterErrorType;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.unity3d.mediation.LevelPlayAdInfo;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC3814z implements AdapterAdListener, NetworkInitializationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final V0 f39939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final A f39940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final G f39941c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private WeakReference<D> f39942d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private E f39943e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private final BaseAdAdapter<?, ?> f39944f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private C3531i5 f39945g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private AbstractRunnableC3403ae f39946h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private final Map<String, Object> f39947i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f39948j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f39949k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f39950l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f39951m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    private final AdData f39952n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    private final C3595m2 f39953o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private final C3595m2 f39954p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f39955q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    private final String f39956r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f39957s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    private final String f39958t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    private final IronSource.a f39959u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f39960v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NotNull
    private final H f39961w;

    /* JADX INFO: renamed from: com.ironsource.z$a */
    public static final class a extends AbstractRunnableC3403ae {
        a() {
        }

        @Override // com.ironsource.AbstractRunnableC3403ae
        public void a() {
            long jA = C3531i5.a(AbstractC3814z.this.f39945g);
            IronLog ironLog = IronLog.INTERNAL;
            AbstractC3814z abstractC3814z = AbstractC3814z.this;
            ironLog.verbose(abstractC3814z.a("Load duration = " + jA + ", isBidder = " + abstractC3814z.u()));
            AbstractC3814z.this.f39951m = true;
            AbstractC3814z.this.f().e().e().a(jA, 1025, false);
            AbstractC3814z.this.f().e().e().a(jA, 1025, "time out", false);
            AbstractC3814z abstractC3814z2 = AbstractC3814z.this;
            IronSourceError ironSourceErrorBuildLoadFailedError = ErrorBuilder.buildLoadFailedError("time out");
            Intrinsics.checkNotNullExpressionValue(ironSourceErrorBuildLoadFailedError, "buildLoadFailedError(errorMessage)");
            abstractC3814z2.a(ironSourceErrorBuildLoadFailedError);
        }
    }

    public AbstractC3814z(@NotNull V0 adTools, @NotNull A instanceData, @NotNull G adInstancePayload, @NotNull D listener) {
        Intrinsics.checkNotNullParameter(adTools, "adTools");
        Intrinsics.checkNotNullParameter(instanceData, "instanceData");
        Intrinsics.checkNotNullParameter(adInstancePayload, "adInstancePayload");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f39939a = adTools;
        this.f39940b = instanceData;
        this.f39941c = adInstancePayload;
        this.f39942d = new WeakReference<>(listener);
        this.f39947i = new LinkedHashMap();
        this.f39952n = instanceData.g();
        this.f39953o = instanceData.n();
        this.f39954p = instanceData.p();
        this.f39955q = instanceData.j().j();
        this.f39956r = instanceData.r();
        this.f39957s = instanceData.s();
        this.f39958t = instanceData.w();
        this.f39959u = instanceData.h();
        this.f39960v = instanceData.v();
        this.f39961w = instanceData.t();
        BaseAdAdapter<?, ?> baseAdAdapterA = a(instanceData);
        this.f39944f = baseAdAdapterA;
        adTools.e().a(new B(adTools, instanceData, baseAdAdapterA));
        adTools.e().a(new T1(instanceData.k()));
    }

    private final void B() {
        IronLog.INTERNAL.verbose(a(this, (String) null, 1, (Object) null));
        try {
            G();
            A();
        } catch (Throwable th) {
            C3633o4.d().a(th);
            String str = "unexpected error while calling adapter.loadAd() - " + th.getMessage();
            IronLog.INTERNAL.error(a(str));
            this.f39939a.e().h().g(str);
            a(AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL, 510, str);
        }
    }

    private final void C() {
        IronLog.INTERNAL.verbose(a(this, (String) null, 1, (Object) null));
        this.f39939a.e().a().a(k());
        D d10 = this.f39942d.get();
        if (d10 != null) {
            d10.a(this);
        }
    }

    private final void D() {
        IronLog ironLog = IronLog.INTERNAL;
        E e10 = null;
        ironLog.verbose(a(this, (String) null, 1, (Object) null));
        H();
        if (this.f39951m) {
            c();
            this.f39939a.e().h().f("instance load success after it was already failed");
            return;
        }
        if (this.f39949k) {
            this.f39939a.e().h().f("instance load success after it was already loaded");
            return;
        }
        this.f39949k = true;
        long jA = C3531i5.a(this.f39945g);
        ironLog.verbose(a("Load duration = " + jA));
        this.f39939a.e().e().a(jA, false);
        a(C3646p0.a.LoadedSuccessfully);
        E e11 = this.f39943e;
        if (e11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadListener");
        } else {
            e10 = e11;
        }
        e10.a(this);
    }

    private final void E() {
        IronLog.INTERNAL.verbose(a(this, (String) null, 1, (Object) null));
        if (this.f39950l) {
            this.f39939a.e().h().f("instance opened after it was already opened");
            return;
        }
        this.f39950l = true;
        this.f39939a.e().a().g(k());
        a(C3646p0.a.ShowedSuccessfully);
        D d10 = this.f39942d.get();
        if (d10 != null) {
            d10.b(this);
        }
    }

    private final void F() {
        IronLog.INTERNAL.verbose(a(this, (String) null, 1, (Object) null));
        H();
        if (this.f39951m) {
            return;
        }
        B();
    }

    private final void G() {
        H();
        a aVarA = a();
        this.f39946h = aVarA;
        if (aVarA != null) {
            this.f39939a.a((AbstractRunnableC3403ae) aVarA, TimeUnit.SECONDS.toMillis(o()));
        }
    }

    private final void H() {
        AbstractRunnableC3403ae abstractRunnableC3403ae = this.f39946h;
        if (abstractRunnableC3403ae != null) {
            this.f39939a.b(abstractRunnableC3403ae);
            this.f39946h = null;
        }
    }

    private final int o() {
        Integer numF = this.f39940b.n().f();
        return (numF == null || numF.intValue() <= 0) ? this.f39940b.i().h() : numF.intValue();
    }

    protected abstract void A();

    public abstract void a(@NotNull I i10);

    @NotNull
    protected final AdData i() {
        return this.f39952n;
    }

    @Nullable
    protected final C3454dd j() {
        return this.f39940b.i().b().f();
    }

    @NotNull
    protected final String k() {
        return this.f39940b.i().l();
    }

    @NotNull
    protected final Map<String, Object> l() {
        return this.f39947i;
    }

    @Nullable
    public final C3595m2 m() {
        return this.f39954p;
    }

    @NotNull
    protected final A n() {
        return this.f39940b;
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdClicked() {
        a(new Runnable() { // from class: com.ironsource.bn
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC3814z.b(this.f36828a);
            }
        });
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdLoadFailed(@NotNull final AdapterErrorType adapterErrorType, final int i10, @NotNull final String errorMessage) {
        Intrinsics.checkNotNullParameter(adapterErrorType, "adapterErrorType");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        a(new Runnable() { // from class: com.ironsource.cn
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC3814z.a(this.f36886a, adapterErrorType, i10, errorMessage);
            }
        });
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdLoadSuccess() {
        onAdLoadSuccess(new LinkedHashMap());
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdOpened() {
        onAdOpened(new LinkedHashMap());
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdShowFailed(final int i10, @NotNull final String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        a(new Runnable() { // from class: com.ironsource.gn
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC3814z.a(this.f37243a, i10, errorMessage);
            }
        });
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.listener.NetworkInitializationListener
    public void onInitFailed(final int i10, @Nullable final String str) {
        a(new Runnable() { // from class: com.ironsource.dn
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC3814z.b(this.f36976a, i10, str);
            }
        });
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.listener.NetworkInitializationListener
    public void onInitSuccess() {
        a(new Runnable() { // from class: com.ironsource.en
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC3814z.c(this.f37067a);
            }
        });
    }

    @NotNull
    public final String p() {
        return this.f39956r;
    }

    @NotNull
    public final String q() {
        return this.f39958t;
    }

    public final int r() {
        return this.f39957s;
    }

    @NotNull
    public final H s() {
        return this.f39961w;
    }

    public final int t() {
        return this.f39960v;
    }

    public final boolean u() {
        return this.f39955q;
    }

    public final boolean v() {
        return this.f39951m;
    }

    public final boolean w() {
        return this.f39949k;
    }

    public final boolean x() {
        return this.f39948j;
    }

    public final boolean y() {
        return this.f39950l;
    }

    public boolean z() {
        return this.f39949k;
    }

    public void b() {
        IronLog.INTERNAL.verbose(a(this, (String) null, 1, (Object) null));
        H();
        this.f39939a.e().e().a(this.f39960v);
    }

    public void c() {
    }

    @NotNull
    public final IronSource.a d() {
        return this.f39959u;
    }

    @NotNull
    public LevelPlayAdInfo e() {
        String string = this.f39940b.i().b().b().toString();
        Intrinsics.checkNotNullExpressionValue(string, "instanceData.adUnitData.…roperties.adId.toString()");
        String strC = this.f39940b.i().b().c();
        String string2 = this.f39940b.h().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "instanceData.adFormat.toString()");
        return new LevelPlayAdInfo(string, strC, string2, this.f39940b.n(), null, this.f39940b.i().l(), kotlin.collections.o0.toMap(this.f39947i));
    }

    @NotNull
    public final V0 f() {
        return this.f39939a;
    }

    @Nullable
    public final BaseAdAdapter<?, ?> g() {
        return this.f39944f;
    }

    @NotNull
    public final C3595m2 h() {
        return this.f39953o;
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdLoadSuccess(@NotNull final Map<String, Object> extraData) {
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        a(new Runnable() { // from class: com.ironsource.hn
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC3814z.a(this.f37333a, extraData);
            }
        });
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdOpened(@NotNull final Map<String, Object> extraData) {
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        a(new Runnable() { // from class: com.ironsource.fn
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC3814z.b(this.f37180a, extraData);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(AbstractC3814z this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.F();
    }

    protected final void a(@NotNull C3646p0.a performance) {
        Intrinsics.checkNotNullParameter(performance, "performance");
        this.f39940b.a(performance);
    }

    private final void b(int i10, String str) {
        IronLog.INTERNAL.verbose(a("error = " + i10 + ", " + str));
        H();
        this.f39951m = true;
        a(AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL, i10, str, C3531i5.a(this.f39945g));
        a(new IronSourceError(i10, str));
    }

    protected final void a(@NotNull Runnable callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f39939a.a(callback);
    }

    public final void a(boolean z10) {
        this.f39939a.e().a().a(z10);
    }

    private final BaseAdAdapter<?, ?> a(A a10) {
        if (a10.i().e().q()) {
            return this.f39941c.b();
        }
        return this.f39939a.a(a10);
    }

    public final void a(@NotNull E listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a(this, (String) null, 1, (Object) null));
        this.f39943e = listener;
        this.f39948j = true;
        try {
            this.f39939a.e().e().a(false);
            this.f39945g = new C3531i5();
            G();
            BaseAdAdapter<?, ?> baseAdAdapter = this.f39944f;
            Intrinsics.checkNotNull(baseAdAdapter);
            AdapterBaseInterface networkAdapter = baseAdAdapter.getNetworkAdapter();
            if (networkAdapter != null) {
                networkAdapter.init(this.f39940b.g(), ContextProvider.getInstance().getApplicationContext(), this);
            } else {
                String str = "loadAd - network adapter not available " + this.f39958t;
                ironLog.error(a(str));
                b(C3815z0.c(this.f39940b.h()), str);
            }
        } catch (Throwable th) {
            C3633o4.d().a(th);
            String str2 = "loadAd - exception = " + th.getLocalizedMessage();
            IronLog.INTERNAL.error(a(str2));
            this.f39939a.e().h().g(str2);
            b(C3815z0.c(this.f39940b.h()), str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(AbstractC3814z this$0, Map extraData) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(extraData, "$extraData");
        this$0.f39947i.putAll(extraData);
        this$0.E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(AbstractC3814z this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(AbstractC3814z this$0, int i10, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.b(i10, str);
    }

    public static /* synthetic */ String a(AbstractC3814z abstractC3814z, String str, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createLogMessage");
        }
        if ((i10 & 1) != 0) {
            str = null;
        }
        return abstractC3814z.a(str);
    }

    @NotNull
    protected final String a(@Nullable String str) {
        return this.f39939a.a(str, this.f39958t);
    }

    private final a a() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(IronSourceError ironSourceError) {
        a(C3646p0.a.FailedToLoad);
        E e10 = this.f39943e;
        if (e10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadListener");
            e10 = null;
        }
        e10.a(ironSourceError, this);
    }

    private final void a(AdapterErrorType adapterErrorType, int i10, String str) {
        long jA = C3531i5.a(this.f39945g);
        IronLog.INTERNAL.verbose(a("Load duration = " + jA + ", error = " + i10 + ", " + str));
        H();
        if (this.f39951m) {
            c();
            a(adapterErrorType, i10, str, jA);
        } else {
            if (this.f39949k) {
                a(adapterErrorType);
                return;
            }
            this.f39951m = true;
            c();
            a(adapterErrorType, i10, str, jA);
            a(new IronSourceError(i10, str));
        }
    }

    protected final void a(int i10, @NotNull String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        IronLog.INTERNAL.verbose(a("Show error = " + i10 + ", " + errorMessage));
        this.f39939a.e().a().a(k(), i10, errorMessage, "");
        a(C3646p0.a.FailedToShow);
        D d10 = this.f39942d.get();
        if (d10 != null) {
            d10.a(this, new IronSourceError(i10, errorMessage));
        }
        c();
    }

    private final void a(AdapterErrorType adapterErrorType) {
        if (adapterErrorType == AdapterErrorType.ADAPTER_ERROR_TYPE_AD_EXPIRED) {
            this.f39939a.e().h().a("");
        } else {
            this.f39939a.e().h().f("instance load failed after it was already loaded");
        }
    }

    private final void a(AdapterErrorType adapterErrorType, int i10, String str, long j10) {
        if (adapterErrorType == AdapterErrorType.ADAPTER_ERROR_TYPE_NO_FILL) {
            this.f39939a.e().e().a(j10, i10);
        } else if (str != null && str.length() != 0) {
            this.f39939a.e().e().a(j10, i10, str, false);
        } else {
            this.f39939a.e().e().a(j10, i10, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(AbstractC3814z this$0, Map extraData) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(extraData, "$extraData");
        this$0.f39947i.putAll(extraData);
        this$0.D();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(AbstractC3814z this$0, AdapterErrorType adapterErrorType, int i10, String errorMessage) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(adapterErrorType, "$adapterErrorType");
        Intrinsics.checkNotNullParameter(errorMessage, "$errorMessage");
        this$0.a(adapterErrorType, i10, errorMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(AbstractC3814z this$0, int i10, String errorMessage) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(errorMessage, "$errorMessage");
        this$0.a(i10, errorMessage);
    }
}
