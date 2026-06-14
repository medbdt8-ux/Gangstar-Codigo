package t0;

import android.content.Context;
import v0.e;
import v0.f;
import v0.h;

/* JADX INFO: loaded from: classes4.dex */
public class a implements y0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f82585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f82586b;

    public a(a1.a aVar, com.digitalturbine.ignite.authenticator.events.a aVar2) {
        com.digitalturbine.ignite.authenticator.logger.a.f13519b.f13520a = aVar;
        com.digitalturbine.ignite.authenticator.events.b.f13500b.f13501a = aVar2;
    }

    public void authenticate() {
        c1.c.f5043a.execute(new b(this));
    }

    public void destroy() {
        this.f82586b = null;
        this.f82585a.destroy();
    }

    public String getOdt() {
        c cVar = this.f82586b;
        return cVar != null ? cVar.f82588a : "";
    }

    public boolean isAuthenticated() {
        return this.f82585a.h();
    }

    public boolean isConnected() {
        return this.f82585a.a();
    }

    @Override // y0.b
    public void onCredentialsRequestFailed(String str) {
        this.f82585a.onCredentialsRequestFailed(str);
    }

    @Override // y0.b
    public void onCredentialsRequestSuccess(String str, String str2) {
        this.f82585a.onCredentialsRequestSuccess(str, str2);
    }

    public a(Context context, a1.a aVar, boolean z10, y0.a aVar2) {
        this(aVar, null);
        this.f82585a = new h(new e(context), false, z10, aVar2, this);
    }
}
