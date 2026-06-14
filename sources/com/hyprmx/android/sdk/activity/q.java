package com.hyprmx.android.sdk.activity;

import androidx.core.app.ActivityCompat;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes7.dex */
public final class q extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f31431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HyprMXBaseViewController f31432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f31433c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(int i10, HyprMXBaseViewController hyprMXBaseViewController, String str, jc.c cVar) {
        super(2, cVar);
        this.f31431a = str;
        this.f31432b = hyprMXBaseViewController;
        this.f31433c = i10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        String str = this.f31431a;
        return new q(this.f31433c, this.f31432b, str, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((q) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        JSONArray jSONArray = new JSONArray(this.f31431a);
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            arrayList.add(jSONArray.getString(i10));
        }
        ActivityCompat.requestPermissions(this.f31432b.f31306a, (String[]) arrayList.toArray(new String[0]), this.f31433c);
        return kotlin.m.f77947a;
    }
}
