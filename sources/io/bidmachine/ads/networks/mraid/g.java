package io.bidmachine.ads.networks.mraid;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.ContextProvider;
import io.bidmachine.NetworkAdUnit;
import io.bidmachine.RendererConfiguration;
import io.bidmachine.core.Logger;
import io.bidmachine.core.Utils;
import io.bidmachine.iab.mraid.MraidInterstitial;
import io.bidmachine.iab.mraid.MraidType;
import io.bidmachine.measurer.MraidOMSDKAdMeasurer;
import io.bidmachine.utils.BMError;

/* JADX INFO: loaded from: classes9.dex */
class g extends aa.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MraidType f55763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MraidInterstitial f55764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MraidOMSDKAdMeasurer f55765c;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m f55766a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f55767b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ aa.i f55768c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f55769e;

        a(m mVar, Context context, aa.i iVar, String str) {
            this.f55766a = mVar;
            this.f55767b = context;
            this.f55768c = iVar;
            this.f55769e = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                g.this.f55764b = MraidInterstitial.newBuilder().setCacheControl(this.f55766a.f55784g).setPlaceholderTimeoutSec(this.f55766a.f55785h).setCloseTime(this.f55766a.f55786i).forceUseNativeCloseButton(this.f55766a.f55782e).setListener(new l(this.f55767b, this.f55768c, g.this.f55765c)).setR1(this.f55766a.f55787j).setR2(this.f55766a.f55788k).setDurationSec(this.f55766a.f55790m).setProductLink(this.f55766a.f55789l).setCloseStyle(this.f55766a.f55791n).setCountDownStyle(this.f55766a.f55792o).setProgressStyle(this.f55766a.f55793p).setAdMeasurer(g.this.f55765c).build(this.f55767b);
                g.this.f55764b.load(this.f55769e);
            } catch (Throwable th) {
                Logger.w(th);
                this.f55768c.onAdLoadFailed(BMError.throwable("Exception loading MRAID fullscreen object", th));
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                g.this.e();
            } catch (Throwable th) {
                Logger.w(th);
            }
        }
    }

    g(MraidType mraidType) {
        this.f55763a = mraidType;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        MraidInterstitial mraidInterstitial = this.f55764b;
        if (mraidInterstitial != null) {
            mraidInterstitial.destroy();
            this.f55764b = null;
        }
    }

    @Override // aa.b
    public void onDestroy() {
        MraidOMSDKAdMeasurer mraidOMSDKAdMeasurer = this.f55765c;
        if (mraidOMSDKAdMeasurer == null) {
            e();
        } else {
            mraidOMSDKAdMeasurer.destroy(new b());
            this.f55765c = null;
        }
    }

    @Override // aa.h
    public void show(@NonNull ContextProvider contextProvider, @NonNull aa.i iVar, @Nullable RendererConfiguration rendererConfiguration) throws Throwable {
        MraidInterstitial mraidInterstitial = this.f55764b;
        if (mraidInterstitial == null) {
            iVar.onAdShowFailed(BMError.internal("MRAID fullscreen object is null"));
            return;
        }
        if (!mraidInterstitial.isReady()) {
            iVar.onAdShowFailed(BMError.internal("MRAID fullscreen object is not ready"));
        } else if (this.f55764b.isShown()) {
            iVar.onAdShowFailed(BMError.internal("MRAID fullscreen object is already was shown"));
        } else {
            this.f55764b.show(contextProvider.getContext(), this.f55763a);
        }
    }

    @Override // aa.b
    public void load(@NonNull ContextProvider contextProvider, @NonNull aa.i iVar, @NonNull aa.j jVar, @NonNull aa.k kVar, @NonNull NetworkAdUnit networkAdUnit) throws Throwable {
        String strPrepareCreativeForMeasure;
        m mVar = new m(kVar);
        if (mVar.isValid(iVar)) {
            Context applicationContext = contextProvider.getApplicationContext();
            if (mVar.f55783f) {
                MraidOMSDKAdMeasurer mraidOMSDKAdMeasurer = new MraidOMSDKAdMeasurer();
                this.f55765c = mraidOMSDKAdMeasurer;
                strPrepareCreativeForMeasure = mraidOMSDKAdMeasurer.prepareCreativeForMeasure(mVar.f55779b);
            } else {
                strPrepareCreativeForMeasure = mVar.f55779b;
            }
            Utils.onUiThread(new a(mVar, applicationContext, iVar, strPrepareCreativeForMeasure));
        }
    }
}
