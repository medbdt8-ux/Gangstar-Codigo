package com.hyprmx.android.sdk.analytics;

import android.content.Context;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.utility.l;
import com.hyprmx.android.sdk.utility.n;
import com.hyprmx.android.sdk.utility.o;
import com.hyprmx.android.sdk.utility.q;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.m;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.s;
import oc.p;

/* JADX INFO: loaded from: classes7.dex */
public final class i extends SuspendLambda implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f31479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f31480c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, Context context, jc.c cVar) {
        super(2, cVar);
        this.f31479b = jVar;
        this.f31480c = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new i(this.f31479b, this.f31480c, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((i) create((s) obj, (jc.c) obj2)).invokeSuspend(m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.f31478a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            n nVar = this.f31479b.f31485e;
            Context context = this.f31480c;
            this.f31478a = 1;
            ((com.hyprmx.android.sdk.utility.m) nVar).getClass();
            obj = BuildersKt.withContext(Dispatchers.getIO(), new l(context, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        q qVar = (q) obj;
        if (qVar instanceof com.hyprmx.android.sdk.utility.p) {
            com.hyprmx.android.sdk.utility.p pVar = (com.hyprmx.android.sdk.utility.p) qVar;
            this.f31479b.f31486f = pVar.f32271a;
            this.f31479b.f31487g = pVar.f32272b;
        } else if (qVar instanceof o) {
            HyprMXLog.d("gaid fetched failed");
        }
        return m.f77947a;
    }
}
