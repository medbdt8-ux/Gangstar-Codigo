package io.ktor.network.util;

import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.s;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class Timeout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f69780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f69781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final oc.a f69782c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s f69783d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l f69784e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Job f69785f;

    @NotNull
    volatile /* synthetic */ int isStarted;

    @NotNull
    volatile /* synthetic */ long lastActivityTime;

    public Timeout(@NotNull String name, long j10, @NotNull oc.a clock, @NotNull s scope, @NotNull l onTimeout) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(onTimeout, "onTimeout");
        this.f69780a = name;
        this.f69781b = j10;
        this.f69782c = clock;
        this.f69783d = scope;
        this.f69784e = onTimeout;
        this.lastActivityTime = 0L;
        this.isStarted = 0;
        this.f69785f = a();
    }

    private final Job a() {
        if (this.f69781b == Long.MAX_VALUE) {
            return null;
        }
        s sVar = this.f69783d;
        return BuildersKt__Builders_commonKt.launch$default(sVar, sVar.getCoroutineContext().plus(new CoroutineName("Timeout " + this.f69780a)), null, new Timeout$initTimeoutJob$1(this, null), 2, null);
    }

    public final void finish() {
        Job job = this.f69785f;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    public final void start() {
        this.lastActivityTime = ((Number) this.f69782c.invoke()).longValue();
        this.isStarted = 1;
    }

    public final void stop() {
        this.isStarted = 0;
    }
}
