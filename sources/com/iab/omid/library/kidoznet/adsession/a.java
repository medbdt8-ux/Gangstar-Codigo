package com.iab.omid.library.kidoznet.adsession;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.kidoznet.internal.c;
import com.iab.omid.library.kidoznet.internal.e;
import com.iab.omid.library.kidoznet.internal.f;
import com.iab.omid.library.kidoznet.internal.i;
import com.iab.omid.library.kidoznet.publisher.AdSessionStatePublisher;
import com.iab.omid.library.kidoznet.publisher.b;
import com.iab.omid.library.kidoznet.utils.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class a extends AdSession {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AdSessionContext f33444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AdSessionConfiguration f33445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f33446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.iab.omid.library.kidoznet.weakreference.a f33447d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AdSessionStatePublisher f33448e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f33449f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f33450g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f33451h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f33452i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f33453j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PossibleObstructionListener f33454k;

    a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        this(adSessionConfiguration, adSessionContext, UUID.randomUUID().toString());
    }

    private void a() {
        if (this.f33452i) {
            throw new IllegalStateException("Impression event can only be sent once");
        }
    }

    private void b() {
        if (this.f33453j) {
            throw new IllegalStateException("Loaded event can only be sent once");
        }
    }

    @Override // com.iab.omid.library.kidoznet.adsession.AdSession
    public void addFriendlyObstruction(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, @Nullable String str) {
        if (this.f33450g) {
            return;
        }
        this.f33446c.a(view, friendlyObstructionPurpose, str);
    }

    public View c() {
        return this.f33447d.get();
    }

    public List<e> d() {
        return this.f33446c.a();
    }

    public boolean e() {
        return this.f33454k != null;
    }

    @Override // com.iab.omid.library.kidoznet.adsession.AdSession
    public void error(ErrorType errorType, String str) {
        if (this.f33450g) {
            throw new IllegalStateException("AdSession is finished");
        }
        g.a(errorType, "Error type is null");
        g.a(str, "Message is null");
        getAdSessionStatePublisher().a(errorType, str);
    }

    public boolean f() {
        return this.f33449f && !this.f33450g;
    }

    @Override // com.iab.omid.library.kidoznet.adsession.AdSession
    public void finish() {
        if (this.f33450g) {
            return;
        }
        this.f33447d.clear();
        removeAllFriendlyObstructions();
        this.f33450g = true;
        getAdSessionStatePublisher().f();
        c.c().b(this);
        getAdSessionStatePublisher().b();
        this.f33448e = null;
        this.f33454k = null;
    }

    public boolean g() {
        return this.f33450g;
    }

    @Override // com.iab.omid.library.kidoznet.adsession.AdSession
    public String getAdSessionId() {
        return this.f33451h;
    }

    @Override // com.iab.omid.library.kidoznet.adsession.AdSession
    public AdSessionStatePublisher getAdSessionStatePublisher() {
        return this.f33448e;
    }

    public boolean h() {
        return this.f33445b.isNativeImpressionOwner();
    }

    public boolean i() {
        return this.f33445b.isNativeMediaEventsOwner();
    }

    public boolean j() {
        return this.f33449f;
    }

    void k() {
        a();
        getAdSessionStatePublisher().g();
        this.f33452i = true;
    }

    void l() {
        b();
        getAdSessionStatePublisher().h();
        this.f33453j = true;
    }

    @Override // com.iab.omid.library.kidoznet.adsession.AdSession
    public void registerAdView(View view) {
        if (this.f33450g) {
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

    @Override // com.iab.omid.library.kidoznet.adsession.AdSession
    public void removeAllFriendlyObstructions() {
        if (this.f33450g) {
            return;
        }
        this.f33446c.b();
    }

    @Override // com.iab.omid.library.kidoznet.adsession.AdSession
    public void removeFriendlyObstruction(View view) {
        if (this.f33450g) {
            return;
        }
        this.f33446c.c(view);
    }

    @Override // com.iab.omid.library.kidoznet.adsession.AdSession
    public void setPossibleObstructionListener(PossibleObstructionListener possibleObstructionListener) {
        this.f33454k = possibleObstructionListener;
    }

    @Override // com.iab.omid.library.kidoznet.adsession.AdSession
    public void start() {
        if (this.f33449f) {
            return;
        }
        this.f33449f = true;
        c.c().c(this);
        this.f33448e.a(i.c().b());
        this.f33448e.a(com.iab.omid.library.kidoznet.internal.a.a().b());
        this.f33448e.a(this, this.f33444a);
    }

    a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext, String str) {
        this.f33446c = new f();
        this.f33449f = false;
        this.f33450g = false;
        this.f33445b = adSessionConfiguration;
        this.f33444a = adSessionContext;
        this.f33451h = str;
        b(null);
        this.f33448e = (adSessionContext.getAdSessionContextType() == AdSessionContextType.HTML || adSessionContext.getAdSessionContextType() == AdSessionContextType.JAVASCRIPT) ? new com.iab.omid.library.kidoznet.publisher.a(str, adSessionContext.getWebView()) : new b(str, adSessionContext.getInjectedResourcesMap(), adSessionContext.getOmidJsScriptContent());
        this.f33448e.i();
        c.c().a(this);
        this.f33448e.a(adSessionConfiguration);
    }

    private void a(View view) {
        Collection<a> collectionB = c.c().b();
        if (collectionB == null || collectionB.isEmpty()) {
            return;
        }
        for (a aVar : collectionB) {
            if (aVar != this && aVar.c() == view) {
                aVar.f33447d.clear();
            }
        }
    }

    private void b(View view) {
        this.f33447d = new com.iab.omid.library.kidoznet.weakreference.a(view);
    }

    public void a(List<com.iab.omid.library.kidoznet.weakreference.a> list) {
        if (e()) {
            ArrayList arrayList = new ArrayList();
            Iterator<com.iab.omid.library.kidoznet.weakreference.a> it = list.iterator();
            while (it.hasNext()) {
                View view = it.next().get();
                if (view != null) {
                    arrayList.add(view);
                }
            }
            this.f33454k.onPossibleObstructionsDetected(this.f33451h, arrayList);
        }
    }

    void a(@NonNull JSONObject jSONObject) {
        b();
        getAdSessionStatePublisher().a(jSONObject);
        this.f33453j = true;
    }
}
