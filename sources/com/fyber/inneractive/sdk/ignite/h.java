package com.fyber.inneractive.sdk.ignite;

import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import com.digitalturbine.ignite.cl.aidl.IIgniteServiceAPI;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.network.a1;
import com.fyber.inneractive.sdk.network.t;
import com.fyber.inneractive.sdk.network.w;
import com.fyber.inneractive.sdk.util.IAlog;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class h implements y0.b, y0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f16002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public IIgniteServiceAPI f16003b;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f16012k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f16013l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public d f16014m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public z0.a f16015n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public com.fyber.inneractive.sdk.config.global.r f16016o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public l f16017p;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f16004c = new Bundle();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f16006e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f16007f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f16008g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CopyOnWriteArrayList f16009h = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f16010i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f16011j = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f16005d = new i(new e(this));

    public final void a(com.fyber.inneractive.sdk.config.global.r rVar) {
        this.f16016o = rVar;
        if (TextUtils.isEmpty(this.f16013l)) {
            return;
        }
        IAlog.a("%s : Ignite installed will init IgniteManager", "IgniteAdapter");
        com.fyber.inneractive.sdk.config.global.features.i iVar = (com.fyber.inneractive.sdk.config.global.features.i) rVar.a(com.fyber.inneractive.sdk.config.global.features.i.class);
        IAlog.a("%s : initializing ignite features", "IgniteAdapter");
        Boolean boolC = iVar.c("odt");
        this.f16006e = boolC != null ? boolC.booleanValue() : false;
        Boolean boolC2 = iVar.c("flow");
        this.f16007f = boolC2 != null ? boolC2.booleanValue() : false;
        Boolean boolC3 = iVar.c("updates");
        this.f16008g = boolC3 != null ? boolC3.booleanValue() : false;
        Context context = this.f16002a;
        if (context != null) {
            boolean z10 = this.f16006e;
            if (z10 || this.f16007f) {
                if (this.f16017p == null) {
                    this.f16011j = false;
                    l lVar = new l(context, new k(), new com.fyber.inneractive.sdk.ignite.events.wrappers.a(), z10, this.f16007f, this.f16008g, this);
                    this.f16017p = lVar;
                    lVar.authenticate();
                }
                this.f16012k = TimeUnit.SECONDS.toMillis(IAConfigManager.O.f15252w.f15422a.f15418b.a("igniteInstallTimeOutInSeconds", 15, 1));
            }
        }
    }

    public final void m() {
        d dVar = this.f16014m;
        if (dVar != null) {
            com.fyber.inneractive.sdk.util.r.f18828b.removeCallbacks(dVar);
            this.f16014m = null;
        }
    }

    public final boolean n() {
        l lVar = this.f16017p;
        return lVar != null && lVar.isConnected() && this.f16017p.isAuthenticated();
    }

    public final boolean o() {
        l lVar = this.f16017p;
        return lVar == null || lVar.f82585a.f();
    }

    @Override // y0.b
    public final void onCredentialsRequestFailed(String str) {
        l lVar = this.f16017p;
        if (lVar != null) {
            lVar.onCredentialsRequestFailed(str);
        }
    }

    @Override // y0.b
    public final void onCredentialsRequestSuccess(String str, String str2) {
        l lVar = this.f16017p;
        if (lVar != null) {
            lVar.onCredentialsRequestSuccess(str, str2);
        }
    }

    @Override // y0.a
    public final void onIgniteServiceAuthenticated(String str) {
        this.f16004c.putString("clientToken", str);
        IAlog.a("IgniteAdapter: onIgniteServiceAuthenticated", new Object[0]);
        z0.a aVar = this.f16015n;
        if (aVar != null) {
            aVar.a();
            this.f16015n = null;
        }
    }

    @Override // y0.a
    public final void onIgniteServiceAuthenticationFailed(String str) {
        this.f16003b = null;
        a(j.FAILED_TO_AUTHENTICATE, str);
        IAlog.a("IgniteAdapter: onIgniteServiceAuthenticationFailed : error : %s", str);
        z0.a aVar = this.f16015n;
        if (aVar != null) {
            aVar.a(str);
            this.f16015n = null;
        }
    }

    @Override // y0.a
    public final void onIgniteServiceConnected(ComponentName componentName, IBinder iBinder) {
        String str;
        Context context;
        IAlog.a("IgniteAdapter: onIgniteServiceConnected", new Object[0]);
        this.f16013l = componentName.getPackageName();
        this.f16003b = IIgniteServiceAPI.Stub.asInterface(iBinder);
        if (this.f16011j) {
            l lVar = this.f16017p;
            if (lVar != null) {
                lVar.authenticate();
                return;
            }
            return;
        }
        this.f16011j = true;
        byte[] byteArray = null;
        try {
            o oVarNewBuilder = IgniteRequestOuterClass$IgniteRequest.newBuilder();
            String str2 = IAConfigManager.O.f15232c;
            oVarNewBuilder.c();
            ((IgniteRequestOuterClass$IgniteRequest) oVarNewBuilder.f18507b).setAppId(str2);
            String packageName = com.fyber.inneractive.sdk.util.o.f18820a.getPackageName();
            oVarNewBuilder.c();
            ((IgniteRequestOuterClass$IgniteRequest) oVarNewBuilder.f18507b).setBundle(packageName);
            String version = InneractiveAdManager.getVersion();
            oVarNewBuilder.c();
            ((IgniteRequestOuterClass$IgniteRequest) oVarNewBuilder.f18507b).setSdkVersion(version);
            String str3 = this.f16013l;
            oVarNewBuilder.c();
            ((IgniteRequestOuterClass$IgniteRequest) oVarNewBuilder.f18507b).setIgnitePackageName(str3);
            if (TextUtils.isEmpty(this.f16013l) || (context = this.f16002a) == null) {
                str = null;
                oVarNewBuilder.c();
                ((IgniteRequestOuterClass$IgniteRequest) oVarNewBuilder.f18507b).setIgniteVersionName(str);
                String strA = com.fyber.inneractive.sdk.util.o.a(this.f16002a);
                oVarNewBuilder.c();
                ((IgniteRequestOuterClass$IgniteRequest) oVarNewBuilder.f18507b).setAppSignature(strA);
                byteArray = ((IgniteRequestOuterClass$IgniteRequest) oVarNewBuilder.a()).toByteArray();
            } else {
                try {
                    str = context.getPackageManager().getPackageInfo(this.f16013l, 0).versionName;
                } catch (Exception unused) {
                    IAlog.a("Failed to resolve ignite version", new Object[0]);
                    str = null;
                }
                oVarNewBuilder.c();
                ((IgniteRequestOuterClass$IgniteRequest) oVarNewBuilder.f18507b).setIgniteVersionName(str);
                String strA2 = com.fyber.inneractive.sdk.util.o.a(this.f16002a);
                oVarNewBuilder.c();
                ((IgniteRequestOuterClass$IgniteRequest) oVarNewBuilder.f18507b).setAppSignature(strA2);
                byteArray = ((IgniteRequestOuterClass$IgniteRequest) oVarNewBuilder.a()).toByteArray();
            }
        } catch (Throwable unused2) {
            IAlog.a("Failed to build ignite request", new Object[0]);
        }
        if (byteArray != null) {
            IAConfigManager.O.f15248s.a(new a1(new b(this), byteArray, this.f16016o));
        }
    }

    @Override // y0.a
    public final void onIgniteServiceConnectionFailed(String str) {
        IAlog.a("IgniteAdapter: onIgniteServiceConnectionFailed : error : %s", str);
        a(j.FAILED_TO_BIND_SERVICE, str);
    }

    @Override // y0.a
    public final void onOdtUnsupported() {
        l lVar;
        IAlog.f("%s: onOdtUnsupported : unsupported ignite version", "IgniteAdapter");
        if (this.f16007f || (lVar = this.f16017p) == null) {
            return;
        }
        lVar.destroy();
        this.f16017p = null;
    }

    public final void a(j jVar, String str) {
        if (this.f16010i) {
            return;
        }
        this.f16010i = true;
        t tVar = t.IGNITE_FLOW_FAILED_TO_START;
        w wVar = new w((com.fyber.inneractive.sdk.response.e) null);
        wVar.f16349b = tVar;
        wVar.f16348a = null;
        wVar.f16351d = null;
        JSONObject jSONObject = new JSONObject();
        String strA = jVar.a();
        try {
            jSONObject.put("error_code", strA);
        } catch (Exception unused) {
            IAlog.f("Got exception adding param to json object: %s, %s", "error_code", strA);
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                jSONObject.put("message", str);
            } catch (Exception unused2) {
                IAlog.f("Got exception adding param to json object: %s, %s", "message", str);
            }
        }
        wVar.f16353f.put(jSONObject);
        wVar.a((String) null);
    }

    public final void a(z0.a aVar) {
        IAlog.a("IgniteAdapter : reconnectIgnite : with callback : " + aVar, new Object[0]);
        this.f16015n = aVar;
        l lVar = this.f16017p;
        if (lVar != null) {
            lVar.authenticate();
        }
    }

    public final void a(String str, g gVar) {
        String strA;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        IAlog.a("Starting install timeout with %d", Long.valueOf(this.f16012k));
        d dVar = new d(this);
        this.f16014m = dVar;
        com.fyber.inneractive.sdk.util.r.f18828b.postDelayed(dVar, this.f16012k);
        if (n() && !o() && this.f16003b != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, str);
                jSONObject.put("data", jSONObject2);
                IIgniteServiceAPI iIgniteServiceAPI = this.f16003b;
                String string = jSONObject.toString();
                Bundle bundle = this.f16004c;
                Bundle bundle2 = new Bundle();
                i iVar = this.f16005d;
                c cVar = new c(this, gVar);
                iVar.getClass();
                iIgniteServiceAPI.install(string, bundle, bundle2, new s((e) iVar.f16018a, cVar));
                return;
            } catch (Exception unused) {
                IAlog.a("Failed to install app", new Object[0]);
                return;
            }
        }
        for (r rVar : this.f16009h) {
            if (rVar != null) {
                if (o()) {
                    strA = j.SESSION_EXPIRED.a();
                } else {
                    strA = j.NOT_CONNECTED.a();
                }
                rVar.a((String) null, strA, (String) null);
            }
        }
    }
}
