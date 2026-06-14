package com.ironsource;

import android.os.Handler;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.g5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3497g5 implements InterfaceC3822z7 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f37189e = 5;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static C3497g5 f37190f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HandlerC3480f5 f37191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JSONObject f37192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Thread f37193c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f37194d;

    private C3497g5(String str, S7 s72, JSONObject jSONObject) {
        this.f37194d = str;
        this.f37191a = new HandlerC3480f5(s72.a());
        this.f37192b = jSONObject;
        IronSourceStorageUtils.deleteFolder(b());
        IronSourceStorageUtils.makeDir(b());
    }

    public static synchronized C3497g5 a(String str, S7 s72, JSONObject jSONObject) {
        try {
            if (f37190f == null) {
                f37190f = new C3497g5(str, s72, jSONObject);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f37190f;
    }

    private Thread b(C3823z8 c3823z8, String str, int i10, int i11, Handler handler) {
        if (i10 <= 0) {
            i10 = this.f37192b.optInt("connectionTimeout", 5);
        }
        if (i11 <= 0) {
            i11 = this.f37192b.optInt("readTimeout", 5);
        }
        boolean zOptBoolean = this.f37192b.optBoolean(C3445d4.H, false);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        return a(new C3446d5(c3823z8, str, (int) timeUnit.toMillis(i10), (int) timeUnit.toMillis(i11), zOptBoolean, b()), handler);
    }

    public boolean c() {
        Thread thread = this.f37193c;
        return thread != null && thread.isAlive();
    }

    public synchronized void d() {
        f37190f = null;
        HandlerC3480f5 handlerC3480f5 = this.f37191a;
        if (handlerC3480f5 != null) {
            handlerC3480f5.a();
            this.f37191a = null;
        }
    }

    @Override // com.ironsource.InterfaceC3822z7
    public void a(Lc lc2) {
        this.f37191a.a(lc2);
    }

    private Thread a(C3446d5 c3446d5, Handler handler) {
        return new Thread(new Cif(c3446d5, handler));
    }

    @Override // com.ironsource.InterfaceC3822z7
    public void a(C3823z8 c3823z8, String str, int i10, int i11, Handler handler) {
        b(c3823z8, str, i10, i11, handler).start();
    }

    private String b() {
        return IronSourceStorageUtils.buildAbsolutePathToDirInCache(this.f37194d, C3445d4.D);
    }

    @Override // com.ironsource.InterfaceC3822z7
    public void a(C3823z8 c3823z8, String str, int i10, int i11) {
        b(c3823z8, str, i10, i11, this.f37191a).start();
    }

    @Override // com.ironsource.InterfaceC3822z7
    public void a(C3823z8 c3823z8, String str) {
        int iOptInt = this.f37192b.optInt("connectionTimeout", 5);
        int iOptInt2 = this.f37192b.optInt("readTimeout", 5);
        boolean zOptBoolean = this.f37192b.optBoolean(C3445d4.H, false);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Thread threadA = a(new C3446d5(c3823z8, str, (int) timeUnit.toMillis(iOptInt), (int) timeUnit.toMillis(iOptInt2), zOptBoolean, b()), this.f37191a);
        this.f37193c = threadA;
        threadA.start();
    }

    public String a() {
        return this.f37194d;
    }
}
