package io.bidmachine.media3.datasource;

import io.bidmachine.media3.datasource.HttpDataSource;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public final class HttpEngineDataSource$OpenException extends HttpDataSource.HttpDataSourceException {
    public final int httpEngineConnectionStatus;

    public HttpEngineDataSource$OpenException(IOException iOException, DataSpec dataSpec, int i10, int i11) {
        super(iOException, dataSpec, i10, 1);
        this.httpEngineConnectionStatus = i11;
    }

    public HttpEngineDataSource$OpenException(String str, DataSpec dataSpec, int i10, int i11) {
        super(str, dataSpec, i10, 1);
        this.httpEngineConnectionStatus = i11;
    }

    public HttpEngineDataSource$OpenException(DataSpec dataSpec, int i10, int i11) {
        super(dataSpec, i10, 1);
        this.httpEngineConnectionStatus = i11;
    }
}
