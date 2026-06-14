package io.bidmachine;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes9.dex */
public class BidTokenTaskManager {

    @Nullable
    private static volatile ia.a instance;

    public static void cancel(@NonNull ia.b bVar) {
        get().cancel(bVar);
    }

    public static void execute(@NonNull Runnable runnable) {
        get().execute(runnable);
    }

    @NonNull
    private static ia.a get() {
        ia.a aVar = instance;
        if (aVar == null) {
            synchronized (ia.a.class) {
                try {
                    aVar = instance;
                    if (aVar == null) {
                        aVar = new ia.a();
                        instance = aVar;
                    }
                } finally {
                }
            }
        }
        return aVar;
    }

    public static void schedule(@NonNull ia.b bVar, long j10, @NonNull TimeUnit timeUnit) {
        get().schedule(bVar, j10, timeUnit);
    }
}
