package f3;

import com.google.android.exoplayer2.upstream.DataSpec;

/* JADX INFO: loaded from: classes5.dex */
public interface r {
    void onBytesTransferred(com.google.android.exoplayer2.upstream.c cVar, DataSpec dataSpec, boolean z10, int i10);

    void onTransferEnd(com.google.android.exoplayer2.upstream.c cVar, DataSpec dataSpec, boolean z10);

    void onTransferInitializing(com.google.android.exoplayer2.upstream.c cVar, DataSpec dataSpec, boolean z10);

    void onTransferStart(com.google.android.exoplayer2.upstream.c cVar, DataSpec dataSpec, boolean z10);
}
