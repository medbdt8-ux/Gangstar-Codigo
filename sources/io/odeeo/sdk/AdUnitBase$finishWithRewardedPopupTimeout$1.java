package io.odeeo.sdk;

import io.odeeo.sdk.AdUnit;
import io.odeeo.sdk.AdUnitBase;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.AdUnitBase$finishWithRewardedPopupTimeout$1", f = "AdUnitBase.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class AdUnitBase$finishWithRewardedPopupTimeout$1 extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f76632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AdUnitBase<T> f76633b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdUnitBase$finishWithRewardedPopupTimeout$1(AdUnitBase<T> adUnitBase, jc.c<? super AdUnitBase$finishWithRewardedPopupTimeout$1> cVar) {
        super(2, cVar);
        this.f76633b = adUnitBase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
        return new AdUnitBase$finishWithRewardedPopupTimeout$1(this.f76633b, cVar);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        if (this.f76632a != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.f76633b.h();
        this.f76633b.f76583h.skippedMediaEvent();
        this.f76633b.f76583h.finish();
        n nVar = this.f76633b.f76579d;
        if (nVar != null) {
            nVar.onClose(AdUnit.CloseReason.RewardedPopupTimeout);
        }
        io.odeeo.internal.c2.e eVar = this.f76633b.f76584i;
        io.odeeo.internal.c1.f fVar = this.f76633b.f76576a;
        AdUnitBase.TrackEvent trackEvent = AdUnitBase.TrackEvent.Skip;
        eVar.sendExternalTrackingEvents(fVar.getExternalEventUrl(trackEvent));
        trackEvent.sendInternalEvent(this.f76633b);
        io.odeeo.internal.c2.e eVar2 = this.f76633b.f76584i;
        io.odeeo.internal.c1.f fVar2 = this.f76633b.f76576a;
        AdUnitBase.TrackEvent trackEvent2 = AdUnitBase.TrackEvent.Close;
        eVar2.sendExternalTrackingEvents(fVar2.getExternalEventUrl(trackEvent2));
        trackEvent2.sendInternalEvent(this.f76633b);
        this.f76633b.a();
        this.f76633b.f76577b.restoreVolumeLevelIfNeeded$odeeoSdk_release();
        this.f76633b.getLowVolumePopup$odeeoSdk_release().release();
        return kotlin.m.f77947a;
    }

    @Override // oc.p
    @Nullable
    public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
        return ((AdUnitBase$finishWithRewardedPopupTimeout$1) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
    }
}
