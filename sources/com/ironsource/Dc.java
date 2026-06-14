package com.ironsource;

import android.content.Context;
import android.text.TextUtils;
import com.iab.omid.library.ironsrc.Omid;
import com.iab.omid.library.ironsrc.adsession.AdEvents;
import com.iab.omid.library.ironsrc.adsession.AdSession;
import com.iab.omid.library.ironsrc.adsession.AdSessionConfiguration;
import com.iab.omid.library.ironsrc.adsession.AdSessionContext;
import com.iab.omid.library.ironsrc.adsession.CreativeType;
import com.iab.omid.library.ironsrc.adsession.ImpressionType;
import com.iab.omid.library.ironsrc.adsession.Owner;
import com.iab.omid.library.ironsrc.adsession.Partner;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class Dc {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f34618d = "Ironsrc";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f34619e = "7";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f34620f = Omid.getVersion();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f34621g = "omidVersion";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f34622h = "omidPartnerName";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f34623i = "omidPartnerVersion";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f34624j = "omidActiveAdSessions";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f34625k = "Invalid OMID impressionOwner";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f34626l = "Invalid OMID videoEventsOwner";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f34627m = "Missing OMID impressionOwner";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f34628n = "Missing OMID videoEventsOwner";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f34629o = "OMID has not been activated";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f34630p = "Missing OMID creativeType";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f34631q = "Missing adview id in OMID params";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f34632r = "No adview found with the provided adViewId";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f34633s = "OMID Session has already started";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f34634t = "OMID Session has not started";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Partner f34635a = Partner.createPartner(f34618d, f34619e);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f34637c = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<String, AdSession> f34636b = new HashMap<>();

    static class a {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f34638i = "isolateVerificationScripts";

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f34639j = "impressionOwner";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f34640k = "videoEventsOwner";

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f34641l = "customReferenceData";

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f34642m = "creativeType";

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String f34643n = "impressionType";

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final String f34644o = "adViewId";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f34645a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Owner f34646b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Owner f34647c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f34648d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ImpressionType f34649e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public CreativeType f34650f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public String f34651g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Owner f34652h;

        public static a a(JSONObject jSONObject) throws IllegalArgumentException {
            a aVar = new a();
            aVar.f34645a = jSONObject.optBoolean("isolateVerificationScripts", false);
            String strOptString = jSONObject.optString("impressionOwner", "");
            if (TextUtils.isEmpty(strOptString)) {
                throw new IllegalArgumentException(Dc.f34627m);
            }
            try {
                aVar.f34646b = Owner.valueOf(strOptString.toUpperCase(Locale.getDefault()));
                String strOptString2 = jSONObject.optString("videoEventsOwner", "");
                if (TextUtils.isEmpty(strOptString)) {
                    throw new IllegalArgumentException(Dc.f34628n);
                }
                try {
                    aVar.f34647c = Owner.valueOf(strOptString2.toUpperCase(Locale.getDefault()));
                    aVar.f34648d = jSONObject.optString("customReferenceData", "");
                    aVar.f34650f = b(jSONObject);
                    aVar.f34649e = c(jSONObject);
                    aVar.f34651g = e(jSONObject);
                    aVar.f34652h = d(jSONObject);
                    return aVar;
                } catch (IllegalArgumentException e10) {
                    C3633o4.d().a(e10);
                    throw new IllegalArgumentException("Invalid OMID videoEventsOwner " + strOptString2);
                }
            } catch (IllegalArgumentException e11) {
                C3633o4.d().a(e11);
                throw new IllegalArgumentException("Invalid OMID impressionOwner " + strOptString);
            }
        }

        private static CreativeType b(JSONObject jSONObject) throws IllegalArgumentException {
            String strOptString = jSONObject.optString("creativeType", "");
            if (TextUtils.isEmpty(strOptString)) {
                throw new IllegalArgumentException(Dc.f34630p + strOptString);
            }
            for (CreativeType creativeType : CreativeType.values()) {
                if (strOptString.equalsIgnoreCase(creativeType.toString())) {
                    return creativeType;
                }
            }
            throw new IllegalArgumentException(Dc.f34630p + strOptString);
        }

        private static ImpressionType c(JSONObject jSONObject) throws IllegalArgumentException {
            String strOptString = jSONObject.optString("impressionType", "");
            if (TextUtils.isEmpty(strOptString)) {
                throw new IllegalArgumentException(Dc.f34630p + strOptString);
            }
            for (ImpressionType impressionType : ImpressionType.values()) {
                if (strOptString.equalsIgnoreCase(impressionType.toString())) {
                    return impressionType;
                }
            }
            throw new IllegalArgumentException(Dc.f34630p + strOptString);
        }

        private static Owner d(JSONObject jSONObject) throws IllegalArgumentException {
            String strOptString = jSONObject.optString("videoEventsOwner", "");
            Owner owner = Owner.NONE;
            try {
                return Owner.valueOf(strOptString.toUpperCase(Locale.getDefault()));
            } catch (IllegalArgumentException e10) {
                C3633o4.d().a(e10);
                return owner;
            }
        }

        private static String e(JSONObject jSONObject) throws IllegalArgumentException {
            String strOptString = jSONObject.optString("adViewId", "");
            if (!TextUtils.isEmpty(strOptString)) {
                return strOptString;
            }
            throw new IllegalArgumentException(Dc.f34631q + strOptString);
        }
    }

    public void a(Context context) throws IllegalArgumentException {
        if (this.f34637c) {
            return;
        }
        Omid.activate(context);
        this.f34637c = true;
    }

    public void b(JSONObject jSONObject) throws IllegalStateException {
        a(jSONObject);
        String strOptString = jSONObject.optString("adViewId");
        AdSession adSession = this.f34636b.get(strOptString);
        if (adSession == null) {
            throw new IllegalStateException(f34634t);
        }
        adSession.finish();
        this.f34636b.remove(strOptString);
    }

    public void c(JSONObject jSONObject) throws IllegalStateException, IllegalArgumentException {
        a(jSONObject);
        AdSession adSession = this.f34636b.get(jSONObject.optString("adViewId"));
        if (adSession == null) {
            throw new IllegalStateException(f34634t);
        }
        AdEvents adEventsCreateAdEvents = AdEvents.createAdEvents(adSession);
        if (jSONObject.optBoolean("signalLoaded")) {
            adEventsCreateAdEvents.loaded();
        }
        adEventsCreateAdEvents.impressionOccurred();
    }

    public void d(JSONObject jSONObject) throws IllegalStateException, IllegalArgumentException {
        a(a.a(jSONObject));
    }

    public Yd a() {
        Yd yd = new Yd();
        yd.b(f34621g, SDKUtils.encodeString(f34620f));
        yd.b(f34622h, SDKUtils.encodeString(f34618d));
        yd.b(f34623i, SDKUtils.encodeString(f34619e));
        yd.b(f34624j, SDKUtils.encodeString(Arrays.toString(this.f34636b.keySet().toArray())));
        return yd;
    }

    public void a(a aVar) throws IllegalStateException, IllegalArgumentException {
        if (this.f34637c) {
            if (!TextUtils.isEmpty(aVar.f34651g)) {
                String str = aVar.f34651g;
                if (!this.f34636b.containsKey(str)) {
                    H8 h8A = C3620n8.a().a(str);
                    if (h8A != null) {
                        AdSession adSessionA = a(aVar, h8A);
                        adSessionA.start();
                        this.f34636b.put(str, adSessionA);
                        return;
                    }
                    throw new IllegalStateException(f34632r);
                }
                throw new IllegalStateException(f34633s);
            }
            throw new IllegalStateException(f34631q);
        }
        throw new IllegalStateException(f34629o);
    }

    private AdSession a(a aVar, H8 h82) throws IllegalArgumentException {
        AdSession adSessionCreateAdSession = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(aVar.f34650f, aVar.f34649e, aVar.f34646b, aVar.f34647c, aVar.f34645a), AdSessionContext.createHtmlAdSessionContext(this.f34635a, h82.getPresentingView(), null, aVar.f34648d));
        adSessionCreateAdSession.registerAdView(h82.getPresentingView());
        return adSessionCreateAdSession;
    }

    private void a(JSONObject jSONObject) throws IllegalStateException {
        if (!this.f34637c) {
            throw new IllegalStateException(f34629o);
        }
        if (jSONObject == null) {
            throw new IllegalStateException(f34634t);
        }
    }
}
