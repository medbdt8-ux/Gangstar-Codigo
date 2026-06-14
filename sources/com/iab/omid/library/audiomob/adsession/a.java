package com.iab.omid.library.audiomob.adsession;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.audiomob.internal.c;
import com.iab.omid.library.audiomob.internal.e;
import com.iab.omid.library.audiomob.internal.f;
import com.iab.omid.library.audiomob.internal.i;
import com.iab.omid.library.audiomob.publisher.AdSessionStatePublisher;
import com.iab.omid.library.audiomob.publisher.b;
import com.iab.omid.library.audiomob.utils.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class a extends AdSession {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AdSessionContext f32643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AdSessionConfiguration f32644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f32645c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.iab.omid.library.audiomob.weakreference.a f32646d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AdSessionStatePublisher f32647e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f32648f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f32649g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f32650h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f32651i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f32652j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PossibleObstructionListener f32653k;

    a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        this(adSessionConfiguration, adSessionContext, UUID.randomUUID().toString());
    }

    private void a() {
        if (this.f32651i) {
            throw new IllegalStateException("Impression event can only be sent once");
        }
    }

    private void b() {
        if (this.f32652j) {
            throw new IllegalStateException("Loaded event can only be sent once");
        }
    }

    @Override // com.iab.omid.library.audiomob.adsession.AdSession
    public void addFriendlyObstruction(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, @Nullable String str) {
        if (this.f32649g) {
            return;
        }
        this.f32645c.a(view, friendlyObstructionPurpose, str);
    }

    public String c() {
        return this.f32650h;
    }

    public AdSessionStatePublisher d() {
        return this.f32647e;
    }

    public View e() {
        return this.f32646d.get();
    }

    @Override // com.iab.omid.library.audiomob.adsession.AdSession
    public void error(ErrorType errorType, String str) {
        if (this.f32649g) {
            throw new IllegalStateException("AdSession is finished");
        }
        g.a(errorType, "Error type is null");
        g.a(str, "Message is null");
        d().a(errorType, str);
    }

    public List<e> f() {
        return this.f32645c.a();
    }

    @Override // com.iab.omid.library.audiomob.adsession.AdSession
    public void finish() {
        if (this.f32649g) {
            return;
        }
        this.f32646d.clear();
        removeAllFriendlyObstructions();
        this.f32649g = true;
        d().f();
        c.c().b(this);
        d().b();
        this.f32647e = null;
        this.f32653k = null;
    }

    public boolean g() {
        return this.f32653k != null;
    }

    public boolean h() {
        return this.f32648f && !this.f32649g;
    }

    public boolean i() {
        return this.f32649g;
    }

    public boolean j() {
        return this.f32644b.isNativeImpressionOwner();
    }

    public boolean k() {
        return this.f32644b.isNativeMediaEventsOwner();
    }

    public boolean l() {
        return this.f32648f;
    }

    void m() {
        a();
        d().g();
        this.f32651i = true;
    }

    void n() {
        b();
        d().h();
        this.f32652j = true;
    }

    @Override // com.iab.omid.library.audiomob.adsession.AdSession
    public void registerAdView(@Nullable View view) {
        if (this.f32649g || e() == view) {
            return;
        }
        b(view);
        d().a();
        a(view);
    }

    @Override // com.iab.omid.library.audiomob.adsession.AdSession
    public void removeAllFriendlyObstructions() {
        if (this.f32649g) {
            return;
        }
        this.f32645c.b();
    }

    @Override // com.iab.omid.library.audiomob.adsession.AdSession
    public void removeFriendlyObstruction(View view) {
        if (this.f32649g) {
            return;
        }
        this.f32645c.c(view);
    }

    @Override // com.iab.omid.library.audiomob.adsession.AdSession
    public void setPossibleObstructionListener(PossibleObstructionListener possibleObstructionListener) {
        this.f32653k = possibleObstructionListener;
    }

    @Override // com.iab.omid.library.audiomob.adsession.AdSession
    public void start() {
        if (this.f32648f || this.f32647e == null) {
            return;
        }
        this.f32648f = true;
        c.c().c(this);
        this.f32647e.a(i.c().b());
        this.f32647e.a(com.iab.omid.library.audiomob.internal.a.a().b());
        this.f32647e.a(this, this.f32643a);
    }

    a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext, String str) {
        this.f32645c = new f();
        this.f32648f = false;
        this.f32649g = false;
        this.f32644b = adSessionConfiguration;
        this.f32643a = adSessionContext;
        this.f32650h = str;
        b(null);
        this.f32647e = (adSessionContext.getAdSessionContextType() == AdSessionContextType.HTML || adSessionContext.getAdSessionContextType() == AdSessionContextType.JAVASCRIPT) ? new com.iab.omid.library.audiomob.publisher.a(str, adSessionContext.getWebView()) : new b(str, adSessionContext.getInjectedResourcesMap(), adSessionContext.getOmidJsScriptContent());
        this.f32647e.i();
        c.c().a(this);
        this.f32647e.a(adSessionConfiguration);
    }

    private void a(@Nullable View view) {
        Collection<a> collectionB = c.c().b();
        if (collectionB == null || collectionB.isEmpty()) {
            return;
        }
        for (a aVar : collectionB) {
            if (aVar != this && aVar.e() == view) {
                aVar.f32646d.clear();
            }
        }
    }

    private void b(@Nullable View view) {
        this.f32646d = new com.iab.omid.library.audiomob.weakreference.a(view);
    }

    public void a(List<com.iab.omid.library.audiomob.weakreference.a> list) {
        if (g()) {
            ArrayList arrayList = new ArrayList();
            Iterator<com.iab.omid.library.audiomob.weakreference.a> it = list.iterator();
            while (it.hasNext()) {
                View view = it.next().get();
                if (view != null) {
                    arrayList.add(view);
                }
            }
            this.f32653k.onPossibleObstructionsDetected(this.f32650h, arrayList);
        }
    }

    void a(@NonNull JSONObject jSONObject) {
        b();
        d().a(jSONObject);
        this.f32652j = true;
    }
}
