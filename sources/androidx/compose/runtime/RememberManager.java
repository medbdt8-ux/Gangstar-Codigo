package androidx.compose.runtime;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface RememberManager {
    void deactivating(@NotNull ComposeNodeLifecycleCallback composeNodeLifecycleCallback, int i10, int i11, int i12);

    void forgetting(@NotNull RememberObserver rememberObserver, int i10, int i11, int i12);

    void releasing(@NotNull ComposeNodeLifecycleCallback composeNodeLifecycleCallback, int i10, int i11, int i12);

    void remembering(@NotNull RememberObserver rememberObserver);

    void sideEffect(@NotNull oc.a aVar);
}
