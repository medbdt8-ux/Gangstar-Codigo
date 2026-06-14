package com.iab.omid.library.applovin.adsession;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.applovin.internal.c;
import com.iab.omid.library.applovin.internal.e;
import com.iab.omid.library.applovin.internal.f;
import com.iab.omid.library.applovin.internal.i;
import com.iab.omid.library.applovin.publisher.AdSessionStatePublisher;
import com.iab.omid.library.applovin.publisher.b;
import com.iab.omid.library.applovin.utils.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class a extends AdSession {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AdSessionContext f32372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AdSessionConfiguration f32373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f32374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.iab.omid.library.applovin.weakreference.a f32375d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AdSessionStatePublisher f32376e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f32377f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f32378g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f32379h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f32380i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f32381j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PossibleObstructionListener f32382k;

    a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        this(adSessionConfiguration, adSessionContext, UUID.randomUUID().toString());
    }

    private void a() {
        if (this.f32380i) {
            throw new IllegalStateException("Impression event can only be sent once");
        }
    }

    private void b() {
        if (this.f32381j) {
            throw new IllegalStateException("Loaded event can only be sent once");
        }
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void addFriendlyObstruction(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, @Nullable String str) {
        if (this.f32378g) {
            return;
        }
        this.f32374c.a(view, friendlyObstructionPurpose, str);
    }

    public String c() {
        return this.f32379h;
    }

    public AdSessionStatePublisher d() {
        return this.f32376e;
    }

    public View e() {
        return this.f32375d.get();
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void error(ErrorType errorType, String str) {
        if (this.f32378g) {
            throw new IllegalStateException("AdSession is finished");
        }
        g.a(errorType, "Error type is null");
        g.a(str, "Message is null");
        d().a(errorType, str);
    }

    public List<e> f() {
        return this.f32374c.a();
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void finish() {
        if (this.f32378g) {
            return;
        }
        this.f32375d.clear();
        removeAllFriendlyObstructions();
        this.f32378g = true;
        d().f();
        c.c().b(this);
        d().b();
        this.f32376e = null;
        this.f32382k = null;
    }

    public boolean g() {
        return this.f32382k != null;
    }

    public boolean h() {
        return this.f32377f && !this.f32378g;
    }

    public boolean i() {
        return this.f32378g;
    }

    public boolean j() {
        return this.f32373b.isNativeImpressionOwner();
    }

    public boolean k() {
        return this.f32373b.isNativeMediaEventsOwner();
    }

    public boolean l() {
        return this.f32377f;
    }

    void m() {
        a();
        d().g();
        this.f32380i = true;
    }

    void n() {
        b();
        d().h();
        this.f32381j = true;
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void registerAdView(@Nullable View view) {
        if (this.f32378g || e() == view) {
            return;
        }
        b(view);
        d().a();
        a(view);
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void removeAllFriendlyObstructions() {
        if (this.f32378g) {
            return;
        }
        this.f32374c.b();
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void removeFriendlyObstruction(View view) {
        if (this.f32378g) {
            return;
        }
        this.f32374c.c(view);
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void setPossibleObstructionListener(PossibleObstructionListener possibleObstructionListener) {
        this.f32382k = possibleObstructionListener;
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void start() {
        if (this.f32377f || this.f32376e == null) {
            return;
        }
        this.f32377f = true;
        c.c().c(this);
        this.f32376e.a(i.c().b());
        this.f32376e.a(com.iab.omid.library.applovin.internal.a.a().b());
        this.f32376e.a(this, this.f32372a);
    }

    a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext, String str) {
        this.f32374c = new f();
        this.f32377f = false;
        this.f32378g = false;
        this.f32373b = adSessionConfiguration;
        this.f32372a = adSessionContext;
        this.f32379h = str;
        b(null);
        this.f32376e = (adSessionContext.getAdSessionContextType() == AdSessionContextType.HTML || adSessionContext.getAdSessionContextType() == AdSessionContextType.JAVASCRIPT) ? new com.iab.omid.library.applovin.publisher.a(str, adSessionContext.getWebView()) : new b(str, adSessionContext.getInjectedResourcesMap(), adSessionContext.getOmidJsScriptContent());
        this.f32376e.i();
        c.c().a(this);
        this.f32376e.a(adSessionConfiguration);
    }

    private void a(@Nullable View view) {
        Collection<a> collectionB = c.c().b();
        if (collectionB == null || collectionB.isEmpty()) {
            return;
        }
        for (a aVar : collectionB) {
            if (aVar != this && aVar.e() == view) {
                aVar.f32375d.clear();
            }
        }
    }

    private void b(@Nullable View view) {
        this.f32375d = new com.iab.omid.library.applovin.weakreference.a(view);
    }

    public void a(List<com.iab.omid.library.applovin.weakreference.a> list) {
        if (g()) {
            ArrayList arrayList = new ArrayList();
            Iterator<com.iab.omid.library.applovin.weakreference.a> it = list.iterator();
            while (it.hasNext()) {
                View view = it.next().get();
                if (view != null) {
                    arrayList.add(view);
                }
            }
            this.f32382k.onPossibleObstructionsDetected(this.f32379h, arrayList);
        }
    }

    void a(@NonNull JSONObject jSONObject) {
        b();
        d().a(jSONObject);
        this.f32381j = true;
    }
}
