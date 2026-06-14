package com.hyprmx.android.sdk.core;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes7.dex */
public final class d1 implements e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f31689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CoroutineDispatcher f31690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f31691c;

    public /* synthetic */ d1(Context context) {
        this(context, Dispatchers.getIO());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(jc.c r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.hyprmx.android.sdk.core.z0
            if (r0 == 0) goto L13
            r0 = r7
            com.hyprmx.android.sdk.core.z0 r0 = (com.hyprmx.android.sdk.core.z0) r0
            int r1 = r0.f31779d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f31779d = r1
            goto L18
        L13:
            com.hyprmx.android.sdk.core.z0 r0 = new com.hyprmx.android.sdk.core.z0
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f31777b
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f31779d
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3b
            if (r2 == r5) goto L35
            if (r2 != r4) goto L2d
            kotlin.ResultKt.throwOnFailure(r7)
            goto L6a
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L35:
            com.hyprmx.android.sdk.core.d1 r2 = r0.f31776a
            kotlin.ResultKt.throwOnFailure(r7)
            goto L51
        L3b:
            kotlin.ResultKt.throwOnFailure(r7)
            r0.f31776a = r6
            r0.f31779d = r5
            kotlinx.coroutines.CoroutineDispatcher r7 = r6.f31690b
            com.hyprmx.android.sdk.core.x0 r2 = new com.hyprmx.android.sdk.core.x0
            r2.<init>(r6, r3)
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r7, r2, r0)
            if (r7 != r1) goto L50
            return r1
        L50:
            r2 = r6
        L51:
            java.lang.String r7 = (java.lang.String) r7
            r0.f31776a = r3
            r0.f31779d = r4
            r2.getClass()
            java.io.File r0 = new java.io.File
            r0.<init>(r7)
            boolean r7 = r0.exists()
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)
            if (r7 != r1) goto L6a
            return r1
        L6a:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hyprmx.android.sdk.core.d1.a(jc.c):java.lang.Object");
    }

    public d1(Context applicationContext, CoroutineDispatcher ioDispatcher) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.f31689a = applicationContext;
        this.f31690b = ioDispatcher;
    }
}
