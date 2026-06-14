package com.ironsource.sdk.service.Connectivity;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import com.ironsource.C3633o4;
import com.ironsource.InterfaceC3703s7;
import com.ironsource.InterfaceC3720t7;
import com.ironsource.Y3;
import com.ironsource.mediationsdk.logger.IronLog;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class BroadcastReceiverStrategy implements InterfaceC3703s7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC3720t7 f39425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BroadcastReceiver f39426b = new BroadcastReceiver() { // from class: com.ironsource.sdk.service.Connectivity.BroadcastReceiverStrategy.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String strB = Y3.b(context);
            if (strB.equals("none")) {
                BroadcastReceiverStrategy.this.f39425a.a();
            } else {
                BroadcastReceiverStrategy.this.f39425a.a(strB, new JSONObject());
            }
        }
    };

    public BroadcastReceiverStrategy(InterfaceC3720t7 interfaceC3720t7) {
        this.f39425a = interfaceC3720t7;
    }

    @Override // com.ironsource.InterfaceC3703s7
    public void b(Context context) {
        try {
            context.registerReceiver(this.f39426b, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    @Override // com.ironsource.InterfaceC3703s7
    public JSONObject c(Context context) {
        return new JSONObject();
    }

    @Override // com.ironsource.InterfaceC3703s7
    public void a(Context context) {
        try {
            context.unregisterReceiver(this.f39426b);
        } catch (IllegalArgumentException e10) {
            C3633o4.d().a(e10);
        } catch (Exception e11) {
            C3633o4.d().a(e11);
            Log.e("ContentValues", "unregisterConnectionReceiver - " + e11);
        }
    }

    @Override // com.ironsource.InterfaceC3703s7
    public void a() {
        this.f39426b = null;
    }
}
