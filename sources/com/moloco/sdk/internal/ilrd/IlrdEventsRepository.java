package com.moloco.sdk.internal.ilrd;

import android.util.Base64;
import androidx.annotation.VisibleForTesting;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.moloco.sdk.IlrdRequest;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.ilrd.c;
import com.moloco.sdk.internal.services.i0;
import com.moloco.sdk.internal.services.r;
import com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.m;
import com.vungle.ads.internal.protos.Sdk;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.zip.GZIPOutputStream;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.s;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class IlrdEventsRepository implements DefaultLifecycleObserver {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final b f48019t = new b(null);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f48020u = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f48021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f48022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f48023c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f48024e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f48025f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f48026g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f48027h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.moloco.sdk.internal.services.l f48028i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final r f48029j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f48030k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f48031l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final i0 f48032m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final com.moloco.sdk.internal.ilrd.d f48033n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final com.moloco.sdk.internal.ilrd.d f48034o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final com.moloco.sdk.internal.ilrd.d f48035p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Mutex f48036q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public com.moloco.sdk.internal.ilrd.a f48037r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final List f48038s;

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.ilrd.IlrdEventsRepository$1", f = "IlrdEventsRepository.kt", i = {0, 1}, l = {498, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
    public static final class a extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f48039a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f48040b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f48041c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Lifecycle f48043e;

        /* JADX INFO: renamed from: com.moloco.sdk.internal.ilrd.IlrdEventsRepository$a$a, reason: collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.ilrd.IlrdEventsRepository$1$2", f = "IlrdEventsRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0592a extends SuspendLambda implements p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f48044a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Lifecycle f48045b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ IlrdEventsRepository f48046c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0592a(Lifecycle lifecycle, IlrdEventsRepository ilrdEventsRepository, jc.c<? super C0592a> cVar) {
                super(2, cVar);
                this.f48045b = lifecycle;
                this.f48046c = ilrdEventsRepository;
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
                return ((C0592a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
                return new C0592a(this.f48045b, this.f48046c, cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.f48044a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.f48045b.addObserver(this.f48046c);
                return kotlin.m.f77947a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Lifecycle lifecycle, jc.c<? super a> cVar) {
            super(2, cVar);
            this.f48043e = lifecycle;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return IlrdEventsRepository.this.new a(this.f48043e, cVar);
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x007b A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
                int r1 = r6.f48041c
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L35
                if (r1 == r4) goto L28
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                kotlin.ResultKt.throwOnFailure(r7)
                goto L7c
            L16:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1e:
                java.lang.Object r1 = r6.f48039a
                kotlinx.coroutines.sync.Mutex r1 = (kotlinx.coroutines.sync.Mutex) r1
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L26
                goto L5b
            L26:
                r7 = move-exception
                goto L7f
            L28:
                java.lang.Object r1 = r6.f48040b
                com.moloco.sdk.internal.ilrd.IlrdEventsRepository r1 = (com.moloco.sdk.internal.ilrd.IlrdEventsRepository) r1
                java.lang.Object r4 = r6.f48039a
                kotlinx.coroutines.sync.Mutex r4 = (kotlinx.coroutines.sync.Mutex) r4
                kotlin.ResultKt.throwOnFailure(r7)
                r7 = r4
                goto L4d
            L35:
                kotlin.ResultKt.throwOnFailure(r7)
                com.moloco.sdk.internal.ilrd.IlrdEventsRepository r7 = com.moloco.sdk.internal.ilrd.IlrdEventsRepository.this
                kotlinx.coroutines.sync.Mutex r7 = com.moloco.sdk.internal.ilrd.IlrdEventsRepository.b(r7)
                com.moloco.sdk.internal.ilrd.IlrdEventsRepository r1 = com.moloco.sdk.internal.ilrd.IlrdEventsRepository.this
                r6.f48039a = r7
                r6.f48040b = r1
                r6.f48041c = r4
                java.lang.Object r4 = r7.lock(r5, r6)
                if (r4 != r0) goto L4d
                return r0
            L4d:
                r6.f48039a = r7     // Catch: java.lang.Throwable -> L82
                r6.f48040b = r5     // Catch: java.lang.Throwable -> L82
                r6.f48041c = r3     // Catch: java.lang.Throwable -> L82
                java.lang.Object r1 = com.moloco.sdk.internal.ilrd.IlrdEventsRepository.a(r1, r6)     // Catch: java.lang.Throwable -> L82
                if (r1 != r0) goto L5a
                return r0
            L5a:
                r1 = r7
            L5b:
                kotlin.m r7 = kotlin.m.f77947a     // Catch: java.lang.Throwable -> L26
                r1.unlock(r5)
                com.moloco.sdk.internal.scheduling.a r7 = com.moloco.sdk.internal.scheduling.b.a()
                kotlin.coroutines.CoroutineContext r7 = r7.getMain()
                com.moloco.sdk.internal.ilrd.IlrdEventsRepository$a$a r1 = new com.moloco.sdk.internal.ilrd.IlrdEventsRepository$a$a
                androidx.lifecycle.Lifecycle r3 = r6.f48043e
                com.moloco.sdk.internal.ilrd.IlrdEventsRepository r4 = com.moloco.sdk.internal.ilrd.IlrdEventsRepository.this
                r1.<init>(r3, r4, r5)
                r6.f48039a = r5
                r6.f48041c = r2
                java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r7, r1, r6)
                if (r7 != r0) goto L7c
                return r0
            L7c:
                kotlin.m r7 = kotlin.m.f77947a
                return r7
            L7f:
                r0 = r7
                r7 = r1
                goto L83
            L82:
                r0 = move-exception
            L83:
                r7.unlock(r5)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.ilrd.IlrdEventsRepository.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
            this();
        }

        @VisibleForTesting
        public static /* synthetic */ void a() {
        }

        @VisibleForTesting
        public static /* synthetic */ void b() {
        }

        public b() {
        }

        public final byte[] a(byte[] bArr) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                try {
                    gZIPOutputStream.write(bArr);
                    kotlin.m mVar = kotlin.m.f77947a;
                    CloseableKt.closeFinally(gZIPOutputStream, null);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    CloseableKt.closeFinally(byteArrayOutputStream, null);
                    Intrinsics.checkNotNullExpressionValue(byteArray, "use(...)");
                    return byteArray;
                } finally {
                }
            } finally {
            }
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.ilrd.IlrdEventsRepository$onEvent$1", f = "IlrdEventsRepository.kt", i = {0, 0, 1, 1, 2, 2}, l = {498, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, 258, 266}, m = "invokeSuspend", n = {"shouldSend", "$this$withLock_u24default$iv", "shouldSend", "$this$withLock_u24default$iv", "shouldSend", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
    public static final class c extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f48047a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f48048b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f48049c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object f48050d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f48051e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ c.a f48053g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(c.a aVar, jc.c<? super c> cVar) {
            super(2, cVar);
            this.f48053g = aVar;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((c) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return IlrdEventsRepository.this.new c(this.f48053g, cVar);
        }

        /* JADX WARN: Removed duplicated region for block: B:37:0x00f8 A[Catch: all -> 0x0052, TryCatch #1 {all -> 0x0052, blocks: (B:17:0x0048, B:35:0x00ba, B:37:0x00f8, B:39:0x00fe), top: B:59:0x0048 }] */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00fd  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x011e A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:42:0x011f  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x0127 A[Catch: all -> 0x0035, TryCatch #2 {all -> 0x0035, blocks: (B:12:0x0030, B:43:0x0121, B:45:0x0127, B:46:0x0129), top: B:61:0x0030 }] */
        /* JADX WARN: Removed duplicated region for block: B:49:0x0132  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 331
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.ilrd.IlrdEventsRepository.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.ilrd.IlrdEventsRepository", f = "IlrdEventsRepository.kt", i = {0, 1, 1, 2, 5, 5, 6}, l = {147, 149, 152, 165, 175, 193, 204, 208}, m = "restoreSavedSession", n = {"this", "this", "existingSession", "this", "this", "restoredSession", "this"}, s = {"L$0", "L$0", "L$1", "L$0", "L$0", "L$1", "L$0"})
    public static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f48054a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f48055b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f48056c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f48058e;

        public d(jc.c<? super d> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f48056c = obj;
            this.f48058e |= Integer.MIN_VALUE;
            return IlrdEventsRepository.this.a(this);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.ilrd.IlrdEventsRepository$restoreSavedSession$restoredSession$1", f = "IlrdEventsRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class e extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48059a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f48061c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, jc.c<? super e> cVar) {
            super(2, cVar);
            this.f48061c = str;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super com.moloco.sdk.internal.ilrd.a> cVar) {
            return ((e) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return IlrdEventsRepository.this.new e(this.f48061c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f48059a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return new com.moloco.sdk.internal.ilrd.a(IlrdEventsRepository.this.f48028i, this.f48061c);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.ilrd.IlrdEventsRepository$scheduleInactiveSessionExpiry$1", f = "IlrdEventsRepository.kt", i = {}, l = {357}, m = "invokeSuspend", n = {}, s = {})
    public static final class f extends SuspendLambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48062a;

        public f(jc.c<? super f> cVar) {
            super(1, cVar);
        }

        @Override // oc.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(jc.c<? super kotlin.m> cVar) {
            return ((f) create(cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(jc.c<?> cVar) {
            return IlrdEventsRepository.this.new f(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f48062a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.moloco.sdk.internal.ilrd.a aVarE = IlrdEventsRepository.this.e();
                if (aVarE != null) {
                    aVarE.a();
                }
                IlrdEventsRepository ilrdEventsRepository = IlrdEventsRepository.this;
                this.f48062a = 1;
                if (ilrdEventsRepository.b(this) == coroutine_suspended) {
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

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.ilrd.IlrdEventsRepository$scheduleMaxSessionLength$1", f = "IlrdEventsRepository.kt", i = {}, l = {376}, m = "invokeSuspend", n = {}, s = {})
    public static final class g extends SuspendLambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48064a;

        public g(jc.c<? super g> cVar) {
            super(1, cVar);
        }

        @Override // oc.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(jc.c<? super kotlin.m> cVar) {
            return ((g) create(cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(jc.c<?> cVar) {
            return IlrdEventsRepository.this.new g(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f48064a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.moloco.sdk.internal.ilrd.a aVarE = IlrdEventsRepository.this.e();
                if (aVarE != null) {
                    aVarE.a();
                }
                IlrdEventsRepository ilrdEventsRepository = IlrdEventsRepository.this;
                this.f48064a = 1;
                if (ilrdEventsRepository.b(this) == coroutine_suspended) {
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

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.ilrd.IlrdEventsRepository$scheduleUploadIntervalScheduler$1", f = "IlrdEventsRepository.kt", i = {}, l = {391}, m = "invokeSuspend", n = {}, s = {})
    public static final class h extends SuspendLambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48066a;

        public h(jc.c<? super h> cVar) {
            super(1, cVar);
        }

        @Override // oc.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(jc.c<? super kotlin.m> cVar) {
            return ((h) create(cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(jc.c<?> cVar) {
            return IlrdEventsRepository.this.new h(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f48066a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                IlrdEventsRepository ilrdEventsRepository = IlrdEventsRepository.this;
                this.f48066a = 1;
                if (ilrdEventsRepository.b(this) == coroutine_suspended) {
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

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.ilrd.IlrdEventsRepository$sendEvents$1", f = "IlrdEventsRepository.kt", i = {}, l = {405}, m = "invokeSuspend", n = {}, s = {})
    public static final class i extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48068a;

        public i(jc.c<? super i> cVar) {
            super(2, cVar);
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((i) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return IlrdEventsRepository.this.new i(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f48068a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                IlrdEventsRepository ilrdEventsRepository = IlrdEventsRepository.this;
                this.f48068a = 1;
                if (ilrdEventsRepository.b(this) == coroutine_suspended) {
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

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.ilrd.IlrdEventsRepository", f = "IlrdEventsRepository.kt", i = {0, 0, 1, 1, 1}, l = {498, 436}, m = "sendEventsSuspending", n = {"this", "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv", "compressed"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
    public static final class j extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f48070a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f48071b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f48072c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ Object f48073d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f48075f;

        public j(jc.c<? super j> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f48073d = obj;
            this.f48075f |= Integer.MIN_VALUE;
            return IlrdEventsRepository.this.b(this);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.ilrd.IlrdEventsRepository$storeEventsToPersistentStorage$2", f = "IlrdEventsRepository.kt", i = {}, l = {447, 454}, m = "invokeSuspend", n = {}, s = {})
    public static final class k extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48076a;

        public k(jc.c<? super k> cVar) {
            super(2, cVar);
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((k) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return IlrdEventsRepository.this.new k(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f48076a;
            if (i10 != 0) {
                if (i10 == 1) {
                    ResultKt.throwOnFailure(obj);
                    return kotlin.m.f77947a;
                }
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return kotlin.m.f77947a;
            }
            ResultKt.throwOnFailure(obj);
            if (IlrdEventsRepository.this.b().isEmpty()) {
                i0 i0Var = IlrdEventsRepository.this.f48032m;
                this.f48076a = 1;
                if (i0Var.a("ilrd_events_store", this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return kotlin.m.f77947a;
            }
            String strEncodeToString = Base64.encodeToString(((IlrdRequest.ImpressionRevenueRequest) IlrdRequest.ImpressionRevenueRequest.newBuilder().addAllEvents(IlrdEventsRepository.this.b()).build()).toByteArray(), 2);
            i0 i0Var2 = IlrdEventsRepository.this.f48032m;
            this.f48076a = 2;
            if (i0Var2.a("ilrd_events_store", strEncodeToString, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return kotlin.m.f77947a;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.ilrd.IlrdEventsRepository$storeSessionToPersistentStorage$2", f = "IlrdEventsRepository.kt", i = {}, l = {129}, m = "invokeSuspend", n = {}, s = {})
    public static final class l extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48078a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.internal.ilrd.a f48079b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ IlrdEventsRepository f48080c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(com.moloco.sdk.internal.ilrd.a aVar, IlrdEventsRepository ilrdEventsRepository, jc.c<? super l> cVar) {
            super(2, cVar);
            this.f48079b = aVar;
            this.f48080c = ilrdEventsRepository;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((l) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return new l(this.f48079b, this.f48080c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f48078a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                String strF = this.f48079b.f();
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdEventsRepository", "Storing current session: " + strF, null, false, 12, null);
                i0 i0Var = this.f48080c.f48032m;
                this.f48078a = 1;
                if (i0Var.a("ilrd_session_store", strF, this) == coroutine_suspended) {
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

    public /* synthetic */ IlrdEventsRepository(s sVar, String str, m mVar, long j10, int i10, long j11, long j12, com.moloco.sdk.internal.services.l lVar, Lifecycle lifecycle, r rVar, String str2, String str3, i0 i0Var, com.moloco.sdk.internal.ilrd.d dVar, com.moloco.sdk.internal.ilrd.d dVar2, com.moloco.sdk.internal.ilrd.d dVar3, kotlin.jvm.internal.l lVar2) {
        this(sVar, str, mVar, j10, i10, j11, j12, lVar, lifecycle, rVar, str2, str3, i0Var, dVar, dVar2, dVar3);
    }

    @VisibleForTesting
    public static /* synthetic */ void c() {
    }

    @Nullable
    public final com.moloco.sdk.internal.ilrd.a e() {
        return this.f48037r;
    }

    @VisibleForTesting
    @NotNull
    public final com.moloco.sdk.internal.ilrd.d f() {
        return this.f48033n;
    }

    @VisibleForTesting
    @NotNull
    public final com.moloco.sdk.internal.ilrd.d g() {
        return this.f48034o;
    }

    @VisibleForTesting
    public final boolean h() {
        boolean z10 = this.f48038s.size() >= this.f48025f;
        if (z10) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdEventsRepository", "batch size reached", null, false, 12, null);
        }
        return z10;
    }

    public final synchronized void i() {
        a();
        j();
    }

    @VisibleForTesting
    public final void j() {
        this.f48033n.a(this.f48024e, new f(null));
    }

    public final void k() {
        this.f48035p.a(this.f48026g, new h(null));
    }

    @VisibleForTesting
    public final void l() {
        BuildersKt__Builders_commonKt.launch$default(this.f48021a, null, null, new i(null), 3, null);
    }

    @VisibleForTesting
    public final void m() {
        com.moloco.sdk.internal.ilrd.a aVar = new com.moloco.sdk.internal.ilrd.a(this.f48028i, null, 2, null);
        this.f48037r = aVar;
        a(this.f48027h);
        k();
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdEventsRepository", "New session started: sessionId=" + aVar.c() + ", maxBatch=" + this.f48025f + ", uploadInterval=" + ((Object) Duration.m8733toStringimpl(this.f48026g)) + ", sessionExp=" + ((Object) Duration.m8733toStringimpl(this.f48024e)) + ", maxLength=" + ((Object) Duration.m8733toStringimpl(this.f48027h)), null, false, 12, null);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onPause(@NotNull LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdEventsRepository", "onPause called, sending events", null, false, 12, null);
        l();
    }

    public IlrdEventsRepository(s scope, String url, m persistentHttpRequest, long j10, int i10, long j11, long j12, com.moloco.sdk.internal.services.l timeProvider, Lifecycle processLifeycle, r advertisingIdService, String pubId, String appId, i0 dataStoreService, com.moloco.sdk.internal.ilrd.d sessionInactiveScheduler, com.moloco.sdk.internal.ilrd.d sessionMaxLengthScheduler, com.moloco.sdk.internal.ilrd.d scheduledUploadScheduler) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(persistentHttpRequest, "persistentHttpRequest");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(processLifeycle, "processLifeycle");
        Intrinsics.checkNotNullParameter(advertisingIdService, "advertisingIdService");
        Intrinsics.checkNotNullParameter(pubId, "pubId");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(dataStoreService, "dataStoreService");
        Intrinsics.checkNotNullParameter(sessionInactiveScheduler, "sessionInactiveScheduler");
        Intrinsics.checkNotNullParameter(sessionMaxLengthScheduler, "sessionMaxLengthScheduler");
        Intrinsics.checkNotNullParameter(scheduledUploadScheduler, "scheduledUploadScheduler");
        this.f48021a = scope;
        this.f48022b = url;
        this.f48023c = persistentHttpRequest;
        this.f48024e = j10;
        this.f48025f = i10;
        this.f48026g = j11;
        this.f48027h = j12;
        this.f48028i = timeProvider;
        this.f48029j = advertisingIdService;
        this.f48030k = pubId;
        this.f48031l = appId;
        this.f48032m = dataStoreService;
        this.f48033n = sessionInactiveScheduler;
        this.f48034o = sessionMaxLengthScheduler;
        this.f48035p = scheduledUploadScheduler;
        this.f48036q = MutexKt.Mutex$default(false, 1, null);
        this.f48038s = new ArrayList();
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdEventsRepository", "ILRD repository initialized - url=" + url + ", uploadInterval=" + ((Object) Duration.m8733toStringimpl(j11)) + ", maxBatchSize=" + i10 + ", sessionExpiry=" + ((Object) Duration.m8733toStringimpl(j10)) + ", maxSessionLength=" + ((Object) Duration.m8733toStringimpl(j12)), null, false, 12, null);
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new a(processLifeycle, null), 3, null);
    }

    @VisibleForTesting
    @NotNull
    public final com.moloco.sdk.internal.ilrd.d d() {
        return this.f48035p;
    }

    @NotNull
    public final List<IlrdRequest.ImpressionLevelRevenue> b() {
        return this.f48038s;
    }

    public final Object d(jc.c<? super kotlin.m> cVar) {
        Object objWithContext;
        com.moloco.sdk.internal.ilrd.a aVar = this.f48037r;
        return (aVar != null && (objWithContext = BuildersKt.withContext(com.moloco.sdk.internal.scheduling.b.a().getDefault(), new l(aVar, this, null), cVar)) == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) ? objWithContext : kotlin.m.f77947a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.moloco.sdk.internal.ilrd.IlrdEventsRepository, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(jc.c<? super kotlin.m> r25) {
        /*
            Method dump skipped, instruction units count: 684
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.ilrd.IlrdEventsRepository.a(jc.c):java.lang.Object");
    }

    public final void b(@NotNull c.a ilrdData) {
        Intrinsics.checkNotNullParameter(ilrdData, "ilrdData");
        BuildersKt.launch(this.f48021a, EmptyCoroutineContext.f77715a, CoroutineStart.f78395a, new c(ilrdData, null));
    }

    public final Object c(jc.c<? super kotlin.m> cVar) {
        Object objWithContext = BuildersKt.withContext(com.moloco.sdk.internal.scheduling.b.a().getDefault(), new k(null), cVar);
        return objWithContext == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWithContext : kotlin.m.f77947a;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int, kotlinx.coroutines.sync.Mutex] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(jc.c<? super kotlin.m> r14) {
        /*
            Method dump skipped, instruction units count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.ilrd.IlrdEventsRepository.b(jc.c):java.lang.Object");
    }

    public /* synthetic */ IlrdEventsRepository(s sVar, String str, m mVar, long j10, int i10, long j11, long j12, com.moloco.sdk.internal.services.l lVar, Lifecycle lifecycle, r rVar, String str2, String str3, i0 i0Var, com.moloco.sdk.internal.ilrd.d dVar, com.moloco.sdk.internal.ilrd.d dVar2, com.moloco.sdk.internal.ilrd.d dVar3, int i11, kotlin.jvm.internal.l lVar2) {
        this(sVar, str, mVar, j10, i10, j11, j12, lVar, lifecycle, rVar, str2, str3, i0Var, (i11 & 8192) != 0 ? new com.moloco.sdk.internal.ilrd.d(sVar, lVar, "SessionInactiveScheduler") : dVar, (i11 & 16384) != 0 ? new com.moloco.sdk.internal.ilrd.d(sVar, lVar, "SessionMaxLengthScheduler") : dVar2, (i11 & 32768) != 0 ? new com.moloco.sdk.internal.ilrd.d(sVar, lVar, "UploadIntervalScheduler") : dVar3, null);
    }

    public final IlrdRequest.ImpressionLevelRevenue a(c.a aVar) {
        IlrdRequest.ImpressionLevelRevenue.a eventId = IlrdRequest.ImpressionLevelRevenue.newBuilder().setEventId(UUID.randomUUID().toString());
        com.moloco.sdk.internal.ilrd.a aVar2 = this.f48037r;
        if (aVar2 != null) {
            eventId.setSessionId(aVar2.c());
            Duration.Companion companion = Duration.f78311b;
            long duration = DurationKt.toDuration(this.f48028i.a() - aVar2.d(), DurationUnit.f78320c);
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdEventsRepository", "Event created: sessionId=" + aVar2.c() + ", sessionAge=" + ((Object) Duration.m8733toStringimpl(duration)), null, false, 12, null);
        }
        if (aVar instanceof c.a.b) {
            eventId.setMax(((c.a.b) aVar).b());
        } else {
            if (!(aVar instanceof c.a.C0597a)) {
                throw new NoWhenBranchMatchedException();
            }
            eventId.setLevelplay(((c.a.C0597a) aVar).b());
        }
        return (IlrdRequest.ImpressionLevelRevenue) eventId.build();
    }

    @VisibleForTesting
    public final void a() {
        com.moloco.sdk.internal.ilrd.a aVar = this.f48037r;
        if (aVar != null && !aVar.e()) {
            Duration.Companion companion = Duration.f78311b;
            long duration = DurationKt.toDuration(this.f48028i.a() - aVar.d(), DurationUnit.f78320c);
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdEventsRepository", "Session validation - age: " + ((Object) Duration.m8733toStringimpl(duration)) + ", limit: " + ((Object) Duration.m8733toStringimpl(this.f48027h)), null, false, 12, null);
            return;
        }
        m();
    }

    public final void a(long j10) {
        this.f48034o.a(j10, new g(null));
    }
}
