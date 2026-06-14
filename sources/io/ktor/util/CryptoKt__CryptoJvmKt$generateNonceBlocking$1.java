package io.ktor.util;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.util.CryptoKt__CryptoJvmKt$generateNonceBlocking$1", f = "CryptoJvm.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, s = {})
final class CryptoKt__CryptoJvmKt$generateNonceBlocking$1 extends SuspendLambda implements oc.p {
    int label;

    CryptoKt__CryptoJvmKt$generateNonceBlocking$1(jc.c cVar) {
        super(2, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
        return new CryptoKt__CryptoJvmKt$generateNonceBlocking$1(cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            Channel seedChannel = NonceKt.getSeedChannel();
            this.label = 1;
            obj = seedChannel.receive(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }

    @Override // oc.p
    public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super String> cVar) {
        return ((CryptoKt__CryptoJvmKt$generateNonceBlocking$1) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
    }
}
