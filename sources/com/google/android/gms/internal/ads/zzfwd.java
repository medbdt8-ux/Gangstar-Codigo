package com.google.android.gms.internal.ads;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes6.dex */
final class zzfwd extends SuspendLambda implements oc.p {
    int zza;
    final /* synthetic */ zzfwo zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzfwd(zzfwo zzfwoVar, String str, jc.c cVar) {
        super(2, cVar);
        this.zzb = zzfwoVar;
        this.zzc = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new zzfwd(this.zzb, this.zzc, cVar);
    }

    @Override // oc.p
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfwd) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i10 == 0) {
            zzfwo zzfwoVar = this.zzb;
            String str = this.zzc;
            this.zza = 1;
            if (zzfwoVar.zzi(str, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return kotlin.m.f77947a;
    }
}
