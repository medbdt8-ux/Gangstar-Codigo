package t4;

import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes7.dex */
public class d implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ViewTreeObserver.OnGlobalLayoutListener f82605a;

    public d(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        this.f82605a = onGlobalLayoutListener;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        try {
            this.f82605a.onGlobalLayout();
        } catch (Exception unused) {
        }
    }
}
