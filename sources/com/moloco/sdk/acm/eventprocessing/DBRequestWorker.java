package com.moloco.sdk.acm.eventprocessing;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.ironsource.N6;
import com.moloco.sdk.acm.db.MetricsDb;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.o0;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class DBRequestWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f47744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.moloco.sdk.acm.db.d f47745b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f47746c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f47747e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final oc.l f47748f;

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.acm.eventprocessing.DBRequestWorker", f = "DBWorkRequest.kt", i = {0}, l = {110}, m = "doWork", n = {"this"}, s = {"L$0"})
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f47749a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f47750b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f47752d;

        public a(jc.c<? super a> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f47750b = obj;
            this.f47752d |= Integer.MIN_VALUE;
            return DBRequestWorker.this.doWork(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DBRequestWorker(@NotNull Context context, @NotNull WorkerParameters params) {
        super(context, params);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        this.f47744a = "DBRequestWorker";
        this.f47745b = MetricsDb.f47706a.b(context).b();
        this.f47746c = getInputData().getString("url");
        Map mapMapOf = o0.mapOf(TuplesKt.to("AppKey", getInputData().getString("AppKey")), TuplesKt.to("AppBundle", getInputData().getString("AppBundle")), TuplesKt.to("AppVersion", getInputData().getString("AppVersion")), TuplesKt.to("OS", getInputData().getString("OS")), TuplesKt.to(N6.G, getInputData().getString(N6.G)), TuplesKt.to("SdkVersion", getInputData().getString("SdkVersion")), TuplesKt.to("Mediator", getInputData().getString("Mediator")));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapMapOf.entrySet()) {
            if (((String) entry.getValue()) != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        this.f47747e = linkedHashMap;
        this.f47748f = new com.moloco.sdk.acm.http.a().a((String) linkedHashMap.get("SdkVersion"), (String) linkedHashMap.get(N6.G), (String) linkedHashMap.get("AppKey"), (String) linkedHashMap.get("AppBundle"), (String) linkedHashMap.get("AppVersion"), (String) linkedHashMap.get("Mediator"));
    }

    @NotNull
    public final oc.l a() {
        return this.f47748f;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doWork(@org.jetbrains.annotations.NotNull jc.c<? super androidx.work.ListenableWorker.Result> r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.moloco.sdk.acm.eventprocessing.DBRequestWorker.a
            if (r0 == 0) goto L13
            r0 = r10
            com.moloco.sdk.acm.eventprocessing.DBRequestWorker$a r0 = (com.moloco.sdk.acm.eventprocessing.DBRequestWorker.a) r0
            int r1 = r0.f47752d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f47752d = r1
            goto L18
        L13:
            com.moloco.sdk.acm.eventprocessing.DBRequestWorker$a r0 = new com.moloco.sdk.acm.eventprocessing.DBRequestWorker$a
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f47750b
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f47752d
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r0 = r0.f47749a
            com.moloco.sdk.acm.eventprocessing.DBRequestWorker r0 = (com.moloco.sdk.acm.eventprocessing.DBRequestWorker) r0
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L32
            kotlin.Result r10 = (kotlin.Result) r10     // Catch: java.lang.Exception -> L32
            r10.m8239unboximpl()     // Catch: java.lang.Exception -> L32
            goto L76
        L32:
            r10 = move-exception
            goto L7b
        L34:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L3c:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.String r10 = r9.f47746c     // Catch: java.lang.Exception -> L72
            if (r10 == 0) goto L75
            com.moloco.sdk.acm.http.b r10 = com.moloco.sdk.acm.http.b.f47813a     // Catch: java.lang.Exception -> L72
            io.ktor.client.HttpClient r2 = com.moloco.sdk.acm.http.c.c()     // Catch: java.lang.Exception -> L72
            java.lang.String r4 = r9.f47746c     // Catch: java.lang.Exception -> L72
            r10.a(r2, r4)     // Catch: java.lang.Exception -> L72
            com.moloco.sdk.acm.eventprocessing.k r2 = new com.moloco.sdk.acm.eventprocessing.k     // Catch: java.lang.Exception -> L72
            com.moloco.sdk.acm.http.j r10 = r10.a()     // Catch: java.lang.Exception -> L72
            com.moloco.sdk.acm.db.d r4 = r9.f47745b     // Catch: java.lang.Exception -> L72
            com.moloco.sdk.acm.eventprocessing.f r5 = new com.moloco.sdk.acm.eventprocessing.f     // Catch: java.lang.Exception -> L72
            com.moloco.sdk.acm.services.g r6 = new com.moloco.sdk.acm.services.g     // Catch: java.lang.Exception -> L72
            r6.<init>()     // Catch: java.lang.Exception -> L72
            r7 = 720(0x2d0, double:3.557E-321)
            r5.<init>(r6, r7)     // Catch: java.lang.Exception -> L72
            oc.l r6 = r9.f47748f     // Catch: java.lang.Exception -> L72
            r2.<init>(r10, r4, r5, r6)     // Catch: java.lang.Exception -> L72
            r0.f47749a = r9     // Catch: java.lang.Exception -> L72
            r0.f47752d = r3     // Catch: java.lang.Exception -> L72
            java.lang.Object r10 = r2.a(r0)     // Catch: java.lang.Exception -> L72
            if (r10 != r1) goto L75
            return r1
        L72:
            r10 = move-exception
            r0 = r9
            goto L7b
        L75:
            r0 = r9
        L76:
            androidx.work.ListenableWorker$Result r10 = androidx.work.ListenableWorker.Result.success()     // Catch: java.lang.Exception -> L32
            goto La0
        L7b:
            com.moloco.sdk.acm.services.e r1 = com.moloco.sdk.acm.services.e.f47853a
            java.lang.String r2 = r0.f47744a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r3 = "Work Manager failure: "
            r0.append(r3)
            java.lang.String r10 = r10.getMessage()
            r0.append(r10)
            java.lang.String r3 = r0.toString()
            r6 = 12
            r7 = 0
            r4 = 0
            r5 = 0
            com.moloco.sdk.acm.services.e.a(r1, r2, r3, r4, r5, r6, r7)
            androidx.work.ListenableWorker$Result r10 = androidx.work.ListenableWorker.Result.failure()
        La0:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.acm.eventprocessing.DBRequestWorker.doWork(jc.c):java.lang.Object");
    }
}
