package com.audiomob.sdk.managers;

import android.content.Context;
import androidx.media3.common.Player;
import androidx.media3.ui.PlayerView;
import com.audiomob.sdk.interfaces.managers.IExoPlayerView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class ExoPlayerView implements IExoPlayerView {

    @NotNull
    private final PlayerView playerView;

    public ExoPlayerView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.playerView = new PlayerView(context);
    }

    @Override // com.audiomob.sdk.interfaces.managers.IExoPlayerView
    public void setPlayer(@NotNull Player player) {
        Intrinsics.checkNotNullParameter(player, "player");
        this.playerView.setPlayer(player);
    }
}
