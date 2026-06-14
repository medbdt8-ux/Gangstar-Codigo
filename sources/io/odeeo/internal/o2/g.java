package io.odeeo.internal.o2;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* JADX INFO: loaded from: classes10.dex */
public class g extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<pl.droidsonroids.gif.a> f73626a;

    public g(pl.droidsonroids.gif.a aVar) {
        super(Looper.getMainLooper());
        this.f73626a = new WeakReference<>(aVar);
    }

    @Override // android.os.Handler
    public void handleMessage(@NonNull Message message) {
        pl.droidsonroids.gif.a aVar = this.f73626a.get();
        if (aVar == null) {
            return;
        }
        if (message.what == -1) {
            aVar.invalidateSelf();
            return;
        }
        Iterator it = aVar.f81632i.iterator();
        while (it.hasNext()) {
            ((a) it.next()).onAnimationCompleted(message.what);
        }
    }
}
