package ia;

import androidx.annotation.NonNull;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes9.dex */
public interface c {
    void cancel(@NonNull b bVar);

    void execute(@NonNull Runnable runnable);

    default void schedule(@NonNull b bVar, long j10) {
        schedule(bVar, j10, TimeUnit.MILLISECONDS);
    }

    void schedule(@NonNull b bVar, long j10, @NonNull TimeUnit timeUnit);
}
