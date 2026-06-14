package com.hyprmx.android.sdk.core;

import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes7.dex */
public final class y0 extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f31768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f31769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d1 f31770c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(d1 d1Var, jc.c cVar) {
        super(2, cVar);
        this.f31770c = d1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new y0(this.f31770c, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((y0) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ac A[ORIG_RETURN, RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.io.IOException {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r1 = r7.f31769b
            r2 = 0
            r3 = 8192(0x2000, float:1.148E-41)
            java.lang.String r4 = "applicationContext.assets.open(jsFile)"
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L27
            if (r1 == r6) goto L21
            if (r1 != r5) goto L19
            java.lang.String r0 = r7.f31768a
            kotlin.ResultKt.throwOnFailure(r8)
            goto L7d
        L19:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L21:
            java.lang.String r1 = r7.f31768a
            kotlin.ResultKt.throwOnFailure(r8)
            goto L39
        L27:
            kotlin.ResultKt.throwOnFailure(r8)
            com.hyprmx.android.sdk.core.d1 r8 = r7.f31770c
            java.lang.String r1 = "sdk_core.min.js"
            r7.f31768a = r1
            r7.f31769b = r6
            java.lang.Object r8 = r8.a(r7)
            if (r8 != r0) goto L39
            return r0
        L39:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 != 0) goto L68
            com.hyprmx.android.sdk.core.d1 r8 = r7.f31770c
            android.content.Context r8 = r8.f31689a
            android.content.res.AssetManager r8 = r8.getAssets()
            java.io.InputStream r8 = r8.open(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r4)
            java.nio.charset.Charset r0 = kotlin.text.c.f78271b
            java.io.InputStreamReader r1 = new java.io.InputStreamReader
            r1.<init>(r8, r0)
            java.io.BufferedReader r8 = new java.io.BufferedReader
            r8.<init>(r1, r3)
            java.lang.String r0 = kotlin.io.TextStreamsKt.readText(r8)     // Catch: java.lang.Throwable -> L61
            goto La0
        L61:
            r0 = move-exception
            throw r0     // Catch: java.lang.Throwable -> L63
        L63:
            r1 = move-exception
            kotlin.io.CloseableKt.closeFinally(r8, r0)
            throw r1
        L68:
            com.hyprmx.android.sdk.core.d1 r8 = r7.f31770c
            r7.f31768a = r1
            r7.f31769b = r5
            kotlinx.coroutines.CoroutineDispatcher r5 = r8.f31690b
            com.hyprmx.android.sdk.core.a1 r6 = new com.hyprmx.android.sdk.core.a1
            r6.<init>(r8, r2)
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r5, r6, r7)
            if (r8 != r0) goto L7c
            return r0
        L7c:
            r0 = r1
        L7d:
            java.lang.String r8 = (java.lang.String) r8
            if (r8 != 0) goto Lac
            com.hyprmx.android.sdk.core.d1 r8 = r7.f31770c
            android.content.Context r8 = r8.f31689a
            android.content.res.AssetManager r8 = r8.getAssets()
            java.io.InputStream r8 = r8.open(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r4)
            java.nio.charset.Charset r0 = kotlin.text.c.f78271b
            java.io.InputStreamReader r1 = new java.io.InputStreamReader
            r1.<init>(r8, r0)
            java.io.BufferedReader r8 = new java.io.BufferedReader
            r8.<init>(r1, r3)
            java.lang.String r0 = kotlin.io.TextStreamsKt.readText(r8)     // Catch: java.lang.Throwable -> La5
        La0:
            kotlin.io.CloseableKt.closeFinally(r8, r2)
            r8 = r0
            goto Lac
        La5:
            r0 = move-exception
            throw r0     // Catch: java.lang.Throwable -> La7
        La7:
            r1 = move-exception
            kotlin.io.CloseableKt.closeFinally(r8, r0)
            throw r1
        Lac:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hyprmx.android.sdk.core.y0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
