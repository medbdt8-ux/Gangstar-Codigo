package com.hyprmx.android.sdk.overlay;

import androidx.core.app.ActivityCompat;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes7.dex */
public final class c0 extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j0 f32036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f32037b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f32038c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(j0 j0Var, String str, int i10, jc.c cVar) {
        super(2, cVar);
        this.f32036a = j0Var;
        this.f32037b = str;
        this.f32038c = i10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new c0(this.f32036a, this.f32037b, this.f32038c, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((c0) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        u uVar = this.f32036a.f32073a;
        if (uVar != null) {
            JSONArray jSONArray = new JSONArray(this.f32037b);
            Intrinsics.checkNotNullParameter(jSONArray, "<this>");
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                arrayList.add(jSONArray.getString(i10));
            }
            String[] permission = (String[]) arrayList.toArray(new String[0]);
            int i11 = this.f32038c;
            Intrinsics.checkNotNullParameter(permission, "permission");
            ActivityCompat.requestPermissions((HyprMXBrowserActivity) uVar, permission, i11);
        }
        return kotlin.m.f77947a;
    }
}
