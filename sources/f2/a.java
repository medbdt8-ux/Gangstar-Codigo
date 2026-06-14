package f2;

import com.google.android.datatransport.runtime.firebase.transport.ClientMetrics;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;

/* JADX INFO: loaded from: classes5.dex */
public interface a {
    ClientMetrics loadClientMetrics();

    void recordLogEventDropped(long j10, LogEventDropped.Reason reason, String str);

    void resetClientMetrics();
}
