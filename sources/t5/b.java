package t5;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes8.dex */
public class b implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    a f82610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    View.OnTouchListener f82611b;

    public b(a aVar, View.OnTouchListener onTouchListener) {
        this.f82610a = aVar;
        this.f82611b = onTouchListener;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        View.OnTouchListener onTouchListener = this.f82611b;
        boolean zOnTouch = onTouchListener != null ? onTouchListener.onTouch(view, motionEvent) : false;
        a aVar = this.f82610a;
        if (aVar != null) {
            aVar.onTouch(view, motionEvent);
        }
        return zOnTouch;
    }
}
