package com.gameloft.android.ANMP.GloftGGHM.PackageUtils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes5.dex */
public class UtilsNetworkStateReceiver extends BroadcastReceiver {
    public static int CheckConnectionType(Context context) {
        int iDetectConnectionType = CheckNetworkConnection.DetectConnectionType(context);
        if (iDetectConnectionType == 0) {
            return 0;
        }
        if (iDetectConnectionType == 1) {
            return 1;
        }
        if (iDetectConnectionType != 2) {
            if (iDetectConnectionType != 3) {
                if (iDetectConnectionType == 6) {
                    return 1;
                }
                if (iDetectConnectionType != 7) {
                    if (iDetectConnectionType != 8) {
                        return 7;
                    }
                }
            }
            return 4;
        }
        return 6;
    }

    public static int hasConnectivity(Context context) {
        int iDetectConnectionType = CheckNetworkConnection.DetectConnectionType(context);
        return (iDetectConnectionType <= 0 || iDetectConnectionType >= 9) ? 0 : 1;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        JNIBridge.SetConnectionType(CheckConnectionType(context));
    }
}
