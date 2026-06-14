package t0;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import v0.h;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements z0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b1.a f82590a = new b1.a(this);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f82591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public v0.a f82592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h f82593d;

    public d(Context context, v0.a aVar, h hVar) {
        this.f82591b = context.getApplicationContext();
        this.f82592c = aVar;
        this.f82593d = hVar;
    }

    public final void a() {
        b1.a aVar;
        com.digitalturbine.ignite.authenticator.logger.a.a("%s : start", "OneDTPropertyWatchdog");
        Context context = this.f82591b;
        if (context == null || (aVar = this.f82590a) == null || aVar.f4878b) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter("com.dt.ignite.service.action.PROPERTY_CHANGED");
        if (Build.VERSION.SDK_INT >= 33) {
            context.registerReceiver(aVar, intentFilter, 4);
        } else {
            context.registerReceiver(aVar, intentFilter);
        }
        this.f82590a.f4878b = true;
    }
}
