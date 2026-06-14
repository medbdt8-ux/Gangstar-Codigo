package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.Context;
import com.ironsource.C3633o4;
import com.ironsource.C3671q8;
import com.ironsource.InterfaceC3717t4;
import com.ironsource.InterfaceC3734u4;
import com.ironsource.InterfaceC3751v4;
import com.ironsource.S7;
import com.ironsource.V4;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.controller.f;
import com.ironsource.sdk.controller.l;
import java.util.Map;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class n implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final S7 f39197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f39198b;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l.a f39199a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f.c f39200b;

        a(l.a aVar, f.c cVar) {
            this.f39199a = aVar;
            this.f39200b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (this.f39199a == null) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("success", false);
                jSONObject.put("reason", n.this.f39198b);
                this.f39199a.a(new f.a(this.f39200b.f(), jSONObject));
            } catch (JSONException e10) {
                C3633o4.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3751v4 f39202a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ V4 f39203b;

        b(InterfaceC3751v4 interfaceC3751v4, V4 v42) {
            this.f39202a = interfaceC3751v4;
            this.f39203b = v42;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f39202a.a(C3671q8.e.RewardedVideo, this.f39203b.h(), n.this.f39198b);
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3751v4 f39205a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ JSONObject f39206b;

        c(InterfaceC3751v4 interfaceC3751v4, JSONObject jSONObject) {
            this.f39205a = interfaceC3751v4;
            this.f39206b = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f39205a.b(this.f39206b.optString("demandSourceName"), n.this.f39198b);
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3734u4 f39208a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ V4 f39209b;

        d(InterfaceC3734u4 interfaceC3734u4, V4 v42) {
            this.f39208a = interfaceC3734u4;
            this.f39209b = v42;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f39208a.a(C3671q8.e.Interstitial, this.f39209b.h(), n.this.f39198b);
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3734u4 f39211a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f39212b;

        e(InterfaceC3734u4 interfaceC3734u4, String str) {
            this.f39211a = interfaceC3734u4;
            this.f39212b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f39211a.a(this.f39212b, n.this.f39198b);
        }
    }

    class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3734u4 f39214a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ V4 f39215b;

        f(InterfaceC3734u4 interfaceC3734u4, V4 v42) {
            this.f39214a = interfaceC3734u4;
            this.f39215b = v42;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f39214a.a(this.f39215b.h(), n.this.f39198b);
        }
    }

    class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3734u4 f39217a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ JSONObject f39218b;

        g(InterfaceC3734u4 interfaceC3734u4, JSONObject jSONObject) {
            this.f39217a = interfaceC3734u4;
            this.f39218b = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f39217a.d(this.f39218b.optString("demandSourceName"), n.this.f39198b);
        }
    }

    class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3734u4 f39220a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ V4 f39221b;

        h(InterfaceC3734u4 interfaceC3734u4, V4 v42) {
            this.f39220a = interfaceC3734u4;
            this.f39221b = v42;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f39220a.d(this.f39221b.h(), n.this.f39198b);
        }
    }

    class i implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3717t4 f39223a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Map f39224b;

        i(InterfaceC3717t4 interfaceC3717t4, Map map) {
            this.f39223a = interfaceC3717t4;
            this.f39224b = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f39223a.c((String) this.f39224b.get("demandSourceName"), n.this.f39198b);
        }
    }

    class j implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3717t4 f39226a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ JSONObject f39227b;

        j(InterfaceC3717t4 interfaceC3717t4, JSONObject jSONObject) {
            this.f39226a = interfaceC3717t4;
            this.f39227b = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f39226a.c(this.f39227b.optString("demandSourceName"), n.this.f39198b);
        }
    }

    n(String str, S7 s72) {
        this.f39197a = s72;
        this.f39198b = str;
    }

    @Override // com.ironsource.sdk.controller.l
    public void b() {
    }

    @Override // com.ironsource.sdk.controller.l
    public void e() {
    }

    @Override // com.ironsource.sdk.controller.l
    public void f() {
    }

    @Override // com.ironsource.sdk.controller.l
    public void g() {
    }

    @Override // com.ironsource.sdk.controller.l
    public C3671q8.c h() {
        return C3671q8.c.Native;
    }

    @Override // com.ironsource.sdk.controller.l
    public void a() {
    }

    @Override // com.ironsource.sdk.controller.l
    public void b(Context context) {
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(Activity activity) {
    }

    @Override // com.ironsource.sdk.controller.l
    public void b(V4 v42) {
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(Context context) {
    }

    @Override // com.ironsource.sdk.controller.l
    public void b(JSONObject jSONObject) {
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(V4 v42) {
    }

    @Override // com.ironsource.sdk.controller.l
    public void b(V4 v42, Map<String, String> map, InterfaceC3734u4 interfaceC3734u4) {
        if (interfaceC3734u4 != null) {
            a(new f(interfaceC3734u4, v42));
        }
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(JSONObject jSONObject) {
    }

    @Override // com.ironsource.sdk.controller.l
    public boolean a(String str) {
        return false;
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(String str, String str2, V4 v42, InterfaceC3751v4 interfaceC3751v4) {
        if (interfaceC3751v4 != null) {
            a(new b(interfaceC3751v4, v42));
        }
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(JSONObject jSONObject, InterfaceC3751v4 interfaceC3751v4) {
        if (interfaceC3751v4 != null) {
            a(new c(interfaceC3751v4, jSONObject));
        }
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(String str, String str2, V4 v42, InterfaceC3734u4 interfaceC3734u4) {
        if (interfaceC3734u4 != null) {
            a(new d(interfaceC3734u4, v42));
        }
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(String str, InterfaceC3734u4 interfaceC3734u4) {
        if (interfaceC3734u4 != null) {
            a(new e(interfaceC3734u4, str));
        }
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(JSONObject jSONObject, InterfaceC3734u4 interfaceC3734u4) {
        if (interfaceC3734u4 != null) {
            a(new g(interfaceC3734u4, jSONObject));
        }
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(V4 v42, Map<String, String> map, InterfaceC3734u4 interfaceC3734u4) {
        if (interfaceC3734u4 != null) {
            a(new h(interfaceC3734u4, v42));
        }
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(String str, String str2, V4 v42, InterfaceC3717t4 interfaceC3717t4) {
        if (interfaceC3717t4 != null) {
            interfaceC3717t4.a(C3671q8.e.Banner, v42.h(), this.f39198b);
        }
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(V4 v42, Map<String, String> map, InterfaceC3717t4 interfaceC3717t4) {
        if (interfaceC3717t4 != null) {
            a(new i(interfaceC3717t4, map));
        }
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(JSONObject jSONObject, InterfaceC3717t4 interfaceC3717t4) {
        if (interfaceC3717t4 != null) {
            a(new j(interfaceC3717t4, jSONObject));
        }
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(f.c cVar, @Nullable l.a aVar) {
        a(new a(aVar, cVar));
    }

    void a(Runnable runnable) {
        S7 s72 = this.f39197a;
        if (s72 != null) {
            s72.c(runnable);
        }
    }
}
