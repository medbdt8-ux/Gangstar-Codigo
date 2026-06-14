package coil.request;

import java.util.concurrent.CancellationException;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Deferred f5788a;

    public f(@NotNull Deferred deferred) {
        this.f5788a = deferred;
    }

    @Override // coil.request.a
    public void dispose() {
        if (isDisposed()) {
            return;
        }
        Job.DefaultImpls.cancel$default((Job) getJob(), (CancellationException) null, 1, (Object) null);
    }

    @Override // coil.request.a
    @NotNull
    public Deferred getJob() {
        return this.f5788a;
    }

    @Override // coil.request.a
    public boolean isDisposed() {
        return !getJob().isActive();
    }
}
