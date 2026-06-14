package androidx.work;

import androidx.lifecycle.LiveData;
import androidx.work.Operation;
import com.google.common.util.concurrent.k0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
final class OperationImpl implements Operation {

    @NotNull
    private final k0 future;

    @NotNull
    private final LiveData<Operation.State> state;

    public OperationImpl(@NotNull LiveData<Operation.State> state, @NotNull k0 future) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(future, "future");
        this.state = state;
        this.future = future;
    }

    @Override // androidx.work.Operation
    @NotNull
    public k0 getResult() {
        return this.future;
    }

    @Override // androidx.work.Operation
    @NotNull
    public LiveData<Operation.State> getState() {
        return this.state;
    }
}
