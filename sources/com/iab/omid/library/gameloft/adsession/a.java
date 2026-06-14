package com.iab.omid.library.gameloft.adsession;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.gameloft.internal.c;
import com.iab.omid.library.gameloft.internal.e;
import com.iab.omid.library.gameloft.internal.f;
import com.iab.omid.library.gameloft.internal.i;
import com.iab.omid.library.gameloft.publisher.AdSessionStatePublisher;
import com.iab.omid.library.gameloft.publisher.b;
import com.iab.omid.library.gameloft.utils.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class a extends AdSession {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AdSessionContext f33043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AdSessionConfiguration f33044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f33045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.iab.omid.library.gameloft.weakreference.a f33046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AdSessionStatePublisher f33047e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f33048f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f33049g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f33050h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f33051i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f33052j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PossibleObstructionListener f33053k;

    a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        this(adSessionConfiguration, adSessionContext, UUID.randomUUID().toString());
    }

    private void a() {
        if (this.f33051i) {
            throw new IllegalStateException("Impression event can only be sent once");
        }
    }

    private void b() {
        if (this.f33052j) {
            throw new IllegalStateException("Loaded event can only be sent once");
        }
    }

    @Override // com.iab.omid.library.gameloft.adsession.AdSession
    public void addFriendlyObstruction(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, @Nullable String str) {
        if (this.f33049g) {
            return;
        }
        this.f33045c.a(view, friendlyObstructionPurpose, str);
    }

    public View c() {
        return this.f33046d.get();
    }

    public List<e> d() {
        return this.f33045c.a();
    }

    public boolean e() {
        return this.f33053k != null;
    }

    @Override // com.iab.omid.library.gameloft.adsession.AdSession
    public void error(ErrorType errorType, String str) {
        if (this.f33049g) {
            throw new IllegalStateException("AdSession is finished");
        }
        g.a(errorType, "Error type is null");
        g.a(str, "Message is null");
        getAdSessionStatePublisher().a(errorType, str);
    }

    public boolean f() {
        return this.f33048f && !this.f33049g;
    }

    @Override // com.iab.omid.library.gameloft.adsession.AdSession
    public void finish() {
        if (this.f33049g) {
            return;
        }
        this.f33046d.clear();
        removeAllFriendlyObstructions();
        this.f33049g = true;
        getAdSessionStatePublisher().f();
        c.c().b(this);
        getAdSessionStatePublisher().b();
        this.f33047e = null;
        this.f33053k = null;
    }

    public boolean g() {
        return this.f33049g;
    }

    @Override // com.iab.omid.library.gameloft.adsession.AdSession
    public String getAdSessionId() {
        return this.f33050h;
    }

    @Override // com.iab.omid.library.gameloft.adsession.AdSession
    public AdSessionStatePublisher getAdSessionStatePublisher() {
        return this.f33047e;
    }

    public boolean h() {
        return this.f33044b.isNativeImpressionOwner();
    }

    public boolean i() {
        return this.f33044b.isNativeMediaEventsOwner();
    }

    public boolean j() {
        return this.f33048f;
    }

    void k() {
        a();
        getAdSessionStatePublisher().g();
        this.f33051i = true;
    }

    void l() {
        b();
        getAdSessionStatePublisher().h();
        this.f33052j = true;
    }

    @Override // com.iab.omid.library.gameloft.adsession.AdSession
    public void registerAdView(View view) {
        if (this.f33049g) {
            return;
        }
        g.a(view, "AdView is null");
        if (c() == view) {
            return;
        }
        b(view);
        getAdSessionStatePublisher().a();
        a(view);
    }

    @Override // com.iab.omid.library.gameloft.adsession.AdSession
    public void removeAllFriendlyObstructions() {
        if (this.f33049g) {
            return;
        }
        this.f33045c.b();
    }

    @Override // com.iab.omid.library.gameloft.adsession.AdSession
    public void removeFriendlyObstruction(View view) {
        if (this.f33049g) {
            return;
        }
        this.f33045c.c(view);
    }

    @Override // com.iab.omid.library.gameloft.adsession.AdSession
    public void setPossibleObstructionListener(PossibleObstructionListener possibleObstructionListener) {
        this.f33053k = possibleObstructionListener;
    }

    @Override // com.iab.omid.library.gameloft.adsession.AdSession
    public void start() {
        if (this.f33048f) {
            return;
        }
        this.f33048f = true;
        c.c().c(this);
        this.f33047e.a(i.c().b());
        this.f33047e.a(com.iab.omid.library.gameloft.internal.a.a().b());
        this.f33047e.a(this, this.f33043a);
    }

    a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext, String str) {
        this.f33045c = new f();
        this.f33048f = false;
        this.f33049g = false;
        this.f33044b = adSessionConfiguration;
        this.f33043a = adSessionContext;
        this.f33050h = str;
        b(null);
        this.f33047e = (adSessionContext.getAdSessionContextType() == AdSessionContextType.HTML || adSessionContext.getAdSessionContextType() == AdSessionContextType.JAVASCRIPT) ? new com.iab.omid.library.gameloft.publisher.a(str, adSessionContext.getWebView()) : new b(str, adSessionContext.getInjectedResourcesMap(), adSessionContext.getOmidJsScriptContent());
        this.f33047e.i();
        c.c().a(this);
        this.f33047e.a(adSessionConfiguration);
    }

    private void a(View view) {
        Collection<a> collectionB = c.c().b();
        if (collectionB == null || collectionB.isEmpty()) {
            return;
        }
        for (a aVar : collectionB) {
            if (aVar != this && aVar.c() == view) {
                aVar.f33046d.clear();
            }
        }
    }

    private void b(View view) {
        this.f33046d = new com.iab.omid.library.gameloft.weakreference.a(view);
    }

    public void a(List<com.iab.omid.library.gameloft.weakreference.a> list) {
        if (e()) {
            ArrayList arrayList = new ArrayList();
            Iterator<com.iab.omid.library.gameloft.weakreference.a> it = list.iterator();
            while (it.hasNext()) {
                View view = it.next().get();
                if (view != null) {
                    arrayList.add(view);
                }
            }
            this.f33053k.onPossibleObstructionsDetected(this.f33050h, arrayList);
        }
    }

    void a(@NonNull JSONObject jSONObject) {
        b();
        getAdSessionStatePublisher().a(jSONObject);
        this.f33052j = true;
    }
}
