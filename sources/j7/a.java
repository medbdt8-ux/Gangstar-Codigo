package j7;

import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import io.bidmachine.core.Logger;

/* JADX INFO: loaded from: classes9.dex */
public interface a extends ea.a {
    @Override // ea.a
    /* synthetic */ void onRun() throws Throwable;

    @Override // ea.a
    @CallSuper
    default void onThrows(@NonNull Throwable th) throws Throwable {
        Logger.w(th);
    }

    @Override // ea.a, java.lang.Runnable
    @CallSuper
    /* bridge */ /* synthetic */ default void run() {
        super.run();
    }
}
