package com.audiomob.sdk.utility;

import android.content.Context;
import androidx.media3.exoplayer.ExoPlayer;
import com.audiomob.sdk.interfaces.utility.IExoPlayerBuilder;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class DefaultExoPlayerBuilderWrapper implements IExoPlayerBuilder {
    @Override // com.audiomob.sdk.interfaces.utility.IExoPlayerBuilder
    @NotNull
    public ExoPlayer build(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ExoPlayer exoPlayerBuild = new ExoPlayer.Builder(context).build();
        Intrinsics.checkNotNullExpressionValue(exoPlayerBuild, "build(...)");
        return exoPlayerBuild;
    }
}
