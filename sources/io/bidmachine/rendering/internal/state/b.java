package io.bidmachine.rendering.internal.state;

import io.bidmachine.rendering.internal.g;
import io.bidmachine.rendering.internal.state.a;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.s;

/* JADX INFO: loaded from: classes9.dex */
public final class b implements s, a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f64365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CoroutineContext f64366b;

    public b(a adState, g coroutineDispatchers) {
        Intrinsics.checkNotNullParameter(adState, "adState");
        Intrinsics.checkNotNullParameter(coroutineDispatchers, "coroutineDispatchers");
        this.f64365a = adState;
        this.f64366b = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(coroutineDispatchers.e());
        if (adState.h()) {
            CoroutineScopeKt.cancel$default(this, null, 1, null);
        } else {
            adState.a(this);
        }
    }

    @Override // io.bidmachine.rendering.internal.state.a.b
    public void a(a source, a.EnumC0888a event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == a.EnumC0888a.Destroyed && Intrinsics.areEqual(this.f64365a, source)) {
            CoroutineScopeKt.cancel$default(this, null, 1, null);
            source.b(this);
        }
    }

    @Override // kotlinx.coroutines.s
    public CoroutineContext getCoroutineContext() {
        return this.f64366b;
    }
}
