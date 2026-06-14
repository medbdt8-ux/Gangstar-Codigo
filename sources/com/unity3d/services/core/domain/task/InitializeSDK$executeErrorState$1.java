package com.unity3d.services.core.domain.task;

import androidx.compose.material.MenuKt;
import kotlin.Result;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@c(c = "com.unity3d.services.core.domain.task.InitializeSDK", f = "InitializeSDK.kt", i = {}, l = {MenuKt.InTransitionDuration}, m = "executeErrorState-BWLJW6A", n = {}, s = {})
final class InitializeSDK$executeErrorState$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InitializeSDK this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InitializeSDK$executeErrorState$1(InitializeSDK initializeSDK, jc.c<? super InitializeSDK$executeErrorState$1> cVar) {
        super(cVar);
        this.this$0 = initializeSDK;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM7787executeErrorStateBWLJW6A = this.this$0.m7787executeErrorStateBWLJW6A(null, null, null, this);
        return objM7787executeErrorStateBWLJW6A == a.getCOROUTINE_SUSPENDED() ? objM7787executeErrorStateBWLJW6A : Result.m8230boximpl(objM7787executeErrorStateBWLJW6A);
    }
}
