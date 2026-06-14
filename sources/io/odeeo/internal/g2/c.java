package io.odeeo.internal.g2;

import io.odeeo.internal.j1.e;
import io.odeeo.internal.x1.h;
import io.odeeo.internal.x1.j;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class c extends j<e, a> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final h f72180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.h1.a f72181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.k1.b f72182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f72183e;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final io.odeeo.internal.j1.c f72184a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f72185b;

        public a(@NotNull io.odeeo.internal.j1.c consentRequest, int i10) {
            Intrinsics.checkNotNullParameter(consentRequest, "consentRequest");
            this.f72184a = consentRequest;
            this.f72185b = i10;
        }

        public static /* synthetic */ a copy$default(a aVar, io.odeeo.internal.j1.c cVar, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                cVar = aVar.f72184a;
            }
            if ((i11 & 2) != 0) {
                i10 = aVar.f72185b;
            }
            return aVar.copy(cVar, i10);
        }

        @NotNull
        public final io.odeeo.internal.j1.c component1() {
            return this.f72184a;
        }

        public final int component2() {
            return this.f72185b;
        }

        @NotNull
        public final a copy(@NotNull io.odeeo.internal.j1.c consentRequest, int i10) {
            Intrinsics.checkNotNullParameter(consentRequest, "consentRequest");
            return new a(consentRequest, i10);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f72184a, aVar.f72184a) && this.f72185b == aVar.f72185b;
        }

        @NotNull
        public final io.odeeo.internal.j1.c getConsentRequest() {
            return this.f72184a;
        }

        public final int getRetryAmount() {
            return this.f72185b;
        }

        public int hashCode() {
            return (this.f72184a.hashCode() * 31) + Integer.hashCode(this.f72185b);
        }

        @NotNull
        public String toString() {
            return "Params(consentRequest=" + this.f72184a + ", retryAmount=" + this.f72185b + ')';
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.usecase.gc.UpdateGeneralConsentUseCase", f = "UpdateGeneralConsentUseCase.kt", i = {0}, l = {25}, m = "execute", n = {"this"}, s = {"L$0"})
    public static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f72186a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f72187b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f72189d;

        public b(jc.c<? super b> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f72187b = obj;
            this.f72189d |= Integer.MIN_VALUE;
            return c.this.a((a) null, this);
        }
    }

    public c(@NotNull h networkManager, @NotNull io.odeeo.internal.h1.a configManager, @NotNull io.odeeo.internal.k1.b appKeyHolder, @NotNull String bundleId) {
        Intrinsics.checkNotNullParameter(networkManager, "networkManager");
        Intrinsics.checkNotNullParameter(configManager, "configManager");
        Intrinsics.checkNotNullParameter(appKeyHolder, "appKeyHolder");
        Intrinsics.checkNotNullParameter(bundleId, "bundleId");
        this.f72180b = networkManager;
        this.f72181c = configManager;
        this.f72182d = appKeyHolder;
        this.f72183e = bundleId;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull io.odeeo.internal.g2.c.a r12, @org.jetbrains.annotations.NotNull jc.c<? super io.odeeo.internal.c.c<io.odeeo.internal.j1.e, ? extends io.odeeo.internal.v1.a>> r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof io.odeeo.internal.g2.c.b
            if (r0 == 0) goto L14
            r0 = r13
            io.odeeo.internal.g2.c$b r0 = (io.odeeo.internal.g2.c.b) r0
            int r1 = r0.f72189d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f72189d = r1
        L12:
            r8 = r0
            goto L1a
        L14:
            io.odeeo.internal.g2.c$b r0 = new io.odeeo.internal.g2.c$b
            r0.<init>(r13)
            goto L12
        L1a:
            java.lang.Object r13 = r8.f72187b
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r1 = r8.f72189d
            r2 = 1
            if (r1 == 0) goto L39
            if (r1 != r2) goto L31
            java.lang.Object r12 = r8.f72186a
            io.odeeo.internal.g2.c r12 = (io.odeeo.internal.g2.c) r12
            kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.Exception -> L2f
            goto L6d
        L2f:
            r13 = move-exception
            goto L77
        L31:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L39:
            kotlin.ResultKt.throwOnFailure(r13)
            io.odeeo.internal.x1.h r13 = r11.f72180b     // Catch: java.lang.Exception -> L75
            io.odeeo.internal.x1.k r1 = r13.getOdeeoSDKApi()     // Catch: java.lang.Exception -> L75
            io.odeeo.internal.h1.a r13 = r11.f72181c     // Catch: java.lang.Exception -> L75
            io.odeeo.internal.i1.b r13 = r13.getGlobalConfig()     // Catch: java.lang.Exception -> L75
            java.lang.String r13 = r13.getGcApi()     // Catch: java.lang.Exception -> L75
            io.odeeo.internal.k1.b r3 = r11.f72182d     // Catch: java.lang.Exception -> L75
            java.lang.String r3 = r3.getAppKey()     // Catch: java.lang.Exception -> L75
            java.lang.String r4 = r11.f72183e     // Catch: java.lang.Exception -> L75
            io.odeeo.internal.j1.c r6 = r12.getConsentRequest()     // Catch: java.lang.Exception -> L75
            int r7 = r12.getRetryAmount()     // Catch: java.lang.Exception -> L75
            r8.f72186a = r11     // Catch: java.lang.Exception -> L75
            r8.f72189d = r2     // Catch: java.lang.Exception -> L75
            r5 = 0
            r9 = 8
            r10 = 0
            r2 = r13
            java.lang.Object r13 = io.odeeo.internal.x1.k.a.updateGeneralConsent$default(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Exception -> L75
            if (r13 != r0) goto L6c
            return r0
        L6c:
            r12 = r11
        L6d:
            io.odeeo.internal.q2.r r13 = (io.odeeo.internal.q2.r) r13     // Catch: java.lang.Exception -> L2f
            io.odeeo.internal.c.b r0 = new io.odeeo.internal.c.b     // Catch: java.lang.Exception -> L2f
            r0.<init>(r13)     // Catch: java.lang.Exception -> L2f
            goto L7c
        L75:
            r13 = move-exception
            r12 = r11
        L77:
            io.odeeo.internal.c.a r0 = new io.odeeo.internal.c.a
            r0.<init>(r13)
        L7c:
            io.odeeo.internal.c.c r13 = io.odeeo.internal.k2.u.transformNetworkErrors(r0)
            java.lang.String r0 = "UpdateGeneralConsent"
            io.odeeo.internal.c.c r12 = r12.a(r0, r13)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.g2.c.a(io.odeeo.internal.g2.c$a, jc.c):java.lang.Object");
    }

    @Override // io.odeeo.internal.d2.a
    public /* bridge */ /* synthetic */ Object execute(Object obj, jc.c cVar) {
        return a((a) obj, (jc.c<? super io.odeeo.internal.c.c<e, ? extends io.odeeo.internal.v1.a>>) cVar);
    }
}
