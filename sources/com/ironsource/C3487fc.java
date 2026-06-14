package com.ironsource;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Build;
import android.util.Log;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.fc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3487fc implements InterfaceC3703s7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f37144a = C3487fc.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f37145b = 23;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC3720t7 f37146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ConnectivityManager.NetworkCallback f37147d;

    /* JADX INFO: renamed from: com.ironsource.fc$a */
    class a extends ConnectivityManager.NetworkCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f37148a;

        a(Context context) {
            this.f37148a = context;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            if (network != null) {
                C3487fc.this.f37146c.a(Y3.a(network, this.f37148a), Y3.a(this.f37148a, network));
                return;
            }
            InterfaceC3720t7 interfaceC3720t7 = C3487fc.this.f37146c;
            String strB = Y3.b(this.f37148a);
            Context context = this.f37148a;
            interfaceC3720t7.a(strB, Y3.a(context, Y3.a(context)));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            if (network != null) {
                C3487fc.this.f37146c.b(Y3.a(network, this.f37148a), Y3.a(this.f37148a, network));
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
            if (network != null) {
                C3487fc.this.f37146c.b(Y3.a(network, this.f37148a), Y3.a(this.f37148a, network));
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            if (Y3.b(this.f37148a).equals("none")) {
                C3487fc.this.f37146c.a();
            }
        }
    }

    public C3487fc(InterfaceC3720t7 interfaceC3720t7) {
        this.f37146c = interfaceC3720t7;
    }

    @Override // com.ironsource.InterfaceC3703s7
    @SuppressLint({"NewApi", "MissingPermission"})
    public void b(Context context) {
        if (Build.VERSION.SDK_INT >= this.f37145b) {
            a(context);
            if (Y3.b(context).equals("none")) {
                this.f37146c.a();
            }
            if (this.f37147d == null) {
                this.f37147d = new a(context);
            }
            NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addCapability(12).build();
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager != null) {
                    connectivityManager.registerNetworkCallback(networkRequestBuild, this.f37147d);
                }
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                Log.e(this.f37144a, "NetworkCallback was not able to register");
            }
        }
    }

    @Override // com.ironsource.InterfaceC3703s7
    public JSONObject c(Context context) {
        return Y3.a(context, Y3.a(context));
    }

    @Override // com.ironsource.InterfaceC3703s7
    @SuppressLint({"NewApi"})
    public void a(Context context) {
        ConnectivityManager connectivityManager;
        if (Build.VERSION.SDK_INT < this.f37145b || this.f37147d == null || context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null) {
            return;
        }
        try {
            connectivityManager.unregisterNetworkCallback(this.f37147d);
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            Log.e(this.f37144a, "NetworkCallback for was not registered or already unregistered");
        }
    }

    @Override // com.ironsource.InterfaceC3703s7
    public void a() {
        this.f37147d = null;
    }
}
