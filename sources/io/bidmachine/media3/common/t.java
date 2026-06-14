package io.bidmachine.media3.common;

import android.content.Context;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes9.dex */
public interface t {

    public interface a {
        t create(Context context, ColorInfo colorInfo, h hVar, f0 f0Var, Executor executor, d0 d0Var, List<Object> list, long j10) throws VideoFrameProcessingException;

        boolean supportsMultipleInputs();
    }
}
