package coil.request;

import android.view.View;
import coil.util.Utils;
import kotlinx.coroutines.Deferred;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f5792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Deferred f5793b;

    public h(@NotNull View view, @NotNull Deferred deferred) {
        this.f5792a = view;
        this.f5793b = deferred;
    }

    @Override // coil.request.a
    public void dispose() {
        if (isDisposed()) {
            return;
        }
        Utils.getRequestManager(this.f5792a).dispose();
    }

    @Override // coil.request.a
    @NotNull
    public Deferred getJob() {
        return this.f5793b;
    }

    @Override // coil.request.a
    public boolean isDisposed() {
        return Utils.getRequestManager(this.f5792a).isDisposed(this);
    }

    public void setJob(@NotNull Deferred deferred) {
        this.f5793b = deferred;
    }
}
