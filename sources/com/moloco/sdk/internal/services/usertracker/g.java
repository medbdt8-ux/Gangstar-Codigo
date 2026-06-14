package com.moloco.sdk.internal.services.usertracker;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f49460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.moloco.sdk.internal.services.usertracker.b f49461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Mutex f49462c;

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.services.usertracker.UserTrackerServiceImpl", f = "UserTrackerService.kt", i = {0, 0, 1}, l = {48, 29}, m = "clear", n = {"this", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0"})
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f49463a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f49464b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f49465c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f49467e;

        public a(jc.c<? super a> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f49465c = obj;
            this.f49467e |= Integer.MIN_VALUE;
            return g.this.a(this);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.services.usertracker.UserTrackerServiceImpl", f = "UserTrackerService.kt", i = {0, 0, 1, 1, 2, 2}, l = {48, 33, 36}, m = "getIdentifier", n = {"this", "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "currentId"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
    public static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f49468a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f49469b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f49470c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f49472e;

        public b(jc.c<? super b> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f49470c = obj;
            this.f49472e |= Integer.MIN_VALUE;
            return g.this.b(this);
        }
    }

    public g(@NotNull d idGenerator, @NotNull com.moloco.sdk.internal.services.usertracker.b idRepository) {
        Intrinsics.checkNotNullParameter(idGenerator, "idGenerator");
        Intrinsics.checkNotNullParameter(idRepository, "idRepository");
        this.f49460a = idGenerator;
        this.f49461b = idRepository;
        this.f49462c = MutexKt.Mutex$default(false, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.moloco.sdk.internal.services.usertracker.e
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull jc.c<? super kotlin.m> r8) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.moloco.sdk.internal.services.usertracker.g.a
            if (r0 == 0) goto L13
            r0 = r8
            com.moloco.sdk.internal.services.usertracker.g$a r0 = (com.moloco.sdk.internal.services.usertracker.g.a) r0
            int r1 = r0.f49467e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f49467e = r1
            goto L18
        L13:
            com.moloco.sdk.internal.services.usertracker.g$a r0 = new com.moloco.sdk.internal.services.usertracker.g$a
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f49465c
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f49467e
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L48
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r0 = r0.f49463a
            kotlinx.coroutines.sync.Mutex r0 = (kotlinx.coroutines.sync.Mutex) r0
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L31
            goto L6b
        L31:
            r8 = move-exception
            goto L71
        L33:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L3b:
            java.lang.Object r2 = r0.f49464b
            kotlinx.coroutines.sync.Mutex r2 = (kotlinx.coroutines.sync.Mutex) r2
            java.lang.Object r4 = r0.f49463a
            com.moloco.sdk.internal.services.usertracker.g r4 = (com.moloco.sdk.internal.services.usertracker.g) r4
            kotlin.ResultKt.throwOnFailure(r8)
            r8 = r2
            goto L5b
        L48:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.sync.Mutex r8 = r7.f49462c
            r0.f49463a = r7
            r0.f49464b = r8
            r0.f49467e = r4
            java.lang.Object r2 = r8.lock(r5, r0)
            if (r2 != r1) goto L5a
            return r1
        L5a:
            r4 = r7
        L5b:
            com.moloco.sdk.internal.services.usertracker.b r2 = r4.f49461b     // Catch: java.lang.Throwable -> L75
            r0.f49463a = r8     // Catch: java.lang.Throwable -> L75
            r0.f49464b = r5     // Catch: java.lang.Throwable -> L75
            r0.f49467e = r3     // Catch: java.lang.Throwable -> L75
            java.lang.Object r0 = r2.a(r0)     // Catch: java.lang.Throwable -> L75
            if (r0 != r1) goto L6a
            return r1
        L6a:
            r0 = r8
        L6b:
            kotlin.m r8 = kotlin.m.f77947a     // Catch: java.lang.Throwable -> L31
            r0.unlock(r5)
            return r8
        L71:
            r6 = r0
            r0 = r8
            r8 = r6
            goto L76
        L75:
            r0 = move-exception
        L76:
            r8.unlock(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.services.usertracker.g.a(jc.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0089 A[Catch: all -> 0x0050, TRY_LEAVE, TryCatch #0 {all -> 0x0050, blocks: (B:21:0x004c, B:34:0x0085, B:36:0x0089), top: B:47:0x004c }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.moloco.sdk.internal.services.usertracker.e
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b(@org.jetbrains.annotations.NotNull jc.c<? super java.lang.String> r9) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.moloco.sdk.internal.services.usertracker.g.b
            if (r0 == 0) goto L13
            r0 = r9
            com.moloco.sdk.internal.services.usertracker.g$b r0 = (com.moloco.sdk.internal.services.usertracker.g.b) r0
            int r1 = r0.f49472e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f49472e = r1
            goto L18
        L13:
            com.moloco.sdk.internal.services.usertracker.g$b r0 = new com.moloco.sdk.internal.services.usertracker.g$b
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f49470c
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f49472e
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L5f
            if (r2 == r5) goto L52
            if (r2 == r4) goto L44
            if (r2 != r3) goto L3c
            java.lang.Object r1 = r0.f49469b
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.f49468a
            kotlinx.coroutines.sync.Mutex r0 = (kotlinx.coroutines.sync.Mutex) r0
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L39
            goto La0
        L39:
            r9 = move-exception
            goto La8
        L3c:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L44:
            java.lang.Object r2 = r0.f49469b
            kotlinx.coroutines.sync.Mutex r2 = (kotlinx.coroutines.sync.Mutex) r2
            java.lang.Object r4 = r0.f49468a
            com.moloco.sdk.internal.services.usertracker.g r4 = (com.moloco.sdk.internal.services.usertracker.g) r4
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L50
            goto L85
        L50:
            r9 = move-exception
            goto La9
        L52:
            java.lang.Object r2 = r0.f49469b
            kotlinx.coroutines.sync.Mutex r2 = (kotlinx.coroutines.sync.Mutex) r2
            java.lang.Object r5 = r0.f49468a
            com.moloco.sdk.internal.services.usertracker.g r5 = (com.moloco.sdk.internal.services.usertracker.g) r5
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = r2
            goto L72
        L5f:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlinx.coroutines.sync.Mutex r9 = r8.f49462c
            r0.f49468a = r8
            r0.f49469b = r9
            r0.f49472e = r5
            java.lang.Object r2 = r9.lock(r6, r0)
            if (r2 != r1) goto L71
            return r1
        L71:
            r5 = r8
        L72:
            com.moloco.sdk.internal.services.usertracker.b r2 = r5.f49461b     // Catch: java.lang.Throwable -> La4
            r0.f49468a = r5     // Catch: java.lang.Throwable -> La4
            r0.f49469b = r9     // Catch: java.lang.Throwable -> La4
            r0.f49472e = r4     // Catch: java.lang.Throwable -> La4
            java.lang.Object r2 = r2.b(r0)     // Catch: java.lang.Throwable -> La4
            if (r2 != r1) goto L81
            return r1
        L81:
            r4 = r5
            r7 = r2
            r2 = r9
            r9 = r7
        L85:
            java.lang.String r9 = (java.lang.String) r9     // Catch: java.lang.Throwable -> L50
            if (r9 != 0) goto L9e
            com.moloco.sdk.internal.services.usertracker.d r9 = r4.f49460a     // Catch: java.lang.Throwable -> L50
            java.lang.String r9 = r9.a()     // Catch: java.lang.Throwable -> L50
            com.moloco.sdk.internal.services.usertracker.b r4 = r4.f49461b     // Catch: java.lang.Throwable -> L50
            r0.f49468a = r2     // Catch: java.lang.Throwable -> L50
            r0.f49469b = r9     // Catch: java.lang.Throwable -> L50
            r0.f49472e = r3     // Catch: java.lang.Throwable -> L50
            java.lang.Object r0 = r4.a(r9, r0)     // Catch: java.lang.Throwable -> L50
            if (r0 != r1) goto L9e
            return r1
        L9e:
            r1 = r9
            r0 = r2
        La0:
            r0.unlock(r6)
            return r1
        La4:
            r0 = move-exception
            r7 = r0
            r0 = r9
            r9 = r7
        La8:
            r2 = r0
        La9:
            r2.unlock(r6)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.services.usertracker.g.b(jc.c):java.lang.Object");
    }
}
