package com.moloco.sdk.internal.services.init;

import android.content.SharedPreferences;
import android.util.Base64;
import androidx.compose.runtime.internal.StabilityInferred;
import com.facebook.login.LoginLogger;
import com.moloco.sdk.Init;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.internal.MolocoLogger;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.collections.b0;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class h implements g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f49387d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f49388e = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SharedPreferences f49389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CoroutineContext f49390c;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public a() {
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.services.init.InitCacheImpl$clearAll$2", f = "InitCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49391a;

        public b(jc.c<? super b> cVar) {
            super(2, cVar);
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((b) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return h.this.new b(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f49391a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            h.this.f49389b.edit().clear().commit();
            return kotlin.m.f77947a;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.services.init.InitCacheImpl$clearCache$2", f = "InitCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49393a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MetricsRecorder f49394b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.internal.services.init.a f49395c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ h f49396d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(MetricsRecorder metricsRecorder, com.moloco.sdk.internal.services.init.a aVar, h hVar, jc.c<? super c> cVar) {
            super(2, cVar);
            this.f49394b = metricsRecorder;
            this.f49395c = aVar;
            this.f49396d = hVar;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((c) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return new c(this.f49394b, this.f49395c, this.f49396d, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f49393a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            com.moloco.sdk.acm.g gVarStartTimerEvent = this.f49394b.startTimerEvent("SDKInitCacheClear");
            try {
                MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                MolocoLogger.info$default(molocoLogger, "InitCacheImpl", "Clearing cache for cacheKey: " + this.f49395c.c(), null, false, 12, null);
                SharedPreferences.Editor editorEdit = this.f49396d.f49389b.edit();
                h hVar = this.f49396d;
                com.moloco.sdk.internal.services.init.a aVar = this.f49395c;
                Intrinsics.checkNotNull(editorEdit);
                hVar.a(aVar, editorEdit);
                editorEdit.remove(this.f49395c.c());
                if (editorEdit.commit()) {
                    MolocoLogger.info$default(molocoLogger, "InitCacheImpl", "Successfully cleared cache for cacheKey: " + this.f49395c.c(), null, false, 12, null);
                    this.f49394b.recordCountEvent(new com.moloco.sdk.acm.c("SDKInitCacheClear").withTag("Result", "success"));
                    this.f49394b.recordTimerEvent(gVarStartTimerEvent.withTag("Result", "success"));
                } else {
                    MolocoLogger.warn$default(molocoLogger, "InitCacheImpl", "Failed to clear cache for cacheKey: " + this.f49395c.c(), null, false, 12, null);
                    this.f49394b.recordCountEvent(new com.moloco.sdk.acm.c("SDKInitCacheClear").withTag("Result", LoginLogger.EVENT_EXTRAS_FAILURE).withTag("Reason", "commit_failure"));
                    this.f49394b.recordTimerEvent(gVarStartTimerEvent.withTag("Result", LoginLogger.EVENT_EXTRAS_FAILURE).withTag("Reason", "commit_failure"));
                }
            } catch (Exception e10) {
                MolocoLogger.warn$default(MolocoLogger.INSTANCE, "InitCacheImpl", "Failed to clear cache for cacheKey: " + this.f49395c.c() + " with exception", e10, false, 8, null);
                MetricsRecorder metricsRecorder = this.f49394b;
                com.moloco.sdk.acm.c cVarWithTag = new com.moloco.sdk.acm.c("SDKInitCacheClear").withTag("Result", LoginLogger.EVENT_EXTRAS_FAILURE);
                String simpleName = e10.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                metricsRecorder.recordCountEvent(cVarWithTag.withTag("Reason", simpleName));
                MetricsRecorder metricsRecorder2 = this.f49394b;
                com.moloco.sdk.acm.g gVarWithTag = gVarStartTimerEvent.withTag("Result", LoginLogger.EVENT_EXTRAS_FAILURE);
                String simpleName2 = e10.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
                metricsRecorder2.recordTimerEvent(gVarWithTag.withTag("Reason", simpleName2));
            }
            return kotlin.m.f77947a;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.services.init.InitCacheImpl$get$2", f = "InitCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49397a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MetricsRecorder f49398b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.internal.services.init.a f49399c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ h f49400d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(MetricsRecorder metricsRecorder, com.moloco.sdk.internal.services.init.a aVar, h hVar, jc.c<? super d> cVar) {
            super(2, cVar);
            this.f49398b = metricsRecorder;
            this.f49399c = aVar;
            this.f49400d = hVar;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super Init.SDKInitResponse> cVar) {
            return ((d) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return new d(this.f49398b, this.f49399c, this.f49400d, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f49397a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            com.moloco.sdk.acm.g gVarStartTimerEvent = this.f49398b.startTimerEvent("SDKInitCacheRead");
            try {
                MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                MolocoLogger.info$default(molocoLogger, "InitCacheImpl", "Reading cache for cacheKey: " + this.f49399c.c(), null, false, 12, null);
                h hVar = this.f49400d;
                hVar.b(this.f49399c, hVar.f49389b);
                String string = this.f49400d.f49389b.getString(this.f49399c.c(), null);
                Init.SDKInitResponse from = string != null ? Init.SDKInitResponse.parseFrom(Base64.decode(string, 0)) : null;
                if (from != null) {
                    MolocoLogger.info$default(molocoLogger, "InitCacheImpl", "Successfully read cache for cacheKey: " + this.f49399c.c(), null, false, 12, null);
                    this.f49398b.recordTimerEvent(gVarStartTimerEvent.withTag("Result", "success"));
                    this.f49398b.recordCountEvent(new com.moloco.sdk.acm.c("SDKInitCacheRead").withTag("Result", "success"));
                } else {
                    MolocoLogger.info$default(molocoLogger, "InitCacheImpl", "Failed to read from cache (cache_miss) for cacheKey: " + this.f49399c.c(), null, false, 12, null);
                    this.f49398b.recordTimerEvent(gVarStartTimerEvent.withTag("Result", LoginLogger.EVENT_EXTRAS_FAILURE).withTag("Reason", "cache_miss"));
                    this.f49398b.recordCountEvent(new com.moloco.sdk.acm.c("SDKInitCacheRead").withTag("Result", LoginLogger.EVENT_EXTRAS_FAILURE).withTag("Reason", "cache_miss"));
                }
                return from;
            } catch (Exception e10) {
                MolocoLogger.warn$default(MolocoLogger.INSTANCE, "InitCacheImpl", "Failed to read cache for cacheKey: " + this.f49399c.c() + " with exception", e10, false, 8, null);
                MetricsRecorder metricsRecorder = this.f49398b;
                com.moloco.sdk.acm.g gVarWithTag = gVarStartTimerEvent.withTag("Result", LoginLogger.EVENT_EXTRAS_FAILURE);
                String simpleName = e10.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                metricsRecorder.recordTimerEvent(gVarWithTag.withTag("Reason", simpleName));
                MetricsRecorder metricsRecorder2 = this.f49398b;
                com.moloco.sdk.acm.c cVarWithTag = new com.moloco.sdk.acm.c("SDKInitCacheRead").withTag("Result", LoginLogger.EVENT_EXTRAS_FAILURE);
                String simpleName2 = e10.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
                metricsRecorder2.recordCountEvent(cVarWithTag.withTag("Reason", simpleName2));
                return null;
            }
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.services.init.InitCacheImpl$updateCache$2", f = "InitCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class e extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49401a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MetricsRecorder f49402b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.internal.services.init.a f49403c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Init.SDKInitResponse f49404d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ h f49405e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(MetricsRecorder metricsRecorder, com.moloco.sdk.internal.services.init.a aVar, Init.SDKInitResponse sDKInitResponse, h hVar, jc.c<? super e> cVar) {
            super(2, cVar);
            this.f49402b = metricsRecorder;
            this.f49403c = aVar;
            this.f49404d = sDKInitResponse;
            this.f49405e = hVar;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((e) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return new e(this.f49402b, this.f49403c, this.f49404d, this.f49405e, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            boolean zCommit;
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f49401a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            com.moloco.sdk.acm.g gVarStartTimerEvent = this.f49402b.startTimerEvent("SDKInitCacheWrite");
            try {
                MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                MolocoLogger.info$default(molocoLogger, "InitCacheImpl", "Updating cache for cacheKey: " + this.f49403c.c(), null, false, 12, null);
                boolean z10 = false;
                String strEncodeToString = Base64.encodeToString(this.f49404d.toByteArray(), 0);
                if (strEncodeToString == null || strEncodeToString.length() == 0) {
                    str = strEncodeToString;
                    zCommit = false;
                    MolocoLogger.warn$default(molocoLogger, "InitCacheImpl", "Failed to encode SDKInitResponse for cacheKey: " + this.f49403c.c(), null, false, 12, null);
                    z10 = true;
                } else {
                    str = strEncodeToString;
                    zCommit = false;
                }
                if (!z10) {
                    zCommit = this.f49405e.f49389b.edit().putString(this.f49403c.c(), str).commit();
                }
                if (zCommit) {
                    MolocoLogger.info$default(molocoLogger, "InitCacheImpl", "Successfully updated cache for cacheKey: " + this.f49403c.c(), null, false, 12, null);
                    this.f49402b.recordTimerEvent(gVarStartTimerEvent.withTag("Result", "success"));
                    this.f49402b.recordCountEvent(new com.moloco.sdk.acm.c("SDKInitCacheWrite").withTag("Result", "success"));
                } else {
                    String str2 = z10 ? "encoding_failure" : "commit_failure";
                    MolocoLogger.warn$default(molocoLogger, "InitCacheImpl", "Failed to update cache for cacheKey: " + this.f49403c.c() + " with error: " + str2, null, false, 12, null);
                    this.f49402b.recordTimerEvent(gVarStartTimerEvent.withTag("Result", LoginLogger.EVENT_EXTRAS_FAILURE).withTag("Reason", str2));
                    this.f49402b.recordCountEvent(new com.moloco.sdk.acm.c("SDKInitCacheWrite").withTag("Result", LoginLogger.EVENT_EXTRAS_FAILURE).withTag("Reason", str2));
                }
            } catch (Exception e10) {
                MolocoLogger.warn$default(MolocoLogger.INSTANCE, "InitCacheImpl", "Failed to update cache for cacheKey: " + this.f49403c.c() + " with exception", e10, false, 8, null);
                MetricsRecorder metricsRecorder = this.f49402b;
                com.moloco.sdk.acm.g gVarWithTag = gVarStartTimerEvent.withTag("Result", LoginLogger.EVENT_EXTRAS_FAILURE);
                String simpleName = e10.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                metricsRecorder.recordTimerEvent(gVarWithTag.withTag("Reason", simpleName));
                MetricsRecorder metricsRecorder2 = this.f49402b;
                com.moloco.sdk.acm.c cVarWithTag = new com.moloco.sdk.acm.c("SDKInitCacheWrite").withTag("Result", LoginLogger.EVENT_EXTRAS_FAILURE);
                String simpleName2 = e10.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
                metricsRecorder2.recordCountEvent(cVarWithTag.withTag("Reason", simpleName2));
            }
            return kotlin.m.f77947a;
        }
    }

    public h(@NotNull SharedPreferences sharedPreferences, @NotNull CoroutineContext ioDispatcherContext) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(ioDispatcherContext, "ioDispatcherContext");
        this.f49389b = sharedPreferences;
        this.f49390c = ioDispatcherContext;
    }

    @Override // com.moloco.sdk.internal.services.init.g
    @Nullable
    public Object b(@NotNull com.moloco.sdk.internal.services.init.a aVar, @NotNull MetricsRecorder metricsRecorder, @NotNull jc.c<? super kotlin.m> cVar) {
        Object objWithContext = BuildersKt.withContext(this.f49390c, new c(metricsRecorder, aVar, this, null), cVar);
        return objWithContext == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWithContext : kotlin.m.f77947a;
    }

    public final void b(com.moloco.sdk.internal.services.init.a aVar, SharedPreferences sharedPreferences) {
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "InitCacheImpl", "Performing migration for cache key: " + aVar.c(), null, false, 12, null);
        a(aVar, sharedPreferences);
    }

    @Override // com.moloco.sdk.internal.services.init.g
    @Nullable
    public Object a(@NotNull com.moloco.sdk.internal.services.init.a aVar, @NotNull MetricsRecorder metricsRecorder, @NotNull Init.SDKInitResponse sDKInitResponse, @NotNull jc.c<? super kotlin.m> cVar) {
        Object objWithContext = BuildersKt.withContext(this.f49390c, new e(metricsRecorder, aVar, sDKInitResponse, this, null), cVar);
        return objWithContext == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWithContext : kotlin.m.f77947a;
    }

    @Override // com.moloco.sdk.internal.services.init.g
    @Nullable
    public Object a(@NotNull com.moloco.sdk.internal.services.init.a aVar, @NotNull MetricsRecorder metricsRecorder, @NotNull jc.c<? super Init.SDKInitResponse> cVar) {
        return BuildersKt.withContext(this.f49390c, new d(metricsRecorder, aVar, this, null), cVar);
    }

    @Override // com.moloco.sdk.internal.services.init.g
    @Nullable
    public Object a(@NotNull jc.c<? super kotlin.m> cVar) {
        Object objWithContext = BuildersKt.withContext(this.f49390c, new b(null), cVar);
        return objWithContext == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWithContext : kotlin.m.f77947a;
    }

    public final void a(com.moloco.sdk.internal.services.init.a aVar, SharedPreferences sharedPreferences) {
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.info$default(molocoLogger, "InitCacheImpl", "Migrating from v0 to v1 for cache key: " + aVar.c(), null, false, 12, null);
        MolocoLogger.info$default(molocoLogger, "InitCacheImpl", "Total keys in cache: " + sharedPreferences.getAll().size(), null, false, 12, null);
        Map<String, ?> all = sharedPreferences.getAll();
        Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
            List listSplit$default = kotlin.text.j.split$default((CharSequence) key, new String[]{"___"}, false, 0, 6, (Object) null);
            if (Intrinsics.areEqual(b0.firstOrNull(listSplit$default), aVar.b()) && Intrinsics.areEqual(b0.lastOrNull(listSplit$default), "v0")) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        MolocoLogger molocoLogger2 = MolocoLogger.INSTANCE;
        MolocoLogger.info$default(molocoLogger2, "InitCacheImpl", "Number of existing V0 keys in cache: " + linkedHashMap.size(), null, false, 12, null);
        if (linkedHashMap.isEmpty()) {
            MolocoLogger.info$default(molocoLogger2, "InitCacheImpl", "No v0 cache keys found for migration for appKey: " + aVar.b(), null, false, 12, null);
            return;
        }
        MolocoLogger.info$default(molocoLogger2, "InitCacheImpl", "Found v0 cache key: " + ((String) b0.first(linkedHashMap.keySet())) + ", migrating to new key: " + aVar.c(), null, false, 12, null);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        Intrinsics.checkNotNullExpressionValue(editor, "editor");
        String strC = aVar.c();
        Object objFirst = b0.first(linkedHashMap.values());
        editor.putString(strC, objFirst instanceof String ? (String) objFirst : null);
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            editor.remove((String) ((Map.Entry) it.next()).getKey());
        }
        editor.commit();
    }

    public final void a(com.moloco.sdk.internal.services.init.a aVar, SharedPreferences.Editor editor) {
        Iterator<String> it = aVar.d().iterator();
        while (it.hasNext()) {
            editor.remove(it.next());
        }
    }
}
