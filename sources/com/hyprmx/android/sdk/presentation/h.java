package com.hyprmx.android.sdk.presentation;

import android.content.Intent;
import com.hyprmx.android.sdk.activity.HyprMXRequiredInformationActivity;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.utility.t0;
import com.hyprmx.android.sdk.utility.u0;
import com.hyprmx.android.sdk.utility.v0;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes7.dex */
public final class h extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f32194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f32195c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f32196d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j jVar, String str, String str2, jc.c cVar) {
        super(2, cVar);
        this.f32194b = jVar;
        this.f32195c = str;
        this.f32196d = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new h(this.f32194b, this.f32195c, this.f32196d, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((h) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        v0 t0Var;
        v0 t0Var2;
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.f32193a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            Intent intent = new Intent(this.f32194b.f32201c, (Class<?>) HyprMXRequiredInformationActivity.class);
            intent.setFlags(268435456);
            String str = this.f32195c;
            if (str == null || str.length() == 0) {
                t0Var = new t0("No required info to parse.", 0, null);
            } else {
                try {
                    JSONArray jSONArray = new JSONArray(str);
                    ArrayList arrayList = new ArrayList();
                    int length = jSONArray.length();
                    for (int i11 = 0; i11 < length; i11++) {
                        v0 v0VarA = com.hyprmx.android.sdk.api.data.n.a(jSONArray.get(i11).toString());
                        if (!(v0VarA instanceof u0)) {
                            if (v0VarA instanceof t0) {
                                t0Var = new t0(((t0) v0VarA).f32284a, ((t0) v0VarA).f32285b, ((t0) v0VarA).f32286c);
                                break;
                            }
                        } else {
                            arrayList.add(((u0) v0VarA).f32289a);
                        }
                    }
                    t0Var2 = new u0(arrayList);
                } catch (JSONException e10) {
                    t0Var2 = new t0("Exception parsing required information.", 1, e10);
                }
                t0Var = t0Var2;
            }
            if (t0Var instanceof u0) {
                j jVar = this.f32194b;
                com.hyprmx.android.sdk.core.b bVar = jVar.f32199a;
                com.hyprmx.android.sdk.activity.a.f31352b = bVar.a(jVar, bVar.a(), com.hyprmx.android.sdk.api.data.r.a(this.f32196d), (List) ((u0) t0Var).f32289a);
                this.f32194b.f32201c.startActivity(intent);
            } else if (t0Var instanceof t0) {
                HyprMXLog.e("Cancelling ad because Required Information is Invalid. " + ((t0) t0Var).f32284a);
                j jVar2 = this.f32194b;
                this.f32193a = 1;
                ((com.hyprmx.android.sdk.core.js.c) jVar2.f32202d).a("HYPRPresentationController.requiredInfoPresentationCancelled();");
                if (kotlin.m.f77947a == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return kotlin.m.f77947a;
    }
}
