package ea;

import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes9.dex */
public interface a extends Runnable {
    void onRun() throws Throwable;

    void onThrows(@NonNull Throwable th) throws Throwable;

    @Override // java.lang.Runnable
    @CallSuper
    default void run() {
        try {
            onRun();
        } catch (Throwable th) {
            try {
                onThrows(th);
            } catch (Throwable unused) {
            }
        }
    }
}
