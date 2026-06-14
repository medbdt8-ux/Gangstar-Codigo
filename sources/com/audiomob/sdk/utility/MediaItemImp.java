package com.audiomob.sdk.utility;

import androidx.media3.common.MediaItem;
import com.audiomob.sdk.interfaces.utility.IMediaItem;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class MediaItemImp implements IMediaItem {
    @Override // com.audiomob.sdk.interfaces.utility.IMediaItem
    @NotNull
    public MediaItem fromUri(@NotNull String uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        MediaItem mediaItemFromUri = MediaItem.fromUri(uri);
        Intrinsics.checkNotNullExpressionValue(mediaItemFromUri, "fromUri(...)");
        return mediaItemFromUri;
    }

    @Override // com.audiomob.sdk.interfaces.utility.IMediaItem
    @NotNull
    public MediaItem fromUriWithDuration(@NotNull String uri, long j10) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        MediaItem mediaItemBuild = new MediaItem.Builder().setUri(uri).setClippingConfiguration(new MediaItem.ClippingConfiguration.Builder().setEndPositionMs(j10).build()).build();
        Intrinsics.checkNotNullExpressionValue(mediaItemBuild, "build(...)");
        return mediaItemBuild;
    }
}
