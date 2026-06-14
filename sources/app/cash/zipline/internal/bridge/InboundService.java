package app.cash.zipline.internal.bridge;

import app.cash.zipline.ZiplineService;
import app.cash.zipline.internal.bridge.CancelCallback;
import app.cash.zipline.internal.bridge.Endpoint;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class InboundService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f4731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ZiplineService f4732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Endpoint f4733c;

    public static final class a implements CancelCallback, h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f4734a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Deferred f4735b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ k f4736c;

        a(Deferred deferred, k kVar) {
            this.f4735b = deferred;
            this.f4736c = kVar;
        }

        @Override // app.cash.zipline.internal.bridge.CancelCallback
        public void cancel() {
            this.f4735b.cancel(ThrowablesKt.getTheOnlyCancellationException());
        }

        @Override // app.cash.zipline.internal.bridge.CancelCallback, app.cash.zipline.ZiplineService, java.lang.AutoCloseable
        public void close() {
            CancelCallback.DefaultImpls.close(this);
        }

        @Override // app.cash.zipline.internal.bridge.h
        public String getPassByReferenceName() {
            return this.f4734a;
        }

        @Override // app.cash.zipline.internal.bridge.h
        public void setPassByReferenceName(String str) {
            this.f4734a = str;
        }

        public String toString() {
            return "CancelCallback/" + this.f4736c;
        }
    }

    public InboundService(@NotNull v type, @NotNull ZiplineService service, @NotNull Endpoint endpoint) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        this.f4731a = type;
        this.f4732b = service;
        this.f4733c = endpoint;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m c(a aVar, final InboundService inboundService, Deferred deferred, SuspendCallback suspendCallback, final g.a aVar2, final Object obj, Throwable th) {
        final Object objM8239unboximpl;
        String passByReferenceName = aVar.getPassByReferenceName();
        if (passByReferenceName != null) {
            inboundService.f4733c.remove(passByReferenceName);
        }
        Throwable completionExceptionOrNull = deferred.getCompletionExceptionOrNull();
        if (completionExceptionOrNull != null) {
            Result.a aVar3 = Result.f77513a;
            objM8239unboximpl = Result.m8231constructorimpl(ResultKt.createFailure(completionExceptionOrNull));
        } else {
            objM8239unboximpl = ((Result) deferred.getCompleted()).m8239unboximpl();
        }
        if (!CoroutineScopeKt.isActive(inboundService.f4733c.getScope$zipline_release())) {
            return kotlin.m.f77947a;
        }
        inboundService.f4733c.getCallCodec$zipline_release().setNextOutboundCallCallback(new oc.l() { // from class: app.cash.zipline.internal.bridge.j
            @Override // oc.l
            public final Object invoke(Object obj2) {
                return InboundService.d(this.f4829a, aVar2, objM8239unboximpl, obj, (g.a) obj2);
            }
        });
        if (Result.m8236isFailureimpl(objM8239unboximpl)) {
            Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(objM8239unboximpl);
            Intrinsics.checkNotNull(thM8234exceptionOrNullimpl);
            suspendCallback.failure(thM8234exceptionOrNullimpl);
        } else {
            if (Result.m8236isFailureimpl(objM8239unboximpl)) {
                objM8239unboximpl = null;
            }
            suspendCallback.success(objM8239unboximpl);
        }
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m d(InboundService inboundService, g.a aVar, Object obj, Object obj2, g.a callbackCall) {
        Intrinsics.checkNotNullParameter(callbackCall, "callbackCall");
        inboundService.f4733c.getEventListener$zipline_release().callEnd(aVar, new g.b(obj, callbackCall.getEncodedCall(), callbackCall.getServiceNames()), obj2);
        return kotlin.m.f77947a;
    }

    @NotNull
    public final String call(@NotNull k internalCall, @NotNull g.a externalCall) {
        Object objM8231constructorimpl;
        Intrinsics.checkNotNullParameter(internalCall, "internalCall");
        Intrinsics.checkNotNullParameter(externalCall, "externalCall");
        g.e function = internalCall.getFunction();
        Intrinsics.checkNotNull(function, "null cannot be cast to non-null type app.cash.zipline.internal.bridge.ReturningZiplineFunction<app.cash.zipline.ZiplineService>");
        a0 a0Var = (a0) function;
        if (a0Var.isClose()) {
            this.f4733c.remove(internalCall.getServiceName());
        }
        Object objCallStart = !(externalCall.getService() instanceof SuspendCallback) ? this.f4733c.getEventListener$zipline_release().callStart(externalCall) : kotlin.m.f77947a;
        try {
            Result.a aVar = Result.f77513a;
            objM8231constructorimpl = Result.m8231constructorimpl(a0Var.call(this.f4732b, internalCall.getArgs()));
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
        g.b bVarEncodeResult$zipline_release = this.f4733c.getCallCodec$zipline_release().encodeResult$zipline_release(a0Var, objM8231constructorimpl);
        if (!(externalCall.getService() instanceof SuspendCallback)) {
            this.f4733c.getEventListener$zipline_release().callEnd(externalCall, bVarEncodeResult$zipline_release, objCallStart);
        }
        return bVarEncodeResult$zipline_release.getEncodedResult();
    }

    @NotNull
    public final String callSuspending(@NotNull k internalCall, @NotNull final g.a externalCall, @NotNull final SuspendCallback suspendCallback) {
        Object objM8239unboximpl;
        Intrinsics.checkNotNullParameter(internalCall, "internalCall");
        Intrinsics.checkNotNullParameter(externalCall, "externalCall");
        Intrinsics.checkNotNullParameter(suspendCallback, "suspendCallback");
        g.e function = internalCall.getFunction();
        Intrinsics.checkNotNull(function, "null cannot be cast to non-null type app.cash.zipline.internal.bridge.SuspendingZiplineFunction<app.cash.zipline.ZiplineService>");
        d0 d0Var = (d0) function;
        final Object objCallStart = this.f4733c.getEventListener$zipline_release().callStart(externalCall);
        final Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(this.f4733c.getScope$zipline_release(), null, CoroutineStart.f78398e, new InboundService$callSuspending$deferred$1(internalCall, d0Var, this, null), 1, null);
        if (deferredAsync$default.isActive()) {
            final a aVar = new a(deferredAsync$default, internalCall);
            deferredAsync$default.invokeOnCompletion(new oc.l() { // from class: app.cash.zipline.internal.bridge.i
                @Override // oc.l
                public final Object invoke(Object obj) {
                    return InboundService.c(aVar, this, deferredAsync$default, suspendCallback, externalCall, objCallStart, (Throwable) obj);
                }
            });
            return this.f4733c.getCallCodec$zipline_release().encodeResultOrCallback$zipline_release(d0Var, new x(null, aVar, 1, null)).getJson();
        }
        Throwable completionExceptionOrNull = deferredAsync$default.getCompletionExceptionOrNull();
        if (completionExceptionOrNull != null) {
            Result.a aVar2 = Result.f77513a;
            objM8239unboximpl = Result.m8231constructorimpl(ResultKt.createFailure(completionExceptionOrNull));
        } else {
            objM8239unboximpl = ((Result) deferredAsync$default.getCompleted()).m8239unboximpl();
        }
        d dVarEncodeResultOrCallback$zipline_release = this.f4733c.getCallCodec$zipline_release().encodeResultOrCallback$zipline_release(d0Var, new x(Result.m8230boximpl(objM8239unboximpl), null, 2, null));
        Endpoint.a eventListener$zipline_release = this.f4733c.getEventListener$zipline_release();
        g.b callResult = dVarEncodeResultOrCallback$zipline_release.getCallResult();
        Intrinsics.checkNotNull(callResult);
        eventListener$zipline_release.callEnd(externalCall, callResult, objCallStart);
        return dVarEncodeResultOrCallback$zipline_release.getJson();
    }

    @NotNull
    public final ZiplineService getService$zipline_release() {
        return this.f4732b;
    }

    @NotNull
    public final v getType$zipline_release() {
        return this.f4731a;
    }

    @NotNull
    public String toString() {
        return this.f4732b.toString();
    }
}
