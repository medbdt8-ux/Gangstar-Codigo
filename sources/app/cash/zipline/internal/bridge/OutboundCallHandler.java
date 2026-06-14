package app.cash.zipline.internal.bridge;

import app.cash.zipline.ZiplineService;
import app.cash.zipline.internal.bridge.OutboundCallHandler;
import app.cash.zipline.internal.bridge.SuspendCallback;
import java.util.Arrays;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class OutboundCallHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.k f4739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Endpoint f4741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f0 f4742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g.i f4743e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b f4744f;

    /* JADX INFO: Access modifiers changed from: private */
    final class a implements SuspendCallback, h, g.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public k f4745a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public g.a f4746b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public jc.c f4747c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Object f4748e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f4749f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f4750g;

        public a() {
        }

        private final void a(Object obj) {
            g.a lastInboundCall = OutboundCallHandler.this.f4741c.getCallCodec$zipline_release().getLastInboundCall();
            Intrinsics.checkNotNull(lastInboundCall);
            g.b bVar = new g.b(obj, lastInboundCall.getEncodedCall(), lastInboundCall.getServiceNames());
            this.f4750g = true;
            String passByReferenceName = getPassByReferenceName();
            if (passByReferenceName != null) {
                OutboundCallHandler.this.f4741c.remove(passByReferenceName);
            }
            OutboundCallHandler.this.f4741c.getIncompleteContinuations$zipline_release().remove(getContinuation());
            OutboundCallHandler.this.f4741c.getEventListener$zipline_release().callEnd(getExternalCall(), bVar, this.f4748e);
            getContinuation().resumeWith(obj);
        }

        @Override // app.cash.zipline.internal.bridge.SuspendCallback, app.cash.zipline.ZiplineService, java.lang.AutoCloseable
        public void close() {
            SuspendCallback.DefaultImpls.close(this);
        }

        @Override // app.cash.zipline.internal.bridge.SuspendCallback
        public void failure(@NotNull Throwable result) {
            Intrinsics.checkNotNullParameter(result, "result");
            Result.a aVar = Result.f77513a;
            a(Result.m8231constructorimpl(ResultKt.createFailure(result)));
        }

        @Nullable
        public final Object getCallStart() {
            return this.f4748e;
        }

        public final boolean getCompleted() {
            return this.f4750g;
        }

        @NotNull
        public final jc.c<Object> getContinuation() {
            jc.c<Object> cVar = this.f4747c;
            if (cVar != null) {
                return cVar;
            }
            Intrinsics.throwUninitializedPropertyAccessException("continuation");
            return null;
        }

        @NotNull
        public final g.a getExternalCall() {
            g.a aVar = this.f4746b;
            if (aVar != null) {
                return aVar;
            }
            Intrinsics.throwUninitializedPropertyAccessException("externalCall");
            return null;
        }

        @NotNull
        public final k getInternalCall() {
            k kVar = this.f4745a;
            if (kVar != null) {
                return kVar;
            }
            Intrinsics.throwUninitializedPropertyAccessException("internalCall");
            return null;
        }

        @Override // app.cash.zipline.internal.bridge.h
        @Nullable
        public String getPassByReferenceName() {
            return this.f4749f;
        }

        @Override // g.j
        @NotNull
        public g.i getScope() {
            return OutboundCallHandler.this.getScope$zipline_release();
        }

        public final void setCallStart(@Nullable Object obj) {
            this.f4748e = obj;
        }

        public final void setCompleted(boolean z10) {
            this.f4750g = z10;
        }

        public final void setContinuation(@NotNull jc.c<Object> cVar) {
            Intrinsics.checkNotNullParameter(cVar, "<set-?>");
            this.f4747c = cVar;
        }

        public final void setExternalCall(@NotNull g.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "<set-?>");
            this.f4746b = aVar;
        }

        public final void setInternalCall(@NotNull k kVar) {
            Intrinsics.checkNotNullParameter(kVar, "<set-?>");
            this.f4745a = kVar;
        }

        @Override // app.cash.zipline.internal.bridge.h
        public void setPassByReferenceName(@Nullable String str) {
            this.f4749f = str;
        }

        @Override // app.cash.zipline.internal.bridge.SuspendCallback
        public void success(Object obj) {
            a(Result.m8231constructorimpl(obj));
        }

        @NotNull
        public String toString() {
            return "SuspendCallback/" + getInternalCall();
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f4752a;

        public final boolean getClosed() {
            return this.f4752a;
        }

        public final void setClosed(boolean z10) {
            this.f4752a = z10;
        }
    }

    public OutboundCallHandler(@NotNull g.k sourceType, @NotNull String serviceName, @NotNull Endpoint endpoint, @NotNull f0 adapter, @NotNull g.i scope, @NotNull b serviceState) {
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(serviceState, "serviceState");
        this.f4739a = sourceType;
        this.f4740b = serviceName;
        this.f4741c = endpoint;
        this.f4742d = adapter;
        this.f4743e = scope;
        this.f4744f = serviceState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object e(OutboundCallHandler outboundCallHandler, z zVar, String str, ZiplineService ziplineService, g.a aVar, Object obj, g.e eVar) {
        g.b bVarDecodeResult$zipline_release = outboundCallHandler.f4741c.getCallCodec$zipline_release().decodeResult$zipline_release(zVar, str);
        if (!(ziplineService instanceof SuspendCallback)) {
            outboundCallHandler.f4741c.getEventListener$zipline_release().callEnd(aVar, bVarDecodeResult$zipline_release, obj);
        }
        Object objG = outboundCallHandler.g(bVarDecodeResult$zipline_release.m7944getResultd1pmJ48(), eVar);
        ResultKt.throwOnFailure(objG);
        return objG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d f(OutboundCallHandler outboundCallHandler, z zVar, String str) {
        return outboundCallHandler.f4741c.getCallCodec$zipline_release().decodeResultOrCallback$zipline_release(zVar, str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x014e, code lost:
    
        r1 = r22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object g(java.lang.Object r22, g.e r23) {
        /*
            Method dump skipped, instruction units count: 335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: app.cash.zipline.internal.bridge.OutboundCallHandler.g(java.lang.Object, g.e):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence h(SerializableZiplineFunction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "\t\t" + it.getSignature();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence i(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "\t\t" + it;
    }

    @Nullable
    public final Object call(@NotNull ZiplineService service, int i10, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(args, "args");
        g.e eVar = this.f4739a.getFunctions().get(i10);
        Intrinsics.checkNotNull(eVar, "null cannot be cast to non-null type app.cash.zipline.internal.bridge.ReturningZiplineFunction<*>");
        a0 a0Var = (a0) eVar;
        return callInternal$zipline_release(service, a0Var, a0Var.getArgsListSerializer(), a0Var.getResultSerializer(), Arrays.copyOf(args, args.length));
    }

    @Nullable
    public final Object callInternal$zipline_release(@NotNull final ZiplineService service, @NotNull final g.e function, @NotNull app.cash.zipline.internal.bridge.a argsListSerializer, @NotNull final z resultSerializer, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(function, "function");
        Intrinsics.checkNotNullParameter(argsListSerializer, "argsListSerializer");
        Intrinsics.checkNotNullParameter(resultSerializer, "resultSerializer");
        Intrinsics.checkNotNullParameter(args, "args");
        if (function.isClose()) {
            if (this.f4744f.getClosed()) {
                return kotlin.m.f77947a;
            }
            this.f4744f.setClosed(true);
            this.f4743e.remove$zipline_release(this);
        } else if (this.f4744f.getClosed()) {
            throw new IllegalStateException(kotlin.text.j.trimMargin$default("\n        |" + this.f4742d + " " + this.f4740b + " is closed, failed to call:\n        |  " + function + "\n        ", null, 1, null).toString());
        }
        final g.a aVarEncodeCall$zipline_release = this.f4741c.getCallCodec$zipline_release().encodeCall$zipline_release(new k(this.f4740b, argsListSerializer, null, null, function, null, kotlin.collections.n.toList(args), 44, null), service);
        final Object objCallStart = !(service instanceof SuspendCallback) ? this.f4741c.getEventListener$zipline_release().callStart(aVarEncodeCall$zipline_release) : kotlin.m.f77947a;
        final String strCall = this.f4741c.getOutboundChannel$zipline_release().call(aVarEncodeCall$zipline_release.getEncodedCall());
        return this.f4741c.withTakeScope$zipline_release(this.f4743e, new oc.a() { // from class: app.cash.zipline.internal.bridge.o
            @Override // oc.a
            public final Object invoke() {
                return OutboundCallHandler.e(this.f4846a, resultSerializer, strCall, service, aVarEncodeCall$zipline_release, objCallStart, function);
            }
        });
    }

    @Nullable
    public final Object callSuspending(@NotNull ZiplineService ziplineService, int i10, @NotNull Object[] objArr, @NotNull jc.c<Object> cVar) {
        g.e eVar = this.f4739a.getFunctions().get(i10);
        Intrinsics.checkNotNull(eVar, "null cannot be cast to non-null type app.cash.zipline.internal.bridge.SuspendingZiplineFunction<*>");
        d0 d0Var = (d0) eVar;
        return callSuspendingInternal$zipline_release(ziplineService, d0Var, d0Var.getArgsListSerializer(), d0Var.getResultOrCallbackSerializer(), d0Var.getSuspendCallbackSerializer(), Arrays.copyOf(objArr, objArr.length), cVar);
    }

    @Nullable
    public final Object callSuspendingInternal$zipline_release(@NotNull ZiplineService ziplineService, @NotNull g.e eVar, @NotNull app.cash.zipline.internal.bridge.a aVar, @NotNull final z zVar, @NotNull KSerializer kSerializer, @NotNull Object[] objArr, @NotNull jc.c<Object> cVar) {
        CoroutineScopeKt.ensureActive(this.f4741c.getScope$zipline_release());
        if (this.f4744f.getClosed()) {
            throw new IllegalStateException(kotlin.text.j.trimMargin$default("\n      |" + this.f4742d + " " + this.f4740b + " is closed, failed to call:\n      |  " + eVar + "\n      ", null, 1, null).toString());
        }
        List list = kotlin.collections.n.toList(objArr);
        final a aVar2 = new a();
        k kVar = new k(this.f4740b, aVar, kSerializer, null, eVar, aVar2, list, 8, null);
        aVar2.setInternalCall(kVar);
        g.a aVarEncodeCall$zipline_release = this.f4741c.getCallCodec$zipline_release().encodeCall$zipline_release(kVar, ziplineService);
        aVar2.setExternalCall(aVarEncodeCall$zipline_release);
        aVar2.setCallStart(this.f4741c.getEventListener$zipline_release().callStart(aVarEncodeCall$zipline_release));
        final String strCall = this.f4741c.getOutboundChannel$zipline_release().call(aVarEncodeCall$zipline_release.getEncodedCall());
        d dVar = (d) this.f4741c.withTakeScope$zipline_release(this.f4743e, new oc.a() { // from class: app.cash.zipline.internal.bridge.n
            @Override // oc.a
            public final Object invoke() {
                return OutboundCallHandler.f(this.f4843a, zVar, strCall);
            }
        });
        final CancelCallback callback = dVar.getValue().getCallback();
        if (callback != null) {
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(kotlin.coroutines.intrinsics.a.intercepted(cVar), 1);
            cancellableContinuationImpl.initCancellability();
            aVar2.setContinuation(cancellableContinuationImpl);
            this.f4741c.getIncompleteContinuations$zipline_release().add(cancellableContinuationImpl);
            cancellableContinuationImpl.invokeOnCancellation(new oc.l() { // from class: app.cash.zipline.internal.bridge.OutboundCallHandler$callSuspendingInternal$3$1

                /* JADX INFO: renamed from: app.cash.zipline.internal.bridge.OutboundCallHandler$callSuspendingInternal$3$1$1, reason: invalid class name */
                @kotlin.coroutines.jvm.internal.c(c = "app.cash.zipline.internal.bridge.OutboundCallHandler$callSuspendingInternal$3$1$1", f = "OutboundCallHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                static final class AnonymousClass1 extends SuspendLambda implements oc.p {
                    final /* synthetic */ CancelCallback $cancelCallback;
                    final /* synthetic */ OutboundCallHandler.a $suspendCallback;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    AnonymousClass1(OutboundCallHandler.a aVar, CancelCallback cancelCallback, jc.c cVar) {
                        super(2, cVar);
                        this.$suspendCallback = aVar;
                        this.$cancelCallback = cancelCallback;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
                        return new AnonymousClass1(this.$suspendCallback, this.$cancelCallback, cVar);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        if (!this.$suspendCallback.getCompleted()) {
                            this.$cancelCallback.cancel();
                        }
                        return kotlin.m.f77947a;
                    }

                    @Override // oc.p
                    public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super kotlin.m> cVar) {
                        return ((AnonymousClass1) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
                    }
                }

                @Override // oc.l
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return kotlin.m.f77947a;
                }

                public final void invoke(Throwable th) {
                    BuildersKt__Builders_commonKt.launch$default(this.f4753a.f4741c.getScope$zipline_release(), null, null, new AnonymousClass1(aVar2, callback, null), 3, null);
                }
            });
            Object result = cancellableContinuationImpl.getResult();
            if (result == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(cVar);
            }
            return result;
        }
        g.b callResult = dVar.getCallResult();
        Intrinsics.checkNotNull(callResult);
        String passByReferenceName = aVar2.getPassByReferenceName();
        if (passByReferenceName != null) {
            this.f4741c.remove(passByReferenceName);
        }
        this.f4741c.getEventListener$zipline_release().callEnd(aVarEncodeCall$zipline_release, callResult, aVar2.getCallStart());
        Object objG = g(callResult.m7944getResultd1pmJ48(), eVar);
        ResultKt.throwOnFailure(objG);
        return objG;
    }

    @NotNull
    public final g.i getScope$zipline_release() {
        return this.f4743e;
    }

    @NotNull
    public final b getServiceState$zipline_release() {
        return this.f4744f;
    }

    @NotNull
    public final g.k getSourceType() {
        return this.f4739a;
    }

    @Nullable
    public final SerializableZiplineServiceType getTargetType() {
        return this.f4741c.getOpposite$zipline_release().serviceType(this.f4740b);
    }

    @NotNull
    public final <T extends ZiplineService> T outboundService() {
        T t10 = (T) this.f4742d.outboundService(this);
        Intrinsics.checkNotNull(t10, "null cannot be cast to non-null type T of app.cash.zipline.internal.bridge.OutboundCallHandler.outboundService");
        return t10;
    }

    @NotNull
    public String toString() {
        return this.f4740b;
    }

    @NotNull
    public final OutboundCallHandler withScope(@NotNull g.i scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        return new OutboundCallHandler(this.f4739a, this.f4740b, this.f4741c, this.f4742d, scope, this.f4744f);
    }

    public /* synthetic */ OutboundCallHandler(g.k kVar, String str, Endpoint endpoint, f0 f0Var, g.i iVar, b bVar, int i10, kotlin.jvm.internal.l lVar) {
        this(kVar, str, endpoint, f0Var, iVar, (i10 & 32) != 0 ? new b() : bVar);
    }
}
