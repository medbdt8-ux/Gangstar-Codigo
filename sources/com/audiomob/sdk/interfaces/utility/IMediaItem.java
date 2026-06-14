package com.audiomob.sdk.interfaces.utility;

import androidx.media3.common.MediaItem;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface IMediaItem {
    @NotNull
    MediaItem fromUri(@NotNull String str);

    @NotNull
    MediaItem fromUriWithDuration(@NotNull String str, long j10);
}
