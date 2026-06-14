package com.hyprmx.android.sdk.audio;

import com.hyprmx.android.sdk.core.HyprMXIf;
import com.hyprmx.android.sdk.core.n0;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import oc.p;

/* JADX INFO: loaded from: classes7.dex */
public final class g extends SuspendLambda implements p {
    public g(jc.c cVar) {
        super(2, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new g(cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return new g((jc.c) obj2).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        HyprMXIf.HyprMXAudioAdListener hyprMXAudioAdListener = n0.f31712a.f31663j;
        if (hyprMXAudioAdListener != null) {
            hyprMXAudioAdListener.onAdAudioStart();
        }
        return kotlin.m.f77947a;
    }
}
