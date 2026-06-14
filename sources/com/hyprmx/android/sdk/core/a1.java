package com.hyprmx.android.sdk.core;

import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes7.dex */
public final class a1 extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d1 f31641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f31642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d1 f31643c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(d1 d1Var, jc.c cVar) {
        super(2, cVar);
        this.f31643c = d1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new a1(this.f31643c, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((a1) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|2|(1:(1:(2:6|28)(2:7|8))(1:9))(2:10|(1:12))|13|33|14|29|15|16|17|(1:27)(1:28)|(2:(1:32)|(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0062, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006b, code lost:
    
        com.hyprmx.android.sdk.utility.HyprMXLog.e("Error reading file for path " + r6, r1);
        r6 = null;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r1 = r5.f31642b
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L21
            if (r1 == r3) goto L1b
            if (r1 != r2) goto L13
            kotlin.ResultKt.throwOnFailure(r6)
            goto L80
        L13:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1b:
            com.hyprmx.android.sdk.core.d1 r1 = r5.f31641a
            kotlin.ResultKt.throwOnFailure(r6)
            goto L38
        L21:
            kotlin.ResultKt.throwOnFailure(r6)
            com.hyprmx.android.sdk.core.d1 r1 = r5.f31643c
            r5.f31641a = r1
            r5.f31642b = r3
            kotlinx.coroutines.CoroutineDispatcher r6 = r1.f31690b
            com.hyprmx.android.sdk.core.x0 r3 = new com.hyprmx.android.sdk.core.x0
            r3.<init>(r1, r4)
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r6, r3, r5)
            if (r6 != r0) goto L38
            return r0
        L38:
            java.lang.String r6 = (java.lang.String) r6
            r5.f31641a = r4
            r5.f31642b = r2
            r1.getClass()
            java.io.File r1 = new java.io.File
            r1.<init>(r6)
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.io.FileNotFoundException -> L62
            r2.<init>(r1)     // Catch: java.io.FileNotFoundException -> L62
            java.nio.charset.Charset r1 = kotlin.text.c.f78271b     // Catch: java.io.FileNotFoundException -> L62
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch: java.io.FileNotFoundException -> L62
            r3.<init>(r2, r1)     // Catch: java.io.FileNotFoundException -> L62
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.io.FileNotFoundException -> L62
            r2 = 8192(0x2000, float:1.148E-41)
            r1.<init>(r3, r2)     // Catch: java.io.FileNotFoundException -> L62
            java.lang.String r2 = kotlin.io.TextStreamsKt.readText(r1)     // Catch: java.lang.Throwable -> L64
            kotlin.io.CloseableKt.closeFinally(r1, r4)     // Catch: java.io.FileNotFoundException -> L62
            r6 = r2
            goto L7d
        L62:
            r1 = move-exception
            goto L6b
        L64:
            r2 = move-exception
            throw r2     // Catch: java.lang.Throwable -> L66
        L66:
            r3 = move-exception
            kotlin.io.CloseableKt.closeFinally(r1, r2)     // Catch: java.io.FileNotFoundException -> L62
            throw r3     // Catch: java.io.FileNotFoundException -> L62
        L6b:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Error reading file for path "
            r2.<init>(r3)
            r2.append(r6)
            java.lang.String r6 = r2.toString()
            com.hyprmx.android.sdk.utility.HyprMXLog.e(r6, r1)
            r6 = r4
        L7d:
            if (r6 != r0) goto L80
            return r0
        L80:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hyprmx.android.sdk.core.a1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
