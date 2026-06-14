package com.hyprmx.android.sdk.initialization;

import com.hyprmx.android.sdk.core.e1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.hyprmx.android.sdk.network.f f31958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e1 f31959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.hyprmx.android.sdk.analytics.a f31960c;

    public u(com.hyprmx.android.sdk.network.f networkController, e1 storageHelper, com.hyprmx.android.sdk.analytics.a errorCaptureController) {
        Intrinsics.checkNotNullParameter(networkController, "networkController");
        Intrinsics.checkNotNullParameter(storageHelper, "storageHelper");
        Intrinsics.checkNotNullParameter(errorCaptureController, "errorCaptureController");
        this.f31958a = networkController;
        this.f31959b = storageHelper;
        this.f31960c = errorCaptureController;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(com.hyprmx.android.sdk.core.x r7, java.lang.String r8, jc.c r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.hyprmx.android.sdk.initialization.p
            if (r0 == 0) goto L13
            r0 = r9
            com.hyprmx.android.sdk.initialization.p r0 = (com.hyprmx.android.sdk.initialization.p) r0
            int r1 = r0.f31941e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f31941e = r1
            goto L18
        L13:
            com.hyprmx.android.sdk.initialization.p r0 = new com.hyprmx.android.sdk.initialization.p
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.f31939c
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f31941e
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            com.hyprmx.android.sdk.core.x r7 = r0.f31938b
            com.hyprmx.android.sdk.core.x r8 = r0.f31937a
            kotlin.ResultKt.throwOnFailure(r9)
            goto L5a
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            kotlin.ResultKt.throwOnFailure(r9)
            com.hyprmx.android.sdk.core.x r9 = new com.hyprmx.android.sdk.core.x
            com.hyprmx.android.sdk.core.b r2 = r7.f31753a
            android.content.Context r2 = r2.q()
            com.hyprmx.android.sdk.core.b r4 = r7.f31753a
            java.lang.String r4 = r4.g()
            r9.<init>(r2, r4)
            r0.f31937a = r7
            r0.f31938b = r9
            r0.f31941e = r3
            java.lang.Object r8 = r9.a(r8, r0)
            if (r8 != r1) goto L56
            return r1
        L56:
            r5 = r8
            r8 = r7
            r7 = r9
            r9 = r5
        L5a:
            com.hyprmx.android.sdk.core.m r9 = (com.hyprmx.android.sdk.core.m) r9
            boolean r9 = r9 instanceof com.hyprmx.android.sdk.core.k
            if (r9 == 0) goto Lab
            java.lang.String r9 = "newHyprMXController"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r9)
            java.lang.String r9 = "oldHyprMXController"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r9)
            com.hyprmx.android.sdk.core.b r8 = r8.f31753a
            com.hyprmx.android.sdk.placement.c r8 = r8.x()
            com.hyprmx.android.sdk.placement.h r8 = (com.hyprmx.android.sdk.placement.h) r8
            java.util.LinkedHashSet r8 = r8.f32130c
            java.util.Iterator r8 = r8.iterator()
        L78:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto La5
            java.lang.Object r9 = r8.next()
            com.hyprmx.android.sdk.placement.p r9 = (com.hyprmx.android.sdk.placement.p) r9
            r9.getClass()
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r9.f32138a = r7
            com.hyprmx.android.sdk.core.b r0 = r7.f31753a
            com.hyprmx.android.sdk.placement.c r0 = r0.x()
            com.hyprmx.android.sdk.placement.h r0 = (com.hyprmx.android.sdk.placement.h) r0
            java.util.LinkedHashSet r0 = r0.f32130c
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.collections.MutableSet<com.hyprmx.android.sdk.placement.PlacementImpl>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            java.util.Set r0 = kotlin.jvm.internal.TypeIntrinsics.asMutableSet(r0)
            r0.add(r9)
            goto L78
        La5:
            com.hyprmx.android.sdk.initialization.x r8 = new com.hyprmx.android.sdk.initialization.x
            r8.<init>(r7)
            goto Lb8
        Lab:
            com.hyprmx.android.sdk.core.b r7 = r7.f31753a
            com.hyprmx.android.sdk.core.js.a r7 = r7.r()
            com.hyprmx.android.sdk.core.js.c r7 = (com.hyprmx.android.sdk.core.js.c) r7
            r7.close()
            com.hyprmx.android.sdk.initialization.v r8 = com.hyprmx.android.sdk.initialization.v.f31961a
        Lb8:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hyprmx.android.sdk.initialization.u.a(com.hyprmx.android.sdk.core.x, java.lang.String, jc.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r11, long r12, jc.c r14) {
        /*
            r10 = this;
            boolean r0 = r14 instanceof com.hyprmx.android.sdk.initialization.q
            if (r0 == 0) goto L13
            r0 = r14
            com.hyprmx.android.sdk.initialization.q r0 = (com.hyprmx.android.sdk.initialization.q) r0
            int r1 = r0.f31944c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f31944c = r1
            goto L18
        L13:
            com.hyprmx.android.sdk.initialization.q r0 = new com.hyprmx.android.sdk.initialization.q
            r0.<init>(r10, r14)
        L18:
            java.lang.Object r14 = r0.f31942a
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f31944c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r14)
            goto L5f
        L29:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L31:
            kotlin.ResultKt.throwOnFailure(r14)
            com.hyprmx.android.sdk.network.f r6 = r10.f31958a
            com.hyprmx.android.sdk.network.a r4 = new com.hyprmx.android.sdk.network.a
            int r12 = (int) r12
            r13 = 11
            r4.<init>(r12, r13)
            r0.f31944c = r3
            r6.getClass()
            com.hyprmx.android.sdk.network.d r8 = new com.hyprmx.android.sdk.network.d
            r12 = 0
            r8.<init>(r12)
            kotlinx.coroutines.CoroutineDispatcher r12 = kotlinx.coroutines.Dispatchers.getIO()
            com.hyprmx.android.sdk.network.e r13 = new com.hyprmx.android.sdk.network.e
            r9 = 0
            java.lang.String r5 = "GET"
            r7 = 0
            r2 = r13
            r3 = r11
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            java.lang.Object r14 = kotlinx.coroutines.BuildersKt.withContext(r12, r13, r0)
            if (r14 != r1) goto L5f
            return r1
        L5f:
            com.hyprmx.android.sdk.network.q r14 = (com.hyprmx.android.sdk.network.q) r14
            boolean r11 = r14 instanceof com.hyprmx.android.sdk.network.p
            if (r11 == 0) goto L7d
            int r11 = r14.a()
            r12 = 200(0xc8, float:2.8E-43)
            if (r12 > r11) goto L7d
            r12 = 300(0x12c, float:4.2E-43)
            if (r11 >= r12) goto L7d
            com.hyprmx.android.sdk.network.p r14 = (com.hyprmx.android.sdk.network.p) r14
            java.lang.Object r11 = r14.f32011b
            java.lang.String r11 = (java.lang.String) r11
            com.hyprmx.android.sdk.initialization.n r12 = new com.hyprmx.android.sdk.initialization.n
            r12.<init>(r11)
            goto L82
        L7d:
            com.hyprmx.android.sdk.initialization.m r12 = new com.hyprmx.android.sdk.initialization.m
            r12.<init>()
        L82:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hyprmx.android.sdk.initialization.u.a(java.lang.String, long, jc.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(com.hyprmx.android.sdk.core.x r8, jc.c r9) {
        /*
            Method dump skipped, instruction units count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hyprmx.android.sdk.initialization.u.a(com.hyprmx.android.sdk.core.x, jc.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(long r15, com.hyprmx.android.sdk.core.x r17, java.lang.String r18, jc.c r19) {
        /*
            r14 = this;
            r0 = r19
            boolean r1 = r0 instanceof com.hyprmx.android.sdk.initialization.s
            if (r1 == 0) goto L16
            r1 = r0
            com.hyprmx.android.sdk.initialization.s r1 = (com.hyprmx.android.sdk.initialization.s) r1
            int r2 = r1.f31952c
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L16
            int r2 = r2 - r3
            r1.f31952c = r2
            r9 = r14
            goto L1c
        L16:
            com.hyprmx.android.sdk.initialization.s r1 = new com.hyprmx.android.sdk.initialization.s
            r9 = r14
            r1.<init>(r14, r0)
        L1c:
            java.lang.Object r0 = r1.f31950a
            java.lang.Object r10 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r1.f31952c
            r11 = 1
            if (r2 == 0) goto L35
            if (r2 != r11) goto L2d
            kotlin.ResultKt.throwOnFailure(r0)     // Catch: java.lang.Exception -> L56
            goto L53
        L2d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L35:
            kotlin.ResultKt.throwOnFailure(r0)
            r0 = 1000(0x3e8, float:1.401E-42)
            long r2 = (long) r0
            long r12 = r15 * r2
            com.hyprmx.android.sdk.initialization.t r0 = new com.hyprmx.android.sdk.initialization.t     // Catch: java.lang.Exception -> L56
            r8 = 0
            r2 = r0
            r3 = r14
            r4 = r18
            r5 = r15
            r7 = r17
            r2.<init>(r3, r4, r5, r7, r8)     // Catch: java.lang.Exception -> L56
            r1.f31952c = r11     // Catch: java.lang.Exception -> L56
            java.lang.Object r0 = kotlinx.coroutines.TimeoutKt.withTimeout(r12, r0, r1)     // Catch: java.lang.Exception -> L56
            if (r0 != r10) goto L53
            return r10
        L53:
            com.hyprmx.android.sdk.initialization.y r0 = (com.hyprmx.android.sdk.initialization.y) r0     // Catch: java.lang.Exception -> L56
            return r0
        L56:
            com.hyprmx.android.sdk.initialization.w r0 = com.hyprmx.android.sdk.initialization.w.f31962a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hyprmx.android.sdk.initialization.u.a(long, com.hyprmx.android.sdk.core.x, java.lang.String, jc.c):java.lang.Object");
    }
}
