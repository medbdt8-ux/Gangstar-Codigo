package com.hyprmx.android.sdk.placement;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Result;
import kotlin.coroutines.ContinuationKt;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class n extends FunctionReferenceImpl implements oc.l {
    public n(jc.e eVar) {
        super(1, eVar, ContinuationKt.class, CampaignEx.JSON_NATIVE_VIDEO_RESUME, "resume(Lkotlin/coroutines/Continuation;Ljava/lang/Object;)V", 1);
    }

    @Override // oc.l
    public final Object invoke(Object obj) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        ((jc.c) this.receiver).resumeWith(Result.m8231constructorimpl(bool));
        return kotlin.m.f77947a;
    }
}
