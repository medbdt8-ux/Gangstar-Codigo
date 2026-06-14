package v0;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f82790a;

    public b(e eVar) {
        this.f82790a = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f82790a.f82807m) {
            try {
                Intent intent = new Intent();
                intent.setClassName(this.f82790a.f82803i, "com.digitalturbine.ignite.cl.IgniteRemoteService");
                e eVar = this.f82790a;
                Context context = eVar.f82800f;
                if (context != null) {
                    try {
                        context.bindService(intent, eVar, 1);
                    } catch (Throwable th) {
                        Object[] objArr = {th};
                        a1.a aVar = com.digitalturbine.ignite.authenticator.logger.a.f13519b.f13520a;
                        if (aVar != null) {
                            aVar.e("Failed to bind IgniteRemoteService", objArr);
                        }
                        if (th.getMessage() != null && th.getMessage().contains("Too many bind requests")) {
                        } else {
                            com.digitalturbine.ignite.authenticator.events.b.a(com.digitalturbine.ignite.authenticator.events.d.ONE_DT_GENERAL_ERROR, com.digitalturbine.ignite.authenticator.utils.events.a.a(th, com.digitalturbine.ignite.authenticator.events.c.IGNITE_SERVICE_UNAVAILABLE));
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
