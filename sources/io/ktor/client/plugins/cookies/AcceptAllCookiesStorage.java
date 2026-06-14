package io.ktor.client.plugins.cookies;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import io.ktor.client.plugins.cookies.AcceptAllCookiesStorage;
import io.ktor.http.Cookie;
import io.ktor.http.Url;
import io.ktor.util.date.DateJvmKt;
import io.ktor.util.date.GMTDate;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.b0;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class AcceptAllCookiesStorage implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final oc.a f68942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f68943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Mutex f68944c;

    @NotNull
    private volatile /* synthetic */ long oldestCookie;

    /* JADX INFO: Access modifiers changed from: private */
    static final class CookieWithTimestamp {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Cookie f68945a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f68946b;

        public CookieWithTimestamp(@NotNull Cookie cookie, long j10) {
            Intrinsics.checkNotNullParameter(cookie, "cookie");
            this.f68945a = cookie;
            this.f68946b = j10;
        }

        public static /* synthetic */ CookieWithTimestamp copy$default(CookieWithTimestamp cookieWithTimestamp, Cookie cookie, long j10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                cookie = cookieWithTimestamp.f68945a;
            }
            if ((i10 & 2) != 0) {
                j10 = cookieWithTimestamp.f68946b;
            }
            return cookieWithTimestamp.copy(cookie, j10);
        }

        @NotNull
        public final Cookie component1() {
            return this.f68945a;
        }

        public final long component2() {
            return this.f68946b;
        }

        @NotNull
        public final CookieWithTimestamp copy(@NotNull Cookie cookie, long j10) {
            Intrinsics.checkNotNullParameter(cookie, "cookie");
            return new CookieWithTimestamp(cookie, j10);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CookieWithTimestamp)) {
                return false;
            }
            CookieWithTimestamp cookieWithTimestamp = (CookieWithTimestamp) obj;
            return Intrinsics.areEqual(this.f68945a, cookieWithTimestamp.f68945a) && this.f68946b == cookieWithTimestamp.f68946b;
        }

        @NotNull
        public final Cookie getCookie() {
            return this.f68945a;
        }

        public final long getCreatedAt() {
            return this.f68946b;
        }

        public int hashCode() {
            return (this.f68945a.hashCode() * 31) + Long.hashCode(this.f68946b);
        }

        @NotNull
        public String toString() {
            return "CookieWithTimestamp(cookie=" + this.f68945a + ", createdAt=" + this.f68946b + ')';
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.cookies.AcceptAllCookiesStorage$addCookie$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.cookies.AcceptAllCookiesStorage", f = "AcceptAllCookiesStorage.kt", i = {0, 0, 0}, l = {79}, m = "addCookie", n = {IronSourceConstants.REQUEST_URL, "cookie", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AcceptAllCookiesStorage.this.addCookie(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.cookies.AcceptAllCookiesStorage$get$1, reason: invalid class name and case insensitive filesystem */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.cookies.AcceptAllCookiesStorage", f = "AcceptAllCookiesStorage.kt", i = {0, 0}, l = {79}, m = "get", n = {IronSourceConstants.REQUEST_URL, "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"})
    static final class C40321 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C40321(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AcceptAllCookiesStorage.this.get(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AcceptAllCookiesStorage() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long h() {
        return DateJvmKt.getTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(Cookie cookie, Url url, CookieWithTimestamp cookieWithTimestamp) {
        Intrinsics.checkNotNullParameter(cookieWithTimestamp, "<destruct>");
        Cookie cookieComponent1 = cookieWithTimestamp.component1();
        return Intrinsics.areEqual(cookieComponent1.getName(), cookie.getName()) && CookiesStorageKt.matches(cookieComponent1, url);
    }

    private final void j(final long j10) {
        b0.removeAll(this.f68943b, new l() { // from class: io.ktor.client.plugins.cookies.b
            @Override // oc.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(AcceptAllCookiesStorage.k(this.f68958a, j10, (AcceptAllCookiesStorage.CookieWithTimestamp) obj));
            }
        });
        long jMin = Long.MAX_VALUE;
        for (CookieWithTimestamp cookieWithTimestamp : this.f68943b) {
            Long l10 = l(cookieWithTimestamp.component1(), cookieWithTimestamp.component2());
            if (l10 != null) {
                jMin = Math.min(jMin, l10.longValue());
            }
        }
        this.oldestCookie = jMin;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean k(AcceptAllCookiesStorage acceptAllCookiesStorage, long j10, CookieWithTimestamp cookieWithTimestamp) {
        Intrinsics.checkNotNullParameter(cookieWithTimestamp, "<destruct>");
        Long l10 = acceptAllCookiesStorage.l(cookieWithTimestamp.component1(), cookieWithTimestamp.component2());
        return l10 != null && l10.longValue() < j10;
    }

    private final Long l(Cookie cookie, long j10) {
        Integer maxAgeInt = cookie.getMaxAgeInt();
        if (maxAgeInt != null) {
            return Long.valueOf(j10 + (((long) maxAgeInt.intValue()) * 1000));
        }
        GMTDate expires = cookie.getExpires();
        if (expires != null) {
            return Long.valueOf(expires.getTimestamp());
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // io.ktor.client.plugins.cookies.d
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object addCookie(@org.jetbrains.annotations.NotNull final io.ktor.http.Url r6, @org.jetbrains.annotations.NotNull final io.ktor.http.Cookie r7, @org.jetbrains.annotations.NotNull jc.c<? super kotlin.m> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof io.ktor.client.plugins.cookies.AcceptAllCookiesStorage.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            io.ktor.client.plugins.cookies.AcceptAllCookiesStorage$addCookie$1 r0 = (io.ktor.client.plugins.cookies.AcceptAllCookiesStorage.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.client.plugins.cookies.AcceptAllCookiesStorage$addCookie$1 r0 = new io.ktor.client.plugins.cookies.AcceptAllCookiesStorage$addCookie$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r6 = r0.L$2
            kotlinx.coroutines.sync.Mutex r6 = (kotlinx.coroutines.sync.Mutex) r6
            java.lang.Object r7 = r0.L$1
            io.ktor.http.Cookie r7 = (io.ktor.http.Cookie) r7
            java.lang.Object r0 = r0.L$0
            io.ktor.http.Url r0 = (io.ktor.http.Url) r0
            kotlin.ResultKt.throwOnFailure(r8)
            r8 = r6
            r6 = r0
            goto L61
        L38:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L40:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.String r8 = r7.getName()
            boolean r8 = kotlin.text.j.isBlank(r8)
            if (r8 == 0) goto L50
            kotlin.m r6 = kotlin.m.f77947a
            return r6
        L50:
            kotlinx.coroutines.sync.Mutex r8 = r5.f68944c
            r0.L$0 = r6
            r0.L$1 = r7
            r0.L$2 = r8
            r0.label = r3
            java.lang.Object r0 = r8.lock(r4, r0)
            if (r0 != r1) goto L61
            return r1
        L61:
            java.util.List r0 = r5.f68943b     // Catch: java.lang.Throwable -> L98
            io.ktor.client.plugins.cookies.a r1 = new io.ktor.client.plugins.cookies.a     // Catch: java.lang.Throwable -> L98
            r1.<init>()     // Catch: java.lang.Throwable -> L98
            kotlin.collections.b0.removeAll(r0, r1)     // Catch: java.lang.Throwable -> L98
            oc.a r0 = r5.f68942a     // Catch: java.lang.Throwable -> L98
            java.lang.Object r0 = r0.invoke()     // Catch: java.lang.Throwable -> L98
            java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Throwable -> L98
            long r0 = r0.longValue()     // Catch: java.lang.Throwable -> L98
            java.util.List r2 = r5.f68943b     // Catch: java.lang.Throwable -> L98
            io.ktor.client.plugins.cookies.AcceptAllCookiesStorage$CookieWithTimestamp r3 = new io.ktor.client.plugins.cookies.AcceptAllCookiesStorage$CookieWithTimestamp     // Catch: java.lang.Throwable -> L98
            io.ktor.http.Cookie r6 = io.ktor.client.plugins.cookies.CookiesStorageKt.fillDefaults(r7, r6)     // Catch: java.lang.Throwable -> L98
            r3.<init>(r6, r0)     // Catch: java.lang.Throwable -> L98
            r2.add(r3)     // Catch: java.lang.Throwable -> L98
            java.lang.Long r6 = r5.l(r7, r0)     // Catch: java.lang.Throwable -> L98
            if (r6 == 0) goto L9c
            long r6 = r6.longValue()     // Catch: java.lang.Throwable -> L98
            long r0 = r5.oldestCookie     // Catch: java.lang.Throwable -> L98
            int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r0 <= 0) goto L9a
            r5.oldestCookie = r6     // Catch: java.lang.Throwable -> L98
            goto L9a
        L98:
            r6 = move-exception
            goto La2
        L9a:
            kotlin.m r6 = kotlin.m.f77947a     // Catch: java.lang.Throwable -> L98
        L9c:
            r8.unlock(r4)
            kotlin.m r6 = kotlin.m.f77947a
            return r6
        La2:
            r8.unlock(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.cookies.AcceptAllCookiesStorage.addCookie(io.ktor.http.Url, io.ktor.http.Cookie, jc.c):java.lang.Object");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // io.ktor.client.plugins.cookies.d
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object get(@org.jetbrains.annotations.NotNull io.ktor.http.Url r6, @org.jetbrains.annotations.NotNull jc.c<? super java.util.List<io.ktor.http.Cookie>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof io.ktor.client.plugins.cookies.AcceptAllCookiesStorage.C40321
            if (r0 == 0) goto L13
            r0 = r7
            io.ktor.client.plugins.cookies.AcceptAllCookiesStorage$get$1 r0 = (io.ktor.client.plugins.cookies.AcceptAllCookiesStorage.C40321) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.client.plugins.cookies.AcceptAllCookiesStorage$get$1 r0 = new io.ktor.client.plugins.cookies.AcceptAllCookiesStorage$get$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r6 = r0.L$1
            kotlinx.coroutines.sync.Mutex r6 = (kotlinx.coroutines.sync.Mutex) r6
            java.lang.Object r0 = r0.L$0
            io.ktor.http.Url r0 = (io.ktor.http.Url) r0
            kotlin.ResultKt.throwOnFailure(r7)
            r7 = r6
            r6 = r0
            goto L4e
        L34:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3c:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.sync.Mutex r7 = r5.f68944c
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r3
            java.lang.Object r0 = r7.lock(r4, r0)
            if (r0 != r1) goto L4e
            return r1
        L4e:
            oc.a r0 = r5.f68942a     // Catch: java.lang.Throwable -> L64
            java.lang.Object r0 = r0.invoke()     // Catch: java.lang.Throwable -> L64
            java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Throwable -> L64
            long r0 = r0.longValue()     // Catch: java.lang.Throwable -> L64
            long r2 = r5.oldestCookie     // Catch: java.lang.Throwable -> L64
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 < 0) goto L66
            r5.j(r0)     // Catch: java.lang.Throwable -> L64
            goto L66
        L64:
            r6 = move-exception
            goto Lb5
        L66:
            java.util.List r0 = r5.f68943b     // Catch: java.lang.Throwable -> L64
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch: java.lang.Throwable -> L64
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L64
            r1.<init>()     // Catch: java.lang.Throwable -> L64
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L64
        L73:
            boolean r2 = r0.hasNext()     // Catch: java.lang.Throwable -> L64
            if (r2 == 0) goto L8e
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Throwable -> L64
            r3 = r2
            io.ktor.client.plugins.cookies.AcceptAllCookiesStorage$CookieWithTimestamp r3 = (io.ktor.client.plugins.cookies.AcceptAllCookiesStorage.CookieWithTimestamp) r3     // Catch: java.lang.Throwable -> L64
            io.ktor.http.Cookie r3 = r3.getCookie()     // Catch: java.lang.Throwable -> L64
            boolean r3 = io.ktor.client.plugins.cookies.CookiesStorageKt.matches(r3, r6)     // Catch: java.lang.Throwable -> L64
            if (r3 == 0) goto L73
            r1.add(r2)     // Catch: java.lang.Throwable -> L64
            goto L73
        L8e:
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L64
            r0 = 10
            int r0 = kotlin.collections.b0.collectionSizeOrDefault(r1, r0)     // Catch: java.lang.Throwable -> L64
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L64
            java.util.Iterator r0 = r1.iterator()     // Catch: java.lang.Throwable -> L64
        L9d:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L64
            if (r1 == 0) goto Lb1
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L64
            io.ktor.client.plugins.cookies.AcceptAllCookiesStorage$CookieWithTimestamp r1 = (io.ktor.client.plugins.cookies.AcceptAllCookiesStorage.CookieWithTimestamp) r1     // Catch: java.lang.Throwable -> L64
            io.ktor.http.Cookie r1 = r1.getCookie()     // Catch: java.lang.Throwable -> L64
            r6.add(r1)     // Catch: java.lang.Throwable -> L64
            goto L9d
        Lb1:
            r7.unlock(r4)
            return r6
        Lb5:
            r7.unlock(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.cookies.AcceptAllCookiesStorage.get(io.ktor.http.Url, jc.c):java.lang.Object");
    }

    public AcceptAllCookiesStorage(@NotNull oc.a clock) {
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.f68942a = clock;
        this.f68943b = new ArrayList();
        this.oldestCookie = 0L;
        this.f68944c = MutexKt.Mutex$default(false, 1, null);
    }

    public /* synthetic */ AcceptAllCookiesStorage(oc.a aVar, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? new oc.a() { // from class: io.ktor.client.plugins.cookies.c
            @Override // oc.a
            public final Object invoke() {
                return Long.valueOf(AcceptAllCookiesStorage.h());
            }
        } : aVar);
    }
}
