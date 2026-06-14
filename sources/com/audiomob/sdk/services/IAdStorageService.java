package com.audiomob.sdk.services;

import com.audiomob.sdk.data.models.InternalAudioAd;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface IAdStorageService {
    boolean cachedAdSequenceExists(@NotNull String str);

    boolean exists(@NotNull String str);

    @Nullable
    List<InternalAudioAd> getCachedAdSequence(@NotNull String str);

    @NotNull
    Map<String, List<InternalAudioAd>> getCachedAdSequences();

    void setCachedAdUnits(@NotNull List<String> list);

    void updateCachedAdUnit(@NotNull String str, @NotNull List<InternalAudioAd> list);
}
