package v0;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.digitalturbine.ignite.cl.aidl.IIgniteServiceAPI;

/* JADX INFO: loaded from: classes4.dex */
public interface a extends ServiceConnection, y0.b {
    void a(ComponentName componentName, IBinder iBinder);

    void a(String str);

    void a(a aVar);

    boolean a();

    void b();

    void b(String str);

    void b(a aVar);

    void c(String str);

    boolean c();

    String d();

    void destroy();

    String e();

    boolean f();

    Context g();

    boolean h();

    String i();

    boolean j();

    IIgniteServiceAPI k();

    void l();

    @Override // y0.b
    /* synthetic */ void onCredentialsRequestFailed(String str);

    @Override // y0.b
    /* synthetic */ void onCredentialsRequestSuccess(String str, String str2);
}
