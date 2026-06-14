package com.iab.omid.library.bytedance2.adsession;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.bytedance2.internal.c;
import com.iab.omid.library.bytedance2.internal.e;
import com.iab.omid.library.bytedance2.internal.f;
import com.iab.omid.library.bytedance2.internal.i;
import com.iab.omid.library.bytedance2.publisher.AdSessionStatePublisher;
import com.iab.omid.library.bytedance2.publisher.b;
import com.iab.omid.library.bytedance2.utils.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class a extends AdSession {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AdSessionContext f32778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AdSessionConfiguration f32779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f32780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.iab.omid.library.bytedance2.weakreference.a f32781d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AdSessionStatePublisher f32782e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f32783f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f32784g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f32785h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f32786i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f32787j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PossibleObstructionListener f32788k;

    a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        this(adSessionConfiguration, adSessionContext, UUID.randomUUID().toString());
    }

    private void a() {
        if (this.f32786i) {
            throw new IllegalStateException("Impression event can only be sent once");
        }
    }

    private void b() {
        if (this.f32787j) {
            throw new IllegalStateException("Loaded event can only be sent once");
        }
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public void addFriendlyObstruction(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, @Nullable String str) {
        if (this.f32784g) {
            return;
        }
        this.f32780c.a(view, friendlyObstructionPurpose, str);
    }

    public View c() {
        return this.f32781d.get();
    }

    public List<e> d() {
        return this.f32780c.a();
    }

    public boolean e() {
        return this.f32788k != null;
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public void error(ErrorType errorType, String str) {
        if (this.f32784g) {
            throw new IllegalStateException("AdSession is finished");
        }
        g.a(errorType, "Error type is null");
        g.a(str, "Message is null");
        getAdSessionStatePublisher().a(errorType, str);
    }

    public boolean f() {
        return this.f32783f && !this.f32784g;
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public void finish() {
        if (this.f32784g) {
            return;
        }
        this.f32781d.clear();
        removeAllFriendlyObstructions();
        this.f32784g = true;
        getAdSessionStatePublisher().f();
        c.c().b(this);
        getAdSessionStatePublisher().b();
        this.f32782e = null;
        this.f32788k = null;
    }

    public boolean g() {
        return this.f32784g;
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public String getAdSessionId() {
        return this.f32785h;
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public AdSessionStatePublisher getAdSessionStatePublisher() {
        return this.f32782e;
    }

    public boolean h() {
        return this.f32779b.isNativeImpressionOwner();
    }

    public boolean i() {
        return this.f32779b.isNativeMediaEventsOwner();
    }

    public boolean j() {
        return this.f32783f;
    }

    void k() {
        a();
        getAdSessionStatePublisher().g();
        this.f32786i = true;
    }

    void l() {
        b();
        getAdSessionStatePublisher().h();
        this.f32787j = true;
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public void registerAdView(View view) {
        if (this.f32784g) {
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

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public void removeAllFriendlyObstructions() {
        if (this.f32784g) {
            return;
        }
        this.f32780c.b();
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public void removeFriendlyObstruction(View view) {
        if (this.f32784g) {
            return;
        }
        this.f32780c.c(view);
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public void setPossibleObstructionListener(PossibleObstructionListener possibleObstructionListener) {
        this.f32788k = possibleObstructionListener;
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public void start() {
        if (this.f32783f) {
            return;
        }
        this.f32783f = true;
        c.c().c(this);
        this.f32782e.a(i.c().b());
        this.f32782e.a(com.iab.omid.library.bytedance2.internal.a.a().b());
        this.f32782e.a(this, this.f32778a);
    }

    a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext, String str) {
        this.f32780c = new f();
        this.f32783f = false;
        this.f32784g = false;
        this.f32779b = adSessionConfiguration;
        this.f32778a = adSessionContext;
        this.f32785h = str;
        b(null);
        this.f32782e = (adSessionContext.getAdSessionContextType() == AdSessionContextType.HTML || adSessionContext.getAdSessionContextType() == AdSessionContextType.JAVASCRIPT) ? new com.iab.omid.library.bytedance2.publisher.a(str, adSessionContext.getWebView()) : new b(str, adSessionContext.getInjectedResourcesMap(), adSessionContext.getOmidJsScriptContent());
        this.f32782e.i();
        c.c().a(this);
        this.f32782e.a(adSessionConfiguration);
    }

    private void a(View view) {
        Collection<a> collectionB = c.c().b();
        if (collectionB == null || collectionB.isEmpty()) {
            return;
        }
        for (a aVar : collectionB) {
            if (aVar != this && aVar.c() == view) {
                aVar.f32781d.clear();
            }
        }
    }

    private void b(View view) {
        this.f32781d = new com.iab.omid.library.bytedance2.weakreference.a(view);
    }

    public void a(List<com.iab.omid.library.bytedance2.weakreference.a> list) {
        if (e()) {
            ArrayList arrayList = new ArrayList();
            Iterator<com.iab.omid.library.bytedance2.weakreference.a> it = list.iterator();
            while (it.hasNext()) {
                View view = it.next().get();
                if (view != null) {
                    arrayList.add(view);
                }
            }
            this.f32788k.onPossibleObstructionsDetected(this.f32785h, arrayList);
        }
    }

    void a(@NonNull JSONObject jSONObject) {
        b();
        getAdSessionStatePublisher().a(jSONObject);
        this.f32787j = true;
    }
}
