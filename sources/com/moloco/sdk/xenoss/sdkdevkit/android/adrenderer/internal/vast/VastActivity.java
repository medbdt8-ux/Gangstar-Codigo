package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.service_locator.a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.l0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.b;
import java.lang.ref.WeakReference;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class VastActivity extends ComponentActivity {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f51094r = new a(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f51095s = 8;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final kotlinx.coroutines.flow.l f51096t = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static WeakReference f51097u = new WeakReference(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a f51098v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static oc.p f51099w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static oc.a f51100x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static Job f51101y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static h0 f51102z;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.a f51103p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final kotlinx.coroutines.s f51104q = CoroutineScopeKt.CoroutineScope(com.moloco.sdk.internal.scheduling.b.a().getMain());

    public static final class a {

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity$a$a, reason: collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity$Companion$showAd$2", f = "VastActivity.kt", i = {}, l = {166}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0688a extends SuspendLambda implements oc.p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f51105a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a f51106b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ g0 f51107c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ oc.l f51108d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ Context f51109e;

            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity$a$a$a, reason: collision with other inner class name */
            @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity$Companion$showAd$2$1", f = "VastActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            public static final class C0689a extends SuspendLambda implements oc.p {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f51110a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public /* synthetic */ Object f51111b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ oc.l f51112c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Context f51113d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ g0 f51114e;

                /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity$a$a$a$a, reason: collision with other inner class name */
                @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity$Companion$showAd$2$1$1", f = "VastActivity.kt", i = {}, l = {TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173}, m = "invokeSuspend", n = {}, s = {})
                public static final class C0690a extends SuspendLambda implements oc.p {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public int f51115a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ oc.l f51116b;

                    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity$a$a$a$a$a, reason: collision with other inner class name */
                    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity$Companion$showAd$2$1$1$1", f = "VastActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                    public static final class C0691a extends SuspendLambda implements oc.p {

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public int f51117a;

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public /* synthetic */ Object f51118b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ oc.l f51119c;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C0691a(oc.l lVar, jc.c<? super C0691a> cVar) {
                            super(2, cVar);
                            this.f51119c = lVar;
                        }

                        @Override // oc.p
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public final Object invoke(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.b bVar, jc.c<? super kotlin.m> cVar) {
                            return ((C0691a) create(bVar, cVar)).invokeSuspend(kotlin.m.f77947a);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
                            C0691a c0691a = new C0691a(this.f51119c, cVar);
                            c0691a.f51118b = obj;
                            return c0691a;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                            if (this.f51117a != 0) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            this.f51119c.invoke((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.b) this.f51118b);
                            return kotlin.m.f77947a;
                        }
                    }

                    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity$a$a$a$a$b */
                    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity$Companion$showAd$2$1$1$2", f = "VastActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                    public static final class b extends SuspendLambda implements oc.p {

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public int f51120a;

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public /* synthetic */ Object f51121b;

                        public b(jc.c<? super b> cVar) {
                            super(2, cVar);
                        }

                        @Override // oc.p
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public final Object invoke(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.b bVar, jc.c<? super Boolean> cVar) {
                            return ((b) create(bVar, cVar)).invokeSuspend(kotlin.m.f77947a);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
                            b bVar = new b(cVar);
                            bVar.f51121b = obj;
                            return bVar;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                            if (this.f51120a != 0) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            return Boxing.boxBoolean(VastActivity.f51094r.a((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.b) this.f51121b));
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C0690a(oc.l lVar, jc.c<? super C0690a> cVar) {
                        super(2, cVar);
                        this.f51116b = lVar;
                    }

                    @Override // oc.p
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super kotlin.m> cVar) {
                        return ((C0690a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
                        return new C0690a(this.f51116b, cVar);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        int i10 = this.f51115a;
                        if (i10 == 0) {
                            ResultKt.throwOnFailure(obj);
                            kotlinx.coroutines.flow.e eVarOnEach = FlowKt.onEach(VastActivity.f51096t, new C0691a(this.f51116b, null));
                            b bVar = new b(null);
                            this.f51115a = 1;
                            if (FlowKt.firstOrNull(eVarOnEach, bVar, this) == coroutine_suspended) {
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
                }

                /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity$a$a$a$b */
                @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity$Companion$showAd$2$1$2", f = "VastActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                public static final class b extends SuspendLambda implements oc.p {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public int f51122a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ Context f51123b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ g0 f51124c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public b(Context context, g0 g0Var, jc.c<? super b> cVar) {
                        super(2, cVar);
                        this.f51123b = context;
                        this.f51124c = g0Var;
                    }

                    @Override // oc.p
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super kotlin.m> cVar) {
                        return ((b) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
                        return new b(this.f51123b, this.f51124c, cVar);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        if (this.f51122a != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        Context context = this.f51123b;
                        Intent intent = new Intent(this.f51123b, (Class<?>) VastActivity.class);
                        g0 g0Var = this.f51124c;
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.w.c(intent, g0Var.g());
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.w.a(intent, g0Var.c());
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.w.b(intent, g0Var.d());
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.w.a(intent, g0Var.e());
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.w.c(intent, g0Var.f());
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.w.b(intent, g0Var.b());
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.w.a(intent, g0Var.a());
                        intent.setFlags(268435456);
                        context.startActivity(intent);
                        return kotlin.m.f77947a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0689a(oc.l lVar, Context context, g0 g0Var, jc.c<? super C0689a> cVar) {
                    super(2, cVar);
                    this.f51112c = lVar;
                    this.f51113d = context;
                    this.f51114e = g0Var;
                }

                @Override // oc.p
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super Job> cVar) {
                    return ((C0689a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
                    C0689a c0689a = new C0689a(this.f51112c, this.f51113d, this.f51114e, cVar);
                    c0689a.f51111b = obj;
                    return c0689a;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    if (this.f51110a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.s sVar = (kotlinx.coroutines.s) this.f51111b;
                    a aVar = VastActivity.f51094r;
                    VastActivity.f51101y = BuildersKt__Builders_commonKt.launch$default(sVar, null, null, new C0690a(this.f51112c, null), 3, null);
                    return BuildersKt__Builders_commonKt.launch$default(sVar, null, null, new b(this.f51113d, this.f51114e, null), 3, null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0688a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a aVar, g0 g0Var, oc.l lVar, Context context, jc.c<? super C0688a> cVar) {
                super(2, cVar);
                this.f51106b = aVar;
                this.f51107c = g0Var;
                this.f51108d = lVar;
                this.f51109e = context;
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super Job> cVar) {
                return ((C0688a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
                return new C0688a(this.f51106b, this.f51107c, this.f51108d, this.f51109e, cVar);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                int i10 = this.f51105a;
                try {
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        a aVar = VastActivity.f51094r;
                        VastActivity.f51098v = this.f51106b;
                        VastActivity.f51099w = this.f51107c.h();
                        C0689a c0689a = new C0689a(this.f51108d, this.f51109e, this.f51107c, null);
                        this.f51105a = 1;
                        obj = CoroutineScopeKt.coroutineScope(c0689a, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return (Job) obj;
                } finally {
                    a aVar2 = VastActivity.f51094r;
                    VastActivity vastActivityB = aVar2.b();
                    if (vastActivityB != null) {
                        vastActivityB.finish();
                    }
                    VastActivity.f51100x = null;
                    VastActivity.f51098v = null;
                    VastActivity.f51099w = null;
                    aVar2.a();
                }
            }
        }

        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public a() {
        }

        public final VastActivity b() {
            return (VastActivity) VastActivity.f51097u.get();
        }

        public final void a(VastActivity vastActivity) {
            VastActivity.f51097u = new WeakReference(vastActivity);
            if (vastActivity == null) {
                a();
            }
        }

        @Nullable
        public final Object a(@NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a aVar, @NotNull Context context, @NotNull g0 g0Var, @NotNull oc.a aVar2, @NotNull h0 h0Var, @NotNull oc.l lVar, @NotNull jc.c<? super kotlin.m> cVar) {
            VastActivity.f51102z = h0Var;
            VastActivity.f51100x = aVar2;
            Object objWithContext = BuildersKt.withContext(com.moloco.sdk.internal.scheduling.b.a().getMain(), new C0688a(aVar, g0Var, lVar, context, null), cVar);
            return objWithContext == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWithContext : kotlin.m.f77947a;
        }

        public final void a() {
            Job job = VastActivity.f51101y;
            if (job == null || !job.isActive()) {
                return;
            }
            Job job2 = VastActivity.f51101y;
            if (job2 != null) {
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            }
            VastActivity.f51101y = null;
        }

        public final boolean a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.b bVar) {
            return (bVar instanceof b.f) || Intrinsics.areEqual(bVar, b.e.f51790a);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity$onCreate$1", f = "VastActivity.kt", i = {0}, l = {97}, m = "invokeSuspend", n = {"it"}, s = {"L$0"})
    public static final class b extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f51125a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f51126b;

        public b(jc.c<? super b> cVar) {
            super(2, cVar);
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.b bVar, jc.c<? super kotlin.m> cVar) {
            return ((b) create(bVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            b bVar = VastActivity.this.new b(cVar);
            bVar.f51126b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.b bVar;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f51125a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.b bVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.b) this.f51126b;
                kotlinx.coroutines.flow.l lVar = VastActivity.f51096t;
                this.f51126b = bVar2;
                this.f51125a = 1;
                if (lVar.emit(bVar2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                bVar = bVar2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.b) this.f51126b;
                ResultKt.throwOnFailure(obj);
            }
            if (VastActivity.f51094r.a(bVar)) {
                VastActivity.this.finish();
            }
            return kotlin.m.f77947a;
        }
    }

    public static final class c implements oc.p {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.a f51129b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ oc.p f51130c;

        public c(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.a aVar, oc.p pVar) {
            this.f51129b = aVar;
            this.f51130c = pVar;
        }

        @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
        @Composable
        public final void a(Composer composer, int i10) {
            if ((i10 & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1009520481, i10, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity.onCreate.<anonymous> (VastActivity.kt:104)");
            }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.c.a(VastActivity.this, this.f51129b, this.f51130c, VastActivity.f51102z, composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        @Override // oc.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return kotlin.m.f77947a;
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        com.moloco.sdk.internal.android_context.b.a(getApplicationContext());
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a aVar = f51098v;
        if (aVar == null) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "VastActivity", "ad is missing", null, false, 12, null);
            finish();
            return;
        }
        oc.p pVar = f51099w;
        if (pVar == null) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "VastActivity", "VastRenderer is missing", null, false, 12, null);
            finish();
            return;
        }
        l0 l0VarF = a.h.f49611a.f();
        com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a aVarB = a.k.f49627a.b();
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        boolean zG = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.w.g(intent);
        Intent intent2 = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent2, "getIntent(...)");
        Boolean boolE = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.w.e(intent2);
        Intent intent3 = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent3, "getIntent(...)");
        int iF = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.w.f(intent3);
        Intent intent4 = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent4, "getIntent(...)");
        int iC = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.w.c(intent4);
        Intent intent5 = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent5, "getIntent(...)");
        int iD = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.w.d(intent5);
        Intent intent6 = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent6, "getIntent(...)");
        boolean zB = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.w.b(intent6);
        Intent intent7 = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent7, "getIntent(...)");
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.a aVarA = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.g.a(aVar, l0VarF, this, aVarB, zG, boolE, iF, iC, iD, zB, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.w.a(intent7));
        this.f51103p = aVarA;
        f51094r.a(this);
        FlowKt.launchIn(FlowKt.onEach(aVarA.a(), new b(null)), this.f51104q);
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(-1009520481, true, new c(aVarA, pVar)), 1, null);
        aVarA.d();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        oc.a aVar = f51100x;
        if (aVar != null) {
            aVar.invoke();
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.a aVar2 = this.f51103p;
        if (aVar2 != null) {
            aVar2.destroy();
        }
        this.f51103p = null;
        CoroutineScopeKt.cancel$default(this.f51104q, null, 1, null);
        f51094r.a((VastActivity) null);
    }
}
