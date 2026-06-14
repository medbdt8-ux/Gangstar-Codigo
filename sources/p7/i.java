package p7;

import io.bidmachine.media3.datasource.DataSpec;

/* JADX INFO: loaded from: classes9.dex */
public interface i {
    void onBytesTransferred(io.bidmachine.media3.datasource.a aVar, DataSpec dataSpec, boolean z10, int i10);

    void onTransferEnd(io.bidmachine.media3.datasource.a aVar, DataSpec dataSpec, boolean z10);

    void onTransferInitializing(io.bidmachine.media3.datasource.a aVar, DataSpec dataSpec, boolean z10);

    void onTransferStart(io.bidmachine.media3.datasource.a aVar, DataSpec dataSpec, boolean z10);
}
