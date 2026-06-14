package io.bidmachine.media3.exoplayer.trackselection;

import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.AudioAttributes;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.TrackSelectionParameters;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.exoplayer.ExoPlaybackException;
import io.bidmachine.media3.exoplayer.RendererCapabilities;
import io.bidmachine.media3.exoplayer.j4;
import io.bidmachine.media3.exoplayer.source.TrackGroupArray;
import io.bidmachine.media3.exoplayer.source.z;

/* JADX INFO: loaded from: classes9.dex */
public abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f60980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private io.bidmachine.media3.exoplayer.upstream.b f60981b;

    public interface a {
        default void onRendererCapabilitiesChanged(j4 j4Var) {
        }

        void onTrackSelectionsInvalidated();
    }

    protected final io.bidmachine.media3.exoplayer.upstream.b a() {
        return (io.bidmachine.media3.exoplayer.upstream.b) Assertions.checkStateNotNull(this.f60981b);
    }

    protected final void b() {
        a aVar = this.f60980a;
        if (aVar != null) {
            aVar.onTrackSelectionsInvalidated();
        }
    }

    protected final void c(j4 j4Var) {
        a aVar = this.f60980a;
        if (aVar != null) {
            aVar.onRendererCapabilitiesChanged(j4Var);
        }
    }

    public TrackSelectionParameters getParameters() {
        return TrackSelectionParameters.F;
    }

    @Nullable
    public RendererCapabilities.a getRendererCapabilitiesListener() {
        return null;
    }

    @CallSuper
    public void init(a aVar, io.bidmachine.media3.exoplayer.upstream.b bVar) {
        this.f60980a = aVar;
        this.f60981b = bVar;
    }

    public boolean isSetParametersSupported() {
        return false;
    }

    public abstract void onSelectionActivated(@Nullable Object obj);

    @CallSuper
    public void release() {
        this.f60980a = null;
        this.f60981b = null;
    }

    public abstract z selectTracks(RendererCapabilities[] rendererCapabilitiesArr, TrackGroupArray trackGroupArray, z.b bVar, Timeline timeline) throws ExoPlaybackException;

    public void setAudioAttributes(AudioAttributes audioAttributes) {
    }

    public void setParameters(TrackSelectionParameters trackSelectionParameters) {
    }
}
