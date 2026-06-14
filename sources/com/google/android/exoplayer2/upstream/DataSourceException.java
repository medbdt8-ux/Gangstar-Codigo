package com.google.android.exoplayer2.upstream;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class DataSourceException extends IOException {
    public final int reason;

    public DataSourceException(int i10) {
        this.reason = i10;
    }

    public static boolean isCausedByPositionOutOfRange(IOException iOException) {
        for (Throwable cause = iOException; cause != null; cause = cause.getCause()) {
            if ((cause instanceof DataSourceException) && ((DataSourceException) cause).reason == 2008) {
                return true;
            }
        }
        return false;
    }

    public DataSourceException(@Nullable Throwable th, int i10) {
        super(th);
        this.reason = i10;
    }

    public DataSourceException(@Nullable String str, int i10) {
        super(str);
        this.reason = i10;
    }

    public DataSourceException(@Nullable String str, @Nullable Throwable th, int i10) {
        super(str, th);
        this.reason = i10;
    }
}
