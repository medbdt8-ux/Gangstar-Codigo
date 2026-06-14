package com.applovin.impl.mediation.ads;

import android.view.ViewGroup;
import com.applovin.impl.d3;
import com.applovin.impl.f8;
import com.applovin.impl.g8;
import com.applovin.impl.mediation.ads.a;

/* JADX INFO: loaded from: classes3.dex */
public class b implements g8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f8022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d3 f8023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g8 f8024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f8 f8025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a.InterfaceC0141a f8026e;

    public b(d3 d3Var, ViewGroup viewGroup, a.InterfaceC0141a interfaceC0141a, com.applovin.impl.sdk.k kVar) {
        this.f8022a = kVar;
        this.f8023b = d3Var;
        this.f8026e = interfaceC0141a;
        this.f8025d = new f8(viewGroup, kVar);
        g8 g8Var = new g8(viewGroup, kVar, this);
        this.f8024c = g8Var;
        g8Var.a(d3Var);
        kVar.O();
        if (com.applovin.impl.sdk.o.a()) {
            kVar.O().a("MaxNativeAdView", "Created new MaxNativeAdView (" + this + ")");
        }
    }

    public void a() {
        this.f8024c.b();
    }

    public d3 b() {
        return this.f8023b;
    }

    public void c() {
        this.f8022a.O();
        if (com.applovin.impl.sdk.o.a()) {
            this.f8022a.O().a("MaxNativeAdView", "Handling view attached to window");
        }
        if (this.f8023b.u0().compareAndSet(false, true)) {
            this.f8022a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.f8022a.O().a("MaxNativeAdView", "Scheduling impression for ad manually...");
            }
            if (this.f8023b.getNativeAd().isExpired()) {
                com.applovin.impl.sdk.o.h("MaxNativeAdView", "Attempting to display an expired native ad. Check if an ad is expired before displaying using `MaxAd.getNativeAd().isExpired()`");
            } else {
                this.f8022a.f().a(this.f8023b);
            }
            this.f8022a.X().processRawAdImpression(this.f8023b, this.f8026e);
        }
    }

    @Override // com.applovin.impl.g8.a
    public void onLogVisibilityImpression() {
        a(this.f8025d.a(this.f8023b));
    }

    private void a(long j10) {
        if (this.f8023b.v0().compareAndSet(false, true)) {
            this.f8022a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.f8022a.O().a("MaxNativeAdView", "Scheduling viewability impression for ad...");
            }
            this.f8022a.X().processViewabilityAdImpressionPostback(this.f8023b, j10, this.f8026e);
        }
    }
}
