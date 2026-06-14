package io.didomi.sdk;

import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class g7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private Job f65831a;

    @kotlin.coroutines.jvm.internal.c(c = "io.didomi.sdk.ui.FragmentDismissHelper$registerForNoticeState$$inlined$launchAndCollectIn$default$1", f = "FragmentDismissHelper.kt", i = {}, l = {23}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f65832a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ LifecycleOwner f65833b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Lifecycle.State f65834c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.e f65835d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ DialogFragment f65836e;

        /* JADX INFO: renamed from: io.didomi.sdk.g7$a$a, reason: collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "io.didomi.sdk.ui.FragmentDismissHelper$registerForNoticeState$$inlined$launchAndCollectIn$default$1$1", f = "FragmentDismissHelper.kt", i = {}, l = {24}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0898a extends SuspendLambda implements oc.p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f65837a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f65838b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.e f65839c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ DialogFragment f65840d;

            /* JADX INFO: renamed from: io.didomi.sdk.g7$a$a$a, reason: collision with other inner class name */
            public static final class C0899a<T> implements kotlinx.coroutines.flow.f {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ kotlinx.coroutines.s f65841a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ DialogFragment f65842b;

                public C0899a(kotlinx.coroutines.s sVar, DialogFragment dialogFragment) {
                    this.f65842b = dialogFragment;
                    this.f65841a = sVar;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlinx.coroutines.flow.f
                @Nullable
                public final Object emit(T t10, @NotNull jc.c<? super kotlin.m> cVar) {
                    if (!((Boolean) t10).booleanValue()) {
                        this.f65842b.dismiss();
                    }
                    return kotlin.m.f77947a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0898a(kotlinx.coroutines.flow.e eVar, jc.c cVar, DialogFragment dialogFragment) {
                super(2, cVar);
                this.f65839c = eVar;
                this.f65840d = dialogFragment;
            }

            @Override // oc.p
            @Nullable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
                return ((C0898a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
                C0898a c0898a = new C0898a(this.f65839c, cVar, this.f65840d);
                c0898a.f65838b = obj;
                return c0898a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                int i10 = this.f65837a;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.s sVar = (kotlinx.coroutines.s) this.f65838b;
                    kotlinx.coroutines.flow.e eVar = this.f65839c;
                    C0899a c0899a = new C0899a(sVar, this.f65840d);
                    this.f65837a = 1;
                    if (eVar.collect(c0899a, this) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(LifecycleOwner lifecycleOwner, Lifecycle.State state, kotlinx.coroutines.flow.e eVar, jc.c cVar, DialogFragment dialogFragment) {
            super(2, cVar);
            this.f65833b = lifecycleOwner;
            this.f65834c = state;
            this.f65835d = eVar;
            this.f65836e = dialogFragment;
        }

        @Override // oc.p
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return new a(this.f65833b, this.f65834c, this.f65835d, cVar, this.f65836e);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f65832a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                LifecycleOwner lifecycleOwner = this.f65833b;
                Lifecycle.State state = this.f65834c;
                C0898a c0898a = new C0898a(this.f65835d, null, this.f65836e);
                this.f65832a = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c0898a, this) == coroutine_suspended) {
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

    @kotlin.coroutines.jvm.internal.c(c = "io.didomi.sdk.ui.FragmentDismissHelper$registerForPreferencesState$$inlined$launchAndCollectIn$default$1", f = "FragmentDismissHelper.kt", i = {}, l = {23}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f65843a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ LifecycleOwner f65844b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Lifecycle.State f65845c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.e f65846d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ DialogFragment f65847e;

        @kotlin.coroutines.jvm.internal.c(c = "io.didomi.sdk.ui.FragmentDismissHelper$registerForPreferencesState$$inlined$launchAndCollectIn$default$1$1", f = "FragmentDismissHelper.kt", i = {}, l = {24}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements oc.p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f65848a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f65849b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.e f65850c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ DialogFragment f65851d;

            /* JADX INFO: renamed from: io.didomi.sdk.g7$b$a$a, reason: collision with other inner class name */
            public static final class C0900a<T> implements kotlinx.coroutines.flow.f {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ kotlinx.coroutines.s f65852a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ DialogFragment f65853b;

                public C0900a(kotlinx.coroutines.s sVar, DialogFragment dialogFragment) {
                    this.f65853b = dialogFragment;
                    this.f65852a = sVar;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlinx.coroutines.flow.f
                @Nullable
                public final Object emit(T t10, @NotNull jc.c<? super kotlin.m> cVar) {
                    if (!((Boolean) t10).booleanValue()) {
                        this.f65853b.dismiss();
                    }
                    return kotlin.m.f77947a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(kotlinx.coroutines.flow.e eVar, jc.c cVar, DialogFragment dialogFragment) {
                super(2, cVar);
                this.f65850c = eVar;
                this.f65851d = dialogFragment;
            }

            @Override // oc.p
            @Nullable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
                return ((a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
                a aVar = new a(this.f65850c, cVar, this.f65851d);
                aVar.f65849b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                int i10 = this.f65848a;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.s sVar = (kotlinx.coroutines.s) this.f65849b;
                    kotlinx.coroutines.flow.e eVar = this.f65850c;
                    C0900a c0900a = new C0900a(sVar, this.f65851d);
                    this.f65848a = 1;
                    if (eVar.collect(c0900a, this) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(LifecycleOwner lifecycleOwner, Lifecycle.State state, kotlinx.coroutines.flow.e eVar, jc.c cVar, DialogFragment dialogFragment) {
            super(2, cVar);
            this.f65844b = lifecycleOwner;
            this.f65845c = state;
            this.f65846d = eVar;
            this.f65847e = dialogFragment;
        }

        @Override // oc.p
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((b) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return new b(this.f65844b, this.f65845c, this.f65846d, cVar, this.f65847e);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f65843a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                LifecycleOwner lifecycleOwner = this.f65844b;
                Lifecycle.State state = this.f65845c;
                a aVar = new a(this.f65846d, null, this.f65847e);
                this.f65843a = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, aVar, this) == coroutine_suspended) {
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

    public final void a(@NotNull DialogFragment fragment, @NotNull uk uiProvider) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(uiProvider, "uiProvider");
        kotlinx.coroutines.flow.u uVarC = uiProvider.c();
        LifecycleOwner viewLifecycleOwner = fragment.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        this.f65831a = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new a(viewLifecycleOwner, Lifecycle.State.RESUMED, uVarC, null, fragment), 3, null);
    }

    public final void b(@NotNull DialogFragment fragment, @NotNull uk uiProvider) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(uiProvider, "uiProvider");
        kotlinx.coroutines.flow.u uVarF = uiProvider.f();
        LifecycleOwner viewLifecycleOwner = fragment.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        this.f65831a = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new b(viewLifecycleOwner, Lifecycle.State.RESUMED, uVarF, null, fragment), 3, null);
    }

    public final void a() {
        Job job = this.f65831a;
        if (job != null) {
            job.cancel((CancellationException) null);
        }
        this.f65831a = null;
    }
}
