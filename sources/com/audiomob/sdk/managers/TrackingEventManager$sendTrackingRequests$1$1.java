package com.audiomob.sdk.managers;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.audiomob.sdk.managers.TrackingEventManager$sendTrackingRequests$1$1", f = "TrackingEventManager.kt", i = {}, l = {189}, m = "invokeSuspend", n = {}, s = {})
final class TrackingEventManager$sendTrackingRequests$1$1 extends SuspendLambda implements p {
    final /* synthetic */ String $baseUrl;
    final /* synthetic */ String $pathUrl;
    int label;
    final /* synthetic */ TrackingEventManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TrackingEventManager$sendTrackingRequests$1$1(TrackingEventManager trackingEventManager, String str, String str2, jc.c<? super TrackingEventManager$sendTrackingRequests$1$1> cVar) {
        super(2, cVar);
        this.this$0 = trackingEventManager;
        this.$baseUrl = str;
        this.$pathUrl = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
        return new TrackingEventManager$sendTrackingRequests$1$1(this.this$0, this.$baseUrl, this.$pathUrl, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            TrackingEventManager trackingEventManager = this.this$0;
            String str = this.$baseUrl;
            String str2 = this.$pathUrl;
            this.label = 1;
            if (trackingEventManager.doFireTrackingEvent(str, str2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return kotlin.m.f77947a;
    }

    @Override // oc.p
    @Nullable
    public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
        return ((TrackingEventManager$sendTrackingRequests$1$1) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
    }
}
