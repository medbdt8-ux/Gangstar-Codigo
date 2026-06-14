package com.gameloft.android.ANMP.GloftGGHM.iab;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.gameloft.android.ANMP.GloftGGHM.R;
import com.gameloft.android.ANMP.GloftGGHM.iab.common.DefReader;
import com.gameloft.android.ANMP.GloftGGHM.iab.common.StringEncrypter;
import com.gameloft.android.ANMP.GloftGGHM.iab.utils.SUtils;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class InAppBilling {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static InAppBilling f19867g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static int f19868h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static String f19869i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static String f19870j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static String f19871k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static String f19872l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static String f19873m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static String f19874n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static String f19875o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static String f19876p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static String f19877q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static String f19878r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static int f19879s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static boolean f19880t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static int f19881u = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static int f19882v = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ServerInfo f19883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList f19884b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f19885c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f19886d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f19887e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private IABTransaction f19888f;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            InAppBilling.dbg("InAppBilling", "[Get srvc name List] Retrying in a few seconds...");
            try {
                Thread.sleep(5000L);
            } catch (Exception e10) {
                InAppBilling.dbg_exception(e10);
            }
            InAppBilling.this.d();
        }
    }

    class b extends com.gameloft.android.ANMP.GloftGGHM.iab.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f19890a;

        b(String str) {
            this.f19890a = str;
        }

        @Override // com.gameloft.android.ANMP.GloftGGHM.iab.c
        public void runCallBack(Bundle bundle) {
            InAppBilling.this.f19885c = false;
            InAppBilling.dbg("InAppBilling", "[Get srvc name List] Callback");
            if (bundle.getInt("a5") == 1) {
                String string = bundle.getString("a4");
                String string2 = bundle.getString("a7");
                InAppBilling.jdump("InAppBilling", string);
                InAppBilling.ll_info(3, 4, "Banned service list:(seconds)");
                try {
                    String string3 = new JSONObject(string2).getString(InAppBilling.GET_STR_CONST(71));
                    if (TextUtils.isEmpty(string3)) {
                        InAppBilling.f19882v = 3;
                        return;
                    }
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt(InAppBilling.GET_STR_CONST(2), 22);
                    byte[] bytes = new byte[0];
                    bundle2.putByteArray(InAppBilling.GET_STR_CONST(62), string != null ? string.getBytes() : bytes);
                    String strGET_STR_CONST = InAppBilling.GET_STR_CONST(63);
                    String str = this.f19890a;
                    bundle2.putByteArray(strGET_STR_CONST, str != null ? str.getBytes() : bytes);
                    String strGET_STR_CONST2 = InAppBilling.GET_STR_CONST(64);
                    if (string3 != null) {
                        bytes = string3.getBytes();
                    }
                    bundle2.putByteArray(strGET_STR_CONST2, bytes);
                    try {
                        int i10 = ((Bundle) Class.forName(InAppBilling.GET_FQCN(75)).getMethod(InAppBilling.GET_STR_CONST(83), Bundle.class).invoke(null, bundle2)).getInt("R");
                        InAppBilling.jdump("InAppBilling", "result=" + i10);
                        if (i10 != 0) {
                            InAppBilling.f19882v = 3;
                            InAppBilling.this.f19884b.clear();
                            return;
                        }
                        try {
                            JSONArray jSONArray = new JSONArray(string);
                            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                                InAppBilling.this.f19884b.add(jSONArray.getString(i11));
                            }
                        } catch (JSONException unused) {
                            InAppBilling.this.f19884b.clear();
                        }
                    } catch (Exception e10) {
                        InAppBilling.err("InAppBilling", "A: Error invoking reflex method " + e10.getMessage());
                    }
                } catch (JSONException unused2) {
                    InAppBilling.f19882v = 3;
                }
            }
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Thread.sleep(2000L);
            } catch (Exception e10) {
                InAppBilling.dbg_exception(e10);
            }
            InAppBilling.this.d();
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                InAppBilling.this.g(1);
            } catch (Exception e10) {
                InAppBilling.dbg_exception(e10);
            }
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f19894a;

        e(int i10) {
            this.f19894a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                InAppBilling.this.g(this.f19894a);
            } catch (Exception e10) {
                InAppBilling.dbg_exception(e10);
            }
        }
    }

    private static String GES(int i10) {
        return StringEncrypter.getString(i10);
    }

    private static String GET_APP_HDER() {
        return a(19, 2);
    }

    private static String GET_ECOMMERCE_URL() {
        return a(23, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String GET_FQCN(int i10) {
        return a(5, i10);
    }

    private static String GET_NEW_NOUNCE() {
        return a(18, 1);
    }

    private static String GET_PRODUCT_ID_HDER() {
        return a(21, 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String GET_STR_CONST(int i10) {
        return a(0, i10);
    }

    private static String GET_VERSION_HDER() {
        return a(20, 3);
    }

    private static String GRS(int i10) {
        return SUtils.getContext().getString(i10);
    }

    public static String a(int i10, int i11) {
        Bundle bundle = new Bundle();
        bundle.putInt("O", i10);
        bundle.putInt("I", i11);
        Bundle bundleNativeSendDataGuard = nativeSendDataGuard(bundle);
        if (bundleNativeSendDataGuard != null) {
            return bundleNativeSendDataGuard.getString("R");
        }
        return null;
    }

    public static String b(int i10, String str, int i11, String str2) {
        Bundle bundle = new Bundle();
        bundle.putInt("O", i10);
        bundle.putInt("I", i11);
        if (str != null) {
            bundle.putByteArray(GET_STR_CONST(24), str.getBytes());
        }
        if (str2 == null) {
            return "";
        }
        bundle.putByteArray(GET_STR_CONST(7), str2.getBytes());
        Bundle bundleNativeSendDataGuard = nativeSendDataGuard(bundle);
        if (bundleNativeSendDataGuard != null) {
            return bundleNativeSendDataGuard.getString("R");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void d() {
        dbg("InAppBilling", "[Get srvc name List]");
        String strGET_ECOMMERCE_URL = GET_ECOMMERCE_URL();
        j();
        String strF = f();
        if (!TextUtils.isEmpty(strF) && !TextUtils.isEmpty(strGET_ECOMMERCE_URL)) {
            String str = strGET_ECOMMERCE_URL + GET_STR_CONST(72);
            jdump("InAppBilling", str);
            if (this.f19884b.isEmpty() && !this.f19885c) {
                this.f19885c = true;
                IABRequestHandler.getInstance().doRequestByGet(str, null, strF, new b(this.f19887e));
            }
            return;
        }
        new Thread(new a()).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void dbg(String str, String str2) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void dbg_exception(Exception exc) {
    }

    private Bundle e(int i10, Bundle bundle) {
        int i11;
        Iterator it;
        Field field;
        String tUserId;
        if (i10 == 8) {
            byte[] bArr = new byte[0];
            IABTransaction iABTransaction = this.f19888f;
            if (iABTransaction == null || (tUserId = iABTransaction.getTUserId()) == null) {
                bundle.putByteArray(GET_STR_CONST(3), bArr);
            } else {
                bundle.putByteArray(GET_STR_CONST(3), tUserId.getBytes());
            }
        } else if (i10 == 9) {
            byte[] bArr2 = new byte[0];
            String str = Locale.getDefault().toString() + "@currency=";
            if (str != null) {
                bundle.putByteArray(GET_STR_CONST(3), str.getBytes());
            } else {
                bundle.putByteArray(GET_STR_CONST(3), bArr2);
            }
        } else if (i10 == 13) {
            try {
                Class<?> cls = null;
                Intent intentAddCategory = new Intent("android.intent.action.MAIN", (Uri) null).addCategory("android.intent.category.LAUNCHER");
                err("InAppBilling", "GET_STR_CONST(IAB_RESULT): " + GET_STR_CONST(3));
                err("InAppBilling", "GET_STR_CONST(IAB_I_PACKS_LIST): " + GET_STR_CONST(141));
                err("InAppBilling", "GET_STR_CONST(CN_CONTEXT): " + GET_STR_CONST(Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE));
                err("InAppBilling", "GET_STR_CONST(MN_GET_PACKAGE_MANAGER): " + GET_STR_CONST(142));
                err("InAppBilling", "GET_STR_CONST(MN_GET_INSTALLED_PACKAGES): " + GET_STR_CONST(143));
                err("InAppBilling", "GET_STR_CONST(MN_QUERY_INTENT_ACTIVITIES): " + GET_STR_CONST(144));
                err("InAppBilling", "GET_STR_CONST(FN_ACTIVITY_INFO): " + GET_STR_CONST(139));
                StringBuilder sb2 = new StringBuilder();
                sb2.append("GET_STR_CONST(FN_NAME): ");
                int i12 = 140;
                sb2.append(GET_STR_CONST(140));
                err("InAppBilling", sb2.toString());
                bundle.putInt(GET_STR_CONST(3), 0);
                String strGET_STR_CONST = GET_STR_CONST(141);
                ArrayList arrayList = new ArrayList();
                Object objInvoke = Class.forName(GET_STR_CONST(Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE)).getMethod(GET_STR_CONST(142), null).invoke(SUtils.getActivity(), null);
                Class<?> cls2 = objInvoke.getClass();
                String strGET_STR_CONST2 = GET_STR_CONST(143);
                Class cls3 = Integer.TYPE;
                List list = (List) cls2.getMethod(strGET_STR_CONST2, cls3).invoke(objInvoke, 0);
                List list2 = (List) cls2.getMethod(GET_STR_CONST(144), Intent.class, cls3).invoke(objInvoke, intentAddCategory, 0);
                try {
                    if (list2.size() == 0) {
                        bundle.putInt(GET_STR_CONST(3), 1);
                    } else {
                        Iterator it2 = list2.iterator();
                        Class<?> cls4 = null;
                        Field field2 = null;
                        Field field3 = null;
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            if (cls4 == null) {
                                field2 = next.getClass().getField(GET_STR_CONST(139));
                                cls4 = cls;
                            }
                            Object obj = field2.get(next);
                            if (field3 == null) {
                                cls4 = obj.getClass();
                                field3 = cls4.getField(GET_STR_CONST(i12));
                            }
                            String str2 = (String) field3.get(obj);
                            String[] strArrSplit = strGET_STR_CONST.split(",");
                            int length = strArrSplit.length;
                            int i13 = 0;
                            while (i13 < length) {
                                if (str2.contains(strArrSplit[i13])) {
                                    it = it2;
                                    bundle.putInt(GET_STR_CONST(3), 1);
                                } else {
                                    it = it2;
                                }
                                i13++;
                                it2 = it;
                            }
                            i12 = 140;
                            cls = null;
                        }
                    }
                    Class<?> cls5 = null;
                    Field field4 = null;
                    for (Object obj2 : list) {
                        if (cls5 == null) {
                            Class<?> cls6 = obj2.getClass();
                            field = cls6.getField(GET_STR_CONST(138));
                            cls5 = cls6;
                        } else {
                            field = field4;
                        }
                        arrayList.add((String) field.get(obj2));
                        field4 = field;
                    }
                    if (arrayList.isEmpty()) {
                        bundle.putInt(GET_STR_CONST(3), 1);
                    }
                    for (String str3 : strGET_STR_CONST.split(",")) {
                        if (arrayList.contains(str3)) {
                            bundle.putInt(GET_STR_CONST(3), 1);
                        }
                    }
                } catch (Exception e10) {
                    e = e10;
                    i11 = 3;
                    bundle.putInt(GET_STR_CONST(i11), 1);
                    err("InAppBilling", "Something went wrong " + e.getMessage());
                }
            } catch (Exception e11) {
                e = e11;
                i11 = 3;
            }
        }
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void err(String str, String str2) {
    }

    private String f() {
        JSONObject jSONObject = new JSONObject();
        try {
            String strGET_APP_HDER = GET_APP_HDER();
            if (TextUtils.isEmpty(strGET_APP_HDER)) {
                return null;
            }
            jSONObject.put(GET_STR_CONST(67), strGET_APP_HDER);
            jSONObject.put(GET_STR_CONST(68), GET_VERSION_HDER());
            jSONObject.put(GET_STR_CONST(69), GET_PRODUCT_ID_HDER());
            jSONObject.put(GET_STR_CONST(70), this.f19887e);
            return jSONObject.toString();
        } catch (JSONException e10) {
            err("InAppBilling", e10.getMessage());
            dbg_exception(e10);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean g(int i10) {
        try {
            f19879s = i10;
            dbg("InAppBilling", "handleOperations [msg] " + i10);
            if (i10 != 2) {
                if (i10 == 1) {
                    try {
                        info("InAppBilling", "OP_IAB_IS_SUPPORTED");
                        if (this.f19888f == null) {
                            this.f19888f = new GMPHelper(this.f19883a);
                        }
                        this.f19888f.isBillingSupported();
                    } catch (Exception e10) {
                        dbg_exception(e10);
                    }
                    return true;
                }
                if (i10 == 3) {
                    ll_info(5, 4, "OP_SEND_CONFIRMATION Start");
                    this.f19888f.sendNotifyConfirmation(f19877q);
                    ll_info(5, 4, "OP_SEND_CONFIRMATION End");
                    return true;
                }
                if (i10 == 7) {
                    dbg("InAppBilling", "msg == OP_RESTORE_TRANS");
                    ll_info(5, 4, "OP_RESTORE_TRANS Start");
                    if (this.f19883a == null) {
                        this.f19883a = new ServerInfo();
                    }
                    if (this.f19888f == null) {
                        this.f19888f = new GMPHelper(this.f19883a);
                    }
                    this.f19888f.restoreTransactions();
                    ll_info(5, 4, "OP_RESTORE_TRANS End");
                    return true;
                }
                if (i10 == 10) {
                    IABTransaction iABTransaction = this.f19888f;
                    if (iABTransaction != null) {
                        iABTransaction.requestProductData(f19870j);
                    }
                    return true;
                }
                if (i10 == 11) {
                    IABTransaction iABTransaction2 = this.f19888f;
                    if (iABTransaction2 != null) {
                        iABTransaction2.requestSubscriptionData(f19871k);
                    }
                    return true;
                }
                if (i10 != 12) {
                    return false;
                }
                IABTransaction iABTransaction3 = this.f19888f;
                if (iABTransaction3 != null) {
                    iABTransaction3.requestSubscriptionData();
                }
                return true;
            }
            dbg("InAppBilling", "msg.what == OP_TRANSACTION");
            dbg("InAppBilling", "mServerInfo Value: " + this.f19883a);
            try {
                ll_info(5, 4, "OP_TRANSACTION Start");
                if (this.f19888f == null) {
                    this.f19888f = new GMPHelper(this.f19883a);
                }
            } catch (Exception e11) {
                dbg_exception(e11);
            }
            if (h()) {
                info("InAppBilling", "Waitting for pending transaction");
                ll_info(4, 4, "Waitting for pending transaction");
                i();
                jdump("InAppBilling", "transaction step");
                int i11 = f19868h;
                if (i11 == 1 || i11 == 2 || i11 == 5 || i11 == 3 || i11 == 6 || i11 == 10) {
                    this.f19888f.showDialog(3, f19871k);
                }
                return true;
            }
            dbg("InAppBilling", "searchForDefaultBillingMethod ( value: " + f19871k + " )");
            this.f19883a.searchForDefaultBillingMethod(f19871k);
            c();
            int i12 = f19882v;
            if (i12 == 3 || f19881u != 0) {
                int i13 = f19881u;
                if (i13 == 1) {
                    this.f19888f.showDialog(2, f19871k);
                } else if (i12 == 3 || i13 == 2) {
                    this.f19888f.showDialog(1, f19871k);
                }
            } else if (this.f19888f.requestTransaction(f19871k)) {
                dbg("InAppBilling", "Buying callback enabled");
                ll_info(5, 4, "Transaction started successfully");
            } else {
                info("InAppBilling", "Sync Fail at buying");
                ll_info(1, 3, "Cannot start transaction");
            }
            dbg("InAppBilling", "msg.what == OP_TRANSACTION end");
            ll_info(5, 4, "OP_TRANSACTION End");
            return true;
        } catch (Throwable th) {
            throw th;
        }
        throw th;
    }

    public static Bundle getData(Bundle bundle) {
        return getInstance().GetData(bundle);
    }

    public static InAppBilling getInstance() {
        if (f19867g == null) {
            f19867g = new InAppBilling();
        }
        return f19867g;
    }

    public static String gk() {
        if (f19869i == null) {
            f19869i = DefReader.getInstance().getPlainDef("8xXpyJ/aaU+WyaTOuk/h+YoKvMgdqz/Xa+7fVPUlYxzMgKZSPIJ21eiUJwfKv3dIMnJk/RkEmdTZ0OPBMbF/buNJmKfBRae86KtsoRjMQNqhTvyLyE8+zyQfYXoOx3hHA8fPPdZx0MggRkv89U4utGJTh48Gw4dEtEU/p4PqK8hobA9wETms1JhHvH+OXW8bMDhA4Buryg5NnaCYel13qoxYGR4aRGT2Nl2c0o2xdGaarkJqBM7QBRGsJsMQcwahuuzzqfapmqRbjqf3/k4S/tAHLmFXj2g2Zd3VV907YaIW+EQD8FCad7CMFA3skV3LHSxQVkgjJpxL6UNDWYxD8Mr+yFlwcOjZfekXO5Uq9JWJK9PUMt7YUYINcfVl7uGCjZAc/2CnFVmo4c/ZCMIPW4C21i3G8vG+pEdMn1Z0CgrxNUD9gFY/B8498n0zaT/miKAGHIZ7jCAMw4NLc7NtC/0WjM2YbzPFRE77qLqVuu/65FEV/0u/Pn+5C2NwyAPif9vp4NqsSwf9JYSFnNasUg==", "GGHM");
        }
        if (f19869i == null) {
            f19869i = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA0apk+aD46nv4t2utni2rYmToO0pFHM9UlqohWyCvaYQo18ElxTRyPLN5cHpyypZltSPNx+QnlZYV9aM/CVoKgTH58djTrnIok8YABn1tz89nHR9wsP5Akz5js3E2AaiJLWm/HsAuERH3pLg/oHoWTBBr0+iXuWUGeLH0KATN/6STKLNZLpdXyHXyQayUzFdSuYKOOnxHVJX79ty5kluCqRlSpfHHOd93lKi6L8+p92RB9pwcXeEjjHfAw7EGzdS7slkE1na/L75TcoBNhQxG9RdvZfnXfWnHJ07n+051qlVwF7FXgbpHrnOpC9uJOFjrSJa+VM25pQfymmzoR6LEDwIDAQAB";
        }
        return f19869i;
    }

    private boolean h() {
        try {
            Boolean boolValueOf = Boolean.valueOf(new StringEncrypter(GES(R.string.A), GES(R.string.S)).decrypt(SUtils.getPreferenceString(GES(R.string.F), GES(R.string.C))).split(GES(R.string.E))[0]);
            err("InAppBilling", "Is Transaction Pending? " + boolValueOf);
            return boolValueOf.booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    private static void info(String str, String str2) {
    }

    public static void init(Activity activity) {
        info("InAppBilling", "Init from PluginManager");
        SUtils.setActivity(activity);
        SUtils.setContext(activity);
        if (f19880t) {
            return;
        }
        f19880t = true;
    }

    private void j() {
        this.f19887e = GET_NEW_NOUNCE();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void jdump(String str, String str2) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ll_info(int i10, int i11, String str) {
    }

    public static native void nativeInit(Context context);

    public static native Bundle nativeSendData(Bundle bundle);

    public static Bundle nativeSendDataGuard(Bundle bundle) {
        try {
            return nativeSendData(bundle);
        } catch (Exception | UnsatisfiedLinkError unused) {
            return null;
        }
    }

    public Bundle GetData(Bundle bundle) {
        int i10 = bundle.getInt(GET_STR_CONST(2));
        if (i10 == 2 || i10 == 11 || i10 == 14) {
            f19871k = bundle.getString(GET_STR_CONST(7));
            f19872l = bundle.getString(GET_STR_CONST(13));
        }
        if (i10 == 10) {
            f19870j = bundle.getString(GET_STR_CONST(15));
        }
        if (i10 == 3) {
            f19877q = bundle.getString(GET_STR_CONST(17));
            f19873m = bundle.getString(GET_STR_CONST(7));
        }
        if (i10 == 0) {
            getInstance().initIAB();
        }
        if (i10 == 2 || i10 == 1 || i10 == 7 || i10 == 3 || i10 == 10 || i10 == 11 || i10 == 12 || i10 == 14) {
            new Thread(new e(i10)).start();
        }
        return e(i10, bundle);
    }

    public void c() {
        if (this.f19884b.isEmpty()) {
            d();
            f19882v = 3;
            return;
        }
        try {
            f19882v = f19881u;
            Object objInvoke = Class.forName(GET_STR_CONST(Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE)).getMethod(GET_STR_CONST(Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE), String.class).invoke(SUtils.getActivity(), "activity");
            List list = (List) objInvoke.getClass().getMethod(GET_STR_CONST(Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE), Integer.TYPE).invoke(objInvoke, Integer.MAX_VALUE);
            if (Build.VERSION.SDK_INT <= 25) {
                if (list != null && !list.isEmpty()) {
                    Field field = list.get(0).getClass().getField(GET_STR_CONST(Sdk.SDKError.Reason.PRIVACY_URL_ERROR_VALUE));
                    Iterator it = list.iterator();
                    Class<?> cls = null;
                    Method method = null;
                    while (it.hasNext()) {
                        Object obj = field.get(it.next());
                        if (cls == null) {
                            cls = obj.getClass();
                            method = cls.getMethod(GET_STR_CONST(134), null);
                        }
                        if (this.f19884b.contains(IABRequestHandler.getInstance().SHA256(method.invoke(obj, null) + this.f19886d))) {
                            f19882v = 3;
                            ll_info(1, 3, "No-valid service was detected");
                            err("InAppBilling", "No-valid service was detected");
                            return;
                        }
                    }
                }
                f19882v = 3;
                ll_info(1, 3, "Empty list detected");
                return;
            }
            Method method2 = objInvoke.getClass().getMethod(GET_STR_CONST(135), null);
            list.clear();
            List list2 = (List) method2.invoke(objInvoke, null);
            if (list2 != null && !list2.isEmpty()) {
                Field field2 = list2.get(0).getClass().getField(GET_STR_CONST(Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE));
                for (Object obj2 : list2) {
                    if (this.f19884b.contains(IABRequestHandler.getInstance().SHA256(field2.get(obj2) + this.f19886d))) {
                        f19882v = 3;
                        ll_info(1, 3, "No-valid process was detected");
                        err("InAppBilling", "No-valid process was detected");
                        return;
                    }
                }
                return;
            }
            f19882v = 3;
            ll_info(1, 3, "Empty list detected");
        } catch (Exception e10) {
            f19882v = 3;
            ll_info(1, 3, "Error: " + e10.getMessage());
        }
    }

    public void clear() {
        info("InAppBilling", "Clear Transaction info");
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = Boolean.TRUE;
        SUtils.setPreference(GES(R.string.F), GRS(R.string.T), GES(R.string.C));
        SUtils.setPreference(GES(R.string.G), GRS(R.string.B), GES(R.string.C));
        SUtils.setPreference(GES(R.string.H), GRS(R.string.B), GES(R.string.C));
        SUtils.setPreference(GES(R.string.I), GRS(R.string.B), GES(R.string.C));
        SUtils.setPreference(GES(R.string.J), bool2.toString(), GES(R.string.C));
        SUtils.setPreference(GES(R.string.M), 0, GES(R.string.C));
        SUtils.setPreference(GES(R.string.K), bool.toString(), GES(R.string.C));
        SUtils.setPreference(GES(R.string.P), bool.toString(), GES(R.string.C));
    }

    public String getCurrentBillingMethod() {
        if (!TextUtils.isEmpty(f19872l)) {
            dbg("InAppBilling", "getCurrentBillingMethod() mExtraData: " + f19872l);
            try {
                String string = new JSONObject(f19872l).getString("billing_name");
                if (!string.equals(f19878r)) {
                    setCurrentBillingMethod(string);
                }
                dbg("InAppBilling", "getCurrentBillingMethod() mBillingMethod: " + f19878r);
                jdump("InAppBilling", f19878r);
            } catch (JSONException e10) {
                dbg_exception(e10);
            }
        }
        return f19878r;
    }

    public IABTransaction getIABTransaction() {
        return this.f19888f;
    }

    void i() {
        Boolean boolValueOf;
        err("InAppBilling", "Load Transaction info");
        StringEncrypter stringEncrypter = new StringEncrypter(GES(R.string.A), GES(R.string.R));
        String preferenceString = SUtils.getPreferenceString(GES(R.string.F), GES(R.string.C));
        try {
            String[] strArrSplit = stringEncrypter.decrypt(preferenceString).split(GES(R.string.E));
            info("InAppBilling", "Decrypting values " + preferenceString + " found: " + strArrSplit[0]);
            boolValueOf = Boolean.valueOf(strArrSplit[0]);
        } catch (Exception unused) {
            boolValueOf = Boolean.FALSE;
        }
        if (boolValueOf.booleanValue()) {
            f19870j = stringEncrypter.decrypt(SUtils.getPreferenceString(GES(R.string.G), GES(R.string.C)));
            f19871k = stringEncrypter.decrypt(SUtils.getPreferenceString(GES(R.string.H), GES(R.string.C)));
            f19874n = stringEncrypter.decrypt(SUtils.getPreferenceString(GES(R.string.I), GES(R.string.C)));
            f19875o = stringEncrypter.decrypt(SUtils.getPreferenceString(GES(R.string.J), GES(R.string.C)));
            f19868h = Integer.parseInt(stringEncrypter.decrypt(SUtils.getPreferenceString(GES(R.string.M), GES(R.string.C))));
            f19876p = stringEncrypter.decrypt(SUtils.getPreferenceString(GES(R.string.O), GES(R.string.C)));
            getInstance().f19883a.searchForDefaultBillingMethod(f19871k);
        }
    }

    public void initIAB() {
        info("InAppBilling", "Init from IAP Lib");
        new Thread(new c()).start();
        this.f19886d = GET_STR_CONST(73);
        if (this.f19883a == null) {
            info("InAppBilling", "Creating server info");
            this.f19883a = new ServerInfo();
        }
        if (f19881u == -1) {
            SUtils.getActivity().runOnUiThread(new d());
        }
    }

    public void save(int i10) {
        err("InAppBilling", "Save Transaction info: " + i10);
        StringEncrypter stringEncrypter = new StringEncrypter(GES(R.string.A), GES(R.string.Q));
        Boolean bool = Boolean.FALSE;
        GES(R.string.E);
        stringEncrypter.getValue();
        GES(R.string.E);
        String[] strArr = {Boolean.TRUE.toString(), bool.toString(), bool.toString()};
        GES(R.string.E);
        stringEncrypter.getValue();
        GES(R.string.E);
        String str = strArr[0] + GES(R.string.E) + strArr[2] + GES(R.string.E) + strArr[1];
        GES(R.string.E);
        stringEncrypter.getValue();
        GES(R.string.E);
        SUtils.setPreference(GES(R.string.F), stringEncrypter.encrypt(str), GES(R.string.C));
        String strGES = GES(R.string.G);
        String strGRS = f19870j;
        if (strGRS == null) {
            strGRS = GRS(R.string.B);
        }
        SUtils.setPreference(strGES, stringEncrypter.encrypt(strGRS), GES(R.string.C));
        String strGES2 = GES(R.string.H);
        String strGRS2 = f19871k;
        if (strGRS2 == null) {
            strGRS2 = GRS(R.string.B);
        }
        SUtils.setPreference(strGES2, stringEncrypter.encrypt(strGRS2), GES(R.string.C));
        String strGES3 = GES(R.string.I);
        String strGRS3 = f19874n;
        if (strGRS3 == null) {
            strGRS3 = GRS(R.string.B);
        }
        SUtils.setPreference(strGES3, stringEncrypter.encrypt(strGRS3), GES(R.string.C));
        String strGES4 = GES(R.string.J);
        String strGRS4 = f19875o;
        if (strGRS4 == null) {
            strGRS4 = GRS(R.string.B);
        }
        SUtils.setPreference(strGES4, stringEncrypter.encrypt(strGRS4), GES(R.string.C));
        SUtils.setPreference(GES(R.string.M), stringEncrypter.encrypt(i10 + GRS(R.string.B)), GES(R.string.C));
        long jCurrentTimeMillis = i10 == 1 ? 300000L : (i10 == 4 || i10 == 3 || i10 == 6 || i10 == 10) ? System.currentTimeMillis() : 0L;
        SUtils.setPreference(GES(R.string.N), jCurrentTimeMillis + GRS(R.string.B), GES(R.string.C));
        info("InAppBilling", "Saving pending time: " + jCurrentTimeMillis);
        f19868h = i10;
    }

    public void saveLastItem(int i10) {
        err("InAppBilling", "Save Last Item info: " + i10);
        StringEncrypter stringEncrypter = new StringEncrypter(GES(R.string.A), GES(R.string.S));
        Boolean bool = Boolean.FALSE;
        GES(R.string.E);
        stringEncrypter.getValue();
        GES(R.string.E);
        String[] strArr = {Boolean.TRUE.toString(), bool.toString(), bool.toString()};
        GES(R.string.E);
        stringEncrypter.getValue();
        GES(R.string.E);
        String str = f19871k + GES(R.string.E) + strArr[2] + GES(R.string.E) + i10;
        GES(R.string.E);
        stringEncrypter.getValue();
        GES(R.string.E);
        SUtils.setPreference(GES(R.string.L), stringEncrypter.encrypt(str), GES(R.string.C));
    }

    public void setCurrentBillingMethod(String str) {
        f19878r = str;
    }

    public static String b(int i10, String str, String str2, String str3) {
        Bundle bundle = new Bundle();
        bundle.putInt("O", i10);
        if (str != null) {
            bundle.putByteArray(GET_STR_CONST(24), str.getBytes());
        }
        if (str2 == null) {
            return "";
        }
        bundle.putByteArray(GET_STR_CONST(23), str2.getBytes());
        if (str3 == null) {
            return "";
        }
        bundle.putByteArray(GET_STR_CONST(7), str3.getBytes());
        Bundle bundleNativeSendDataGuard = nativeSendDataGuard(bundle);
        if (bundleNativeSendDataGuard != null) {
            return bundleNativeSendDataGuard.getString("R");
        }
        return null;
    }

    public static String c(int i10, int i11, int i12, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt("O", i10);
        bundle.putInt("L", i11);
        bundle.putInt(ExifInterface.LATITUDE_SOUTH, i12);
        if (str != null) {
            bundle.putByteArray(GET_STR_CONST(23), str.getBytes());
        }
        Bundle bundleNativeSendDataGuard = nativeSendDataGuard(bundle);
        if (bundleNativeSendDataGuard != null) {
            return bundleNativeSendDataGuard.getString("R");
        }
        return null;
    }
}
