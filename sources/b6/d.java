package b6;

/* JADX INFO: loaded from: classes8.dex */
public class d implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.unity3d.scar.adapter.common.a f4903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private g f4904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f f4905c;

    public d(com.unity3d.scar.adapter.common.a aVar, f fVar) {
        this(aVar, null, fVar);
    }

    @Override // b6.a
    public void onFailure(String str) {
        this.f4905c.setErrorMessage(str);
        this.f4903a.leave();
    }

    @Override // b6.a
    public void onSuccess(String str, String str2, Object obj) {
        this.f4905c.addToSignalsMap(str, str2);
        g gVar = this.f4904b;
        if (gVar != null) {
            gVar.put(str, obj);
        }
        this.f4903a.leave();
    }

    public d(com.unity3d.scar.adapter.common.a aVar, g gVar, f fVar) {
        this.f4903a = aVar;
        this.f4904b = gVar;
        this.f4905c = fVar;
    }
}
