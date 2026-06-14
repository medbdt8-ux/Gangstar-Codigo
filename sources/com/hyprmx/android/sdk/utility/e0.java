package com.hyprmx.android.sdk.utility;

import android.graphics.Bitmap;
import java.lang.ref.SoftReference;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes7.dex */
public final class e0 extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k0 f32239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f32240c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(k0 k0Var, String str, jc.c cVar) {
        super(2, cVar);
        this.f32239b = k0Var;
        this.f32240c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new e0(this.f32239b, this.f32240c, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((e0) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Bitmap bitmap;
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.f32238a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            SoftReference softReference = (SoftReference) this.f32239b.f32263c.get(this.f32240c);
            if (softReference != null && (bitmap = (Bitmap) softReference.get()) != null) {
                return bitmap;
            }
            k0 k0Var = this.f32239b;
            String str = this.f32240c;
            this.f32238a = 1;
            k0Var.getClass();
            obj = BuildersKt.withContext(Dispatchers.getIO(), new f0(k0Var, str, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return (Bitmap) obj;
    }
}
