package com.hyprmx.android.sdk.activity;

import com.hyprmx.android.sdk.utility.g1;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class t extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f31443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HyprMXBaseViewController f31444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f31445c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(HyprMXBaseViewController hyprMXBaseViewController, String str, jc.c cVar, boolean z10) {
        super(2, cVar);
        this.f31443a = str;
        this.f31444b = hyprMXBaseViewController;
        this.f31445c = z10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new t(this.f31444b, this.f31443a, cVar, this.f31445c);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((t) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        e eVar;
        int iA;
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        if (Intrinsics.areEqual(this.f31443a, "portrait")) {
            eVar = this.f31444b.f31308c;
            iA = 1;
        } else if (Intrinsics.areEqual(this.f31443a, "landscape")) {
            eVar = this.f31444b.f31308c;
            iA = 6;
        } else {
            if (this.f31445c) {
                if (Intrinsics.areEqual(this.f31443a, "none")) {
                    eVar = this.f31444b.f31308c;
                    iA = 4;
                }
                return kotlin.m.f77947a;
            }
            iA = g1.a(this.f31444b.f31306a);
            eVar = this.f31444b.f31308c;
        }
        ((HyprMXOfferViewerActivity) eVar).setRequestedOrientation(iA);
        return kotlin.m.f77947a;
    }
}
