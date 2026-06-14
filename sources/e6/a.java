package e6;

import android.content.Context;
import com.google.android.gms.ads.AdRequest;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a implements a6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Object f54473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Context f54474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected a6.d f54475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected d6.a f54476d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected b f54477e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected com.unity3d.scar.adapter.common.b f54478f;

    public a(Context context, a6.d dVar, d6.a aVar, com.unity3d.scar.adapter.common.b bVar) {
        this.f54474b = context;
        this.f54475c = dVar;
        this.f54476d = aVar;
        this.f54478f = bVar;
    }

    protected abstract void a(AdRequest adRequest, a6.c cVar);

    @Override // a6.a
    public void loadAd(a6.c cVar) {
        AdRequest adRequestBuildAdRequestWithAdString = this.f54476d.buildAdRequestWithAdString(this.f54475c.getAdString());
        if (cVar != null) {
            this.f54477e.setLoadListener(cVar);
        }
        a(adRequestBuildAdRequestWithAdString, cVar);
    }

    public void setGmaAd(Object obj) {
        this.f54473a = obj;
    }
}
