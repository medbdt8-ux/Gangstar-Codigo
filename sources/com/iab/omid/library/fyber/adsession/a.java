package com.iab.omid.library.fyber.adsession;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.fyber.internal.c;
import com.iab.omid.library.fyber.internal.e;
import com.iab.omid.library.fyber.internal.f;
import com.iab.omid.library.fyber.internal.i;
import com.iab.omid.library.fyber.publisher.AdSessionStatePublisher;
import com.iab.omid.library.fyber.publisher.b;
import com.iab.omid.library.fyber.utils.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class a extends AdSession {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AdSessionContext f32908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AdSessionConfiguration f32909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f32910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.iab.omid.library.fyber.weakreference.a f32911d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AdSessionStatePublisher f32912e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f32913f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f32914g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f32915h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f32916i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f32917j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PossibleObstructionListener f32918k;

    a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        this(adSessionConfiguration, adSessionContext, UUID.randomUUID().toString());
    }

    private void a() {
        if (this.f32916i) {
            throw new IllegalStateException("Impression event can only be sent once");
        }
    }

    private void b() {
        if (this.f32917j) {
            throw new IllegalStateException("Loaded event can only be sent once");
        }
    }

    @Override // com.iab.omid.library.fyber.adsession.AdSession
    public void addFriendlyObstruction(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, @Nullable String str) {
        if (this.f32914g) {
            return;
        }
        this.f32910c.a(view, friendlyObstructionPurpose, str);
    }

    public String c() {
        return this.f32915h;
    }

    public AdSessionStatePublisher d() {
        return this.f32912e;
    }

    public View e() {
        return this.f32911d.get();
    }

    @Override // com.iab.omid.library.fyber.adsession.AdSession
    public void error(ErrorType errorType, String str) {
        if (this.f32914g) {
            throw new IllegalStateException("AdSession is finished");
        }
        g.a(errorType, "Error type is null");
        g.a(str, "Message is null");
        d().a(errorType, str);
    }

    public List<e> f() {
        return this.f32910c.a();
    }

    @Override // com.iab.omid.library.fyber.adsession.AdSession
    public void finish() {
        if (this.f32914g) {
            return;
        }
        this.f32911d.clear();
        removeAllFriendlyObstructions();
        this.f32914g = true;
        d().f();
        c.c().b(this);
        d().b();
        this.f32912e = null;
        this.f32918k = null;
    }

    public boolean g() {
        return this.f32918k != null;
    }

    public boolean h() {
        return this.f32913f && !this.f32914g;
    }

    public boolean i() {
        return this.f32914g;
    }

    public boolean j() {
        return this.f32909b.isNativeImpressionOwner();
    }

    public boolean k() {
        return this.f32909b.isNativeMediaEventsOwner();
    }

    public boolean l() {
        return this.f32913f;
    }

    void m() {
        a();
        d().g();
        this.f32916i = true;
    }

    void n() {
        b();
        d().h();
        this.f32917j = true;
    }

    @Override // com.iab.omid.library.fyber.adsession.AdSession
    public void registerAdView(@Nullable View view) {
        if (this.f32914g || e() == view) {
            return;
        }
        b(view);
        d().a();
        a(view);
    }

    @Override // com.iab.omid.library.fyber.adsession.AdSession
    public void removeAllFriendlyObstructions() {
        if (this.f32914g) {
            return;
        }
        this.f32910c.b();
    }

    @Override // com.iab.omid.library.fyber.adsession.AdSession
    public void removeFriendlyObstruction(View view) {
        if (this.f32914g) {
            return;
        }
        this.f32910c.c(view);
    }

    @Override // com.iab.omid.library.fyber.adsession.AdSession
    public void setPossibleObstructionListener(PossibleObstructionListener possibleObstructionListener) {
        this.f32918k = possibleObstructionListener;
    }

    @Override // com.iab.omid.library.fyber.adsession.AdSession
    public void start() {
        if (this.f32913f || this.f32912e == null) {
            return;
        }
        this.f32913f = true;
        c.c().c(this);
        this.f32912e.a(i.c().b());
        this.f32912e.a(com.iab.omid.library.fyber.internal.a.a().b());
        this.f32912e.a(this, this.f32908a);
    }

    a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext, String str) {
        this.f32910c = new f();
        this.f32913f = false;
        this.f32914g = false;
        this.f32909b = adSessionConfiguration;
        this.f32908a = adSessionContext;
        this.f32915h = str;
        b(null);
        this.f32912e = (adSessionContext.getAdSessionContextType() == AdSessionContextType.HTML || adSessionContext.getAdSessionContextType() == AdSessionContextType.JAVASCRIPT) ? new com.iab.omid.library.fyber.publisher.a(str, adSessionContext.getWebView()) : new b(str, adSessionContext.getInjectedResourcesMap(), adSessionContext.getOmidJsScriptContent());
        this.f32912e.i();
        c.c().a(this);
        this.f32912e.a(adSessionConfiguration);
    }

    private void a(@Nullable View view) {
        Collection<a> collectionB = c.c().b();
        if (collectionB == null || collectionB.isEmpty()) {
            return;
        }
        for (a aVar : collectionB) {
            if (aVar != this && aVar.e() == view) {
                aVar.f32911d.clear();
            }
        }
    }

    private void b(@Nullable View view) {
        this.f32911d = new com.iab.omid.library.fyber.weakreference.a(view);
    }

    public void a(List<com.iab.omid.library.fyber.weakreference.a> list) {
        if (g()) {
            ArrayList arrayList = new ArrayList();
            Iterator<com.iab.omid.library.fyber.weakreference.a> it = list.iterator();
            while (it.hasNext()) {
                View view = it.next().get();
                if (view != null) {
                    arrayList.add(view);
                }
            }
            this.f32918k.onPossibleObstructionsDetected(this.f32915h, arrayList);
        }
    }

    void a(@NonNull JSONObject jSONObject) {
        b();
        d().a(jSONObject);
        this.f32917j = true;
    }
}
