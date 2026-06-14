package io.bidmachine;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes9.dex */
class CommonBackgroundTaskManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile ia.c f55411a;

    @NonNull
    public static ia.c get() {
        ia.c aVar = f55411a;
        if (aVar == null) {
            synchronized (CommonBackgroundTaskManager.class) {
                try {
                    aVar = f55411a;
                    if (aVar == null) {
                        aVar = new ia.a();
                        f55411a = aVar;
                    }
                } finally {
                }
            }
        }
        return aVar;
    }
}
