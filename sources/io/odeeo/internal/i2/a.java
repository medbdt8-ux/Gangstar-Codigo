package io.odeeo.internal.i2;

import io.odeeo.internal.x1.j;
import io.odeeo.internal.x1.k;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class a extends j<ResponseBody, C0976a> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final k f72606b;

    /* JADX INFO: renamed from: io.odeeo.internal.i2.a$a, reason: collision with other inner class name */
    public static final class C0976a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f72607a;

        public C0976a(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.f72607a = url;
        }

        public static /* synthetic */ C0976a copy$default(C0976a c0976a, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = c0976a.f72607a;
            }
            return c0976a.copy(str);
        }

        @NotNull
        public final String component1() {
            return this.f72607a;
        }

        @NotNull
        public final C0976a copy(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new C0976a(url);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0976a) && Intrinsics.areEqual(this.f72607a, ((C0976a) obj).f72607a);
        }

        @NotNull
        public final String getUrl() {
            return this.f72607a;
        }

        public int hashCode() {
            return this.f72607a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Params(url=" + this.f72607a + ')';
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.usecase.tracking.TrackExternalEventUseCase", f = "TrackExternalEventUseCase.kt", i = {0}, l = {18}, m = "execute", n = {"this"}, s = {"L$0"})
    public static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f72608a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f72609b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f72611d;

        public b(jc.c<? super b> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f72609b = obj;
            this.f72611d |= Integer.MIN_VALUE;
            return a.this.a((C0976a) null, this);
        }
    }

    public a(@NotNull k sdkApi) {
        Intrinsics.checkNotNullParameter(sdkApi, "sdkApi");
        this.f72606b = sdkApi;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull io.odeeo.internal.i2.a.C0976a r5, @org.jetbrains.annotations.NotNull jc.c<? super io.odeeo.internal.c.c<? extends okhttp3.ResponseBody, ? extends io.odeeo.internal.v1.a>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof io.odeeo.internal.i2.a.b
            if (r0 == 0) goto L13
            r0 = r6
            io.odeeo.internal.i2.a$b r0 = (io.odeeo.internal.i2.a.b) r0
            int r1 = r0.f72611d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f72611d = r1
            goto L18
        L13:
            io.odeeo.internal.i2.a$b r0 = new io.odeeo.internal.i2.a$b
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f72609b
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f72611d
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r5 = r0.f72608a
            io.odeeo.internal.i2.a r5 = (io.odeeo.internal.i2.a) r5
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L2d
            goto L4c
        L2d:
            r6 = move-exception
            goto L56
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            kotlin.ResultKt.throwOnFailure(r6)
            io.odeeo.internal.x1.k r6 = r4.f72606b     // Catch: java.lang.Exception -> L54
            java.lang.String r5 = r5.getUrl()     // Catch: java.lang.Exception -> L54
            r0.f72608a = r4     // Catch: java.lang.Exception -> L54
            r0.f72611d = r3     // Catch: java.lang.Exception -> L54
            java.lang.Object r6 = r6.trackExternalEvent(r5, r0)     // Catch: java.lang.Exception -> L54
            if (r6 != r1) goto L4b
            return r1
        L4b:
            r5 = r4
        L4c:
            io.odeeo.internal.q2.r r6 = (io.odeeo.internal.q2.r) r6     // Catch: java.lang.Exception -> L2d
            io.odeeo.internal.c.b r0 = new io.odeeo.internal.c.b     // Catch: java.lang.Exception -> L2d
            r0.<init>(r6)     // Catch: java.lang.Exception -> L2d
            goto L5b
        L54:
            r6 = move-exception
            r5 = r4
        L56:
            io.odeeo.internal.c.a r0 = new io.odeeo.internal.c.a
            r0.<init>(r6)
        L5b:
            io.odeeo.internal.c.c r6 = io.odeeo.internal.k2.u.transformNetworkErrors(r0)
            java.lang.String r0 = "TrackExternalEvent"
            io.odeeo.internal.c.c r5 = r5.a(r0, r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.i2.a.a(io.odeeo.internal.i2.a$a, jc.c):java.lang.Object");
    }

    @Override // io.odeeo.internal.d2.a
    public /* bridge */ /* synthetic */ Object execute(Object obj, jc.c cVar) {
        return a((C0976a) obj, (jc.c<? super io.odeeo.internal.c.c<? extends ResponseBody, ? extends io.odeeo.internal.v1.a>>) cVar);
    }
}
