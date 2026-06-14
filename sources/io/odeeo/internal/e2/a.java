package io.odeeo.internal.e2;

import android.media.AudioManager;
import io.odeeo.internal.x1.h;
import io.odeeo.internal.x1.j;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class a extends j<io.odeeo.internal.i1.a, C0955a> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final h f71627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final AudioManager f71628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.j2.a f71629d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.k1.b f71630e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f71631f;

    /* JADX INFO: renamed from: io.odeeo.internal.e2.a$a, reason: collision with other inner class name */
    public static final class C0955a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f71632a;

        public C0955a(int i10) {
            this.f71632a = i10;
        }

        public static /* synthetic */ C0955a copy$default(C0955a c0955a, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = c0955a.f71632a;
            }
            return c0955a.copy(i10);
        }

        public final int component1() {
            return this.f71632a;
        }

        @NotNull
        public final C0955a copy(int i10) {
            return new C0955a(i10);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0955a) && this.f71632a == ((C0955a) obj).f71632a;
        }

        public final int getRetryAmount() {
            return this.f71632a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f71632a);
        }

        @NotNull
        public String toString() {
            return "Params(retryAmount=" + this.f71632a + ')';
        }
    }

    @c(c = "io.odeeo.sdk.usecase.appconfig.FetchAppConfigUseCase", f = "FetchAppConfigUseCase.kt", i = {0}, l = {28}, m = "execute", n = {"this"}, s = {"L$0"})
    public static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f71633a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f71634b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f71636d;

        public b(jc.c<? super b> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f71634b = obj;
            this.f71636d |= Integer.MIN_VALUE;
            return a.this.a((C0955a) null, this);
        }
    }

    public a(@NotNull h networkManager, @NotNull AudioManager audioManager, @NotNull io.odeeo.internal.j2.a perfonalInfo, @NotNull io.odeeo.internal.k1.b appKeyHolder, @NotNull String bundleId) {
        Intrinsics.checkNotNullParameter(networkManager, "networkManager");
        Intrinsics.checkNotNullParameter(audioManager, "audioManager");
        Intrinsics.checkNotNullParameter(perfonalInfo, "perfonalInfo");
        Intrinsics.checkNotNullParameter(appKeyHolder, "appKeyHolder");
        Intrinsics.checkNotNullParameter(bundleId, "bundleId");
        this.f71627b = networkManager;
        this.f71628c = audioManager;
        this.f71629d = perfonalInfo;
        this.f71630e = appKeyHolder;
        this.f71631f = bundleId;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull io.odeeo.internal.e2.a.C0955a r17, @org.jetbrains.annotations.NotNull jc.c<? super io.odeeo.internal.c.c<io.odeeo.internal.i1.a, ? extends io.odeeo.internal.v1.a>> r18) {
        /*
            r16 = this;
            r1 = r16
            r0 = r18
            boolean r2 = r0 instanceof io.odeeo.internal.e2.a.b
            if (r2 == 0) goto L18
            r2 = r0
            io.odeeo.internal.e2.a$b r2 = (io.odeeo.internal.e2.a.b) r2
            int r3 = r2.f71636d
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.f71636d = r3
        L16:
            r13 = r2
            goto L1e
        L18:
            io.odeeo.internal.e2.a$b r2 = new io.odeeo.internal.e2.a$b
            r2.<init>(r0)
            goto L16
        L1e:
            java.lang.Object r0 = r13.f71634b
            java.lang.Object r2 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r3 = r13.f71636d
            r4 = 1
            if (r3 == 0) goto L3d
            if (r3 != r4) goto L35
            java.lang.Object r2 = r13.f71633a
            io.odeeo.internal.e2.a r2 = (io.odeeo.internal.e2.a) r2
            kotlin.ResultKt.throwOnFailure(r0)     // Catch: java.lang.Exception -> L33
            goto L79
        L33:
            r0 = move-exception
            goto L83
        L35:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L3d:
            kotlin.ResultKt.throwOnFailure(r0)
            io.odeeo.internal.x1.h r0 = r1.f71627b     // Catch: java.lang.Exception -> L81
            io.odeeo.internal.x1.k r3 = r0.getOdeeoSDKApi()     // Catch: java.lang.Exception -> L81
            io.odeeo.internal.k1.b r0 = r1.f71630e     // Catch: java.lang.Exception -> L81
            java.lang.String r0 = r0.getAppKey()     // Catch: java.lang.Exception -> L81
            java.lang.String r5 = r1.f71631f     // Catch: java.lang.Exception -> L81
            io.odeeo.internal.h1.e r6 = io.odeeo.internal.h1.e.f72412a     // Catch: java.lang.Exception -> L81
            java.util.Map r7 = r6.getAttributeMap()     // Catch: java.lang.Exception -> L81
            android.media.AudioManager r6 = r1.f71628c     // Catch: java.lang.Exception -> L81
            r8 = 0
            r9 = 0
            java.lang.String r11 = io.odeeo.internal.k2.b.getDeviceVolumeStr$default(r6, r8, r4, r9)     // Catch: java.lang.Exception -> L81
            int r12 = r17.getRetryAmount()     // Catch: java.lang.Exception -> L81
            io.odeeo.internal.j2.a r6 = r1.f71629d     // Catch: java.lang.Exception -> L81
            java.lang.String r8 = r6.getAppVersion$odeeoSdk_release()     // Catch: java.lang.Exception -> L81
            r13.f71633a = r1     // Catch: java.lang.Exception -> L81
            r13.f71636d = r4     // Catch: java.lang.Exception -> L81
            r6 = 0
            r9 = 0
            r10 = 0
            r14 = 100
            r15 = 0
            r4 = r0
            java.lang.Object r0 = io.odeeo.internal.x1.k.a.getAppConfig$default(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)     // Catch: java.lang.Exception -> L81
            if (r0 != r2) goto L78
            return r2
        L78:
            r2 = r1
        L79:
            io.odeeo.internal.q2.r r0 = (io.odeeo.internal.q2.r) r0     // Catch: java.lang.Exception -> L33
            io.odeeo.internal.c.b r3 = new io.odeeo.internal.c.b     // Catch: java.lang.Exception -> L33
            r3.<init>(r0)     // Catch: java.lang.Exception -> L33
            goto L88
        L81:
            r0 = move-exception
            r2 = r1
        L83:
            io.odeeo.internal.c.a r3 = new io.odeeo.internal.c.a
            r3.<init>(r0)
        L88:
            io.odeeo.internal.c.c r0 = io.odeeo.internal.k2.u.transformNetworkErrors(r3)
            java.lang.String r3 = "AppConfig"
            io.odeeo.internal.c.c r0 = r2.a(r3, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.e2.a.a(io.odeeo.internal.e2.a$a, jc.c):java.lang.Object");
    }

    @Override // io.odeeo.internal.d2.a
    public /* bridge */ /* synthetic */ Object execute(Object obj, jc.c cVar) {
        return a((C0955a) obj, (jc.c<? super io.odeeo.internal.c.c<io.odeeo.internal.i1.a, ? extends io.odeeo.internal.v1.a>>) cVar);
    }
}
