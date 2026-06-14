package i6;

import android.content.Context;
import com.google.android.gms.ads.AdRequest;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a implements a6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Object f55276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Context f55277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected a6.d f55278c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected h6.a f55279d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected b f55280e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected com.unity3d.scar.adapter.common.b f55281f;

    public a(Context context, a6.d dVar, h6.a aVar, com.unity3d.scar.adapter.common.b bVar) {
        this.f55277b = context;
        this.f55278c = dVar;
        this.f55279d = aVar;
        this.f55281f = bVar;
    }

    protected abstract void a(AdRequest adRequest, a6.c cVar);

    @Override // a6.a
    public void loadAd(a6.c cVar) {
        AdRequest adRequestBuildAdRequestWithAdString = this.f55279d.buildAdRequestWithAdString(this.f55278c.getAdString());
        if (cVar != null) {
            this.f55280e.setLoadListener(cVar);
        }
        a(adRequestBuildAdRequestWithAdString, cVar);
    }

    public void setGmaAd(Object obj) {
        this.f55276a = obj;
    }
}
