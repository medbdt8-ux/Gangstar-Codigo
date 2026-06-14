package com.hyprmx.android.sdk.bidding;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.hyprmx.android.sdk.core.js.a f31632a;

    public e(com.hyprmx.android.sdk.core.js.a jsEngine) {
        Intrinsics.checkNotNullParameter(jsEngine, "jsEngine");
        this.f31632a = jsEngine;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.hyprmx.android.sdk.bidding.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r6, java.lang.String r7, jc.c r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.hyprmx.android.sdk.bidding.d
            if (r0 == 0) goto L13
            r0 = r8
            com.hyprmx.android.sdk.bidding.d r0 = (com.hyprmx.android.sdk.bidding.d) r0
            int r1 = r0.f31631c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f31631c = r1
            goto L18
        L13:
            com.hyprmx.android.sdk.bidding.d r0 = new com.hyprmx.android.sdk.bidding.d
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.f31629a
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f31631c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r8)
            goto L62
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            kotlin.ResultKt.throwOnFailure(r8)
            com.hyprmx.android.sdk.core.js.a r8 = r5.f31632a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "['"
            r2.<init>(r4)
            r2.append(r6)
            java.lang.String r6 = "', '"
            r2.append(r6)
            r2.append(r7)
            java.lang.String r6 = "']"
            r2.append(r6)
            java.lang.String r6 = r2.toString()
            r0.f31631c = r3
            com.hyprmx.android.sdk.core.js.c r8 = (com.hyprmx.android.sdk.core.js.c) r8
            com.hyprmx.android.sdk.core.f r7 = r8.f31706c
            java.lang.String r8 = "loadBid"
            java.lang.String r2 = "HYPRBiddingController"
            java.lang.Object r8 = r7.a(r8, r2, r6, r0)
            if (r8 != r1) goto L62
            return r1
        L62:
            java.lang.String r6 = "null cannot be cast to non-null type kotlin.Boolean"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8, r6)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hyprmx.android.sdk.bidding.e.a(java.lang.String, java.lang.String, jc.c):java.lang.Object");
    }

    @Override // com.hyprmx.android.sdk.bidding.a
    public final String p() {
        Object objB = ((com.hyprmx.android.sdk.core.js.c) this.f31632a).b("HYPRBiddingController.getSessionToken();");
        Intrinsics.checkNotNull(objB, "null cannot be cast to non-null type kotlin.String");
        return (String) objB;
    }
}
