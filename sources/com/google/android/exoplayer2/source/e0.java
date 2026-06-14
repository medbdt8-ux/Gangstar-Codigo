package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.source.w;

/* JADX INFO: loaded from: classes5.dex */
public interface e0 extends w.a {
    @Override // com.google.android.exoplayer2.source.w.a
    /* synthetic */ w createMediaSource(MediaItem mediaItem);

    @Override // com.google.android.exoplayer2.source.w.a
    /* synthetic */ int[] getSupportedTypes();

    @Override // com.google.android.exoplayer2.source.w.a
    /* synthetic */ w.a setDrmSessionManagerProvider(com.google.android.exoplayer2.drm.r rVar);

    @Override // com.google.android.exoplayer2.source.w.a
    /* synthetic */ w.a setLoadErrorHandlingPolicy(com.google.android.exoplayer2.upstream.i iVar);
}
