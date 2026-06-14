package com.gameloft.android.ANMP.GloftGGHM.iab;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.work.WorkRequest;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.gameloft.android.ANMP.GloftGGHM.R;
import com.gameloft.android.ANMP.GloftGGHM.iab.common.Base64;
import com.gameloft.android.ANMP.GloftGGHM.iab.utils.SUtils;
import com.ironsource.C3411b4;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class GMPHelper extends IABTransaction implements PurchasesUpdatedListener {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static GMPHelper f19736q;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f19738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f19739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f19740e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    com.gameloft.android.ANMP.GloftGGHM.iab.d f19741f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f19742g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    com.gameloft.android.ANMP.GloftGGHM.iab.c f19743h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    com.gameloft.android.ANMP.GloftGGHM.iab.c f19744i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    com.gameloft.android.ANMP.GloftGGHM.iab.c f19745j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    com.gameloft.android.ANMP.GloftGGHM.iab.c f19746k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    com.gameloft.android.ANMP.GloftGGHM.iab.c f19747l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    com.gameloft.android.ANMP.GloftGGHM.iab.c f19748m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    com.gameloft.android.ANMP.GloftGGHM.iab.c f19749n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    com.gameloft.android.ANMP.GloftGGHM.iab.c f19750o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static HashMap f19735p = new HashMap();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static Vector f19737r = new Vector();

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f19751a;

        /* JADX INFO: renamed from: com.gameloft.android.ANMP.GloftGGHM.iab.GMPHelper$a$a, reason: collision with other inner class name */
        class ViewOnClickListenerC0285a implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ IABDialog f19753a;

            ViewOnClickListenerC0285a(IABDialog iABDialog) {
                this.f19753a = iABDialog;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f19753a.dismiss();
                Bundle bundle = new Bundle();
                bundle.putInt(GMPHelper.GET_STR_CONST(2), 2);
                byte[] bytes = new byte[0];
                String strGET_STR_CONST = GMPHelper.GET_STR_CONST(7);
                String str = a.this.f19751a;
                bundle.putByteArray(strGET_STR_CONST, str != null ? str.getBytes() : bytes);
                String strGET_STR_CONST2 = GMPHelper.GET_STR_CONST(15);
                String str2 = a.this.f19751a;
                bundle.putByteArray(strGET_STR_CONST2, str2 != null ? str2.getBytes() : bytes);
                String strGET_STR_CONST3 = GMPHelper.GET_STR_CONST(22);
                String str3 = InAppBilling.f19875o;
                bundle.putByteArray(strGET_STR_CONST3, str3 != null ? str3.getBytes() : bytes);
                String strGET_STR_CONST4 = GMPHelper.GET_STR_CONST(16);
                String str4 = InAppBilling.f19874n;
                if (str4 != null) {
                    bytes = str4.getBytes();
                }
                bundle.putByteArray(strGET_STR_CONST4, bytes);
                bundle.putInt(GMPHelper.GET_STR_CONST(4), 1);
                bundle.putInt(GMPHelper.GET_STR_CONST(3), -1);
                try {
                } catch (Exception e10) {
                    GMPHelper.err("InAppBilling", "A: Error invoking reflex method " + e10.getMessage());
                }
            }
        }

        a(String str) {
            this.f19751a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10 = R.string.f19690v2;
            int i11 = R.string.T1;
            IABDialog iABDialogCreateDialog = IABDialog.createDialog(SUtils.getActivity(), IABDialog.f19823h, i10);
            iABDialogCreateDialog.setTittle(i11);
            iABDialogCreateDialog.setButton(1, R.string.R1, new ViewOnClickListenerC0285a(iABDialogCreateDialog));
            iABDialogCreateDialog.show();
        }
    }

    class b extends com.gameloft.android.ANMP.GloftGGHM.iab.c {
        b() {
        }

        @Override // com.gameloft.android.ANMP.GloftGGHM.iab.c
        public void runCallBack(Bundle bundle) {
            com.gameloft.android.ANMP.GloftGGHM.iab.b bVar = new com.gameloft.android.ANMP.GloftGGHM.iab.b(bundle.getInt("a4"), bundle.getString("a5"));
            GMPHelper.jdump("InAppBilling", bVar.getMessage());
            String string = bundle.getString(GMPHelper.GET_STR_CONST(19));
            GMPHelper.jdump("InAppBilling", string);
            bundle.clear();
            bundle.putInt(GMPHelper.GET_STR_CONST(2), 15);
            byte[] bytes = new byte[0];
            String strGET_STR_CONST = GMPHelper.GET_STR_CONST(15);
            String str = InAppBilling.f19871k;
            bundle.putByteArray(strGET_STR_CONST, str != null ? str.getBytes() : bytes);
            String strGET_STR_CONST2 = GMPHelper.GET_STR_CONST(22);
            String str2 = InAppBilling.f19875o;
            bundle.putByteArray(strGET_STR_CONST2, str2 != null ? str2.getBytes() : bytes);
            String strGET_STR_CONST3 = GMPHelper.GET_STR_CONST(16);
            String str3 = InAppBilling.f19874n;
            bundle.putByteArray(strGET_STR_CONST3, str3 != null ? str3.getBytes() : bytes);
            bundle.putInt(GMPHelper.GET_STR_CONST(4), 1);
            String strGET_STR_CONST4 = GMPHelper.GET_STR_CONST(3);
            if (bVar.isSuccess()) {
                bytes = string.getBytes();
            }
            bundle.putByteArray(strGET_STR_CONST4, bytes);
            try {
            } catch (Exception e10) {
                GMPHelper.err("InAppBilling", "A: Error invoking reflex method " + e10.getMessage());
            }
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f19756a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f19757b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f19758c;

        class a implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ IABDialog f19760a;

            a(IABDialog iABDialog) {
                this.f19760a = iABDialog;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                GMPUtils gMPUtils = GMPUtils.getInstance();
                gMPUtils.startService(GMPHelper.this.f19743h);
                try {
                    Thread.sleep(100L);
                } catch (Exception e10) {
                    GMPHelper.dbg_exception(e10);
                }
                this.f19760a.dismiss();
                Bundle bundle = new Bundle();
                bundle.putInt(GMPHelper.GET_STR_CONST(2), 2);
                byte[] bytes = new byte[0];
                String strGET_STR_CONST = GMPHelper.GET_STR_CONST(7);
                String str = c.this.f19758c;
                bundle.putByteArray(strGET_STR_CONST, str != null ? str.getBytes() : bytes);
                String strGET_STR_CONST2 = GMPHelper.GET_STR_CONST(15);
                String str2 = c.this.f19758c;
                bundle.putByteArray(strGET_STR_CONST2, str2 != null ? str2.getBytes() : bytes);
                String strGET_STR_CONST3 = GMPHelper.GET_STR_CONST(22);
                String str3 = InAppBilling.f19875o;
                bundle.putByteArray(strGET_STR_CONST3, str3 != null ? str3.getBytes() : bytes);
                String strGET_STR_CONST4 = GMPHelper.GET_STR_CONST(16);
                String str4 = InAppBilling.f19874n;
                if (str4 != null) {
                    bytes = str4.getBytes();
                }
                bundle.putByteArray(strGET_STR_CONST4, bytes);
                int i10 = InAppBilling.f19882v == 3 ? -1008 : -1005;
                String responseDesc = gMPUtils.getResponseDesc(i10);
                bundle.putByteArray(GMPHelper.GET_STR_CONST(34), responseDesc != null ? responseDesc.getBytes() : null);
                bundle.putInt(GMPHelper.GET_STR_CONST(33), i10);
                bundle.putInt(GMPHelper.GET_STR_CONST(4), 1);
                bundle.putInt(GMPHelper.GET_STR_CONST(3), -2);
                try {
                } catch (Exception e11) {
                    GMPHelper.err("InAppBilling", "A: Error invoking reflex method " + e11.getMessage());
                }
            }
        }

        class b implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ IABDialog f19762a;

            b(IABDialog iABDialog) {
                this.f19762a = iABDialog;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f19762a.dismiss();
                GMPHelper.info("InAppBilling", "isBillingSupported()");
                GMPUtils.getInstance().startService(GMPHelper.this.f19743h);
                try {
                    Thread.sleep(2000L);
                } catch (Exception e10) {
                    GMPHelper.dbg_exception(e10);
                }
                GMPHelper.info("InAppBilling", "isBillingSupported() after sleep");
                InAppBilling.getInstance().c();
                if (InAppBilling.f19882v != 3 && InAppBilling.f19881u == 0) {
                    GMPHelper.this.requestTransaction(InAppBilling.f19871k);
                    return;
                }
                if (InAppBilling.f19881u == 1) {
                    GMPHelper.this.showDialog(2, InAppBilling.f19871k);
                } else if (InAppBilling.f19882v == 3 || InAppBilling.f19881u == 2) {
                    GMPHelper.this.showDialog(1, InAppBilling.f19871k);
                }
            }
        }

        c(int i10, int i11, String str) {
            this.f19756a = i10;
            this.f19757b = i11;
            this.f19758c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            IABDialog iABDialogCreateDialog = IABDialog.createDialog(SUtils.getActivity(), IABDialog.f19824i, this.f19756a);
            iABDialogCreateDialog.setTittle(this.f19757b);
            iABDialogCreateDialog.setButton(0, R.string.Q1, new a(iABDialogCreateDialog));
            iABDialogCreateDialog.setButton(2, R.string.S1, new b(iABDialogCreateDialog));
            iABDialogCreateDialog.show();
        }
    }

    class d extends com.gameloft.android.ANMP.GloftGGHM.iab.c {
        d() {
        }

        @Override // com.gameloft.android.ANMP.GloftGGHM.iab.c
        public void runCallBack(Bundle bundle) {
            com.gameloft.android.ANMP.GloftGGHM.iab.b bVar = new com.gameloft.android.ANMP.GloftGGHM.iab.b(bundle.getInt("a4"), bundle.getString("a5"));
            GMPHelper.jdump("InAppBilling", bVar.getMessage());
            if (!bVar.isSuccess()) {
                InAppBilling.f19881u = 2;
                return;
            }
            GMPUtils gMPUtils = GMPUtils.getInstance();
            if (InAppBilling.f19881u != 0) {
                gMPUtils.launchQueryPurchases(SUtils.getActivity(), GMPHelper.this.f19745j);
                gMPUtils.launchQueryPurchases(SUtils.getActivity(), GMPHelper.this.f19749n, "subs");
            }
            InAppBilling.f19881u = 0;
        }
    }

    class e extends com.gameloft.android.ANMP.GloftGGHM.iab.c {
        e() {
        }

        @Override // com.gameloft.android.ANMP.GloftGGHM.iab.c
        public void runCallBack(Bundle bundle) {
            com.gameloft.android.ANMP.GloftGGHM.iab.b bVar = new com.gameloft.android.ANMP.GloftGGHM.iab.b(bundle.getInt("a4"), bundle.getString("a5"));
            GMPHelper.jdump("InAppBilling", bVar.getMessage());
            String string = bundle.getString("a7");
            String string2 = bundle.getString("a8");
            GMPHelper.jdump("InAppBilling", string);
            GMPHelper.jdump("InAppBilling", string2);
            if (bVar.isOwned()) {
                GMPUtils gMPUtils = GMPUtils.getInstance();
                GMPHelper.getInstance().setItemToRestore(InAppBilling.f19871k);
                gMPUtils.launchQueryPurchases(SUtils.getActivity(), GMPHelper.getInstance().f19748m);
                return;
            }
            if (bVar.isFailure()) {
                GMPHelper.err("InAppBilling", "Error purchasing: " + bVar.toString());
                bundle.clear();
                bundle.putInt(GMPHelper.GET_STR_CONST(2), 2);
                String strGET_STR_CONST = GMPHelper.GET_STR_CONST(7);
                String str = InAppBilling.f19871k;
                bundle.putByteArray(strGET_STR_CONST, str != null ? str.getBytes() : null);
                String strGET_STR_CONST2 = GMPHelper.GET_STR_CONST(15);
                String str2 = InAppBilling.f19870j;
                bundle.putByteArray(strGET_STR_CONST2, str2 != null ? str2.getBytes() : null);
                String strGET_STR_CONST3 = GMPHelper.GET_STR_CONST(22);
                String str3 = InAppBilling.f19875o;
                bundle.putByteArray(strGET_STR_CONST3, str3 != null ? str3.getBytes() : null);
                String strGET_STR_CONST4 = GMPHelper.GET_STR_CONST(16);
                String str4 = InAppBilling.f19874n;
                bundle.putByteArray(strGET_STR_CONST4, str4 != null ? str4.getBytes() : null);
                String responseDesc = GMPUtils.getInstance().getResponseDesc(bVar.f19915a);
                bundle.putByteArray(GMPHelper.GET_STR_CONST(34), responseDesc != null ? responseDesc.getBytes() : null);
                bundle.putInt(GMPHelper.GET_STR_CONST(33), bVar.f19915a);
                bundle.putInt(GMPHelper.GET_STR_CONST(4), 2);
                bundle.putInt(GMPHelper.GET_STR_CONST(3), -3);
                try {
                    return;
                } catch (Exception e10) {
                    GMPHelper.err("InAppBilling", "Error invoking reflex method " + e10.getMessage());
                    return;
                }
            }
            try {
                GMPHelper.info("InAppBilling", "Purchase successful.");
                com.gameloft.android.ANMP.GloftGGHM.iab.e eVar = new com.gameloft.android.ANMP.GloftGGHM.iab.e(string, string2);
                InAppBilling.getInstance().c();
                if (InAppBilling.f19882v != 3) {
                    GMPHelper.dbg("InAppBilling", "Adding owned item in the list");
                    GMPHelper.f19735p.put(eVar.getProducts().get(0), eVar);
                    GMPHelper.getInstance().deliverItem(eVar);
                } else {
                    bundle.clear();
                    bundle.putInt(GMPHelper.GET_STR_CONST(2), 2);
                    String strGET_STR_CONST5 = GMPHelper.GET_STR_CONST(7);
                    String str5 = InAppBilling.f19871k;
                    bundle.putByteArray(strGET_STR_CONST5, str5 != null ? str5.getBytes() : null);
                    String strGET_STR_CONST6 = GMPHelper.GET_STR_CONST(15);
                    String str6 = InAppBilling.f19870j;
                    bundle.putByteArray(strGET_STR_CONST6, str6 != null ? str6.getBytes() : null);
                    String strGET_STR_CONST7 = GMPHelper.GET_STR_CONST(22);
                    String str7 = InAppBilling.f19875o;
                    bundle.putByteArray(strGET_STR_CONST7, str7 != null ? str7.getBytes() : null);
                    String strGET_STR_CONST8 = GMPHelper.GET_STR_CONST(16);
                    String str8 = InAppBilling.f19874n;
                    bundle.putByteArray(strGET_STR_CONST8, str8 != null ? str8.getBytes() : null);
                    GMPUtils gMPUtils2 = GMPUtils.getInstance();
                    String responseDesc2 = gMPUtils2.getResponseDesc(-1008);
                    bundle.putByteArray(GMPHelper.GET_STR_CONST(34), responseDesc2 != null ? responseDesc2.getBytes() : null);
                    bundle.putInt(GMPHelper.GET_STR_CONST(33), -1008);
                    bundle.putInt(GMPHelper.GET_STR_CONST(4), 0);
                    bundle.putInt(GMPHelper.GET_STR_CONST(3), -3);
                    try {
                    } catch (Exception e11) {
                        GMPHelper.err("InAppBilling", "Error invoking reflex method " + e11.getMessage());
                    }
                    gMPUtils2.launchConsumeProductRequest(SUtils.getActivity(), eVar, null);
                }
            } catch (JSONException e12) {
                GMPHelper.dbg_exception(e12);
            }
            if (TextUtils.isEmpty(GMPHelper.this.f19740e)) {
                return;
            }
            if (GMPHelper.f19735p.containsKey(GMPHelper.this.f19740e)) {
                GMPHelper.dbg("InAppBilling", "Removing Subscription in the owned items list");
                GMPHelper.f19735p.remove(GMPHelper.this.f19740e);
            }
            GMPHelper.this.f19740e = null;
        }
    }

    class f extends com.gameloft.android.ANMP.GloftGGHM.iab.c {

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ double f19767a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ com.gameloft.android.ANMP.GloftGGHM.iab.c f19768b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Bundle f19769c;

            a(double d10, com.gameloft.android.ANMP.GloftGGHM.iab.c cVar, Bundle bundle) {
                this.f19767a = d10;
                this.f19768b = cVar;
                this.f19769c = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                GMPHelper.dbg("InAppBilling", "Waiting to retry item delivery");
                try {
                    Thread.sleep((long) (Math.pow(2.0d, this.f19767a) * 5000.0d));
                } catch (Exception e10) {
                    GMPHelper.dbg_exception(e10);
                }
                this.f19768b.runCallBack(this.f19769c);
            }
        }

        class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ com.gameloft.android.ANMP.GloftGGHM.iab.c f19771a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Bundle f19772b;

            b(com.gameloft.android.ANMP.GloftGGHM.iab.c cVar, Bundle bundle) {
                this.f19771a = cVar;
                this.f19772b = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                GMPHelper.dbg("InAppBilling", "Waiting to retry item delivery, Freedom detected or service list not requested yet...");
                try {
                    Thread.sleep(WorkRequest.MIN_BACKOFF_MILLIS);
                } catch (Exception e10) {
                    GMPHelper.dbg_exception(e10);
                }
                this.f19771a.runCallBack(this.f19772b);
            }
        }

        f() {
        }

        @Override // com.gameloft.android.ANMP.GloftGGHM.iab.c
        public void runCallBack(Bundle bundle) {
            com.gameloft.android.ANMP.GloftGGHM.iab.b bVar = new com.gameloft.android.ANMP.GloftGGHM.iab.b(bundle.getInt("a4"), bundle.getString("a5"));
            GMPHelper.jdump("InAppBilling", bVar.getMessage());
            String string = bundle.getString("a7");
            String string2 = bundle.getString("a8");
            GMPHelper.jdump("InAppBilling", string);
            if (bVar.isSuccess()) {
                try {
                    com.gameloft.android.ANMP.GloftGGHM.iab.e eVar = new com.gameloft.android.ANMP.GloftGGHM.iab.e(string, string2);
                    ServerInfo serverInfo = GMPHelper.this.getServerInfo();
                    String str = eVar.getProducts().get(0);
                    String itemIdByUID = serverInfo.getItemIdByUID(str);
                    DeveloperPayload developerPayload = new DeveloperPayload(new String(Base64.decode(eVar.getDeveloperPayload())));
                    GMPHelper.jdump("InAppBilling", developerPayload.toString());
                    GMPHelper.jdump("InAppBilling", itemIdByUID);
                    if (TextUtils.isEmpty(itemIdByUID) && !TextUtils.isEmpty(developerPayload.getReplacedSku())) {
                        GMPHelper.info("InAppBilling", "Trying to get the item id using the replaced_content_id");
                        itemIdByUID = serverInfo.getItemIdByUID(developerPayload.getReplacedSku());
                        GMPHelper.jdump("InAppBilling", itemIdByUID);
                    }
                    if (TextUtils.isEmpty(itemIdByUID)) {
                        GMPHelper.dbg("InAppBilling", "Adding Owned item in the list");
                        GMPHelper.f19735p.put(str, eVar);
                        String managed = developerPayload.getManaged();
                        if (!TextUtils.isEmpty(managed) && managed.equals("1")) {
                            GMPHelper.info("InAppBilling", "Item is managed, ignoring it");
                            return;
                        }
                        serverInfo.getUpdateProfileInfo();
                        int totalItems = serverInfo.getTotalItems();
                        if (totalItems > 0 && !TextUtils.isEmpty(developerPayload.getReplacedSku())) {
                            GMPHelper.wrn("InAppBilling", "Items retrieved, but the sku: " + str + " is not present, neither the replaced sku " + developerPayload.getReplacedSku());
                            return;
                        }
                        if (totalItems > 0) {
                            GMPHelper.wrn("InAppBilling", "Items retrieved, but the sku: " + str + " is not present and there is not replaced sku available");
                            return;
                        }
                        int i10 = bundle.getInt(GMPHelper.GET_STR_CONST(65), 0);
                        if (i10 > 4) {
                            GMPHelper.wrn("InAppBilling", "Waiting to retry item delivery timeout");
                            return;
                        }
                        Bundle bundle2 = new Bundle(bundle);
                        bundle2.putInt(GMPHelper.GET_STR_CONST(65), i10 + 1);
                        new Thread(new a(i10, this, bundle2)).start();
                        InAppBilling.getInstance().c();
                        return;
                    }
                    InAppBilling.getInstance().c();
                    if (InAppBilling.f19882v == 3) {
                        int i11 = bundle.getInt(GMPHelper.GET_STR_CONST(65), 0);
                        String strGET_PRODUCT_ID_HDER = GMPHelper.GET_PRODUCT_ID_HDER();
                        String strGET_ECOMMERCE_URL = GMPHelper.GET_ECOMMERCE_URL();
                        GMPHelper.jdump("InAppBilling", strGET_PRODUCT_ID_HDER);
                        if (!InAppBilling.getInstance().f19885c && !TextUtils.isEmpty(strGET_PRODUCT_ID_HDER) && !TextUtils.isEmpty(strGET_ECOMMERCE_URL)) {
                            GMPHelper.err("InAppBilling", "Freedom running detected, ignoring item delivered");
                            return;
                        }
                        bundle.putInt(GMPHelper.GET_STR_CONST(65), i11 + 1);
                        new Thread(new b(this, new Bundle(bundle))).start();
                        return;
                    }
                    GMPHelper.jdump("InAppBilling", str);
                    GMPHelper.jdump("InAppBilling", itemIdByUID);
                    if (TextUtils.isEmpty(itemIdByUID)) {
                        return;
                    }
                    GMPHelper.dbg("InAppBilling", "Adding Owned item in the list");
                    GMPHelper.f19735p.put(str, eVar);
                    InAppBilling.f19871k = itemIdByUID;
                    InAppBilling.f19877q = eVar.getPurchaseToken();
                    serverInfo.getUpdateProfileInfo();
                    serverInfo.searchForDefaultBillingMethod(itemIdByUID);
                    if (!GMPHelper.this.isItemIdConsumable(itemIdByUID) || TextUtils.isEmpty(eVar.getPurchaseToken())) {
                        if (eVar.isAcknowledged()) {
                            return;
                        }
                        GMPHelper.info("InAppBilling", "Resending pending owned managed/subs item to notification");
                        GMPHelper.this.deliverItem(eVar);
                        return;
                    }
                    if (eVar.isAcknowledged() && !TextUtils.isEmpty(eVar.getOrderId())) {
                        GMPUtils.getInstance().launchConsumeProductRequest(SUtils.getActivity(), eVar, null);
                    } else {
                        GMPHelper.info("InAppBilling", "Resending pending owned item to notification");
                        GMPHelper.this.deliverItem(eVar);
                    }
                } catch (Exception e10) {
                    GMPHelper.dbg_exception(e10);
                }
            }
        }
    }

    class g extends com.gameloft.android.ANMP.GloftGGHM.iab.c {

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ com.gameloft.android.ANMP.GloftGGHM.iab.c f19775a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Bundle f19776b;

            a(com.gameloft.android.ANMP.GloftGGHM.iab.c cVar, Bundle bundle) {
                this.f19775a = cVar;
                this.f19776b = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                GMPHelper.dbg("InAppBilling", "Waiting to retry item delivery");
                try {
                    Thread.sleep(5000L);
                } catch (Exception e10) {
                    GMPHelper.dbg_exception(e10);
                }
                this.f19775a.runCallBack(this.f19776b);
            }
        }

        g() {
        }

        @Override // com.gameloft.android.ANMP.GloftGGHM.iab.c
        public void runCallBack(Bundle bundle) {
            com.gameloft.android.ANMP.GloftGGHM.iab.b bVar = new com.gameloft.android.ANMP.GloftGGHM.iab.b(bundle.getInt("a4"), bundle.getString("a5"));
            GMPHelper.jdump("InAppBilling", bVar.getMessage());
            String string = bundle.getString("a7");
            String string2 = bundle.getString("a8");
            GMPHelper.jdump("InAppBilling", string);
            if (bVar.isSuccess()) {
                try {
                    com.gameloft.android.ANMP.GloftGGHM.iab.e eVar = new com.gameloft.android.ANMP.GloftGGHM.iab.e(string, string2);
                    if (System.currentTimeMillis() - eVar.getPurchaseTime() > 1200000) {
                        GMPHelper.wrn("InAppBilling", "Ignoring item, Only redeemed items allowed");
                        return;
                    }
                    ServerInfo serverInfo = GMPHelper.this.getServerInfo();
                    String str = eVar.getProducts().get(0);
                    String itemIdByUID = serverInfo.getItemIdByUID(str);
                    DeveloperPayload developerPayload = new DeveloperPayload(new String(Base64.decode(eVar.getDeveloperPayload())));
                    GMPHelper.jdump("InAppBilling", developerPayload.toString());
                    GMPHelper.jdump("InAppBilling", itemIdByUID);
                    if (TextUtils.isEmpty(itemIdByUID) && !TextUtils.isEmpty(developerPayload.getReplacedSku())) {
                        GMPHelper.info("InAppBilling", "Trying to get the item id using the replaced_content_id");
                        itemIdByUID = serverInfo.getItemIdByUID(developerPayload.getReplacedSku());
                        GMPHelper.jdump("InAppBilling", itemIdByUID);
                    }
                    if (!TextUtils.isEmpty(itemIdByUID)) {
                        InAppBilling.getInstance().c();
                        if (InAppBilling.f19882v == 3) {
                            GMPHelper.err("InAppBilling", "Freedom running detected, ignoring item delivered");
                            return;
                        }
                        GMPHelper.jdump("InAppBilling", str);
                        GMPHelper.jdump("InAppBilling", itemIdByUID);
                        if (TextUtils.isEmpty(itemIdByUID)) {
                            return;
                        }
                        GMPHelper.dbg("InAppBilling", "Adding Owned item in the list");
                        GMPHelper.f19735p.put(str, eVar);
                        InAppBilling.f19871k = itemIdByUID;
                        InAppBilling.f19877q = eVar.getPurchaseToken();
                        serverInfo.getUpdateProfileInfo();
                        serverInfo.searchForDefaultBillingMethod(itemIdByUID);
                        GMPHelper.info("InAppBilling", "Delivering redeemed item");
                        GMPHelper.this.deliverItem(eVar);
                        return;
                    }
                    GMPHelper.f19735p.put(str, eVar);
                    String managed = developerPayload.getManaged();
                    if (!TextUtils.isEmpty(managed) && managed.equals("1")) {
                        GMPHelper.info("InAppBilling", "Item is managed, ignoring it");
                        return;
                    }
                    serverInfo.getUpdateProfileInfo();
                    int totalItems = serverInfo.getTotalItems();
                    if (totalItems > 0 && !TextUtils.isEmpty(developerPayload.getReplacedSku())) {
                        GMPHelper.wrn("InAppBilling", "Items retrieved, but the sku: " + str + " is not present, neither the replaced sku " + developerPayload.getReplacedSku());
                        return;
                    }
                    if (totalItems <= 0) {
                        bundle.putInt(GMPHelper.GET_STR_CONST(65), bundle.getInt(GMPHelper.GET_STR_CONST(65), 0) + 1);
                        new Thread(new a(this, new Bundle(bundle))).start();
                        InAppBilling.getInstance().c();
                        return;
                    }
                    GMPHelper.wrn("InAppBilling", "Items retrieved, but the sku: " + str + " is not present and there is not replaced sku available");
                } catch (Exception e10) {
                    GMPHelper.dbg_exception(e10);
                }
            }
        }
    }

    class h extends com.gameloft.android.ANMP.GloftGGHM.iab.c {

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ com.gameloft.android.ANMP.GloftGGHM.iab.c f19779a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Bundle f19780b;

            a(com.gameloft.android.ANMP.GloftGGHM.iab.c cVar, Bundle bundle) {
                this.f19779a = cVar;
                this.f19780b = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                GMPHelper.dbg("InAppBilling", "Waiting to retry item restore, Freedom detected or service list not requested yet...");
                try {
                    Thread.sleep(WorkRequest.MIN_BACKOFF_MILLIS);
                } catch (Exception e10) {
                    GMPHelper.dbg_exception(e10);
                }
                this.f19779a.runCallBack(this.f19780b);
            }
        }

        h() {
        }

        @Override // com.gameloft.android.ANMP.GloftGGHM.iab.c
        public void runCallBack(Bundle bundle) {
            com.gameloft.android.ANMP.GloftGGHM.iab.e eVar;
            ServerInfo serverInfo;
            String str;
            String itemIdByUID;
            com.gameloft.android.ANMP.GloftGGHM.iab.b bVar = new com.gameloft.android.ANMP.GloftGGHM.iab.b(bundle.getInt("a4"), bundle.getString("a5"));
            GMPHelper.jdump("InAppBilling", bVar.getMessage());
            String string = bundle.getString("a7");
            String string2 = bundle.getString("a8");
            GMPHelper.jdump("InAppBilling", string);
            if (bVar.isSuccess()) {
                try {
                    eVar = new com.gameloft.android.ANMP.GloftGGHM.iab.e(string, string2);
                    serverInfo = GMPHelper.this.getServerInfo();
                    str = eVar.getProducts().get(0);
                    itemIdByUID = serverInfo.getItemIdByUID(str);
                    InAppBilling.getInstance().c();
                } catch (Exception e10) {
                    GMPHelper.dbg_exception(e10);
                }
                if (InAppBilling.f19882v == 3) {
                    int i10 = bundle.getInt(GMPHelper.GET_STR_CONST(65), 0);
                    if (i10 != 0) {
                        GMPHelper.err("InAppBilling", "Freedom running detected, ignoring item delivered");
                        return;
                    } else {
                        bundle.putInt(GMPHelper.GET_STR_CONST(65), i10 + 1);
                        new Thread(new a(this, new Bundle(bundle))).start();
                        return;
                    }
                }
                if (TextUtils.isEmpty(itemIdByUID)) {
                    GMPHelper.info("InAppBilling", "The item id was not found in the item array, checking if is managed");
                    String managed = new DeveloperPayload(new String(Base64.decode(eVar.getDeveloperPayload()))).getManaged();
                    GMPHelper.jdump("InAppBilling", managed);
                    if (TextUtils.isEmpty(managed) || !managed.equals("1")) {
                        if (TextUtils.isEmpty(managed) || !managed.equals("0") || TextUtils.isEmpty(eVar.getPurchaseToken())) {
                            return;
                        }
                        GMPHelper.info("InAppBilling", "Resending pending owned item to notification");
                        GMPHelper.this.deliverItem(eVar);
                        return;
                    }
                    String str2 = eVar.getOrderId() + "|" + eVar.getPurchaseToken();
                    GMPHelper.info("InAppBilling", "Restore item TP Sku '" + str + "'");
                    bundle.clear();
                    bundle.putInt(GMPHelper.GET_STR_CONST(2), 6);
                    byte[] bytes = new byte[0];
                    bundle.putByteArray(GMPHelper.GET_STR_CONST(7), bytes);
                    bundle.putByteArray(GMPHelper.GET_STR_CONST(8), str != null ? str.getBytes() : bytes);
                    String strGET_STR_CONST = GMPHelper.GET_STR_CONST(15);
                    String str3 = InAppBilling.f19870j;
                    bundle.putByteArray(strGET_STR_CONST, str3 != null ? str3.getBytes() : bytes);
                    String strGET_STR_CONST2 = GMPHelper.GET_STR_CONST(22);
                    String str4 = InAppBilling.f19875o;
                    bundle.putByteArray(strGET_STR_CONST2, str4 != null ? str4.getBytes() : bytes);
                    String strGET_STR_CONST3 = GMPHelper.GET_STR_CONST(16);
                    String str5 = InAppBilling.f19874n;
                    if (str5 != null) {
                        bytes = str5.getBytes();
                    }
                    bundle.putByteArray(strGET_STR_CONST3, bytes);
                    bundle.putByteArray(GMPHelper.GET_STR_CONST(9), GMPHelper.GET_STR_CONST(46).getBytes());
                    bundle.putLong(GMPHelper.GET_STR_CONST(14), eVar.getPurchaseTime());
                    bundle.putByteArray(GMPHelper.GET_STR_CONST(17), str2.getBytes());
                    bundle.putInt(GMPHelper.GET_STR_CONST(4), 2);
                    bundle.putByteArray(GMPHelper.GET_STR_CONST(35), eVar.getOriginalJson().getBytes());
                    bundle.putByteArray(GMPHelper.GET_STR_CONST(36), eVar.getSignature().getBytes());
                    bundle.putInt(GMPHelper.GET_STR_CONST(3), 2);
                    try {
                        return;
                    } catch (Exception e11) {
                        GMPHelper.err("InAppBilling", "D: Error invoking reflex method " + e11.getMessage());
                        return;
                    }
                }
                InAppBilling.f19871k = itemIdByUID;
                serverInfo.getUpdateProfileInfo();
                serverInfo.searchForDefaultBillingMethod(itemIdByUID);
                if (!GMPHelper.this.isItemIdManaged(itemIdByUID) && !GMPHelper.this.isItemIdASubscription(itemIdByUID)) {
                    if (!GMPHelper.this.isItemIdConsumable(itemIdByUID) || TextUtils.isEmpty(eVar.getPurchaseToken())) {
                        return;
                    }
                    GMPHelper.info("InAppBilling", "Resending pending owned item to notification");
                    GMPHelper.this.deliverItem(eVar);
                    return;
                }
                String str6 = eVar.getOrderId() + "|" + eVar.getPurchaseToken();
                GMPHelper.info("InAppBilling", "Restore item sku '" + itemIdByUID + "'");
                bundle.clear();
                bundle.putInt(GMPHelper.GET_STR_CONST(2), 6);
                byte[] bytes2 = new byte[0];
                String strGET_STR_CONST4 = GMPHelper.GET_STR_CONST(7);
                String str7 = InAppBilling.f19871k;
                bundle.putByteArray(strGET_STR_CONST4, str7 != null ? str7.getBytes() : bytes2);
                bundle.putByteArray(GMPHelper.GET_STR_CONST(8), str != null ? str.getBytes() : bytes2);
                String strGET_STR_CONST5 = GMPHelper.GET_STR_CONST(15);
                String str8 = InAppBilling.f19870j;
                bundle.putByteArray(strGET_STR_CONST5, str8 != null ? str8.getBytes() : bytes2);
                String strGET_STR_CONST6 = GMPHelper.GET_STR_CONST(22);
                String str9 = InAppBilling.f19875o;
                bundle.putByteArray(strGET_STR_CONST6, str9 != null ? str9.getBytes() : bytes2);
                String strGET_STR_CONST7 = GMPHelper.GET_STR_CONST(16);
                String str10 = InAppBilling.f19874n;
                if (str10 != null) {
                    bytes2 = str10.getBytes();
                }
                bundle.putByteArray(strGET_STR_CONST7, bytes2);
                bundle.putByteArray(GMPHelper.GET_STR_CONST(9), GMPHelper.GET_STR_CONST(46).getBytes());
                bundle.putLong(GMPHelper.GET_STR_CONST(14), eVar.getPurchaseTime());
                bundle.putByteArray(GMPHelper.GET_STR_CONST(17), str6.getBytes());
                bundle.putInt(GMPHelper.GET_STR_CONST(4), 2);
                bundle.putByteArray(GMPHelper.GET_STR_CONST(35), eVar.getOriginalJson().getBytes());
                bundle.putByteArray(GMPHelper.GET_STR_CONST(36), eVar.getSignature().getBytes());
                bundle.putInt(GMPHelper.GET_STR_CONST(3), 2);
                try {
                    return;
                } catch (Exception e12) {
                    GMPHelper.err("InAppBilling", "D: Error invoking reflex method " + e12.getMessage());
                    return;
                }
                GMPHelper.dbg_exception(e10);
            }
        }
    }

    class i extends com.gameloft.android.ANMP.GloftGGHM.iab.c {
        i() {
        }

        @Override // com.gameloft.android.ANMP.GloftGGHM.iab.c
        public void runCallBack(Bundle bundle) {
            com.gameloft.android.ANMP.GloftGGHM.iab.e eVar;
            String str;
            String itemIdByUID;
            com.gameloft.android.ANMP.GloftGGHM.iab.b bVar = new com.gameloft.android.ANMP.GloftGGHM.iab.b(bundle.getInt("a4"), bundle.getString("a5"));
            GMPHelper.jdump("InAppBilling", bVar.getMessage());
            String string = bundle.getString("a7");
            String string2 = bundle.getString("a8");
            int i10 = bundle.getInt("b4");
            int i11 = bundle.getInt("b5");
            GMPHelper.jdump("InAppBilling", string);
            GMPHelper.jdump("InAppBilling", string2);
            if (!bVar.isSuccess()) {
                bundle.clear();
                bundle.putInt(GMPHelper.GET_STR_CONST(2), 2);
                String strGET_STR_CONST = GMPHelper.GET_STR_CONST(7);
                String str2 = InAppBilling.f19871k;
                bundle.putByteArray(strGET_STR_CONST, str2 != null ? str2.getBytes() : null);
                String strGET_STR_CONST2 = GMPHelper.GET_STR_CONST(15);
                String str3 = InAppBilling.f19870j;
                bundle.putByteArray(strGET_STR_CONST2, str3 != null ? str3.getBytes() : null);
                String strGET_STR_CONST3 = GMPHelper.GET_STR_CONST(22);
                String str4 = InAppBilling.f19875o;
                bundle.putByteArray(strGET_STR_CONST3, str4 != null ? str4.getBytes() : null);
                String strGET_STR_CONST4 = GMPHelper.GET_STR_CONST(16);
                String str5 = InAppBilling.f19874n;
                bundle.putByteArray(strGET_STR_CONST4, str5 != null ? str5.getBytes() : null);
                String responseDesc = GMPUtils.getInstance().getResponseDesc(bVar.f19915a);
                bundle.putByteArray(GMPHelper.GET_STR_CONST(34), responseDesc != null ? responseDesc.getBytes() : null);
                bundle.putInt(GMPHelper.GET_STR_CONST(33), bVar.f19915a);
                bundle.putInt(GMPHelper.GET_STR_CONST(4), 3);
                bundle.putInt(GMPHelper.GET_STR_CONST(3), -3);
                try {
                    return;
                } catch (Exception e10) {
                    GMPHelper.err("InAppBilling", "Error invoking reflex method " + e10.getMessage());
                    return;
                }
            }
            try {
                eVar = new com.gameloft.android.ANMP.GloftGGHM.iab.e(string, string2);
                ServerInfo serverInfo = GMPHelper.this.getServerInfo();
                str = eVar.getProducts().get(0);
                itemIdByUID = serverInfo.getItemIdByUID(str);
                InAppBilling.getInstance().c();
            } catch (Exception e11) {
                GMPHelper.dbg_exception(e11);
            }
            if (InAppBilling.f19882v == 3) {
                GMPHelper.err("InAppBilling", "Freedom running detected, Consuming item to avoid delivering...");
                GMPUtils.getInstance().launchConsumeProductRequest(SUtils.getActivity(), eVar, null);
                return;
            }
            if (TextUtils.isEmpty(itemIdByUID)) {
                if (TextUtils.isEmpty(GMPHelper.this.f19739d) || i10 != i11) {
                    GMPHelper.info("InAppBilling", "Item not found in Hestia Config");
                    return;
                }
                GMPHelper.wrn("InAppBilling", "Item already owned not present in QueryPurchases");
                bundle.clear();
                bundle.putInt(GMPHelper.GET_STR_CONST(2), 2);
                String strGET_STR_CONST5 = GMPHelper.GET_STR_CONST(7);
                String str6 = InAppBilling.f19871k;
                bundle.putByteArray(strGET_STR_CONST5, str6 != null ? str6.getBytes() : null);
                String strGET_STR_CONST6 = GMPHelper.GET_STR_CONST(15);
                String str7 = InAppBilling.f19870j;
                bundle.putByteArray(strGET_STR_CONST6, str7 != null ? str7.getBytes() : null);
                String strGET_STR_CONST7 = GMPHelper.GET_STR_CONST(22);
                String str8 = InAppBilling.f19875o;
                bundle.putByteArray(strGET_STR_CONST7, str8 != null ? str8.getBytes() : null);
                String strGET_STR_CONST8 = GMPHelper.GET_STR_CONST(16);
                String str9 = InAppBilling.f19874n;
                bundle.putByteArray(strGET_STR_CONST8, str9 != null ? str9.getBytes() : null);
                String responseDesc2 = GMPUtils.getInstance().getResponseDesc(-1009);
                bundle.putByteArray(GMPHelper.GET_STR_CONST(34), responseDesc2 != null ? responseDesc2.getBytes() : null);
                bundle.putInt(GMPHelper.GET_STR_CONST(33), -1009);
                bundle.putInt(GMPHelper.GET_STR_CONST(4), 3);
                bundle.putInt(GMPHelper.GET_STR_CONST(3), -3);
                try {
                    return;
                } catch (Exception e12) {
                    GMPHelper.err("InAppBilling", "Error invoking reflex method " + e12.getMessage());
                    return;
                }
            }
            InAppBilling.f19871k = itemIdByUID;
            GMPHelper.jdump("InAppBilling", GMPHelper.this.f19739d);
            GMPHelper.jdump("InAppBilling", itemIdByUID);
            if (TextUtils.isEmpty(GMPHelper.this.f19739d) || !itemIdByUID.equals(GMPHelper.this.f19739d)) {
                if (TextUtils.isEmpty(GMPHelper.this.f19739d) || i10 != i11) {
                    GMPHelper.info("InAppBilling", "Item filtered, must not be delivered when 'You already own this item' is received");
                    return;
                }
                GMPHelper.wrn("InAppBilling", "Item already owned not present in QueryPurchases");
                bundle.clear();
                bundle.putInt(GMPHelper.GET_STR_CONST(2), 2);
                String strGET_STR_CONST9 = GMPHelper.GET_STR_CONST(7);
                String str10 = InAppBilling.f19871k;
                bundle.putByteArray(strGET_STR_CONST9, str10 != null ? str10.getBytes() : null);
                String strGET_STR_CONST10 = GMPHelper.GET_STR_CONST(15);
                String str11 = InAppBilling.f19870j;
                bundle.putByteArray(strGET_STR_CONST10, str11 != null ? str11.getBytes() : null);
                String strGET_STR_CONST11 = GMPHelper.GET_STR_CONST(22);
                String str12 = InAppBilling.f19875o;
                bundle.putByteArray(strGET_STR_CONST11, str12 != null ? str12.getBytes() : null);
                String strGET_STR_CONST12 = GMPHelper.GET_STR_CONST(16);
                String str13 = InAppBilling.f19874n;
                bundle.putByteArray(strGET_STR_CONST12, str13 != null ? str13.getBytes() : null);
                String responseDesc3 = GMPUtils.getInstance().getResponseDesc(-1009);
                bundle.putByteArray(GMPHelper.GET_STR_CONST(34), responseDesc3 != null ? responseDesc3.getBytes() : null);
                bundle.putInt(GMPHelper.GET_STR_CONST(33), -1009);
                bundle.putInt(GMPHelper.GET_STR_CONST(4), 3);
                bundle.putInt(GMPHelper.GET_STR_CONST(3), -3);
                try {
                    return;
                } catch (Exception e13) {
                    GMPHelper.err("InAppBilling", "Error invoking reflex method " + e13.getMessage());
                    return;
                }
            }
            GMPHelper.dbg("InAppBilling", "Adding owned item in the list, from an already owned flow");
            GMPHelper.f19735p.put(str, eVar);
            GMPHelper.this.f19739d = null;
            if (!GMPHelper.this.isItemIdManaged(itemIdByUID)) {
                if (!GMPHelper.this.isItemIdConsumable(itemIdByUID) || TextUtils.isEmpty(eVar.getPurchaseToken())) {
                    return;
                }
                GMPHelper.info("InAppBilling", "Resending pending owned item to notification");
                GMPHelper.this.deliverItem(eVar);
                return;
            }
            String str14 = eVar.getOrderId() + "|" + eVar.getPurchaseToken();
            GMPHelper.info("InAppBilling", "Restore item sku '" + itemIdByUID + "'");
            bundle.clear();
            bundle.putInt(GMPHelper.GET_STR_CONST(2), 6);
            byte[] bytes = new byte[0];
            String strGET_STR_CONST13 = GMPHelper.GET_STR_CONST(7);
            String str15 = InAppBilling.f19871k;
            bundle.putByteArray(strGET_STR_CONST13, str15 != null ? str15.getBytes() : bytes);
            bundle.putByteArray(GMPHelper.GET_STR_CONST(8), str != null ? str.getBytes() : bytes);
            String strGET_STR_CONST14 = GMPHelper.GET_STR_CONST(15);
            String str16 = InAppBilling.f19870j;
            bundle.putByteArray(strGET_STR_CONST14, str16 != null ? str16.getBytes() : bytes);
            String strGET_STR_CONST15 = GMPHelper.GET_STR_CONST(22);
            String str17 = InAppBilling.f19875o;
            bundle.putByteArray(strGET_STR_CONST15, str17 != null ? str17.getBytes() : bytes);
            String strGET_STR_CONST16 = GMPHelper.GET_STR_CONST(16);
            String str18 = InAppBilling.f19874n;
            if (str18 != null) {
                bytes = str18.getBytes();
            }
            bundle.putByteArray(strGET_STR_CONST16, bytes);
            bundle.putByteArray(GMPHelper.GET_STR_CONST(9), GMPHelper.GET_STR_CONST(46).getBytes());
            bundle.putLong(GMPHelper.GET_STR_CONST(14), eVar.getPurchaseTime());
            bundle.putByteArray(GMPHelper.GET_STR_CONST(17), str14.getBytes());
            bundle.putInt(GMPHelper.GET_STR_CONST(4), 2);
            bundle.putByteArray(GMPHelper.GET_STR_CONST(35), eVar.getOriginalJson().getBytes());
            bundle.putByteArray(GMPHelper.GET_STR_CONST(36), eVar.getSignature().getBytes());
            bundle.putInt(GMPHelper.GET_STR_CONST(3), 2);
            try {
                return;
            } catch (Exception e14) {
                GMPHelper.err("InAppBilling", "D: Error invoking reflex method " + e14.getMessage());
                return;
            }
            GMPHelper.dbg_exception(e11);
        }
    }

    class j extends com.gameloft.android.ANMP.GloftGGHM.iab.c {
        j() {
        }

        @Override // com.gameloft.android.ANMP.GloftGGHM.iab.c
        public void runCallBack(Bundle bundle) {
            com.gameloft.android.ANMP.GloftGGHM.iab.b bVar = new com.gameloft.android.ANMP.GloftGGHM.iab.b(bundle.getInt("a4"), bundle.getString("a5"));
            GMPHelper.jdump("InAppBilling", bVar.getMessage());
            String string = bundle.getString("a7");
            String string2 = bundle.getString("a8");
            GMPHelper.jdump("InAppBilling", string);
            GMPHelper.jdump("InAppBilling", string2);
            if (bVar.isSuccess()) {
                try {
                    com.gameloft.android.ANMP.GloftGGHM.iab.e eVar = new com.gameloft.android.ANMP.GloftGGHM.iab.e(string, string2);
                    String str = eVar.getProducts().get(0);
                    if (GMPHelper.f19735p.containsKey(str)) {
                        GMPHelper.dbg("InAppBilling", "Subscription is already in the list");
                    } else if (eVar.isAutoRenewing()) {
                        GMPHelper.dbg("InAppBilling", "Adding Subscription in the list");
                        GMPHelper.f19735p.put(str, eVar);
                    }
                } catch (Exception e10) {
                    GMPHelper.err("InAppBilling", "Error creating purchase object");
                    GMPHelper.dbg_exception(e10);
                }
            }
        }
    }

    public GMPHelper(ServerInfo serverInfo) {
        super(serverInfo);
        this.f19738c = "InAppBilling";
        this.f19739d = null;
        this.f19740e = null;
        this.f19741f = null;
        this.f19742g = false;
        this.f19743h = new d();
        this.f19744i = new e();
        this.f19745j = new f();
        this.f19746k = new g();
        this.f19747l = new h();
        this.f19748m = new i();
        this.f19749n = new j();
        this.f19750o = new b();
        info("InAppBilling", "GMPHelper init");
        GMPHelper gMPHelper = f19736q;
        if (gMPHelper != null) {
            gMPHelper.destroy();
        }
        f19736q = this;
        if (this.f19741f == null) {
            this.f19741f = new com.gameloft.android.ANMP.GloftGGHM.iab.d(new com.gameloft.android.ANMP.GloftGGHM.iab.f());
            IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
            if (Build.VERSION.SDK_INT >= 26) {
                SUtils.getActivity().registerReceiver(this.f19741f, intentFilter, 2);
            } else {
                SUtils.getActivity().registerReceiver(this.f19741f, intentFilter);
            }
            dbg("InAppBilling", "GMPHelper BroadcastReceiver registered");
        }
        GMPUtils gMPUtils = GMPUtils.getInstance();
        gMPUtils.setContext(SUtils.getActivity());
        gMPUtils.startService(this.f19743h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String GET_ECOMMERCE_URL() {
        return InAppBilling.a(23, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String GET_FQCN(int i10) {
        return InAppBilling.a(5, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String GET_PRODUCT_ID_HDER() {
        return InAppBilling.a(21, 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String GET_STR_CONST(int i10) {
        return InAppBilling.a(0, i10);
    }

    private void a(com.gameloft.android.ANMP.GloftGGHM.iab.e eVar) {
        dbg("InAppBilling", "Adding OrderIdLock to " + eVar.getProducts().get(0));
        jdump("InAppBilling", b(eVar));
        f19737r.add(b(eVar));
    }

    private String b(com.gameloft.android.ANMP.GloftGGHM.iab.e eVar) {
        return TextUtils.isEmpty(eVar.getOrderId()) ? eVar.getPurchaseToken() : eVar.getOrderId();
    }

    private boolean c(String str) {
        return d(str, false);
    }

    private boolean d(String str, boolean z10) {
        if (isItemIdManaged(str) || isItemIdASubscription(str)) {
            dbg("InAppBilling", "Item is a subscription or a managed item, checking if is owned...");
            String itemUID = this.f19864b.getItemUID();
            if (f19735p.containsKey(itemUID)) {
                if (!z10) {
                    return true;
                }
                dbg("InAppBilling", "The item is owned by the user, delivering it again");
                try {
                    com.gameloft.android.ANMP.GloftGGHM.iab.e eVar = (com.gameloft.android.ANMP.GloftGGHM.iab.e) f19735p.get(itemUID);
                    getServerInfo();
                    InAppBilling.getInstance().c();
                    if (InAppBilling.f19882v == 3) {
                        err("InAppBilling", "Freedom running detected, Consuming item to avoid delivering...");
                        GMPUtils.getInstance().launchConsumeProductRequest(SUtils.getActivity(), eVar, null);
                        return false;
                    }
                    String str2 = eVar.getOrderId() + "|" + eVar.getPurchaseToken();
                    info("InAppBilling", "Restoring owned item sku '" + str + "'");
                    Bundle bundle = new Bundle();
                    bundle.clear();
                    bundle.putInt(GET_STR_CONST(2), 6);
                    byte[] bytes = new byte[0];
                    String strGET_STR_CONST = GET_STR_CONST(7);
                    String str3 = InAppBilling.f19871k;
                    bundle.putByteArray(strGET_STR_CONST, str3 != null ? str3.getBytes() : bytes);
                    bundle.putByteArray(GET_STR_CONST(8), itemUID != null ? itemUID.getBytes() : bytes);
                    String strGET_STR_CONST2 = GET_STR_CONST(15);
                    String str4 = InAppBilling.f19870j;
                    bundle.putByteArray(strGET_STR_CONST2, str4 != null ? str4.getBytes() : bytes);
                    String strGET_STR_CONST3 = GET_STR_CONST(22);
                    String str5 = InAppBilling.f19875o;
                    bundle.putByteArray(strGET_STR_CONST3, str5 != null ? str5.getBytes() : bytes);
                    String strGET_STR_CONST4 = GET_STR_CONST(16);
                    String str6 = InAppBilling.f19874n;
                    if (str6 != null) {
                        bytes = str6.getBytes();
                    }
                    bundle.putByteArray(strGET_STR_CONST4, bytes);
                    bundle.putByteArray(GET_STR_CONST(9), GET_STR_CONST(46).getBytes());
                    bundle.putLong(GET_STR_CONST(14), eVar.getPurchaseTime());
                    bundle.putByteArray(GET_STR_CONST(17), str2.getBytes());
                    bundle.putInt(GET_STR_CONST(4), 2);
                    bundle.putByteArray(GET_STR_CONST(35), eVar.getOriginalJson().getBytes());
                    bundle.putByteArray(GET_STR_CONST(36), eVar.getSignature().getBytes());
                    bundle.putInt(GET_STR_CONST(3), 2);
                    try {
                    } catch (Exception e10) {
                        err("InAppBilling", "D: Error invoking reflex method " + e10.getMessage());
                    }
                    return true;
                } catch (Exception e11) {
                    dbg_exception(e11);
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void dbg(String str, String str2) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void dbg_exception(Exception exc) {
    }

    private boolean e(com.gameloft.android.ANMP.GloftGGHM.iab.e eVar) {
        dbg("InAppBilling", "OrderId: " + b(eVar));
        return f19737r.contains(b(eVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void err(String str, String str2) {
    }

    private void f() {
        dbg("InAppBilling", "performPurchaseRequest ");
        String itemUID = this.f19864b.getItemUID();
        String billingAttribute = this.f19864b.getBillingAttribute(InAppBilling.f19871k, GET_STR_CONST(31));
        String itemAttribute = this.f19864b.getItemAttribute(InAppBilling.f19871k, GET_STR_CONST(40));
        String itemAttribute2 = this.f19864b.getItemAttribute(InAppBilling.f19871k, GET_STR_CONST(41));
        if (TextUtils.isEmpty(itemUID)) {
            itemUID = InAppBilling.f19871k;
        }
        info("InAppBilling", "Starting request for item[" + itemUID + C3411b4.j.f36702e);
        DeveloperPayload developerPayload = new DeveloperPayload(billingAttribute, itemAttribute, itemAttribute2);
        jdump("InAppBilling", developerPayload.toString());
        GMPUtils.getInstance().launchPurchaseRequest(SUtils.getActivity(), itemUID, this.f19744i, Base64.encode(developerPayload.toString().getBytes()));
    }

    private void g(com.gameloft.android.ANMP.GloftGGHM.iab.e eVar) {
        if (eVar == null) {
            return;
        }
        dbg("InAppBilling", "Removing OrderIdLock to" + eVar.getProducts().get(0));
        f19737r.remove(b(eVar));
    }

    public static GMPHelper getInstance() {
        return f19736q;
    }

    private void h(int i10, String str) {
        SUtils.getActivity().runOnUiThread(new c(i10 == 1 ? R.string.I1 : R.string.G1, i10 == 1 ? R.string.J1 : R.string.H1, str));
    }

    private void i(String str) {
        SUtils.getActivity().runOnUiThread(new a(str));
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

    public void deliverItem(com.gameloft.android.ANMP.GloftGGHM.iab.e eVar) {
        int i10;
        ServerInfo serverInfo = getServerInfo();
        if (e(eVar)) {
            wrn("InAppBilling", "Failed: OrderId already delivered but not consumed");
            return;
        }
        try {
            a(eVar);
            String str = eVar.getProducts().get(0);
            String itemIdByUID = serverInfo.getItemIdByUID(str);
            DeveloperPayload developerPayload = new DeveloperPayload(new String(Base64.decode(eVar.getDeveloperPayload())));
            if (TextUtils.isEmpty(itemIdByUID) && !TextUtils.isEmpty(developerPayload.getReplacedSku())) {
                itemIdByUID = serverInfo.getItemIdByUID(developerPayload.getReplacedSku());
            }
            if (TextUtils.isEmpty(itemIdByUID)) {
                wrn("InAppBilling", "Aborting item delivered, no item id found");
                g(eVar);
                return;
            }
            serverInfo.searchForDefaultBillingMethod(itemIdByUID);
            Bundle bundle = new Bundle();
            bundle.putInt(GET_STR_CONST(2), 2);
            byte[] bytes = new byte[0];
            String str2 = eVar.getOrderId() + "|" + eVar.getPurchaseToken();
            if (eVar.getPurchaseState() == 2) {
                bundle.putInt(GET_STR_CONST(33), -1013);
                i10 = -1;
            } else {
                i10 = 1;
            }
            jdump("InAppBilling", str2);
            bundle.putByteArray(GET_STR_CONST(7), itemIdByUID != null ? itemIdByUID.getBytes() : bytes);
            String strGET_STR_CONST = GET_STR_CONST(15);
            String str3 = InAppBilling.f19870j;
            bundle.putByteArray(strGET_STR_CONST, str3 != null ? str3.getBytes() : bytes);
            String strGET_STR_CONST2 = GET_STR_CONST(8);
            if (str != null) {
                bytes = str.getBytes();
            }
            bundle.putByteArray(strGET_STR_CONST2, bytes);
            bundle.putByteArray(GET_STR_CONST(17), str2.getBytes());
            bundle.putByteArray(GET_STR_CONST(35), eVar.getOriginalJson().getBytes());
            bundle.putByteArray(GET_STR_CONST(36), eVar.getSignature().getBytes());
            bundle.putByteArray(GET_STR_CONST(9), GET_STR_CONST(46).getBytes());
            bundle.putInt(GET_STR_CONST(4), 2);
            bundle.putLong(GET_STR_CONST(14), eVar.getPurchaseTime());
            bundle.putInt(GET_STR_CONST(3), i10);
            try {
            } catch (Exception e10) {
                err("InAppBilling", "D: Error invoking reflex method " + e10.getMessage());
            }
        } catch (Exception e11) {
            err("InAppBilling", e11.getMessage());
            dbg_exception(e11);
            g(eVar);
        }
    }

    public void destroy() {
        if (this.f19741f != null) {
            try {
                SUtils.getActivity().unregisterReceiver(this.f19741f);
            } catch (IllegalArgumentException unused) {
            }
            this.f19741f = null;
        }
    }

    public ServerInfo getServerInfo() {
        return (ServerInfo) this.f19864b;
    }

    public com.gameloft.android.ANMP.GloftGGHM.iab.e getSubscriptionUpgradeDowngradePurchaseInfo(String str) {
        DeveloperPayload developerPayload;
        String itemType = getServerInfo().getItemType(str);
        String itemUID = getServerInfo().getItemUID();
        jdump("InAppBilling", itemType);
        jdump("InAppBilling", itemUID);
        if (isItemIdASubscription(str)) {
            dbg("InAppBilling", "Item is a subscription");
            if (!f19735p.containsKey(itemUID)) {
                for (Map.Entry entry : f19735p.entrySet()) {
                    String str2 = (String) entry.getKey();
                    jdump("InAppBilling", str2);
                    String itemIdByUID = getServerInfo().getItemIdByUID(str2);
                    try {
                        developerPayload = new DeveloperPayload(new String(Base64.decode(((com.gameloft.android.ANMP.GloftGGHM.iab.e) entry.getValue()).getDeveloperPayload())));
                    } catch (Exception e10) {
                        dbg_exception(e10);
                        developerPayload = null;
                    }
                    if (TextUtils.isEmpty(itemIdByUID) && !TextUtils.isEmpty(developerPayload.getReplacedSku())) {
                        info("InAppBilling", "Trying to get the item id using the replaced_content_id");
                        itemIdByUID = getServerInfo().getItemIdByUID(developerPayload.getReplacedSku());
                        jdump("InAppBilling", itemIdByUID);
                    }
                    if (TextUtils.isEmpty(itemIdByUID)) {
                        String subscription = developerPayload.getSubscription();
                        if (TextUtils.isEmpty(subscription) || !subscription.equals("1")) {
                            info("InAppBilling", "The item is not present in the IAP Config, but it seems to be non-consumable...");
                        } else {
                            wrn("InAppBilling", "The item is not present in the IAP Config, but it is a subscription...");
                        }
                    } else {
                        String itemType2 = getServerInfo().getItemType(itemIdByUID);
                        if (!TextUtils.isEmpty(itemType2) && itemType.equals(itemType2) && isItemIdASubscription(itemIdByUID)) {
                            return (com.gameloft.android.ANMP.GloftGGHM.iab.e) entry.getValue();
                        }
                    }
                }
            }
        }
        return null;
    }

    @Override // com.gameloft.android.ANMP.GloftGGHM.iab.IABTransaction
    public /* bridge */ /* synthetic */ String getTUserId() {
        return super.getTUserId();
    }

    @Override // com.gameloft.android.ANMP.GloftGGHM.iab.IABTransaction
    public /* bridge */ /* synthetic */ boolean isBillingSupported() {
        return super.isBillingSupported();
    }

    public boolean isItemIdASubscription(String str) {
        String itemAttribute = this.f19864b.getItemAttribute(str, GET_STR_CONST(41));
        jdump("InAppBilling", itemAttribute);
        return !TextUtils.isEmpty(itemAttribute) && itemAttribute.equals("1");
    }

    public boolean isItemIdConsumable(String str) {
        String itemAttribute = this.f19864b.getItemAttribute(str, GET_STR_CONST(40));
        String itemAttribute2 = this.f19864b.getItemAttribute(str, GET_STR_CONST(41));
        jdump("InAppBilling", itemAttribute);
        jdump("InAppBilling", itemAttribute2);
        return !TextUtils.isEmpty(itemAttribute) && itemAttribute.equals("0") && !TextUtils.isEmpty(itemAttribute2) && itemAttribute2.equals("0");
    }

    public boolean isItemIdManaged(String str) {
        String itemAttribute = this.f19864b.getItemAttribute(str, GET_STR_CONST(40));
        jdump("InAppBilling", itemAttribute);
        return !TextUtils.isEmpty(itemAttribute) && itemAttribute.equals("1");
    }

    public boolean isItemSkuASubscription(String str) {
        String itemIdByUID = ((ServerInfo) this.f19864b).getItemIdByUID(str);
        if (TextUtils.isEmpty(itemIdByUID)) {
            return false;
        }
        String itemAttribute = this.f19864b.getItemAttribute(itemIdByUID, GET_STR_CONST(41));
        jdump("InAppBilling", itemAttribute);
        return !TextUtils.isEmpty(itemAttribute) && itemAttribute.equals("1");
    }

    public boolean isItemSkuConsumable(String str) {
        String itemIdByUID = ((ServerInfo) this.f19864b).getItemIdByUID(str);
        if (TextUtils.isEmpty(itemIdByUID)) {
            return false;
        }
        String itemAttribute = this.f19864b.getItemAttribute(itemIdByUID, GET_STR_CONST(40));
        String itemAttribute2 = this.f19864b.getItemAttribute(itemIdByUID, GET_STR_CONST(41));
        jdump("InAppBilling", itemAttribute + "," + itemAttribute2);
        return !TextUtils.isEmpty(itemAttribute) && itemAttribute.equals("0") && !TextUtils.isEmpty(itemAttribute2) && itemAttribute2.equals("0");
    }

    public boolean isItemSkuManaged(String str) {
        String itemIdByUID = ((ServerInfo) this.f19864b).getItemIdByUID(str);
        if (TextUtils.isEmpty(itemIdByUID)) {
            return false;
        }
        String itemAttribute = this.f19864b.getItemAttribute(itemIdByUID, GET_STR_CONST(40));
        jdump("InAppBilling", itemAttribute);
        return !TextUtils.isEmpty(itemAttribute) && itemAttribute.equals("1");
    }

    @Override // com.gameloft.android.ANMP.GloftGGHM.iab.IABTransaction
    public /* bridge */ /* synthetic */ boolean notifyActivityResult(int i10, int i11, Intent intent) {
        return super.notifyActivityResult(i10, i11, intent);
    }

    @Override // com.gameloft.android.ANMP.GloftGGHM.iab.IABTransaction
    public void notifyPostNativePause() {
        info("InAppBilling", "notifyPostNativePause");
    }

    @Override // com.gameloft.android.ANMP.GloftGGHM.iab.IABTransaction
    public void notifyPostNativeResume() {
        info("InAppBilling", "notifyPostNativeResume");
        ServerInfo serverInfo = getServerInfo();
        if (serverInfo == null) {
            return;
        }
        serverInfo.getUpdateProfileInfo();
        if (serverInfo.getTotalItems() == 0) {
            return;
        }
        GMPUtils gMPUtils = GMPUtils.getInstance();
        if (gMPUtils.isSetupDone() && !this.f19742g) {
            gMPUtils.launchQueryPurchases(SUtils.getActivity(), this.f19745j);
        }
        this.f19742g = false;
    }

    @Override // com.gameloft.android.ANMP.GloftGGHM.iab.IABTransaction
    public /* bridge */ /* synthetic */ void notifyPreNativePause() {
        super.notifyPreNativePause();
    }

    @Override // com.gameloft.android.ANMP.GloftGGHM.iab.IABTransaction
    public /* bridge */ /* synthetic */ void notifyPreNativeResume() {
        super.notifyPreNativeResume();
    }

    @Override // com.android.billingclient.api.PurchasesUpdatedListener
    public void onPurchasesUpdated(BillingResult billingResult, List<Purchase> list) {
        GMPUtils gMPUtils = GMPUtils.getInstance();
        this.f19742g = true;
        gMPUtils.handlePurchase(billingResult, list);
    }

    @Override // com.gameloft.android.ANMP.GloftGGHM.iab.IABTransaction
    public void requestProductData(String str) {
        GMPUtils gMPUtils = GMPUtils.getInstance();
        this.f19864b.getUpdateProfileInfo();
        gMPUtils.launchQueryProductDetails(SUtils.getActivity(), this.f19750o, str);
    }

    @Override // com.gameloft.android.ANMP.GloftGGHM.iab.IABTransaction
    public void requestSubscriptionData(String str) {
        this.f19864b.getUpdateProfileInfo();
        this.f19864b.searchForDefaultBillingMethod(str);
        JSONObject jSONObject = new JSONObject();
        try {
            if (c(str) && isItemIdASubscription(str)) {
                com.gameloft.android.ANMP.GloftGGHM.iab.e eVar = (com.gameloft.android.ANMP.GloftGGHM.iab.e) f19735p.get(this.f19864b.getItemUID());
                jSONObject.put(GET_STR_CONST(41), eVar != null ? new JSONObject(eVar.getOriginalJson()) : null);
                jSONObject.put(GET_STR_CONST(43), 1);
            } else {
                jSONObject.put(GET_STR_CONST(43), -3);
            }
        } catch (JSONException e10) {
            dbg_exception(e10);
        }
        String string = jSONObject.toString();
        jdump("InAppBilling", string);
        Bundle bundle = new Bundle();
        bundle.putInt(GET_STR_CONST(2), 16);
        byte[] bytes = new byte[0];
        String strGET_STR_CONST = GET_STR_CONST(15);
        String str2 = InAppBilling.f19871k;
        bundle.putByteArray(strGET_STR_CONST, str2 != null ? str2.getBytes() : bytes);
        String strGET_STR_CONST2 = GET_STR_CONST(22);
        String str3 = InAppBilling.f19875o;
        bundle.putByteArray(strGET_STR_CONST2, str3 != null ? str3.getBytes() : bytes);
        String strGET_STR_CONST3 = GET_STR_CONST(16);
        String str4 = InAppBilling.f19874n;
        if (str4 != null) {
            bytes = str4.getBytes();
        }
        bundle.putByteArray(strGET_STR_CONST3, bytes);
        bundle.putInt(GET_STR_CONST(4), 1);
        bundle.putByteArray(GET_STR_CONST(3), string.getBytes());
        try {
        } catch (Exception e11) {
            err("InAppBilling", "Error invoking reflex method " + e11.getMessage());
        }
    }

    @Override // com.gameloft.android.ANMP.GloftGGHM.iab.IABTransaction
    public boolean requestTransaction(String str) {
        this.f19864b.getUpdateProfileInfo();
        this.f19864b.searchForDefaultBillingMethod(str);
        if (!d(str, true)) {
            f();
        }
        return true;
    }

    @Override // com.gameloft.android.ANMP.GloftGGHM.iab.IABTransaction
    public boolean restoreTransactions() {
        info("InAppBilling", "Restore Transactions started");
        GMPUtils gMPUtils = GMPUtils.getInstance();
        gMPUtils.launchQueryPurchases(SUtils.getActivity(), this.f19747l);
        gMPUtils.launchQueryPurchases(SUtils.getActivity(), this.f19747l, "subs");
        return true;
    }

    @Override // com.gameloft.android.ANMP.GloftGGHM.iab.IABTransaction
    public void sendNotifyConfirmation(String str) {
        String str2;
        String str3;
        info("InAppBilling", "Consuming product with Store from Game");
        jdump("InAppBilling", str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str.contains("|")) {
            String[] strArrSplit = str.split("\\|");
            str2 = strArrSplit[0];
            str3 = strArrSplit[1];
        } else {
            str2 = str;
            str3 = null;
        }
        jdump("InAppBilling", str3);
        jdump("InAppBilling", str2);
        if (TextUtils.isEmpty(str3)) {
            return;
        }
        this.f19864b.getUpdateProfileInfo();
        String uIDByItemId = this.f19864b.getUIDByItemId(InAppBilling.f19873m);
        jdump("InAppBilling", uIDByItemId);
        com.gameloft.android.ANMP.GloftGGHM.iab.e eVar = (com.gameloft.android.ANMP.GloftGGHM.iab.e) f19735p.get(uIDByItemId);
        if (eVar == null) {
            err("InAppBilling", "sendNotifyConfirmation: PurchaseInfo not found for sku[" + uIDByItemId + C3411b4.j.f36702e);
            return;
        }
        jdump("InAppBilling", eVar.getOriginalJson());
        GMPUtils gMPUtils = GMPUtils.getInstance();
        g(eVar);
        if (isItemIdConsumable(InAppBilling.f19873m)) {
            f19735p.remove(uIDByItemId);
        }
        gMPUtils.launchConsumeProductRequest(SUtils.getActivity(), eVar, null);
    }

    public void setCurrentUpgradeDowngradeSubscriptionSku(String str) {
        this.f19740e = str;
    }

    public void setItemToRestore(String str) {
        this.f19739d = str;
    }

    public void setTransactionBeingHandled(boolean z10) {
        this.f19742g = z10;
    }

    @Override // com.gameloft.android.ANMP.GloftGGHM.iab.IABTransaction
    public void showDialog(int i10, String str) {
        if (i10 == 3) {
            i(str);
        } else {
            h(i10, str);
        }
    }

    @Override // com.gameloft.android.ANMP.GloftGGHM.iab.IABTransaction
    public void requestSubscriptionData() {
        jdump("InAppBilling", "requestSubscriptionData");
        getServerInfo().getUpdateProfileInfo();
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            if (!f19735p.isEmpty()) {
                Iterator it = f19735p.entrySet().iterator();
                jSONObject.put(GET_STR_CONST(43), 1);
                while (it.hasNext()) {
                    com.gameloft.android.ANMP.GloftGGHM.iab.e eVar = (com.gameloft.android.ANMP.GloftGGHM.iab.e) ((Map.Entry) it.next()).getValue();
                    String str = eVar.getProducts().get(0);
                    jdump("InAppBilling", str);
                    try {
                        if (isItemSkuASubscription(str)) {
                            jSONArray.put(new JSONObject(eVar.getOriginalJson()));
                        }
                    } catch (JSONException e10) {
                        dbg_exception(e10);
                    }
                }
                if (jSONArray.length() > 0) {
                    jSONObject.put(GET_STR_CONST(42), jSONArray);
                } else {
                    jSONObject.put(GET_STR_CONST(43), -3);
                }
            } else {
                jSONObject.put(GET_STR_CONST(43), -3);
            }
        } catch (JSONException e11) {
            dbg_exception(e11);
        }
        String string = jSONObject.toString();
        jdump("InAppBilling", string);
        Bundle bundle = new Bundle();
        bundle.putInt(GET_STR_CONST(2), 17);
        byte[] bytes = new byte[0];
        String strGET_STR_CONST = GET_STR_CONST(15);
        String str2 = InAppBilling.f19871k;
        bundle.putByteArray(strGET_STR_CONST, str2 != null ? str2.getBytes() : bytes);
        String strGET_STR_CONST2 = GET_STR_CONST(22);
        String str3 = InAppBilling.f19875o;
        bundle.putByteArray(strGET_STR_CONST2, str3 != null ? str3.getBytes() : bytes);
        String strGET_STR_CONST3 = GET_STR_CONST(16);
        String str4 = InAppBilling.f19874n;
        if (str4 != null) {
            bytes = str4.getBytes();
        }
        bundle.putByteArray(strGET_STR_CONST3, bytes);
        bundle.putInt(GET_STR_CONST(4), 2);
        bundle.putByteArray(GET_STR_CONST(3), string.getBytes());
        try {
        } catch (Exception e12) {
            err("InAppBilling", "Error invoking reflex method " + e12.getMessage());
        }
    }
}
