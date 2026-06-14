package io.odeeo.internal.i2;

import io.odeeo.internal.c2.h;
import io.odeeo.internal.x1.j;
import io.odeeo.internal.x1.k;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class e extends j<ResponseBody, a> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final k f72622b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final String f72623a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final h f72624b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f72625c;

        public a(@Nullable String str, @NotNull h sessionEvent, int i10) {
            Intrinsics.checkNotNullParameter(sessionEvent, "sessionEvent");
            this.f72623a = str;
            this.f72624b = sessionEvent;
            this.f72625c = i10;
        }

        public static /* synthetic */ a copy$default(a aVar, String str, h hVar, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = aVar.f72623a;
            }
            if ((i11 & 2) != 0) {
                hVar = aVar.f72624b;
            }
            if ((i11 & 4) != 0) {
                i10 = aVar.f72625c;
            }
            return aVar.copy(str, hVar, i10);
        }

        @Nullable
        public final String component1() {
            return this.f72623a;
        }

        @NotNull
        public final h component2() {
            return this.f72624b;
        }

        public final int component3() {
            return this.f72625c;
        }

        @NotNull
        public final a copy(@Nullable String str, @NotNull h sessionEvent, int i10) {
            Intrinsics.checkNotNullParameter(sessionEvent, "sessionEvent");
            return new a(str, sessionEvent, i10);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f72623a, aVar.f72623a) && Intrinsics.areEqual(this.f72624b, aVar.f72624b) && this.f72625c == aVar.f72625c;
        }

        public final int getEventRetryCount() {
            return this.f72625c;
        }

        @NotNull
        public final h getSessionEvent() {
            return this.f72624b;
        }

        @Nullable
        public final String getUrl() {
            return this.f72623a;
        }

        public int hashCode() {
            String str = this.f72623a;
            return ((((str == null ? 0 : str.hashCode()) * 31) + this.f72624b.hashCode()) * 31) + Integer.hashCode(this.f72625c);
        }

        @NotNull
        public String toString() {
            return "Params(url=" + ((Object) this.f72623a) + ", sessionEvent=" + this.f72624b + ", eventRetryCount=" + this.f72625c + ')';
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.usecase.tracking.TrackSessionEventUseCase", f = "TrackSessionEventUseCase.kt", i = {0}, l = {19}, m = "execute", n = {"this"}, s = {"L$0"})
    public static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f72626a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f72627b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f72629d;

        public b(jc.c<? super b> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f72627b = obj;
            this.f72629d |= Integer.MIN_VALUE;
            return e.this.a((a) null, this);
        }
    }

    public e(@NotNull k sdkApi) {
        Intrinsics.checkNotNullParameter(sdkApi, "sdkApi");
        this.f72622b = sdkApi;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull io.odeeo.internal.i2.e.a r6, @org.jetbrains.annotations.NotNull jc.c<? super io.odeeo.internal.c.c<? extends okhttp3.ResponseBody, ? extends io.odeeo.internal.v1.a>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof io.odeeo.internal.i2.e.b
            if (r0 == 0) goto L13
            r0 = r7
            io.odeeo.internal.i2.e$b r0 = (io.odeeo.internal.i2.e.b) r0
            int r1 = r0.f72629d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f72629d = r1
            goto L18
        L13:
            io.odeeo.internal.i2.e$b r0 = new io.odeeo.internal.i2.e$b
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f72627b
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f72629d
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r6 = r0.f72626a
            io.odeeo.internal.i2.e r6 = (io.odeeo.internal.i2.e) r6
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
            io.odeeo.internal.x1.k r7 = r5.f72622b     // Catch: java.lang.Exception -> L5c
            java.lang.String r2 = r6.getUrl()     // Catch: java.lang.Exception -> L5c
            io.odeeo.internal.c2.h r4 = r6.getSessionEvent()     // Catch: java.lang.Exception -> L5c
            int r6 = r6.getEventRetryCount()     // Catch: java.lang.Exception -> L5c
            r0.f72626a = r5     // Catch: java.lang.Exception -> L5c
            r0.f72629d = r3     // Catch: java.lang.Exception -> L5c
            java.lang.Object r7 = r7.trackSessionEvent(r2, r4, r6, r0)     // Catch: java.lang.Exception -> L5c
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
            java.lang.String r0 = "TrackSessionEvent"
            io.odeeo.internal.c.c r6 = r6.a(r0, r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.i2.e.a(io.odeeo.internal.i2.e$a, jc.c):java.lang.Object");
    }

    @Override // io.odeeo.internal.d2.a
    public /* bridge */ /* synthetic */ Object execute(Object obj, jc.c cVar) {
        return a((a) obj, (jc.c<? super io.odeeo.internal.c.c<? extends ResponseBody, ? extends io.odeeo.internal.v1.a>>) cVar);
    }
}
