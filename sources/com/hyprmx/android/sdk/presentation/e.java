package com.hyprmx.android.sdk.presentation;

import com.hyprmx.android.sdk.core.x;
import com.hyprmx.android.sdk.placement.HyprMXRewardedShowListener;
import com.hyprmx.android.sdk.placement.HyprMXShowListener;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f32185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f32186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f32187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f32188d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(j jVar, String str, String str2, int i10, jc.c cVar) {
        super(2, cVar);
        this.f32185a = jVar;
        this.f32186b = str;
        this.f32187c = str2;
        this.f32188d = i10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new e(this.f32185a, this.f32186b, this.f32187c, this.f32188d, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((e) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        com.hyprmx.android.sdk.placement.p pVarC = ((x) this.f32185a.f32203e).c(this.f32186b);
        Intrinsics.checkNotNull(pVarC, "null cannot be cast to non-null type com.hyprmx.android.sdk.placement.PlacementImpl");
        HyprMXShowListener hyprMXShowListener = pVarC.f32143f;
        if (hyprMXShowListener instanceof HyprMXRewardedShowListener) {
            ((HyprMXRewardedShowListener) hyprMXShowListener).onAdRewarded(pVarC, this.f32187c, this.f32188d);
        }
        return kotlin.m.f77947a;
    }
}
