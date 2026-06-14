package io.bidmachine;

import androidx.annotation.NonNull;
import io.bidmachine.core.NetworkRequest;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
class NetworkRequestManager {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile NetworkRequestManager f55441c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f55442a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Map f55443b = new HashMap();

    NetworkRequestManager() {
    }

    @NonNull
    public static NetworkRequestManager get() {
        NetworkRequestManager networkRequestManager = f55441c;
        if (networkRequestManager == null) {
            synchronized (NetworkRequestManager.class) {
                try {
                    networkRequestManager = f55441c;
                    if (networkRequestManager == null) {
                        networkRequestManager = new NetworkRequestManager();
                        f55441c = networkRequestManager;
                    }
                } finally {
                }
            }
        }
        return networkRequestManager;
    }

    public void add(@NonNull String str, @NonNull NetworkRequest networkRequest) {
        synchronized (this.f55442a) {
            this.f55443b.put(str, networkRequest);
        }
    }

    public boolean contains(@NonNull String str) {
        boolean zContainsKey;
        synchronized (this.f55442a) {
            zContainsKey = this.f55443b.containsKey(str);
        }
        return zContainsKey;
    }

    public NetworkRequest remove(@NonNull String str) {
        NetworkRequest networkRequest;
        synchronized (this.f55442a) {
            networkRequest = (NetworkRequest) this.f55443b.remove(str);
        }
        return networkRequest;
    }
}
