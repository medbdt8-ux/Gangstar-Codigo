package com.hyprmx.android.sdk.footer;

import android.graphics.Bitmap;
import com.hyprmx.android.sdk.footer.FooterContract;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.utility.j0;
import com.hyprmx.android.sdk.utility.k0;
import com.hyprmx.android.sdk.utility.u0;
import com.hyprmx.android.sdk.utility.v0;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.m;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.s;
import oc.p;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends SuspendLambda implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f31791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f31792c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, f fVar, jc.c cVar) {
        super(2, cVar);
        this.f31791b = eVar;
        this.f31792c = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new d(this.f31791b, this.f31792c, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((d) create((s) obj, (jc.c) obj2)).invokeSuspend(m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.f31790a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            k0 k0Var = this.f31791b.f31796d;
            String str = this.f31792c.f31798a;
            this.f31790a = 1;
            k0Var.getClass();
            obj = BuildersKt.withContext(Dispatchers.getIO(), new j0(k0Var, str, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        v0 v0Var = (v0) obj;
        if (this.f31791b.f31795c.isContextInvalid()) {
            return m.f77947a;
        }
        if (v0Var instanceof u0) {
            FooterContract.View view = this.f31791b.f31795c;
            Bitmap bitmap = (Bitmap) ((u0) v0Var).f32289a;
            f fVar = this.f31792c;
            view.setIcon2(bitmap, fVar.f31800c, fVar.f31799b);
        } else {
            HyprMXLog.e("Unable to load footer icon2.");
        }
        return m.f77947a;
    }
}
