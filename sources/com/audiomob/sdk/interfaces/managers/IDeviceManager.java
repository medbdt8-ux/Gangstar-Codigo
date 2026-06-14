package com.audiomob.sdk.interfaces.managers;

import android.media.AudioManager;
import java.util.List;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface IDeviceManager {
    void abandonAudioFocus(@Nullable AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener);

    @NotNull
    List<l> getOnCurrentVolumeUpdated();

    void onAudioFocusChange(int i10);

    void requestAudioFocus(@Nullable AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener);

    void setOnCurrentVolumeUpdated(@NotNull List<l> list);

    void updateVolumeParameters();
}
