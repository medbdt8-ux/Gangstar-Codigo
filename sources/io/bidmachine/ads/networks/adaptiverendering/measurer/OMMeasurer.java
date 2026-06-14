package io.bidmachine.ads.networks.adaptiverendering.measurer;

import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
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
import io.bidmachine.rendering.measurer.Measurer;
import io.bidmachine.rendering.model.Error;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
public abstract class OMMeasurer<AdView extends View> implements Measurer<AdView> {

    @Nullable
    private AdEvents adEvents;

    @Nullable
    private AdSession adSession;

    @Nullable
    protected MediaEvents mediaEvents;

    @NonNull
    private final ea.b tag = new ea.b("OMMeasurer");

    @NonNull
    private final AtomicBoolean isLoadedTracked = new AtomicBoolean(false);

    @NonNull
    private final AtomicBoolean isShownTracked = new AtomicBoolean(false);

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!OMMeasurer.this.g() || OMMeasurer.this.adEvents == null) {
                    return;
                }
                OMMeasurer.this.adEvents.impressionOccurred();
                OMMeasurer.this.h("onAdShown");
            } catch (Throwable th) {
                Logger.w(th);
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                MediaEvents mediaEvents = OMMeasurer.this.mediaEvents;
                if (mediaEvents != null) {
                    mediaEvents.adUserInteraction(InteractionType.CLICK);
                    OMMeasurer.this.h(Df.f34659f);
                }
            } catch (Throwable th) {
                Logger.w(th);
            }
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f55497a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Handler f55498b;

        c(Runnable runnable, Handler handler) {
            this.f55497a = runnable;
            this.f55498b = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                OMMeasurer oMMeasurer = OMMeasurer.this;
                oMMeasurer.mediaEvents = null;
                oMMeasurer.adEvents = null;
                if (OMMeasurer.this.adSession != null) {
                    OMMeasurer.this.adSession.finish();
                }
                OMMeasurer.this.h("destroy");
                Runnable runnable = this.f55497a;
                if (runnable != null) {
                    this.f55498b.postDelayed(runnable, OMMeasurer.this.d());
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
                if (!OMMeasurer.this.g() || OMMeasurer.this.adEvents == null) {
                    return;
                }
                OMMeasurer oMMeasurer = OMMeasurer.this;
                oMMeasurer.i(oMMeasurer.adEvents);
                OMMeasurer.this.h(Df.f34663j);
            } catch (Throwable th) {
                Logger.w(th);
            }
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ErrorType f55501a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f55502b;

        e(ErrorType errorType, String str) {
            this.f55501a = errorType;
            this.f55502b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (OMMeasurer.this.adSession != null) {
                    OMMeasurer.this.adSession.error(this.f55501a, this.f55502b);
                    OMMeasurer.this.h("error");
                }
            } catch (Throwable th) {
                Logger.w(th);
            }
        }
    }

    class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f55504a;

        f(View view) {
            this.f55504a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (OMMeasurer.this.adSession != null) {
                    OMMeasurer.this.adSession.registerAdView(this.f55504a);
                    OMMeasurer.this.h("registerView");
                }
            } catch (Throwable th) {
                Logger.w(th);
            }
        }
    }

    private void l(ErrorType errorType, String str) {
        Utils.onUiThread(new e(errorType, str));
    }

    protected long d() {
        return 0L;
    }

    @Override // io.bidmachine.rendering.measurer.Measurer
    public void destroy(@Nullable Runnable runnable) {
        Utils.onUiThread(new c(runnable, Utils.createHandlerWithMyOrMainLooper()));
    }

    protected boolean g() {
        return this.adSession != null;
    }

    protected void h(String str) {
        Logger.d(this.tag, str);
    }

    protected abstract void i(AdEvents adEvents);

    protected void j(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        try {
            AdSession adSessionCreateAdSession = AdSession.createAdSession(adSessionConfiguration, adSessionContext);
            this.adSession = adSessionCreateAdSession;
            this.adEvents = AdEvents.createAdEvents(adSessionCreateAdSession);
            if (adSessionConfiguration.isNativeMediaEventsOwner()) {
                this.mediaEvents = MediaEvents.createMediaEvents(this.adSession);
            }
            this.adSession.start();
            h("prepareAdSession");
        } catch (Throwable th) {
            Logger.w(th);
        }
    }

    protected void k(View view) {
        Utils.onUiThread(new f(view));
    }

    protected void m() {
        if (this.isLoadedTracked.compareAndSet(false, true)) {
            Utils.onUiThread(new d());
        }
    }

    @Override // io.bidmachine.rendering.measurer.Measurer
    public void onClicked() {
        Utils.onUiThread(new b());
    }

    @Override // io.bidmachine.rendering.measurer.Measurer
    public void onError(@NonNull Error error) {
        trackError(error.getMessage());
    }

    @Override // io.bidmachine.rendering.measurer.Measurer
    public void onShown() {
        if (this.isShownTracked.compareAndSet(false, true)) {
            Utils.onUiThread(new a());
        }
    }

    @Override // io.bidmachine.rendering.measurer.Measurer, io.bidmachine.rendering.measurer.HtmlMeasurer
    public void onViewAddedToContainer(@NonNull AdView adview, @NonNull ViewGroup viewGroup) {
    }

    @Override // io.bidmachine.rendering.measurer.Measurer
    public void onViewCreated(@NonNull AdView adview) {
    }

    @Override // io.bidmachine.rendering.measurer.Measurer, io.bidmachine.rendering.measurer.HtmlMeasurer
    public void onViewReady(@NonNull AdView adview) {
    }

    public void trackError(@NonNull String str) {
        l(ErrorType.GENERIC, str);
    }

    public void trackVideoError(@NonNull String str) {
        l(ErrorType.VIDEO, str);
    }
}
