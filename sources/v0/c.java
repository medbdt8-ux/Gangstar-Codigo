package v0;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Runnable f82791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f82792b;

    public c(e eVar, d dVar) {
        this.f82792b = eVar;
        this.f82791a = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w0.a aVarA;
        e eVar = this.f82792b;
        if (eVar.a()) {
            try {
                aVarA = com.digitalturbine.ignite.authenticator.parsers.a.a(new JSONObject(eVar.f82805k.version()));
            } catch (Exception e10) {
                com.digitalturbine.ignite.authenticator.events.b.a(com.digitalturbine.ignite.authenticator.events.d.ONE_DT_GENERAL_ERROR, e10);
                com.digitalturbine.ignite.authenticator.logger.a.b("%s: resolveIgniteServiceVersion : unable to resolve version : %s", "IgniteAuthenticationComponent", e10.toString());
                aVarA = new w0.a(false, "");
            }
        } else {
            aVarA = new w0.a(false, "");
        }
        eVar.f82804j = aVarA;
        c1.c.f5044b.post(this.f82791a);
    }
}
