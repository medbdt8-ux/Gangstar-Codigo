package s1;

import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveAdSpotManager;
import com.fyber.inneractive.sdk.external.InneractiveMediationName;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.flow.g0;
import com.fyber.inneractive.sdk.flow.i0;
import com.fyber.inneractive.sdk.flow.r0;
import com.fyber.inneractive.sdk.flow.x;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public final class e implements i0, r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InneractiveUnitController f82384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public x f82385b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f82387d = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f82386c = UUID.randomUUID().toString();

    public e(InneractiveUnitController inneractiveUnitController, x xVar) {
        this.f82384a = inneractiveUnitController;
        this.f82385b = xVar;
    }

    @Override // com.fyber.inneractive.sdk.flow.r0
    public final void a(g0 g0Var) {
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final void destroy() {
        InneractiveUnitController inneractiveUnitController = this.f82384a;
        if (inneractiveUnitController != null) {
            inneractiveUnitController.destroy();
        }
        a();
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final x getAdContent() {
        return this.f82385b;
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final InneractiveAdRequest getCurrentProcessedRequest() {
        return null;
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final String getLocalUniqueId() {
        return this.f82386c;
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final InneractiveMediationName getMediationName() {
        return null;
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final String getMediationNameString() {
        return null;
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final String getMediationVersion() {
        return "";
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final String getRequestedSpotId() {
        return "";
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final InneractiveUnitController getSelectedUnitController() {
        return this.f82384a;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isReady() {
        /*
            r12 = this;
            java.lang.String r0 = "Got exception adding param to json object: %s, %s"
            com.fyber.inneractive.sdk.flow.x r1 = r12.f82385b
            r2 = 0
            if (r1 != 0) goto L8
            return r2
        L8:
            com.fyber.inneractive.sdk.response.e r1 = r1.b()
            r3 = 1
            if (r1 == 0) goto L24
            com.fyber.inneractive.sdk.flow.x r1 = r12.f82385b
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
            if (r1 == 0) goto Lb4
            com.fyber.inneractive.sdk.flow.x r4 = r12.f82385b
            com.fyber.inneractive.sdk.response.e r5 = r4.b()
            boolean r6 = r12.f82387d
            if (r6 != 0) goto Lb4
            if (r5 == 0) goto Lb4
            long r6 = r5.f18655c
            r8 = 0
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 == 0) goto Lb4
            long r6 = java.lang.System.currentTimeMillis()
            long r8 = r5.f18653a
            int r6 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r6 >= 0) goto Lb4
            java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r10 = java.lang.System.currentTimeMillis()
            long r8 = r8 - r10
            long r6 = r6.toMinutes(r8)
            long r8 = r5.f18654b
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "Firing Event 802 - AdExpired - time passed- "
            r10.<init>(r11)
            r10.append(r6)
            java.lang.String r11 = ", sessionTimeOut - "
            r10.append(r11)
            r10.append(r8)
            java.lang.String r10 = r10.toString()
            java.lang.Object[] r2 = new java.lang.Object[r2]
            com.fyber.inneractive.sdk.util.IAlog.a(r10, r2)
            com.fyber.inneractive.sdk.network.w r2 = new com.fyber.inneractive.sdk.network.w
            com.fyber.inneractive.sdk.network.t r10 = com.fyber.inneractive.sdk.network.t.IA_AD_EXPIRED
            com.fyber.inneractive.sdk.external.InneractiveAdRequest r11 = r4.f15968a
            com.fyber.inneractive.sdk.config.global.r r4 = r4.f15970c
            org.json.JSONArray r4 = r4.b()
            r2.<init>(r5)
            r2.f16349b = r10
            r2.f16348a = r11
            r2.f16351d = r4
            org.json.JSONObject r4 = new org.json.JSONObject
            r4.<init>()
            java.lang.String r5 = "time_passed"
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            r4.put(r5, r6)     // Catch: java.lang.Exception -> L91
            goto L98
        L91:
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r6}
            com.fyber.inneractive.sdk.util.IAlog.f(r0, r5)
        L98:
            java.lang.String r5 = "timeout"
            java.lang.Long r6 = java.lang.Long.valueOf(r8)
            r4.put(r5, r6)     // Catch: java.lang.Exception -> La2
            goto La9
        La2:
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r6}
            com.fyber.inneractive.sdk.util.IAlog.f(r0, r5)
        La9:
            org.json.JSONArray r0 = r2.f16353f
            r0.put(r4)
            r0 = 0
            r2.a(r0)
            r12.f82387d = r3
        Lb4:
            r0 = r1 ^ 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: s1.e.isReady():boolean");
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final void setMediationName(InneractiveMediationName inneractiveMediationName) {
    }

    @Override // com.fyber.inneractive.sdk.flow.i0
    public final void a() {
        x xVar = this.f82385b;
        if (xVar != null) {
            xVar.destroy();
        }
        this.f82385b = null;
        this.f82384a = null;
        InneractiveAdSpotManager.get().removeSpot(this);
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final void setMediationName(String str) {
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final void addUnitController(InneractiveUnitController inneractiveUnitController) {
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final void loadAd(String str) {
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final void removeUnitController(InneractiveUnitController inneractiveUnitController) {
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final void requestAd(InneractiveAdRequest inneractiveAdRequest) {
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final void setMediationVersion(String str) {
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final void setRequestListener(InneractiveAdSpot.RequestListener requestListener) {
    }
}
