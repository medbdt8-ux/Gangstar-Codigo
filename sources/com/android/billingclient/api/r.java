package com.android.billingclient.api;

import com.android.billingclient.api.BillingResult;

/* JADX INFO: loaded from: classes3.dex */
abstract class r {
    static final BillingResult A;
    static final BillingResult B;
    static final BillingResult C;
    static final BillingResult D;
    static final BillingResult E;
    static final BillingResult F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final BillingResult f6080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final BillingResult f6081b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final BillingResult f6082c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final BillingResult f6083d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final BillingResult f6084e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final BillingResult f6085f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final BillingResult f6086g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final BillingResult f6087h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final BillingResult f6088i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final BillingResult f6089j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final BillingResult f6090k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final BillingResult f6091l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final BillingResult f6092m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final BillingResult f6093n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final BillingResult f6094o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final BillingResult f6095p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final BillingResult f6096q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final BillingResult f6097r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final BillingResult f6098s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final BillingResult f6099t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final BillingResult f6100u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final BillingResult f6101v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final BillingResult f6102w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final BillingResult f6103x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final BillingResult f6104y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    static final BillingResult f6105z;

    static {
        BillingResult.Builder builderNewBuilder = BillingResult.newBuilder();
        builderNewBuilder.setResponseCode(3);
        builderNewBuilder.setDebugMessage("Google Play In-app Billing API version is less than 3");
        builderNewBuilder.build();
        BillingResult.Builder builderNewBuilder2 = BillingResult.newBuilder();
        builderNewBuilder2.setResponseCode(3);
        builderNewBuilder2.setDebugMessage("Google Play In-app Billing API version is less than 9");
        f6080a = builderNewBuilder2.build();
        BillingResult.Builder builderNewBuilder3 = BillingResult.newBuilder();
        builderNewBuilder3.setResponseCode(3);
        builderNewBuilder3.setDebugMessage("Billing service unavailable on device.");
        f6081b = builderNewBuilder3.build();
        BillingResult.Builder builderNewBuilder4 = BillingResult.newBuilder();
        builderNewBuilder4.setResponseCode(2);
        builderNewBuilder4.setDebugMessage("Billing service unavailable on device.");
        f6082c = builderNewBuilder4.build();
        BillingResult.Builder builderNewBuilder5 = BillingResult.newBuilder();
        builderNewBuilder5.setResponseCode(5);
        builderNewBuilder5.setDebugMessage("Client is already in the process of connecting to billing service.");
        f6083d = builderNewBuilder5.build();
        BillingResult.Builder builderNewBuilder6 = BillingResult.newBuilder();
        builderNewBuilder6.setResponseCode(5);
        builderNewBuilder6.setDebugMessage("The list of SKUs can't be empty.");
        builderNewBuilder6.build();
        BillingResult.Builder builderNewBuilder7 = BillingResult.newBuilder();
        builderNewBuilder7.setResponseCode(5);
        builderNewBuilder7.setDebugMessage("SKU type can't be empty.");
        builderNewBuilder7.build();
        BillingResult.Builder builderNewBuilder8 = BillingResult.newBuilder();
        builderNewBuilder8.setResponseCode(5);
        builderNewBuilder8.setDebugMessage("Product type can't be empty.");
        f6084e = builderNewBuilder8.build();
        BillingResult.Builder builderNewBuilder9 = BillingResult.newBuilder();
        builderNewBuilder9.setResponseCode(-2);
        builderNewBuilder9.setDebugMessage("Client does not support extra params.");
        f6085f = builderNewBuilder9.build();
        BillingResult.Builder builderNewBuilder10 = BillingResult.newBuilder();
        builderNewBuilder10.setResponseCode(5);
        builderNewBuilder10.setDebugMessage("Invalid purchase token.");
        f6086g = builderNewBuilder10.build();
        BillingResult.Builder builderNewBuilder11 = BillingResult.newBuilder();
        builderNewBuilder11.setResponseCode(6);
        builderNewBuilder11.setDebugMessage("An internal error occurred.");
        f6087h = builderNewBuilder11.build();
        BillingResult.Builder builderNewBuilder12 = BillingResult.newBuilder();
        builderNewBuilder12.setResponseCode(5);
        builderNewBuilder12.setDebugMessage("SKU can't be null.");
        builderNewBuilder12.build();
        BillingResult.Builder builderNewBuilder13 = BillingResult.newBuilder();
        builderNewBuilder13.setResponseCode(0);
        f6088i = builderNewBuilder13.build();
        BillingResult.Builder builderNewBuilder14 = BillingResult.newBuilder();
        builderNewBuilder14.setResponseCode(-1);
        builderNewBuilder14.setDebugMessage("Service connection is disconnected.");
        f6089j = builderNewBuilder14.build();
        BillingResult.Builder builderNewBuilder15 = BillingResult.newBuilder();
        builderNewBuilder15.setResponseCode(2);
        builderNewBuilder15.setDebugMessage("Timeout communicating with service.");
        f6090k = builderNewBuilder15.build();
        BillingResult.Builder builderNewBuilder16 = BillingResult.newBuilder();
        builderNewBuilder16.setResponseCode(-2);
        builderNewBuilder16.setDebugMessage("Client does not support subscriptions.");
        f6091l = builderNewBuilder16.build();
        BillingResult.Builder builderNewBuilder17 = BillingResult.newBuilder();
        builderNewBuilder17.setResponseCode(-2);
        builderNewBuilder17.setDebugMessage("Client does not support subscriptions update.");
        f6092m = builderNewBuilder17.build();
        BillingResult.Builder builderNewBuilder18 = BillingResult.newBuilder();
        builderNewBuilder18.setResponseCode(-2);
        builderNewBuilder18.setDebugMessage("Client does not support get purchase history.");
        builderNewBuilder18.build();
        BillingResult.Builder builderNewBuilder19 = BillingResult.newBuilder();
        builderNewBuilder19.setResponseCode(-2);
        builderNewBuilder19.setDebugMessage("Client does not support price change confirmation.");
        f6093n = builderNewBuilder19.build();
        BillingResult.Builder builderNewBuilder20 = BillingResult.newBuilder();
        builderNewBuilder20.setResponseCode(-2);
        builderNewBuilder20.setDebugMessage("Play Store version installed does not support cross selling products.");
        f6094o = builderNewBuilder20.build();
        BillingResult.Builder builderNewBuilder21 = BillingResult.newBuilder();
        builderNewBuilder21.setResponseCode(-2);
        builderNewBuilder21.setDebugMessage("Client does not support multi-item purchases.");
        f6095p = builderNewBuilder21.build();
        BillingResult.Builder builderNewBuilder22 = BillingResult.newBuilder();
        builderNewBuilder22.setResponseCode(-2);
        builderNewBuilder22.setDebugMessage("Client does not support offer_id_token.");
        f6096q = builderNewBuilder22.build();
        BillingResult.Builder builderNewBuilder23 = BillingResult.newBuilder();
        builderNewBuilder23.setResponseCode(-2);
        builderNewBuilder23.setDebugMessage("Client does not support ProductDetails.");
        f6097r = builderNewBuilder23.build();
        BillingResult.Builder builderNewBuilder24 = BillingResult.newBuilder();
        builderNewBuilder24.setResponseCode(-2);
        builderNewBuilder24.setDebugMessage("Client does not support in-app messages.");
        f6098s = builderNewBuilder24.build();
        BillingResult.Builder builderNewBuilder25 = BillingResult.newBuilder();
        builderNewBuilder25.setResponseCode(-2);
        builderNewBuilder25.setDebugMessage("Client does not support user choice billing.");
        builderNewBuilder25.build();
        BillingResult.Builder builderNewBuilder26 = BillingResult.newBuilder();
        builderNewBuilder26.setResponseCode(-2);
        builderNewBuilder26.setDebugMessage("Play Store version installed does not support external offer.");
        f6099t = builderNewBuilder26.build();
        BillingResult.Builder builderNewBuilder27 = BillingResult.newBuilder();
        builderNewBuilder27.setResponseCode(-2);
        builderNewBuilder27.setDebugMessage("Play Store version installed does not support multi-item purchases with season pass in one cart.");
        f6100u = builderNewBuilder27.build();
        BillingResult.Builder builderNewBuilder28 = BillingResult.newBuilder();
        builderNewBuilder28.setResponseCode(-2);
        builderNewBuilder28.setDebugMessage("Play Store version installed does not support querying AutoPay plan purchase.");
        f6101v = builderNewBuilder28.build();
        BillingResult.Builder builderNewBuilder29 = BillingResult.newBuilder();
        builderNewBuilder29.setResponseCode(-2);
        builderNewBuilder29.setDebugMessage("Play Store version installed does not support including suspended subscriptions.");
        f6102w = builderNewBuilder29.build();
        BillingResult.Builder builderNewBuilder30 = BillingResult.newBuilder();
        builderNewBuilder30.setResponseCode(5);
        builderNewBuilder30.setDebugMessage("Unknown feature");
        f6103x = builderNewBuilder30.build();
        BillingResult.Builder builderNewBuilder31 = BillingResult.newBuilder();
        builderNewBuilder31.setResponseCode(-2);
        builderNewBuilder31.setDebugMessage("Play Store version installed does not support get billing config.");
        f6104y = builderNewBuilder31.build();
        BillingResult.Builder builderNewBuilder32 = BillingResult.newBuilder();
        builderNewBuilder32.setResponseCode(-2);
        builderNewBuilder32.setDebugMessage("Query product details with serialized docid is not supported.");
        f6105z = builderNewBuilder32.build();
        BillingResult.Builder builderNewBuilder33 = BillingResult.newBuilder();
        builderNewBuilder33.setResponseCode(-2);
        builderNewBuilder33.setDebugMessage("Play Store version installed does not support launching external offer flow.");
        A = builderNewBuilder33.build();
        BillingResult.Builder builderNewBuilder34 = BillingResult.newBuilder();
        builderNewBuilder34.setResponseCode(4);
        builderNewBuilder34.setDebugMessage("Item is unavailable for purchase.");
        B = builderNewBuilder34.build();
        BillingResult.Builder builderNewBuilder35 = BillingResult.newBuilder();
        builderNewBuilder35.setResponseCode(-2);
        builderNewBuilder35.setDebugMessage("Query product details with developer specified account is not supported.");
        C = builderNewBuilder35.build();
        BillingResult.Builder builderNewBuilder36 = BillingResult.newBuilder();
        builderNewBuilder36.setResponseCode(-2);
        builderNewBuilder36.setDebugMessage("Play Store version installed does not support alternative billing only.");
        D = builderNewBuilder36.build();
        BillingResult.Builder builderNewBuilder37 = BillingResult.newBuilder();
        builderNewBuilder37.setResponseCode(5);
        builderNewBuilder37.setDebugMessage("To use this API you must specify a PurchasesUpdateListener when initializing a BillingClient.");
        E = builderNewBuilder37.build();
        BillingResult.Builder builderNewBuilder38 = BillingResult.newBuilder();
        builderNewBuilder38.setResponseCode(6);
        builderNewBuilder38.setDebugMessage("An error occurred while retrieving billing override.");
        F = builderNewBuilder38.build();
        BillingResult.Builder builderNewBuilder39 = BillingResult.newBuilder();
        builderNewBuilder39.setResponseCode(-2);
        builderNewBuilder39.setDebugMessage("Play Store version installed does not support the provided billing program.");
        builderNewBuilder39.build();
    }

    static BillingResult a(int i10, String str) {
        BillingResult.Builder builderNewBuilder = BillingResult.newBuilder();
        builderNewBuilder.setResponseCode(i10);
        builderNewBuilder.setDebugMessage(str);
        return builderNewBuilder.build();
    }
}
