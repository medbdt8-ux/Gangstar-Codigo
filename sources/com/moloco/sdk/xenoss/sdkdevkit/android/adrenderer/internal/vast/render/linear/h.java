package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear;

import androidx.annotation.VisibleForTesting;
import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.t;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.d;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.UInt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.u;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
@VisibleForTesting(otherwise = 2)
public final class h implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f52422a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C f52425e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Job f52426f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f52427g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f52423b = "LinearGoNextActionImpl";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f52424c = CoroutineScopeKt.CoroutineScope(com.moloco.sdk.internal.scheduling.b.a().getMain());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final kotlinx.coroutines.flow.m f52428h = StateFlowKt.MutableStateFlow(d.a.c.f52284a);

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.LinearGoNextActionImpl$startTimer$1", f = "LinearGoNextAction.kt", i = {}, l = {126}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f52429a;

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.h$a$a, reason: collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.LinearGoNextActionImpl$startTimer$1$1", f = "LinearGoNextAction.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0722a extends SuspendLambda implements p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f52431a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ int f52432b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ h f52433c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0722a(h hVar, jc.c<? super C0722a> cVar) {
                super(2, cVar);
                this.f52433c = hVar;
            }

            public final Object a(int i10, jc.c<? super kotlin.m> cVar) {
                return ((C0722a) create(UInt.m8265boximpl(i10), cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
                C0722a c0722a = new C0722a(this.f52433c, cVar);
                c0722a.f52432b = ((UInt) obj).m8271unboximpl();
                return c0722a;
            }

            @Override // oc.p
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a(((UInt) obj).m8271unboximpl(), (jc.c) obj2);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.f52431a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                int i10 = this.f52432b;
                MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                MolocoLogger.info$default(molocoLogger, this.f52433c.f52423b, "Updating countdown to " + ((Object) UInt.m8270toStringimpl(i10)), null, false, 12, null);
                this.f52433c.f52427g = i10;
                MolocoLogger.info$default(molocoLogger, this.f52433c.f52423b, "Propagating state: " + i.b(i10), null, false, 12, null);
                this.f52433c.l().setValue(i.b(i10));
                return kotlin.m.f77947a;
            }
        }

        public a(jc.c<? super a> cVar) {
            super(2, cVar);
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return h.this.new a(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            u uVarA;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f52429a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (h.this.f52425e == null) {
                    h.this.f52425e = new C(h.this.f52427g, h.this.f52424c, null);
                } else {
                    C c10 = h.this.f52425e;
                    if (c10 != null) {
                        c10.a(h.this.f52427g);
                    }
                }
                C c11 = h.this.f52425e;
                if (c11 != null && (uVarA = c11.a()) != null) {
                    C0722a c0722a = new C0722a(h.this, null);
                    this.f52429a = 1;
                    if (FlowKt.collectLatest(uVarA, c0722a, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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

    public h(@Nullable t tVar) {
        this.f52422a = tVar;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.l
    public void H() {
        l().setValue(d.a.c.f52284a);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.l, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.d
    @NotNull
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public kotlinx.coroutines.flow.m l() {
        return this.f52428h;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.l
    public void pause() {
        MolocoLogger.info$default(MolocoLogger.INSTANCE, this.f52423b, "Canceling timer", null, false, 12, null);
        Job job = this.f52426f;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.l
    public void s() {
        if (Integer.compare(this.f52427g ^ Integer.MIN_VALUE, 0 ^ Integer.MIN_VALUE) > 0) {
            a(((long) this.f52427g) & 4294967295L);
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.l
    public void a(int i10, int i11) {
        double d10 = (((double) i10) / ((double) i11)) * ((double) 100);
        if (i10 >= i11) {
            l().setValue(d.a.C0720a.f52282a);
            return;
        }
        if (this.f52422a == null) {
            l().setValue(d.a.c.f52284a);
            return;
        }
        if (this.f52426f == null) {
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            MolocoLogger.info$default(molocoLogger, this.f52423b, "Starting timer", null, false, 12, null);
            t tVar = this.f52422a;
            if (tVar instanceof t.a) {
                MolocoLogger.info$default(molocoLogger, this.f52423b, "Offset Percents detected", null, false, 12, null);
                a(((long) i.b(new IntRange((int) d10, ((t.a) this.f52422a).a()), i11)) & 4294967295L);
            } else {
                if (tVar instanceof t.b) {
                    MolocoLogger.info$default(molocoLogger, this.f52423b, "Offset Millis detected", null, false, 12, null);
                    a(i.b(((t.b) this.f52422a).a()));
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final void a(long j10) {
        if (i.b(this.f52426f)) {
            this.f52427g = UInt.m8266constructorimpl((int) j10);
            MolocoLogger.info$default(MolocoLogger.INSTANCE, this.f52423b, "Start timer for duration: " + j10 + " seconds", null, false, 12, null);
            this.f52426f = BuildersKt__Builders_commonKt.launch$default(this.f52424c, null, null, new a(null), 3, null);
        }
    }
}
