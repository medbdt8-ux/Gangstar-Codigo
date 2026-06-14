package com.ironsource.environment;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.ironsource.C3633o4;
import com.ironsource.InterfaceC3827zc;
import com.ironsource.environment.thread.IronSourceThreadManager;

/* JADX INFO: loaded from: classes7.dex */
public class NetworkStateReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ConnectivityManager f37082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private InterfaceC3827zc f37083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f37084c = false;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NetworkStateReceiver networkStateReceiver = NetworkStateReceiver.this;
            InterfaceC3827zc interfaceC3827zc = networkStateReceiver.f37083b;
            if (interfaceC3827zc != null) {
                interfaceC3827zc.a(networkStateReceiver.f37084c);
            }
        }
    }

    public NetworkStateReceiver(Context context, InterfaceC3827zc interfaceC3827zc) {
        this.f37083b = interfaceC3827zc;
        if (context != null) {
            this.f37082a = (ConnectivityManager) context.getSystemService("connectivity");
        }
        a();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null || intent.getExtras() == null || !a()) {
            return;
        }
        b();
    }

    private boolean a() {
        boolean z10 = this.f37084c;
        ConnectivityManager connectivityManager = this.f37082a;
        if (connectivityManager != null) {
            try {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                this.f37084c = activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting();
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                this.f37084c = false;
            }
        } else {
            this.f37084c = false;
        }
        return z10 != this.f37084c;
    }

    private void b() {
        IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new a());
    }
}
