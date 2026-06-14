package tc;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.Delay;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.t0;
import kotlinx.coroutines.z;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class d extends e implements Delay {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Handler f82683e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f82684f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f82685g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final d f82686h;

    private d(Handler handler, String str, boolean z10) {
        super(null);
        this.f82683e = handler;
        this.f82684f = str;
        this.f82685g = z10;
        this.f82686h = z10 ? this : new d(handler, str, true);
    }

    private final void d(CoroutineContext coroutineContext, Runnable runnable) {
        JobKt.cancel(coroutineContext, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        Dispatchers.getIO().mo8874dispatch(coroutineContext, runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(d dVar, Runnable runnable) {
        dVar.f82683e.removeCallbacks(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(CancellableContinuation cancellableContinuation, d dVar) {
        cancellableContinuation.resumeUndispatched(dVar, m.f77947a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m g(d dVar, Runnable runnable, Throwable th) {
        dVar.f82683e.removeCallbacks(runnable);
        return m.f77947a;
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    /* JADX INFO: renamed from: dispatch */
    public void mo8874dispatch(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        if (this.f82683e.post(runnable)) {
            return;
        }
        d(coroutineContext, runnable);
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (dVar.f82683e == this.f82683e && dVar.f82685g == this.f82685g) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return System.identityHashCode(this.f82683e) ^ (this.f82685g ? 1231 : 1237);
    }

    @Override // tc.e, kotlinx.coroutines.Delay
    @NotNull
    public z invokeOnTimeout(long j10, @NotNull final Runnable runnable, @NotNull CoroutineContext coroutineContext) {
        if (this.f82683e.postDelayed(runnable, kotlin.ranges.m.coerceAtMost(j10, 4611686018427387903L))) {
            return new z() { // from class: tc.a
                @Override // kotlinx.coroutines.z
                public final void dispose() {
                    d.e(this.f82677a, runnable);
                }
            };
        }
        d(coroutineContext, runnable);
        return t0.f79141a;
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public boolean isDispatchNeeded(@NotNull CoroutineContext coroutineContext) {
        return (this.f82685g && Intrinsics.areEqual(Looper.myLooper(), this.f82683e.getLooper())) ? false : true;
    }

    @Override // tc.e, kotlinx.coroutines.Delay
    /* JADX INFO: renamed from: scheduleResumeAfterDelay */
    public void mo8875scheduleResumeAfterDelay(long j10, @NotNull final CancellableContinuation cancellableContinuation) {
        final Runnable runnable = new Runnable() { // from class: tc.b
            @Override // java.lang.Runnable
            public final void run() {
                d.f(cancellableContinuation, this);
            }
        };
        if (this.f82683e.postDelayed(runnable, kotlin.ranges.m.coerceAtMost(j10, 4611686018427387903L))) {
            cancellableContinuation.invokeOnCancellation(new l() { // from class: tc.c
                @Override // oc.l
                public final Object invoke(Object obj) {
                    return d.g(this.f82681a, runnable, (Throwable) obj);
                }
            });
        } else {
            d(cancellableContinuation.getContext(), runnable);
        }
    }

    @Override // kotlinx.coroutines.r0, kotlinx.coroutines.CoroutineDispatcher
    @NotNull
    public String toString() {
        String stringInternalImpl = toStringInternalImpl();
        if (stringInternalImpl != null) {
            return stringInternalImpl;
        }
        String string = this.f82684f;
        if (string == null) {
            string = this.f82683e.toString();
        }
        if (!this.f82685g) {
            return string;
        }
        return string + ".immediate";
    }

    @Override // tc.e, kotlinx.coroutines.r0
    @NotNull
    public d getImmediate() {
        return this.f82686h;
    }

    public /* synthetic */ d(Handler handler, String str, int i10, kotlin.jvm.internal.l lVar) {
        this(handler, (i10 & 2) != 0 ? null : str);
    }

    public d(@NotNull Handler handler, @Nullable String str) {
        this(handler, str, false);
    }
}
