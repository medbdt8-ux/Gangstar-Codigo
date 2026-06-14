package com.tapjoy.internal;

import android.content.Context;
import android.text.TextUtils;
import com.tapjoy.TJConnectListener;
import com.tapjoy.TJCurrency;
import com.tapjoy.TJLogLevel;
import com.tapjoy.TJSession;
import com.tapjoy.TJSetUserIDListener;
import com.tapjoy.TJUser;
import com.tapjoy.Tapjoy;
import com.tapjoy.TapjoyAppSettings;
import com.tapjoy.TapjoyConnectCore;
import com.tapjoy.TapjoyConnectFlag;
import com.tapjoy.TapjoyException;
import com.tapjoy.TapjoyIntegrationException;
import com.tapjoy.TapjoyLog;
import java.util.Hashtable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes8.dex */
public abstract class r1 extends p1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TJCurrency f53412b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TJSession f53413c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ExecutorService f53414d = Executors.newSingleThreadExecutor();

    public synchronized boolean a(Context context, String str, Hashtable hashtable, TJConnectListener tJConnectListener) {
        if (hashtable != null) {
            try {
                Object obj = hashtable.get(TapjoyConnectFlag.ENABLE_LOGGING);
                if (obj != null) {
                    TapjoyLog.setDebugEnabled("true".equals(obj.toString()));
                }
                Object obj2 = hashtable.get(TapjoyConnectFlag.TJC_OPTION_LOGGING_LEVEL);
                if (obj2 != null) {
                    try {
                        if (!(obj2 instanceof TJLogLevel) && (obj2 instanceof Number)) {
                            Tapjoy.setLoggingLevel(TJLogLevel.valueOf(((Number) obj2).intValue()));
                        } else {
                            Tapjoy.setLoggingLevel((TJLogLevel) obj2);
                        }
                    } catch (Exception e10) {
                        TapjoyLog.d("Failed to parse logging level: " + e10.getMessage());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (context == null) {
            TapjoyLog.e("The application context is NULL");
            if (tJConnectListener != null) {
                tJConnectListener.onConnectFailure(1, "The application context is NULL");
            }
            return false;
        }
        h.a(context);
        if (TextUtils.isEmpty(str)) {
            TapjoyLog.e("The SDK key is NULL. A valid SDK key is required to connect successfully to Tapjoy");
            if (tJConnectListener != null) {
                tJConnectListener.onConnectFailure(1, "The SDK key is NULL. A valid SDK key is required to connect successfully to Tapjoy");
            }
            return false;
        }
        try {
            TapjoyAppSettings.INSTANCE.initSettings(context);
            this.f53412b = new TJCurrency(context);
            TJSession tJSession = new TJSession(context);
            this.f53413c = tJSession;
            c.f53268e.f53271c = tJSession;
            TapjoyConnectCore.getInstance().requestTapjoyConnect(context, str, hashtable, new q1(tJConnectListener));
            TJSession tJSession2 = this.f53413c;
            if (tJSession2 != null) {
                tJSession2.setAutomaticSessionTracking(context, hashtable);
            }
            return true;
        } catch (TapjoyIntegrationException e11) {
            TapjoyLog.e(e11.getMessage());
            if (tJConnectListener != null) {
                tJConnectListener.onConnectFailure(1, e11.getMessage());
            }
            return false;
        } catch (TapjoyException e12) {
            TapjoyLog.e(e12.getMessage());
            if (tJConnectListener != null) {
                tJConnectListener.onConnectFailure(1, e12.getMessage());
            }
            return false;
        }
    }

    public final void b(final String str, final TJSetUserIDListener tJSetUserIDListener) {
        if (a("setUserID")) {
            this.f53414d.submit(new Runnable() { // from class: r5.f
                @Override // java.lang.Runnable
                public final void run() {
                    TJUser.INSTANCE.setUserIdRequest(str, tJSetUserIDListener);
                }
            });
        } else if (tJSetUserIDListener != null) {
            tJSetUserIDListener.onSetUserIDFailure("Tapjoy SDK is not connected");
            tJSetUserIDListener.onSetUserIDFailure(0, "Tapjoy SDK is not connected");
        }
    }

    public static boolean a(String str) {
        if (TapjoyConnectCore.getInstance().isConnected()) {
            return true;
        }
        TapjoyLog.w("Can not call " + str + " because Tapjoy SDK has not successfully connected.");
        return false;
    }
}
