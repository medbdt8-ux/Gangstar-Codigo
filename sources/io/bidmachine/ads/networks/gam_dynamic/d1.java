package io.bidmachine.ads.networks.gam_dynamic;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.work.WorkRequest;
import com.explorestack.protobuf.StringValue;
import com.explorestack.protobuf.Struct;
import com.explorestack.protobuf.UInt32Value;
import com.explorestack.protobuf.UInt64Value;
import com.facebook.internal.AnalyticsEvents;
import io.bidmachine.AdsFormat;
import io.bidmachine.ads.networks.gam_dynamic.k1;
import io.bidmachine.ads.networks.gam_dynamic.l1;
import io.bidmachine.core.Logger;
import io.bidmachine.core.Utils;
import io.bidmachine.protobuf.Waterfall;
import io.bidmachine.utils.BMError;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes9.dex */
class d1 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final ca.d f55647w = new io.bidmachine.util.taskmanager.coroutine.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ea.b f55648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f55649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r0 f55650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final AdsFormat f55651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final v6.b f55652e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final o f55653f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final g f55654g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final j f55655h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final t0 f55656i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final List f55657j = new LinkedList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final AtomicBoolean f55658k = new AtomicBoolean(false);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final AtomicBoolean f55659l = new AtomicBoolean(false);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final AtomicBoolean f55660m = new AtomicBoolean(false);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final AtomicInteger f55661n = new AtomicInteger(0);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    String f55662o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    String f55663p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f55664q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    int f55665r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f55666s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    long f55667t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    StringValue f55668u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    k1 f55669v;

    class a implements l1.b {
        a() {
        }

        @Override // io.bidmachine.ads.networks.gam_dynamic.l1.b, io.bidmachine.core.NetworkRequest.c
        public void onCanceled() {
            d1.this.r("Request is canceled");
        }

        @Override // io.bidmachine.ads.networks.gam_dynamic.l1.b, io.bidmachine.core.NetworkRequest.b
        public void onFail(@Nullable BMError bMError) {
            d1.this.r(bMError != null ? bMError.getMessage() : AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN);
        }

        @Override // io.bidmachine.ads.networks.gam_dynamic.l1.b, io.bidmachine.core.NetworkRequest.b
        public void onSuccess(@Nullable Waterfall.Configuration configuration) {
            if (configuration != null) {
                d1.this.s(configuration);
            } else {
                d1.this.r("Configuration response is null");
            }
        }
    }

    class b implements k1.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicBoolean f55671a = new AtomicBoolean(false);

        public b() {
        }

        @Override // io.bidmachine.ads.networks.gam_dynamic.k1.c
        public void onAdLoaded() {
            this.f55671a.set(true);
            d1.this.f55661n.set(0);
        }

        @Override // io.bidmachine.ads.networks.gam_dynamic.k1.c
        public void onWaterfallLoadCompleted(@NonNull Queue<Waterfall.Result.AdUnit> queue) {
            d1.this.f55659l.set(false);
            if (!this.f55671a.get()) {
                d1.this.f55661n.incrementAndGet();
            }
            d1.this.u(queue);
        }
    }

    public d1(@NonNull Context context, @NonNull r0 r0Var, @NonNull AdsFormat adsFormat, @NonNull Waterfall.Configuration configuration, @NonNull v6.b bVar, @NonNull o oVar, @NonNull g gVar, @NonNull j jVar, @NonNull t0 t0Var) {
        this.f55648a = new ea.b(r0Var.getNetworkName() + "WaterfallController");
        this.f55649b = context.getApplicationContext();
        this.f55650c = r0Var;
        this.f55651d = adsFormat;
        this.f55652e = bVar;
        this.f55653f = oVar;
        this.f55654g = gVar;
        this.f55656i = t0Var;
        this.f55655h = jVar;
        v(configuration);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String j(long j10) {
        return String.format("(%s) Execution waterfall load started after - %s ms (failedAttempts - %s, maxRetryDegree - %s, retryBase - %s sec)", this.f55651d, Long.valueOf(j10), Integer.valueOf(this.f55661n.get()), Integer.valueOf(this.f55666s), Integer.valueOf(this.f55665r));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String k() {
        return String.format("(%s) Fail to start loading waterfall", this.f55651d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String l(String str) {
        return String.format("(%s) onWaterfallRequestFail - %s", this.f55651d, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String m() {
        return String.format("(%s) onWaterfallRequestSuccess", this.f55651d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String n() {
        return String.format("(%s) Loading completed", this.f55651d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String o() {
        return String.format("(%s) Request next waterfall", this.f55651d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int p(Waterfall.Configuration.AdUnit adUnit, Waterfall.Configuration.AdUnit adUnit2) {
        return -Double.compare(adUnit.getPrice(), adUnit2.getPrice());
    }

    long h() {
        return (long) (Math.pow(this.f55665r, Math.min(this.f55661n.get(), this.f55666s)) * 1000.0d);
    }

    void i() {
        this.f55669v = null;
    }

    public void load(boolean z10) {
        if (this.f55658k.compareAndSet(false, true)) {
            this.f55659l.set(true);
            this.f55661n.set(0);
            q();
        } else {
            if (!z10 || this.f55659l.get()) {
                return;
            }
            this.f55660m.set(true);
        }
    }

    void q() {
        this.f55660m.set(false);
        this.f55669v = new k1(this.f55649b, this.f55650c, this.f55651d, this.f55652e, this.f55653f, this.f55654g, this.f55655h, this.f55656i, this.f55662o, this.f55657j, this.f55664q, new b());
        final long jH = h();
        Logger.d(this.f55648a, new ga.b() { // from class: io.bidmachine.ads.networks.gam_dynamic.w0
            @Override // ga.b
            public final Object get() {
                return this.f55741a.j(jH);
            }
        });
        if (this.f55656i.execute(this.f55669v, jH)) {
            return;
        }
        Logger.d(this.f55648a, new ga.b() { // from class: io.bidmachine.ads.networks.gam_dynamic.x0
            @Override // ga.b
            public final Object get() {
                return this.f55744a.k();
            }
        });
        t();
    }

    void r(final String str) {
        Logger.d(this.f55648a, new ga.b() { // from class: io.bidmachine.ads.networks.gam_dynamic.b1
            @Override // ga.b
            public final Object get() {
                return this.f55641a.l(str);
            }
        });
        q();
    }

    void s(Waterfall.Configuration configuration) {
        Logger.d(this.f55648a, new ga.b() { // from class: io.bidmachine.ads.networks.gam_dynamic.c1
            @Override // ga.b
            public final Object get() {
                return this.f55644a.m();
            }
        });
        v(configuration);
        if (this.f55660m.get() || !configuration.getShouldBreak()) {
            q();
        } else {
            t();
        }
    }

    void t() {
        Logger.d(this.f55648a, new ga.b() { // from class: io.bidmachine.ads.networks.gam_dynamic.a1
            @Override // ga.b
            public final Object get() {
                return this.f55634a.n();
            }
        });
        i();
        this.f55658k.set(false);
    }

    void u(Queue queue) {
        Logger.d(this.f55648a, new ga.b() { // from class: io.bidmachine.ads.networks.gam_dynamic.z0
            @Override // ga.b
            public final Object get() {
                return this.f55747a.o();
            }
        });
        if (TextUtils.isEmpty(this.f55663p) || !Utils.isHttpUrl(this.f55663p)) {
            r("Request next waterfall failed (refreshUrl is null or empty or incorrect)");
            return;
        }
        Waterfall.Result.Builder builderAddAllAdUnitResults = Waterfall.Result.newBuilder().setFormat(StringValue.newBuilder().setValue(this.f55651d.getRemoteName()).build()).addAllAdUnitResults(queue);
        String str = this.f55662o;
        if (str != null) {
            builderAddAllAdUnitResults.setWaterfallId(str);
        }
        List listI = this.f55654g.i(this.f55651d);
        if (listI != null && !listI.isEmpty()) {
            builderAddAllAdUnitResults.addAllCachedAdUnits(listI);
        }
        Struct ext = this.f55650c.getExt(this.f55649b);
        if (ext != null) {
            builderAddAllAdUnitResults.setExt(ext);
        }
        StringValue stringValue = this.f55668u;
        if (stringValue != null) {
            builderAddAllAdUnitResults.setServerParams(stringValue);
        }
        a aVar = new a();
        l1 l1Var = new l1(this.f55663p, builderAddAllAdUnitResults.build(), (int) this.f55667t);
        l1Var.setCallback(aVar);
        l1Var.setCancelCallback(aVar);
        l1Var.request(f55647w);
    }

    void v(Waterfall.Configuration configuration) {
        this.f55662o = configuration.getId();
        this.f55657j.clear();
        List<Waterfall.Configuration.AdUnit> adUnitsList = configuration.getAdUnitsList();
        if (adUnitsList != null && !adUnitsList.isEmpty()) {
            this.f55657j.addAll(adUnitsList);
            w(this.f55657j);
        }
        StringValue refreshUrl = configuration.hasRefreshUrl() ? configuration.getRefreshUrl() : null;
        if (refreshUrl != null) {
            String value = refreshUrl.getValue();
            if (!TextUtils.isEmpty(value) && Utils.isHttpUrl(value)) {
                this.f55663p = refreshUrl.getValue();
            }
        }
        UInt32Value cacheSize = configuration.hasCacheSize() ? configuration.getCacheSize() : null;
        this.f55664q = cacheSize != null ? cacheSize.getValue() : 1;
        UInt32Value retryBase = configuration.hasRetryBase() ? configuration.getRetryBase() : null;
        this.f55665r = retryBase != null ? retryBase.getValue() : 2;
        UInt32Value maxRetryDegree = configuration.hasMaxRetryDegree() ? configuration.getMaxRetryDegree() : null;
        this.f55666s = maxRetryDegree != null ? maxRetryDegree.getValue() : 5;
        UInt64Value refreshTimeout = configuration.hasRefreshTimeout() ? configuration.getRefreshTimeout() : null;
        this.f55667t = refreshTimeout != null ? refreshTimeout.getValue() : WorkRequest.MIN_BACKOFF_MILLIS;
        this.f55668u = configuration.hasServerParams() ? configuration.getServerParams() : null;
    }

    void w(List list) {
        Collections.sort(list, new Comparator() { // from class: io.bidmachine.ads.networks.gam_dynamic.y0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return d1.p((Waterfall.Configuration.AdUnit) obj, (Waterfall.Configuration.AdUnit) obj2);
            }
        });
    }
}
