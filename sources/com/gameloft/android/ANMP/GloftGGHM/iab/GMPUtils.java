package com.gameloft.android.ANMP.GloftGGHM.iab;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.android.billingclient.api.AcknowledgePurchaseParams;
import com.android.billingclient.api.AcknowledgePurchaseResponseListener;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingFlowParams;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ConsumeParams;
import com.android.billingclient.api.ConsumeResponseListener;
import com.android.billingclient.api.PendingPurchasesParams;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.ProductDetailsResponseListener;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesResponseListener;
import com.android.billingclient.api.QueryProductDetailsParams;
import com.android.billingclient.api.QueryPurchasesParams;
import com.gameloft.android.ANMP.GloftGGHM.iab.utils.SUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class GMPUtils {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static HashMap f19784e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static GMPUtils f19785f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f19786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BillingClient f19787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f19788c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    com.gameloft.android.ANMP.GloftGGHM.iab.c f19789d;

    public GMPUtils() {
        info("InAppBilling", "GMPUtils init");
        f19785f = this;
        this.f19786a = SUtils.getActivity();
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String GET_ACCOUNT_ID(int i10) {
        return InAppBilling.a(26, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String GET_FQCN(int i10) {
        return InAppBilling.a(5, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String GET_STR_CONST(int i10) {
        return InAppBilling.a(0, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native void OnConsumeSuccess(String str);

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        this.f19787b = BillingClient.newBuilder(this.f19786a).enablePendingPurchases(PendingPurchasesParams.newBuilder().enableOneTimeProducts().build()).setListener(GMPHelper.getInstance()).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void dbg(String str, String str2) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void dbg_exception(Exception exc) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void err(String str, String str2) {
    }

    public static GMPUtils getInstance() {
        if (f19785f == null) {
            f19785f = new GMPUtils();
        }
        return f19785f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void info(String str, String str2) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void jdump(String str, String str2) {
        dbg(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void wrn(String str, String str2) {
    }

    public String getResponseDesc(int i10) {
        return "";
    }

    public void handlePurchase(BillingResult billingResult, List<Purchase> list) {
        Bundle bundle = new Bundle();
        if (!this.f19787b.isReady()) {
            info("InAppBilling", "GMPService not ready.");
            bundle.putInt("a4", -1010);
            com.gameloft.android.ANMP.GloftGGHM.iab.c cVar = this.f19789d;
            if (cVar != null) {
                cVar.runCallBack(bundle);
                return;
            }
            return;
        }
        if (billingResult.getResponseCode() != 0) {
            if (billingResult.getResponseCode() == 1) {
                dbg("InAppBilling", "Purchase canceled.");
                bundle.putInt("a4", -1005);
                com.gameloft.android.ANMP.GloftGGHM.iab.c cVar2 = this.f19789d;
                if (cVar2 != null) {
                    cVar2.runCallBack(bundle);
                    return;
                }
                return;
            }
            err("InAppBilling", "Purchase failed, ResponseCode: " + billingResult.getResponseCode() + ". DebugMessage: " + billingResult.getDebugMessage());
            bundle.putInt("a4", billingResult.getResponseCode());
            com.gameloft.android.ANMP.GloftGGHM.iab.c cVar3 = this.f19789d;
            if (cVar3 != null) {
                cVar3.runCallBack(bundle);
                return;
            }
            return;
        }
        if (list == null) {
            info("InAppBilling", "Purchases list is null.");
            bundle.putInt("a4", -1010);
            com.gameloft.android.ANMP.GloftGGHM.iab.c cVar4 = this.f19789d;
            if (cVar4 != null) {
                cVar4.runCallBack(bundle);
                return;
            }
            return;
        }
        for (Purchase purchase : list) {
            if (purchase.getPurchaseState() == 1) {
                String originalJson = purchase.getOriginalJson();
                String signature = purchase.getSignature();
                if (s.vp(originalJson, signature) == null) {
                    err("InAppBilling", "Purchase signature verification FAILED");
                    bundle.putInt("a4", -1003);
                    com.gameloft.android.ANMP.GloftGGHM.iab.c cVar5 = this.f19789d;
                    if (cVar5 != null) {
                        cVar5.runCallBack(bundle);
                    }
                } else if (this.f19789d != null) {
                    bundle.putInt("a4", 0);
                    bundle.putString("a7", originalJson);
                    bundle.putString("a8", signature);
                    dbg("InAppBilling", "Purchase signature successfully verified.");
                    this.f19789d.runCallBack(bundle);
                }
            } else if (purchase.getPurchaseState() == 2) {
                dbg("InAppBilling", "Purchase state Pending.");
                bundle.putInt("a4", -1013);
                com.gameloft.android.ANMP.GloftGGHM.iab.c cVar6 = this.f19789d;
                if (cVar6 != null) {
                    cVar6.runCallBack(bundle);
                }
            } else {
                err("InAppBilling", "Unknown purchase state: " + billingResult.getResponseCode());
                bundle.putInt("a4", -1006);
                com.gameloft.android.ANMP.GloftGGHM.iab.c cVar7 = this.f19789d;
                if (cVar7 != null) {
                    cVar7.runCallBack(bundle);
                }
            }
        }
    }

    public boolean isSetupDone() {
        return this.f19787b.isReady();
    }

    public void launchConsumeInvalidProductRequest(Activity activity, com.gameloft.android.ANMP.GloftGGHM.iab.e eVar, com.gameloft.android.ANMP.GloftGGHM.iab.c cVar) {
        launchConsumeProductRequest(activity, eVar, cVar);
    }

    public void launchConsumeProductRequest(Activity activity, com.gameloft.android.ANMP.GloftGGHM.iab.e eVar, com.gameloft.android.ANMP.GloftGGHM.iab.c cVar) {
        dbg("InAppBilling", "[launchConsumeProductRequest]");
        jdump("InAppBilling", eVar.getOriginalJson());
        if (TextUtils.isEmpty(eVar.getPurchaseToken())) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("a7", eVar.getOriginalJson());
        bundle.putString("a8", eVar.getSignature());
        new a(cVar, bundle).execute(activity);
    }

    public void launchPurchaseRequest(Activity activity, String str, com.gameloft.android.ANMP.GloftGGHM.iab.c cVar, String str2) {
        dbg("InAppBilling", "[launchPurchaseRequest]");
        Bundle bundle = new Bundle();
        bundle.putString("a1", str);
        bundle.putString("a6", str2);
        this.f19786a = activity;
        new c(cVar, bundle).execute(activity);
    }

    public void launchQueryProductDetails(Activity activity, com.gameloft.android.ANMP.GloftGGHM.iab.c cVar, String str) {
        dbg("InAppBilling", "[launchQueryProductDetails]");
        ArrayList<String> arrayList = new ArrayList<>();
        ArrayList<String> arrayList2 = new ArrayList<>();
        try {
            jdump("InAppBilling", str);
            if (!TextUtils.isEmpty(str)) {
                JSONArray jSONArray = new JSONObject(str).getJSONArray(GET_STR_CONST(20));
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    if (GMPHelper.getInstance().isItemSkuASubscription(jSONArray.getString(i10))) {
                        arrayList2.add(jSONArray.getString(i10));
                    } else {
                        arrayList.add(jSONArray.getString(i10));
                    }
                }
            }
        } catch (JSONException e10) {
            dbg_exception(e10);
            err("InAppBilling", "Error: " + e10.getMessage());
        }
        if (arrayList.size() == 0 && arrayList2.size() == 0) {
            err("InAppBilling", "[launchQueryProductDetails] No items to request");
            Bundle bundle = new Bundle();
            bundle.putInt("a4", -1010);
            cVar.runCallBack(bundle);
            return;
        }
        if (arrayList.size() > 0 && arrayList2.size() == 0) {
            wrn("InAppBilling", "[launchQueryProductDetails] Only InApps to request");
            Bundle bundle2 = new Bundle();
            bundle2.putStringArrayList("b1", arrayList);
            bundle2.putString("b3", "inapp");
            new d(cVar, bundle2).execute(activity);
            return;
        }
        if (arrayList.size() == 0 && arrayList2.size() > 0) {
            dbg("InAppBilling", "[launchQueryProductDetails] Only Subs to request");
            Bundle bundle3 = new Bundle();
            bundle3.putStringArrayList("b1", arrayList2);
            bundle3.putString("b3", "subs");
            new d(cVar, bundle3).execute(activity);
            return;
        }
        dbg("InAppBilling", "[launchQueryProductDetails] Both InApps and Subs to request");
        Bundle bundle4 = new Bundle();
        bundle4.putStringArrayList("b1", arrayList);
        bundle4.putString("b3", "inapp");
        Bundle bundle5 = new Bundle();
        bundle5.putString("b3", "subs");
        bundle5.putStringArrayList("b1", arrayList2);
        new d(null, bundle4, new d(cVar, bundle5)).execute(activity);
    }

    public void launchQueryPurchases(Activity activity, com.gameloft.android.ANMP.GloftGGHM.iab.c cVar) {
        launchQueryPurchases(activity, cVar, "inapp");
    }

    public void setContext(Context context) {
        this.f19786a = context;
    }

    public void startService(com.gameloft.android.ANMP.GloftGGHM.iab.c cVar, IABAsyncTask iABAsyncTask) {
        dbg("InAppBilling", "[startService] with pending task");
        new b(cVar, new Bundle(), iABAsyncTask).execute(this.f19786a);
    }

    class a extends IABAsyncTask {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        com.gameloft.android.ANMP.GloftGGHM.iab.c f19790d;

        /* JADX INFO: renamed from: com.gameloft.android.ANMP.GloftGGHM.iab.GMPUtils$a$a, reason: collision with other inner class name */
        class C0286a implements ConsumeResponseListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Bundle f19792a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a f19793b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f19794c;

            C0286a(Bundle bundle, a aVar, String str) {
                this.f19792a = bundle;
                this.f19793b = aVar;
                this.f19794c = str;
            }

            @Override // com.android.billingclient.api.ConsumeResponseListener
            public void onConsumeResponse(BillingResult billingResult, String str) {
                if (billingResult.getResponseCode() == 0 || GMPUtils.this.f19787b.isReady()) {
                    if (billingResult.getResponseCode() == 0) {
                        GMPUtils.info("InAppBilling", "ConsumeProducts: Successfully consumed");
                        GMPUtils.OnConsumeSuccess(this.f19794c);
                        return;
                    }
                    return;
                }
                int i10 = this.f19792a.getInt(GMPUtils.GET_STR_CONST(66), 0);
                if (i10 < 3) {
                    GMPUtils gMPUtils = GMPUtils.getInstance();
                    GMPUtils.wrn("InAppBilling", "ConsumeProducts: Trying to initialize the Store Service again, it seems to be disconnected...");
                    try {
                        Thread.sleep(5000L);
                    } catch (Exception e10) {
                        GMPUtils.dbg_exception(e10);
                    }
                    a.this.f19818c.putInt(GMPUtils.GET_STR_CONST(66), i10 + 1);
                    gMPUtils.startService(null, this.f19793b);
                }
            }
        }

        class b implements AcknowledgePurchaseResponseListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Bundle f19796a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a f19797b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f19798c;

            b(Bundle bundle, a aVar, String str) {
                this.f19796a = bundle;
                this.f19797b = aVar;
                this.f19798c = str;
            }

            @Override // com.android.billingclient.api.AcknowledgePurchaseResponseListener
            public void onAcknowledgePurchaseResponse(BillingResult billingResult) {
                if (billingResult.getResponseCode() == 0 || GMPUtils.this.f19787b.isReady()) {
                    if (billingResult.getResponseCode() == 0) {
                        GMPUtils.info("InAppBilling", "ConsumeProducts: Successfully Acknowledged");
                        GMPUtils.OnConsumeSuccess(this.f19798c);
                        return;
                    }
                    return;
                }
                int i10 = this.f19796a.getInt(GMPUtils.GET_STR_CONST(66), 0);
                if (i10 < 3) {
                    GMPUtils gMPUtils = GMPUtils.getInstance();
                    GMPUtils.wrn("InAppBilling", "ConsumeProducts: Trying to initialize the GMP Service again, it seems to be disconnected...");
                    try {
                        Thread.sleep(5000L);
                    } catch (Exception e10) {
                        GMPUtils.dbg_exception(e10);
                    }
                    a.this.f19818c.putInt(GMPUtils.GET_STR_CONST(66), i10 + 1);
                    gMPUtils.startService(null, this.f19797b);
                }
            }
        }

        public a(com.gameloft.android.ANMP.GloftGGHM.iab.c cVar) {
            this.f19790d = cVar;
        }

        @Override // com.gameloft.android.ANMP.GloftGGHM.iab.IABAsyncTask
        protected synchronized Integer a(Bundle bundle) {
            boolean z10 = true;
            if (!GMPUtils.this.f19787b.isReady()) {
                int i10 = bundle.getInt(GMPUtils.GET_STR_CONST(66), 0);
                if (i10 < 3) {
                    GMPUtils gMPUtils = GMPUtils.getInstance();
                    GMPUtils.wrn("InAppBilling", "ConsumeProducts: Trying to initialize the Store Service again, it seems to be disconnected...");
                    try {
                        Thread.sleep(5000L);
                    } catch (Exception e10) {
                        GMPUtils.dbg_exception(e10);
                    }
                    this.f19818c.putInt(GMPUtils.GET_STR_CONST(66), i10 + 1);
                    gMPUtils.startService(null, this);
                }
                return 0;
            }
            GMPUtils.dbg("InAppBilling", "Consuming async task");
            try {
                com.gameloft.android.ANMP.GloftGGHM.iab.e eVar = new com.gameloft.android.ANMP.GloftGGHM.iab.e(bundle.getString("a7"), bundle.getString("a8"));
                if (TextUtils.isEmpty(eVar.getPurchaseToken())) {
                    GMPUtils.wrn("InAppBilling", "Purchase Token is invalid");
                    bundle.clear();
                    bundle.putInt("a4", -1007);
                    com.gameloft.android.ANMP.GloftGGHM.iab.c cVar = this.f19790d;
                    if (cVar != null) {
                        cVar.runCallBack(bundle);
                    }
                    return 0;
                }
                String str = eVar.getProducts().get(0);
                GMPUtils.jdump("InAppBilling", str);
                ProductDetails productDetails = (ProductDetails) GMPUtils.f19784e.get(str);
                if (productDetails != null && !productDetails.getProductType().equals("subs")) {
                    z10 = false;
                }
                if ((GMPHelper.getInstance().isItemIdConsumable(str) || GMPHelper.getInstance().isItemSkuConsumable(str)) && !z10) {
                    GMPUtils.dbg("InAppBilling", "Consuming productId");
                    GMPUtils.this.f19787b.consumeAsync(ConsumeParams.newBuilder().setPurchaseToken(eVar.getPurchaseToken()).build(), new C0286a(bundle, this, str));
                } else if (eVar.isAcknowledged()) {
                    GMPUtils.info("InAppBilling", "ConsumeProducts: purchase was already Acknowledged before");
                } else {
                    GMPUtils.dbg("InAppBilling", "Acknowledging sku");
                    GMPUtils.this.f19787b.acknowledgePurchase(AcknowledgePurchaseParams.newBuilder().setPurchaseToken(eVar.getPurchaseToken()).build(), new b(bundle, this, str));
                }
                return 0;
            } catch (Exception unused) {
                bundle.clear();
                bundle.putInt("a4", -1010);
                com.gameloft.android.ANMP.GloftGGHM.iab.c cVar2 = this.f19790d;
                if (cVar2 != null) {
                    cVar2.runCallBack(bundle);
                }
                return 0;
            }
        }

        public a(com.gameloft.android.ANMP.GloftGGHM.iab.c cVar, Bundle bundle) {
            super(bundle);
            this.f19790d = cVar;
        }
    }

    class c extends IABAsyncTask {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        com.gameloft.android.ANMP.GloftGGHM.iab.c f19805d;

        public c(com.gameloft.android.ANMP.GloftGGHM.iab.c cVar) {
            this.f19805d = cVar;
        }

        @Override // com.gameloft.android.ANMP.GloftGGHM.iab.IABAsyncTask
        protected synchronized Integer a(Bundle bundle) {
            String string = bundle.getString("a1");
            bundle.getString("a6");
            if (!GMPUtils.this.f19787b.isReady()) {
                int i10 = bundle.getInt(GMPUtils.GET_STR_CONST(66), 0);
                if (i10 < 3) {
                    GMPUtils gMPUtils = GMPUtils.getInstance();
                    GMPUtils.wrn("InAppBilling", "Trying to initialize the Store Service again, it seems to be disconnected...");
                    try {
                        Thread.sleep(5000L);
                    } catch (Exception e10) {
                        GMPUtils.dbg_exception(e10);
                    }
                    this.f19818c.putInt(GMPUtils.GET_STR_CONST(66), i10 + 1);
                    gMPUtils.startService(null, this);
                    return 0;
                }
                GMPUtils.dbg("InAppBilling", "Cannot start request purchase, Service is not connected");
                Bundle bundle2 = new Bundle();
                if (this.f19805d != null) {
                    bundle2.putInt("a4", -1010);
                    this.f19805d.runCallBack(bundle2);
                } else {
                    bundle2.putInt(GMPUtils.GET_STR_CONST(2), 2);
                    byte[] bytes = new byte[0];
                    String strGET_STR_CONST = GMPUtils.GET_STR_CONST(7);
                    String str = InAppBilling.f19871k;
                    bundle2.putByteArray(strGET_STR_CONST, str != null ? str.getBytes() : bytes);
                    String strGET_STR_CONST2 = GMPUtils.GET_STR_CONST(15);
                    String str2 = InAppBilling.f19871k;
                    bundle2.putByteArray(strGET_STR_CONST2, str2 != null ? str2.getBytes() : bytes);
                    String strGET_STR_CONST3 = GMPUtils.GET_STR_CONST(22);
                    String str3 = InAppBilling.f19875o;
                    bundle2.putByteArray(strGET_STR_CONST3, str3 != null ? str3.getBytes() : bytes);
                    String strGET_STR_CONST4 = GMPUtils.GET_STR_CONST(16);
                    String str4 = InAppBilling.f19874n;
                    if (str4 != null) {
                        bytes = str4.getBytes();
                    }
                    bundle2.putByteArray(strGET_STR_CONST4, bytes);
                    String responseDesc = GMPUtils.this.getResponseDesc(-1010);
                    bundle.putByteArray(GMPUtils.GET_STR_CONST(34), responseDesc != null ? responseDesc.getBytes() : null);
                    bundle.putInt(GMPUtils.GET_STR_CONST(33), -1010);
                    bundle2.putInt(GMPUtils.GET_STR_CONST(4), 1);
                    bundle2.putInt(GMPUtils.GET_STR_CONST(3), -3);
                    try {
                    } catch (Exception e11) {
                        GMPUtils.err("InAppBilling", "A: Error invoking reflex method " + e11.getMessage());
                    }
                }
                return 0;
            }
            GMPUtils.info("InAppBilling", "launchPurchaseFlow");
            bundle.clear();
            ProductDetails productDetails = (ProductDetails) GMPUtils.f19784e.get(string);
            if (productDetails != null) {
                BillingFlowParams.Builder builderNewBuilder = BillingFlowParams.newBuilder();
                BillingFlowParams.ProductDetailsParams.Builder builderNewBuilder2 = BillingFlowParams.ProductDetailsParams.newBuilder();
                GMPUtils.info("InAppBilling", "Buying  item: " + string);
                if (GMPHelper.getInstance().isItemSkuASubscription(string)) {
                    if (!productDetails.getProductType().equals("subs")) {
                        GMPUtils.err("InAppBilling", "Buy subscription but the product is one-time purchase");
                        bundle.putInt("a4", 4);
                        com.gameloft.android.ANMP.GloftGGHM.iab.c cVar = this.f19805d;
                        if (cVar != null) {
                            cVar.runCallBack(bundle);
                        }
                        return 0;
                    }
                    GMPUtils.info("InAppBilling", "Its a subscription ");
                    List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails = productDetails.getSubscriptionOfferDetails();
                    if (subscriptionOfferDetails != null && !subscriptionOfferDetails.isEmpty()) {
                        String offerToken = "";
                        Iterator<ProductDetails.SubscriptionOfferDetails> it = subscriptionOfferDetails.iterator();
                        while (it.hasNext()) {
                            offerToken = it.next().getOfferToken();
                            if (!offerToken.isEmpty()) {
                                break;
                            }
                        }
                        if (TextUtils.isEmpty(offerToken)) {
                            GMPUtils.err("InAppBilling", "Selected Offer Token is empty");
                            bundle.putInt("a4", 4);
                            com.gameloft.android.ANMP.GloftGGHM.iab.c cVar2 = this.f19805d;
                            if (cVar2 != null) {
                                cVar2.runCallBack(bundle);
                            }
                            return 0;
                        }
                        builderNewBuilder2.setOfferToken(offerToken);
                    }
                    if (subscriptionOfferDetails == null) {
                        GMPUtils.err("InAppBilling", "Buy subscription but the product is non-subscription products");
                    } else {
                        GMPUtils.err("InAppBilling", "Subscription is not available for current user");
                    }
                    bundle.putInt("a4", 4);
                    com.gameloft.android.ANMP.GloftGGHM.iab.c cVar3 = this.f19805d;
                    if (cVar3 != null) {
                        cVar3.runCallBack(bundle);
                    }
                    return 0;
                }
                bundle.clear();
                String strGET_ACCOUNT_ID = GMPUtils.GET_ACCOUNT_ID(26);
                if (!TextUtils.isEmpty(strGET_ACCOUNT_ID)) {
                    builderNewBuilder.setObfuscatedAccountId(strGET_ACCOUNT_ID);
                }
                BillingFlowParams.ProductDetailsParams productDetailsParamsBuild = builderNewBuilder2.setProductDetails(productDetails).build();
                ArrayList arrayList = new ArrayList();
                arrayList.add(productDetailsParamsBuild);
                BillingResult billingResultLaunchBillingFlow = GMPUtils.this.f19787b.launchBillingFlow(SUtils.getActivity(), builderNewBuilder.setProductDetailsParamsList(arrayList).build());
                if (billingResultLaunchBillingFlow.getResponseCode() == 0) {
                    GMPUtils.this.f19789d = this.f19805d;
                    return 0;
                }
                GMPUtils.err("InAppBilling", "Unable to buy item, Error response: " + billingResultLaunchBillingFlow.getResponseCode());
                bundle.putInt("a4", billingResultLaunchBillingFlow.getResponseCode());
            } else {
                GMPUtils.err("InAppBilling", "item productDetails is empty ");
                bundle.putInt("a4", 4);
            }
            com.gameloft.android.ANMP.GloftGGHM.iab.c cVar4 = this.f19805d;
            if (cVar4 != null) {
                cVar4.runCallBack(bundle);
            }
            return 0;
        }

        public c(com.gameloft.android.ANMP.GloftGGHM.iab.c cVar, Bundle bundle) {
            super(bundle);
            this.f19805d = cVar;
        }
    }

    class e extends IABAsyncTask {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        com.gameloft.android.ANMP.GloftGGHM.iab.c f19812d;

        class a implements PurchasesResponseListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Bundle f19814a;

            a(Bundle bundle) {
                this.f19814a = bundle;
            }

            @Override // com.android.billingclient.api.PurchasesResponseListener
            public void onQueryPurchasesResponse(BillingResult billingResult, List<Purchase> list) {
                com.gameloft.android.ANMP.GloftGGHM.iab.e eVarVp;
                if (billingResult.getResponseCode() != 0) {
                    GMPUtils.err("InAppBilling", "getPurchases() failed: " + billingResult.getResponseCode());
                    this.f19814a.putInt("a4", -1003);
                    com.gameloft.android.ANMP.GloftGGHM.iab.c cVar = e.this.f19812d;
                    if (cVar != null) {
                        cVar.runCallBack(this.f19814a);
                        return;
                    }
                    return;
                }
                int size = list.size();
                int i10 = 0;
                for (Purchase purchase : list) {
                    String originalJson = purchase.getOriginalJson();
                    String signature = purchase.getSignature();
                    try {
                        eVarVp = s.vp(originalJson, signature);
                    } catch (Exception e10) {
                        GMPUtils.dbg_exception(e10);
                        eVarVp = null;
                    }
                    if (eVarVp == null) {
                        GMPUtils.err("InAppBilling", "Purchase signature verification **FAILED**. Not adding item.");
                        if (originalJson != null) {
                            GMPUtils.jdump("InAppBilling", originalJson);
                        }
                        if (signature != null) {
                            GMPUtils.jdump("InAppBilling", signature);
                        }
                        this.f19814a.putInt("a4", -1003);
                        com.gameloft.android.ANMP.GloftGGHM.iab.c cVar2 = e.this.f19812d;
                        if (cVar2 != null) {
                            cVar2.runCallBack(this.f19814a);
                        }
                    } else {
                        GMPUtils.dbg("InAppBilling", "Sku is owned: " + eVarVp.getProducts().get(0));
                        this.f19814a.putInt("a4", 0);
                        this.f19814a.putString("a7", originalJson);
                        this.f19814a.putString("a8", signature);
                        i10++;
                        this.f19814a.putInt("b4", i10);
                        this.f19814a.putInt("b5", size);
                        com.gameloft.android.ANMP.GloftGGHM.iab.c cVar3 = e.this.f19812d;
                        if (cVar3 != null) {
                            cVar3.runCallBack(this.f19814a);
                        }
                    }
                }
            }
        }

        public e(com.gameloft.android.ANMP.GloftGGHM.iab.c cVar) {
            this.f19812d = cVar;
        }

        @Override // com.gameloft.android.ANMP.GloftGGHM.iab.IABAsyncTask
        protected synchronized Integer a(Bundle bundle) {
            if (!GMPUtils.this.f19787b.isReady()) {
                GMPUtils gMPUtils = GMPUtils.getInstance();
                GMPUtils.wrn("InAppBilling", "Trying to initialize the Store Service again, it seems to be disconnected...");
                try {
                    Thread.sleep(5000L);
                } catch (Exception e10) {
                    GMPUtils.dbg_exception(e10);
                }
                gMPUtils.startService(null, this);
                return 0;
            }
            GMPUtils.dbg("InAppBilling", "Querying purchases owned " + bundle.getString("b3"));
            String string = bundle.getString("b3");
            if (string == null) {
                GMPUtils.err("InAppBilling", "queryPurchases terminated");
                return 0;
            }
            bundle.clear();
            GMPUtils.this.f19787b.queryPurchasesAsync(QueryPurchasesParams.newBuilder().setProductType(string).build(), new a(bundle));
            return 0;
        }

        public e(com.gameloft.android.ANMP.GloftGGHM.iab.c cVar, Bundle bundle) {
            super(bundle);
            this.f19812d = cVar;
        }
    }

    public void launchQueryPurchases(Activity activity, com.gameloft.android.ANMP.GloftGGHM.iab.c cVar, String str) {
        dbg("InAppBilling", "[launchQueryPurchases]");
        Bundle bundle = new Bundle();
        bundle.putString("b3", str);
        new e(cVar, bundle).execute(activity);
    }

    class b extends IABAsyncTask {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        com.gameloft.android.ANMP.GloftGGHM.iab.c f19800d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        IABAsyncTask f19801e;

        class a implements BillingClientStateListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Bundle f19803a;

            a(Bundle bundle) {
                this.f19803a = bundle;
            }

            @Override // com.android.billingclient.api.BillingClientStateListener
            public void onBillingServiceDisconnected() {
                GMPUtils.dbg("InAppBilling", "Billing service disconnected.");
                InAppBilling.f19881u = 2;
                GMPUtils.this.f19787b.endConnection();
                GMPUtils.this.a();
            }

            @Override // com.android.billingclient.api.BillingClientStateListener
            public void onBillingSetupFinished(BillingResult billingResult) {
                GMPUtils.dbg("InAppBilling", "Billing service connected.");
                if (billingResult.getResponseCode() != 0) {
                    this.f19803a.putInt("a4", billingResult.getResponseCode());
                    GMPUtils.err("InAppBilling", "Billing Setup Finished with error : " + billingResult.getDebugMessage());
                    if (billingResult.getResponseCode() == -1) {
                        GMPUtils.this.f19787b.endConnection();
                        GMPUtils.this.a();
                    }
                } else {
                    this.f19803a.putInt("a4", 0);
                    GMPUtils.dbg("InAppBilling", "In-app billing supported");
                    int responseCode = GMPUtils.this.f19787b.isFeatureSupported(BillingClient.FeatureType.SUBSCRIPTIONS).getResponseCode();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Subscriptions are ");
                    sb2.append(responseCode == 0 ? "supported" : "not supported");
                    GMPUtils.dbg("InAppBilling", sb2.toString());
                }
                com.gameloft.android.ANMP.GloftGGHM.iab.c cVar = b.this.f19800d;
                if (cVar != null) {
                    cVar.runCallBack(this.f19803a);
                }
                b bVar = b.this;
                IABAsyncTask iABAsyncTask = bVar.f19801e;
                if (iABAsyncTask != null) {
                    iABAsyncTask.execute(GMPUtils.this.f19786a);
                }
            }
        }

        public b(com.gameloft.android.ANMP.GloftGGHM.iab.c cVar, Bundle bundle, IABAsyncTask iABAsyncTask) {
            super(bundle);
            this.f19800d = cVar;
            this.f19801e = iABAsyncTask;
        }

        @Override // com.gameloft.android.ANMP.GloftGGHM.iab.IABAsyncTask
        protected synchronized Integer a(Bundle bundle) {
            try {
                GMPUtils.dbg("InAppBilling", "Starting in-app billing setup.");
                bundle.clear();
                if (!GMPUtils.this.f19787b.isReady()) {
                    GMPUtils.this.f19787b.startConnection(new a(bundle));
                    return 0;
                }
                GMPUtils.dbg("InAppBilling", "Service already connected");
                com.gameloft.android.ANMP.GloftGGHM.iab.c cVar = this.f19800d;
                if (cVar != null) {
                    cVar.runCallBack(bundle);
                }
                IABAsyncTask iABAsyncTask = this.f19801e;
                if (iABAsyncTask != null) {
                    iABAsyncTask.execute(GMPUtils.this.f19786a);
                }
                return 0;
            } catch (Throwable th) {
                throw th;
            }
        }

        public b(com.gameloft.android.ANMP.GloftGGHM.iab.c cVar, Bundle bundle) {
            super(bundle);
            this.f19801e = null;
            this.f19800d = cVar;
        }
    }

    class d extends IABAsyncTask {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        com.gameloft.android.ANMP.GloftGGHM.iab.c f19807d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        IABAsyncTask f19808e;

        class a implements ProductDetailsResponseListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Bundle f19810a;

            a(Bundle bundle) {
                this.f19810a = bundle;
            }

            /* JADX WARN: Can't wrap try/catch for region: R(7:23|(2:48|25)(2:28|(2:49|30)(4:47|35|51|50))|43|31|52|50|21) */
            /* JADX WARN: Code restructure failed: missing block: B:33:0x012e, code lost:
            
                r2 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:34:0x012f, code lost:
            
                com.gameloft.android.ANMP.GloftGGHM.iab.GMPUtils.dbg_exception(r2);
             */
            @Override // com.android.billingclient.api.ProductDetailsResponseListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onProductDetailsResponse(com.android.billingclient.api.BillingResult r12, com.android.billingclient.api.QueryProductDetailsResult r13) {
                /*
                    Method dump skipped, instruction units count: 359
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.gameloft.android.ANMP.GloftGGHM.iab.GMPUtils.d.a.onProductDetailsResponse(com.android.billingclient.api.BillingResult, com.android.billingclient.api.QueryProductDetailsResult):void");
            }
        }

        public d(com.gameloft.android.ANMP.GloftGGHM.iab.c cVar, Bundle bundle, IABAsyncTask iABAsyncTask) {
            super(bundle);
            this.f19807d = cVar;
            this.f19808e = iABAsyncTask;
        }

        @Override // com.gameloft.android.ANMP.GloftGGHM.iab.IABAsyncTask
        protected synchronized Integer a(Bundle bundle) {
            if (!GMPUtils.this.f19787b.isReady()) {
                int i10 = bundle.getInt(GMPUtils.GET_STR_CONST(66), 0);
                if (i10 < 3) {
                    GMPUtils gMPUtils = GMPUtils.getInstance();
                    GMPUtils.wrn("InAppBilling", "Trying to initialize the Store Service again, it seems to be disconnected...");
                    try {
                        Thread.sleep(5000L);
                    } catch (Exception e10) {
                        GMPUtils.dbg_exception(e10);
                    }
                    this.f19818c.putInt(GMPUtils.GET_STR_CONST(66), i10 + 1);
                    gMPUtils.startService(null, this);
                } else {
                    GMPUtils.wrn("InAppBilling", "Aborting task");
                    bundle.clear();
                    bundle.putInt("a4", -1010);
                    com.gameloft.android.ANMP.GloftGGHM.iab.c cVar = this.f19807d;
                    if (cVar != null) {
                        cVar.runCallBack(bundle);
                    } else if (this.f19808e != null) {
                        GMPUtils.dbg("InAppBilling", "Executing pending by failed task");
                        this.f19808e.execute(GMPUtils.this.f19786a);
                    }
                }
                return 0;
            }
            ArrayList<String> stringArrayList = bundle.getStringArrayList("b1");
            String string = bundle.getString("b3");
            ArrayList arrayList = new ArrayList();
            if (stringArrayList != null) {
                Iterator<String> it = stringArrayList.iterator();
                while (it.hasNext()) {
                    arrayList.add(QueryProductDetailsParams.Product.newBuilder().setProductId(it.next()).setProductType(string).build());
                }
            }
            if (arrayList.size() != 0) {
                GMPUtils.dbg("InAppBilling", "Calling queryProductDetailsAsync for " + string);
                QueryProductDetailsParams.Builder builderNewBuilder = QueryProductDetailsParams.newBuilder();
                builderNewBuilder.setProductList(arrayList);
                GMPUtils.this.f19787b.queryProductDetailsAsync(builderNewBuilder.build(), new a(bundle));
                return 0;
            }
            GMPUtils.wrn("InAppBilling", "productList null or empty");
            bundle.clear();
            bundle.putInt("a4", -1010);
            com.gameloft.android.ANMP.GloftGGHM.iab.c cVar2 = this.f19807d;
            if (cVar2 != null) {
                cVar2.runCallBack(bundle);
            } else if (this.f19808e != null) {
                GMPUtils.dbg("InAppBilling", "Executing pending by failed task");
                this.f19808e.execute(GMPUtils.this.f19786a);
            }
            return 0;
        }

        public d(com.gameloft.android.ANMP.GloftGGHM.iab.c cVar, Bundle bundle) {
            super(bundle);
            this.f19808e = null;
            this.f19807d = cVar;
        }
    }

    public void startService(com.gameloft.android.ANMP.GloftGGHM.iab.c cVar) {
        dbg("InAppBilling", "[startService]");
        new b(cVar, new Bundle()).execute(this.f19786a);
    }

    public void launchPurchaseRequest(Activity activity, com.gameloft.android.ANMP.GloftGGHM.iab.c cVar, Bundle bundle) {
        dbg("InAppBilling", "[launchPurchaseRequest] with CB and bundle");
        new c(cVar, bundle).execute(activity);
    }
}
