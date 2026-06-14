package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
@SuppressLint({"ViewConstructor"})
public final class C3846b extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.r> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Context f49871h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.moloco.sdk.internal.ortb.model.c f49872i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t f49873j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final l0 f49874k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h0 f49875l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.moloco.sdk.internal.a f49876m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final s f49877n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final com.moloco.sdk.internal.services.s f49878o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.i0 f49879p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f49880q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i f49881r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.r f49882s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C f49883t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C f49884u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C f49885v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final m f49886w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final kotlinx.coroutines.flow.m f49887x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final kotlinx.coroutines.flow.u f49888y;

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.b$a */
    public static final class a implements m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final kotlinx.coroutines.flow.m f49889a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final kotlinx.coroutines.flow.u f49890b;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a f49892e;

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.b$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0635a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f49893a;

            static {
                int[] iArr = new int[com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i.values().length];
                try {
                    iArr[com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i.f49669a.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i.f49670b.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i.f49671c.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f49893a = iArr;
            }
        }

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.b$a$b, reason: collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.AggregatedBanner$adLoader$1$load$1", f = "AggregatedBanner.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0636b extends SuspendLambda implements oc.p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f49894a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ C3846b f49896c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ long f49897d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ m.a f49898e;

            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.b$a$b$a, reason: collision with other inner class name */
            public static final class C0637a implements m.a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ m.a f49899a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C3846b f49900b;

                /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.b$a$b$a$a, reason: collision with other inner class name */
                public /* synthetic */ class C0638a {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public static final /* synthetic */ int[] f49901a;

                    static {
                        int[] iArr = new int[com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i.values().length];
                        try {
                            iArr[com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i.f49669a.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i.f49670b.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        try {
                            iArr[com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i.f49671c.ordinal()] = 3;
                        } catch (NoSuchFieldError unused3) {
                        }
                        f49901a = iArr;
                    }
                }

                public C0637a(m.a aVar, C3846b c3846b) {
                    this.f49899a = aVar;
                    this.f49900b = c3846b;
                }

                @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m.a
                public void a() {
                    m.a aVar = this.f49899a;
                    if (aVar != null) {
                        aVar.a();
                    }
                }

                @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m.a
                public void a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a timeoutError) {
                    Intrinsics.checkNotNullParameter(timeoutError, "timeoutError");
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i creativeType = this.f49900b.getCreativeType();
                    int i10 = creativeType == null ? -1 : C0638a.f49901a[creativeType.ordinal()];
                    if (i10 == -1) {
                        MolocoLogger.error$default(MolocoLogger.INSTANCE, this.f49900b.f49880q, "creativeType is null", new Throwable(), false, 8, null);
                        return;
                    }
                    if (i10 == 1) {
                        m.a aVar = this.f49899a;
                        if (aVar != null) {
                            aVar.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a.f49969i);
                            return;
                        }
                        return;
                    }
                    if (i10 == 2) {
                        m.a aVar2 = this.f49899a;
                        if (aVar2 != null) {
                            aVar2.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a.f49970j);
                            return;
                        }
                        return;
                    }
                    if (i10 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    m.a aVar3 = this.f49899a;
                    if (aVar3 != null) {
                        aVar3.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a.f49971k);
                    }
                }

                @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m.a
                public void a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c internalError) {
                    Intrinsics.checkNotNullParameter(internalError, "internalError");
                    m.a aVar = this.f49899a;
                    if (aVar != null) {
                        aVar.a(internalError);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0636b(C3846b c3846b, long j10, m.a aVar, jc.c<? super C0636b> cVar) {
                super(2, cVar);
                this.f49896c = c3846b;
                this.f49897d = j10;
                this.f49898e = aVar;
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
                return ((C0636b) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
                return a.this.new C0636b(this.f49896c, this.f49897d, this.f49898e, cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                int i10 = this.f49894a;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    a aVar = a.this;
                    this.f49894a = 1;
                    if (aVar.a(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C bannerImpl = this.f49896c.getBannerImpl();
                if (bannerImpl != null) {
                    bannerImpl.a(this.f49897d, new C0637a(this.f49898e, this.f49896c));
                }
                return kotlin.m.f77947a;
            }
        }

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.b$a$c */
        @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.AggregatedBanner$adLoader$1", f = "AggregatedBanner.kt", i = {0}, l = {151}, m = "prepareBanner", n = {"this"}, s = {"L$0"})
        public static final class c extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Object f49902a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ Object f49903b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f49905d;

            public c(jc.c<? super c> cVar) {
                super(cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f49903b = obj;
                this.f49905d |= Integer.MIN_VALUE;
                return a.this.a(this);
            }
        }

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.b$a$d */
        @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.AggregatedBanner$adLoader$1$prepareBanner$2", f = "AggregatedBanner.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class d extends SuspendLambda implements oc.p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f49906a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ boolean f49907b;

            public d(jc.c<? super d> cVar) {
                super(2, cVar);
            }

            public final Object a(boolean z10, jc.c<? super kotlin.m> cVar) {
                return ((d) create(Boolean.valueOf(z10), cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
                d dVar = a.this.new d(cVar);
                dVar.f49907b = ((Boolean) obj).booleanValue();
                return dVar;
            }

            @Override // oc.p
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a(((Boolean) obj).booleanValue(), (jc.c) obj2);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.f49906a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                a.this.f49889a.setValue(Boxing.boxBoolean(this.f49907b));
                return kotlin.m.f77947a;
            }
        }

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.b$a$e */
        @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.AggregatedBanner$adLoader$1$prepareBanner$3", f = "AggregatedBanner.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class e extends SuspendLambda implements oc.p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f49909a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ boolean f49910b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ C3846b f49911c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(C3846b c3846b, jc.c<? super e> cVar) {
                super(2, cVar);
                this.f49911c = c3846b;
            }

            public final Object a(boolean z10, jc.c<? super kotlin.m> cVar) {
                return ((e) create(Boolean.valueOf(z10), cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
                e eVar = new e(this.f49911c, cVar);
                eVar.f49910b = ((Boolean) obj).booleanValue();
                return eVar;
            }

            @Override // oc.p
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a(((Boolean) obj).booleanValue(), (jc.c) obj2);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.f49909a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.f49911c.f49887x.setValue(Boxing.boxBoolean(this.f49910b));
                return kotlin.m.f77947a;
            }
        }

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.b$a$f */
        @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.AggregatedBanner$adLoader$1$prepareBanner$crType$1", f = "AggregatedBanner.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class f extends SuspendLambda implements oc.p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f49912a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C3846b f49913b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(C3846b c3846b, jc.c<? super f> cVar) {
                super(2, cVar);
                this.f49913b = c3846b;
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(s sVar, jc.c<? super com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i> cVar) {
                return ((f) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
                return new f(this.f49913b, cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.f49912a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i iVarC = j0.f50077a.c(this.f49913b.f49872i.a());
                this.f49913b.f49881r = iVarC;
                return iVarC;
            }
        }

        public a(com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a aVar) {
            this.f49892e = aVar;
            kotlinx.coroutines.flow.m mVarMutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
            this.f49889a = mVarMutableStateFlow;
            this.f49890b = FlowKt.asStateFlow(mVarMutableStateFlow);
        }

        @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m
        public kotlinx.coroutines.flow.u isLoaded() {
            return this.f49890b;
        }

        @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m
        public void a(long j10, m.a aVar) {
            BuildersKt__Builders_commonKt.launch$default(C3846b.this.f49877n, null, null, new C0636b(C3846b.this, j10, aVar, null), 3, null);
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x007e  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x012c  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object a(jc.c<? super kotlin.m> r19) {
            /*
                Method dump skipped, instruction units count: 470
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C3846b.a.a(jc.c):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.b$b, reason: collision with other inner class name */
    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.AggregatedBanner$destroy$1", f = "AggregatedBanner.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0639b extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49914a;

        public C0639b(jc.c<? super C0639b> cVar) {
            super(2, cVar);
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((C0639b) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return C3846b.this.new C0639b(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f49914a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            C3846b.super.destroy();
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C bannerImpl = C3846b.this.getBannerImpl();
            if (bannerImpl != null) {
                bannerImpl.destroy();
            }
            return kotlin.m.f77947a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3846b(@NotNull Context context, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a customUserEventBuilderService, @Nullable com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i iVar, @NotNull com.moloco.sdk.internal.ortb.model.c bid, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t options, @NotNull l0 externalLinkHandler, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h0 watermark, @NotNull com.moloco.sdk.internal.a viewLifecycleOwner, @NotNull s scope, @NotNull com.moloco.sdk.internal.services.s clickthroughService, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.i0 buttonTracker) {
        super(context, scope);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(customUserEventBuilderService, "customUserEventBuilderService");
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(externalLinkHandler, "externalLinkHandler");
        Intrinsics.checkNotNullParameter(watermark, "watermark");
        Intrinsics.checkNotNullParameter(viewLifecycleOwner, "viewLifecycleOwner");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(clickthroughService, "clickthroughService");
        Intrinsics.checkNotNullParameter(buttonTracker, "buttonTracker");
        this.f49871h = context;
        this.f49872i = bid;
        this.f49873j = options;
        this.f49874k = externalLinkHandler;
        this.f49875l = watermark;
        this.f49876m = viewLifecycleOwner;
        this.f49877n = scope;
        this.f49878o = clickthroughService;
        this.f49879p = buttonTracker;
        this.f49880q = "AggregatedBanner";
        setTag("MolocoAggregatedBannerView");
        this.f49881r = iVar;
        this.f49886w = new a(customUserEventBuilderService);
        kotlinx.coroutines.flow.m mVarMutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.f49887x = mVarMutableStateFlow;
        this.f49888y = FlowKt.asStateFlow(mVarMutableStateFlow);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C<?> getBannerImpl() {
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C<?> c10 = this.f49883t;
        if (c10 != null) {
            return c10;
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C<?> c11 = this.f49884u;
        return c11 == null ? this.f49885v : c11;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v
    public void destroy() {
        BuildersKt__Builders_commonKt.launch$default(this.f49877n, null, null, new C0639b(null), 3, null);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C
    @NotNull
    public m getAdLoader() {
        return this.f49886w;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.u
    @Nullable
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i getCreativeType() {
        return this.f49881r;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C
    @Nullable
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.r getAdShowListener() {
        return this.f49882s;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C
    public void k() {
        setAdView(getBannerImpl());
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.l
    @NotNull
    public kotlinx.coroutines.flow.u l() {
        return this.f49888y;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C
    public void setAdShowListener(@Nullable com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.r rVar) {
        this.f49882s = rVar;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C c10 = this.f49883t;
        if (c10 != null) {
            c10.setAdShowListener(rVar);
            return;
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C c11 = this.f49884u;
        if (c11 == null) {
            c11 = this.f49885v;
        }
        if (c11 != null) {
            c11.setAdShowListener(rVar);
        }
    }
}
