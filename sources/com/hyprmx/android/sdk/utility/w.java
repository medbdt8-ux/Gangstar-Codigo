package com.hyprmx.android.sdk.utility;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: loaded from: classes7.dex */
public final class w extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f32292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x f32293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f32294d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(long j10, x xVar, String str, jc.c cVar) {
        super(2, cVar);
        this.f32292b = j10;
        this.f32293c = xVar;
        this.f32294d = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new w(this.f32292b, this.f32293c, this.f32294d, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((w) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.f32291a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            long j10 = this.f32292b;
            this.f32291a = 1;
            if (DelayKt.delay(j10, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        String str = (String) this.f32293c.f32298d.get(this.f32294d);
        if (str != null) {
            ((com.hyprmx.android.sdk.core.js.c) this.f32293c.f32295a).a(str);
        }
        this.f32293c.f32297c.remove(this.f32294d);
        this.f32293c.f32298d.remove(this.f32294d);
        return kotlin.m.f77947a;
    }
}
