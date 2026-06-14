package com.hyprmx.android.sdk.utility;

import android.content.Context;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes7.dex */
public final class a1 extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f32216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f32217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f32218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f32219d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f32220e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(Context context, b1 b1Var, String str, jc.c cVar) {
        super(2, cVar);
        this.f32218c = context;
        this.f32219d = b1Var;
        this.f32220e = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new a1(this.f32218c, this.f32219d, this.f32220e, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((a1) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00f7 A[Catch: Exception -> 0x0024, TryCatch #0 {Exception -> 0x0024, blocks: (B:9:0x001f, B:58:0x015f, B:16:0x0031, B:55:0x013f, B:17:0x0036, B:43:0x00f1, B:45:0x00f7, B:47:0x0104, B:49:0x0111, B:51:0x0119, B:60:0x0167, B:62:0x016b, B:64:0x0171, B:65:0x0176, B:40:0x00bc), top: B:68:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0167 A[Catch: Exception -> 0x0024, TryCatch #0 {Exception -> 0x0024, blocks: (B:9:0x001f, B:58:0x015f, B:16:0x0031, B:55:0x013f, B:17:0x0036, B:43:0x00f1, B:45:0x00f7, B:47:0x0104, B:49:0x0111, B:51:0x0119, B:60:0x0167, B:62:0x016b, B:64:0x0171, B:65:0x0176, B:40:0x00bc), top: B:68:0x0013 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hyprmx.android.sdk.utility.a1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
