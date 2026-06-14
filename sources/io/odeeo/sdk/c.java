package io.odeeo.sdk;

import io.odeeo.sdk.AdUnit;
import java.util.Calendar;
import java.util.Date;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class c {

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.AdUnitValidationsKt", f = "AdUnitValidations.kt", i = {0}, l = {31}, m = "isAdShowAllowedOrNotifyFailure", n = {"$this$isAdShowAllowedOrNotifyFailure"}, s = {"L$0"})
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f76693a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f76694b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f76695c;

        public a(jc.c<? super a> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f76694b = obj;
            this.f76695c |= Integer.MIN_VALUE;
            return c.isAdShowAllowedOrNotifyFailure(null, this);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.AdUnitValidationsKt$isAdShowAllowedOrNotifyFailure$isShowNotAllowed$1", f = "AdUnitValidations.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f76696a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ AdUnit f76697b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AdUnit adUnit, jc.c<? super b> cVar) {
            super(2, cVar);
            this.f76697b = adUnit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return new b(this.f76697b, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f76696a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(AdPlaybackStateManager.INSTANCE.isShowAllowedFor(this.f76697b.getAdRequestType$odeeoSdk_release()));
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super Boolean> cVar) {
            return ((b) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    public static final boolean checkDateExpire(@NotNull AdUnit adUnit, @Nullable Date date, @NotNull Date secondDate, long j10) {
        Intrinsics.checkNotNullParameter(adUnit, "<this>");
        Intrinsics.checkNotNullParameter(secondDate, "secondDate");
        Long lValueOf = date == null ? null : Long.valueOf(date.getTime());
        return lValueOf != null && secondDate.getTime() - lValueOf.longValue() >= j10;
    }

    public static /* synthetic */ boolean checkDateExpire$default(AdUnit adUnit, Date date, Date date2, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            date2 = Calendar.getInstance().getTime();
            Intrinsics.checkNotNullExpressionValue(date2, "getInstance().time");
        }
        if ((i10 & 4) != 0) {
            j10 = adUnit.getOdeeoSDKParameters$odeeoSdk_release().getConfigManager().getGlobalConfig().getCachedIntervalMs();
        }
        return checkDateExpire(adUnit, date, date2, j10);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object isAdShowAllowedOrNotifyFailure(@org.jetbrains.annotations.NotNull io.odeeo.sdk.AdUnit r6, @org.jetbrains.annotations.NotNull jc.c<? super java.lang.Boolean> r7) {
        /*
            boolean r0 = r7 instanceof io.odeeo.sdk.c.a
            if (r0 == 0) goto L13
            r0 = r7
            io.odeeo.sdk.c$a r0 = (io.odeeo.sdk.c.a) r0
            int r1 = r0.f76695c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f76695c = r1
            goto L18
        L13:
            io.odeeo.sdk.c$a r0 = new io.odeeo.sdk.c$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f76694b
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f76695c
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 != r4) goto L2e
            java.lang.Object r6 = r0.f76693a
            io.odeeo.sdk.AdUnit r6 = (io.odeeo.sdk.AdUnit) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L64
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            kotlin.ResultKt.throwOnFailure(r7)
            io.odeeo.sdk.AdPlaybackStateManager r7 = io.odeeo.sdk.AdPlaybackStateManager.INSTANCE
            boolean r7 = r7.isAnyRewardedAdSuspended()
            if (r7 == 0) goto L4d
            io.odeeo.sdk.AdUnit$ErrorShowReason r7 = io.odeeo.sdk.AdUnit.ErrorShowReason.AnotherAdSuspended
            java.lang.String r0 = "Ad unit is currently active and suspended"
            r6.logAndNotifyFailure$odeeoSdk_release(r0, r7)
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r6
        L4d:
            io.odeeo.sdk.OdeeoSDK r7 = io.odeeo.sdk.OdeeoSDK.INSTANCE
            kotlinx.coroutines.r0 r7 = r7.getODEEO_MAIN_THREAD_DISPATCHER$odeeoSdk_release()
            io.odeeo.sdk.c$b r2 = new io.odeeo.sdk.c$b
            r5 = 0
            r2.<init>(r6, r5)
            r0.f76693a = r6
            r0.f76695c = r4
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r7, r2, r0)
            if (r7 != r1) goto L64
            return r1
        L64:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 != 0) goto L78
            io.odeeo.sdk.AdUnit$ErrorShowReason r7 = io.odeeo.sdk.AdUnit.ErrorShowReason.AnotherAdPlaying
            java.lang.String r0 = "Unable to simultaneously play two different ad units"
            r6.logAndNotifyFailure$odeeoSdk_release(r0, r7)
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r6
        L78:
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.sdk.c.isAdShowAllowedOrNotifyFailure(io.odeeo.sdk.AdUnit, jc.c):java.lang.Object");
    }

    public static final boolean isInternetAvailableOrNotifyFailure(@NotNull AdUnit adUnit) {
        Intrinsics.checkNotNullParameter(adUnit, "<this>");
        if (adUnit.checkInternetConnection$odeeoSdk_release()) {
            return true;
        }
        adUnit.logAndNotifyFailure$odeeoSdk_release("Internet connection missing", AdUnit.ErrorShowReason.NoInternetConnection);
        return false;
    }

    public static final boolean isSdkInitializedOrNotifyFailure() {
        if (OdeeoSDK.isInitialized()) {
            return true;
        }
        io.odeeo.internal.w1.b.f76269a.w("OdeeoSDK is not initialized. Waiting for initialization before making a request");
        return false;
    }
}
