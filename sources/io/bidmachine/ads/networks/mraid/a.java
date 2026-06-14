package io.bidmachine.ads.networks.mraid;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.ContextProvider;
import io.bidmachine.NetworkAdUnit;
import io.bidmachine.RendererConfiguration;
import io.bidmachine.core.Logger;
import io.bidmachine.core.Utils;
import io.bidmachine.core.VisibilitySource;
import io.bidmachine.iab.CacheControl;
import io.bidmachine.iab.mraid.m;
import io.bidmachine.measurer.MraidOMSDKAdMeasurer;
import io.bidmachine.utils.BMError;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
class a extends aa.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f55749a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    io.bidmachine.iab.mraid.m f55750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MraidOMSDKAdMeasurer f55751c;

    /* JADX INFO: renamed from: io.bidmachine.ads.networks.mraid.a$a, reason: collision with other inner class name */
    class RunnableC0789a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m f55752a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ aa.f f55753b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f55754c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f55755e;

        RunnableC0789a(m mVar, aa.f fVar, Context context, String str) {
            this.f55752a = mVar;
            this.f55753b = fVar;
            this.f55754c = context;
            this.f55755e = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                a.this.f55750b = new m.a().setCacheControl(this.f55752a.f55784g).setPlaceholderTimeoutSec(this.f55752a.f55785h).setListener(new f(this.f55753b)).setAdMeasurer(a.this.f55751c).build(this.f55754c);
                a.this.f55750b.load(this.f55755e);
            } catch (Throwable th) {
                Logger.w(th);
                this.f55753b.onAdLoadFailed(BMError.throwable("Exception loading MRAID banner object", th));
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                a.this.c();
            } catch (Throwable th) {
                Logger.w(th);
            }
        }
    }

    a() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        io.bidmachine.iab.mraid.m mVar = this.f55750b;
        if (mVar != null) {
            mVar.destroy();
            this.f55750b = null;
        }
    }

    @Override // aa.b
    public void onDestroy() {
        MraidOMSDKAdMeasurer mraidOMSDKAdMeasurer = this.f55751c;
        if (mraidOMSDKAdMeasurer == null) {
            c();
        } else {
            mraidOMSDKAdMeasurer.destroy(new b());
            this.f55751c = null;
        }
    }

    @Override // aa.b
    public void onShown() {
        super.onShown();
        MraidOMSDKAdMeasurer mraidOMSDKAdMeasurer = this.f55751c;
        if (mraidOMSDKAdMeasurer != null) {
            mraidOMSDKAdMeasurer.trackShown();
        }
    }

    @Override // aa.p
    public void prepareToShow(@Nullable RendererConfiguration rendererConfiguration) throws Throwable {
        io.bidmachine.iab.mraid.m mVar;
        super.prepareToShow(rendererConfiguration);
        if (this.f55749a.compareAndSet(false, true) && (mVar = this.f55750b) != null) {
            mVar.show(null);
        }
    }

    @Override // aa.b
    public void load(@NonNull ContextProvider contextProvider, @NonNull aa.f fVar, @NonNull aa.g gVar, @NonNull aa.k kVar, @NonNull NetworkAdUnit networkAdUnit) throws Throwable {
        String strPrepareCreativeForMeasure;
        m mVar = new m(kVar);
        if (mVar.isValid(fVar)) {
            fVar.setVisibilitySource(mVar.f55784g == CacheControl.FullLoad ? VisibilitySource.BidMachine : VisibilitySource.All);
            Context applicationContext = contextProvider.getApplicationContext();
            if (mVar.f55783f) {
                MraidOMSDKAdMeasurer mraidOMSDKAdMeasurer = new MraidOMSDKAdMeasurer(true);
                this.f55751c = mraidOMSDKAdMeasurer;
                strPrepareCreativeForMeasure = mraidOMSDKAdMeasurer.prepareCreativeForMeasure(mVar.f55779b);
            } else {
                strPrepareCreativeForMeasure = mVar.f55779b;
            }
            Utils.onUiThread(new RunnableC0789a(mVar, fVar, applicationContext, strPrepareCreativeForMeasure));
        }
    }
}
