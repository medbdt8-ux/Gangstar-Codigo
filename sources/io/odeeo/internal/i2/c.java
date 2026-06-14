package io.odeeo.internal.i2;

import io.odeeo.internal.x1.j;
import io.odeeo.internal.x1.k;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class c extends j<ResponseBody, a> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final k f72613b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f72614a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final io.odeeo.internal.c2.c f72615b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f72616c;

        public a(@NotNull String url, @NotNull io.odeeo.internal.c2.c parameters, int i10) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            this.f72614a = url;
            this.f72615b = parameters;
            this.f72616c = i10;
        }

        public static /* synthetic */ a copy$default(a aVar, String str, io.odeeo.internal.c2.c cVar, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = aVar.f72614a;
            }
            if ((i11 & 2) != 0) {
                cVar = aVar.f72615b;
            }
            if ((i11 & 4) != 0) {
                i10 = aVar.f72616c;
            }
            return aVar.copy(str, cVar, i10);
        }

        @NotNull
        public final String component1() {
            return this.f72614a;
        }

        @NotNull
        public final io.odeeo.internal.c2.c component2() {
            return this.f72615b;
        }

        public final int component3() {
            return this.f72616c;
        }

        @NotNull
        public final a copy(@NotNull String url, @NotNull io.odeeo.internal.c2.c parameters, int i10) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            return new a(url, parameters, i10);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f72614a, aVar.f72614a) && Intrinsics.areEqual(this.f72615b, aVar.f72615b) && this.f72616c == aVar.f72616c;
        }

        public final int getEventRetryCount() {
            return this.f72616c;
        }

        @NotNull
        public final io.odeeo.internal.c2.c getParameters() {
            return this.f72615b;
        }

        @NotNull
        public final String getUrl() {
            return this.f72614a;
        }

        public int hashCode() {
            return (((this.f72614a.hashCode() * 31) + this.f72615b.hashCode()) * 31) + Integer.hashCode(this.f72616c);
        }

        @NotNull
        public String toString() {
            return "Params(url=" + this.f72614a + ", parameters=" + this.f72615b + ", eventRetryCount=" + this.f72616c + ')';
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.usecase.tracking.TrackInternalEventUseCase", f = "TrackInternalEventUseCase.kt", i = {0}, l = {19}, m = "execute", n = {"this"}, s = {"L$0"})
    public static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f72617a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f72618b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f72620d;

        public b(jc.c<? super b> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f72618b = obj;
            this.f72620d |= Integer.MIN_VALUE;
            return c.this.a((a) null, this);
        }
    }

    public c(@NotNull k sdkApi) {
        Intrinsics.checkNotNullParameter(sdkApi, "sdkApi");
        this.f72613b = sdkApi;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull io.odeeo.internal.i2.c.a r6, @org.jetbrains.annotations.NotNull jc.c<? super io.odeeo.internal.c.c<? extends okhttp3.ResponseBody, ? extends io.odeeo.internal.v1.a>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof io.odeeo.internal.i2.c.b
            if (r0 == 0) goto L13
            r0 = r7
            io.odeeo.internal.i2.c$b r0 = (io.odeeo.internal.i2.c.b) r0
            int r1 = r0.f72620d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f72620d = r1
            goto L18
        L13:
            io.odeeo.internal.i2.c$b r0 = new io.odeeo.internal.i2.c$b
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f72618b
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f72620d
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r6 = r0.f72617a
            io.odeeo.internal.i2.c r6 = (io.odeeo.internal.i2.c) r6
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L2d
            goto L54
        L2d:
            r7 = move-exception
            goto L5e
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            kotlin.ResultKt.throwOnFailure(r7)
            io.odeeo.internal.x1.k r7 = r5.f72613b     // Catch: java.lang.Exception -> L5c
            java.lang.String r2 = r6.getUrl()     // Catch: java.lang.Exception -> L5c
            io.odeeo.internal.c2.c r4 = r6.getParameters()     // Catch: java.lang.Exception -> L5c
            int r6 = r6.getEventRetryCount()     // Catch: java.lang.Exception -> L5c
            r0.f72617a = r5     // Catch: java.lang.Exception -> L5c
            r0.f72620d = r3     // Catch: java.lang.Exception -> L5c
            java.lang.Object r7 = r7.trackInternalEvent(r2, r4, r6, r0)     // Catch: java.lang.Exception -> L5c
            if (r7 != r1) goto L53
            return r1
        L53:
            r6 = r5
        L54:
            io.odeeo.internal.q2.r r7 = (io.odeeo.internal.q2.r) r7     // Catch: java.lang.Exception -> L2d
            io.odeeo.internal.c.b r0 = new io.odeeo.internal.c.b     // Catch: java.lang.Exception -> L2d
            r0.<init>(r7)     // Catch: java.lang.Exception -> L2d
            goto L63
        L5c:
            r7 = move-exception
            r6 = r5
        L5e:
            io.odeeo.internal.c.a r0 = new io.odeeo.internal.c.a
            r0.<init>(r7)
        L63:
            io.odeeo.internal.c.c r7 = io.odeeo.internal.k2.u.transformNetworkErrors(r0)
            java.lang.String r0 = "TrackInternalEvent"
            io.odeeo.internal.c.c r6 = r6.a(r0, r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.i2.c.a(io.odeeo.internal.i2.c$a, jc.c):java.lang.Object");
    }

    @Override // io.odeeo.internal.d2.a
    public /* bridge */ /* synthetic */ Object execute(Object obj, jc.c cVar) {
        return a((a) obj, (jc.c<? super io.odeeo.internal.c.c<? extends ResponseBody, ? extends io.odeeo.internal.v1.a>>) cVar);
    }
}
