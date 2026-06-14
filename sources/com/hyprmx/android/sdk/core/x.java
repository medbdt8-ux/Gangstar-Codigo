package com.hyprmx.android.sdk.core;

import android.content.Context;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes7.dex */
public final class x implements b, com.hyprmx.android.sdk.initialization.g, com.hyprmx.android.sdk.placement.i, com.hyprmx.android.sdk.presentation.o, com.hyprmx.android.sdk.bidding.a, kotlinx.coroutines.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f31753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.hyprmx.android.sdk.bidding.a f31754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.s f31755c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.hyprmx.android.sdk.presentation.n f31756d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f31757e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Integer f31758f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public HyprMXState f31759g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f31760h;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ x(Context context, String str) {
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        this(context, str, new d(applicationContext, str));
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final com.hyprmx.android.sdk.utility.b1 A() {
        return this.f31753a.A();
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final com.hyprmx.android.sdk.webview.z B() {
        return this.f31753a.B();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(jc.c r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof com.hyprmx.android.sdk.core.p
            if (r0 == 0) goto L13
            r0 = r11
            com.hyprmx.android.sdk.core.p r0 = (com.hyprmx.android.sdk.core.p) r0
            int r1 = r0.f31726d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f31726d = r1
            goto L18
        L13:
            com.hyprmx.android.sdk.core.p r0 = new com.hyprmx.android.sdk.core.p
            r0.<init>(r10, r11)
        L18:
            java.lang.Object r11 = r0.f31724b
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f31726d
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L48
            if (r2 == r6) goto L42
            if (r2 == r5) goto L3e
            if (r2 == r4) goto L3e
            if (r2 != r3) goto L36
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Exception -> L33
            goto La0
        L33:
            r11 = move-exception
            goto Lb0
        L36:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L3e:
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Exception -> L33
            goto L8a
        L42:
            com.hyprmx.android.sdk.core.x r2 = r0.f31723a
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Exception -> L33
            goto L5f
        L48:
            kotlin.ResultKt.throwOnFailure(r11)
            com.hyprmx.android.sdk.core.b r11 = r10.f31753a     // Catch: java.lang.Exception -> L33
            com.hyprmx.android.sdk.initialization.f r11 = r11.l()     // Catch: java.lang.Exception -> L33
            r0.f31723a = r10     // Catch: java.lang.Exception -> L33
            r0.f31726d = r6     // Catch: java.lang.Exception -> L33
            com.hyprmx.android.sdk.initialization.d r11 = (com.hyprmx.android.sdk.initialization.d) r11     // Catch: java.lang.Exception -> L33
            java.lang.Object r11 = r11.a(r10, r0)     // Catch: java.lang.Exception -> L33
            if (r11 != r1) goto L5e
            return r1
        L5e:
            r2 = r10
        L5f:
            com.hyprmx.android.sdk.initialization.l r11 = (com.hyprmx.android.sdk.initialization.l) r11     // Catch: java.lang.Exception -> L33
            boolean r6 = r11 instanceof com.hyprmx.android.sdk.initialization.k     // Catch: java.lang.Exception -> L33
            r7 = 0
            if (r6 == 0) goto L7b
            r3 = r11
            com.hyprmx.android.sdk.initialization.k r3 = (com.hyprmx.android.sdk.initialization.k) r3     // Catch: java.lang.Exception -> L33
            java.lang.String r3 = r3.f31934a     // Catch: java.lang.Exception -> L33
            com.hyprmx.android.sdk.initialization.k r11 = (com.hyprmx.android.sdk.initialization.k) r11     // Catch: java.lang.Exception -> L33
            int r11 = r11.f31935b     // Catch: java.lang.Exception -> L33
            long r8 = (long) r11     // Catch: java.lang.Exception -> L33
            r0.f31723a = r7     // Catch: java.lang.Exception -> L33
            r0.f31726d = r5     // Catch: java.lang.Exception -> L33
            java.lang.Object r11 = r2.a(r3, r8, r0)     // Catch: java.lang.Exception -> L33
            if (r11 != r1) goto L8a
            return r1
        L7b:
            boolean r5 = r11 instanceof com.hyprmx.android.sdk.initialization.i     // Catch: java.lang.Exception -> L33
            if (r5 == 0) goto L8d
            r0.f31723a = r7     // Catch: java.lang.Exception -> L33
            r0.f31726d = r4     // Catch: java.lang.Exception -> L33
            java.lang.Object r11 = r2.c(r0)     // Catch: java.lang.Exception -> L33
            if (r11 != r1) goto L8a
            return r1
        L8a:
            com.hyprmx.android.sdk.core.m r11 = (com.hyprmx.android.sdk.core.m) r11     // Catch: java.lang.Exception -> L33
            goto Lc7
        L8d:
            boolean r4 = r11 instanceof com.hyprmx.android.sdk.initialization.j     // Catch: java.lang.Exception -> L33
            if (r4 == 0) goto La3
            com.hyprmx.android.sdk.initialization.j r11 = (com.hyprmx.android.sdk.initialization.j) r11     // Catch: java.lang.Exception -> L33
            java.lang.String r11 = r11.f31933a     // Catch: java.lang.Exception -> L33
            r0.f31723a = r7     // Catch: java.lang.Exception -> L33
            r0.f31726d = r3     // Catch: java.lang.Exception -> L33
            java.lang.Object r11 = r2.b(r11, r0)     // Catch: java.lang.Exception -> L33
            if (r11 != r1) goto La0
            return r1
        La0:
            com.hyprmx.android.sdk.core.k r11 = com.hyprmx.android.sdk.core.k.f31707a     // Catch: java.lang.Exception -> L33
            goto Lc7
        La3:
            boolean r11 = r11 instanceof com.hyprmx.android.sdk.initialization.h     // Catch: java.lang.Exception -> L33
            if (r11 == 0) goto Laa
            com.hyprmx.android.sdk.core.j r11 = com.hyprmx.android.sdk.core.j.f31703a     // Catch: java.lang.Exception -> L33
            goto Lc7
        Laa:
            kotlin.NoWhenBranchMatchedException r11 = new kotlin.NoWhenBranchMatchedException     // Catch: java.lang.Exception -> L33
            r11.<init>()     // Catch: java.lang.Exception -> L33
            throw r11     // Catch: java.lang.Exception -> L33
        Lb0:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Exception initializing HyprMX: "
            r0.<init>(r1)
            java.lang.String r11 = r11.getLocalizedMessage()
            r0.append(r11)
            java.lang.String r11 = r0.toString()
            com.hyprmx.android.sdk.utility.HyprMXLog.e(r11)
            com.hyprmx.android.sdk.core.j r11 = com.hyprmx.android.sdk.core.j.f31703a
        Lc7:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hyprmx.android.sdk.core.x.a(jc.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(java.lang.String r5, jc.c r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.hyprmx.android.sdk.core.r
            if (r0 == 0) goto L13
            r0 = r6
            com.hyprmx.android.sdk.core.r r0 = (com.hyprmx.android.sdk.core.r) r0
            int r1 = r0.f31733c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f31733c = r1
            goto L18
        L13:
            com.hyprmx.android.sdk.core.r r0 = new com.hyprmx.android.sdk.core.r
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f31731a
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f31733c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: org.json.JSONException -> L45
            goto L4a
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            com.hyprmx.android.sdk.core.b r6 = r4.f31753a     // Catch: org.json.JSONException -> L45
            com.hyprmx.android.sdk.placement.c r6 = r6.x()     // Catch: org.json.JSONException -> L45
            r0.f31733c = r3     // Catch: org.json.JSONException -> L45
            com.hyprmx.android.sdk.placement.h r6 = (com.hyprmx.android.sdk.placement.h) r6     // Catch: org.json.JSONException -> L45
            kotlin.m r5 = r6.a(r5, r4)     // Catch: org.json.JSONException -> L45
            if (r5 != r1) goto L4a
            return r1
        L45:
            java.lang.String r5 = "Exception parsing placements"
            com.hyprmx.android.sdk.utility.HyprMXLog.e(r5)
        L4a:
            kotlin.m r5 = kotlin.m.f77947a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hyprmx.android.sdk.core.x.b(java.lang.String, jc.c):java.lang.Object");
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final com.hyprmx.android.sdk.network.f c() {
        return this.f31753a.c();
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final e1 d() {
        return this.f31753a.d();
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final com.hyprmx.android.sdk.analytics.a e() {
        return this.f31753a.e();
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final com.hyprmx.android.sdk.analytics.c f() {
        return this.f31753a.f();
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final String g() {
        return this.f31753a.g();
    }

    @Override // kotlinx.coroutines.s
    public final CoroutineContext getCoroutineContext() {
        return this.f31755c.getCoroutineContext();
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final com.hyprmx.android.sdk.consent.c h() {
        return this.f31753a.h();
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final com.hyprmx.android.sdk.powersavemode.d i() {
        return this.f31753a.i();
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final com.hyprmx.android.sdk.presentation.r j() {
        return this.f31753a.j();
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final com.hyprmx.android.sdk.initialization.f l() {
        return this.f31753a.l();
    }

    @Override // com.hyprmx.android.sdk.placement.i
    public final Object loadAd(String str, jc.c cVar) {
        return ((com.hyprmx.android.sdk.placement.h) this.f31753a.x()).a(str, cVar);
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final com.hyprmx.android.sdk.analytics.e m() {
        return this.f31753a.m();
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final kotlinx.coroutines.s n() {
        return this.f31753a.n();
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final com.hyprmx.android.sdk.om.a o() {
        return this.f31753a.o();
    }

    @Override // com.hyprmx.android.sdk.bidding.a
    public final String p() {
        return this.f31754b.p();
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final Context q() {
        return this.f31753a.q();
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final com.hyprmx.android.sdk.core.js.a r() {
        return this.f31753a.r();
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final com.hyprmx.android.sdk.preferences.f u() {
        return this.f31753a.u();
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final com.hyprmx.android.sdk.placement.c x() {
        return this.f31753a.x();
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final com.hyprmx.android.sdk.bidding.a y() {
        return this.f31753a.y();
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final com.hyprmx.android.sdk.initialization.u z() {
        return this.f31753a.z();
    }

    public x(Context context, String distributorId, b applicationModule) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(distributorId, "distributorId");
        Intrinsics.checkNotNullParameter(applicationModule, "applicationModule");
        this.f31753a = applicationModule;
        this.f31754b = applicationModule.y();
        this.f31755c = applicationModule.n();
        this.f31759g = HyprMXState.NOT_INITIALIZED;
        this.f31760h = new ArrayList();
    }

    public final com.hyprmx.android.sdk.placement.p c(String placementName) {
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        if (this.f31759g != HyprMXState.INITIALIZATION_COMPLETE) {
            HyprMXLog.w("HyprMX is not initialized.  Please call HyprMX.initialize and wait for HyprMXInitializationListener.setInitializationComplete to proceed");
        }
        return ((com.hyprmx.android.sdk.placement.h) this.f31753a.x()).a(placementName);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(jc.c r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.hyprmx.android.sdk.core.q
            if (r0 == 0) goto L13
            r0 = r6
            com.hyprmx.android.sdk.core.q r0 = (com.hyprmx.android.sdk.core.q) r0
            int r1 = r0.f31730d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f31730d = r1
            goto L18
        L13:
            com.hyprmx.android.sdk.core.q r0 = new com.hyprmx.android.sdk.core.q
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f31728b
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f31730d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r6)
            goto L7a
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L34:
            com.hyprmx.android.sdk.core.x r2 = r0.f31727a
            kotlin.ResultKt.throwOnFailure(r6)
            goto L51
        L3a:
            kotlin.ResultKt.throwOnFailure(r6)
            com.hyprmx.android.sdk.core.b r6 = r5.f31753a
            com.hyprmx.android.sdk.initialization.f r6 = r6.l()
            r0.f31727a = r5
            r0.f31730d = r4
            com.hyprmx.android.sdk.initialization.d r6 = (com.hyprmx.android.sdk.initialization.d) r6
            java.lang.Object r6 = r6.a(r5, r0)
            if (r6 != r1) goto L50
            return r1
        L50:
            r2 = r5
        L51:
            com.hyprmx.android.sdk.initialization.l r6 = (com.hyprmx.android.sdk.initialization.l) r6
            boolean r4 = r6 instanceof com.hyprmx.android.sdk.initialization.k
            if (r4 == 0) goto L5f
            java.lang.String r6 = "Upgrade called during upgrade."
        L59:
            com.hyprmx.android.sdk.utility.HyprMXLog.e(r6)
            com.hyprmx.android.sdk.core.j r6 = com.hyprmx.android.sdk.core.j.f31703a
            goto L88
        L5f:
            boolean r4 = r6 instanceof com.hyprmx.android.sdk.initialization.i
            if (r4 == 0) goto L66
            java.lang.String r6 = "Rollback called during upgrade."
            goto L59
        L66:
            boolean r4 = r6 instanceof com.hyprmx.android.sdk.initialization.j
            if (r4 == 0) goto L7d
            com.hyprmx.android.sdk.initialization.j r6 = (com.hyprmx.android.sdk.initialization.j) r6
            java.lang.String r6 = r6.f31933a
            r4 = 0
            r0.f31727a = r4
            r0.f31730d = r3
            java.lang.Object r6 = r2.b(r6, r0)
            if (r6 != r1) goto L7a
            return r1
        L7a:
            com.hyprmx.android.sdk.core.k r6 = com.hyprmx.android.sdk.core.k.f31707a
            goto L88
        L7d:
            boolean r6 = r6 instanceof com.hyprmx.android.sdk.initialization.h
            if (r6 == 0) goto L89
            java.lang.String r6 = "Initialization failed during upgrade."
            com.hyprmx.android.sdk.utility.HyprMXLog.e(r6)
            com.hyprmx.android.sdk.core.j r6 = com.hyprmx.android.sdk.core.j.f31703a
        L88:
            return r6
        L89:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hyprmx.android.sdk.core.x.b(jc.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(jc.c r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.hyprmx.android.sdk.core.t
            if (r0 == 0) goto L13
            r0 = r5
            com.hyprmx.android.sdk.core.t r0 = (com.hyprmx.android.sdk.core.t) r0
            int r1 = r0.f31738c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f31738c = r1
            goto L18
        L13:
            com.hyprmx.android.sdk.core.t r0 = new com.hyprmx.android.sdk.core.t
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f31736a
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f31738c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r5)
            goto L43
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r5)
            com.hyprmx.android.sdk.core.b r5 = r4.f31753a
            com.hyprmx.android.sdk.initialization.u r5 = r5.z()
            r0.f31738c = r3
            java.lang.Object r5 = r5.a(r4, r0)
            if (r5 != r1) goto L43
            return r1
        L43:
            com.hyprmx.android.sdk.initialization.y r5 = (com.hyprmx.android.sdk.initialization.y) r5
            boolean r0 = r5 instanceof com.hyprmx.android.sdk.initialization.x
            if (r0 == 0) goto L53
            com.hyprmx.android.sdk.core.l r0 = new com.hyprmx.android.sdk.core.l
            com.hyprmx.android.sdk.initialization.x r5 = (com.hyprmx.android.sdk.initialization.x) r5
            com.hyprmx.android.sdk.core.x r5 = r5.f31963a
            r0.<init>(r5)
            goto L55
        L53:
            com.hyprmx.android.sdk.core.j r0 = com.hyprmx.android.sdk.core.j.f31703a
        L55:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hyprmx.android.sdk.core.x.c(jc.c):java.lang.Object");
    }

    @Override // com.hyprmx.android.sdk.placement.i
    public final boolean b(String placementName) {
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        com.hyprmx.android.sdk.placement.h hVar = (com.hyprmx.android.sdk.placement.h) this.f31753a.x();
        hVar.getClass();
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        Object objB = ((com.hyprmx.android.sdk.core.js.c) hVar.f32128a).b("HYPRPlacementController.isAdAvailable('" + placementName + "')");
        Intrinsics.checkNotNull(objB, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) objB).booleanValue();
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final com.hyprmx.android.sdk.activity.c a(com.hyprmx.android.sdk.presentation.j activityResultListener, com.hyprmx.android.sdk.api.data.s uiComponents) {
        Intrinsics.checkNotNullParameter(activityResultListener, "activityResultListener");
        Intrinsics.checkNotNullParameter(uiComponents, "uiComponents");
        return this.f31753a.a(activityResultListener, uiComponents);
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final com.hyprmx.android.sdk.activity.d a(com.hyprmx.android.sdk.presentation.j activityResultListener, com.hyprmx.android.sdk.utility.k0 imageCacheManager, com.hyprmx.android.sdk.api.data.s uiComponents, List requiredInformation) {
        Intrinsics.checkNotNullParameter(activityResultListener, "activityResultListener");
        Intrinsics.checkNotNullParameter(imageCacheManager, "imageCacheManager");
        Intrinsics.checkNotNullParameter(uiComponents, "uiComponents");
        Intrinsics.checkNotNullParameter(requiredInformation, "requiredInformation");
        return this.f31753a.a(activityResultListener, imageCacheManager, uiComponents, requiredInformation);
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final com.hyprmx.android.sdk.activity.b a(b applicationModule, com.hyprmx.android.sdk.api.data.a ad2, com.hyprmx.android.sdk.presentation.a activityResultListener, com.hyprmx.android.sdk.presentation.l eventPublisher, com.hyprmx.android.sdk.fullscreen.j0 fullScreenSharedConnector) {
        Intrinsics.checkNotNullParameter(applicationModule, "applicationModule");
        Intrinsics.checkNotNullParameter(ad2, "ad");
        Intrinsics.checkNotNullParameter(activityResultListener, "activityResultListener");
        Intrinsics.checkNotNullParameter(eventPublisher, "eventPublisher");
        Intrinsics.checkNotNullParameter(fullScreenSharedConnector, "fullScreenSharedConnector");
        return this.f31753a.a(applicationModule, ad2, activityResultListener, eventPublisher, fullScreenSharedConnector);
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final com.hyprmx.android.sdk.utility.k0 a() {
        return this.f31753a.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0133 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0196 A[Catch: Exception -> 0x019b, TryCatch #3 {Exception -> 0x019b, blocks: (B:55:0x0185, B:57:0x0196, B:62:0x01a0, B:64:0x01a6, B:67:0x01b0, B:68:0x01b9), top: B:129:0x0185 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0223 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x024e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r18, jc.c r19) {
        /*
            Method dump skipped, instruction units count: 790
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hyprmx.android.sdk.core.x.a(java.lang.String, jc.c):java.lang.Object");
    }

    @Override // com.hyprmx.android.sdk.bidding.c
    public final Object a(String str, String str2, jc.c cVar) {
        return this.f31754b.a(str, str2, cVar);
    }

    public final void a(p0 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f31760h.add(new WeakReference(listener));
    }

    public final void a(HyprMXState hyprMXState) {
        HyprMXLog.d("Initialization Status transitioning from " + this.f31759g + " to " + hyprMXState);
        this.f31759g = hyprMXState;
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final void a(com.hyprmx.android.sdk.om.a aVar) {
        this.f31753a.a(aVar);
    }

    @Override // com.hyprmx.android.sdk.placement.i
    public final void a(String placementName) {
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        com.hyprmx.android.sdk.placement.p pVarC = c(placementName);
        Intrinsics.checkNotNull(pVarC, "null cannot be cast to non-null type com.hyprmx.android.sdk.placement.PlacementImpl");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new v(this, pVarC, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r11, long r12, jc.c r14) {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hyprmx.android.sdk.core.x.a(java.lang.String, long, jc.c):java.lang.Object");
    }
}
