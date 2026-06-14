package gadsme.support;

import android.app.Activity;
import android.graphics.Bitmap;
import android.webkit.WebView;
import gadsme.bind.Support;
import gadsme.support.resource.Resource;
import gadsme.support.webview.WebResource;

/* JADX INFO: loaded from: classes8.dex */
public class Web {
    public static void click(int i10, double d10, double d11) {
        WebResource webResource = (WebResource) Resource.getInstance(i10);
        if (webResource != null) {
            webResource.click((int) Math.round(((double) webResource.getContentWidth()) * d10), (int) Math.round(((double) webResource.getContentHeight()) * d11));
        }
    }

    public static void load(int i10, String str, String str2, boolean z10, int i11, int i12, int i13, int i14, int i15, final Support.Func0<Void> func0, final Support.Func3<Integer, Integer, Integer, Void> func3, final Support.Func1<String, Void> func1, final Support.Func1<String, Void> func12, final Support.Func0<Void> func02, final Support.Func1<String, Void> func13, final Support.Func2<String, Integer, Void> func2) {
        WebResource webResource;
        WebResource webResource2 = (WebResource) Resource.getInstance(i10);
        if (webResource2 == null) {
            webResource = new WebResource(i10, (Activity) Support.getContext(), z10, i11, i12, -1.0d);
        } else {
            if (webResource2.getWidth() != i11 || webResource2.getHeight() != i12) {
                throw new RuntimeException("Requesting a texture size different from the initial call for the same resource id: " + i10);
            }
            webResource = null;
        }
        if (webResource2 == null) {
            webResource2 = webResource;
        }
        if (webResource != null) {
            Bitmap.Config config = Bitmap.Config.RGB_565;
            if (i15 != 1) {
                config = Bitmap.Config.ARGB_8888;
            }
            webResource.initBitmap(config, i15);
            webResource.requestBitmapRender();
        }
        final WebResource webResource3 = webResource2;
        webResource2.load(str, str2, i13, i14, new WebResource.Listener() { // from class: gadsme.support.Web.1
            @Override // gadsme.support.webview.WebResource.Listener
            public void onBitmapReady(Bitmap.Config config2, int i16, int i17) {
                func3.run(Integer.valueOf(webResource3.getTargetBitmapFormat()), Integer.valueOf(i16), Integer.valueOf(i17));
            }

            @Override // gadsme.support.webview.WebResource.Listener
            public void onDestroyWebView() {
                func02.run();
            }

            @Override // gadsme.support.webview.WebResource.Listener
            public void onError(String str3, int i16) {
                func2.run(str3, Integer.valueOf(i16));
            }

            @Override // gadsme.support.webview.WebResource.Listener
            public void onImpression(String str3) {
                func1.run(str3);
            }

            @Override // gadsme.support.webview.WebResource.Listener
            public void onPageClick(String str3) {
                func12.run(str3);
            }

            @Override // gadsme.support.webview.WebResource.Listener
            public void onPageLoaded() {
                func0.run();
            }

            @Override // gadsme.support.webview.WebResource.Listener
            public void onReset() {
            }

            @Override // gadsme.support.webview.WebResource.Listener
            public void onWarning(String str3) {
                func13.run(str3);
            }
        });
    }

    public static void release(int i10, Support.Func2<Boolean, String, Void> func2) {
        WebResource webResource = (WebResource) Resource.getInstance(i10);
        if (webResource == null) {
            func2.run(Boolean.FALSE, "No web resource to release associated with resource id #" + i10);
            return;
        }
        try {
            webResource.destroy();
            func2.run(Boolean.TRUE, null);
        } catch (Throwable th) {
            th.printStackTrace();
            func2.run(Boolean.FALSE, "Failed to release web resource #" + i10 + ": " + th);
        }
    }

    public static void requestBitmapRender(int i10) {
        WebResource webResource = (WebResource) Resource.getInstance(i10);
        if (webResource != null) {
            webResource.requestBitmapRender();
        }
    }

    public static void setGadsmeBridgeJs(String str) {
        WebResource.setGadsmeBridgeJavascript(str);
    }

    public static void setGadsmeBridgeJsAddon(String str) {
        WebResource.setGadsmeBridgeJavascriptAddon(str);
    }

    public static void setVisibility(int i10, double d10, double d11, double d12) {
        WebResource webResource = (WebResource) Resource.getInstance(i10);
        if (webResource != null) {
            webResource.mraidSetExposure((1.0f - ((float) d12)) * 100.0f);
        }
    }

    public static void testWebviewAvailability(Support.Func1<Boolean, Void> func1) {
        try {
            new WebView((Activity) Support.getContext()).destroy();
            func1.run(Boolean.TRUE);
        } catch (Exception unused) {
            func1.run(Boolean.TRUE);
        }
    }
}
