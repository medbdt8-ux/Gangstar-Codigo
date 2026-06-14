package io.bidmachine.ads.networks.vast;

import aa.h;
import aa.i;
import aa.j;
import aa.k;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.ContextProvider;
import io.bidmachine.NetworkAdUnit;
import io.bidmachine.RendererConfiguration;
import io.bidmachine.iab.vast.VastRequest;
import io.bidmachine.iab.vast.VideoType;
import io.bidmachine.iab.vast.activity.VastView;
import io.bidmachine.measurer.MraidOMSDKAdMeasurer;
import io.bidmachine.measurer.VastOMSDKAdMeasurer;
import io.bidmachine.utils.BMError;

/* JADX INFO: loaded from: classes9.dex */
class a extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final VideoType f55805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private VastOMSDKAdMeasurer f55806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MraidOMSDKAdMeasurer f55807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private VastRequest f55808d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f55809e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d f55810f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private VastView f55811g;

    /* JADX INFO: renamed from: io.bidmachine.ads.networks.vast.a$a, reason: collision with other inner class name */
    class RunnableC0791a implements Runnable {
        RunnableC0791a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.b();
        }
    }

    a(VideoType videoType) {
        this.f55805a = videoType;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        VastView vastView = this.f55811g;
        if (vastView != null) {
            vastView.destroy();
            this.f55811g = null;
        }
    }

    @Override // aa.b
    public void onDestroy() {
        this.f55809e = null;
        this.f55810f = null;
        VastOMSDKAdMeasurer vastOMSDKAdMeasurer = this.f55806b;
        if (vastOMSDKAdMeasurer != null) {
            vastOMSDKAdMeasurer.destroy();
            this.f55806b = null;
        }
        MraidOMSDKAdMeasurer mraidOMSDKAdMeasurer = this.f55807c;
        if (mraidOMSDKAdMeasurer != null) {
            mraidOMSDKAdMeasurer.destroy(new RunnableC0791a());
            this.f55807c = null;
        } else {
            b();
        }
        if (this.f55808d != null) {
            this.f55808d = null;
        }
    }

    @Override // aa.h
    public void show(@NonNull ContextProvider contextProvider, @NonNull i iVar, @Nullable RendererConfiguration rendererConfiguration) throws Throwable {
        VastRequest vastRequest = this.f55808d;
        if (vastRequest == null || !vastRequest.canDisplay()) {
            iVar.onAdShowFailed(BMError.internal("VAST fullscreen object is null or can not find video file"));
        } else {
            this.f55810f = new d(iVar, this.f55806b, this.f55807c);
            this.f55808d.display(contextProvider.getContext(), this.f55805a, this.f55810f, this.f55811g, this.f55806b, this.f55807c);
        }
    }

    @Override // aa.b
    public void load(@NonNull ContextProvider contextProvider, @NonNull i iVar, @NonNull j jVar, @NonNull k kVar, @NonNull NetworkAdUnit networkAdUnit) throws Throwable {
        e eVar = new e(kVar);
        if (eVar.isValid(iVar)) {
            if (eVar.f55824h) {
                this.f55806b = new VastOMSDKAdMeasurer();
                this.f55807c = new MraidOMSDKAdMeasurer();
            }
            Context applicationContext = contextProvider.getApplicationContext();
            this.f55809e = new b(iVar);
            this.f55811g = new VastView(applicationContext);
            VastRequest vastRequestBuild = VastRequest.newBuilder().setCacheControl(eVar.f55819c).setPlaceholderTimeoutSec(eVar.f55820d).setVideoCloseTime(eVar.f55821e).setCompanionCloseTime(eVar.f55822f).forceUseNativeCloseTime(eVar.f55823g).setAdMeasurer(this.f55806b).build();
            this.f55808d = vastRequestBuild;
            vastRequestBuild.loadVideoWithData(applicationContext, eVar.f55818b, this.f55809e);
        }
    }
}
