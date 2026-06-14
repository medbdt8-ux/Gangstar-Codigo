package coil.request;

import androidx.annotation.MainThread;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import coil.ImageLoader;
import coil.target.ViewTarget;
import coil.util.Lifecycles;
import coil.util.Utils;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class ViewTargetRequestDelegate extends RequestDelegate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImageLoader f5775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ImageRequest f5776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ViewTarget f5777c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Lifecycle f5778e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Job f5779f;

    public ViewTargetRequestDelegate(@NotNull ImageLoader imageLoader, @NotNull ImageRequest imageRequest, @NotNull ViewTarget viewTarget, @NotNull Lifecycle lifecycle, @NotNull Job job) {
        super(null);
        this.f5775a = imageLoader;
        this.f5776b = imageRequest;
        this.f5777c = viewTarget;
        this.f5778e = lifecycle;
        this.f5779f = job;
    }

    @Override // coil.request.RequestDelegate
    public void assertActive() {
        if (this.f5777c.getView().isAttachedToWindow()) {
            return;
        }
        Utils.getRequestManager(this.f5777c.getView()).setRequest(this);
        throw new CancellationException("'ViewTarget.view' must be attached to a window.");
    }

    @Override // coil.request.RequestDelegate
    public void dispose() {
        Job.DefaultImpls.cancel$default(this.f5779f, (CancellationException) null, 1, (Object) null);
        ViewTarget viewTarget = this.f5777c;
        if (viewTarget instanceof LifecycleObserver) {
            this.f5778e.removeObserver((LifecycleObserver) viewTarget);
        }
        this.f5778e.removeObserver(this);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onDestroy(@NotNull LifecycleOwner lifecycleOwner) {
        Utils.getRequestManager(this.f5777c.getView()).dispose();
    }

    @MainThread
    public final void restart() {
        this.f5775a.enqueue(this.f5776b);
    }

    @Override // coil.request.RequestDelegate
    public void start() {
        this.f5778e.addObserver(this);
        ViewTarget viewTarget = this.f5777c;
        if (viewTarget instanceof LifecycleObserver) {
            Lifecycles.removeAndAddObserver(this.f5778e, (LifecycleObserver) viewTarget);
        }
        Utils.getRequestManager(this.f5777c.getView()).setRequest(this);
    }
}
