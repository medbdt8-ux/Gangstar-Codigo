package com.fyber.inneractive.sdk.flow.storepromo;

import android.text.TextUtils;
import android.view.View;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.flow.storepromo.loader.f;
import com.fyber.inneractive.sdk.flow.storepromo.loader.g;
import com.fyber.inneractive.sdk.flow.storepromo.ui.c;
import com.fyber.inneractive.sdk.model.vast.v;
import com.fyber.inneractive.sdk.network.t;
import com.fyber.inneractive.sdk.response.e;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.g1;
import com.fyber.inneractive.sdk.util.o;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements com.fyber.inneractive.sdk.flow.storepromo.loader.b, com.fyber.inneractive.sdk.flow.storepromo.controller.listener.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Object f15805k = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f15806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f15807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InneractiveAdRequest f15808c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.fyber.inneractive.sdk.flow.storepromo.controller.b f15809d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.fyber.inneractive.sdk.flow.storepromo.loader.b f15810e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f15811f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f15812g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CopyOnWriteArrayList f15813h = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f15814i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a f15815j = new a();

    public b(v vVar, e eVar, InneractiveAdRequest inneractiveAdRequest) {
        this.f15806a = new g(vVar, this);
        this.f15811f = vVar.f16170c;
        this.f15807b = eVar;
        this.f15808c = inneractiveAdRequest;
    }

    public final void a() {
        com.fyber.inneractive.sdk.flow.storepromo.controller.b bVar = this.f15809d;
        if (bVar != null) {
            c cVar = bVar.f15819d;
            if (cVar != null) {
                if (cVar.f15907b != null && cVar.f15906a != null) {
                    cVar.f15909d.setAnimationListener(cVar.f15914i);
                    cVar.f15906a.setAnimation(cVar.f15909d);
                    cVar.f15906a.setVisibility(8);
                }
                if (cVar.f15907b != null) {
                    cVar.f15906a = null;
                    cVar.f15907b = null;
                }
                com.fyber.inneractive.sdk.flow.storepromo.ui.b bVar2 = cVar.f15910e;
                if (bVar2 != null) {
                    try {
                        o.f18820a.unregisterReceiver(bVar2);
                    } catch (Exception unused) {
                    }
                    cVar.f15910e = null;
                }
                cVar.f15911f = null;
                bVar.f15819d = null;
            }
            com.fyber.inneractive.sdk.flow.storepromo.controller.c cVar2 = bVar.f15818c;
            if (cVar2 != null) {
                f fVar = cVar2.f15828d;
                if (fVar != null) {
                    com.fyber.inneractive.sdk.flow.storepromo.controller.webview.a aVar = fVar.f15842a;
                    if (aVar != null) {
                        aVar.destroy();
                        fVar.f15842a = null;
                    }
                    fVar.f15846e = null;
                    fVar.f15845d = null;
                    fVar.f15844c = null;
                    fVar.f15847f = null;
                    fVar.f15843b = null;
                }
                com.fyber.inneractive.sdk.flow.storepromo.controller.webview.a aVar2 = cVar2.f15826b;
                if (aVar2 != null) {
                    aVar2.destroy();
                    cVar2.f15826b = null;
                }
                cVar2.f15830f = null;
                cVar2.f15831g = null;
                cVar2.f15827c = null;
                cVar2.f15828d = null;
                bVar.f15818c = null;
            }
            bVar.f15824i = null;
            bVar.f15820e = null;
            bVar.f15821f = null;
            bVar.f15823h = null;
            this.f15809d = null;
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.storepromo.loader.b
    public final void a(g1 g1Var) {
        c cVar;
        View view;
        this.f15814i = true;
        com.fyber.inneractive.sdk.flow.storepromo.loader.b bVar = this.f15810e;
        if (bVar != null) {
            bVar.a(g1Var);
        }
        com.fyber.inneractive.sdk.flow.storepromo.controller.b bVar2 = this.f15809d;
        com.fyber.inneractive.sdk.flow.storepromo.observer.b bVar3 = new com.fyber.inneractive.sdk.flow.storepromo.observer.b((bVar2 == null || (cVar = bVar2.f15819d) == null || cVar.f15907b == null || (view = cVar.f15906a) == null || view.getParent() == null || cVar.f15907b.getVisibility() != 0) ? false : true, this.f15814i);
        Iterator it = this.f15813h.iterator();
        while (it.hasNext()) {
            ((com.fyber.inneractive.sdk.flow.storepromo.observer.a) it.next()).a(bVar3);
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.storepromo.controller.listener.a
    public final void a(com.fyber.inneractive.sdk.network.events.b bVar, String str, String str2) {
        a(bVar.name(), str, str2);
    }

    public final void a(String str, String str2, String str3) {
        IAlog.b("StorePromoManager: reportStorePromoError: %s, msg: %s", str, str2);
        if (this.f15815j != null) {
            InneractiveAdRequest inneractiveAdRequest = this.f15808c;
            e eVar = this.f15807b;
            HashMap map = new HashMap(1);
            if (!TextUtils.isEmpty(str2)) {
                map.put("error", str2);
            }
            if (!TextUtils.isEmpty(str3)) {
                map.put("failedURL", str3);
            }
            com.fyber.inneractive.sdk.network.events.a.a(t.ERROR_STORE_PROMO_FAILURE, str, (String) null, inneractiveAdRequest, eVar, map, (Boolean) null);
            this.f15815j = null;
        }
    }
}
