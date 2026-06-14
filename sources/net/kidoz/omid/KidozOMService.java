package net.kidoz.omid;

import android.webkit.WebView;
import com.iab.omid.library.kidoznet.Omid;
import com.iab.omid.library.kidoznet.adsession.AdSession;
import com.iab.omid.library.kidoznet.adsession.AdSessionConfiguration;
import com.iab.omid.library.kidoznet.adsession.AdSessionContext;
import com.iab.omid.library.kidoznet.adsession.CreativeType;
import com.iab.omid.library.kidoznet.adsession.ImpressionType;
import com.iab.omid.library.kidoznet.adsession.Owner;
import com.iab.omid.library.kidoznet.adsession.Partner;
import com.kpadplayer.general.utils.KPLogger;
import com.kpadplayer.sdk.omid.OMService;
import com.kpadplayer.sdk.omid.OMSessionAdapter;
import com.kpadplayer.sdk.omid.OMSessionAdapterNoopImpl;
import com.kpadplayer.sdk.omid.OMSessionAdapterSafeStateDecorator;

/* JADX INFO: loaded from: classes10.dex */
public class KidozOMService implements OMService {
    public static final String PARTNER_NAME = "kidoznet";
    public static final String TAG = "KidozOMService";
    public static final OMService instance = new KidozOMService();

    private KidozOMService() {
    }

    @Override // com.kpadplayer.sdk.omid.OMService
    public OMSessionAdapter createSession(WebView webView) {
        String str = TAG;
        KPLogger.d(str, "createSession");
        try {
            Omid.activate(webView.getContext().getApplicationContext());
            if (!Omid.isActive()) {
                KPLogger.e(str, "Could not activate Omid SDK, silently ignoring further calls for this omid session");
                return new OMSessionAdapterNoopImpl();
            }
            CreativeType creativeType = CreativeType.DEFINED_BY_JAVASCRIPT;
            ImpressionType impressionType = ImpressionType.DEFINED_BY_JAVASCRIPT;
            Owner owner = Owner.JAVASCRIPT;
            AdSession adSessionCreateAdSession = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(creativeType, impressionType, owner, owner, false), AdSessionContext.createHtmlAdSessionContext(Partner.createPartner("kidoznet", "10.1.2"), webView, null, ""));
            adSessionCreateAdSession.registerAdView(webView);
            return new OMSessionAdapterSafeStateDecorator(new KidozOMSessionAdapter(adSessionCreateAdSession));
        } catch (Throwable th) {
            KPLogger.e(TAG, "OMService.createSession failed");
            th.printStackTrace();
            return new OMSessionAdapterNoopImpl();
        }
    }
}
