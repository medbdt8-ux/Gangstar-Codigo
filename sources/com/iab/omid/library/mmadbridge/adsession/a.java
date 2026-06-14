package com.iab.omid.library.mmadbridge.adsession;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.mmadbridge.internal.c;
import com.iab.omid.library.mmadbridge.internal.e;
import com.iab.omid.library.mmadbridge.internal.f;
import com.iab.omid.library.mmadbridge.internal.i;
import com.iab.omid.library.mmadbridge.publisher.AdSessionStatePublisher;
import com.iab.omid.library.mmadbridge.publisher.b;
import com.iab.omid.library.mmadbridge.utils.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class a extends AdSession {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AdSessionContext f33573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AdSessionConfiguration f33574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f33575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.iab.omid.library.mmadbridge.weakreference.a f33576d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AdSessionStatePublisher f33577e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f33578f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f33579g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f33580h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f33581i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f33582j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PossibleObstructionListener f33583k;

    a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        this(adSessionConfiguration, adSessionContext, UUID.randomUUID().toString());
    }

    private void a() {
        if (this.f33581i) {
            throw new IllegalStateException("Impression event can only be sent once");
        }
    }

    private void b() {
        if (this.f33582j) {
            throw new IllegalStateException("Loaded event can only be sent once");
        }
    }

    @Override // com.iab.omid.library.mmadbridge.adsession.AdSession
    public void addFriendlyObstruction(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, @Nullable String str) {
        if (this.f33579g) {
            return;
        }
        this.f33575c.a(view, friendlyObstructionPurpose, str);
    }

    public View c() {
        return this.f33576d.get();
    }

    public List<e> d() {
        return this.f33575c.a();
    }

    public boolean e() {
        return this.f33583k != null;
    }

    @Override // com.iab.omid.library.mmadbridge.adsession.AdSession
    public void error(ErrorType errorType, String str) {
        if (this.f33579g) {
            throw new IllegalStateException("AdSession is finished");
        }
        g.a(errorType, "Error type is null");
        g.a(str, "Message is null");
        getAdSessionStatePublisher().a(errorType, str);
    }

    public boolean f() {
        return this.f33578f && !this.f33579g;
    }

    @Override // com.iab.omid.library.mmadbridge.adsession.AdSession
    public void finish() {
        if (this.f33579g) {
            return;
        }
        this.f33576d.clear();
        removeAllFriendlyObstructions();
        this.f33579g = true;
        getAdSessionStatePublisher().f();
        c.c().b(this);
        getAdSessionStatePublisher().b();
        this.f33577e = null;
        this.f33583k = null;
    }

    public boolean g() {
        return this.f33579g;
    }

    @Override // com.iab.omid.library.mmadbridge.adsession.AdSession
    public String getAdSessionId() {
        return this.f33580h;
    }

    @Override // com.iab.omid.library.mmadbridge.adsession.AdSession
    public AdSessionStatePublisher getAdSessionStatePublisher() {
        return this.f33577e;
    }

    public boolean h() {
        return this.f33574b.isNativeImpressionOwner();
    }

    public boolean i() {
        return this.f33574b.isNativeMediaEventsOwner();
    }

    public boolean j() {
        return this.f33578f;
    }

    void k() {
        a();
        getAdSessionStatePublisher().g();
        this.f33581i = true;
    }

    void l() {
        b();
        getAdSessionStatePublisher().h();
        this.f33582j = true;
    }

    @Override // com.iab.omid.library.mmadbridge.adsession.AdSession
    public void registerAdView(View view) {
        if (this.f33579g) {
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

    @Override // com.iab.omid.library.mmadbridge.adsession.AdSession
    public void removeAllFriendlyObstructions() {
        if (this.f33579g) {
            return;
        }
        this.f33575c.b();
    }

    @Override // com.iab.omid.library.mmadbridge.adsession.AdSession
    public void removeFriendlyObstruction(View view) {
        if (this.f33579g) {
            return;
        }
        this.f33575c.c(view);
    }

    @Override // com.iab.omid.library.mmadbridge.adsession.AdSession
    public void setPossibleObstructionListener(PossibleObstructionListener possibleObstructionListener) {
        this.f33583k = possibleObstructionListener;
    }

    @Override // com.iab.omid.library.mmadbridge.adsession.AdSession
    public void start() {
        if (this.f33578f) {
            return;
        }
        this.f33578f = true;
        c.c().c(this);
        this.f33577e.a(i.c().b());
        this.f33577e.a(com.iab.omid.library.mmadbridge.internal.a.a().b());
        this.f33577e.a(this, this.f33573a);
    }

    a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext, String str) {
        this.f33575c = new f();
        this.f33578f = false;
        this.f33579g = false;
        this.f33574b = adSessionConfiguration;
        this.f33573a = adSessionContext;
        this.f33580h = str;
        b(null);
        this.f33577e = (adSessionContext.getAdSessionContextType() == AdSessionContextType.HTML || adSessionContext.getAdSessionContextType() == AdSessionContextType.JAVASCRIPT) ? new com.iab.omid.library.mmadbridge.publisher.a(str, adSessionContext.getWebView()) : new b(str, adSessionContext.getInjectedResourcesMap(), adSessionContext.getOmidJsScriptContent());
        this.f33577e.i();
        c.c().a(this);
        this.f33577e.a(adSessionConfiguration);
    }

    private void a(View view) {
        Collection<a> collectionB = c.c().b();
        if (collectionB == null || collectionB.isEmpty()) {
            return;
        }
        for (a aVar : collectionB) {
            if (aVar != this && aVar.c() == view) {
                aVar.f33576d.clear();
            }
        }
    }

    private void b(View view) {
        this.f33576d = new com.iab.omid.library.mmadbridge.weakreference.a(view);
    }

    public void a(List<com.iab.omid.library.mmadbridge.weakreference.a> list) {
        if (e()) {
            ArrayList arrayList = new ArrayList();
            Iterator<com.iab.omid.library.mmadbridge.weakreference.a> it = list.iterator();
            while (it.hasNext()) {
                View view = it.next().get();
                if (view != null) {
                    arrayList.add(view);
                }
            }
            this.f33583k.onPossibleObstructionsDetected(this.f33580h, arrayList);
        }
    }

    void a(@NonNull JSONObject jSONObject) {
        b();
        getAdSessionStatePublisher().a(jSONObject);
        this.f33582j = true;
    }
}
