package com.tapjoy;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.facebook.share.internal.ShareConstants;
import com.tapjoy.TJAdUnitConstants;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"SetJavaScriptEnabled"})
public class TJAdUnitJSBridge implements TJWebViewJSInterfaceListener {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Object f52975h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TJWebViewJSInterface f52976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TJJSBridgeDelegate f52977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TJSplitWebView f52978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ProgressDialog f52979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f52980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TapjoyCache f52981f;
    public boolean didLaunchOtherActivity = false;
    public boolean allowRedirect = true;
    public String otherActivityCallbackID = null;
    public boolean customClose = false;
    public boolean closeRequested = false;
    public String splitWebViewCallbackID = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ConcurrentLinkedQueue f52982g = new ConcurrentLinkedQueue();

    @SuppressLint({"AddJavascriptInterface"})
    public TJAdUnitJSBridge(TJJSBridgeDelegate tJJSBridgeDelegate) {
        this.f52977b = tJJSBridgeDelegate;
        TapjoyLog.i("creating AdUnit/JS Bridge");
        WebView webView = tJJSBridgeDelegate.getWebView();
        if (webView == null) {
            TapjoyLog.e("Cannot create AdUnitJSBridge -- webview is NULL");
            return;
        }
        TJWebViewJSInterface tJWebViewJSInterface = new TJWebViewJSInterface(webView, this);
        this.f52976a = tJWebViewJSInterface;
        webView.addJavascriptInterface(tJWebViewJSInterface, TJAdUnitConstants.JAVASCRIPT_INTERFACE_ID);
        setEnabled(true);
        try {
            Context context = tJJSBridgeDelegate.getContext();
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            this.f52981f = new TapjoyCache(context);
            if (bundle.containsKey("appJSMessageHandler")) {
                if (f52975h == null) {
                    f52975h = Class.forName(bundle.getString("appJSMessageHandler")).newInstance();
                }
                f52975h.getClass().getDeclaredMethod("setHandler", Object.class, String.class).invoke(f52975h, new u(this), u.class.getDeclaredMethods()[0].getName());
            }
        } catch (PackageManager.NameNotFoundException e10) {
            e = e10;
            throw new RuntimeException(e);
        } catch (ClassNotFoundException unused) {
            TapjoyLog.d("No app-provided support for JS handler");
        } catch (IllegalAccessException e11) {
            e = e11;
            throw new RuntimeException(e);
        } catch (InstantiationException e12) {
            e = e12;
            throw new RuntimeException(e);
        } catch (NoSuchMethodException e13) {
            e = e13;
            throw new RuntimeException(e);
        } catch (InvocationTargetException e14) {
            e = e14;
            throw new RuntimeException(e);
        }
    }

    public final /* synthetic */ void a(JSONObject jSONObject, JSONArray jSONArray, JSONObject jSONObject2, String str, String str2, String str3, String str4, String str5) {
        WebView webView = this.f52977b.getWebView();
        if (webView != null) {
            TJSplitWebView tJSplitWebView = this.f52978c;
            if (tJSplitWebView == null) {
                ViewParent parent = webView.getParent();
                if (parent instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    TJSplitWebView tJSplitWebView2 = new TJSplitWebView(this.f52977b.getContext(), jSONObject, this.f52977b.getStatusBarHeight(), this);
                    this.f52978c = tJSplitWebView2;
                    viewGroup.addView(tJSplitWebView2, new RelativeLayout.LayoutParams(-1, -1));
                    this.f52978c.animateOpen(viewGroup);
                }
            } else {
                tJSplitWebView.setExitHosts(jSONArray);
                this.f52978c.applyLayoutOption(jSONObject2);
            }
            TJSplitWebView tJSplitWebView3 = this.f52978c;
            if (tJSplitWebView3 != null) {
                tJSplitWebView3.setUserAgent(str);
                this.f52978c.setTrigger(str2, str3);
                this.splitWebViewCallbackID = str4;
                try {
                    this.f52978c.loadUrl(str5);
                    return;
                } catch (Exception e10) {
                    TapjoyLog.w(e10.getMessage());
                    return;
                }
            }
        }
        this.f52978c = null;
        this.splitWebViewCallbackID = null;
        invokeJSCallback(str4, Boolean.FALSE);
    }

