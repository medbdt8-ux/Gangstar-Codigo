package e7;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes9.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f54552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f54553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f54554c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f54555d = 0.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f54556e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f54557f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ViewTreeObserver.OnGlobalLayoutListener f54558g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Runnable f54559h;

    public interface a {
        void onTimerFinish();

        void onTimerTick(float f10, long j10, long j11);
    }

    class b implements ViewTreeObserver.OnGlobalLayoutListener {
        b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            n.this.a();
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            long jMin = n.this.f54557f;
            if (n.this.f54552a.isShown()) {
                jMin = Math.min(n.this.f54556e, jMin + 16);
                n.this.b(jMin);
                n.this.f54553b.onTimerTick((n.this.f54557f * 100.0f) / n.this.f54556e, n.this.f54557f, n.this.f54556e);
            }
            if (jMin >= n.this.f54556e) {
                n.this.f54553b.onTimerFinish();
            } else {
                n.this.f54552a.postDelayed(this, 16L);
            }
        }
    }

    public n(@NonNull View view, @NonNull a aVar) {
        b bVar = new b();
        this.f54558g = bVar;
        this.f54559h = new c();
        this.f54552a = view;
        this.f54553b = aVar;
        view.getViewTreeObserver().addOnGlobalLayoutListener(bVar);
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        boolean zIsShown = this.f54552a.isShown();
        if (this.f54554c == zIsShown) {
            return;
        }
        this.f54554c = zIsShown;
        if (!zIsShown) {
            stop();
        } else if (isTicking()) {
            start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(long j10) {
        this.f54557f = j10;
    }

    public void detach() {
        stop();
        this.f54552a.getViewTreeObserver().removeGlobalOnLayoutListener(this.f54558g);
    }

    public boolean isTicking() {
        long j10 = this.f54556e;
        return j10 != 0 && this.f54557f < j10;
    }

    public void setTime(float f10) {
        if (this.f54555d == f10) {
            return;
        }
        this.f54555d = f10;
        this.f54556e = (long) (f10 * 1000.0f);
        start();
    }

    public void start() {
        if (!this.f54552a.isShown() || this.f54556e == 0) {
            return;
        }
        this.f54552a.postDelayed(this.f54559h, 16L);
    }

    public void stop() {
        this.f54552a.removeCallbacks(this.f54559h);
    }
}
