package com.ironsource;

import android.app.ActivityManager;
import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class U9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    R6 f35853a = new R6();

    class a extends AbstractRunnableC3403ae {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ EnumC3573ke f35854b;

        a(EnumC3573ke enumC3573ke) {
            this.f35854b = enumC3573ke;
        }

        @Override // com.ironsource.AbstractRunnableC3403ae
        public void a() {
            U9.this.f35853a.a(N6.f35398g0, new JSONArray().put(this.f35854b.b()));
        }
    }

    public void a(JSONObject jSONObject) {
        this.f35853a.a(N6.f35439u, (Object) jSONObject);
    }

    public void b(JSONObject jSONObject) {
        this.f35853a.a(N6.f35396f1, (Object) jSONObject);
    }

    public void c(String str) {
        this.f35853a.a(N6.K0, str);
    }

    public void d(String str) {
        this.f35853a.a(N6.M0, str);
    }

    public void e(String str) {
        this.f35853a.a(com.ironsource.mediationsdk.metadata.a.f38147i, str);
    }

    public void f(String str) {
        this.f35853a.a(N6.f35381a1, str);
    }

    public void g(String str) {
        this.f35853a.a(N6.A, str);
    }

    public void h(String str) {
        this.f35853a.a("sid", str);
    }

    public void i(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f35853a.a(N6.f35392e0, str);
    }

    public void a(boolean z10) {
        this.f35853a.a(N6.R0, Boolean.valueOf(z10));
    }

    public void b(boolean z10) {
        this.f35853a.a("gpi", Boolean.valueOf(z10));
    }

    public void c(int i10) {
        this.f35853a.a(N6.f35395f0, Integer.valueOf(i10));
    }

    public void a(Context context) {
        this.f35853a.a(context);
    }

    public void b(int i10) {
        if (i10 >= 0) {
            this.f35853a.a(N6.T0, Integer.valueOf(i10));
        }
    }

    public void a(Boolean bool) {
        this.f35853a.a(N6.U0, bool);
    }

    public void b(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f35853a.a(N6.D1, str);
    }

    public void a(EnumC3573ke enumC3573ke) {
        new Thread(new a(enumC3573ke)).start();
    }

    public void b(Context context) {
        InterfaceC3805y7 interfaceC3805y7I = Ib.U().i();
        ActivityManager.MemoryInfo memoryInfoN = interfaceC3805y7I.n(context);
        this.f35853a.a(N6.f35445w, interfaceC3805y7I.c(memoryInfoN));
        this.f35853a.a(N6.f35448x, interfaceC3805y7I.b(memoryInfoN));
    }

    public void a(@NotNull R7 r72) {
        try {
            HashMap map = new HashMap();
            map.put(N6.E, r72.a());
            map.put(N6.D, r72.b());
            map.put(N6.V, r72.c());
            this.f35853a.a(map);
        } catch (Exception e10) {
            C3633o4.d().a(e10);
        }
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f35853a.a("abt", str);
    }

    public void a(int i10) {
        this.f35853a.a(N6.f35407j0, Integer.valueOf(i10));
    }
}
