package com.fyber.inneractive.sdk.flow.nativead;

import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.network.u0;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes5.dex */
public final class h implements c, s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CountDownLatch f15724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f15725b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f15727d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f15726c = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f15728e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f15729f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b f15730g = b.UNINITIALIZED;

    public h(ArrayList arrayList, e eVar) {
        this.f15727d = arrayList;
        this.f15725b = eVar;
    }

    @Override // com.fyber.inneractive.sdk.flow.nativead.c
    public final boolean a() {
        return this.f15730g == b.LOADING;
    }

    @Override // com.fyber.inneractive.sdk.flow.nativead.c
    public final void b() throws Throwable {
        com.fyber.inneractive.sdk.response.nativead.c cVar;
        String str;
        if (this.f15727d.isEmpty()) {
            this.f15730g = b.FAILED;
            c();
            return;
        }
        Iterator it = this.f15727d.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            com.fyber.inneractive.sdk.response.nativead.f fVar = (com.fyber.inneractive.sdk.response.nativead.f) it.next();
            if (fVar == null || (cVar = fVar.f18690d) == null || (str = cVar.f18684a) == null || str.trim().isEmpty()) {
                IAlog.f("%sImage asset not downloadable. imageAssetId: %s, imageObject: %s", IAlog.a(this), Integer.valueOf(fVar.f18687a), fVar.f18690d);
                this.f15728e.add(fVar);
            } else {
                ArrayList arrayList = this.f15726c;
                if (arrayList != null) {
                    arrayList.add(new u0(new t(fVar, this), IAConfigManager.O.f15251v.f15342a, new com.fyber.inneractive.sdk.cache.d(fVar.f18690d.f18684a)));
                }
            }
        }
        ArrayList arrayList2 = this.f15726c;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            this.f15730g = b.FAILED;
            c();
            return;
        }
        this.f15730g = b.LOADING;
        this.f15724a = new CountDownLatch(this.f15726c.size());
        Iterator it2 = this.f15726c.iterator();
        while (it2.hasNext()) {
            IAConfigManager.O.f15248s.a((u0) it2.next());
        }
    }

    public final void c() throws Throwable {
        e eVar = this.f15725b;
        if (eVar != null) {
            ArrayList arrayList = this.f15729f;
            ArrayList<com.fyber.inneractive.sdk.response.nativead.f> arrayList2 = this.f15728e;
            if (!arrayList.isEmpty()) {
                eVar.f15707a.f15713d.addAll(arrayList);
            }
            if (!arrayList2.isEmpty()) {
                for (com.fyber.inneractive.sdk.response.nativead.f fVar : arrayList2) {
                    IAlog.f("%sFailed to load image asset. id: %s, imageObj: %s", f.f15708m, Integer.valueOf(fVar.f18687a), fVar.f18690d);
                }
            }
            eVar.f15707a.a();
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.nativead.c
    public final void destroy() {
        ArrayList arrayList = this.f15726c;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it = this.f15726c.iterator();
            while (it.hasNext()) {
                ((u0) it.next()).f16306a = true;
            }
            this.f15726c.clear();
        }
        this.f15726c = null;
        this.f15730g = b.DESTROYED;
    }

    @Override // com.fyber.inneractive.sdk.flow.nativead.s
    public final void a(g gVar, Exception exc, com.fyber.inneractive.sdk.response.nativead.f fVar) throws Throwable {
        if (gVar != null) {
            this.f15729f.add(gVar);
        } else {
            this.f15728e.add(fVar);
        }
        CountDownLatch countDownLatch = this.f15724a;
        if (countDownLatch == null) {
            return;
        }
        countDownLatch.countDown();
        if (this.f15724a.getCount() == 0) {
            this.f15730g = b.LOADED;
            c();
        }
    }
}
