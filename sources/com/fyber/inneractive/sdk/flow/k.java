package com.fyber.inneractive.sdk.flow;

import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.external.InneractiveInfrastructureError;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.Arrays;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public abstract class k implements com.fyber.inneractive.sdk.interfaces.c, com.fyber.inneractive.sdk.interfaces.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InneractiveAdRequest f15685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.fyber.inneractive.sdk.response.e f15686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public x f15687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.fyber.inneractive.sdk.interfaces.a f15688d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.fyber.inneractive.sdk.interfaces.b f15689e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.fyber.inneractive.sdk.config.r0 f15690f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.fyber.inneractive.sdk.config.global.r f15691g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.fyber.inneractive.sdk.network.timeouts.content.a f15694j;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f15692h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f15693i = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final j f15696l = new j(this);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public d f15695k = new d(this);

    public final void a(InneractiveAdRequest inneractiveAdRequest, com.fyber.inneractive.sdk.response.e eVar, com.fyber.inneractive.sdk.config.global.r rVar, com.fyber.inneractive.sdk.interfaces.a aVar, com.fyber.inneractive.sdk.interfaces.b bVar) {
        this.f15685a = inneractiveAdRequest;
        this.f15686b = eVar;
        this.f15688d = aVar;
        this.f15689e = bVar;
        this.f15695k = new d(this);
        this.f15691g = rVar;
        UnitDisplayType unitDisplayType = eVar.f18668p;
        this.f15694j = new com.fyber.inneractive.sdk.network.timeouts.content.a((unitDisplayType == UnitDisplayType.INTERSTITIAL || unitDisplayType == UnitDisplayType.REWARDED || unitDisplayType == UnitDisplayType.NATIVE) ? unitDisplayType.name().toLowerCase(Locale.US) : UnitDisplayType.BANNER.name().toLowerCase(Locale.US), com.fyber.inneractive.sdk.response.a.a(eVar.f18659g) == com.fyber.inneractive.sdk.response.a.RETURNED_ADTYPE_VAST ? "video" : "display", (int) eVar.K, eVar.D, IAConfigManager.O.f15241l, this.f15691g);
        if (this.f15685a == null) {
            this.f15690f = com.fyber.inneractive.sdk.config.a.a(eVar.f18667o);
        }
        try {
            i();
        } catch (Throwable th) {
            IAlog.f("Failed to start ContentLoader", IAlog.a(this));
            com.fyber.inneractive.sdk.network.z.a(th, inneractiveAdRequest, eVar);
            this.f15695k.a();
            b(new InneractiveInfrastructureError(InneractiveErrorCode.SDK_INTERNAL_ERROR, i.CONTENT_LOADER_START_FAILED));
        }
    }

    @Override // com.fyber.inneractive.sdk.interfaces.b
    public final void b() {
        String strA = IAlog.a(this);
        Integer numValueOf = Integer.valueOf(this.f15693i - 1);
        int i10 = this.f15693i - 1;
        com.fyber.inneractive.sdk.network.timeouts.content.a aVar = this.f15694j;
        if (aVar != null) {
            if (aVar.f16327g) {
                i10 = aVar.f16321a - i10;
            }
            i = (i10 == aVar.f16321a ? aVar.f16328h : 0) + (aVar.f16322b * i10) + aVar.f16324d;
        }
        IAlog.a("%s : IAAdContentLoaderImpl : onRetry() attempt: %d timeout: %d", strA, numValueOf, Integer.valueOf(i));
        com.fyber.inneractive.sdk.interfaces.b bVar = this.f15689e;
        if (bVar != null) {
            bVar.b();
        }
        i();
    }

    public void c() {
        g();
    }

    @Override // com.fyber.inneractive.sdk.interfaces.c
    public abstract void cancel();

    public InneractiveInfrastructureError d() {
        i iVar = i.WEBVIEW_LOAD_TIMEOUT;
        com.fyber.inneractive.sdk.response.e eVar = this.f15686b;
        if ("video".equalsIgnoreCase((eVar == null || com.fyber.inneractive.sdk.response.a.a(eVar.f18659g) != com.fyber.inneractive.sdk.response.a.RETURNED_ADTYPE_VAST) ? "display" : "video")) {
            iVar = i.VIDEO_AD_LOAD_TIMEOUT;
        }
        return new InneractiveInfrastructureError(InneractiveErrorCode.LOAD_TIMEOUT, iVar);
    }

    public abstract String e();

    public final com.fyber.inneractive.sdk.config.s0 f() {
        InneractiveAdRequest inneractiveAdRequest = this.f15685a;
        return inneractiveAdRequest == null ? this.f15690f : inneractiveAdRequest.getSelectedUnitConfig();
    }

    public final void g() {
        String str;
        this.f15695k.a();
        InneractiveAdRequest inneractiveAdRequest = this.f15685a;
        if (inneractiveAdRequest != null) {
            str = inneractiveAdRequest.f15923b;
        } else {
            com.fyber.inneractive.sdk.response.e eVar = this.f15686b;
            if (eVar == null || (str = eVar.B) == null) {
                str = null;
            }
        }
        com.fyber.inneractive.sdk.metrics.d.f16071d.a(str).i();
        x xVar = this.f15687c;
        if (xVar != null) {
            xVar.a(str);
        }
        com.fyber.inneractive.sdk.interfaces.a aVar = this.f15688d;
        if (aVar != null) {
            aVar.a(this.f15685a);
        }
    }

    public abstract void h();

    public final void i() {
        int i10 = this.f15693i;
        this.f15693i = i10 + 1;
        com.fyber.inneractive.sdk.network.timeouts.content.a aVar = this.f15694j;
        if (aVar != null) {
            if (aVar.f16327g) {
                i10 = aVar.f16321a - i10;
            }
            i = (i10 == aVar.f16321a ? aVar.f16328h : 0) + (aVar.f16322b * i10) + aVar.f16324d;
        }
        IAlog.a("%s : IAAdContentLoaderImpl : Start timeout: %d, attempt number: %d", IAlog.a(this), Integer.valueOf(i), Integer.valueOf(this.f15693i - 1));
        d dVar = this.f15695k;
        if (dVar.f15569a == null) {
            HandlerThread handlerThread = new HandlerThread("TimeoutHandlerThread");
            handlerThread.start();
            dVar.f15569a = new Handler(handlerThread.getLooper());
        }
        dVar.f15569a.postDelayed(dVar.f15572d, i);
        h();
    }

    public final void b(InneractiveInfrastructureError inneractiveInfrastructureError) {
        String string;
        IAlog.a("%s : IAAdContentLoaderImpl : Handle Retry for error: %s", IAlog.a(this), inneractiveInfrastructureError.getErrorCode().toString());
        d dVar = this.f15695k;
        dVar.getClass();
        IAlog.a("%s : ContentLoadTimeoutHandler stopping timeout handler", IAlog.a(dVar));
        Handler handler = dVar.f15569a;
        if (handler != null) {
            handler.removeCallbacks(dVar.f15572d);
        }
        com.fyber.inneractive.sdk.network.timeouts.content.a aVar = this.f15694j;
        boolean z10 = this.f15693i <= (aVar != null ? aVar.f16321a : 0);
        IAlog.a("%s : IAAdContentLoaderImpl : should retry: %s", IAlog.a(this), Boolean.valueOf(z10));
        if (z10) {
            x xVar = this.f15687c;
            if (xVar != null) {
                xVar.destroy();
                this.f15687c = null;
            }
            com.fyber.inneractive.sdk.network.timeouts.content.a aVar2 = this.f15694j;
            int i10 = aVar2 != null ? aVar2.f16325e : 0;
            IAlog.a("%s : IAAdContentLoaderImpl : retryLoad : post load ad content retry task with delay: %d", IAlog.a(this), Integer.valueOf(i10));
            com.fyber.inneractive.sdk.util.r.f18828b.postDelayed(this.f15696l, i10);
            return;
        }
        com.fyber.inneractive.sdk.interfaces.a aVar3 = this.f15688d;
        if (aVar3 != null) {
            aVar3.a(inneractiveInfrastructureError);
        }
        InneractiveAdRequest inneractiveAdRequest = this.f15685a;
        com.fyber.inneractive.sdk.response.e eVar = this.f15686b;
        com.fyber.inneractive.sdk.config.global.r rVar = this.f15691g;
        JSONArray jSONArrayB = rVar == null ? null : rVar.b();
        if (inneractiveInfrastructureError.getErrorCode() == InneractiveErrorCode.NATIVE_AD_FAILED_TO_LOAD) {
            com.fyber.inneractive.sdk.network.t tVar = com.fyber.inneractive.sdk.network.t.NATIVE_ERROR_FAILED_TO_LOAD_AD;
            if (!inneractiveInfrastructureError.isErrorAlreadyReported(tVar)) {
                IAlog.a("Firing Event 402 - NativeAdLoadFailed - errorCode - %s", inneractiveInfrastructureError.getErrorCode());
                JSONObject jSONObject = new JSONObject();
                com.fyber.inneractive.sdk.network.w wVar = new com.fyber.inneractive.sdk.network.w(eVar);
                wVar.f16349b = tVar;
                wVar.f16348a = inneractiveAdRequest;
                wVar.f16351d = jSONArrayB;
                if (inneractiveInfrastructureError.getCause() != null) {
                    string = Arrays.toString(inneractiveInfrastructureError.getCause().getStackTrace());
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
                    for (int i11 = 7; i11 >= 0 && i11 < 13 && i11 < stackTrace.length; i11++) {
                        sb2.append(stackTrace[i11].toString());
                        sb2.append(",");
                    }
                    Log.d("stack trace:", sb2.toString());
                    string = sb2.toString();
                }
                String string2 = inneractiveInfrastructureError.getFyberMarketplaceAdLoadFailureReason().toString();
                try {
                    jSONObject.put("message", string2);
                } catch (Exception unused) {
                    IAlog.f("Got exception adding param to json object: %s, %s", "message", string2);
                }
                try {
                    jSONObject.put("description", string);
                } catch (Exception unused2) {
                    IAlog.f("Got exception adding param to json object: %s, %s", "description", string);
                }
                String strDescription = inneractiveInfrastructureError.description();
                try {
                    jSONObject.put("extra_description", strDescription);
                } catch (Exception unused3) {
                    IAlog.f("Got exception adding param to json object: %s, %s", "extra_description", strDescription);
                }
                wVar.f16353f.put(jSONObject);
                wVar.a((String) null);
                inneractiveInfrastructureError.addReportedError(tVar);
            }
        } else {
            a.a(inneractiveAdRequest, inneractiveInfrastructureError, this.f15687c, eVar, jSONArrayB);
        }
        cancel();
    }

    public void a() {
        int i10;
        InneractiveInfrastructureError inneractiveInfrastructureError;
        String strA = IAlog.a(this);
        Integer numValueOf = Integer.valueOf(this.f15693i - 1);
        int i11 = this.f15693i - 1;
        com.fyber.inneractive.sdk.network.timeouts.content.a aVar = this.f15694j;
        if (aVar != null) {
            if (aVar.f16327g) {
                i11 = aVar.f16321a - i11;
            }
            i10 = (aVar.f16322b * i11) + aVar.f16324d + (i11 == aVar.f16321a ? aVar.f16328h : 0);
        } else {
            i10 = 0;
        }
        IAlog.a("%s : IAAdContentLoaderImpl : onTimeout() attempt: %d timeout: %d", strA, numValueOf, Integer.valueOf(i10));
        com.fyber.inneractive.sdk.interfaces.b bVar = this.f15689e;
        if (bVar != null) {
            bVar.a();
        }
        com.fyber.inneractive.sdk.network.timeouts.content.a aVar2 = this.f15694j;
        if (this.f15693i <= (aVar2 != null ? aVar2.f16321a : 0)) {
            inneractiveInfrastructureError = d();
        } else {
            inneractiveInfrastructureError = new InneractiveInfrastructureError(InneractiveErrorCode.IN_FLIGHT_TIMEOUT, i.NO_TIME_TO_LOAD_AD_CONTENT);
        }
        com.fyber.inneractive.sdk.util.r.f18827a.execute(new e(new f(this.f15686b, this.f15685a, e(), this.f15691g.b()), inneractiveInfrastructureError));
        b(inneractiveInfrastructureError);
    }
}
