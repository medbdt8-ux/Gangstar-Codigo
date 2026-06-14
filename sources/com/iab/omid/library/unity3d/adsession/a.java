package com.iab.omid.library.unity3d.adsession;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.unity3d.internal.c;
import com.iab.omid.library.unity3d.internal.e;
import com.iab.omid.library.unity3d.internal.h;
import com.iab.omid.library.unity3d.publisher.AdSessionStatePublisher;
import com.iab.omid.library.unity3d.publisher.b;
import com.iab.omid.library.unity3d.utils.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class a extends AdSession {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Pattern f33843l = Pattern.compile("^[a-zA-Z0-9 ]+$");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AdSessionContext f33844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AdSessionConfiguration f33845b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.iab.omid.library.unity3d.weakreference.a f33847d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AdSessionStatePublisher f33848e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f33851h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f33852i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f33853j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PossibleObstructionListener f33854k;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<e> f33846c = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f33849f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f33850g = false;

    a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        this.f33845b = adSessionConfiguration;
        this.f33844a = adSessionContext;
        String string = UUID.randomUUID().toString();
        this.f33851h = string;
        d(null);
        this.f33848e = (adSessionContext.getAdSessionContextType() == AdSessionContextType.HTML || adSessionContext.getAdSessionContextType() == AdSessionContextType.JAVASCRIPT) ? new com.iab.omid.library.unity3d.publisher.a(string, adSessionContext.getWebView()) : new b(string, adSessionContext.getInjectedResourcesMap(), adSessionContext.getOmidJsScriptContent());
        this.f33848e.i();
        c.c().a(this);
        this.f33848e.a(adSessionConfiguration);
    }

    private void a() {
        if (this.f33852i) {
            throw new IllegalStateException("Impression event can only be sent once");
        }
    }

    private e b(View view) {
        for (e eVar : this.f33846c) {
            if (eVar.c().get() == view) {
                return eVar;
            }
        }
        return null;
    }

    @Override // com.iab.omid.library.unity3d.adsession.AdSession
    public void addFriendlyObstruction(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, @Nullable String str) {
        if (this.f33850g) {
            return;
        }
        a(view);
        a(str);
        if (b(view) == null) {
            this.f33846c.add(new e(view, friendlyObstructionPurpose, str));
        }
    }

    public View c() {
        return this.f33847d.get();
    }

    public List<e> d() {
        return this.f33846c;
    }

    public boolean e() {
        return this.f33854k != null;
    }

    @Override // com.iab.omid.library.unity3d.adsession.AdSession
    public void error(ErrorType errorType, String str) {
        if (this.f33850g) {
            throw new IllegalStateException("AdSession is finished");
        }
        g.a(errorType, "Error type is null");
        g.a(str, "Message is null");
        getAdSessionStatePublisher().a(errorType, str);
    }

    public boolean f() {
        return this.f33849f && !this.f33850g;
    }

    @Override // com.iab.omid.library.unity3d.adsession.AdSession
    public void finish() {
        if (this.f33850g) {
            return;
        }
        this.f33847d.clear();
        removeAllFriendlyObstructions();
        this.f33850g = true;
        getAdSessionStatePublisher().f();
        c.c().b(this);
        getAdSessionStatePublisher().b();
        this.f33848e = null;
        this.f33854k = null;
    }

    public boolean g() {
        return this.f33850g;
    }

    @Override // com.iab.omid.library.unity3d.adsession.AdSession
    public String getAdSessionId() {
        return this.f33851h;
    }

    @Override // com.iab.omid.library.unity3d.adsession.AdSession
    public AdSessionStatePublisher getAdSessionStatePublisher() {
        return this.f33848e;
    }

    public boolean h() {
        return this.f33845b.isNativeImpressionOwner();
    }

    public boolean i() {
        return this.f33845b.isNativeMediaEventsOwner();
    }

    public boolean j() {
        return this.f33849f;
    }

    void k() {
        a();
        getAdSessionStatePublisher().g();
        this.f33852i = true;
    }

    void l() {
        b();
        getAdSessionStatePublisher().h();
        this.f33853j = true;
    }

    @Override // com.iab.omid.library.unity3d.adsession.AdSession
    public void registerAdView(View view) {
        if (this.f33850g) {
            return;
        }
        g.a(view, "AdView is null");
        if (c() == view) {
            return;
        }
        d(view);
        getAdSessionStatePublisher().a();
        c(view);
    }

    @Override // com.iab.omid.library.unity3d.adsession.AdSession
    public void removeAllFriendlyObstructions() {
        if (this.f33850g) {
            return;
        }
        this.f33846c.clear();
    }

    @Override // com.iab.omid.library.unity3d.adsession.AdSession
    public void removeFriendlyObstruction(View view) {
        if (this.f33850g) {
            return;
        }
        a(view);
        e eVarB = b(view);
        if (eVarB != null) {
            this.f33846c.remove(eVarB);
        }
    }

    @Override // com.iab.omid.library.unity3d.adsession.AdSession
    public void setPossibleObstructionListener(PossibleObstructionListener possibleObstructionListener) {
        this.f33854k = possibleObstructionListener;
    }

    @Override // com.iab.omid.library.unity3d.adsession.AdSession
    public void start() {
        if (this.f33849f) {
            return;
        }
        this.f33849f = true;
        c.c().c(this);
        this.f33848e.a(h.c().b());
        this.f33848e.a(com.iab.omid.library.unity3d.internal.a.a().b());
        this.f33848e.a(this, this.f33844a);
    }

    private static void a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("FriendlyObstruction is null");
        }
    }

    private void b() {
        if (this.f33853j) {
            throw new IllegalStateException("Loaded event can only be sent once");
        }
    }

    private void c(View view) {
        Collection<a> collectionB = c.c().b();
        if (collectionB == null || collectionB.isEmpty()) {
            return;
        }
        for (a aVar : collectionB) {
            if (aVar != this && aVar.c() == view) {
                aVar.f33847d.clear();
            }
        }
    }

    private void d(View view) {
        this.f33847d = new com.iab.omid.library.unity3d.weakreference.a(view);
    }

    private void a(String str) {
        if (str != null) {
            if (str.length() > 50) {
                throw new IllegalArgumentException("FriendlyObstruction has detailed reason over 50 characters in length");
            }
            if (!f33843l.matcher(str).matches()) {
                throw new IllegalArgumentException("FriendlyObstruction has detailed reason that contains characters not in [a-z][A-Z][0-9] or space");
            }
        }
    }

    public void a(List<com.iab.omid.library.unity3d.weakreference.a> list) {
        if (e()) {
            ArrayList arrayList = new ArrayList();
            Iterator<com.iab.omid.library.unity3d.weakreference.a> it = list.iterator();
            while (it.hasNext()) {
                View view = it.next().get();
                if (view != null) {
                    arrayList.add(view);
                }
            }
            this.f33854k.onPossibleObstructionsDetected(this.f33851h, arrayList);
        }
    }

    void a(@NonNull JSONObject jSONObject) {
        b();
        getAdSessionStatePublisher().a(jSONObject);
        this.f33853j = true;
    }
}
