package com.hyprmx.android.sdk.utility;

import android.graphics.Bitmap;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes7.dex */
public final class d0 extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Bitmap f32232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f32233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f32235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k0 f32236e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(k0 k0Var, String str, jc.c cVar) {
        super(2, cVar);
        this.f32235d = str;
        this.f32236e = k0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new d0(this.f32236e, this.f32235d, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((d0) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    /* JADX WARN: Path cross not found for [B:14:0x0074, B:19:0x0088], limit reached: 24 */
    /* JADX WARN: Path cross not found for [B:19:0x0088, B:14:0x0074], limit reached: 24 */
    /* JADX WARN: Removed duplicated region for block: B:11:0x006d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009f A[ADDED_TO_REGION] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x006b -> B:12:0x006e). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r1 = r14.f32234c
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 != r3) goto L14
            int r1 = r14.f32233b
            android.graphics.Bitmap r4 = r14.f32232a
            kotlin.ResultKt.throwOnFailure(r15)
            goto L6e
        L14:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L1c:
            kotlin.ResultKt.throwOnFailure(r15)
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            java.lang.String r1 = "---fetchBitmap("
            r15.<init>(r1)
            java.lang.String r1 = r14.f32235d
            r15.append(r1)
            r1 = 41
            r15.append(r1)
            java.lang.String r15 = r15.toString()
            com.hyprmx.android.sdk.utility.HyprMXLog.d(r15)
            com.hyprmx.android.sdk.utility.k0 r15 = r14.f32236e
            int r15 = r15.f32264d
            r1 = r15
            r4 = r2
        L3d:
            com.hyprmx.android.sdk.utility.k0 r15 = r14.f32236e
            com.hyprmx.android.sdk.network.f r9 = r15.f32262b
            java.lang.String r6 = r14.f32235d
            com.hyprmx.android.sdk.utility.c0 r11 = new com.hyprmx.android.sdk.utility.c0
            r11.<init>(r2)
            r14.f32232a = r4
            r14.f32233b = r1
            r14.f32234c = r3
            com.hyprmx.android.sdk.network.a r7 = new com.hyprmx.android.sdk.network.a
            r15 = 0
            r5 = 15
            r7.<init>(r15, r5)
            r9.getClass()
            kotlinx.coroutines.CoroutineDispatcher r15 = kotlinx.coroutines.Dispatchers.getIO()
            com.hyprmx.android.sdk.network.e r13 = new com.hyprmx.android.sdk.network.e
            r10 = 0
            r12 = 0
            java.lang.String r8 = "GET"
            r5 = r13
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            java.lang.Object r15 = kotlinx.coroutines.BuildersKt.withContext(r15, r13, r14)
            if (r15 != r0) goto L6e
            return r0
        L6e:
            com.hyprmx.android.sdk.network.q r15 = (com.hyprmx.android.sdk.network.q) r15
            boolean r5 = r15 instanceof com.hyprmx.android.sdk.network.p
            if (r5 == 0) goto L88
            int r5 = r15.a()
            r6 = 200(0xc8, float:2.8E-43)
            if (r6 > r5) goto L88
            r6 = 300(0x12c, float:4.2E-43)
            if (r5 >= r6) goto L88
            com.hyprmx.android.sdk.network.p r15 = (com.hyprmx.android.sdk.network.p) r15
            java.lang.Object r15 = r15.f32011b
            android.graphics.Bitmap r15 = (android.graphics.Bitmap) r15
            r4 = r15
            goto L9b
        L88:
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            java.lang.String r5 = "error fetching bitmap "
            r15.<init>(r5)
            java.lang.String r5 = r14.f32235d
            r15.append(r5)
            java.lang.String r15 = r15.toString()
            com.hyprmx.android.sdk.utility.HyprMXLog.e(r15)
        L9b:
            int r1 = r1 + (-1)
            if (r1 <= 0) goto La1
            if (r4 == 0) goto L3d
        La1:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hyprmx.android.sdk.utility.d0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
