package h2;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes5.dex */
public class b implements a {
    @Override // h2.a
    public long getTime() {
        return SystemClock.elapsedRealtime();
    }
}
