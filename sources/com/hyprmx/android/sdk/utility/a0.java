package com.hyprmx.android.sdk.utility;

import android.graphics.Bitmap;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes7.dex */
public final class a0 extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Bitmap f32212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f32213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k0 f32214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f32215d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(k0 k0Var, String str, jc.c cVar) {
        super(2, cVar);
        this.f32214c = k0Var;
        this.f32215d = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new a0(this.f32214c, this.f32215d, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((a0) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0080  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r1 = r6.f32213b
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L21
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L15
            android.graphics.Bitmap r0 = r6.f32212a
            kotlin.ResultKt.throwOnFailure(r7)
            goto L6f
        L15:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1d:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L46
        L21:
            kotlin.ResultKt.throwOnFailure(r7)
            com.hyprmx.android.sdk.utility.k0 r7 = r6.f32214c
            java.util.HashSet r7 = r7.f32265e
            java.lang.String r1 = r6.f32215d
            r7.add(r1)
            com.hyprmx.android.sdk.utility.k0 r7 = r6.f32214c
            java.lang.String r1 = r6.f32215d
            r6.f32213b = r3
            r7.getClass()
            kotlinx.coroutines.CoroutineDispatcher r3 = kotlinx.coroutines.Dispatchers.getIO()
            com.hyprmx.android.sdk.utility.d0 r5 = new com.hyprmx.android.sdk.utility.d0
            r5.<init>(r7, r1, r4)
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r3, r5, r6)
            if (r7 != r0) goto L46
            return r0
        L46:
            android.graphics.Bitmap r7 = (android.graphics.Bitmap) r7
            if (r7 == 0) goto L6e
            com.hyprmx.android.sdk.utility.k0 r1 = r6.f32214c
            java.lang.String r3 = r6.f32215d
            r6.f32212a = r7
            r6.f32213b = r2
            r1.getClass()
            kotlinx.coroutines.CoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getIO()
            com.hyprmx.android.sdk.utility.i0 r5 = new com.hyprmx.android.sdk.utility.i0
            r5.<init>(r7, r1, r3, r4)
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r2, r5, r6)
            java.lang.Object r2 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            if (r1 != r2) goto L69
            goto L6b
        L69:
            kotlin.m r1 = kotlin.m.f77947a
        L6b:
            if (r1 != r0) goto L6e
            return r0
        L6e:
            r0 = r7
        L6f:
            com.hyprmx.android.sdk.utility.k0 r7 = r6.f32214c
            java.util.HashSet r7 = r7.f32265e
            java.lang.String r1 = r6.f32215d
            r7.remove(r1)
            if (r0 == 0) goto L80
            com.hyprmx.android.sdk.utility.u0 r7 = new com.hyprmx.android.sdk.utility.u0
            r7.<init>(r0)
            goto L88
        L80:
            com.hyprmx.android.sdk.utility.t0 r7 = new com.hyprmx.android.sdk.utility.t0
            java.lang.String r0 = "Failed to download and cache image"
            r1 = 0
            r7.<init>(r0, r1, r4)
        L88:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hyprmx.android.sdk.utility.a0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
