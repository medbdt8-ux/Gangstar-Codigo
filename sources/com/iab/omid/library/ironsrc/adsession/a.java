package com.iab.omid.library.ironsrc.adsession;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.ironsrc.internal.c;
import com.iab.omid.library.ironsrc.internal.e;
import com.iab.omid.library.ironsrc.internal.f;
import com.iab.omid.library.ironsrc.internal.i;
import com.iab.omid.library.ironsrc.publisher.AdSessionStatePublisher;
import com.iab.omid.library.ironsrc.publisher.b;
import com.iab.omid.library.ironsrc.utils.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class a extends AdSession {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AdSessionContext f33172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AdSessionConfiguration f33173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f33174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.iab.omid.library.ironsrc.weakreference.a f33175d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AdSessionStatePublisher f33176e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f33177f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f33178g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f33179h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f33180i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f33181j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PossibleObstructionListener f33182k;

    a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        this(adSessionConfiguration, adSessionContext, UUID.randomUUID().toString());
    }

    private void a() {
        if (this.f33180i) {
            throw new IllegalStateException("Impression event can only be sent once");
        }
    }

    private void b() {
        if (this.f33181j) {
            throw new IllegalStateException("Loaded event can only be sent once");
        }
    }

    @Override // com.iab.omid.library.ironsrc.adsession.AdSession
    public void addFriendlyObstruction(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, @Nullable String str) {
        if (this.f33178g) {
            return;
        }
        this.f33174c.a(view, friendlyObstructionPurpose, str);
    }

    public View c() {
        return this.f33175d.get();
    }

    public List<e> d() {
        return this.f33174c.a();
    }

    public boolean e() {
        return this.f33182k != null;
    }

    @Override // com.iab.omid.library.ironsrc.adsession.AdSession
    public void error(ErrorType errorType, String str) {
        if (this.f33178g) {
            throw new IllegalStateException("AdSession is finished");
        }
        g.a(errorType, "Error type is null");
        g.a(str, "Message is null");
        getAdSessionStatePublisher().a(errorType, str);
    }

    public boolean f() {
        return this.f33177f && !this.f33178g;
    }

    @Override // com.iab.omid.library.ironsrc.adsession.AdSession
    public void finish() {
        if (this.f33178g) {
            return;
        }
        this.f33175d.clear();
        removeAllFriendlyObstructions();
        this.f33178g = true;
        getAdSessionStatePublisher().f();
        c.c().b(this);
        getAdSessionStatePublisher().b();
        this.f33176e = null;
        this.f33182k = null;
    }

    public boolean g() {
        return this.f33178g;
    }

    @Override // com.iab.omid.library.ironsrc.adsession.AdSession
    public String getAdSessionId() {
        return this.f33179h;
    }

    @Override // com.iab.omid.library.ironsrc.adsession.AdSession
    public AdSessionStatePublisher getAdSessionStatePublisher() {
        return this.f33176e;
    }

    public boolean h() {
        return this.f33173b.isNativeImpressionOwner();
    }

    public boolean i() {
        return this.f33173b.isNativeMediaEventsOwner();
    }

    public boolean j() {
        return this.f33177f;
    }

    void k() {
        a();
        getAdSessionStatePublisher().g();
        this.f33180i = true;
    }

    void l() {
        b();
        getAdSessionStatePublisher().h();
        this.f33181j = true;
    }

    @Override // com.iab.omid.library.ironsrc.adsession.AdSession
    public void registerAdView(@Nullable View view) {
        if (this.f33178g || c() == view) {
            return;
        }
        b(view);
        getAdSessionStatePublisher().a();
        a(view);
    }

    @Override // com.iab.omid.library.ironsrc.adsession.AdSession
    public void removeAllFriendlyObstructions() {
        if (this.f33178g) {
            return;
        }
        this.f33174c.b();
    }

    @Override // com.iab.omid.library.ironsrc.adsession.AdSession
    public void removeFriendlyObstruction(View view) {
        if (this.f33178g) {
            return;
        }
        this.f33174c.c(view);
    }

    @Override // com.iab.omid.library.ironsrc.adsession.AdSession
    public void setPossibleObstructionListener(PossibleObstructionListener possibleObstructionListener) {
        this.f33182k = possibleObstructionListener;
    }

    @Override // com.iab.omid.library.ironsrc.adsession.AdSession
    public void start() {
        if (this.f33177f || this.f33176e == null) {
            return;
        }
        this.f33177f = true;
        c.c().c(this);
        this.f33176e.a(i.c().b());
        this.f33176e.a(com.iab.omid.library.ironsrc.internal.a.a().b());
        this.f33176e.a(this, this.f33172a);
    }

    a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext, String str) {
        this.f33174c = new f();
        this.f33177f = false;
        this.f33178g = false;
        this.f33173b = adSessionConfiguration;
        this.f33172a = adSessionContext;
        this.f33179h = str;
        b(null);
        this.f33176e = (adSessionContext.getAdSessionContextType() == AdSessionContextType.HTML || adSessionContext.getAdSessionContextType() == AdSessionContextType.JAVASCRIPT) ? new com.iab.omid.library.ironsrc.publisher.a(str, adSessionContext.getWebView()) : new b(str, adSessionContext.getInjectedResourcesMap(), adSessionContext.getOmidJsScriptContent());
        this.f33176e.i();
        c.c().a(this);
        this.f33176e.a(adSessionConfiguration);
    }

    private void a(@Nullable View view) {
        Collection<a> collectionB = c.c().b();
        if (collectionB == null || collectionB.isEmpty()) {
            return;
        }
        for (a aVar : collectionB) {
            if (aVar != this && aVar.c() == view) {
                aVar.f33175d.clear();
            }
        }
    }

    private void b(@Nullable View view) {
        this.f33175d = new com.iab.omid.library.ironsrc.weakreference.a(view);
    }

    public void a(List<com.iab.omid.library.ironsrc.weakreference.a> list) {
        if (e()) {
            ArrayList arrayList = new ArrayList();
            Iterator<com.iab.omid.library.ironsrc.weakreference.a> it = list.iterator();
            while (it.hasNext()) {
                View view = it.next().get();
                if (view != null) {
                    arrayList.add(view);
                }
            }
            this.f33182k.onPossibleObstructionsDetected(this.f33179h, arrayList);
        }
    }

    void a(@NonNull JSONObject jSONObject) {
        b();
        getAdSessionStatePublisher().a(jSONObject);
        this.f33181j = true;
    }
}
