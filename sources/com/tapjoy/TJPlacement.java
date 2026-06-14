package com.tapjoy;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.UUID;

/* JADX INFO: loaded from: classes8.dex */
public class TJPlacement {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TJCorePlacement f53051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TJPlacementListener f53052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f53053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TJEntryPoint f53054d;

    @Deprecated
    public TJPlacement(Context context, String str, TJPlacementListener tJPlacementListener) {
        this.f53054d = null;
        TJCorePlacement tJCorePlacementA = TJPlacementManager.a(str);
        tJCorePlacementA = tJCorePlacementA == null ? TJPlacementManager.a(str, false) : tJCorePlacementA;
        tJCorePlacementA.setContext(context);
        this.f53051a = tJCorePlacementA;
        this.f53053c = UUID.randomUUID().toString();
        this.f53052b = tJPlacementListener;
    }

    public static void dismissContent() {
        if ("true".equals(TapjoyConnectCore.getInstance().getConnectFlagValue("TJC_OPTION_DISMISS_CONTENT_ALL"))) {
            TJPlacementManager.dismissContentShowing();
        }
    }

    public int getCurrencyAmountRequired(String str) {
        if (this.f53051a.f53004d.getCurrencyIdList().contains(str)) {
            return this.f53051a.f53004d.getCurrencyAmountRequired(str);
        }
        return -1;
    }

    public int getCurrencyBalance(String str) {
        if ((str != null || this.f53051a.f53004d.isSelfManaged()) && !this.f53051a.f53004d.getCurrencyIdList().contains(str)) {
            return -1;
        }
        return this.f53051a.f53004d.getCurrencyBalance(str);
    }

    public TJEntryPoint getEntryPoint() {
        return this.f53054d;
    }

    public String getGUID() {
        return this.f53053c;
    }

    public TJPlacementListener getListener() {
        return this.f53052b;
    }

    public String getName() {
        String str = this.f53051a.f53006f;
        return str != null ? str : "";
    }

    public boolean isContentAvailable() {
        return this.f53051a.isContentAvailable();
    }

    public boolean isContentReady() {
        return this.f53051a.isContentReady();
    }

    public void requestContent() {
        String name = getName();
        TapjoyLog.i("requestContent() called for placement " + name);
        if (TJPrivacyPolicy.getInstance() != null && TJPrivacyPolicy.getInstance().getUserConsent() == TJStatus.UNKNOWN) {
            TapjoyLog.w("[INFO] Your application calls requestContent without having previously called setUserConsent. You can review Tapjoy supported consent API here - https://dev.tapjoy.com/sdk-integration/#sdk11122_gdpr_release.");
        }
        if (!TapjoyConnectCore.getInstance().isConnected()) {
            this.f53051a.a(this, new TJError(0, "SDK not connected -- connect must be called first with a successful callback"));
            return;
        }
        if (this.f53051a.getContext() == null) {
            TJCorePlacement tJCorePlacement = this.f53051a;
            Context context = com.tapjoy.internal.h.f53323a;
            if (context == null) {
                WeakReference weakReference = com.tapjoy.internal.h.f53325c.f53342a;
                context = (Context) (weakReference != null ? weakReference.get() : null);
            }
            tJCorePlacement.setContext(context);
        }
        if (this.f53051a.getContext() == null) {
            this.f53051a.a(this, new TJError(0, "Context is null -- TJPlacement requires a valid Context."));
            return;
        }
        if (TextUtils.isEmpty(name)) {
            this.f53051a.a(this, new TJError(0, "Invalid placement name -- TJPlacement requires a valid placement name."));
            return;
        }
        TJCorePlacement tJCorePlacement2 = this.f53051a;
        tJCorePlacement2.a("REQUEST", this);
        TJPlacementData tJPlacementData = tJCorePlacement2.f53003c;
        if ((tJPlacementData == null ? 0L : tJPlacementData.getRequestExpiration().longValue() - SystemClock.elapsedRealtime()) <= 0) {
            tJCorePlacement2.b();
            return;
        }
        TapjoyLog.d("Content has not expired yet for " + tJCorePlacement2.f53006f);
        if (!tJCorePlacement2.f53013m) {
            tJCorePlacement2.a(this);
            return;
        }
        tJCorePlacement2.f53012l = false;
        tJCorePlacement2.a(this);
        tJCorePlacement2.a();
    }

