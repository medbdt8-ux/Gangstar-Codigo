package com.hyprmx.android.sdk.utility;

import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes7.dex */
public final class j0 extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f32258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k0 f32259c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(k0 k0Var, String str, jc.c cVar) {
        super(2, cVar);
        this.f32258b = str;
        this.f32259c = k0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new j0(this.f32259c, this.f32258b, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((j0) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a3  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r1 = r7.f32257a
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L27
            if (r1 == r4) goto L23
            if (r1 == r3) goto L1f
            if (r1 != r2) goto L17
            kotlin.ResultKt.throwOnFailure(r8)
            goto L96
        L17:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1f:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L7c
        L23:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5b
        L27:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r1 = "fetching ["
            r8.<init>(r1)
            java.lang.String r1 = r7.f32258b
            r8.append(r1)
            r1 = 93
            r8.append(r1)
            java.lang.String r8 = r8.toString()
            com.hyprmx.android.sdk.utility.HyprMXLog.d(r8)
            com.hyprmx.android.sdk.utility.k0 r8 = r7.f32259c
            java.lang.String r1 = r7.f32258b
            r7.f32257a = r4
            r8.getClass()
            kotlinx.coroutines.CoroutineDispatcher r4 = kotlinx.coroutines.Dispatchers.getIO()
            com.hyprmx.android.sdk.utility.g0 r6 = new com.hyprmx.android.sdk.utility.g0
            r6.<init>(r8, r1, r5)
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r4, r6, r7)
            if (r8 != r0) goto L5b
            return r0
        L5b:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 != 0) goto L7d
            com.hyprmx.android.sdk.utility.k0 r8 = r7.f32259c
            java.lang.String r1 = r7.f32258b
            r7.f32257a = r3
            r8.getClass()
            kotlinx.coroutines.CoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getIO()
            com.hyprmx.android.sdk.utility.a0 r3 = new com.hyprmx.android.sdk.utility.a0
            r3.<init>(r8, r1, r5)
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r2, r3, r7)
            if (r8 != r0) goto L7c
            return r0
        L7c:
            return r8
        L7d:
            com.hyprmx.android.sdk.utility.k0 r8 = r7.f32259c
            java.lang.String r1 = r7.f32258b
            r7.f32257a = r2
            r8.getClass()
            kotlinx.coroutines.CoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getIO()
            com.hyprmx.android.sdk.utility.e0 r3 = new com.hyprmx.android.sdk.utility.e0
            r3.<init>(r8, r1, r5)
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r2, r3, r7)
            if (r8 != r0) goto L96
            return r0
        L96:
            android.graphics.Bitmap r8 = (android.graphics.Bitmap) r8
            if (r8 != 0) goto La3
            com.hyprmx.android.sdk.utility.t0 r8 = new com.hyprmx.android.sdk.utility.t0
            java.lang.String r0 = "Failed to retrieve image from cache"
            r1 = 0
            r8.<init>(r0, r1, r5)
            goto La9
        La3:
            com.hyprmx.android.sdk.utility.u0 r0 = new com.hyprmx.android.sdk.utility.u0
            r0.<init>(r8)
            r8 = r0
        La9:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hyprmx.android.sdk.utility.j0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
