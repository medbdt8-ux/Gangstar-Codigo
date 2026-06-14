package com.iab.omid.library.jungroup.publisher;

import android.os.Handler;
import android.webkit.WebView;
import com.iab.omid.library.jungroup.adsession.l;
import com.iab.omid.library.jungroup.internal.g;
import com.iab.omid.library.jungroup.internal.i;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class f extends b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WebView f33400f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Long f33401g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map f33402h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f33403i;

    public f(String str, Map map, String str2) {
        super(str);
        this.f33401g = null;
        this.f33402h = map;
        this.f33403i = str2;
    }

    @Override // com.iab.omid.library.jungroup.publisher.b
    public final void b() {
        this.f33394b.clear();
        new Handler().postDelayed(new e(this), Math.max(4000 - (this.f33401g == null ? 4000L : TimeUnit.MILLISECONDS.convert(System.nanoTime() - this.f33401g.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.f33400f = null;
    }

    @Override // com.iab.omid.library.jungroup.publisher.b
    public final void d() {
        WebView webView = new WebView(g.f33377b.f33378a);
        this.f33400f = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f33400f.getSettings().setAllowContentAccess(false);
        this.f33400f.getSettings().setAllowFileAccess(false);
        this.f33400f.setWebViewClient(new d(this));
        a(this.f33400f);
        i.a(this.f33400f, this.f33403i);
        Iterator it = this.f33402h.keySet().iterator();
        if (!it.hasNext()) {
            this.f33401g = Long.valueOf(System.nanoTime());
        } else {
            a.a(this.f33402h.get((String) it.next()));
            throw null;
        }
    }

    @Override // com.iab.omid.library.jungroup.publisher.b
    public final void a(l lVar, com.iab.omid.library.jungroup.adsession.d dVar) {
        JSONObject jSONObject = new JSONObject();
        Map mapUnmodifiableMap = Collections.unmodifiableMap(dVar.f33316d);
        Iterator it = mapUnmodifiableMap.keySet().iterator();
        if (it.hasNext()) {
            a.a(mapUnmodifiableMap.get((String) it.next()));
            throw null;
        }
        a(lVar, dVar, jSONObject);
    }
}
