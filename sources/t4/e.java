package t4;

import android.view.View;
import com.helpshift.log.HSLogger;

/* JADX INFO: loaded from: classes7.dex */
public class e implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View.OnClickListener f82606a;

    public e(View.OnClickListener onClickListener) {
        this.f82606a = onClickListener;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        try {
            this.f82606a.onClick(view);
        } catch (Exception e10) {
            HSLogger.e("SafeWrapClickListener", "Error handling click", e10);
        }
    }
}
