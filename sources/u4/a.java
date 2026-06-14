package u4;

import androidx.annotation.NonNull;
import com.helpshift.util.network.connectivity.HSConnectivityStatus;

/* JADX INFO: loaded from: classes7.dex */
public interface a {
    @NonNull
    HSConnectivityStatus getConnectivityStatus();

    void startListeningConnectivityChange(d dVar);

    void stopListeningConnectivityChange();
}
