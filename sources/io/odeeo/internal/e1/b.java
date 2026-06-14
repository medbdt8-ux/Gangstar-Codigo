package io.odeeo.internal.e1;

import android.content.res.Resources;
import com.iab.omid.library.odeeoio.adsession.media.VastProperties;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface b {
    void adUserInteractionClickEvent();

    void bufferFinishMediaEvent();

    void bufferStartMediaEvent();

    void completeMediaEvent();

    void finish();

    void firstQuartileMediaEvent();

    void impressionOccurred();

    void initialize(@NotNull Resources resources, @NotNull List<io.odeeo.internal.z1.a> list);

    boolean isAdEventsInitialized();

    boolean isAdSessionConfigurationInitialized();

    boolean isAdSessionContextInitialized();

    boolean isAdSessionInitialized();

    boolean isMediaEventsInitialized();

    boolean isOmidJSEmpty();

    boolean isPartnerCreated();

    void loadedEvent(@NotNull VastProperties vastProperties);

    void midpointMediaEvent();

    void pauseMediaEvent();

    void resumeMediaEvent();

    void skippedMediaEvent();

    void start();

    void startMediaEvent(float f10, float f11);

    void thirdQuartileMediaEvent();

    void volumeChangeMediaEvent(float f10);
}
