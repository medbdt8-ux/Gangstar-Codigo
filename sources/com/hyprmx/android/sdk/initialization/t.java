package com.hyprmx.android.sdk.initialization;

import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes7.dex */
public final class t extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f31954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f31955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f31956d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.hyprmx.android.sdk.core.x f31957e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(u uVar, String str, long j10, com.hyprmx.android.sdk.core.x xVar, jc.c cVar) {
        super(2, cVar);
        this.f31954b = uVar;
        this.f31955c = str;
        this.f31956d = j10;
        this.f31957e = xVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new t(this.f31954b, this.f31955c, this.f31956d, this.f31957e, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((t) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0050 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r1 = r8.f31953a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r9)
            goto L4a
        L12:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1a:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L33
        L1e:
            kotlin.ResultKt.throwOnFailure(r9)
            com.hyprmx.android.sdk.initialization.u r9 = r8.f31954b
            java.lang.String r1 = r8.f31955c
            long r4 = r8.f31956d
            r6 = 1000(0x3e8, double:4.94E-321)
            long r4 = r4 * r6
            r8.f31953a = r3
            java.lang.Object r9 = r9.a(r1, r4, r8)
            if (r9 != r0) goto L33
            return r0
        L33:
            com.hyprmx.android.sdk.initialization.o r9 = (com.hyprmx.android.sdk.initialization.o) r9
            boolean r1 = r9 instanceof com.hyprmx.android.sdk.initialization.n
            if (r1 == 0) goto L51
            com.hyprmx.android.sdk.initialization.u r1 = r8.f31954b
            com.hyprmx.android.sdk.initialization.n r9 = (com.hyprmx.android.sdk.initialization.n) r9
            java.lang.String r9 = r9.f31936a
            com.hyprmx.android.sdk.core.x r3 = r8.f31957e
            r8.f31953a = r2
            java.lang.Object r9 = r1.a(r3, r9, r8)
            if (r9 != r0) goto L4a
            return r0
        L4a:
            com.hyprmx.android.sdk.initialization.y r9 = (com.hyprmx.android.sdk.initialization.y) r9
            boolean r0 = r9 instanceof com.hyprmx.android.sdk.initialization.x
            if (r0 == 0) goto L51
            return r9
        L51:
            com.hyprmx.android.sdk.initialization.v r9 = com.hyprmx.android.sdk.initialization.v.f31961a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hyprmx.android.sdk.initialization.t.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
