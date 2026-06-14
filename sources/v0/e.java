package v0;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Base64;
import com.digitalturbine.ignite.cl.aidl.IIgniteServiceAPI;
import com.facebook.AuthenticationTokenClaims;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Context f82800f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f82801g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f82802h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f82803i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public w0.a f82804j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public IIgniteServiceAPI f82805k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public a f82809o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public a f82810p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f82796a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f82797b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f82798c = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f82799e = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Bundle f82806l = new Bundle();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object f82807m = new Object();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f82811q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final b f82812r = new b(this);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final u0.a f82808n = new u0.a(this);

    public e(Context context) {
        String str = null;
        this.f82800f = context.getApplicationContext();
        Intent intent = new Intent("com.digitalturbine.ignite.cl.IgniteRemoteService");
        Context context2 = this.f82800f;
        if (context2 != null) {
            List<ResolveInfo> listQueryIntentServices = context2.getPackageManager().queryIntentServices(intent, 0);
            if (listQueryIntentServices.size() > 0) {
                str = listQueryIntentServices.get(0).serviceInfo.packageName;
            }
        }
        this.f82803i = str;
        this.f82804j = new w0.a(false, "");
    }

    @Override // v0.a
    public final boolean a() {
        IIgniteServiceAPI iIgniteServiceAPI;
        return this.f82799e && (iIgniteServiceAPI = this.f82805k) != null && iIgniteServiceAPI.asBinder().isBinderAlive();
    }

    @Override // v0.a
    public final void b() {
        if (TextUtils.isEmpty(this.f82803i)) {
            com.digitalturbine.ignite.authenticator.logger.a.b("%s : unable to authenticate - there is no ignite on the device", "IgniteAuthenticationComponent");
            return;
        }
        if (!a()) {
            c1.c.f5043a.execute(this.f82812r);
        } else {
            if (!this.f82796a || f()) {
                m();
                return;
            }
            Object[] objArr = {"IgniteAuthenticationComponent"};
            a1.a aVar = com.digitalturbine.ignite.authenticator.logger.a.f13519b.f13520a;
            if (aVar != null) {
                aVar.i("%s : already authenticated", objArr);
            }
        }
    }

    @Override // v0.a
    public final void c(String str) {
        String str2;
        com.digitalturbine.ignite.authenticator.logger.a.a("%s: onAuthenticationSuccess", "IgniteAuthenticationComponent");
        this.f82797b = false;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f82811q = str;
        this.f82806l.putString("clientToken", str);
        this.f82796a = true;
        String str3 = "";
        if (TextUtils.isEmpty(str)) {
            str2 = "";
        } else {
            try {
                str2 = new String(Base64.decode(str.split("\\.")[1], 8), "UTF-8");
            } catch (Exception e10) {
                com.digitalturbine.ignite.authenticator.logger.a.b("%s : decodeJwtBody : %s", "JwtUtil", e10.toString());
                str2 = "";
            }
        }
        if (!str2.isEmpty()) {
            try {
                long jOptLong = new JSONObject(str2).optLong(AuthenticationTokenClaims.JSON_KEY_EXP);
                this.f82798c = jOptLong;
                long millis = TimeUnit.SECONDS.toMillis(jOptLong);
                try {
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(millis);
                    str3 = simpleDateFormat.format(calendar.getTime());
                } catch (Exception unused) {
                }
                com.digitalturbine.ignite.authenticator.logger.a.a("%s : Ignite session will exp in: %s", "IgniteAuthenticationComponent", str3);
            } catch (Exception e11) {
                com.digitalturbine.ignite.authenticator.events.b.a(com.digitalturbine.ignite.authenticator.events.d.ONE_DT_GENERAL_ERROR, e11);
                com.digitalturbine.ignite.authenticator.logger.a.b("%s: resolveSessionExpiryTime : unable resolve session expiration : %s", "IgniteAuthenticationComponent", e11.toString());
            }
        }
        a aVar = this.f82809o;
        if (aVar != null) {
            aVar.c(str);
        }
    }

    @Override // v0.a
    public final String d() {
        return this.f82803i;
    }

    @Override // v0.a
    public final void destroy() {
        if (this.f82800f != null && a()) {
            this.f82800f.unbindService(this);
            this.f82800f = null;
        }
        this.f82810p = null;
        this.f82809o = null;
        this.f82805k = null;
    }

    @Override // v0.a
    public final String e() {
        return this.f82811q;
    }

    @Override // v0.a
    public final boolean f() {
        return this.f82798c > 0 && TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis()) > this.f82798c;
    }

    @Override // v0.a
    public final Context g() {
        return this.f82800f;
    }

    @Override // v0.a
    public final boolean h() {
        return this.f82796a;
    }

    @Override // v0.a
    public final String i() {
        return this.f82804j.f83022a;
    }

    @Override // v0.a
    public final boolean j() {
        return this.f82804j.f83023b;
    }

    @Override // v0.a
    public final IIgniteServiceAPI k() {
        return this.f82805k;
    }

    @Override // v0.a
    public final void l() {
        b();
    }

    public final void m() {
        if (a()) {
            String str = this.f82801g;
            String str2 = this.f82802h;
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || this.f82797b) {
                return;
            }
            if ((f() || !this.f82796a) && this.f82805k != null) {
                try {
                    this.f82797b = true;
                    this.f82806l.putInt("sdkFlowTypeKey", 1);
                    this.f82805k.authenticate(this.f82801g, this.f82802h, this.f82806l, this.f82808n);
                } catch (RemoteException e10) {
                    this.f82797b = false;
                    com.digitalturbine.ignite.authenticator.events.b.a(com.digitalturbine.ignite.authenticator.events.d.ONE_DT_AUTHENTICATION_ERROR, e10);
                    com.digitalturbine.ignite.authenticator.logger.a.b("%s: startAuthenticationProcess: unable to start authentication : %s", "IgniteAuthenticationComponent", e10.toString());
                }
            }
        }
    }

    @Override // v0.a, y0.b
    public final void onCredentialsRequestFailed(String str) {
        com.digitalturbine.ignite.authenticator.logger.a.b("%s: onCredentialsRequestFailed: %s", "IgniteAuthenticationComponent", str);
        b(str);
    }

    @Override // v0.a, y0.b
    public final void onCredentialsRequestSuccess(String str, String str2) {
        this.f82801g = str;
        this.f82802h = str2;
        m();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        com.digitalturbine.ignite.authenticator.logger.a.a("%s : onIgniteConnected", "IgniteAuthenticationComponent");
        this.f82805k = IIgniteServiceAPI.Stub.asInterface(iBinder);
        this.f82799e = true;
        c1.c.f5043a.execute(new c(this, new d(this, componentName, iBinder)));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f82799e = false;
        this.f82798c = 0L;
        b("Service : " + (componentName != null ? componentName.getClassName() : "Ignite") + " disconnected");
    }

    @Override // v0.a
    public final void a(String str) {
        com.digitalturbine.ignite.authenticator.logger.a.b("%s : onAuthenticationFailed : %s", "IgniteAuthenticationComponent", str);
        this.f82797b = false;
        a aVar = this.f82809o;
        if (aVar != null) {
            aVar.a(str);
        }
    }

    @Override // v0.a
    public final void a(ComponentName componentName, IBinder iBinder) {
        a aVar = this.f82810p;
        if (aVar != null) {
            aVar.a(componentName, iBinder);
        }
    }

    @Override // v0.a
    public final void a(a aVar) {
        this.f82809o = aVar;
    }

    @Override // v0.a
    public final void b(String str) {
        com.digitalturbine.ignite.authenticator.logger.a.b("%s : onIgniteFailedToConnect : %s", "IgniteAuthenticationComponent", str);
        a aVar = this.f82810p;
        if (aVar != null) {
            aVar.b(str);
        }
    }

    @Override // v0.a
    public final void b(a aVar) {
        this.f82810p = aVar;
    }

    @Override // v0.a
    public final boolean c() {
        return f() || !a();
    }
}
