package io.bidmachine.iab.vast;

import androidx.annotation.FloatRange;
import com.google.android.material.color.utilities.Contrast;
import java.io.Serializable;

/* JADX INFO: loaded from: classes9.dex */
public interface VastPlaybackListener extends Serializable {
    void onVideoCompleted();

    void onVideoFirstQuartile();

    void onVideoMidpoint();

    void onVideoPaused();

    void onVideoResumed();

    void onVideoSkipped();

    void onVideoStarted(float f10, @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f11);

    void onVideoThirdQuartile();

    void onVideoVolumeChanged(@FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f10);
}
