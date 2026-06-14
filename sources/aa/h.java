package aa;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.ContextProvider;
import io.bidmachine.RendererConfiguration;

/* JADX INFO: loaded from: classes9.dex */
public abstract class h extends b {
    public abstract void show(@NonNull ContextProvider contextProvider, @NonNull i iVar, @Nullable RendererConfiguration rendererConfiguration) throws Throwable;

    public void onFinished() {
    }

    public void onClosed(boolean z10) {
    }
}
