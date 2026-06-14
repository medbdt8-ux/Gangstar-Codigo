package coil.request;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class BaseRequestDelegate extends RequestDelegate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Lifecycle f5638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Job f5639b;

    public BaseRequestDelegate(@NotNull Lifecycle lifecycle, @NotNull Job job) {
        super(null);
        this.f5638a = lifecycle;
        this.f5639b = job;
    }

    @Override // coil.request.RequestDelegate
    public void complete() {
        this.f5638a.removeObserver(this);
    }

    @Override // coil.request.RequestDelegate
    public void dispose() {
        Job.DefaultImpls.cancel$default(this.f5639b, (CancellationException) null, 1, (Object) null);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onDestroy(@NotNull LifecycleOwner lifecycleOwner) {
        dispose();
    }

    @Override // coil.request.RequestDelegate
    public void start() {
        this.f5638a.addObserver(this);
    }
}
