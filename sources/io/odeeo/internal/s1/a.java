package io.odeeo.internal.s1;

import io.odeeo.sdk.OdeeoSDK;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.s;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class a implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final CompletableJob f74998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final CoroutineExceptionHandler f74999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final CoroutineContext f75000c;

    /* JADX INFO: renamed from: io.odeeo.internal.s1.a$a, reason: collision with other inner class name */
    public static final class C1011a extends kotlin.coroutines.a implements CoroutineExceptionHandler {
        public C1011a(CoroutineExceptionHandler.a aVar) {
            super(aVar);
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(@NotNull CoroutineContext coroutineContext, @NotNull Throwable th) {
        }
    }

    public a() {
        CompletableJob completableJobSupervisorJob$default = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        this.f74998a = completableJobSupervisorJob$default;
        C1011a c1011a = new C1011a(CoroutineExceptionHandler.P8);
        this.f74999b = c1011a;
        this.f75000c = OdeeoSDK.INSTANCE.getODEEO_MAIN_THREAD_DISPATCHER$odeeoSdk_release().plus(completableJobSupervisorJob$default).plus(c1011a);
    }

    @Override // kotlinx.coroutines.s
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.f75000c;
    }
}
