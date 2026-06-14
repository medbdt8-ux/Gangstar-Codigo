package io.odeeo.internal.k2;

import android.os.Handler;
import android.os.Looper;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class p extends r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f72893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Handler f72894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final kotlin.f f72895c;

    public static final class a extends Lambda implements oc.a {
        public a() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        public final p invoke() {
            return p.this.f72893a ? p.this : new p(true, p.this.f72894b);
        }
    }

    public /* synthetic */ p(boolean z10, Handler handler, int i10, kotlin.jvm.internal.l lVar) {
        this(z10, (i10 & 2) != 0 ? new Handler(Looper.getMainLooper()) : handler);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    /* JADX INFO: renamed from: dispatch */
    public void mo8874dispatch(@NotNull CoroutineContext context, @NotNull Runnable block) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(block, "block");
        if (!isDispatchNeeded(context)) {
            block.run();
        } else {
            if (this.f72894b.post(block)) {
                return;
            }
            this.f72894b.postAtFrontOfQueue(block);
        }
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public boolean isDispatchNeeded(@NotNull CoroutineContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (this.f72893a && Intrinsics.areEqual(Looper.myLooper(), this.f72894b.getLooper())) ? false : true;
    }

    @Override // kotlinx.coroutines.r0
    @NotNull
    public p getImmediate() {
        return (p) this.f72895c.getValue();
    }

    public p(boolean z10, @NotNull Handler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f72893a = z10;
        this.f72894b = handler;
        this.f72895c = kotlin.g.lazy(new a());
    }
}
