package io.odeeo.internal.x1;

import io.odeeo.sdk.OdeeoSDK;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f76322a;

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.network.RetryManager", f = "RetryManager.kt", i = {0}, l = {53}, m = "retryFetch$odeeoSdk_release", n = {"this"}, s = {"L$0"})
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f76323a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f76324b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f76326d;

        public a(jc.c<? super a> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f76324b = obj;
            this.f76326d |= Integer.MIN_VALUE;
            return n.this.retryFetch$odeeoSdk_release(null, null, this);
        }
    }

    public final int getMaxRetries$odeeoSdk_release() {
        io.odeeo.internal.i1.b bVar;
        OdeeoSDK odeeoSDK = OdeeoSDK.INSTANCE;
        if (odeeoSDK.getOdeeoSDKCore$odeeoSdk_release().isParamsInitialized$odeeoSdk_release()) {
            bVar = odeeoSDK.getOdeeoSDKCore$odeeoSdk_release().getPoParameters$odeeoSdk_release().getConfigManager().getGlobalConfig();
        } else {
            bVar = new io.odeeo.internal.i1.b(0, 0, 0, 0, 0, 0, null, null, 0, 0, null, null, null, null, null, null, 0, 0, 262143, null);
        }
        return bVar.getSdkRequestRetriesTTL();
    }

    public final int getNextRetryDelay$odeeoSdk_release() {
        int retryDelay$odeeoSdk_release = getRetryDelay$odeeoSdk_release();
        this.f76322a++;
        return retryDelay$odeeoSdk_release;
    }

    public final int getRetryAmount$odeeoSdk_release() {
        return this.f76322a;
    }

    public final int getRetryDelay$odeeoSdk_release() {
        int i10 = this.f76322a;
        if (i10 == 0) {
            return 5;
        }
        if (i10 != 1) {
            return i10 != 2 ? 60 : 30;
        }
        return 10;
    }

    public final void resetRetryAmount$odeeoSdk_release() {
        this.f76322a = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object retryFetch$odeeoSdk_release(@org.jetbrains.annotations.Nullable io.odeeo.internal.c.a<? extends java.lang.Throwable> r7, @org.jetbrains.annotations.NotNull java.lang.String r8, @org.jetbrains.annotations.NotNull jc.c<? super java.lang.Boolean> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof io.odeeo.internal.x1.n.a
            if (r0 == 0) goto L13
            r0 = r9
            io.odeeo.internal.x1.n$a r0 = (io.odeeo.internal.x1.n.a) r0
            int r1 = r0.f76326d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f76326d = r1
            goto L18
        L13:
            io.odeeo.internal.x1.n$a r0 = new io.odeeo.internal.x1.n$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f76324b
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f76326d
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r7 = r0.f76323a
            io.odeeo.internal.x1.n r7 = (io.odeeo.internal.x1.n) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto La0
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            kotlin.ResultKt.throwOnFailure(r9)
            int r9 = r6.getRetryAmount$odeeoSdk_release()
            int r2 = r6.getMaxRetries$odeeoSdk_release()
            if (r9 < r2) goto L6e
            java.lang.String r9 = "Error while fetching "
            if (r7 == 0) goto L5f
            java.lang.Object r0 = r7.getError()
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            r0.printStackTrace()
            io.odeeo.internal.w1.b r0 = io.odeeo.internal.w1.b.f76269a
            java.lang.Object r7 = r7.getError()
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            java.lang.String r8 = kotlin.jvm.internal.Intrinsics.stringPlus(r9, r8)
            r0.d(r7, r8)
            goto L68
        L5f:
            io.odeeo.internal.w1.b r7 = io.odeeo.internal.w1.b.f76269a
            java.lang.String r8 = kotlin.jvm.internal.Intrinsics.stringPlus(r9, r8)
            r7.d(r8)
        L68:
            r7 = 0
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)
            return r7
        L6e:
            int r7 = r6.getRetryDelay$odeeoSdk_release()
            io.odeeo.internal.w1.b r9 = io.odeeo.internal.w1.b.f76269a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "Retrying to fetch request "
            r2.append(r4)
            r2.append(r8)
            java.lang.String r8 = ": "
            r2.append(r8)
            r2.append(r7)
            java.lang.String r8 = r2.toString()
            r9.d(r8)
            long r7 = (long) r7
            r4 = 1000(0x3e8, double:4.94E-321)
            long r7 = r7 * r4
            r0.f76323a = r6
            r0.f76326d = r3
            java.lang.Object r7 = kotlinx.coroutines.DelayKt.delay(r7, r0)
            if (r7 != r1) goto L9f
            return r1
        L9f:
            r7 = r6
        La0:
            int r8 = r7.getRetryAmount$odeeoSdk_release()
            int r8 = r8 + r3
            r7.setRetryAmount$odeeoSdk_release(r8)
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.x1.n.retryFetch$odeeoSdk_release(io.odeeo.internal.c.a, java.lang.String, jc.c):java.lang.Object");
    }

    public final void setRetryAmount$odeeoSdk_release(int i10) {
        this.f76322a = i10;
    }
}
