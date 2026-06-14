package com.hyprmx.android.sdk.network;

import com.hyprmx.android.sdk.utility.HyprMXLog;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.s;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class h extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f31996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f31997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f31998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f31999e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f32000f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f32001g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f32002h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(String str, String str2, String str3, i iVar, String str4, String str5, String str6, jc.c cVar) {
        super(2, cVar);
        this.f31996b = str;
        this.f31997c = str2;
        this.f31998d = str3;
        this.f31999e = iVar;
        this.f32000f = str4;
        this.f32001g = str5;
        this.f32002h = str6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new h(this.f31996b, this.f31997c, this.f31998d, this.f31999e, this.f32000f, this.f32001g, this.f32002h, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((h) create((s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        Object objWithContext;
        q qVar;
        com.hyprmx.android.sdk.core.js.a aVar;
        String str;
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.f31995a;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                HyprMXLog.d("Network request " + this.f31996b + " to " + this.f31997c + " with method " + this.f31998d);
                f fVar = this.f31999e.f32003a;
                String str2 = this.f31997c;
                String str3 = this.f32000f;
                String str4 = this.f31998d;
                a aVarA = j.a(this.f32001g);
                g gVar = new g(null);
                this.f31995a = 1;
                fVar.getClass();
                objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new e(str2, aVarA, str4, fVar, str3, gVar, null), this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objWithContext = obj;
            }
            qVar = (q) objWithContext;
        } catch (IllegalArgumentException e10) {
            HyprMXLog.e("Error making request to url: " + e10.getMessage());
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", -1);
            jSONObject.put("error", "Exception making network request");
            ((com.hyprmx.android.sdk.core.js.c) this.f31999e.f32004b).a(this.f32002h + "('" + this.f31996b + "', " + jSONObject + ");");
        }
        if (!(qVar instanceof p)) {
            if (qVar instanceof o) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", qVar.a());
                jSONObject2.put("error", ((o) qVar).f32009b);
                aVar = this.f31999e.f32004b;
                str = this.f32002h + "('" + this.f31996b + "', " + jSONObject2 + ");";
            }
            this.f31999e.f32007e.put(this.f31996b, null);
            return kotlin.m.f77947a;
        }
        HyprMXLog.d("Network response returned with " + ((String) ((p) qVar).f32011b));
        JSONObject jSONObject3 = new JSONObject();
        j.a(jSONObject3, ((p) qVar).f32012c);
        jSONObject3.put("code", qVar.a());
        jSONObject3.put("body", ((p) qVar).f32011b);
        aVar = this.f31999e.f32004b;
        str = this.f32002h + "('" + this.f31996b + "', " + jSONObject3 + ");";
        ((com.hyprmx.android.sdk.core.js.c) aVar).a(str);
        this.f31999e.f32007e.put(this.f31996b, null);
        return kotlin.m.f77947a;
    }
}
