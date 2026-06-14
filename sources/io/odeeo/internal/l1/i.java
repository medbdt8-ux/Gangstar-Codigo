package io.odeeo.internal.l1;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface i {

    public static final class a implements i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final AtomicReference<String> f73005a = new AtomicReference<>(null);

        @Override // io.odeeo.internal.l1.i
        public void clear() {
            this.f73005a.set(null);
        }

        @Override // io.odeeo.internal.l1.i
        @Nullable
        public String getCustomTag() {
            return this.f73005a.get();
        }

        @Override // io.odeeo.internal.l1.i
        public void setCustomTag(@NotNull String tag) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            this.f73005a.set(tag);
        }
    }

    void clear();

    @Nullable
    String getCustomTag();

    void setCustomTag(@NotNull String str);
}