    public void alert(JSONObject jSONObject, String str) {
        String str2;
        JSONArray jSONArray;
        String string;
        TapjoyLog.d("alert_method: " + jSONObject);
        String string2 = "";
        try {
            string = jSONObject.getString("title");
        } catch (Exception e10) {
            e = e10;
            str2 = "";
        }
        try {
            string2 = jSONObject.getString("message");
            jSONArray = jSONObject.getJSONArray(TJAdUnitConstants.String.BUTTONS);
        } catch (Exception e11) {
            e = e11;
            str2 = string2;
            string2 = string;
            invokeJSCallback(str, Boolean.FALSE);
            TapjoyLog.w(e.getMessage());
            jSONArray = null;
            String str3 = str2;
            string = string2;
            string2 = str3;
        }
        Context context = this.f52977b.getContext();
        if (context == null) {
            TapjoyLog.d("Cannot alert -- TJAdUnitActivity is null");
            return;
        }
        AlertDialog alertDialogCreate = new AlertDialog.Builder(context, R.style.Theme.Material.Light.Dialog.Alert).setTitle(string).setMessage(string2).create();
        if (jSONArray == null || jSONArray.length() == 0) {
            invokeJSCallback(str, Boolean.FALSE);
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (i10 < jSONArray.length()) {
            int i11 = i10 != 0 ? i10 != 1 ? -1 : -3 : -2;
            try {
                arrayList.add(jSONArray.getString(i10));
            } catch (Exception e12) {
                TapjoyLog.e(e12.getMessage());
            }
            alertDialogCreate.setButton(i11, (CharSequence) arrayList.get(i10), new m(this, str));
            i10++;
        }
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.setCanceledOnTouchOutside(false);
        alertDialogCreate.show();
    }

    public void cacheAsset(JSONObject jSONObject, final String str) {
        String string;
        Long lValueOf = 0L;
        try {
            String string2 = jSONObject.getString("url");
            try {
                string = jSONObject.getString(TapjoyConstants.TJC_PLACEMENT_OFFER_ID);
            } catch (Exception unused) {
                string = "";
            }
            String str2 = string;
            try {
                lValueOf = Long.valueOf(jSONObject.getLong(TapjoyConstants.TJC_TIME_TO_LIVE));
            } catch (Exception unused2) {
            }
            TapjoyCache tapjoyCache = this.f52981f;
            if (tapjoyCache != null) {
                tapjoyCache.cacheUrl(string2, str2, lValueOf.longValue(), new oc.l() { // from class: q5.e
                    @Override // oc.l
                    public final Object invoke(Object obj) {
                        return this.f81844a.a(str, (Boolean) obj);
                    }
                });
            } else {
                invokeJSCallback(str, Boolean.FALSE);
            }
        } catch (Exception unused3) {
            TapjoyLog.w("Unable to cache asset. Invalid parameters.");
            invokeJSCallback(str, Boolean.FALSE);
        }
    }

    public void cachePathForURL(JSONObject jSONObject, String str) {
        try {
            String string = jSONObject.getString("url");
            TapjoyCache tapjoyCache = this.f52981f;
            if (tapjoyCache != null) {
                invokeJSCallback(str, tapjoyCache.getPathOfCachedURL(string));
            } else {
                invokeJSCallback(str, "");
            }
        } catch (Exception unused) {
            invokeJSCallback(str, "");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void checkPermission(org.json.JSONObject r8, java.lang.String r9) {
        /*
            Method dump skipped, instruction units count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.TJAdUnitJSBridge.checkPermission(org.json.JSONObject, java.lang.String):void");
    }

    public void cleanUpJSBridge() {
        TJWebViewJSInterface tJWebViewJSInterface = this.f52976a;
        if (tJWebViewJSInterface != null) {
            WebView webView = tJWebViewJSInterface.f53162b;
            if (webView != null) {
                webView.removeAllViews();
                this.f52976a.f53162b.destroy();
                this.f52976a.f53162b = null;
            }
            this.f52976a = null;
        }
    }

    public void clearCache(JSONObject jSONObject, String str) {
        TapjoyCache tapjoyCache = this.f52981f;
        if (tapjoyCache == null) {
            invokeJSCallback(str, Boolean.FALSE);
        } else {
            tapjoyCache.clearUrlCache();
            invokeJSCallback(str, Boolean.TRUE);
        }
    }

    public void closeRequested(Boolean bool) {
        TJSplitWebView tJSplitWebView = this.f52978c;
        if (tJSplitWebView != null) {
            if (tJSplitWebView.goBack()) {
                return;
            }
            this.f52978c.f53110j.dismissSplitView(null, null);
        } else {
            this.closeRequested = true;
            HashMap map = new HashMap();
            map.put("forceClose", bool);
            invokeJSAdunitMethod(TJAdUnitConstants.String.CLOSE_REQUESTED, map);
        }
    }

    public void contentError(JSONObject jSONObject, String str) {
        int i10;
        String string;
        try {
            i10 = jSONObject.getInt("code");
        } catch (JSONException e10) {
            TapjoyLog.e(e10.getLocalizedMessage());
            i10 = -1;
        }
        try {
            string = jSONObject.getString("message");
        } catch (JSONException e11) {
            TapjoyLog.e(e11.getLocalizedMessage());
            string = "Unknown Content Error";
        }
        TJJSBridgeDelegate tJJSBridgeDelegate = this.f52977b;
        if (tJJSBridgeDelegate == null) {
            invokeJSCallback(str, Boolean.FALSE);
        } else {
            tJJSBridgeDelegate.fireContentError(new TJError(i10, string));
            invokeJSCallback(str, Boolean.TRUE);
        }
    }

    public void contentReady(JSONObject jSONObject, String str) {
        invokeJSCallback(str, Boolean.valueOf(this.f52977b.fireContentReady()));
    }

    public void destroy() {
    }

    public void dismiss(JSONObject jSONObject, String str) {
        invokeJSCallback(str, Boolean.TRUE);
        this.f52977b.dismiss();
    }

    public void dismissSplitView(JSONObject jSONObject, String str) {
        TapjoyUtil.runOnMainThread(new s(this, str));
    }

    public void dismissStoreView(JSONObject jSONObject, String str) {
        dismissSplitView(jSONObject, str);
    }

    public void display() {
        invokeJSAdunitMethod("display", new Object[0]);
    }

    public void displayFullscreenWebview(JSONObject jSONObject, String str) {
        String string;
        Boolean boolValueOf = null;
        try {
            string = jSONObject.getString("url");
        } catch (JSONException unused) {
            string = null;
        }
        try {
            if (jSONObject.has(TJAdUnitConstants.String.REUSE_HTML)) {
                boolValueOf = Boolean.valueOf(jSONObject.getBoolean(TJAdUnitConstants.String.REUSE_HTML));
            }
        } catch (JSONException unused2) {
        }
        if ((string == null || string.length() == 0) && boolValueOf == null) {
            invokeJSCallback(str, Boolean.FALSE);
            return;
        }
        Intent intent = new Intent(this.f52977b.getContext(), (Class<?>) TJWebViewActivity.class);
        intent.setAction("android.intent.action.VIEW");
        intent.setPackage(this.f52977b.getContext().getPackageName());
        intent.putExtra("url", string);
        intent.putExtra(TJAdUnitConstants.String.REUSE_HTML, boolValueOf);
        String str2 = (String) this.f52977b.getData(TJAdUnitConstants.String.HTML, String.class);
        if (str2 != null) {
            intent.putExtra(TJAdUnitConstants.String.HTML, str2);
        }
        this.f52977b.getContext().startActivity(intent);
        invokeJSCallback(str, Boolean.TRUE);
    }

    public void displayStoreURL(JSONObject jSONObject, String str) {
        displayURL(jSONObject, str);
    }

    public void displayURL(final JSONObject jSONObject, final String str) {
        final String str2;
        final String strOptString;
        try {
            String strOptString2 = jSONObject.optString("style");
            final String strOptString3 = jSONObject.optString("url");
            String strOptString4 = jSONObject.optString("deeplink");
            final JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(TJAdUnitConstants.String.SPLIT_VIEW_LAYOUT);
            final JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(TJAdUnitConstants.String.SPLIT_VIEW_EXIT_HOSTS);
            final String strOptString5 = jSONObject.optString(TJAdUnitConstants.String.USER_AGENT, null);
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(TJAdUnitConstants.String.SPLIT_VIEW_TRIGGER);
            if (jSONObjectOptJSONObject2 != null) {
                String strOptString6 = jSONObjectOptJSONObject2.optString(TJAdUnitConstants.String.SPLIT_VIEW_TRIGGER_ON, null);
                strOptString = jSONObjectOptJSONObject2.optString("to", null);
                str2 = strOptString6;
            } else {
                str2 = null;
                strOptString = null;
            }
            if (TJAdUnitConstants.String.STYLE_SPLIT.equals(strOptString2)) {
                TapjoyUtil.runOnMainThread(new Runnable() { // from class: q5.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f81847a.a(jSONObject, jSONArrayOptJSONArray, jSONObjectOptJSONObject, strOptString5, str2, strOptString, str, strOptString3);
                    }
                });
                return;
            }
            this.didLaunchOtherActivity = true;
            this.otherActivityCallbackID = str;
            if (strOptString4.isEmpty()) {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(strOptString3));
                if (jSONObject.optBoolean(TJAdUnitConstants.String.USE_ACTIVITY_NEW_TASK, true)) {
                    intent.addFlags(268435456);
                }
                this.f52977b.getContext().startActivity(intent);
                return;
            }
            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(strOptString4));
            intent2.setPackage("com.android.vending");
            Activity activity = (Activity) this.f52977b.getContext();
            if (activity == null) {
                invokeJSCallback(str, Boolean.FALSE);
            } else if (intent2.resolveActivity(activity.getPackageManager()) == null) {
                this.f52977b.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(strOptString3)));
                invokeJSCallback(str, Boolean.FALSE);
            } else {
                activity.startActivityForResult(intent2, 0);
                invokeJSCallback(str, Boolean.TRUE);
            }
        } catch (Exception e10) {
            invokeJSCallback(str, Boolean.TRUE);
            TapjoyLog.e(e10.getMessage());
        }
    }

    public void fetchData(JSONObject jSONObject, String str) {
        try {
            invokeJSCallback(str, new TJDataFetcher().a(jSONObject.getJSONArray("values")));
        } catch (Exception e10) {
            invokeJSCallback(str, Boolean.FALSE);
            TapjoyLog.e("Exception: " + e10);
        }
    }

    public void flushBacklogMessageQueue() {
        while (true) {
            Pair pair = (Pair) this.f52982g.poll();
            if (pair == null) {
                return;
            } else {
                onDispatchMethod((String) pair.first, (JSONObject) pair.second);
            }
        }
    }

    public void flushMessageQueue() {
        TJWebViewJSInterface tJWebViewJSInterface = this.f52976a;
        if (tJWebViewJSInterface == null) {
            return;
        }
        tJWebViewJSInterface.flushMessageQueue();
    }

    public void getCachedAssets(JSONObject jSONObject, String str) {
        TapjoyCache tapjoyCache = this.f52981f;
        if (tapjoyCache != null) {
            invokeJSCallback(str, tapjoyCache.cachedAssetsToJSON());
        } else {
            invokeJSCallback(str, "");
        }
    }

    public void getDeviceTheme(JSONObject jSONObject, String str) {
        try {
            if (this.f52977b.getContext() == null) {
                invokeJSCallback(str, TapjoyConstants.TJC_THEME_LIGHT);
            } else {
                invokeJSCallback(str, (this.f52977b.getContext().getResources().getConfiguration().uiMode & 48) == 32 ? TapjoyConstants.TJC_THEME_DARK : TapjoyConstants.TJC_THEME_LIGHT);
            }
        } catch (Exception unused) {
            invokeJSCallback(str, TapjoyConstants.TJC_THEME_LIGHT);
        }
    }

    public void getKeyValue(JSONObject jSONObject, String str) {
        try {
            invokeJSCallback(str, new TJKeyValueStorage(this.f52977b.getContext()).getValue(jSONObject.getString("key")));
        } catch (Exception e10) {
            invokeJSCallback(str, Boolean.FALSE);
            TapjoyLog.w("Exception: " + e10);
        }
    }

    public void getOrientation(JSONObject jSONObject, String str) {
        invokeJSCallback(str, this.f52977b.getOrientation());
    }

    public void getSplitViewURL(JSONObject jSONObject, String str) {
        TapjoyUtil.runOnMainThread(new t(this, str));
    }

    public void getStatusBarHeight(JSONObject jSONObject, String str) {
        try {
            invokeJSCallback(str, Integer.valueOf(this.f52977b.getStatusBarHeight()));
        } catch (Exception unused) {
        }
    }

    public void getTextZoom(JSONObject jSONObject, String str) {
        TapjoyUtil.runOnMainThread(new o(this, str));
    }

    public void hasSplitView(JSONObject jSONObject, String str) {
        TapjoyUtil.runOnMainThread(new r(this, str));
    }

    public void invokeJSAdunitMethod(String str, Object... objArr) {
        ArrayList<?> arrayList = new ArrayList<>(Arrays.asList(objArr));
        TJWebViewJSInterface tJWebViewJSInterface = this.f52976a;
        if (tJWebViewJSInterface != null) {
            tJWebViewJSInterface.callback(arrayList, str, (String) null);
        }
    }

    public void invokeJSCallback(String str, Object... objArr) {
        if (TextUtils.isEmpty(str)) {
            TapjoyLog.d("invokeJSCallback -- no callbackID provided");
            return;
        }
        ArrayList<?> arrayList = new ArrayList<>(Arrays.asList(objArr));
        TJWebViewJSInterface tJWebViewJSInterface = this.f52976a;
        if (tJWebViewJSInterface != null) {
            tJWebViewJSInterface.callback(arrayList, "", str);
        }
    }

    public void isNetworkAvailable(JSONObject jSONObject, String str) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f52977b.getContext().getSystemService("connectivity")).getActiveNetworkInfo();
            invokeJSCallback(str, Boolean.valueOf(activeNetworkInfo != null && activeNetworkInfo.isAvailable() && activeNetworkInfo.isConnected()));
        } catch (Exception unused) {
            invokeJSCallback(str, Boolean.FALSE);
        }
    }

    public void log(JSONObject jSONObject, String str) {
        try {
            TapjoyLog.d("Logging message=" + jSONObject.getString("message"));
            invokeJSCallback(str, Boolean.TRUE);
        } catch (Exception e10) {
            invokeJSCallback(str, Boolean.FALSE);
            TapjoyLog.e(e10.getMessage());
        }
    }

    public void notifyOrientationChanged(String str, int i10, int i11) {
        HashMap map = new HashMap();
        map.put("orientation", str);
        map.put("width", Integer.valueOf(i10));
        map.put("height", Integer.valueOf(i11));
        invokeJSAdunitMethod(TJAdUnitConstants.String.ORIENTATION_CHANGED_EVENT, map);
    }

    public void notifyThemeChanged(String str) {
        invokeJSAdunitMethod(TJAdUnitConstants.String.THEME_CHANGED_EVENT, str);
    }

    @Override // com.tapjoy.TJWebViewJSInterfaceListener
    public void onDispatchMethod(String str, JSONObject jSONObject) {
        if (!this.f52980e) {
            TapjoyLog.d("Bridge currently disabled. Adding " + str + " to message queue");
            this.f52982g.add(new Pair(str, jSONObject));
            return;
        }
        String strOptString = null;
        try {
            strOptString = jSONObject.optString(TJAdUnitConstants.String.CALLBACK_ID, null);
            JSONObject jSONObject2 = jSONObject.getJSONObject("data");
            Method method = TJAdUnitJSBridge.class.getMethod(str, JSONObject.class, String.class);
            TapjoyLog.d("Dispatching method: " + method + " with data=" + jSONObject2 + "; callbackID=" + strOptString);
            if (this.f52976a == null) {
                return;
            }
            method.invoke(this, jSONObject2, strOptString);
        } catch (Exception unused) {
            TapjoyLog.w("API unavailable, please update to latest SDK");
            invokeJSCallback(strOptString, Boolean.FALSE);
        }
    }

    public void openApp(JSONObject jSONObject, String str) {
        try {
            Context context = this.f52977b.getContext();
            context.startActivity(context.getPackageManager().getLaunchIntentForPackage(jSONObject.getString(TJAdUnitConstants.String.BUNDLE)));
            invokeJSCallback(str, Boolean.TRUE);
        } catch (Exception e10) {
            invokeJSCallback(str, Boolean.FALSE);
            e10.printStackTrace();
        }
    }

    public void openSettingsByAction(JSONObject jSONObject, String str) {
        if (this.f52977b.getContext() == null) {
            invokeJSCallback(str, Boolean.FALSE);
            return;
        }
        try {
            String string = jSONObject.getString("action");
            Intent intent = new Intent(string);
            if (jSONObject.has(ShareConstants.MEDIA_URI)) {
                intent.setData(Uri.parse(jSONObject.getString(ShareConstants.MEDIA_URI)));
            } else if ("android.settings.APP_NOTIFICATION_SETTINGS".equals(string) && jSONObject.optBoolean("includePackage", false)) {
                String packageName = this.f52977b.getContext().getPackageName();
                int i10 = this.f52977b.getContext().getApplicationInfo().uid;
                if (Build.VERSION.SDK_INT >= 26) {
                    intent.putExtra("android.provider.extra.APP_PACKAGE", packageName);
                } else {
                    intent.putExtra("app_package", packageName);
                    intent.putExtra("app_uid", i10);
                }
            } else if (jSONObject.has("includePackage") && jSONObject.getBoolean("includePackage")) {
                intent.setData(Uri.parse("package:" + this.f52977b.getContext().getPackageName()));
            }
            this.f52977b.getContext().startActivity(intent);
            invokeJSCallback(str, Boolean.TRUE);
        } catch (Exception e10) {
            TapjoyLog.e(e10.getMessage());
            invokeJSCallback(str, Boolean.FALSE);
        }
    }

    public void pause() {
        try {
            invokeJSAdunitMethod("onVisibilityStateChange", TJAdUnitConstants.String.HIDDEN);
        } catch (Exception e10) {
            TapjoyLog.e("Exception: " + e10);
        }
    }

    public void present(JSONObject jSONObject, String str) {
        try {
            Boolean boolValueOf = Boolean.FALSE;
            Boolean boolValueOf2 = Boolean.valueOf(jSONObject.getString(TJAdUnitConstants.String.VISIBLE));
            try {
                boolValueOf = Boolean.valueOf(jSONObject.getString("transparent"));
            } catch (Exception unused) {
            }
            try {
                this.customClose = Boolean.valueOf(jSONObject.getString(TJAdUnitConstants.String.CUSTOM_CLOSE)).booleanValue();
            } catch (Exception unused2) {
            }
            final boolean zBooleanValue = boolValueOf2.booleanValue();
            final boolean zBooleanValue2 = boolValueOf.booleanValue();
            final WebView webView = this.f52977b.getWebView();
            TapjoyUtil.runOnMainThread(new Runnable() { // from class: q5.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f81857a.a(webView, zBooleanValue, zBooleanValue2);
                }
            });
            invokeJSCallback(str, Boolean.TRUE);
        } catch (Exception e10) {
            invokeJSCallback(str, Boolean.FALSE);
            TapjoyLog.e(e10.getMessage());
        }
    }

    public void removeAssetFromCache(JSONObject jSONObject, String str) {
        try {
            String string = jSONObject.getString("url");
            TapjoyCache tapjoyCache = this.f52981f;
            if (tapjoyCache != null) {
                invokeJSCallback(str, Boolean.valueOf(tapjoyCache.removeUrlCache(string)));
            } else {
                invokeJSCallback(str, Boolean.FALSE);
            }
        } catch (Exception unused) {
            TapjoyLog.w("Unable to cache asset. Invalid parameters.");
            invokeJSCallback(str, Boolean.FALSE);
        }
    }

    public void resume() {
        try {
            invokeJSAdunitMethod("onVisibilityStateChange", TJAdUnitConstants.String.VISIBLE);
        } catch (Exception e10) {
            TapjoyLog.e("Exception: " + e10);
        }
    }

    public void sendMessageToApp(JSONObject jSONObject, String str) {
        try {
            Object obj = f52975h;
            if (obj != null) {
                obj.getClass().getDeclaredMethod("onMessage", String.class, Object.class).invoke(f52975h, "message", jSONObject.get("message"));
                invokeJSCallback(str, Boolean.TRUE);
            }
        } catch (Exception e10) {
            invokeJSCallback(str, Boolean.FALSE);
            TapjoyLog.e("Exception: " + e10);
        }
    }

    public void setAllowRedirect(JSONObject jSONObject, String str) {
        boolean z10;
        try {
            z10 = jSONObject.getBoolean("enabled");
        } catch (Exception unused) {
            z10 = true;
        }
        this.allowRedirect = z10;
        invokeJSCallback(str, Boolean.TRUE);
    }

    public void setBackgroundColor(JSONObject jSONObject, String str) {
        try {
            this.f52977b.setBackgroundColor(jSONObject.getString("backgroundColor"), new p(this, str));
        } catch (Exception unused) {
            TapjoyLog.w("Unable to set background color. Invalid parameters.");
            invokeJSCallback(str, Boolean.FALSE);
        }
    }

    public void setCloseButtonClickable(JSONObject jSONObject, String str) {
        try {
            this.f52977b.setCloseButtonClickable(jSONObject.optBoolean(TJAdUnitConstants.String.CLICKABLE));
            invokeJSCallback(str, Boolean.TRUE);
        } catch (Exception e10) {
            invokeJSCallback(str, Boolean.FALSE);
            TapjoyLog.e(e10.getMessage());
        }
    }

    public void setCloseButtonVisible(JSONObject jSONObject, String str) {
        try {
            this.f52977b.setCloseButtonVisible(jSONObject.getBoolean(TJAdUnitConstants.String.VISIBLE));
            invokeJSCallback(str, Boolean.TRUE);
        } catch (Exception e10) {
            invokeJSCallback(str, Boolean.FALSE);
            e10.printStackTrace();
        }
    }

    public void setEnabled(boolean z10) {
        this.f52980e = z10;
        if (z10) {
            flushBacklogMessageQueue();
        }
    }

    public void setEventPreloadLimit(JSONObject jSONObject, String str) {
        if (this.f52981f == null) {
            invokeJSCallback(str, Boolean.FALSE);
            return;
        }
        try {
            TJPlacementManager.setCachedPlacementLimit(jSONObject.getInt(TJAdUnitConstants.String.TJC_PLACEMENT_CACHE_LIMIT));
            invokeJSCallback(str, Boolean.TRUE);
        } catch (Exception unused) {
            TapjoyLog.w("Unable to set Tapjoy cache's event preload limit. Invalid parameters.");
            invokeJSCallback(str, Boolean.FALSE);
        }
    }

    public void setKeyValue(JSONObject jSONObject, String str) {
        try {
            new TJKeyValueStorage(this.f52977b.getContext()).setValue(jSONObject.getString("key"), jSONObject.get("value"));
            invokeJSCallback(str, Boolean.TRUE);
        } catch (Exception e10) {
            invokeJSCallback(str, Boolean.FALSE);
            TapjoyLog.e("Exception: " + e10);
        }
    }

    public void setNavigationEventBlocker(JSONObject jSONObject, String str) {
        invokeJSCallback(str, Boolean.FALSE);
    }

    public void setOrientation(JSONObject jSONObject, String str) {
        try {
            String string = jSONObject.getString("orientation");
            invokeJSCallback(str, Boolean.valueOf(this.f52977b.setOrientation((string.equals("landscape") || string.equals(TJAdUnitConstants.String.LANDSCAPE_LEFT)) ? 8 : string.equals(TJAdUnitConstants.String.LANDSCAPE_RIGHT) ? 0 : 1)));
        } catch (Exception unused) {
            invokeJSCallback(str, Boolean.FALSE);
        }
    }

    public void setPrerenderLimit(JSONObject jSONObject, String str) {
        try {
            TJPlacementManager.setPreRenderedPlacementLimit(jSONObject.getInt(TJAdUnitConstants.String.TJC_PLACEMENT_PRE_RENDERED_LIMIT));
            invokeJSCallback(str, Boolean.TRUE);
        } catch (Exception unused) {
            TapjoyLog.w("Unable to set Tapjoy placement pre-render limit. Invalid parameters.");
            invokeJSCallback(str, Boolean.FALSE);
        }
    }

    public void setScrollable(JSONObject jSONObject, String str) {
        invokeJSCallback(str, Boolean.FALSE);
    }

    public void setSpinnerVisible(JSONObject jSONObject, String str) {
        try {
            boolean z10 = jSONObject.getBoolean(TJAdUnitConstants.String.VISIBLE);
            String strOptString = jSONObject.optString("title");
            String strOptString2 = jSONObject.optString("message");
            Context context = this.f52977b.getContext();
            if (context != null) {
                TapjoyUtil.runOnMainThread(new q(this, z10, context, strOptString, strOptString2, str));
            } else {
                TapjoyLog.d("Cannot setSpinnerVisible -- Context is null");
                invokeJSCallback(str, Boolean.FALSE);
            }
        } catch (Exception e10) {
            invokeJSCallback(str, Boolean.FALSE);
            TapjoyLog.e(e10.getMessage());
        }
    }

    public void setTextZoom(JSONObject jSONObject, String str) {
        try {
            float f10 = (float) jSONObject.getDouble(TJAdUnitConstants.String.TEXT_ZOOM);
            this.f52977b.setTextZoom(f10);
            invokeJSAdunitMethod(str, Float.valueOf(f10));
        } catch (JSONException e10) {
            throw new RuntimeException(e10);
        }
    }

    public void setupSdkBeacons(JSONObject jSONObject, String str) {
        TapjoyLog.d("setupSdkBeacons_method: " + jSONObject);
        try {
            this.f52977b.setupSdkBeacons(new com.tapjoy.internal.g0(jSONObject.getString("url"), jSONObject.getJSONObject("params"), jSONObject.getJSONObject(TJAdUnitConstants.String.BEACON_PATH_MAP)));
            HashMap map = new HashMap();
            map.put("status", "true");
            invokeJSCallback(str, map);
        } catch (Exception e10) {
            invokeJSCallback(str, Boolean.FALSE);
            TapjoyLog.w(e10.getMessage());
        }
    }

    public void shouldClose(JSONObject jSONObject, String str) {
        try {
            this.f52977b.shouldClose(Boolean.valueOf(jSONObject.getString("close")).booleanValue());
            invokeJSCallback(str, Boolean.TRUE);
        } catch (Exception e10) {
            invokeJSCallback(str, Boolean.FALSE);
            this.f52977b.shouldClose(true);
            TapjoyLog.e(e10.getMessage());
        }
        this.closeRequested = false;
    }

    public void unsetOrientation(JSONObject jSONObject, String str) {
        invokeJSCallback(str, Boolean.valueOf(this.f52977b.unsetOrientation()));
    }

    public void invokeJSAdunitMethod(String str, Map<String, Object> map) {
        TJWebViewJSInterface tJWebViewJSInterface = this.f52976a;
        if (tJWebViewJSInterface != null) {
            tJWebViewJSInterface.callback(map, str, (String) null);
        }
    }

    public void invokeJSCallback(String str, Map<String, Object> map) {
        this.f52976a.callback(map, "", str);
    }

    public final /* synthetic */ kotlin.m a(String str, Boolean bool) {
        invokeJSCallback(str, Boolean.TRUE);
        return kotlin.m.f77947a;
    }

    public final /* synthetic */ void a(WebView webView, boolean z10, boolean z11) {
        if (webView != null) {
            webView.post(new v(this, webView, z10, z11));
        }
    }
}
