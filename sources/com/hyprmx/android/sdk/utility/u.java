package com.hyprmx.android.sdk.utility;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes7.dex */
public final class u extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f32287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f32288b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(Context context, boolean z10, jc.c cVar) {
        super(2, cVar);
        this.f32287a = z10;
        this.f32288b = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new u(this.f32288b, this.f32287a, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((u) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        HyprMXLog hyprMXLog = HyprMXLog.INSTANCE;
        HyprMXLog.isLoggingOverrideFromServerEnabled = this.f32287a;
        SharedPreferences.Editor editorEdit = this.f32288b.getSharedPreferences("hyprmx_prefs_internal", 0).edit();
        editorEdit.putBoolean(HyprMXLog.PREF_ALL_LOGGING_ENABLED, this.f32287a);
        return Boxing.boxBoolean(editorEdit.commit());
    }
}
