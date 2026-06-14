package com.tiktok.iap;

import android.content.Context;
import androidx.annotation.NonNull;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.android.billingclient.api.SkuDetails;
import com.android.billingclient.api.SkuDetailsParams;
import com.android.billingclient.api.SkuDetailsResponseListener;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.appevents.TTAppEventLogger;
import com.tiktok.appevents.TTPurchaseInfo;
import com.tiktok.appevents.edp.EDPConfig;
import com.tiktok.appevents.edp.TTEDPEventTrack;
import com.tiktok.iap.TTInAppPurchaseWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import v5.b;

/* JADX INFO: loaded from: classes8.dex */
public class TTInAppPurchaseWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f53820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static BillingClient f53821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final b f53822c = new b(TTInAppPurchaseWrapper.class.getName(), TikTokBusinessSdk.getLogLevel());

    static class a implements BillingClientStateListener {
        a() {
        }

        @Override // com.android.billingclient.api.BillingClientStateListener
        public void onBillingServiceDisconnected() {
            TTInAppPurchaseWrapper.f53822c.info("billing service disconnected", new Object[0]);
        }

        @Override // com.android.billingclient.api.BillingClientStateListener
        public void onBillingSetupFinished(@NonNull BillingResult billingResult) {
            if (billingResult.getResponseCode() == 0) {
                TTInAppPurchaseWrapper.f53822c.info("billing setup finished", new Object[0]);
            } else {
                TTInAppPurchaseWrapper.f53822c.info("billing setup error %s", billingResult.getDebugMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(Purchase purchase, boolean z10, List list, BillingResult billingResult, List list2) {
        if (billingResult == null || billingResult.getResponseCode() != 0 || list2 == null) {
            g(list, purchase);
            return;
        }
        if (list2.size() <= 0) {
            if (z10) {
                f(list, purchase, false);
                return;
            } else {
                g(list, purchase);
                return;
            }
        }
        ArrayList arrayList = new ArrayList();
        try {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                TTPurchaseInfo tTPurchaseInfo = new TTPurchaseInfo(new JSONObject(purchase.getOriginalJson()), new JSONObject(((SkuDetails) it.next()).getOriginalJson()));
                tTPurchaseInfo.setAutoTrack(true);
                arrayList.add(tTPurchaseInfo);
            }
            TikTokBusinessSdk.trackGooglePlayPurchase(arrayList);
        } catch (Throwable th) {
            f53822c.error(th, "query Sku And Track google play purchase error", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void e(boolean z10, BillingResult billingResult, List list) {
        ArrayList<String> skus;
        try {
            JSONArray jSONArray = new JSONArray();
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    jSONArray.put(new JSONObject(((Purchase) it.next()).getOriginalJson()));
                }
            }
            if (EDPConfig.f53778f) {
                TTEDPEventTrack.trackPayShow(billingResult.getResponseCode(), jSONArray);
            }
        } catch (Throwable unused) {
        }
        if (z10) {
            if (!TTAppEventLogger.f53598q || billingResult == null || billingResult.getResponseCode() != 0 || list == null) {
                if (billingResult.getResponseCode() == 1) {
                    f53822c.info("user canceled", new Object[0]);
                    return;
                } else {
                    f53822c.info("otherErr : %s", billingResult.getDebugMessage());
                    return;
                }
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Purchase purchase = (Purchase) it2.next();
                if (purchase != null && (skus = purchase.getSkus()) != null && skus.size() != 0) {
                    f(skus, purchase, true);
                }
            }
        }
    }

    private static void f(final List list, final Purchase purchase, final boolean z10) {
        try {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (str != null && !str.isEmpty()) {
                    arrayList.add(str);
                }
            }
            SkuDetailsParams.Builder builderNewBuilder = SkuDetailsParams.newBuilder();
            if (z10) {
                builderNewBuilder.setSkusList(arrayList).setType("inapp");
            } else {
                builderNewBuilder.setSkusList(arrayList).setType("subs");
            }
            f53821b.querySkuDetailsAsync(builderNewBuilder.build(), new SkuDetailsResponseListener() { // from class: u5.b
                @Override // com.android.billingclient.api.SkuDetailsResponseListener
                public final void onSkuDetailsResponse(BillingResult billingResult, List list2) {
                    TTInAppPurchaseWrapper.d(purchase, z10, list, billingResult, list2);
                }
            });
        } catch (Throwable th) {
            f53822c.error(th, "query Sku And Track error", new Object[0]);
        }
    }

    private static void g(List list, Purchase purchase) {
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (str != null && !str.isEmpty()) {
                    jSONArray.put(new JSONObject().put("quantity", purchase.getQuantity()).put("content_id", str));
                }
            }
            TikTokBusinessSdk.trackEvent("Purchase", new JSONObject().put("contents", jSONArray));
        } catch (Throwable th) {
            f53822c.error(th, "Track Purchase error", new Object[0]);
        }
    }

    public static void registerIapTrack(final boolean z10) {
        try {
            if (TikTokBusinessSdk.getApplicationContext() == null) {
                return;
            }
            f53820a = TikTokBusinessSdk.getApplicationContext();
            f53821b = BillingClient.newBuilder(f53820a).setListener(new PurchasesUpdatedListener() { // from class: u5.a
                @Override // com.android.billingclient.api.PurchasesUpdatedListener
                public final void onPurchasesUpdated(BillingResult billingResult, List list) {
                    TTInAppPurchaseWrapper.e(z10, billingResult, list);
                }
            }).enablePendingPurchases().build();
            startBillingClient();
        } catch (Throwable th) {
            f53822c.error(th, "register Iap track error", new Object[0]);
        }
    }

    public static void startBillingClient() {
        try {
            BillingClient billingClient = f53821b;
            if (billingClient != null && !billingClient.isReady()) {
                f53821b.startConnection(new a());
            }
        } catch (Throwable th) {
            f53822c.error(th, "start billing client connection error", new Object[0]);
        }
    }
}
