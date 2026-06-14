package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import androidx.compose.runtime.internal.StabilityInferred;
import com.fyber.inneractive.sdk.bidder.TokenParametersOuterClass$TokenParameters;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.l0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class K implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.moloco.sdk.internal.ortb.model.c f49776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f49777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f49778c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k0 f49779e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f49780f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.moloco.sdk.internal.l0 f49781g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final kotlinx.coroutines.flow.m f49782h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final kotlinx.coroutines.flow.u f49783i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Job f49784j;

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.VastAdLoad$fullLoad$1", f = "VastAdLoad.kt", i = {0}, l = {80, MBSupportMuteAdType.REWARD_VIDEO}, m = "invokeSuspend", n = {"decDeferred"}, s = {"L$0"})
    public static final class a extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49785a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f49786b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ m.a f49788d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ long f49789e;

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.K$a$a, reason: collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.VastAdLoad$fullLoad$1$decDeferred$1", f = "VastAdLoad.kt", i = {}, l = {TokenParametersOuterClass$TokenParameters.COPPAAPPLIES_FIELD_NUMBER}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0630a extends SuspendLambda implements oc.p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f49790a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ long f49791b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ C3851i f49792c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ K f49793d;

            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.K$a$a$a, reason: collision with other inner class name */
            @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.VastAdLoad$fullLoad$1$decDeferred$1$1", f = "VastAdLoad.kt", i = {}, l = {TokenParametersOuterClass$TokenParameters.MEDIAMUTED_FIELD_NUMBER}, m = "invokeSuspend", n = {}, s = {})
            public static final class C0631a extends SuspendLambda implements oc.p {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f49794a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C3851i f49795b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ K f49796c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0631a(C3851i c3851i, K k10, jc.c<? super C0631a> cVar) {
                    super(2, cVar);
                    this.f49795b = c3851i;
                    this.f49796c = k10;
                }

                @Override // oc.p
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(s sVar, jc.c<? super C3851i> cVar) {
                    return ((C0631a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
                    return new C0631a(this.f49795b, this.f49796c, cVar);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    int i10 = this.f49794a;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        C3851i c3851i = this.f49795b;
                        if (c3851i == null) {
                            return null;
                        }
                        K k10 = this.f49796c;
                        k0 k0Var = k10.f49779e;
                        com.moloco.sdk.internal.ortb.model.d dVarG = k10.f49776a.g();
                        String strE = dVarG != null ? dVarG.e() : null;
                        this.f49794a = 1;
                        obj = k0Var.a(c3851i, strE, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return (C3851i) obj;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0630a(long j10, C3851i c3851i, K k10, jc.c<? super C0630a> cVar) {
                super(2, cVar);
                this.f49791b = j10;
                this.f49792c = c3851i;
                this.f49793d = k10;
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(s sVar, jc.c<? super C3851i> cVar) {
                return ((C0630a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
                return new C0630a(this.f49791b, this.f49792c, this.f49793d, cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                int i10 = this.f49790a;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    long j10 = this.f49791b;
                    C0631a c0631a = new C0631a(this.f49792c, this.f49793d, null);
                    this.f49790a = 1;
                    obj = TimeoutKt.m8814withTimeoutOrNullKLykuaI(j10, c0631a, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                C3851i c3851i = (C3851i) obj;
                return c3851i == null ? this.f49792c : c3851i;
            }
        }

        @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.VastAdLoad$fullLoad$1$vastAdDeferred$1", f = "VastAdLoad.kt", i = {}, l = {62}, m = "invokeSuspend", n = {}, s = {})
        public static final class b extends SuspendLambda implements oc.p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f49797a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ long f49798b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ K f49799c;

            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.K$a$b$a, reason: collision with other inner class name */
            @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.VastAdLoad$fullLoad$1$vastAdDeferred$1$1", f = "VastAdLoad.kt", i = {}, l = {63}, m = "invokeSuspend", n = {}, s = {})
            public static final class C0632a extends SuspendLambda implements oc.p {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f49800a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ K f49801b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0632a(K k10, jc.c<? super C0632a> cVar) {
                    super(2, cVar);
                    this.f49801b = k10;
                }

                @Override // oc.p
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(s sVar, jc.c<? super com.moloco.sdk.internal.l0> cVar) {
                    return ((C0632a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
                    return new C0632a(this.f49801b, cVar);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    int i10 = this.f49800a;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        d dVar = this.f49801b.f49778c;
                        String strA = this.f49801b.f49776a.a();
                        String strA2 = com.moloco.sdk.internal.ortb.model.f.a(this.f49801b.f49776a);
                        this.f49800a = 1;
                        obj = dVar.a(strA, strA2, false, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return obj;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(long j10, K k10, jc.c<? super b> cVar) {
                super(2, cVar);
                this.f49798b = j10;
                this.f49799c = k10;
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(s sVar, jc.c<? super com.moloco.sdk.internal.l0> cVar) {
                return ((b) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
                return new b(this.f49798b, this.f49799c, cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                int i10 = this.f49797a;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    long j10 = this.f49798b;
                    C0632a c0632a = new C0632a(this.f49799c, null);
                    this.f49797a = 1;
                    obj = TimeoutKt.m8813withTimeoutKLykuaI(j10, c0632a, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return obj;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(m.a aVar, long j10, jc.c<? super a> cVar) {
            super(2, cVar);
            this.f49788d = aVar;
            this.f49789e = j10;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            a aVar = K.this.new a(this.f49788d, this.f49789e, cVar);
            aVar.f49786b = obj;
            return aVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:39:0x00db  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x011b  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instruction units count: 289
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.K.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.VastAdLoad$streamedLoad$1", f = "VastAdLoad.kt", i = {0, 1, 1}, l = {Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, 135}, m = "invokeSuspend", n = {"$this$launch", "vastAdDeferred", "decDeferred"}, s = {"L$0", "L$0", "L$1"})
    public static final class b extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f49802a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f49803b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f49804c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ m.a f49806e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ long f49807f;

        @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.VastAdLoad$streamedLoad$1$decDeferred$1", f = "VastAdLoad.kt", i = {}, l = {Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements oc.p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f49808a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ long f49809b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ C3851i f49810c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ K f49811d;

            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.K$b$a$a, reason: collision with other inner class name */
            @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.VastAdLoad$streamedLoad$1$decDeferred$1$1", f = "VastAdLoad.kt", i = {}, l = {124}, m = "invokeSuspend", n = {}, s = {})
            public static final class C0633a extends SuspendLambda implements oc.p {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f49812a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C3851i f49813b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ K f49814c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0633a(C3851i c3851i, K k10, jc.c<? super C0633a> cVar) {
                    super(2, cVar);
                    this.f49813b = c3851i;
                    this.f49814c = k10;
                }

                @Override // oc.p
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(s sVar, jc.c<? super C3851i> cVar) {
                    return ((C0633a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
                    return new C0633a(this.f49813b, this.f49814c, cVar);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    int i10 = this.f49812a;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        C3851i c3851i = this.f49813b;
                        if (c3851i == null) {
                            return null;
                        }
                        K k10 = this.f49814c;
                        k0 k0Var = k10.f49779e;
                        String strE = k10.f49776a.g().e();
                        this.f49812a = 1;
                        obj = k0Var.a(c3851i, strE, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return (C3851i) obj;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j10, C3851i c3851i, K k10, jc.c<? super a> cVar) {
                super(2, cVar);
                this.f49809b = j10;
                this.f49810c = c3851i;
                this.f49811d = k10;
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(s sVar, jc.c<? super C3851i> cVar) {
                return ((a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
                return new a(this.f49809b, this.f49810c, this.f49811d, cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                int i10 = this.f49808a;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    long j10 = this.f49809b;
                    C0633a c0633a = new C0633a(this.f49810c, this.f49811d, null);
                    this.f49808a = 1;
                    obj = TimeoutKt.m8814withTimeoutOrNullKLykuaI(j10, c0633a, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                C3851i c3851i = (C3851i) obj;
                return c3851i == null ? this.f49810c : c3851i;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(m.a aVar, long j10, jc.c<? super b> cVar) {
            super(2, cVar);
            this.f49806e = aVar;
            this.f49807f = j10;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((b) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            b bVar = K.this.new b(this.f49806e, this.f49807f, cVar);
            bVar.f49804c = obj;
            return bVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:38:0x00dd  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x011f  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x0125  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instruction units count: 387
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.K.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public K(@NotNull com.moloco.sdk.internal.ortb.model.c bid, @NotNull s scope, @NotNull d loadVast, @NotNull k0 decLoader, boolean z10) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(loadVast, "loadVast");
        Intrinsics.checkNotNullParameter(decLoader, "decLoader");
        this.f49776a = bid;
        this.f49777b = scope;
        this.f49778c = loadVast;
        this.f49779e = decLoader;
        this.f49780f = z10;
        this.f49781g = new l0.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.f50020a);
        kotlinx.coroutines.flow.m mVarMutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.f49782h = mVarMutableStateFlow;
        this.f49783i = FlowKt.asStateFlow(mVarMutableStateFlow);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m
    @NotNull
    public kotlinx.coroutines.flow.u isLoaded() {
        return this.f49783i;
    }

    public final void c(long j10, m.a aVar) {
        Job job = this.f49784j;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.f49784j = BuildersKt__Builders_commonKt.launch$default(this.f49777b, null, null, new b(aVar, j10, null), 3, null);
    }

    @NotNull
    public final com.moloco.sdk.internal.l0 a() {
        return this.f49781g;
    }

    public final void b(long j10, m.a aVar) {
        Job job = this.f49784j;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.f49784j = BuildersKt__Builders_commonKt.launch$default(this.f49777b, null, null, new a(aVar, j10, null), 3, null);
    }

    public final void a(@NotNull com.moloco.sdk.internal.l0 l0Var) {
        Intrinsics.checkNotNullParameter(l0Var, "<set-?>");
        this.f49781g = l0Var;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m
    public void a(long j10, @Nullable m.a aVar) {
        if (this.f49780f) {
            c(j10, aVar);
        } else {
            b(j10, aVar);
        }
    }

    public final void b(Deferred deferred, m.a aVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c cVar) {
        Job.DefaultImpls.cancel$default((Job) deferred, (CancellationException) null, 1, (Object) null);
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a aVar2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a.f49963b;
        this.f49781g = new l0.a(cVar);
        if (aVar != null) {
            aVar.a(aVar2);
        }
    }

    public final void a(Deferred deferred, m.a aVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c cVar) {
        MolocoLogger.error$default(MolocoLogger.INSTANCE, "VastAdLoad", "Vast AD failed to load: " + cVar, null, false, 12, null);
        Job.DefaultImpls.cancel$default((Job) deferred, (CancellationException) null, 1, (Object) null);
        this.f49781g = new l0.a(cVar);
        if (aVar != null) {
            aVar.a(cVar);
        }
    }
}
