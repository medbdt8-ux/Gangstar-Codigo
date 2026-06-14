package com.tapjoy;

import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class TJWebViewJSInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentLinkedQueue f53161a = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WebView f53162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TJWebViewJSInterfaceListener f53163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f53164d;

    public TJWebViewJSInterface(WebView webView, TJWebViewJSInterfaceListener tJWebViewJSInterfaceListener) {
        this.f53162b = webView;
        this.f53163c = tJWebViewJSInterfaceListener;
    }

    public void callback(ArrayList<?> arrayList, String str, String str2) {
        try {
            callbackToJavaScript(new JSONArray((Collection) arrayList), str, str2);
        } catch (Exception e10) {
            TapjoyLog.w(e10.getMessage());
        }
    }

    public void callbackToJavaScript(Object obj, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(TJAdUnitConstants.String.ARGUMENTS, obj);
            if (str != null && str.length() > 0) {
                jSONObject.put("method", str);
            }
            JSONObject jSONObject2 = new JSONObject();
            if (str2 != null && str2.length() > 0) {
                jSONObject2.put(TJAdUnitConstants.String.CALLBACK_ID, str2);
            }
            jSONObject2.put("data", jSONObject);
            String str3 = "javascript:if(window.AndroidWebViewJavascriptBridge) AndroidWebViewJavascriptBridge._handleMessageFromAndroid('" + jSONObject2 + "');";
            if (!this.f53164d) {
                this.f53161a.add(str3);
                return;
            }
            WebView webView = this.f53162b;
            if (webView != null) {
                TapjoyUtil.runOnMainThread(new r0(webView, str3));
            } else {
                TapjoyLog.w("No available webview to execute js");
            }
        } catch (Exception e10) {
            TapjoyLog.w("Exception in callback to JS: " + e10);
        }
    }

    @JavascriptInterface
    public void dispatchMethod(String str) {
        TapjoyLog.d("dispatchMethod params: " + str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getJSONObject("data").getString("method");
            TJWebViewJSInterfaceListener tJWebViewJSInterfaceListener = this.f53163c;
            if (tJWebViewJSInterfaceListener == null || this.f53162b == null) {
                return;
            }
            tJWebViewJSInterfaceListener.onDispatchMethod(string, jSONObject);
        } catch (Exception e10) {
            TapjoyLog.w(e10.getMessage());
        }
    }

    public void flushMessageQueue() {
        if (this.f53164d) {
            return;
        }
        while (true) {
            String str = (String) this.f53161a.poll();
            if (str == null) {
                this.f53164d = true;
                return;
            } else {
                WebView webView = this.f53162b;
                if (webView != null) {
                    TapjoyUtil.runOnMainThread(new r0(webView, str));
                }
            }
        }
    }

    public void callback(Map<?, ?> map, String str, String str2) {
        try {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(new JSONObject(map));
            callbackToJavaScript(jSONArray, str, str2);
        } catch (Exception e10) {
            TapjoyLog.w("Exception in callback to JS: " + e10.toString());
        }
    }
}
