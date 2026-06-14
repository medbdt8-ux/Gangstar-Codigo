package s1;

import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.fyber.inneractive.sdk.response.a f82374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f82375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f82376c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InneractiveUnitController f82377e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.fyber.marketplace.fairbid.impl.e f82378f;

    public a(com.fyber.marketplace.fairbid.impl.e eVar, r1.a aVar, com.fyber.inneractive.sdk.response.a aVar2, String str, Map map, InneractiveUnitController inneractiveUnitController) {
        this.f82378f = eVar;
        this.f82374a = aVar2;
        this.f82375b = str;
        this.f82376c = map;
        this.f82377e = inneractiveUnitController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.fyber.marketplace.fairbid.impl.e.access$000(this.f82378f, this.f82377e, null, this.f82378f.parseResponseData(null, this.f82374a, this.f82375b, this.f82376c), this.f82378f.getAdContentLoader(null, this.f82374a));
    }
}
