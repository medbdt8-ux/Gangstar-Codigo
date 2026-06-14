package com.fyber.inneractive.sdk.flow;

import android.app.Application;
import android.os.Looper;
import android.text.TextUtils;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveAdSpotManager;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenUnitController;
import com.fyber.inneractive.sdk.external.InneractiveMediationName;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class h0 implements i0, r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InneractiveAdSpot.RequestListener f15671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InneractiveAdRequest f15672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e0 f15673d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public x f15674e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public s0 f15675f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashSet f15676g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public m f15677h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g0 f15678i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public p f15681l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f15679j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f15680k = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final AtomicBoolean f15682m = new AtomicBoolean(false);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Object f15683n = new Object();

    public h0() {
        String string = UUID.randomUUID().toString();
        this.f15670a = string;
        this.f15676g = new HashSet();
        IAlog.a("%sInneractiveAdSpotImpl created with UID: %s", IAlog.a(this), string);
    }

    public static String a(h0 h0Var) {
        h0Var.getClass();
        return IAlog.a(h0Var);
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final void addUnitController(InneractiveUnitController inneractiveUnitController) {
        if (inneractiveUnitController != null) {
            s0 s0Var = (s0) inneractiveUnitController;
            s0Var.setAdSpot(this);
            if (this.f15676g.size() > 0) {
                for (InneractiveUnitController inneractiveUnitController2 : new HashSet(this.f15676g)) {
                    if (inneractiveUnitController2.getClass().equals(inneractiveUnitController.getClass())) {
                        removeUnitController(inneractiveUnitController2);
                    }
                }
            }
            this.f15676g.add(s0Var);
            if (this.f15674e != null) {
                for (s0 s0Var2 : this.f15676g) {
                    if (s0Var2.supports(this)) {
                        this.f15675f = s0Var2;
                        return;
                    }
                }
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final void destroy() {
        IAlog.a("%sInneractiveAdSpotImpl spot destroy: %s", IAlog.a(this), this.f15670a);
        if (Looper.myLooper() == null || Looper.getMainLooper() != Looper.myLooper()) {
            com.fyber.inneractive.sdk.util.r.f18828b.post(new d0(this));
            return;
        }
        this.f15682m.set(true);
        Iterator it = this.f15676g.iterator();
        while (it.hasNext()) {
            ((InneractiveUnitController) it.next()).destroy();
        }
        this.f15676g.clear();
        a((x) null);
        this.f15671b = null;
        a();
        InneractiveAdSpotManager.get().removeSpot(this);
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final x getAdContent() {
        return this.f15674e;
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final InneractiveAdRequest getCurrentProcessedRequest() {
        return this.f15672c;
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final String getLocalUniqueId() {
        return this.f15670a;
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final InneractiveMediationName getMediationName() {
        return IAConfigManager.O.f15242m;
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final String getMediationNameString() {
        return IAConfigManager.O.f15241l;
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final String getMediationVersion() {
        return IAConfigManager.O.f15243n;
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final String getRequestedSpotId() {
        InneractiveAdRequest inneractiveAdRequest = this.f15672c;
        return inneractiveAdRequest != null ? inneractiveAdRequest.getSpotId() : "";
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final InneractiveUnitController getSelectedUnitController() {
        return this.f15675f;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isReady() {
        /*
            r13 = this;
            java.lang.String r0 = "Got exception adding param to json object: %s, %s"
            com.fyber.inneractive.sdk.flow.x r1 = r13.f15674e
            r2 = 0
            if (r1 != 0) goto L8
            return r2
        L8:
            com.fyber.inneractive.sdk.response.e r1 = r1.b()
            r3 = 1
            if (r1 == 0) goto L24
            com.fyber.inneractive.sdk.flow.x r1 = r13.f15674e
            com.fyber.inneractive.sdk.response.e r1 = r1.b()
            r1.getClass()
            long r4 = java.lang.System.currentTimeMillis()
            long r6 = r1.f18653a
            int r1 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r1 >= 0) goto L24
            r1 = r3
            goto L25
        L24:
            r1 = r2
        L25:
            if (r1 == 0) goto La7
            com.fyber.inneractive.sdk.flow.x r4 = r13.f15674e
            if (r4 == 0) goto La7
            com.fyber.inneractive.sdk.response.e r5 = r4.b()
            boolean r6 = r13.f15680k
            if (r6 != 0) goto La7
            if (r5 == 0) goto La7
            java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r7 = java.lang.System.currentTimeMillis()
            long r9 = r5.f18655c
            long r7 = r7 - r9
            long r6 = r6.toMinutes(r7)
            long r8 = r5.f18654b
            long r6 = r6 - r8
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "Firing Event 802 - AdExpired - time passed- "
            r10.<init>(r11)
            r10.append(r6)
            java.lang.String r11 = ", sessionTimeOut - "
            r10.append(r11)
            r10.append(r8)
            java.lang.String r10 = r10.toString()
            java.lang.Object[] r11 = new java.lang.Object[r2]
            com.fyber.inneractive.sdk.util.IAlog.a(r10, r11)
            com.fyber.inneractive.sdk.network.w r10 = new com.fyber.inneractive.sdk.network.w
            com.fyber.inneractive.sdk.network.t r11 = com.fyber.inneractive.sdk.network.t.IA_AD_EXPIRED
            com.fyber.inneractive.sdk.external.InneractiveAdRequest r12 = r4.f15968a
            com.fyber.inneractive.sdk.config.global.r r4 = r4.f15970c
            org.json.JSONArray r4 = r4.b()
            r10.<init>(r5)
            r10.f16349b = r11
            r10.f16348a = r12
            r10.f16351d = r4
            org.json.JSONObject r4 = new org.json.JSONObject
            r4.<init>()
            java.lang.String r5 = "time_passed"
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            r4.put(r5, r6)     // Catch: java.lang.Exception -> L84
            goto L8b
        L84:
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r6}
            com.fyber.inneractive.sdk.util.IAlog.f(r0, r5)
        L8b:
            java.lang.String r5 = "timeout"
            java.lang.Long r6 = java.lang.Long.valueOf(r8)
            r4.put(r5, r6)     // Catch: java.lang.Exception -> L95
            goto L9c
        L95:
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r6}
            com.fyber.inneractive.sdk.util.IAlog.f(r0, r5)
        L9c:
            org.json.JSONArray r0 = r10.f16353f
            r0.put(r4)
            r0 = 0
            r10.a(r0)
            r13.f15680k = r3
        La7:
            if (r1 != 0) goto Lb2
            com.fyber.inneractive.sdk.flow.x r0 = r13.f15674e
            boolean r0 = r0.e()
            if (r0 == 0) goto Lb2
            r2 = r3
        Lb2:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fyber.inneractive.sdk.flow.h0.isReady():boolean");
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final void loadAd(String str) {
        if (this.f15682m.get()) {
            IAlog.a("%s : loadAd: spot is already destroyed", IAlog.a(this));
            a(this.f15674e);
            return;
        }
        IAlog.a("%s : InneractiveAdSpotImpl Start load ad process", IAlog.a(this));
        if (IAConfigManager.d()) {
            IAlog.a("%sIAB TCF purpose 1 disabled, dropping request", IAlog.a(this));
            InneractiveAdSpot.RequestListener requestListener = this.f15671b;
            if (requestListener != null) {
                requestListener.onInneractiveFailedAdRequest(this, InneractiveErrorCode.IAB_TCF_PURPOSE_1_DISABLED);
                return;
            }
            return;
        }
        if (str == null || TextUtils.isEmpty(str)) {
            InneractiveAdSpot.RequestListener requestListener2 = this.f15671b;
            if (requestListener2 != null) {
                requestListener2.onInneractiveFailedAdRequest(this, InneractiveErrorCode.INVALID_INPUT);
                return;
            }
            return;
        }
        if (!InneractiveAdManager.wasInitialized()) {
            InneractiveAdSpot.RequestListener requestListener3 = this.f15671b;
            if (requestListener3 != null) {
                requestListener3.onInneractiveFailedAdRequest(this, InneractiveErrorCode.SDK_NOT_INITIALIZED);
                return;
            }
            return;
        }
        com.fyber.inneractive.sdk.metrics.d.f16071d.a(this.f15670a).c();
        String str2 = this.f15670a;
        this.f15681l = new p(str2);
        if (this.f15673d == null) {
            this.f15673d = new e0(this);
        }
        com.fyber.inneractive.sdk.bidder.adm.y yVar = new com.fyber.inneractive.sdk.bidder.adm.y(str, str2);
        com.fyber.inneractive.sdk.config.global.r rVarA = com.fyber.inneractive.sdk.config.global.r.a();
        c0 c0Var = new c0(this, yVar, rVarA, str);
        IAlog.a("%s initOmidSdkIfNeeded", IAlog.a(this));
        IAConfigManager iAConfigManager = IAConfigManager.O;
        com.fyber.inneractive.sdk.measurement.e eVar = iAConfigManager.K;
        if (eVar == null || !eVar.f16028a) {
            Application application = com.fyber.inneractive.sdk.util.o.f18820a;
            IAlog.c("initOmidSdk", new Object[0]);
            com.fyber.inneractive.sdk.util.r.f18827a.execute(new com.fyber.inneractive.sdk.config.a0(iAConfigManager, application));
        }
        iAConfigManager.H.a();
        com.fyber.inneractive.sdk.util.r.f18827a.execute(new com.fyber.inneractive.sdk.bidder.adm.t(yVar, c0Var, rVarA));
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final void removeUnitController(InneractiveUnitController inneractiveUnitController) {
        if (inneractiveUnitController != null) {
            s0 s0Var = this.f15675f;
            if (s0Var != null && s0Var.equals(inneractiveUnitController)) {
                this.f15675f.destroy();
                this.f15675f = null;
            }
            this.f15676g.remove(inneractiveUnitController);
        }
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final void requestAd(InneractiveAdRequest inneractiveAdRequest) {
        if (IAConfigManager.d()) {
            IAlog.a("%sIAB TCF purpose 1 disabled, dropping request", IAlog.a(this));
            InneractiveAdSpot.RequestListener requestListener = this.f15671b;
            if (requestListener != null) {
                requestListener.onInneractiveFailedAdRequest(this, InneractiveErrorCode.IAB_TCF_PURPOSE_1_DISABLED);
                return;
            }
            return;
        }
        IAlog.a("%srequestAd called with request: %s", IAlog.a(this), inneractiveAdRequest);
        if (inneractiveAdRequest == null && this.f15672c == null) {
            IAlog.b("%srequestAd called with a null request, but no previous request is available! Cannot continue", IAlog.a(this));
            InneractiveAdSpot.RequestListener requestListener2 = this.f15671b;
            if (requestListener2 != null) {
                requestListener2.onInneractiveFailedAdRequest(this, InneractiveErrorCode.INVALID_INPUT);
                return;
            }
            return;
        }
        if (!InneractiveAdManager.wasInitialized()) {
            InneractiveAdSpot.RequestListener requestListener3 = this.f15671b;
            if (requestListener3 != null) {
                requestListener3.onInneractiveFailedAdRequest(this, InneractiveErrorCode.SDK_NOT_INITIALIZED);
                return;
            }
            return;
        }
        InneractiveAdRequest inneractiveAdRequest2 = inneractiveAdRequest != null ? inneractiveAdRequest : this.f15672c;
        String str = this.f15670a;
        inneractiveAdRequest2.f15923b = str;
        com.fyber.inneractive.sdk.metrics.d.f16071d.a(str).c();
        if (this.f15676g.isEmpty()) {
            IAlog.b("%srequestAd called but no AdUnitControllers exist! Cannot continue", IAlog.a(this));
            if (this.f15671b != null) {
                if (inneractiveAdRequest == null) {
                    inneractiveAdRequest = this.f15672c;
                }
                a(inneractiveAdRequest, null);
                this.f15671b.onInneractiveFailedAdRequest(this, InneractiveErrorCode.INVALID_INPUT);
                return;
            }
            return;
        }
        IAConfigManager.b();
        m mVar = this.f15677h;
        if (mVar != null) {
            boolean z10 = inneractiveAdRequest != null || this.f15672c == null;
            l lVar = mVar.f15702g;
            if (lVar != null) {
                IAConfigManager.removeListener(lVar);
            }
            com.fyber.inneractive.sdk.network.m mVar2 = mVar.f15783d;
            if (mVar2 != null) {
                mVar2.a();
                mVar.f15783d = null;
            }
            mVar.a(z10);
            mVar.f15781b = null;
        }
        if (inneractiveAdRequest != null) {
            InneractiveAdRequest inneractiveAdRequest3 = this.f15672c;
            if (inneractiveAdRequest3 != null) {
                inneractiveAdRequest.setSelectedUnitConfig(inneractiveAdRequest3.getSelectedUnitConfig());
            }
            this.f15672c = inneractiveAdRequest;
            x xVar = this.f15674e;
            if (xVar != null) {
                xVar.destroy();
                this.f15679j = true;
            }
            Iterator it = this.f15676g.iterator();
            while (true) {
                if (!it.hasNext()) {
                    this.f15672c.f15922a = false;
                    break;
                } else if (((s0) it.next()) instanceof InneractiveFullscreenUnitController) {
                    break;
                }
            }
        }
        this.f15677h = new m(this.f15670a);
        if (this.f15673d == null) {
            this.f15673d = new e0(this);
        }
        IAlog.a("%sFound ad source for request! %s", IAlog.a(this), this.f15677h);
        IAlog.a("%s initOmidSdkIfNeeded", IAlog.a(this));
        IAConfigManager iAConfigManager = IAConfigManager.O;
        com.fyber.inneractive.sdk.measurement.e eVar = iAConfigManager.K;
        if (eVar == null || !eVar.f16028a) {
            Application application = com.fyber.inneractive.sdk.util.o.f18820a;
            IAlog.c("initOmidSdk", new Object[0]);
            com.fyber.inneractive.sdk.util.r.f18827a.execute(new com.fyber.inneractive.sdk.config.a0(iAConfigManager, application));
        }
        iAConfigManager.H.a();
        m mVar3 = this.f15677h;
        if (mVar3 != null) {
            InneractiveAdRequest inneractiveAdRequest4 = this.f15672c;
            mVar3.f15781b = this.f15673d;
            if (IAConfigManager.e()) {
                mVar3.c(inneractiveAdRequest4);
                return;
            }
            l lVar2 = new l(mVar3, inneractiveAdRequest4);
            mVar3.f15702g = lVar2;
            IAConfigManager.addListener(lVar2);
            IAConfigManager.a();
        }
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final void setMediationName(InneractiveMediationName inneractiveMediationName) {
        InneractiveAdManager.setMediationName(inneractiveMediationName);
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final void setMediationVersion(String str) {
        InneractiveAdManager.setMediationVersion(str);
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final void setRequestListener(InneractiveAdSpot.RequestListener requestListener) {
        IAlog.a("%ssetRequestListener called with: %s", IAlog.a(this), requestListener);
        this.f15671b = requestListener;
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final void setMediationName(String str) {
        InneractiveAdManager.setMediationName(str);
    }

    @Override // com.fyber.inneractive.sdk.flow.r0
    public final void a(g0 g0Var) {
        this.f15678i = g0Var;
        requestAd(null);
    }

    @Override // com.fyber.inneractive.sdk.flow.i0
    public final void a() {
        x xVar;
        JSONArray jSONArrayB;
        com.fyber.inneractive.sdk.config.global.r rVar;
        x xVar2 = this.f15674e;
        if (xVar2 != null) {
            if (xVar2.c() && (xVar = this.f15674e) != null && !xVar.f15972e) {
                String string = Arrays.toString(Thread.currentThread().getStackTrace());
                IAlog.a("Firing Event 803 - Stack trace - %s", string);
                com.fyber.inneractive.sdk.network.t tVar = com.fyber.inneractive.sdk.network.t.IA_AD_DESTROYED_WITHOUT_SHOW;
                x xVar3 = this.f15674e;
                InneractiveAdRequest inneractiveAdRequest = xVar3.f15968a;
                com.fyber.inneractive.sdk.response.e eVarB = xVar3.b();
                m mVar = this.f15677h;
                p pVar = this.f15681l;
                com.fyber.inneractive.sdk.config.global.r rVar2 = pVar != null ? pVar.f15782c : null;
                if (mVar != null && (rVar = mVar.f15782c) != null) {
                    jSONArrayB = rVar.b();
                } else {
                    jSONArrayB = rVar2 != null ? rVar2.b() : null;
                }
                com.fyber.inneractive.sdk.network.w wVar = new com.fyber.inneractive.sdk.network.w(eVarB);
                wVar.f16349b = tVar;
                wVar.f16348a = inneractiveAdRequest;
                wVar.f16351d = jSONArrayB;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("stack_trace", string);
                } catch (Exception unused) {
                    IAlog.f("Got exception adding param to json object: %s, %s", "stack_trace", string);
                }
                wVar.f16353f.put(jSONObject);
                wVar.a((String) null);
            }
            this.f15674e.destroy();
            this.f15674e = null;
        }
        this.f15675f = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(com.fyber.inneractive.sdk.external.InneractiveAdRequest r10, com.fyber.inneractive.sdk.response.e r11) {
        /*
            r9 = this;
            r0 = 0
            if (r10 == 0) goto L33
            com.fyber.inneractive.sdk.config.s0 r1 = r10.getSelectedUnitConfig()
            if (r1 == 0) goto L33
            com.fyber.inneractive.sdk.config.s0 r1 = r10.getSelectedUnitConfig()
            com.fyber.inneractive.sdk.config.r0 r1 = (com.fyber.inneractive.sdk.config.r0) r1
            com.fyber.inneractive.sdk.config.l0 r1 = r1.f15369c
            if (r1 == 0) goto L1e
            com.fyber.inneractive.sdk.config.s0 r1 = r10.getSelectedUnitConfig()
            com.fyber.inneractive.sdk.config.r0 r1 = (com.fyber.inneractive.sdk.config.r0) r1
            com.fyber.inneractive.sdk.config.l0 r1 = r1.f15369c
            com.fyber.inneractive.sdk.config.enums.UnitDisplayType r1 = r1.f15354b
            goto L34
        L1e:
            com.fyber.inneractive.sdk.config.s0 r1 = r10.getSelectedUnitConfig()
            com.fyber.inneractive.sdk.config.r0 r1 = (com.fyber.inneractive.sdk.config.r0) r1
            com.fyber.inneractive.sdk.config.t0 r1 = r1.f15372f
            if (r1 == 0) goto L33
            com.fyber.inneractive.sdk.config.s0 r1 = r10.getSelectedUnitConfig()
            com.fyber.inneractive.sdk.config.r0 r1 = (com.fyber.inneractive.sdk.config.r0) r1
            com.fyber.inneractive.sdk.config.t0 r1 = r1.f15372f
            com.fyber.inneractive.sdk.config.enums.UnitDisplayType r1 = r1.f15432j
            goto L34
        L33:
            r1 = r0
        L34:
            com.fyber.inneractive.sdk.flow.x r2 = r9.f15674e
            if (r2 == 0) goto L3e
            com.fyber.inneractive.sdk.response.e r2 = r2.f15969b
            if (r2 == 0) goto L3e
            r4 = r2
            goto L3f
        L3e:
            r4 = r11
        L3f:
            java.lang.String r6 = r9.f15670a
            if (r1 != 0) goto L47
            if (r4 == 0) goto L47
            com.fyber.inneractive.sdk.config.enums.UnitDisplayType r1 = r4.f18668p
        L47:
            r7 = r1
            com.fyber.inneractive.sdk.metrics.c r11 = new com.fyber.inneractive.sdk.metrics.c
            com.fyber.inneractive.sdk.flow.x r1 = r9.f15674e
            if (r1 != 0) goto L50
        L4e:
            r8 = r0
            goto L57
        L50:
            com.fyber.inneractive.sdk.config.global.r r0 = r1.f15970c
            org.json.JSONArray r0 = r0.b()
            goto L4e
        L57:
            r3 = r11
            r5 = r10
            r3.<init>(r4, r5, r6, r7, r8)
            r11.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fyber.inneractive.sdk.flow.h0.a(com.fyber.inneractive.sdk.external.InneractiveAdRequest, com.fyber.inneractive.sdk.response.e):void");
    }

    public final void a(x xVar) {
        synchronized (this.f15683n) {
            try {
                p pVar = this.f15681l;
                if (pVar != null) {
                    pVar.a(true);
                    pVar.f15781b = null;
                    this.f15681l = null;
                }
                m mVar = this.f15677h;
                if (mVar != null) {
                    l lVar = mVar.f15702g;
                    if (lVar != null) {
                        IAConfigManager.removeListener(lVar);
                    }
                    com.fyber.inneractive.sdk.network.m mVar2 = mVar.f15783d;
                    if (mVar2 != null) {
                        mVar2.a();
                        mVar.f15783d = null;
                    }
                    mVar.a(true);
                    mVar.f15781b = null;
                    this.f15677h = null;
                }
                if (xVar != null) {
                    xVar.destroy();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
