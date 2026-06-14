package io.odeeo.internal.u1;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import com.ironsource.D5;
import io.odeeo.internal.l1.u;
import io.odeeo.internal.l2.l;
import io.odeeo.internal.u1.f;
import io.odeeo.internal.u1.g;
import io.odeeo.internal.u1.h;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlowKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SuppressLint({"ViewConstructor"})
public final class f extends l implements c, b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final h f75395f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final e f75396g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final a f75397h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final kotlinx.coroutines.flow.l f75398i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final kotlinx.coroutines.flow.e f75399j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final AtomicInteger f75400k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final AtomicBoolean f75401l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final AtomicBoolean f75402m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final AtomicBoolean f75403n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final AtomicReference<io.odeeo.internal.p1.b> f75404o;

    public /* synthetic */ f(Context context, h hVar, e eVar, a aVar, g gVar, int i10, kotlin.jvm.internal.l lVar) {
        this(context, (i10 & 2) != 0 ? new h.a() : hVar, (i10 & 4) != 0 ? new e() : eVar, (i10 & 8) != 0 ? new a() : aVar, (i10 & 16) != 0 ? new g.a() : gVar);
    }

    public static final void a(f this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f75401l.set(true);
        this$0.removeAllViews();
        this$0.clearHistory();
        this$0.clearCache(true);
        this$0.destroy();
    }

    public static final void b(f this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        super.onPause();
    }

    public static final void c(f this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        super.onResume();
    }

    private final io.odeeo.internal.p1.b getCurrentClickData() {
        return this.f75404o.get();
    }

    @Override // io.odeeo.internal.u1.c, io.odeeo.internal.d1.d
    public void addFriendlyObstruction(@NotNull io.odeeo.internal.d1.a omSdk) {
        Intrinsics.checkNotNullParameter(omSdk, "omSdk");
    }

    public final void d() {
        this.f75397h.setListener(this);
        setWebViewClient(this.f75397h);
    }

    @Override // io.odeeo.internal.u1.c
    public void destroyAd() {
        c();
        this.f75395f.post(new Runnable() { // from class: dc.c
            @Override // java.lang.Runnable
            public final void run() {
                f.a(this.f54406a);
            }
        });
    }

    @Override // io.odeeo.internal.u1.c
    @NotNull
    public kotlinx.coroutines.flow.e getEvents() {
        return this.f75399j;
    }

    @Override // io.odeeo.internal.u1.c
    @NotNull
    public View getView() {
        return this;
    }

    @Override // io.odeeo.internal.u1.b
    public void onAdClicked(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        io.odeeo.internal.p1.b currentClickData = getCurrentClickData();
        if (currentClickData != null) {
            this.f75398i.tryEmit(new u.b(url, currentClickData));
        }
    }

    @Override // io.odeeo.internal.u1.b
    public void onClick() {
        super.performClick();
    }

    @Override // io.odeeo.internal.u1.b
    public void onError(int i10, @NotNull String description, @NotNull String failingUrl) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(failingUrl, "failingUrl");
        d dVarWebViewToAdError = this.f75396g.webViewToAdError(i10);
        b();
        if (this.f75400k.get() != 0 || dVarWebViewToAdError.getCode() == 0) {
            return;
        }
        this.f75400k.set(dVarWebViewToAdError.getCode());
        this.f75398i.tryEmit(new u.c(this, dVarWebViewToAdError.getCode()));
    }

    @Override // io.odeeo.internal.u1.b
    public void onLoaded() {
        if (this.f75400k.get() == 0 && this.f75402m.get() && !this.f75403n.getAndSet(true)) {
            setAlpha(1.0f);
            this.f75398i.tryEmit(new u.a(this));
        }
    }

    @Override // android.webkit.WebView
    public void onPause() {
        this.f75395f.post(new Runnable() { // from class: dc.a
            @Override // java.lang.Runnable
            public final void run() {
                f.b(this.f54404a);
            }
        });
    }

    @Override // android.webkit.WebView
    public void onResume() {
        this.f75395f.post(new Runnable() { // from class: dc.b
            @Override // java.lang.Runnable
            public final void run() {
                f.c(this.f54405a);
            }
        });
    }

    @Override // io.odeeo.internal.u1.c, io.odeeo.internal.d1.d
    public void registerAdView(@NotNull io.odeeo.internal.d1.a omSdk) {
        Intrinsics.checkNotNullParameter(omSdk, "omSdk");
        omSdk.registerAdView(this);
    }

    @Override // io.odeeo.internal.u1.c
    public void removeAd() {
        if (this.f75401l.get()) {
            return;
        }
        this.f75400k.set(0);
        c();
        b();
    }

    @Override // io.odeeo.internal.u1.c
    public void showAd(@NotNull io.odeeo.internal.p1.a ad2, @NotNull io.odeeo.internal.p1.b trackingData) {
        Intrinsics.checkNotNullParameter(ad2, "ad");
        Intrinsics.checkNotNullParameter(trackingData, "trackingData");
        this.f75404o.set(trackingData);
        this.f75403n.set(false);
        setAlpha(0.0f);
        if (ad2 instanceof io.odeeo.internal.p1.c) {
            this.f75397h.resetState();
            this.f75402m.set(true);
            a(((io.odeeo.internal.p1.c) ad2).getData());
        }
    }

    public final void b() {
        this.f75402m.set(false);
        this.f75403n.set(false);
        setAlpha(0.0f);
        loadDataWithBaseURL(null, "", "text/html", D5.N, null);
        clearHistory();
    }

    public final void c() {
        this.f75404o.set(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(@NotNull Context context, @NotNull h mainThreadHandler, @NotNull e errorConfig, @NotNull a bannerWebViewClient, @NotNull g webViewSettings) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mainThreadHandler, "mainThreadHandler");
        Intrinsics.checkNotNullParameter(errorConfig, "errorConfig");
        Intrinsics.checkNotNullParameter(bannerWebViewClient, "bannerWebViewClient");
        Intrinsics.checkNotNullParameter(webViewSettings, "webViewSettings");
        this.f75395f = mainThreadHandler;
        this.f75396g = errorConfig;
        this.f75397h = bannerWebViewClient;
        kotlinx.coroutines.flow.l lVarMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 1, null, 4, null);
        this.f75398i = lVarMutableSharedFlow$default;
        this.f75399j = FlowKt.asSharedFlow(lVarMutableSharedFlow$default);
        this.f75400k = new AtomicInteger(0);
        this.f75401l = new AtomicBoolean(false);
        this.f75402m = new AtomicBoolean(false);
        this.f75403n = new AtomicBoolean(false);
        this.f75404o = new AtomicReference<>(null);
        webViewSettings.configure(this);
        d();
        setAlpha(0.0f);
    }

    public final void a(String str) {
        loadDataWithBaseURL(null, str, "text/html", "UTF-8", null);
    }
}
