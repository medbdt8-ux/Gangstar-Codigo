package com.google.android.exoplayer2.trackselection;

import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.RendererCapabilities;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.s3;
import com.google.android.exoplayer2.source.b1;
import com.google.android.exoplayer2.source.w;
import com.google.android.exoplayer2.util.Assertions;

/* JADX INFO: loaded from: classes5.dex */
public abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f24399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.google.android.exoplayer2.upstream.b f24400b;

    public interface a {
        void onTrackSelectionsInvalidated();
    }

    protected final com.google.android.exoplayer2.upstream.b a() {
        return (com.google.android.exoplayer2.upstream.b) Assertions.checkStateNotNull(this.f24400b);
    }

    protected final void b() {
        a aVar = this.f24399a;
        if (aVar != null) {
            aVar.onTrackSelectionsInvalidated();
        }
    }

    public TrackSelectionParameters getParameters() {
        return TrackSelectionParameters.B;
    }

    @CallSuper
    public void init(a aVar, com.google.android.exoplayer2.upstream.b bVar) {
        this.f24399a = aVar;
        this.f24400b = bVar;
    }

    public boolean isSetParametersSupported() {
        return false;
    }

    public abstract void onSelectionActivated(@Nullable Object obj);

    @CallSuper
    public void release() {
        this.f24399a = null;
        this.f24400b = null;
    }

    public abstract z selectTracks(RendererCapabilities[] rendererCapabilitiesArr, b1 b1Var, w.b bVar, s3 s3Var) throws ExoPlaybackException;

    public void setAudioAttributes(AudioAttributes audioAttributes) {
    }

    public void setParameters(TrackSelectionParameters trackSelectionParameters) {
    }
}
