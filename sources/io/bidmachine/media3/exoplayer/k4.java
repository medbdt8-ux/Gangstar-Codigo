package io.bidmachine.media3.exoplayer;

/* JADX INFO: loaded from: classes9.dex */
public interface k4 {

    public interface a {
        k4 createRendererCapabilitiesList();
    }

    RendererCapabilities[] getRendererCapabilities();

    void release();

    int size();
}
