package io.bidmachine.measurer;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.color.utilities.Contrast;
import com.iab.omid.library.appodeal.adsession.AdEvents;
import com.iab.omid.library.appodeal.adsession.AdSession;
import com.iab.omid.library.appodeal.adsession.AdSessionConfiguration;
import com.iab.omid.library.appodeal.adsession.AdSessionContext;
import com.iab.omid.library.appodeal.adsession.ErrorType;
import com.iab.omid.library.appodeal.adsession.media.InteractionType;
import com.iab.omid.library.appodeal.adsession.media.MediaEvents;
import com.ironsource.Df;
import io.bidmachine.core.Logger;
import io.bidmachine.core.Utils;
import io.bidmachine.iab.IabError;
import io.bidmachine.iab.measurer.AdMeasurer;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
public abstract class OMSDKAdMeasurer<AdView extends View> implements AdMeasurer<AdView> {

    @Nullable
    private AdEvents adEvents;

    @Nullable
    private AdSession adSession;

    @Nullable
    private WeakReference<View> adViewWeak;

    @NonNull
    private final AtomicBoolean isShownTracked;
    private final boolean isTrackShownOutside;

    @Nullable
    private MediaEvents mediaEvents;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (OMSDKAdMeasurer.this.mediaEvents != null) {
                    OMSDKAdMeasurer.this.mediaEvents.resume();
                    OMSDKAdMeasurer.this.j("onMediaResumed");
                }
            } catch (Throwable th) {
                Logger.w(th);
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f57137a;

        b(float f10) {
            this.f57137a = f10;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (OMSDKAdMeasurer.this.mediaEvents != null) {
                    OMSDKAdMeasurer.this.mediaEvents.volumeChange(this.f57137a);
                    OMSDKAdMeasurer.this.j("onMediaVolumeChanged");
                }
            } catch (Throwable th) {
                Logger.w(th);
            }
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (OMSDKAdMeasurer.this.mediaEvents != null) {
                    OMSDKAdMeasurer.this.mediaEvents.skipped();
                    OMSDKAdMeasurer.this.j("onMediaSkipped");
                }
            } catch (Throwable th) {
                Logger.w(th);
            }
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                OMSDKAdMeasurer.this.mediaEvents = null;
                OMSDKAdMeasurer.this.adEvents = null;
                if (OMSDKAdMeasurer.this.adSession != null) {
                    OMSDKAdMeasurer.this.adSession.finish();
                }
                OMSDKAdMeasurer.this.j("destroy");
            } catch (Throwable th) {
                Logger.w(th);
            }
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ErrorType f57141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f57142b;

        e(ErrorType errorType, String str) {
            this.f57141a = errorType;
            this.f57142b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (OMSDKAdMeasurer.this.adSession != null) {
                    OMSDKAdMeasurer.this.adSession.error(this.f57141a, this.f57142b);
                    OMSDKAdMeasurer.this.j("error");
                }
            } catch (Throwable th) {
                Logger.w(th);
            }
        }
    }

    class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f57144a;

        f(ViewGroup viewGroup) {
            this.f57144a = viewGroup;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (OMSDKAdMeasurer.this.adSession != null) {
                    OMSDKAdMeasurer oMSDKAdMeasurer = OMSDKAdMeasurer.this;
                    oMSDKAdMeasurer.m(oMSDKAdMeasurer.adSession, this.f57144a);
                } else {
                    OMSDKAdMeasurer.this.adViewWeak = new WeakReference(this.f57144a);
                }
            } catch (Throwable th) {
                Logger.w(th);
            }
        }
    }

    class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (OMSDKAdMeasurer.this.adEvents != null) {
                    OMSDKAdMeasurer.this.adEvents.impressionOccurred();
                    OMSDKAdMeasurer.this.j("onAdShown");
                }
            } catch (Throwable th) {
                Logger.w(th);
            }
        }
    }

    class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (OMSDKAdMeasurer.this.mediaEvents != null) {
                    OMSDKAdMeasurer.this.mediaEvents.adUserInteraction(InteractionType.CLICK);
                    OMSDKAdMeasurer.this.j(Df.f34659f);
                }
            } catch (Throwable th) {
                Logger.w(th);
            }
        }
    }

    class i implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f57148a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f57149b;

        i(float f10, float f11) {
            this.f57148a = f10;
            this.f57149b = f11;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (OMSDKAdMeasurer.this.mediaEvents != null) {
                    OMSDKAdMeasurer.this.mediaEvents.start(this.f57148a / 1000.0f, this.f57149b);
                    OMSDKAdMeasurer.this.j("onMediaStarted");
                }
            } catch (Throwable th) {
                Logger.w(th);
            }
        }
    }

    class j implements Runnable {
        j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (OMSDKAdMeasurer.this.mediaEvents != null) {
                    OMSDKAdMeasurer.this.mediaEvents.firstQuartile();
                    OMSDKAdMeasurer.this.j("onMediaFirstQuartile");
                }
            } catch (Throwable th) {
                Logger.w(th);
            }
        }
    }

    class k implements Runnable {
        k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (OMSDKAdMeasurer.this.mediaEvents != null) {
                    OMSDKAdMeasurer.this.mediaEvents.midpoint();
                    OMSDKAdMeasurer.this.j("onMediaMidpoint");
                }
            } catch (Throwable th) {
                Logger.w(th);
            }
        }
    }

    class l implements Runnable {
        l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (OMSDKAdMeasurer.this.mediaEvents != null) {
                    OMSDKAdMeasurer.this.mediaEvents.thirdQuartile();
                    OMSDKAdMeasurer.this.j("onMediaThirdQuartile");
                }
            } catch (Throwable th) {
                Logger.w(th);
            }
        }
    }

    class m implements Runnable {
        m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (OMSDKAdMeasurer.this.mediaEvents != null) {
                    OMSDKAdMeasurer.this.mediaEvents.complete();
                    OMSDKAdMeasurer.this.j("onMediaCompleted");
                }
            } catch (Throwable th) {
                Logger.w(th);
            }
        }
    }

    class n implements Runnable {
        n() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (OMSDKAdMeasurer.this.mediaEvents != null) {
                    OMSDKAdMeasurer.this.mediaEvents.pause();
                    OMSDKAdMeasurer.this.j("onMediaPaused");
                }
            } catch (Throwable th) {
                Logger.w(th);
            }
        }
    }

    public OMSDKAdMeasurer() {
        this(false);
    }

    private void h(ErrorType errorType, String str) {
        Utils.onUiThread(new e(errorType, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(AdSession adSession, View view) {
        adSession.registerAdView(view);
        j("registerAdView");
    }

    private void n(AdSession adSession) {
        WeakReference<View> weakReference = this.adViewWeak;
        View view = weakReference != null ? weakReference.get() : null;
        if (view != null) {
            m(adSession, view);
        }
        this.adViewWeak = null;
    }

    public void destroy() {
        Utils.onUiThread(new d());
    }

    public void error(@NonNull String str) {
        h(ErrorType.GENERIC, str);
    }

    protected boolean i() {
        return this.adSession != null;
    }

    protected void j(String str) {
        Logger.d("AdMeasurer", str);
    }

    protected abstract void k(AdEvents adEvents);

    protected void l(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        try {
            AdSession adSessionCreateAdSession = AdSession.createAdSession(adSessionConfiguration, adSessionContext);
            this.adSession = adSessionCreateAdSession;
            this.adEvents = AdEvents.createAdEvents(adSessionCreateAdSession);
            if (adSessionConfiguration.isNativeMediaEventsOwner()) {
                this.mediaEvents = MediaEvents.createMediaEvents(this.adSession);
            }
            n(this.adSession);
            this.adSession.start();
            k(this.adEvents);
            j("prepareAdSession");
        } catch (Throwable th) {
            Logger.w(th);
        }
    }

    @Override // io.bidmachine.iab.measurer.AdMeasurer
    public void onAdClicked() {
        Utils.onUiThread(new h());
    }

    @Override // io.bidmachine.iab.measurer.AdMeasurer
    public void onAdShown() {
        if (this.isTrackShownOutside) {
            return;
        }
        trackShown();
    }

    @Override // io.bidmachine.iab.measurer.AdMeasurer
    public void onAdViewReady(@NonNull AdView adview) {
    }

    @Override // io.bidmachine.iab.measurer.AdMeasurer
    public void onError(@NonNull IabError iabError) {
        error(iabError.getMessage());
    }

    public void onMediaCompleted() {
        Utils.onUiThread(new m());
    }

    public void onMediaFirstQuartile() {
        Utils.onUiThread(new j());
    }

    public void onMediaMidpoint() {
        Utils.onUiThread(new k());
    }

    public void onMediaPaused() {
        Utils.onUiThread(new n());
    }

    public void onMediaResumed() {
        Utils.onUiThread(new a());
    }

    public void onMediaSkipped() {
        Utils.onUiThread(new c());
    }

    public void onMediaStarted(float f10, @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f11) {
        Utils.onUiThread(new i(f10, f11));
    }

    public void onMediaThirdQuartile() {
        Utils.onUiThread(new l());
    }

    public void onMediaVolumeChanged(@FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f10) {
        Utils.onUiThread(new b(f10));
    }

    @Override // io.bidmachine.iab.measurer.AdMeasurer
    public void registerAdContainer(@NonNull ViewGroup viewGroup) {
        Utils.onUiThread(new f(viewGroup));
    }

    @Override // io.bidmachine.iab.measurer.AdMeasurer
    public void registerAdView(@NonNull AdView adview) {
    }

    public void trackShown() {
        if (this.isShownTracked.compareAndSet(false, true)) {
            Utils.onUiThread(new g());
        }
    }

    public void videoError(@NonNull String str) {
        h(ErrorType.VIDEO, str);
    }

    public OMSDKAdMeasurer(boolean z10) {
        this.isTrackShownOutside = z10;
        this.isShownTracked = new AtomicBoolean(false);
    }
}
