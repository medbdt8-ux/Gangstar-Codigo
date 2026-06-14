package io.didomi.sdk;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class e9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private Job f65621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f65622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private CompletableDeferred f65623c = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);

    @kotlin.coroutines.jvm.internal.c(c = "io.didomi.sdk.utils.JobStatus$cancel$1", f = "JobStatus.kt", i = {}, l = {36}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f65624a;

        a(jc.c<? super a> cVar) {
            super(2, cVar);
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
            return e9.this.new a(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f65624a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Job jobD = e9.this.d();
                if (jobD != null && jobD.isActive()) {
                    CompletableDeferred completableDeferredC = e9.this.c();
                    this.f65624a = 1;
                    if (completableDeferredC.await(this) == coroutine_suspended) {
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

    public final void a(@Nullable Job job) {
        this.f65621a = job;
        this.f65622b = false;
        this.f65623c = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
    }

    public final boolean b() {
        return this.f65623c.complete(kotlin.m.f77947a);
    }

    @NotNull
    public final CompletableDeferred c() {
        return this.f65623c;
    }

    @Nullable
    public final Job d() {
        return this.f65621a;
    }

    public final boolean e() {
        return this.f65622b;
    }

    public final void a() throws InterruptedException {
        this.f65622b = true;
        BuildersKt__BuildersKt.runBlocking$default(null, new a(null), 1, null);
    }
}
