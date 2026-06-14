package com.moloco.sdk.acm.services;

import androidx.annotation.VisibleForTesting;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ProcessLifecycleOwner;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.m;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements com.moloco.sdk.acm.services.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f47845d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lifecycle f47846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ApplicationLifecycleObserver f47847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AtomicBoolean f47848c;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        public a() {
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.acm.services.ApplicationLifecycleTrackerImpl$startObserving$2", f = "ApplicationLifecycleTracker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47849a;

        public b(jc.c<? super b> cVar) {
            super(2, cVar);
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super m> cVar) {
            return ((b) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<m> create(Object obj, jc.c<?> cVar) {
            return c.this.new b(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f47849a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (c.this.f47848c.compareAndSet(false, true)) {
                e.a(e.f47853a, "ApplicationLifecycleTrackerServiceImpl", "Start observing application lifecycle events", false, 4, null);
                c.this.f47846a.addObserver(c.this.f47847b);
            }
            return m.f77947a;
        }
    }

    public c(@NotNull Lifecycle lifecycle, @NotNull ApplicationLifecycleObserver bgListener) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(bgListener, "bgListener");
        this.f47846a = lifecycle;
        this.f47847b = bgListener;
        this.f47848c = new AtomicBoolean(false);
    }

    @Override // com.moloco.sdk.acm.services.b
    @Nullable
    public Object a(@NotNull jc.c<? super m> cVar) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new b(null), cVar);
        return objWithContext == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWithContext : m.f77947a;
    }

    @VisibleForTesting
    public final void a() {
        this.f47847b.onStop(ProcessLifecycleOwner.Companion.get());
    }
}
