package androidx.compose.runtime.tooling;

import androidx.compose.runtime.ExperimentalComposeRuntimeApi;
import androidx.compose.runtime.RecomposeScope;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@ExperimentalComposeRuntimeApi
public interface RecomposeScopeObserver {
    void onBeginScopeComposition(@NotNull RecomposeScope recomposeScope);

    void onEndScopeComposition(@NotNull RecomposeScope recomposeScope);

    void onScopeDisposed(@NotNull RecomposeScope recomposeScope);
}
