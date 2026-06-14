package com.gameloft.glads;

import android.content.Context;
import android.webkit.WebView;
import com.iab.omid.library.gameloft.Omid;
import com.iab.omid.library.gameloft.adsession.AdEvents;
import com.iab.omid.library.gameloft.adsession.AdSession;
import com.iab.omid.library.gameloft.adsession.AdSessionConfiguration;
import com.iab.omid.library.gameloft.adsession.AdSessionContext;
import com.iab.omid.library.gameloft.adsession.CreativeType;
import com.iab.omid.library.gameloft.adsession.ImpressionType;
import com.iab.omid.library.gameloft.adsession.Owner;
import com.iab.omid.library.gameloft.adsession.Partner;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public class OmSDK {
    boolean isVideo;
    long parent;
    static AtomicBoolean s_analyticsStarted = new AtomicBoolean(false);
    static Partner partner = null;
    AdSessionContext sessionContext = null;
    AdSessionConfiguration sessionConfig = null;
    AdSession adSession = null;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f20382a;

        a(Context context) {
            this.f20382a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Omid.activate(this.f20382a);
                OmSDK.partner = Partner.createPartner("Gameloft", OmSDK.NativeGetPartnerVersion());
                OmSDK.NativeOnSDKActivated(true);
            } catch (Exception | UnsatisfiedLinkError unused) {
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f20383a;

        b(Object obj) {
            this.f20383a = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            WebView webViewGetWebView = ((AndroidWebView) this.f20383a).GetWebView();
            try {
                OmSDK.this.sessionContext = AdSessionContext.createHtmlAdSessionContext(OmSDK.partner, webViewGetWebView, "", "");
                OmSDK omSDK = OmSDK.this;
                if (omSDK.isVideo) {
                    CreativeType creativeType = CreativeType.DEFINED_BY_JAVASCRIPT;
                    ImpressionType impressionType = ImpressionType.DEFINED_BY_JAVASCRIPT;
                    Owner owner = Owner.JAVASCRIPT;
                    omSDK.sessionConfig = AdSessionConfiguration.createAdSessionConfiguration(creativeType, impressionType, owner, owner, false);
                } else {
                    omSDK.sessionConfig = AdSessionConfiguration.createAdSessionConfiguration(CreativeType.HTML_DISPLAY, ImpressionType.BEGIN_TO_RENDER, Owner.NATIVE, Owner.NONE, false);
                }
            } catch (Exception unused) {
            }
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f20385a;

        c(Object obj) {
            this.f20385a = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            OmSDK.this.HandleStopTracking();
            try {
                WebView webViewGetWebView = ((AndroidWebView) this.f20385a).GetWebView();
                OmSDK omSDK = OmSDK.this;
                omSDK.adSession = AdSession.createAdSession(omSDK.sessionConfig, omSDK.sessionContext);
                OmSDK.this.adSession.registerAdView(webViewGetWebView);
                OmSDK.this.adSession.start();
                AdEvents adEventsCreateAdEvents = AdEvents.createAdEvents(OmSDK.this.adSession);
                adEventsCreateAdEvents.loaded();
                if (OmSDK.this.isVideo) {
                    return;
                }
                adEventsCreateAdEvents.impressionOccurred();
            } catch (Exception unused) {
            }
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            OmSDK.this.HandleStopTracking();
        }
    }

    public OmSDK(long j10) {
        this.parent = j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void HandleStopTracking() {
        AdSession adSession = this.adSession;
        if (adSession != null) {
            adSession.finish();
            this.adSession = null;
        }
    }

    public static native String NativeGetPartnerVersion();

    public static native void NativeOnSDKActivated(boolean z10);

    public static void StartAnalytics() {
        Context contextGetContext;
        if (!s_analyticsStarted.compareAndSet(false, true) || (contextGetContext = Utils.GetContext()) == null) {
            return;
        }
        Utils.RunOnMainThreadAsync(new a(contextGetContext));
    }

    public void Init(boolean z10) {
        this.isVideo = z10;
    }

    public void OnCreateWebView(Object obj) {
        Utils.RunOnMainThread(new b(obj));
    }

    public void OnStartTracking(Object obj) {
        Utils.RunOnMainThread(new c(obj));
    }

    public void StopTracking() {
        Utils.RunOnMainThread(new d());
    }
}
