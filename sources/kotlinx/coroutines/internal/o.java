package kotlinx.coroutines.internal;

import kotlin.KotlinNothingValueException;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Delay;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class o extends r0 implements Delay {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Throwable f78983e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f78984f;

    public /* synthetic */ o(Throwable th, String str, int i10, kotlin.jvm.internal.l lVar) {
        this(th, (i10 & 2) != 0 ? null : str);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Void d() {
        /*
            r4 = this;
            java.lang.Throwable r0 = r4.f78983e
            if (r0 == 0) goto L36
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Module with the Main dispatcher had failed to initialize"
            r0.append(r1)
            java.lang.String r1 = r4.f78984f
            if (r1 == 0) goto L25
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = ". "
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            if (r1 != 0) goto L27
        L25:
            java.lang.String r1 = ""
        L27:
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.Throwable r2 = r4.f78983e
            r1.<init>(r0, r2)
            throw r1
        L36:
            kotlinx.coroutines.internal.MainDispatchersKt.throwMissingMainDispatcherException()
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.o.d():java.lang.Void");
    }

    @Override // kotlinx.coroutines.Delay
    @Nullable
    public Object delay(long j10, @NotNull jc.c<? super kotlin.m> cVar) {
        return Delay.DefaultImpls.delay(this, j10, cVar);
    }

    @Override // kotlinx.coroutines.r0
    @NotNull
    public r0 getImmediate() {
        return this;
    }

    @Override // kotlinx.coroutines.Delay
    @NotNull
    public kotlinx.coroutines.z invokeOnTimeout(long j10, @NotNull Runnable runnable, @NotNull CoroutineContext coroutineContext) {
        d();
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public boolean isDispatchNeeded(@NotNull CoroutineContext coroutineContext) {
        d();
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.coroutines.r0, kotlinx.coroutines.CoroutineDispatcher
    @NotNull
    public CoroutineDispatcher limitedParallelism(int i10, @Nullable String str) {
        d();
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.coroutines.r0, kotlinx.coroutines.CoroutineDispatcher
    @NotNull
    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Dispatchers.Main[missing");
        if (this.f78983e != null) {
            str = ", cause=" + this.f78983e;
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append(']');
        return sb2.toString();
    }

    public o(@Nullable Throwable th, @Nullable String str) {
        this.f78983e = th;
        this.f78984f = str;
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    @NotNull
    /* JADX INFO: renamed from: dispatch, reason: merged with bridge method [inline-methods] */
    public Void mo8874dispatch(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        d();
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.coroutines.Delay
    @NotNull
    /* JADX INFO: renamed from: scheduleResumeAfterDelay, reason: merged with bridge method [inline-methods] */
    public Void mo8875scheduleResumeAfterDelay(long j10, @NotNull CancellableContinuation cancellableContinuation) {
        d();
        throw new KotlinNothingValueException();
    }
}
