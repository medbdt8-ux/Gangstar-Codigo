package io.odeeo.sdk.displaybanner.listener;

import java.util.concurrent.atomic.AtomicReference;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface DisplayListenerStore {

    public static final class Base implements DisplayListenerStore {

        @NotNull
        private final AtomicReference<DisplayListener> listeners = new AtomicReference<>(null);

        @Override // io.odeeo.sdk.displaybanner.listener.DisplayListenerStore
        @Nullable
        public DisplayListener getListener() {
            return this.listeners.get();
        }

        @Override // io.odeeo.sdk.displaybanner.listener.DisplayListenerStore
        public void setListener(@Nullable DisplayListener displayListener) {
            this.listeners.set(displayListener);
        }
    }

    @Nullable
    DisplayListener getListener();

    void setListener(@Nullable DisplayListener displayListener);
}
