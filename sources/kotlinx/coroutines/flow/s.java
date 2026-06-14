package kotlinx.coroutines.flow;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f78896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f78897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BufferOverflow f78898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CoroutineContext f78899d;

    public s(@NotNull e eVar, int i10, @NotNull BufferOverflow bufferOverflow, @NotNull CoroutineContext coroutineContext) {
        this.f78896a = eVar;
        this.f78897b = i10;
        this.f78898c = bufferOverflow;
        this.f78899d = coroutineContext;
    }
}
