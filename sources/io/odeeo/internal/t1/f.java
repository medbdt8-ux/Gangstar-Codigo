package io.odeeo.internal.t1;

import android.view.View;
import io.odeeo.internal.t1.e;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.s;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface f {

    public static final class a implements f {
        @Override // io.odeeo.internal.t1.f
        @NotNull
        public e create(@NotNull View view, @NotNull e.b listener, @NotNull s scope, @NotNull io.odeeo.internal.p1.b trackingData) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(listener, "listener");
            Intrinsics.checkNotNullParameter(scope, "scope");
            Intrinsics.checkNotNullParameter(trackingData, "trackingData");
            return new e.a(view, listener, scope, trackingData, null, 0.0f, 0L, null, 240, null);
        }
    }

    @NotNull
    e create(@NotNull View view, @NotNull e.b bVar, @NotNull s sVar, @NotNull io.odeeo.internal.p1.b bVar2);
}
