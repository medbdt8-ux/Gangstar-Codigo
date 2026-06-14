package io.bidmachine.rendering.internal.animation;

import android.view.View;
import io.bidmachine.rendering.model.AnimationEventType;
import io.bidmachine.util.ViewUtilsKt;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.s;
import oc.p;

/* JADX INFO: loaded from: classes9.dex */
public final class i implements io.bidmachine.rendering.internal.animation.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f63600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.bidmachine.rendering.internal.g f63601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f63602c;

    static final class a extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f63603a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ io.bidmachine.rendering.internal.f f63605c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f63606d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ AnimationEventType f63607e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(io.bidmachine.rendering.internal.f fVar, boolean z10, AnimationEventType animationEventType, jc.c cVar) {
            super(2, cVar);
            this.f63605c = fVar;
            this.f63606d = z10;
            this.f63607e = animationEventType;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c cVar) {
            return ((a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            return i.this.new a(this.f63605c, this.f63606d, this.f63607e, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f63603a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                i iVar = i.this;
                io.bidmachine.rendering.internal.f fVar = this.f63605c;
                this.f63603a = 1;
                obj = iVar.d(fVar, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return kotlin.m.f77947a;
                }
                ResultKt.throwOnFailure(obj);
            }
            View view = (View) obj;
            if (view != null) {
                io.bidmachine.rendering.internal.f fVar2 = this.f63605c;
                boolean z10 = this.f63606d;
                i iVar2 = i.this;
                AnimationEventType animationEventType = this.f63607e;
                io.bidmachine.rendering.internal.animation.c cVarA = io.bidmachine.rendering.internal.animation.d.a(fVar2.h(), z10);
                boolean zI = fVar2.i();
                this.f63603a = 2;
                if (iVar2.a(view, cVarA, animationEventType, zI, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return kotlin.m.f77947a;
        }
    }

    static final class b extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f63608a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ io.bidmachine.rendering.internal.k f63610c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AnimationEventType f63611d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(io.bidmachine.rendering.internal.k kVar, AnimationEventType animationEventType, jc.c cVar) {
            super(2, cVar);
            this.f63610c = kVar;
            this.f63611d = animationEventType;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c cVar) {
            return ((b) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            return i.this.new b(this.f63610c, this.f63611d, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f63608a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                i iVar = i.this;
                io.bidmachine.rendering.internal.k kVar = this.f63610c;
                this.f63608a = 1;
                obj = iVar.e(kVar, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return kotlin.m.f77947a;
                }
                ResultKt.throwOnFailure(obj);
            }
            View view = (View) obj;
            if (view != null) {
                io.bidmachine.rendering.internal.k kVar2 = this.f63610c;
                i iVar2 = i.this;
                AnimationEventType animationEventType = this.f63611d;
                io.bidmachine.rendering.internal.animation.c cVarA = io.bidmachine.rendering.internal.animation.d.a(kVar2.b());
                this.f63608a = 2;
                if (iVar2.a(view, cVarA, animationEventType, true, (jc.c) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return kotlin.m.f77947a;
        }
    }

    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f63612a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f63613b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f63614c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f63615d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f63617f;

        c(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f63615d = obj;
            this.f63617f |= Integer.MIN_VALUE;
            return i.this.a((View) null, (io.bidmachine.rendering.internal.animation.c) null, (AnimationEventType) null, false, (jc.c) this);
        }
    }

    static final class d extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f63618a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ io.bidmachine.rendering.internal.f f63620c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AnimationEventType f63621d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f63622e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Runnable f63623f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Runnable f63624g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(io.bidmachine.rendering.internal.f fVar, AnimationEventType animationEventType, boolean z10, Runnable runnable, Runnable runnable2, jc.c cVar) {
            super(2, cVar);
            this.f63620c = fVar;
            this.f63621d = animationEventType;
            this.f63622e = z10;
            this.f63623f = runnable;
            this.f63624g = runnable2;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c cVar) {
            return ((d) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            return i.this.new d(this.f63620c, this.f63621d, this.f63622e, this.f63623f, this.f63624g, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f63618a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                i iVar = i.this;
                io.bidmachine.rendering.internal.f fVar = this.f63620c;
                this.f63618a = 1;
                obj = iVar.d(fVar, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return kotlin.m.f77947a;
                }
                ResultKt.throwOnFailure(obj);
            }
            View view = (View) obj;
            if (view != null) {
                i iVar2 = i.this;
                AnimationEventType animationEventType = this.f63621d;
                boolean z10 = this.f63622e;
                io.bidmachine.rendering.internal.f fVar2 = this.f63620c;
                Runnable runnable = this.f63623f;
                Runnable runnable2 = this.f63624g;
                boolean zI = fVar2.i();
                this.f63618a = 2;
                if (iVar2.a(view, animationEventType, z10, zI, runnable, runnable2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return kotlin.m.f77947a;
        }
    }

    static final class e extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f63625a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ io.bidmachine.rendering.internal.k f63627c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AnimationEventType f63628d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f63629e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Runnable f63630f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Runnable f63631g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(io.bidmachine.rendering.internal.k kVar, AnimationEventType animationEventType, boolean z10, Runnable runnable, Runnable runnable2, jc.c cVar) {
            super(2, cVar);
            this.f63627c = kVar;
            this.f63628d = animationEventType;
            this.f63629e = z10;
            this.f63630f = runnable;
            this.f63631g = runnable2;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c cVar) {
            return ((e) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            return i.this.new e(this.f63627c, this.f63628d, this.f63629e, this.f63630f, this.f63631g, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f63625a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                i iVar = i.this;
                io.bidmachine.rendering.internal.k kVar = this.f63627c;
                this.f63625a = 1;
                obj = iVar.e(kVar, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return kotlin.m.f77947a;
                }
                ResultKt.throwOnFailure(obj);
            }
            View view = (View) obj;
            if (view != null) {
                i iVar2 = i.this;
                AnimationEventType animationEventType = this.f63628d;
                boolean z10 = this.f63629e;
                Runnable runnable = this.f63630f;
                Runnable runnable2 = this.f63631g;
                this.f63625a = 2;
                if (iVar2.a(view, animationEventType, z10, true, runnable, runnable2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return kotlin.m.f77947a;
        }
    }

    static final class f extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f63632a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f63633b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f63634c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f63635d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f63636e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f63637f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        /* synthetic */ Object f63638g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f63640i;

        f(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f63638g = obj;
            this.f63640i |= Integer.MIN_VALUE;
            return i.this.a(null, null, false, false, null, null, this);
        }
    }

    static final class g extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f63641a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f63642b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(View view, jc.c cVar) {
            super(2, cVar);
            this.f63642b = view;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c cVar) {
            return ((g) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            return new g(this.f63642b, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f63641a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                View view = this.f63642b;
                this.f63641a = 1;
                obj = ViewUtilsKt.awaitLayout(view, this);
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

    static final class h extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f63643a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ io.bidmachine.rendering.internal.f f63644b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(io.bidmachine.rendering.internal.f fVar, jc.c cVar) {
            super(2, cVar);
            this.f63644b = fVar;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c cVar) {
            return ((h) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            return new h(this.f63644b, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f63643a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return this.f63644b.j();
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.animation.i$i, reason: collision with other inner class name */
    static final class C0866i extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f63645a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ io.bidmachine.rendering.internal.k f63646b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0866i(io.bidmachine.rendering.internal.k kVar, jc.c cVar) {
            super(2, cVar);
            this.f63646b = kVar;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c cVar) {
            return ((C0866i) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            return new C0866i(this.f63646b, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f63645a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return this.f63646b.c();
        }
    }

    static final class j extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f63647a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ io.bidmachine.rendering.internal.f f63649c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AnimationEventType f63650d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f63651e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Runnable f63652f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Runnable f63653g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(io.bidmachine.rendering.internal.f fVar, AnimationEventType animationEventType, boolean z10, Runnable runnable, Runnable runnable2, jc.c cVar) {
            super(2, cVar);
            this.f63649c = fVar;
            this.f63650d = animationEventType;
            this.f63651e = z10;
            this.f63652f = runnable;
            this.f63653g = runnable2;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c cVar) {
            return ((j) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            return i.this.new j(this.f63649c, this.f63650d, this.f63651e, this.f63652f, this.f63653g, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f63647a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                i iVar = i.this;
                io.bidmachine.rendering.internal.f fVar = this.f63649c;
                this.f63647a = 1;
                obj = iVar.d(fVar, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return kotlin.m.f77947a;
                }
                ResultKt.throwOnFailure(obj);
            }
            View view = (View) obj;
            if (view != null) {
                i iVar2 = i.this;
                AnimationEventType animationEventType = this.f63650d;
                boolean z10 = this.f63651e;
                io.bidmachine.rendering.internal.f fVar2 = this.f63649c;
                Runnable runnable = this.f63652f;
                Runnable runnable2 = this.f63653g;
                boolean zI = fVar2.i();
                this.f63647a = 2;
                if (iVar2.b(view, animationEventType, z10, zI, runnable, runnable2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return kotlin.m.f77947a;
        }
    }

    static final class k extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f63654a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f63655b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f63656c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f63657d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f63658e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f63659f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        /* synthetic */ Object f63660g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f63662i;

        k(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f63660g = obj;
            this.f63662i |= Integer.MIN_VALUE;
            return i.this.b(null, null, false, false, null, null, this);
        }
    }

    static final class l extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f63663a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ io.bidmachine.rendering.internal.f f63665c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(io.bidmachine.rendering.internal.f fVar, jc.c cVar) {
            super(2, cVar);
            this.f63665c = fVar;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c cVar) {
            return ((l) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            return i.this.new l(this.f63665c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f63663a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                i iVar = i.this;
                io.bidmachine.rendering.internal.f fVar = this.f63665c;
                this.f63663a = 1;
                obj = iVar.d(fVar, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return kotlin.m.f77947a;
                }
                ResultKt.throwOnFailure(obj);
            }
            View view = (View) obj;
            if (view != null) {
                i iVar2 = i.this;
                this.f63663a = 2;
                if (iVar2.b(view, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return kotlin.m.f77947a;
        }
    }

    static final class m extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f63666a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ io.bidmachine.rendering.internal.k f63668c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(io.bidmachine.rendering.internal.k kVar, jc.c cVar) {
            super(2, cVar);
            this.f63668c = kVar;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c cVar) {
            return ((m) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            return i.this.new m(this.f63668c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f63666a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                i iVar = i.this;
                io.bidmachine.rendering.internal.k kVar = this.f63668c;
                this.f63666a = 1;
                obj = iVar.e(kVar, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return kotlin.m.f77947a;
                }
                ResultKt.throwOnFailure(obj);
            }
            View view = (View) obj;
            if (view != null) {
                i iVar2 = i.this;
                this.f63666a = 2;
                if (iVar2.b(view, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return kotlin.m.f77947a;
        }
    }

    static final class n extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f63669a;

        n(jc.c cVar) {
            super(2, cVar);
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c cVar) {
            return ((n) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            return i.this.new n(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f63669a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Iterator it = i.this.f63602c.entrySet().iterator();
            while (it.hasNext()) {
                ((io.bidmachine.rendering.internal.animation.c) ((Map.Entry) it.next()).getValue()).a();
            }
            i.this.f63602c.clear();
            return kotlin.m.f77947a;
        }
    }

    public i(s coroutineScope, io.bidmachine.rendering.internal.g coroutineDispatchers) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(coroutineDispatchers, "coroutineDispatchers");
        this.f63600a = coroutineScope;
        this.f63601b = coroutineDispatchers;
        this.f63602c = new ConcurrentHashMap();
    }

    private final Object c(View view, jc.c cVar) {
        return BuildersKt.withContext(this.f63601b.e(), new g(view, null), cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object d(io.bidmachine.rendering.internal.f fVar, jc.c cVar) {
        return BuildersKt.withContext(this.f63601b.e(), new h(fVar, null), cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object e(io.bidmachine.rendering.internal.k kVar, jc.c cVar) {
        return BuildersKt.withContext(this.f63601b.e(), new C0866i(kVar, null), cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b(android.view.View r9, io.bidmachine.rendering.model.AnimationEventType r10, boolean r11, boolean r12, java.lang.Runnable r13, java.lang.Runnable r14, jc.c r15) {
        /*
            r8 = this;
            boolean r0 = r15 instanceof io.bidmachine.rendering.internal.animation.i.k
            if (r0 == 0) goto L13
            r0 = r15
            io.bidmachine.rendering.internal.animation.i$k r0 = (io.bidmachine.rendering.internal.animation.i.k) r0
            int r1 = r0.f63662i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f63662i = r1
            goto L18
        L13:
            io.bidmachine.rendering.internal.animation.i$k r0 = new io.bidmachine.rendering.internal.animation.i$k
            r0.<init>(r15)
        L18:
            java.lang.Object r15 = r0.f63660g
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f63662i
            r3 = 1
            if (r2 == 0) goto L4f
            if (r2 != r3) goto L47
            boolean r11 = r0.f63659f
            java.lang.Object r9 = r0.f63658e
            io.bidmachine.rendering.internal.animation.c r9 = (io.bidmachine.rendering.internal.animation.c) r9
            java.lang.Object r10 = r0.f63657d
            r14 = r10
            java.lang.Runnable r14 = (java.lang.Runnable) r14
            java.lang.Object r10 = r0.f63656c
            r13 = r10
            java.lang.Runnable r13 = (java.lang.Runnable) r13
            java.lang.Object r10 = r0.f63655b
            io.bidmachine.rendering.model.AnimationEventType r10 = (io.bidmachine.rendering.model.AnimationEventType) r10
            java.lang.Object r12 = r0.f63654a
            android.view.View r12 = (android.view.View) r12
            kotlin.ResultKt.throwOnFailure(r15)
            r2 = r9
            r4 = r10
            r7 = r11
            r3 = r12
            r5 = r13
            r6 = r14
            goto L8c
        L47:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L4f:
            kotlin.ResultKt.throwOnFailure(r15)
            java.util.Map r15 = r8.f63602c
            int r2 = r9.getId()
            java.lang.Integer r2 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r2)
            java.lang.Object r15 = r15.get(r2)
            io.bidmachine.rendering.internal.animation.c r15 = (io.bidmachine.rendering.internal.animation.c) r15
            if (r15 != 0) goto L6f
            if (r13 == 0) goto L69
            r13.run()
        L69:
            if (r14 == 0) goto L92
            r14.run()
            goto L92
        L6f:
            if (r12 == 0) goto L86
            r0.f63654a = r9
            r0.f63655b = r10
            r0.f63656c = r13
            r0.f63657d = r14
            r0.f63658e = r15
            r0.f63659f = r11
            r0.f63662i = r3
            java.lang.Object r12 = r8.c(r9, r0)
            if (r12 != r1) goto L86
            return r1
        L86:
            r3 = r9
            r4 = r10
            r7 = r11
            r5 = r13
            r6 = r14
            r2 = r15
        L8c:
            r2.a(r3, r4)
            r2.a(r3, r4, r5, r6, r7)
        L92:
            kotlin.m r9 = kotlin.m.f77947a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.rendering.internal.animation.i.b(android.view.View, io.bidmachine.rendering.model.AnimationEventType, boolean, boolean, java.lang.Runnable, java.lang.Runnable, jc.c):java.lang.Object");
    }

    @Override // io.bidmachine.rendering.internal.animation.b
    public boolean a(int i10) {
        io.bidmachine.rendering.internal.animation.c cVar = (io.bidmachine.rendering.internal.animation.c) this.f63602c.get(Integer.valueOf(i10));
        return cVar != null && cVar.b();
    }

    @Override // io.bidmachine.rendering.internal.animation.b
    public void a(io.bidmachine.rendering.internal.f adElement, boolean z10, AnimationEventType eventType) {
        Intrinsics.checkNotNullParameter(adElement, "adElement");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        BuildersKt__Builders_commonKt.launch$default(this.f63600a, this.f63601b.d(), null, new a(adElement, z10, eventType, null), 2, null);
    }

    @Override // io.bidmachine.rendering.internal.animation.b
    public void a(io.bidmachine.rendering.internal.k adPhase, AnimationEventType eventType) {
        Intrinsics.checkNotNullParameter(adPhase, "adPhase");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        BuildersKt__Builders_commonKt.launch$default(this.f63600a, this.f63601b.d(), null, new b(adPhase, eventType, null), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(android.view.View r5, io.bidmachine.rendering.internal.animation.c r6, io.bidmachine.rendering.model.AnimationEventType r7, boolean r8, jc.c r9) {
        /*
            r4 = this;
            boolean r0 = r9 instanceof io.bidmachine.rendering.internal.animation.i.c
            if (r0 == 0) goto L13
            r0 = r9
            io.bidmachine.rendering.internal.animation.i$c r0 = (io.bidmachine.rendering.internal.animation.i.c) r0
            int r1 = r0.f63617f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f63617f = r1
            goto L18
        L13:
            io.bidmachine.rendering.internal.animation.i$c r0 = new io.bidmachine.rendering.internal.animation.i$c
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f63615d
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f63617f
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r5 = r0.f63614c
            r7 = r5
            io.bidmachine.rendering.model.AnimationEventType r7 = (io.bidmachine.rendering.model.AnimationEventType) r7
            java.lang.Object r5 = r0.f63613b
            r6 = r5
            io.bidmachine.rendering.internal.animation.c r6 = (io.bidmachine.rendering.internal.animation.c) r6
            java.lang.Object r5 = r0.f63612a
            android.view.View r5 = (android.view.View) r5
            kotlin.ResultKt.throwOnFailure(r9)
            goto L60
        L37:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3f:
            kotlin.ResultKt.throwOnFailure(r9)
            java.util.Map r9 = r4.f63602c
            int r2 = r5.getId()
            java.lang.Integer r2 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r2)
            r9.put(r2, r6)
            if (r8 == 0) goto L60
            r0.f63612a = r5
            r0.f63613b = r6
            r0.f63614c = r7
            r0.f63617f = r3
            java.lang.Object r8 = r4.c(r5, r0)
            if (r8 != r1) goto L60
            return r1
        L60:
            r6.a(r5, r7)
            kotlin.m r5 = kotlin.m.f77947a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.rendering.internal.animation.i.a(android.view.View, io.bidmachine.rendering.internal.animation.c, io.bidmachine.rendering.model.AnimationEventType, boolean, jc.c):java.lang.Object");
    }

    @Override // io.bidmachine.rendering.internal.animation.b
    public void b(io.bidmachine.rendering.internal.f adElement, AnimationEventType eventType, boolean z10, Runnable runnable, Runnable runnable2) {
        Intrinsics.checkNotNullParameter(adElement, "adElement");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        BuildersKt__Builders_commonKt.launch$default(this.f63600a, this.f63601b.d(), null, new d(adElement, eventType, z10, runnable, runnable2, null), 2, null);
    }

    public Object b(View view, jc.c cVar) {
        io.bidmachine.rendering.internal.animation.c cVar2 = (io.bidmachine.rendering.internal.animation.c) this.f63602c.remove(Boxing.boxInt(view.getId()));
        if (cVar2 != null) {
            cVar2.a();
        }
        return kotlin.m.f77947a;
    }

    @Override // io.bidmachine.rendering.internal.animation.b
    public void a(io.bidmachine.rendering.internal.f adElement, AnimationEventType eventType, boolean z10, Runnable runnable, Runnable runnable2) {
        Intrinsics.checkNotNullParameter(adElement, "adElement");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        BuildersKt__Builders_commonKt.launch$default(this.f63600a, this.f63601b.d(), null, new j(adElement, eventType, z10, runnable, runnable2, null), 2, null);
    }

    @Override // io.bidmachine.rendering.internal.animation.b
    public void a(io.bidmachine.rendering.internal.k adPhase, AnimationEventType eventType, boolean z10, Runnable runnable, Runnable runnable2) {
        Intrinsics.checkNotNullParameter(adPhase, "adPhase");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        BuildersKt__Builders_commonKt.launch$default(this.f63600a, this.f63601b.d(), null, new e(adPhase, eventType, z10, runnable, runnable2, null), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(android.view.View r9, io.bidmachine.rendering.model.AnimationEventType r10, boolean r11, boolean r12, java.lang.Runnable r13, java.lang.Runnable r14, jc.c r15) {
        /*
            r8 = this;
            boolean r0 = r15 instanceof io.bidmachine.rendering.internal.animation.i.f
            if (r0 == 0) goto L13
            r0 = r15
            io.bidmachine.rendering.internal.animation.i$f r0 = (io.bidmachine.rendering.internal.animation.i.f) r0
            int r1 = r0.f63640i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f63640i = r1
            goto L18
        L13:
            io.bidmachine.rendering.internal.animation.i$f r0 = new io.bidmachine.rendering.internal.animation.i$f
            r0.<init>(r15)
        L18:
            java.lang.Object r15 = r0.f63638g
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f63640i
            r3 = 1
            if (r2 == 0) goto L4f
            if (r2 != r3) goto L47
            boolean r11 = r0.f63637f
            java.lang.Object r9 = r0.f63636e
            io.bidmachine.rendering.internal.animation.c r9 = (io.bidmachine.rendering.internal.animation.c) r9
            java.lang.Object r10 = r0.f63635d
            r14 = r10
            java.lang.Runnable r14 = (java.lang.Runnable) r14
            java.lang.Object r10 = r0.f63634c
            r13 = r10
            java.lang.Runnable r13 = (java.lang.Runnable) r13
            java.lang.Object r10 = r0.f63633b
            io.bidmachine.rendering.model.AnimationEventType r10 = (io.bidmachine.rendering.model.AnimationEventType) r10
            java.lang.Object r12 = r0.f63632a
            android.view.View r12 = (android.view.View) r12
            kotlin.ResultKt.throwOnFailure(r15)
            r2 = r9
            r4 = r10
            r7 = r11
            r3 = r12
            r5 = r13
            r6 = r14
            goto L8c
        L47:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L4f:
            kotlin.ResultKt.throwOnFailure(r15)
            java.util.Map r15 = r8.f63602c
            int r2 = r9.getId()
            java.lang.Integer r2 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r2)
            java.lang.Object r15 = r15.get(r2)
            io.bidmachine.rendering.internal.animation.c r15 = (io.bidmachine.rendering.internal.animation.c) r15
            if (r15 != 0) goto L6f
            if (r13 == 0) goto L69
            r13.run()
        L69:
            if (r14 == 0) goto L8f
            r14.run()
            goto L8f
        L6f:
            if (r12 == 0) goto L86
            r0.f63632a = r9
            r0.f63633b = r10
            r0.f63634c = r13
            r0.f63635d = r14
            r0.f63636e = r15
            r0.f63637f = r11
            r0.f63640i = r3
            java.lang.Object r12 = r8.c(r9, r0)
            if (r12 != r1) goto L86
            return r1
        L86:
            r3 = r9
            r4 = r10
            r7 = r11
            r5 = r13
            r6 = r14
            r2 = r15
        L8c:
            r2.a(r3, r4, r5, r6, r7)
        L8f:
            kotlin.m r9 = kotlin.m.f77947a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.rendering.internal.animation.i.a(android.view.View, io.bidmachine.rendering.model.AnimationEventType, boolean, boolean, java.lang.Runnable, java.lang.Runnable, jc.c):java.lang.Object");
    }

    @Override // io.bidmachine.rendering.internal.animation.b
    public void a(io.bidmachine.rendering.internal.f adElement) {
        Intrinsics.checkNotNullParameter(adElement, "adElement");
        BuildersKt__Builders_commonKt.launch$default(this.f63600a, this.f63601b.d(), null, new l(adElement, null), 2, null);
    }

    @Override // io.bidmachine.rendering.internal.animation.b
    public void a(io.bidmachine.rendering.internal.k adPhase) {
        Intrinsics.checkNotNullParameter(adPhase, "adPhase");
        BuildersKt__Builders_commonKt.launch$default(this.f63600a, this.f63601b.d(), null, new m(adPhase, null), 2, null);
    }

    @Override // io.bidmachine.rendering.internal.animation.b
    public void a() {
        BuildersKt__Builders_commonKt.launch$default(this.f63600a, this.f63601b.d(), null, new n(null), 2, null);
    }
}
