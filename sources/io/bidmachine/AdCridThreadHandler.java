package io.bidmachine;

import io.bidmachine.core.Logger;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class AdCridThreadHandler {

    @NotNull
    private final String name;

    @NotNull
    private final Runnable runnable;

    @NotNull
    private final ea.b tag;

    @Nullable
    private Thread thread;

    public AdCridThreadHandler(@NotNull String crid) {
        Intrinsics.checkNotNullParameter(crid, "crid");
        this.tag = new ea.b("AdCridThreadManager");
        String str = "io.bidmachine.crid." + crid;
        this.name = str;
        Runnable runnable = new Runnable() { // from class: io.bidmachine.a
            @Override // java.lang.Runnable
            public final void run() {
                AdCridThreadHandler.runnable$lambda$0(this.f55456a);
            }
        };
        this.runnable = runnable;
        Thread thread = new Thread(runnable, str);
        thread.start();
        this.thread = thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runnable$lambda$0(AdCridThreadHandler this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Thread threadCurrentThread = Thread.currentThread();
        try {
            Logger.d(this$0.tag, this$0.name + " started");
            Thread.sleep(Long.MAX_VALUE);
        } catch (InterruptedException unused) {
            threadCurrentThread.interrupt();
        }
    }

    public final void destroy() {
        Thread thread = this.thread;
        if (thread != null) {
            thread.interrupt();
        }
        this.thread = null;
        Logger.d(this.tag, this.name + " stopped");
    }
}
