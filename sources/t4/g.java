package t4;

import android.view.MotionEvent;
import android.view.View;
import com.helpshift.log.HSLogger;

/* JADX INFO: loaded from: classes7.dex */
public class g implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View.OnTouchListener f82609a;

    public g(View.OnTouchListener onTouchListener) {
        this.f82609a = onTouchListener;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        try {
            return this.f82609a.onTouch(view, motionEvent);
        } catch (Exception e10) {
            HSLogger.e("SafeWrapTouchListener", "Error on touch click listener", e10);
            return false;
        }
    }
}
