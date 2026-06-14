package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.ThreadContextElement;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineContext f78957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f78958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ThreadContextElement[] f78959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f78960d;

    public b0(@NotNull CoroutineContext coroutineContext, int i10) {
        this.f78957a = coroutineContext;
        this.f78958b = new Object[i10];
        this.f78959c = new ThreadContextElement[i10];
    }

    public final void append(@NotNull ThreadContextElement threadContextElement, @Nullable Object obj) {
        Object[] objArr = this.f78958b;
        int i10 = this.f78960d;
        objArr[i10] = obj;
        ThreadContextElement[] threadContextElementArr = this.f78959c;
        this.f78960d = i10 + 1;
        Intrinsics.checkNotNull(threadContextElement, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        threadContextElementArr[i10] = threadContextElement;
    }

    public final void restore(@NotNull CoroutineContext coroutineContext) {
        int length = this.f78959c.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i10 = length - 1;
            ThreadContextElement threadContextElement = this.f78959c[length];
            Intrinsics.checkNotNull(threadContextElement);
            threadContextElement.restoreThreadContext(coroutineContext, this.f78958b[length]);
            if (i10 < 0) {
                return;
            } else {
                length = i10;
            }
        }
    }
}
