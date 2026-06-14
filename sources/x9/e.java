package x9;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes9.dex */
public class e extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Handler f83270a = new Handler(Looper.getMainLooper());

    @Override // x9.c
    protected Handler b() {
        return f83270a;
    }

    @Override // x9.c, x9.a, x9.d
    public /* bridge */ /* synthetic */ void schedule(@NonNull Runnable runnable, long j10) {
        super.schedule(runnable, j10);
    }
}
