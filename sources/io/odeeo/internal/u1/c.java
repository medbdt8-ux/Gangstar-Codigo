package io.odeeo.internal.u1;

import android.view.View;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface c extends io.odeeo.internal.d1.d {
    @Override // io.odeeo.internal.d1.d
    /* synthetic */ void addFriendlyObstruction(@NotNull io.odeeo.internal.d1.a aVar);

    void destroyAd();

    @NotNull
    kotlinx.coroutines.flow.e getEvents();

    @NotNull
    View getView();

    @Override // io.odeeo.internal.d1.d
    /* synthetic */ void registerAdView(@NotNull io.odeeo.internal.d1.a aVar);

    void removeAd();

    void showAd(@NotNull io.odeeo.internal.p1.a aVar, @NotNull io.odeeo.internal.p1.b bVar);
}
