package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media;

import androidx.annotation.VisibleForTesting;
import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.b0;
import com.moloco.sdk.internal.l0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.H;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.t;
import java.io.File;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class j implements t {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f50133k = new a(null);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f50134l = 8;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f50135m = "MediaCacheRepository";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f50136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.d f50137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.a f50138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r f50139d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlinx.coroutines.s f50140e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ConcurrentHashMap f50141f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashSet f50142g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ConcurrentHashMap f50143h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final kotlinx.coroutines.s f50144i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Job f50145j;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public a() {
        }

        public final String a(String str) {
            return str + "TEMP";
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.MediaCacheRepositoryImpl$getMediaFile$2", f = "MediaCacheRepository.kt", i = {0, 1, 1, 1}, l = {373, 161}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "dstFile", "tmpFile"}, s = {"L$0", "L$0", "L$2", "L$3"})
    public static final class b extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f50146a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f50147b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f50148c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object f50149d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f50150e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f50151f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ j f50152g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, j jVar, jc.c<? super b> cVar) {
            super(2, cVar);
            this.f50151f = str;
            this.f50152g = jVar;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super t.a> cVar) {
            return ((b) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return new b(this.f50151f, this.f50152g, cVar);
        }

        /* JADX WARN: Removed duplicated region for block: B:63:0x01a2 A[Catch: all -> 0x01df, Exception -> 0x01e2, TryCatch #5 {Exception -> 0x01e2, all -> 0x01df, blocks: (B:61:0x019c, B:63:0x01a2, B:65:0x01b7, B:72:0x01e6), top: B:91:0x019c }] */
        /* JADX WARN: Removed duplicated region for block: B:75:0x01ef  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r26) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 562
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.j.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.MediaCacheRepositoryImpl$streamMediaFile$2", f = "MediaCacheRepository.kt", i = {0}, l = {373}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    public static final class c extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f50153a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f50154b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f50155c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object f50156d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f50157e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f50158f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ j f50159g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ String f50160h;

        @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.MediaCacheRepositoryImpl$streamMediaFile$2$1$1", f = "MediaCacheRepository.kt", i = {}, l = {228}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements oc.p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f50161a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f50162b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ String f50163c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ File f50164d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ String f50165e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.b f50166f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(j jVar, String str, File file, String str2, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.b bVar, jc.c<? super a> cVar) {
                super(2, cVar);
                this.f50162b = jVar;
                this.f50163c = str;
                this.f50164d = file;
                this.f50165e = str2;
                this.f50166f = bVar;
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super kotlin.m> cVar) {
                return ((a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
                return new a(this.f50162b, this.f50163c, this.f50164d, this.f50165e, this.f50166f, cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                int i10 = this.f50161a;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.a aVar = this.f50162b.f50138c;
                    String str = this.f50163c;
                    File file = this.f50164d;
                    String str2 = this.f50165e;
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.b bVar = this.f50166f;
                    this.f50161a = 1;
                    if (aVar.a(str, file, str2, bVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.f50162b.f50142g.remove(this.f50163c);
                this.f50162b.f50143h.remove(this.f50163c);
                return kotlin.m.f77947a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, j jVar, String str2, jc.c<? super c> cVar) {
            super(2, cVar);
            this.f50158f = str;
            this.f50159g = jVar;
            this.f50160h = str2;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c> cVar) {
            return ((c) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return new c(this.f50158f, this.f50159g, this.f50160h, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Mutex mutex;
            j jVar;
            String str;
            String str2;
            Object objPutIfAbsent;
            Object objPutIfAbsent2;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c c0644c;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f50157e;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, j.f50135m, "Streaming media for: " + this.f50158f, null, false, 12, null);
                if (this.f50158f.length() == 0) {
                    return new c.b(t.a.AbstractC0645a.k.f50215a);
                }
                ConcurrentHashMap concurrentHashMap = this.f50159g.f50141f;
                String str3 = this.f50158f;
                Object objMutex$default = concurrentHashMap.get(str3);
                if (objMutex$default == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(str3, (objMutex$default = MutexKt.Mutex$default(false, 1, null)))) != null) {
                    objMutex$default = objPutIfAbsent;
                }
                mutex = (Mutex) objMutex$default;
                Intrinsics.checkNotNull(mutex);
                j jVar2 = this.f50159g;
                String str4 = this.f50158f;
                String str5 = this.f50160h;
                this.f50153a = mutex;
                this.f50154b = jVar2;
                this.f50155c = str4;
                this.f50156d = str5;
                this.f50157e = 1;
                if (mutex.lock(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                jVar = jVar2;
                str = str4;
                str2 = str5;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str6 = (String) this.f50156d;
                String str7 = (String) this.f50155c;
                j jVar3 = (j) this.f50154b;
                mutex = (Mutex) this.f50153a;
                ResultKt.throwOnFailure(obj);
                str2 = str6;
                str = str7;
                jVar = jVar3;
            }
            try {
                l0 l0VarC = jVar.c();
                if (l0VarC instanceof l0.a) {
                    return ((l0.a) l0VarC).a();
                }
                if (!(l0VarC instanceof l0.b)) {
                    throw new NoWhenBranchMatchedException();
                }
                File fileA = jVar.a(str, (File) ((l0.b) l0VarC).a());
                MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                MolocoLogger.info$default(molocoLogger, j.f50135m, "Going to download the media file to location: " + fileA.getAbsolutePath(), null, false, 12, null);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.b bVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.b) jVar.f50143h.get(str);
                if (jVar.f50142g.contains(str)) {
                    MolocoLogger.info$default(molocoLogger, j.f50135m, "Media file is already being downloaded, so returning in progress status for url: " + str, null, false, 12, null);
                    if (bVar == null || (c0644c = bVar.a()) == null) {
                        c0644c = new c.C0644c(fileA, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.d.a());
                    }
                    return c0644c;
                }
                if (jVar.f50138c.b(fileA)) {
                    return new c.a(fileA);
                }
                MolocoLogger.info$default(molocoLogger, j.f50135m, "Media file needs to be downloaded: " + str, null, false, 12, null);
                jVar.f50142g.add(str);
                ConcurrentHashMap concurrentHashMap2 = jVar.f50143h;
                Object bVar2 = concurrentHashMap2.get(str);
                if (bVar2 == null && (objPutIfAbsent2 = concurrentHashMap2.putIfAbsent(str, (bVar2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.b(new c.C0644c(fileA, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.d.a()))))) != null) {
                    bVar2 = objPutIfAbsent2;
                }
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.b bVar3 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.b) bVar2;
                BuildersKt__Builders_commonKt.launch$default(jVar.f50140e, null, null, new a(jVar, str, fileA, str2, bVar3, null), 3, null);
                return bVar3.a();
            } finally {
                mutex.unlock(null);
            }
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.MediaCacheRepositoryImpl$streamMediaFileStatus$1", f = "MediaCacheRepository.kt", i = {}, l = {249}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50167a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f50168b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ File f50169c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(File file, jc.c<? super d> cVar) {
            super(2, cVar);
            this.f50169c = file;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.flow.f fVar, jc.c<? super kotlin.m> cVar) {
            return ((d) create(fVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            d dVar = new d(this.f50169c, cVar);
            dVar.f50168b = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f50167a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.f fVar = (kotlinx.coroutines.flow.f) this.f50168b;
                c.a aVar = new c.a(this.f50169c);
                this.f50167a = 1;
                if (fVar.emit(aVar, this) == coroutine_suspended) {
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

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.MediaCacheRepositoryImpl$streamMediaFileStatus$cacheDir$1", f = "MediaCacheRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class e extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50170a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ l0 f50171b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(l0 l0Var, jc.c<? super e> cVar) {
            super(2, cVar);
            this.f50171b = l0Var;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.flow.f fVar, jc.c<? super kotlin.m> cVar) {
            return ((e) create(fVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return new e(this.f50171b, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f50170a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ((l0.a) this.f50171b).a();
            return kotlin.m.f77947a;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.MediaCacheRepositoryImpl$tryCleanup$newCleanUpJob$1", f = "MediaCacheRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class f extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50172a;

        public f(jc.c<? super f> cVar) {
            super(2, cVar);
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super kotlin.m> cVar) {
            return ((f) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return j.this.new f(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f50172a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            l0 l0VarA = j.this.f50139d.a();
            if (l0VarA instanceof l0.b) {
                j.this.a((File) ((l0.b) l0VarA).a());
            } else {
                if (!(l0VarA instanceof l0.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                MolocoLogger.error$default(MolocoLogger.INSTANCE, j.f50135m, "Failed to cleanup external cache directory", null, false, 12, null);
            }
            l0 l0VarB = j.this.f50139d.b();
            if (l0VarB instanceof l0.b) {
                j.this.a((File) ((l0.b) l0VarB).a());
            } else {
                if (!(l0VarB instanceof l0.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                MolocoLogger.error$default(MolocoLogger.INSTANCE, j.f50135m, "Failed to cleanup internal cache directory", null, false, 12, null);
            }
            return kotlin.m.f77947a;
        }
    }

    public j(@NotNull l mediaConfig, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.d legacyMediaDownloader, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.a chunkedMediaDownloader, @NotNull r mediaCacheLocationProvider) {
        Intrinsics.checkNotNullParameter(mediaConfig, "mediaConfig");
        Intrinsics.checkNotNullParameter(legacyMediaDownloader, "legacyMediaDownloader");
        Intrinsics.checkNotNullParameter(chunkedMediaDownloader, "chunkedMediaDownloader");
        Intrinsics.checkNotNullParameter(mediaCacheLocationProvider, "mediaCacheLocationProvider");
        this.f50136a = mediaConfig;
        this.f50137b = legacyMediaDownloader;
        this.f50138c = chunkedMediaDownloader;
        this.f50139d = mediaCacheLocationProvider;
        this.f50140e = CoroutineScopeKt.CoroutineScope(com.moloco.sdk.internal.scheduling.b.a().getIo());
        this.f50141f = new ConcurrentHashMap();
        this.f50142g = new HashSet();
        this.f50143h = new ConcurrentHashMap();
        this.f50144i = CoroutineScopeKt.CoroutineScope(com.moloco.sdk.internal.scheduling.b.a().getIo());
    }

    public final l0 c() {
        l0 l0VarD = d();
        if (!(l0VarD instanceof l0.a)) {
            if (l0VarD instanceof l0.b) {
                return new l0.b(((l0.b) l0VarD).a());
            }
            throw new NoWhenBranchMatchedException();
        }
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        String str = f50135m;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Failed to retrieve storageDir with error code: ");
        l0.a aVar = (l0.a) l0VarD;
        sb2.append(((b0) aVar.a()).b());
        MolocoLogger.warn$default(molocoLogger, str, sb2.toString(), null, false, 12, null);
        switch (((b0) aVar.a()).b()) {
            case 100:
                return new l0.a(new c.b(t.a.AbstractC0645a.c.f50207a));
            case 101:
                return new l0.a(new c.b(t.a.AbstractC0645a.b.f50206a));
            case 102:
                return new l0.a(new c.b(t.a.AbstractC0645a.C0646a.f50205a));
            default:
                return new l0.a(new c.b(t.a.AbstractC0645a.d.f50208a));
        }
    }

    @VisibleForTesting
    @NotNull
    public final l0 d() {
        l0 l0VarA = this.f50139d.a();
        if (l0VarA instanceof l0.a) {
            return this.f50139d.b();
        }
        if (l0VarA instanceof l0.b) {
            return l0VarA;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.t
    @NotNull
    public kotlinx.coroutines.flow.e b(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        l0 l0VarC = c();
        if (l0VarC instanceof l0.a) {
            return FlowKt.flow(new e(l0VarC, null));
        }
        if (l0VarC instanceof l0.b) {
            File file = (File) ((l0.b) l0VarC).a();
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            String str = f50135m;
            MolocoLogger.info$default(molocoLogger, str, "Collecting status for media file: " + url, null, false, 12, null);
            File fileA = a(url, file);
            if (fileA.exists() && this.f50138c.b(fileA)) {
                return FlowKt.flow(new d(fileA, null));
            }
            MolocoLogger.info$default(molocoLogger, str, "Media file needs to be downloaded: " + url, null, false, 12, null);
            ConcurrentHashMap concurrentHashMap = this.f50143h;
            Object bVar = concurrentHashMap.get(url);
            if (bVar == null) {
                MolocoLogger.info$default(molocoLogger, str, "Download has not yet started for: " + url, null, false, 12, null);
                bVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.b(new c.C0644c(fileA, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.d.a()));
                Object objPutIfAbsent = concurrentHashMap.putIfAbsent(url, bVar);
                if (objPutIfAbsent != null) {
                    bVar = objPutIfAbsent;
                }
            }
            return ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.b) bVar).b();
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.t
    @Nullable
    public Object a(@NotNull String str, @NotNull jc.c<? super t.a> cVar) {
        return BuildersKt.withContext(com.moloco.sdk.internal.scheduling.b.a().getIo(), new b(str, this, null), cVar);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.t
    @Nullable
    public Object a(@NotNull String str, @NotNull String str2, @NotNull jc.c<? super com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c> cVar) {
        return BuildersKt.withContext(com.moloco.sdk.internal.scheduling.b.a().getIo(), new c(str, this, str2, null), cVar);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.t
    @NotNull
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c a(@NotNull String url) {
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c cVarA;
        Intrinsics.checkNotNullParameter(url, "url");
        l0 l0VarC = c();
        if (l0VarC instanceof l0.a) {
            return (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c) ((l0.a) l0VarC).a();
        }
        if (l0VarC instanceof l0.b) {
            File fileA = a(url, (File) ((l0.b) l0VarC).a());
            if (fileA.exists() && this.f50138c.b(fileA)) {
                return new c.a(fileA);
            }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.b bVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.b) this.f50143h.get(url);
            return (bVar == null || (cVarA = bVar.a()) == null) ? new c.C0644c(fileA, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.d.a()) : cVarA;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final File a(String str, File file) {
        return new File(file, H.b(str));
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.t
    @NotNull
    public Job a() {
        Job job = this.f50145j;
        if (job != null && job.isActive()) {
            return job;
        }
        Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(this.f50144i, null, null, new f(null), 3, null);
        this.f50145j = jobLaunch$default;
        return jobLaunch$default;
    }

    public static final long b(File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.length();
    }

    public final void a(File file) {
        try {
            if (kotlin.sequences.i.sumOfLong(kotlin.sequences.i.map(kotlin.io.b.walkTopDown(file), new oc.l() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.u
                @Override // oc.l
                public final Object invoke(Object obj) {
                    return Long.valueOf(j.b((File) obj));
                }
            })) < this.f50136a.f()) {
                return;
            }
            try {
                kotlin.io.b.deleteRecursively(file);
            } catch (Exception e10) {
                MolocoLogger.error$default(MolocoLogger.INSTANCE, f50135m, e10.toString(), e10, false, 8, null);
            }
        } catch (Exception e11) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, f50135m, e11.toString(), e11, false, 8, null);
        }
    }
}
