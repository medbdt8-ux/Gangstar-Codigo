package com.audiomob.sdk.interfaces.utility;

import com.audiomob.sdk.data.enums.RequestResult;
import com.audiomob.sdk.data.network.Resource;
import java.net.SocketTimeoutException;
import jc.c;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.m;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.s;
import oc.l;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes3.dex */
public interface ISafeCall {

    public static final class DefaultImpls {
        @Nullable
        public static <T> Object safeApiCall(@NotNull ISafeCall iSafeCall, @NotNull l lVar, @NotNull c<? super Resource<? extends T>> cVar) {
            return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(lVar, null), cVar);
        }
    }

    /* JADX INFO: renamed from: com.audiomob.sdk.interfaces.utility.ISafeCall$safeApiCall$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "com.audiomob.sdk.interfaces.utility.ISafeCall$safeApiCall$2", f = "ISafeCall.kt", i = {}, l = {17}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements p {
        final /* synthetic */ l $apiCall;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(l lVar, c<? super AnonymousClass2> cVar) {
            super(2, cVar);
            this.$apiCall = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final c<m> create(@Nullable Object obj, @NotNull c<?> cVar) {
            return new AnonymousClass2(this.$apiCall, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    l lVar = this.$apiCall;
                    this.label = 1;
                    obj = lVar.invoke(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return new Resource.Success(obj);
            } catch (Throwable th) {
                return th instanceof HttpException ? new Resource.Failed(0, th, th.getMessage()) : th instanceof SocketTimeoutException ? new Resource.Failed(RequestResult.Timeout.ordinal(), th, th.getMessage()) : new Resource.Failed(RequestResult.Failed.ordinal(), th, th.getMessage());
            }
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull s sVar, @Nullable c<? super Resource<? extends T>> cVar) {
            return ((AnonymousClass2) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }
    }

    @Nullable
    <T> Object safeApiCall(@NotNull l lVar, @NotNull c<? super Resource<? extends T>> cVar);
}