    public void setCurrencyAmountRequired(String str, int i10, TJSetCurrencyAmountRequiredListener tJSetCurrencyAmountRequiredListener) {
        if (str != null && !str.isEmpty() && this.f53051a.f53004d.getCurrencyIdList().contains(str) && i10 > 0) {
            this.f53051a.f53004d.saveCurrencyAmountRequired(str, i10);
            if (tJSetCurrencyAmountRequiredListener != null) {
                tJSetCurrencyAmountRequiredListener.onSetCurrencyAmountRequiredSuccess();
                return;
            }
            return;
        }
        if (str != null && str.isEmpty() && tJSetCurrencyAmountRequiredListener != null) {
            tJSetCurrencyAmountRequiredListener.onSetCurrencyAmountRequiredFailure(1, "Currency id is null or empty");
            return;
        }
        if (!this.f53051a.f53004d.getCurrencyIdList().contains(str) && tJSetCurrencyAmountRequiredListener != null) {
            tJSetCurrencyAmountRequiredListener.onSetCurrencyAmountRequiredFailure(1, "Invalid currency id");
        } else {
            if (i10 > 0 || tJSetCurrencyAmountRequiredListener == null) {
                return;
            }
            tJSetCurrencyAmountRequiredListener.onSetCurrencyAmountRequiredFailure(1, "Amount is negative or zero");
        }
    }

    public void setCurrencyBalance(String str, int i10, TJSetCurrencyBalanceListener tJSetCurrencyBalanceListener) {
        if (str != null && !str.isEmpty() && this.f53051a.f53004d.getCurrencyIdList().contains(str) && ((this.f53051a.f53004d.isSelfManaged() || this.f53051a.f53004d.getAllowCurrencySetBalance()) && i10 >= 0)) {
            this.f53051a.f53004d.saveCurrencyBalance(str, i10);
            if (tJSetCurrencyBalanceListener != null) {
                tJSetCurrencyBalanceListener.onSetCurrencyBalanceSuccess();
                return;
            }
            return;
        }
        if (str != null && str.isEmpty() && tJSetCurrencyBalanceListener != null) {
            tJSetCurrencyBalanceListener.onSetCurrencyBalanceFailure(1, "Currency id is null or empty");
            return;
        }
        if (!this.f53051a.f53004d.getCurrencyIdList().contains(str) && tJSetCurrencyBalanceListener != null) {
            tJSetCurrencyBalanceListener.onSetCurrencyBalanceFailure(1, "Invalid currency id");
            return;
        }
        if (!this.f53051a.f53004d.isSelfManaged() && !this.f53051a.f53004d.getAllowCurrencySetBalance() && tJSetCurrencyBalanceListener != null) {
            tJSetCurrencyBalanceListener.onSetCurrencyBalanceFailure(1, "App uses Tapjoy managed currencies");
        } else {
            if (i10 >= 0 || tJSetCurrencyBalanceListener == null) {
                return;
            }
            tJSetCurrencyBalanceListener.onSetCurrencyBalanceFailure(1, "Balance is negative");
        }
    }

    public void setEntryPoint(TJEntryPoint tJEntryPoint) {
        this.f53054d = tJEntryPoint;
    }

    public void showContent() {
        TapjoyLog.i("showContent() called for placement " + getName());
        if (this.f53051a.isContentAvailable()) {
            this.f53051a.c(this);
        } else {
            TapjoyLog.e("No placement content available. Can not show content for non-200 placement.");
        }
    }

    public TJPlacement(TJCorePlacement tJCorePlacement, TJPlacementListener tJPlacementListener) {
        this.f53054d = null;
        this.f53051a = tJCorePlacement;
        this.f53053c = UUID.randomUUID().toString();
        this.f53052b = tJPlacementListener;
    }
}
