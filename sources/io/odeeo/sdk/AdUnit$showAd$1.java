package io.odeeo.sdk;

import kotlin.coroutines.jvm.internal.SuspendLambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.AdUnit$showAd$1", f = "AdUnit.kt", i = {0, 1, 2, 3}, l = {1514, 551, 552, 554}, m = "invokeSuspend", n = {"$this$withLockSafe_u24default$iv", "$this$withLockSafe_u24default$iv", "$this$withLockSafe_u24default$iv", "$this$withLockSafe_u24default$iv"}, s = {"L$0", "L$0", "L$0", "L$0"})
public final class AdUnit$showAd$1 extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f76565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f76566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f76567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdUnit f76568d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdUnit$showAd$1(AdUnit adUnit, jc.c<? super AdUnit$showAd$1> cVar) {
        super(2, cVar);
        this.f76568d = adUnit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
        return new AdUnit$showAd$1(this.f76568d, cVar);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|2|108|(1:(4:(1:(1:(8:8|115|9|85|104|86|90|91)(2:13|14))(5:15|103|16|72|(5:74|113|75|79|80)(2:81|(1:83)(6:84|85|104|86|90|91))))(5:20|102|21|59|(5:61|111|62|66|67)(2:68|(1:70)(3:71|72|(0)(0))))|106|95|99)(3:25|26|27))(3:30|31|(5:33|(1:35)(1:36)|37|38|39)(2:40|(3:42|43|44)(2:45|(2:52|(1:54))(3:49|50|51))))|109|55|(1:57)(3:58|59|(0)(0))|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x017a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x017b, code lost:
    
        r3 = r9;
        r9 = r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ff A[Catch: all -> 0x0046, TRY_LEAVE, TryCatch #0 {all -> 0x0046, blocks: (B:21:0x0041, B:59:0x00f7, B:61:0x00ff, B:68:0x011a), top: B:102:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x011a A[Catch: all -> 0x0046, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0046, blocks: (B:21:0x0041, B:59:0x00f7, B:61:0x00ff, B:68:0x011a), top: B:102:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0130 A[Catch: all -> 0x0036, TRY_LEAVE, TryCatch #1 {all -> 0x0036, blocks: (B:16:0x0031, B:72:0x0128, B:74:0x0130, B:81:0x014b), top: B:103:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x014b A[Catch: all -> 0x0036, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0036, blocks: (B:16:0x0031, B:72:0x0128, B:74:0x0130, B:81:0x014b), top: B:103:0x0031 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
        /*
            Method dump skipped, instruction units count: 409
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.sdk.AdUnit$showAd$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // oc.p
    @Nullable
    public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
        return ((AdUnit$showAd$1) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
    }
}
