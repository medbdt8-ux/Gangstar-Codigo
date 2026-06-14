package com.ironsource.adapters.custom.kidoz;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.ironsource.mediationsdk.adunit.adapter.BaseAdapter;
import com.ironsource.mediationsdk.adunit.adapter.listener.NetworkInitializationListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import net.kidoz.sdk.Kidoz;
import net.kidoz.sdk.KidozError;
import net.kidoz.sdk.KidozInitializationListener;

/* JADX INFO: loaded from: classes7.dex */
public class KidozCustomAdapter extends BaseAdapter {
    public static final String PUBLISHER_ID_KEY = "publisherId";
    public static final String TAG = "KidozCustomAdapter";
    public static final String TOKEN_KEY = "token";

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface
    public String getAdapterVersion() {
        return "2.1.0";
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface
    public String getNetworkSDKVersion() {
        return KidozSDKInfo.SDK_VERSION_NAME;
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface
    public void init(AdData adData, Context context, final NetworkInitializationListener networkInitializationListener) {
        String str = TAG;
        Log.d(str, "KidozCustomAdapter init called");
        if (Kidoz.isInitialized()) {
            Log.d(str, "KidozCustomAdapter Already initialized");
            if (networkInitializationListener != null) {
                networkInitializationListener.onInitSuccess();
                return;
            }
            return;
        }
        String string = adData.getString(PUBLISHER_ID_KEY);
        String string2 = adData.getString("token");
        Log.d(str, "KidozCustomAdapter publisherId::" + string + " token::" + string2);
        if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2)) {
            networkInitializationListener.onInitFailed(1002, "Missing Publisher Id or Token");
        } else {
            Kidoz.setExtension("ironsource", "2.1.0");
            Kidoz.initialize(context, string, string2, new KidozInitializationListener() { // from class: com.ironsource.adapters.custom.kidoz.KidozCustomAdapter.1
                @Override // net.kidoz.sdk.KidozInitializationListener
                public void onInitError(KidozError kidozError) {
                    Log.d(KidozCustomAdapter.TAG, "KidozCustomAdapter onInitError " + kidozError);
                    NetworkInitializationListener networkInitializationListener2 = networkInitializationListener;
                    if (networkInitializationListener2 != null) {
                        networkInitializationListener2.onInitFailed(1000, kidozError.getMessage());
                    }
                }

                @Override // net.kidoz.sdk.KidozInitializationListener
                public void onInitSuccess() {
                    Log.d(KidozCustomAdapter.TAG, "KidozCustomAdapter onInitSuccess");
                    NetworkInitializationListener networkInitializationListener2 = networkInitializationListener;
                    if (networkInitializationListener2 != null) {
                        networkInitializationListener2.onInitSuccess();
                    }
                }
            });
        }
    }
}
