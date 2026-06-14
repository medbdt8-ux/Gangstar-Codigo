package u4;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.helpshift.log.HSLogger;
import com.helpshift.util.network.connectivity.HSConnectivityStatus;

/* JADX INFO: loaded from: classes7.dex */
class e extends ConnectivityManager.NetworkCallback implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f82729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f82730b;

    e(Context context) {
        this.f82729a = context;
    }

    private ConnectivityManager a() {
        try {
            return (ConnectivityManager) this.f82729a.getSystemService("connectivity");
        } catch (Exception e10) {
            HSLogger.e("AboveNConnectvtManager", "Exception while getting connectivity manager", e10);
            return null;
        }
    }

    @Override // u4.a
    @NonNull
    @RequiresApi(api = 24)
    public HSConnectivityStatus getConnectivityStatus() {
        HSConnectivityStatus hSConnectivityStatus = HSConnectivityStatus.UNKNOWN;
        ConnectivityManager connectivityManagerA = a();
        return connectivityManagerA != null ? connectivityManagerA.getActiveNetwork() != null ? HSConnectivityStatus.CONNECTED : HSConnectivityStatus.NOT_CONNECTED : hSConnectivityStatus;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(@NonNull Network network) {
        d dVar = this.f82730b;
        if (dVar != null) {
            dVar.onNetworkAvailable();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(@NonNull Network network) {
        d dVar = this.f82730b;
        if (dVar != null) {
            dVar.onNetworkUnavailable();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onUnavailable() {
        d dVar = this.f82730b;
        if (dVar != null) {
            dVar.onNetworkUnavailable();
        }
    }

    @Override // u4.a
    @RequiresApi(api = 24)
    public void startListeningConnectivityChange(d dVar) {
        this.f82730b = dVar;
        ConnectivityManager connectivityManagerA = a();
        if (connectivityManagerA != null) {
            try {
                connectivityManagerA.registerDefaultNetworkCallback(this);
            } catch (Exception e10) {
                HSLogger.e("AboveNConnectvtManager", "Exception while registering network callback", e10);
            }
        }
        if (getConnectivityStatus() == HSConnectivityStatus.NOT_CONNECTED) {
            dVar.onNetworkUnavailable();
        }
    }

    @Override // u4.a
    @RequiresApi(api = 24)
    public void stopListeningConnectivityChange() {
        ConnectivityManager connectivityManagerA = a();
        if (connectivityManagerA != null) {
            try {
                connectivityManagerA.unregisterNetworkCallback(this);
            } catch (Exception e10) {
                HSLogger.e("AboveNConnectvtManager", "Exception while unregistering network callback", e10);
            }
        }
        this.f82730b = null;
    }
}
