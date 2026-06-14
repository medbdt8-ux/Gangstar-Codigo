package com.ironsource;

import android.adservices.measurement.MeasurementManager;
import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.view.MotionEvent;
import com.ironsource.C3411b4;
import com.ironsource.C3671q8;
import com.ironsource.InterfaceC3714t1;
import com.ironsource.sdk.utils.Logger;
import java.util.concurrent.Executors;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.r1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3680r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f38793a = new b(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final String f38794b;

    /* JADX INFO: renamed from: com.ironsource.r1$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f38795a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final C3671q8.e f38796b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        private final String f38797c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        private final JSONObject f38798d;

        public a(@NotNull String name, @NotNull C3671q8.e productType, @NotNull String demandSourceName, @NotNull JSONObject params) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(productType, "productType");
            Intrinsics.checkNotNullParameter(demandSourceName, "demandSourceName");
            Intrinsics.checkNotNullParameter(params, "params");
            this.f38795a = name;
            this.f38796b = productType;
            this.f38797c = demandSourceName;
            this.f38798d = params;
        }

        @NotNull
        public final String a() {
            return this.f38795a;
        }

        @NotNull
        public final C3671q8.e b() {
            return this.f38796b;
        }

        @NotNull
        public final String c() {
            return this.f38797c;
        }

        @NotNull
        public final JSONObject d() {
            return this.f38798d;
        }

        @NotNull
        public final String e() {
            return this.f38797c;
        }

        public boolean equals(@Nullable Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f38795a, aVar.f38795a) && this.f38796b == aVar.f38796b && Intrinsics.areEqual(this.f38797c, aVar.f38797c) && Intrinsics.areEqual(this.f38798d.toString(), aVar.f38798d.toString());
        }

        @NotNull
        public final String f() {
            return this.f38795a;
        }

        @NotNull
        public final JSONObject g() {
            return this.f38798d;
        }

        @NotNull
        public final C3671q8.e h() {
            return this.f38796b;
        }

        public int hashCode() {
            return super.hashCode();
        }

        @NotNull
        public final JSONObject i() throws JSONException {
            JSONObject jSONObjectPut = new JSONObject(this.f38798d.toString()).put(C3411b4.i.f36666m, this.f38796b).put("demandSourceName", this.f38797c);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject(params.toStri…eName\", demandSourceName)");
            return jSONObjectPut;
        }

        @NotNull
        public String toString() {
            return "CallbackResult(name=" + this.f38795a + ", productType=" + this.f38796b + ", demandSourceName=" + this.f38797c + ", params=" + this.f38798d + ")";
        }

        @NotNull
        public final a a(@NotNull String name, @NotNull C3671q8.e productType, @NotNull String demandSourceName, @NotNull JSONObject params) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(productType, "productType");
            Intrinsics.checkNotNullParameter(demandSourceName, "demandSourceName");
            Intrinsics.checkNotNullParameter(params, "params");
            return new a(name, productType, demandSourceName, params);
        }

        public static /* synthetic */ a a(a aVar, String str, C3671q8.e eVar, String str2, JSONObject jSONObject, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = aVar.f38795a;
            }
            if ((i10 & 2) != 0) {
                eVar = aVar.f38796b;
            }
            if ((i10 & 4) != 0) {
                str2 = aVar.f38797c;
            }
            if ((i10 & 8) != 0) {
                jSONObject = aVar.f38798d;
            }
            return aVar.a(str, eVar, str2, jSONObject);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.r1$b */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: com.ironsource.r1$c */
    @kotlin.coroutines.jvm.internal.c(c = "com.ironsource.sdk.controller.androidSandbox.AndroidSandboxJSHandler$handleAttributionClick$1", f = "AndroidSandboxJSHandler.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f38799a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ MeasurementManager f38801c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Uri f38802d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ MotionEvent f38803e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(MeasurementManager measurementManager, Uri uri, MotionEvent motionEvent, jc.c<? super c> cVar) {
            super(2, cVar);
            this.f38801c = measurementManager;
            this.f38802d = uri;
            this.f38803e = motionEvent;
        }

        @Override // oc.p
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((c) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return C3680r1.this.new c(this.f38801c, this.f38802d, this.f38803e, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f38799a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                C3680r1 c3680r1 = C3680r1.this;
                MeasurementManager measurementManager = this.f38801c;
                Uri uri = this.f38802d;
                Intrinsics.checkNotNullExpressionValue(uri, "uri");
                MotionEvent motionEvent = this.f38803e;
                this.f38799a = 1;
                if (c3680r1.a(measurementManager, uri, motionEvent, this) == coroutine_suspended) {
                    return coroutine_suspended;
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

    /* JADX INFO: renamed from: com.ironsource.r1$d */
    @kotlin.coroutines.jvm.internal.c(c = "com.ironsource.sdk.controller.androidSandbox.AndroidSandboxJSHandler$handleAttributionImpression$1", f = "AndroidSandboxJSHandler.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f38804a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ MeasurementManager f38806c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Uri f38807d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(MeasurementManager measurementManager, Uri uri, jc.c<? super d> cVar) {
            super(2, cVar);
            this.f38806c = measurementManager;
            this.f38807d = uri;
        }

        @Override // oc.p
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((d) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return C3680r1.this.new d(this.f38806c, this.f38807d, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f38804a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                C3680r1 c3680r1 = C3680r1.this;
                MeasurementManager measurementManager = this.f38806c;
                Uri uri = this.f38807d;
                Intrinsics.checkNotNullExpressionValue(uri, "uri");
                this.f38804a = 1;
                if (c3680r1.a(measurementManager, uri, null, this) == coroutine_suspended) {
                    return coroutine_suspended;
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

    static {
        String name = b.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "this::class.java.name");
        f38794b = name;
    }

    @NotNull
    public final a a(@NotNull Context context, @NotNull InterfaceC3714t1 message) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(message, "message");
        if (message instanceof InterfaceC3714t1.a) {
            return a(context, (InterfaceC3714t1.a) message);
        }
        throw new NoWhenBranchMatchedException();
    }

    private final a a(Context context, InterfaceC3714t1.a aVar) {
        MeasurementManager measurementManagerA = C3542j0.a(context);
        if (measurementManagerA == null) {
            Logger.i(f38794b, "could not obtain measurement manager");
            return a(aVar, "could not obtain measurement manager");
        }
        try {
            if (aVar instanceof InterfaceC3714t1.a.b) {
                return a(aVar, measurementManagerA);
            }
            if (aVar instanceof InterfaceC3714t1.a.C0464a) {
                return a((InterfaceC3714t1.a.C0464a) aVar, measurementManagerA);
            }
            throw new NoWhenBranchMatchedException();
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            return a(aVar, "failed to handle attribution, message: " + e10.getMessage());
        }
    }

    private final a a(InterfaceC3714t1.a aVar, MeasurementManager measurementManager) throws InterruptedException {
        BuildersKt__BuildersKt.runBlocking$default(null, new d(measurementManager, Uri.parse(aVar.b()), null), 1, null);
        return a(aVar);
    }

    private final a a(InterfaceC3714t1.a.C0464a c0464a, MeasurementManager measurementManager) throws InterruptedException {
        Uri uri = Uri.parse(c0464a.b());
        long jUptimeMillis = SystemClock.uptimeMillis();
        BuildersKt__BuildersKt.runBlocking$default(null, new c(measurementManager, uri, MotionEvent.obtain(jUptimeMillis, jUptimeMillis, c0464a.n(), c0464a.o().c(), c0464a.o().d(), c0464a.p()), null), 1, null);
        return a(c0464a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"NewApi"})
    public final Object a(MeasurementManager measurementManager, Uri uri, MotionEvent motionEvent, jc.c<? super kotlin.m> cVar) {
        jc.e eVar = new jc.e(kotlin.coroutines.intrinsics.a.intercepted(cVar));
        measurementManager.registerSource(uri, motionEvent, Executors.newSingleThreadExecutor(), C3697s1.a(eVar));
        Object orThrow = eVar.getOrThrow();
        if (orThrow == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(cVar);
        }
        return orThrow == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? orThrow : kotlin.m.f77947a;
    }

    private final a a(InterfaceC3714t1.a aVar) throws JSONException {
        JSONObject params = new JSONObject().put("params", new JSONObject().put("type", aVar instanceof InterfaceC3714t1.a.C0464a ? "click" : "impression"));
        String strA = aVar.a();
        C3671q8.e eVarD = aVar.d();
        String strE = aVar.e();
        Intrinsics.checkNotNullExpressionValue(params, "params");
        return new a(strA, eVarD, strE, params);
    }

    private final a a(InterfaceC3714t1 interfaceC3714t1, String str) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("reason", str).put("type", interfaceC3714t1 instanceof InterfaceC3714t1.a.C0464a ? "click" : "impression");
        String strC = interfaceC3714t1.c();
        C3671q8.e eVarD = interfaceC3714t1.d();
        String strE = interfaceC3714t1.e();
        JSONObject jSONObjectPut2 = new JSONObject().put("params", jSONObjectPut);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "JSONObject().put(\"params\", payload)");
        return new a(strC, eVarD, strE, jSONObjectPut2);
    }
}
