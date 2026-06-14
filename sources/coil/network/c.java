package coil.network;

import androidx.annotation.MainThread;

/* JADX INFO: loaded from: classes3.dex */
public interface c {

    public interface a {
        @MainThread
        void onConnectivityChange(boolean z10);
    }

    boolean isOnline();

    void shutdown();
}
