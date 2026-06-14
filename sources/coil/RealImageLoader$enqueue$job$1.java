package coil;

import coil.request.ErrorResult;
import coil.request.ImageRequest;
import coil.request.d;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.m;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@c(c = "coil.RealImageLoader$enqueue$job$1", f = "RealImageLoader.kt", i = {}, l = {Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE}, m = "invokeSuspend", n = {}, s = {})
final class RealImageLoader$enqueue$job$1 extends SuspendLambda implements p {
    final /* synthetic */ ImageRequest $request;
    int label;
    final /* synthetic */ RealImageLoader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RealImageLoader$enqueue$job$1(RealImageLoader realImageLoader, ImageRequest imageRequest, jc.c cVar) {
        super(2, cVar);
        this.this$0 = realImageLoader;
        this.$request = imageRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
        return new RealImageLoader$enqueue$job$1(this.this$0, this.$request, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            RealImageLoader realImageLoader = this.this$0;
            ImageRequest imageRequest = this.$request;
            this.label = 1;
            obj = realImageLoader.a(imageRequest, 0, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        RealImageLoader realImageLoader2 = this.this$0;
        if (((d) obj) instanceof ErrorResult) {
            realImageLoader2.getLogger();
        }
        return obj;
    }

    @Override // oc.p
    @Nullable
    public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super d> cVar) {
        return ((RealImageLoader$enqueue$job$1) create(sVar, cVar)).invokeSuspend(m.f77947a);
    }
}
