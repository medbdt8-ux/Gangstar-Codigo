package io.odeeo.internal.h2;

import android.media.AudioManager;
import io.odeeo.internal.x1.h;
import io.odeeo.internal.x1.j;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class a extends j<io.odeeo.internal.i1.b, C0973a> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final h f72441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final AudioManager f72442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.k1.b f72443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f72444e;

    /* JADX INFO: renamed from: io.odeeo.internal.h2.a$a, reason: collision with other inner class name */
    public static final class C0973a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f72445a;

        public C0973a(int i10) {
            this.f72445a = i10;
        }

        public static /* synthetic */ C0973a copy$default(C0973a c0973a, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = c0973a.f72445a;
            }
            return c0973a.copy(i10);
        }

        public final int component1() {
            return this.f72445a;
        }

        @NotNull
        public final C0973a copy(int i10) {
            return new C0973a(i10);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0973a) && this.f72445a == ((C0973a) obj).f72445a;
        }

        public final int getRetryAmount() {
            return this.f72445a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f72445a);
        }

        @NotNull
        public String toString() {
            return "Params(retryAmount=" + this.f72445a + ')';
        }
    }

    @c(c = "io.odeeo.sdk.usecase.init.FetchGlobalConfigUseCase", f = "FetchGlobalConfigUseCase.kt", i = {0}, l = {26}, m = "execute", n = {"this"}, s = {"L$0"})
    public static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f72446a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f72447b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f72449d;

        public b(jc.c<? super b> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f72447b = obj;
            this.f72449d |= Integer.MIN_VALUE;
            return a.this.a((C0973a) null, this);
        }
    }

    public a(@NotNull h networkManager, @NotNull AudioManager audioManager, @NotNull io.odeeo.internal.k1.b appKeyHolder, @NotNull String bundleId) {
        Intrinsics.checkNotNullParameter(networkManager, "networkManager");
        Intrinsics.checkNotNullParameter(audioManager, "audioManager");
        Intrinsics.checkNotNullParameter(appKeyHolder, "appKeyHolder");
        Intrinsics.checkNotNullParameter(bundleId, "bundleId");
        this.f72441b = networkManager;
        this.f72442c = audioManager;
        this.f72443d = appKeyHolder;
        this.f72444e = bundleId;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull io.odeeo.internal.h2.a.C0973a r18, @org.jetbrains.annotations.NotNull jc.c<? super io.odeeo.internal.c.c<io.odeeo.internal.i1.b, ? extends io.odeeo.internal.v1.a>> r19) {
        /*
            r17 = this;
            r1 = r17
            r0 = r19
            boolean r2 = r0 instanceof io.odeeo.internal.h2.a.b
            if (r2 == 0) goto L18
            r2 = r0
            io.odeeo.internal.h2.a$b r2 = (io.odeeo.internal.h2.a.b) r2
            int r3 = r2.f72449d
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.f72449d = r3
        L16:
            r14 = r2
            goto L1e
        L18:
            io.odeeo.internal.h2.a$b r2 = new io.odeeo.internal.h2.a$b
            r2.<init>(r0)
            goto L16
        L1e:
            java.lang.Object r0 = r14.f72447b
            java.lang.Object r2 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r3 = r14.f72449d
            r4 = 1
            if (r3 == 0) goto L3d
            if (r3 != r4) goto L35
            java.lang.Object r2 = r14.f72446a
            io.odeeo.internal.h2.a r2 = (io.odeeo.internal.h2.a) r2
            kotlin.ResultKt.throwOnFailure(r0)     // Catch: java.lang.Exception -> L33
            goto L76
        L33:
            r0 = move-exception
            goto L80
        L35:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L3d:
            kotlin.ResultKt.throwOnFailure(r0)
            io.odeeo.internal.x1.h r0 = r1.f72441b     // Catch: java.lang.Exception -> L7e
            io.odeeo.internal.x1.k r3 = r0.getOdeeoSDKApi()     // Catch: java.lang.Exception -> L7e
            io.odeeo.internal.k1.b r0 = r1.f72443d     // Catch: java.lang.Exception -> L7e
            java.lang.String r0 = r0.getAppKey()     // Catch: java.lang.Exception -> L7e
            java.lang.String r5 = r1.f72444e     // Catch: java.lang.Exception -> L7e
            io.odeeo.internal.h1.e r6 = io.odeeo.internal.h1.e.f72412a     // Catch: java.lang.Exception -> L7e
            java.util.Map r7 = r6.getAttributeMap()     // Catch: java.lang.Exception -> L7e
            android.media.AudioManager r6 = r1.f72442c     // Catch: java.lang.Exception -> L7e
            r8 = 0
            r9 = 0
            java.lang.String r12 = io.odeeo.internal.k2.b.getDeviceVolumeStr$default(r6, r8, r4, r9)     // Catch: java.lang.Exception -> L7e
            int r13 = r18.getRetryAmount()     // Catch: java.lang.Exception -> L7e
            r14.f72446a = r1     // Catch: java.lang.Exception -> L7e
            r14.f72449d = r4     // Catch: java.lang.Exception -> L7e
            r6 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r15 = 244(0xf4, float:3.42E-43)
            r16 = 0
            r4 = r0
            java.lang.Object r0 = io.odeeo.internal.x1.k.a.getGlobalConfig$default(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)     // Catch: java.lang.Exception -> L7e
            if (r0 != r2) goto L75
            return r2
        L75:
            r2 = r1
        L76:
            io.odeeo.internal.q2.r r0 = (io.odeeo.internal.q2.r) r0     // Catch: java.lang.Exception -> L33
            io.odeeo.internal.c.b r3 = new io.odeeo.internal.c.b     // Catch: java.lang.Exception -> L33
            r3.<init>(r0)     // Catch: java.lang.Exception -> L33
            goto L85
        L7e:
            r0 = move-exception
            r2 = r1
        L80:
            io.odeeo.internal.c.a r3 = new io.odeeo.internal.c.a
            r3.<init>(r0)
        L85:
            io.odeeo.internal.c.c r0 = io.odeeo.internal.k2.u.transformNetworkErrors(r3)
            java.lang.String r3 = "GlobalConfig"
            io.odeeo.internal.c.c r0 = r2.a(r3, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.h2.a.a(io.odeeo.internal.h2.a$a, jc.c):java.lang.Object");
    }

    @Override // io.odeeo.internal.d2.a
    public /* bridge */ /* synthetic */ Object execute(Object obj, jc.c cVar) {
        return a((C0973a) obj, (jc.c<? super io.odeeo.internal.c.c<io.odeeo.internal.i1.b, ? extends io.odeeo.internal.v1.a>>) cVar);
    }
}
