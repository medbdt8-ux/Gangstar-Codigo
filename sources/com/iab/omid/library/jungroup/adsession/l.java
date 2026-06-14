package com.iab.omid.library.jungroup.adsession;

import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.UUID;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class l extends b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f33342k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f33343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f33344b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.iab.omid.library.jungroup.weakreference.a f33346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.iab.omid.library.jungroup.publisher.b f33347e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f33350h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f33351i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f33352j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f33345c = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f33348f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f33349g = false;

    static {
        Pattern.compile("^[a-zA-Z0-9 ]+$");
    }

    public l(c cVar, d dVar) {
        this.f33344b = cVar;
        this.f33343a = dVar;
        String string = UUID.randomUUID().toString();
        this.f33350h = string;
        b(null);
        this.f33347e = (dVar.a() == e.HTML || dVar.a() == e.JAVASCRIPT) ? new com.iab.omid.library.jungroup.publisher.c(dVar.d(), string) : new com.iab.omid.library.jungroup.publisher.f(string, dVar.b(), dVar.c());
        this.f33347e.d();
        com.iab.omid.library.jungroup.internal.c.a().a(this);
        this.f33347e.a(cVar);
    }

    @Override // com.iab.omid.library.jungroup.adsession.b
    public final void a(View view) {
        com.iab.omid.library.jungroup.internal.f fVar;
        if (this.f33349g) {
            return;
        }
        Iterator it = this.f33345c.iterator();
        while (true) {
            if (!it.hasNext()) {
                fVar = null;
                break;
            } else {
                fVar = (com.iab.omid.library.jungroup.internal.f) it.next();
                if (fVar.f33373a.get() == view) {
                    break;
                }
            }
        }
        if (fVar == null) {
            this.f33345c.add(new com.iab.omid.library.jungroup.internal.f(view));
        }
    }

    public final void b(WebView webView) {
        this.f33346d = new com.iab.omid.library.jungroup.weakreference.a(webView);
    }

    public final boolean c() {
        return j.NATIVE == this.f33344b.f33308a;
    }

    @Override // com.iab.omid.library.jungroup.adsession.b
    public final void b() {
        float f10;
        if (this.f33348f) {
            return;
        }
        this.f33348f = true;
        com.iab.omid.library.jungroup.internal.c cVar = com.iab.omid.library.jungroup.internal.c.f33367c;
        boolean z10 = cVar.f33369b.size() > 0;
        cVar.f33369b.add(this);
        if (!z10) {
            if (com.iab.omid.library.jungroup.internal.j.f33383f == null) {
                com.iab.omid.library.jungroup.internal.j.f33383f = new com.iab.omid.library.jungroup.internal.j(new com.iab.omid.library.jungroup.devicevolume.d(), new com.iab.omid.library.jungroup.devicevolume.b());
            }
            com.iab.omid.library.jungroup.internal.j jVar = com.iab.omid.library.jungroup.internal.j.f33383f;
            jVar.getClass();
            com.iab.omid.library.jungroup.internal.b bVar = com.iab.omid.library.jungroup.internal.b.f33366d;
            bVar.f33372c = jVar;
            bVar.b();
            com.iab.omid.library.jungroup.walking.d.f33419g.getClass();
            if (com.iab.omid.library.jungroup.walking.d.f33421i == null) {
                Handler handler = new Handler(Looper.getMainLooper());
                com.iab.omid.library.jungroup.walking.d.f33421i = handler;
                handler.post(com.iab.omid.library.jungroup.walking.d.f33422j);
                com.iab.omid.library.jungroup.walking.d.f33421i.postDelayed(com.iab.omid.library.jungroup.walking.d.f33423k, 200L);
            }
            com.iab.omid.library.jungroup.devicevolume.c cVar2 = jVar.f33387d;
            int streamVolume = cVar2.f33356b.getStreamVolume(3);
            int streamMaxVolume = cVar2.f33356b.getStreamMaxVolume(3);
            cVar2.f33357c.getClass();
            if (streamMaxVolume <= 0 || streamVolume <= 0) {
                f10 = 0.0f;
            } else {
                f10 = streamVolume / streamMaxVolume;
                if (f10 > 1.0f) {
                    f10 = 1.0f;
                }
            }
            cVar2.f33359e = f10;
            com.iab.omid.library.jungroup.internal.j jVar2 = cVar2.f33358d;
            jVar2.f33384a = f10;
            if (jVar2.f33388e == null) {
                jVar2.f33388e = cVar;
            }
            Iterator it = Collections.unmodifiableCollection(jVar2.f33388e.f33369b).iterator();
            while (it.hasNext()) {
                com.iab.omid.library.jungroup.publisher.b bVar2 = ((l) it.next()).f33347e;
                com.iab.omid.library.jungroup.internal.i.f33382a.a(bVar2.c(), "setDeviceVolume", Float.valueOf(f10), bVar2.f33393a);
            }
            cVar2.f33355a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, cVar2);
        }
        if (com.iab.omid.library.jungroup.internal.j.f33383f == null) {
            com.iab.omid.library.jungroup.internal.j.f33383f = new com.iab.omid.library.jungroup.internal.j(new com.iab.omid.library.jungroup.devicevolume.d(), new com.iab.omid.library.jungroup.devicevolume.b());
        }
        float f11 = com.iab.omid.library.jungroup.internal.j.f33383f.f33384a;
        com.iab.omid.library.jungroup.publisher.b bVar3 = this.f33347e;
        com.iab.omid.library.jungroup.internal.i iVar = com.iab.omid.library.jungroup.internal.i.f33382a;
        iVar.a(bVar3.c(), "setDeviceVolume", Float.valueOf(f11), bVar3.f33393a);
        com.iab.omid.library.jungroup.publisher.b bVar4 = this.f33347e;
        Date date = com.iab.omid.library.jungroup.internal.a.f33360f.f33362b;
        Date date2 = date != null ? (Date) date.clone() : null;
        bVar4.getClass();
        if (date2 != null) {
            JSONObject jSONObject = new JSONObject();
            com.iab.omid.library.jungroup.utils.d.a(jSONObject, "timestamp", Long.valueOf(date2.getTime()));
            iVar.a(bVar4.c(), "setLastActivity", jSONObject);
        }
        this.f33347e.a(this, this.f33343a);
    }

    @Override // com.iab.omid.library.jungroup.adsession.b
    public final void a() {
        if (this.f33349g) {
            return;
        }
        this.f33346d.clear();
        if (!this.f33349g) {
            this.f33345c.clear();
        }
        this.f33349g = true;
        com.iab.omid.library.jungroup.publisher.b bVar = this.f33347e;
        com.iab.omid.library.jungroup.internal.i.f33382a.a(bVar.c(), "finishSession", bVar.f33393a);
        com.iab.omid.library.jungroup.internal.c cVar = com.iab.omid.library.jungroup.internal.c.f33367c;
        boolean z10 = cVar.f33369b.size() > 0;
        cVar.f33368a.remove(this);
        cVar.f33369b.remove(this);
        if (z10 && cVar.f33369b.size() <= 0) {
            if (com.iab.omid.library.jungroup.internal.j.f33383f == null) {
                com.iab.omid.library.jungroup.internal.j.f33383f = new com.iab.omid.library.jungroup.internal.j(new com.iab.omid.library.jungroup.devicevolume.d(), new com.iab.omid.library.jungroup.devicevolume.b());
            }
            com.iab.omid.library.jungroup.internal.j jVar = com.iab.omid.library.jungroup.internal.j.f33383f;
            jVar.getClass();
            com.iab.omid.library.jungroup.walking.d dVar = com.iab.omid.library.jungroup.walking.d.f33419g;
            dVar.getClass();
            Handler handler = com.iab.omid.library.jungroup.walking.d.f33421i;
            if (handler != null) {
                handler.removeCallbacks(com.iab.omid.library.jungroup.walking.d.f33423k);
                com.iab.omid.library.jungroup.walking.d.f33421i = null;
            }
            dVar.f33424a.clear();
            com.iab.omid.library.jungroup.walking.d.f33420h.post(new com.iab.omid.library.jungroup.walking.a(dVar));
            com.iab.omid.library.jungroup.internal.b bVar2 = com.iab.omid.library.jungroup.internal.b.f33366d;
            bVar2.f33370a = false;
            bVar2.f33372c = null;
            com.iab.omid.library.jungroup.devicevolume.c cVar2 = jVar.f33387d;
            cVar2.f33355a.getContentResolver().unregisterContentObserver(cVar2);
        }
        this.f33347e.b();
        this.f33347e = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.iab.omid.library.jungroup.adsession.b
    public final void a(WebView webView) {
        if (this.f33349g) {
            return;
        }
        com.iab.omid.library.jungroup.utils.i.a("AdView is null", webView);
        if (((View) this.f33346d.get()) == webView) {
            return;
        }
        b(webView);
        this.f33347e.a();
        Collection<l> collectionUnmodifiableCollection = Collections.unmodifiableCollection(com.iab.omid.library.jungroup.internal.c.f33367c.f33368a);
        if (collectionUnmodifiableCollection == null || collectionUnmodifiableCollection.isEmpty()) {
            return;
        }
        for (l lVar : collectionUnmodifiableCollection) {
            if (lVar != this && ((View) lVar.f33346d.get()) == webView) {
                lVar.f33346d.clear();
            }
        }
    }
}
