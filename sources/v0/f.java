package v0;

import android.content.ComponentName;
import android.content.Context;
import android.os.IBinder;
import com.digitalturbine.ignite.cl.aidl.IIgniteServiceAPI;

/* JADX INFO: loaded from: classes4.dex */
public abstract class f implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f82813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public y0.a f82814b;

    public f(a aVar, y0.a aVar2) {
        this.f82813a = aVar;
        this.f82814b = aVar2;
        aVar.b(this);
        aVar.a(this);
    }

    @Override // v0.a
    public boolean a() {
        return this.f82813a.a();
    }

    @Override // v0.a
    public void b() {
        this.f82813a.b();
    }

    @Override // v0.a
    public boolean c() {
        return this.f82813a.c();
    }

    @Override // v0.a
    public String d() {
        return null;
    }

    @Override // v0.a
    public void destroy() {
        this.f82814b = null;
        this.f82813a.destroy();
    }

    @Override // v0.a
    public final String e() {
        return this.f82813a.e();
    }

    @Override // v0.a
    public boolean f() {
        return this.f82813a.f();
    }

    @Override // v0.a
    public Context g() {
        return this.f82813a.g();
    }

    @Override // v0.a
    public boolean h() {
        return this.f82813a.h();
    }

    @Override // v0.a
    public String i() {
        return null;
    }

    @Override // v0.a
    public boolean j() {
        return false;
    }

    @Override // v0.a
    public IIgniteServiceAPI k() {
        return this.f82813a.k();
    }

    @Override // v0.a
    public void l() {
        this.f82813a.l();
    }

    @Override // v0.a, y0.b
    public void onCredentialsRequestFailed(String str) {
        this.f82813a.onCredentialsRequestFailed(str);
    }

    @Override // v0.a, y0.b
    public void onCredentialsRequestSuccess(String str, String str2) {
        this.f82813a.onCredentialsRequestSuccess(str, str2);
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f82813a.onServiceConnected(componentName, iBinder);
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.f82813a.onServiceDisconnected(componentName);
    }

    @Override // v0.a
    public void a(String str) {
        y0.a aVar = this.f82814b;
        if (aVar != null) {
            aVar.onIgniteServiceAuthenticationFailed(str);
        }
    }

    @Override // v0.a
    public void b(String str) {
        y0.a aVar = this.f82814b;
        if (aVar != null) {
            aVar.onIgniteServiceConnectionFailed(str);
        }
    }

    @Override // v0.a
    public void c(String str) {
        y0.a aVar = this.f82814b;
        if (aVar != null) {
            aVar.onIgniteServiceAuthenticated(str);
        }
    }

    @Override // v0.a
    public void a(ComponentName componentName, IBinder iBinder) {
        y0.a aVar = this.f82814b;
        if (aVar != null) {
            aVar.onIgniteServiceConnected(componentName, iBinder);
        }
    }

    @Override // v0.a
    public final void b(a aVar) {
        this.f82813a.b(aVar);
    }

    @Override // v0.a
    public final void a(a aVar) {
        this.f82813a.a(aVar);
    }
}
