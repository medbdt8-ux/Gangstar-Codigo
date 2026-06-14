package com.moloco.sdk.acm.db;

import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;
import com.fyber.inneractive.sdk.bidder.TokenParametersOuterClass$TokenParameters;
import java.util.List;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface d {

    public static final class a {

        /* JADX INFO: renamed from: com.moloco.sdk.acm.db.d$a$a, reason: collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.acm.db.MetricsDAO$DefaultImpls", f = "MetricsDAO.kt", i = {0, 0, 0, 1}, l = {58, 62}, m = "deleteAndReturnDeletedEvents", n = {"$this", "deletedEvents", "eventsToDeleteChunk", "deletedEvents"}, s = {"L$0", "L$1", "L$2", "L$0"})
        public static final class C0588a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Object f47720a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public Object f47721b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public Object f47722c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public /* synthetic */ Object f47723d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f47724e;

            public C0588a(jc.c<? super C0588a> cVar) {
                super(cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                this.f47723d = obj;
                this.f47724e |= Integer.MIN_VALUE;
                return a.a(null, this);
            }
        }

        @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.acm.db.MetricsDAO$DefaultImpls", f = "MetricsDAO.kt", i = {0}, l = {TokenParametersOuterClass$TokenParameters.CHILDMODE_FIELD_NUMBER, TokenParametersOuterClass$TokenParameters.COPPAAPPLIES_FIELD_NUMBER}, m = "resetDatabase", n = {"$this"}, s = {"L$0"})
        public static final class b extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Object f47725a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ Object f47726b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f47727c;

            public b(jc.c<? super b> cVar) {
                super(cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                this.f47726b = obj;
                this.f47727c |= Integer.MIN_VALUE;
                return a.b(null, this);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x006d  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00a3 -> B:32:0x00a5). Please report as a decompilation issue!!! */
        @androidx.room.Transaction
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.Object a(@org.jetbrains.annotations.NotNull com.moloco.sdk.acm.db.d r9, @org.jetbrains.annotations.NotNull jc.c<? super java.util.List<com.moloco.sdk.acm.db.b>> r10) {
            /*
                boolean r0 = r10 instanceof com.moloco.sdk.acm.db.d.a.C0588a
                if (r0 == 0) goto L13
                r0 = r10
                com.moloco.sdk.acm.db.d$a$a r0 = (com.moloco.sdk.acm.db.d.a.C0588a) r0
                int r1 = r0.f47724e
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f47724e = r1
                goto L18
            L13:
                com.moloco.sdk.acm.db.d$a$a r0 = new com.moloco.sdk.acm.db.d$a$a
                r0.<init>(r10)
            L18:
                java.lang.Object r10 = r0.f47723d
                java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
                int r2 = r0.f47724e
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L49
                if (r2 == r4) goto L38
                if (r2 != r3) goto L30
                java.lang.Object r9 = r0.f47720a
                java.util.List r9 = (java.util.List) r9
                kotlin.ResultKt.throwOnFailure(r10)
                goto L6c
            L30:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L38:
                java.lang.Object r9 = r0.f47722c
                java.util.List r9 = (java.util.List) r9
                java.lang.Object r2 = r0.f47721b
                java.util.List r2 = (java.util.List) r2
                java.lang.Object r5 = r0.f47720a
                com.moloco.sdk.acm.db.d r5 = (com.moloco.sdk.acm.db.d) r5
                kotlin.ResultKt.throwOnFailure(r10)
                r10 = r2
                goto La5
            L49:
                kotlin.ResultKt.throwOnFailure(r10)
                java.util.ArrayList r10 = new java.util.ArrayList
                r10.<init>()
            L51:
                java.util.List r2 = r9.b()
                boolean r5 = r2.isEmpty()
                if (r5 == 0) goto L6d
                r0.f47720a = r10
                r2 = 0
                r0.f47721b = r2
                r0.f47722c = r2
                r0.f47724e = r3
                java.lang.Object r9 = r9.d(r0)
                if (r9 != r1) goto L6b
                return r1
            L6b:
                r9 = r10
            L6c:
                return r9
            L6d:
                java.util.ArrayList r5 = new java.util.ArrayList
                r6 = 10
                int r6 = kotlin.collections.b0.collectionSizeOrDefault(r2, r6)
                r5.<init>(r6)
                java.util.Iterator r6 = r2.iterator()
            L7c:
                boolean r7 = r6.hasNext()
                if (r7 == 0) goto L94
                java.lang.Object r7 = r6.next()
                com.moloco.sdk.acm.db.b r7 = (com.moloco.sdk.acm.db.b) r7
                long r7 = r7.i()
                java.lang.Long r7 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r7)
                r5.add(r7)
                goto L7c
            L94:
                r0.f47720a = r9
                r0.f47721b = r10
                r0.f47722c = r2
                r0.f47724e = r4
                java.lang.Object r5 = r9.a(r5, r0)
                if (r5 != r1) goto La3
                return r1
            La3:
                r5 = r9
                r9 = r2
            La5:
                r10.addAll(r9)
                r9 = r5
                goto L51
            */
            throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.acm.db.d.a.a(com.moloco.sdk.acm.db.d, jc.c):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @androidx.room.Transaction
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.Object b(@org.jetbrains.annotations.NotNull com.moloco.sdk.acm.db.d r5, @org.jetbrains.annotations.NotNull jc.c<? super kotlin.m> r6) {
            /*
                boolean r0 = r6 instanceof com.moloco.sdk.acm.db.d.a.b
                if (r0 == 0) goto L13
                r0 = r6
                com.moloco.sdk.acm.db.d$a$b r0 = (com.moloco.sdk.acm.db.d.a.b) r0
                int r1 = r0.f47727c
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f47727c = r1
                goto L18
            L13:
                com.moloco.sdk.acm.db.d$a$b r0 = new com.moloco.sdk.acm.db.d$a$b
                r0.<init>(r6)
            L18:
                java.lang.Object r6 = r0.f47726b
                java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
                int r2 = r0.f47727c
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L3c
                if (r2 == r4) goto L34
                if (r2 != r3) goto L2c
                kotlin.ResultKt.throwOnFailure(r6)
                goto L56
            L2c:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L34:
                java.lang.Object r5 = r0.f47725a
                com.moloco.sdk.acm.db.d r5 = (com.moloco.sdk.acm.db.d) r5
                kotlin.ResultKt.throwOnFailure(r6)
                goto L4a
            L3c:
                kotlin.ResultKt.throwOnFailure(r6)
                r0.f47725a = r5
                r0.f47727c = r4
                java.lang.Object r6 = r5.b(r0)
                if (r6 != r1) goto L4a
                return r1
            L4a:
                r6 = 0
                r0.f47725a = r6
                r0.f47727c = r3
                java.lang.Object r5 = r5.d(r0)
                if (r5 != r1) goto L56
                return r1
            L56:
                kotlin.m r5 = kotlin.m.f77947a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.acm.db.d.a.b(com.moloco.sdk.acm.db.d, jc.c):java.lang.Object");
        }
    }

    @Insert(onConflict = 1)
    long a(@NotNull b bVar);

    @Query("SELECT * FROM events WHERE id = :eventId")
    @Nullable
    b a(long j10);

    @Query("DELETE FROM events WHERE id IN (:ids)")
    @Nullable
    Object a(@NotNull List<Long> list, @NotNull jc.c<? super m> cVar);

    @Transaction
    @Nullable
    Object a(@NotNull jc.c<? super List<b>> cVar);

    @Query("SELECT * FROM events")
    @NotNull
    List<b> a();

    @Insert(onConflict = 1)
    @NotNull
    List<Long> a(@NotNull List<b> list);

    @Query("DELETE FROM events")
    @Nullable
    Object b(@NotNull jc.c<? super m> cVar);

    @Query("SELECT * FROM events LIMIT 900")
    @NotNull
    List<b> b();

    @Insert(onConflict = 3)
    @NotNull
    List<Long> b(@NotNull List<b> list);

    @Transaction
    @Nullable
    Object c(@NotNull jc.c<? super m> cVar);

    @Query("DELETE FROM sqlite_sequence WHERE name='events'")
    @Nullable
    Object d(@NotNull jc.c<? super m> cVar);
}
