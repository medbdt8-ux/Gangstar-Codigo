package io.bidmachine.media3.exoplayer.util;

import io.bidmachine.media3.common.util.h;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes9.dex */
public interface ReleasableExecutor extends Executor {

    class a implements ReleasableExecutor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Executor f61081a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ h f61082b;

        a(Executor executor, h hVar) {
            this.f61081a = executor;
            this.f61082b = hVar;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f61081a.execute(runnable);
        }

        @Override // io.bidmachine.media3.exoplayer.util.ReleasableExecutor
        public void release() {
            this.f61082b.accept(this.f61081a);
        }
    }

    static <T extends Executor> ReleasableExecutor from(T t10, h hVar) {
        return new a(t10, hVar);
    }

    void release();
}
