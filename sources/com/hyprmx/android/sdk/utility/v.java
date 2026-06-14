package com.hyprmx.android.sdk.utility;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes7.dex */
public final class v extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f32290a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(Context context, jc.c cVar) {
        super(2, cVar);
        this.f32290a = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new v(this.f32290a, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((v) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        SharedPreferences sharedPreferences = this.f32290a.getSharedPreferences("hyprmx_prefs_internal", 0);
        HyprMXLog hyprMXLog = HyprMXLog.INSTANCE;
        HyprMXLog.isLoggingOverrideFromServerEnabled = sharedPreferences.getBoolean(HyprMXLog.PREF_ALL_LOGGING_ENABLED, false);
        return kotlin.m.f77947a;
    }
}
