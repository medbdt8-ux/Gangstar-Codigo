package com.tiktok.appevents.edp;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.TextView;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.appevents.edp.proxy.TouchProxyHelper;
import com.tiktok.util.RegexUtil;
import java.lang.ref.WeakReference;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class TTHierarchyHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Handler f53790a;

    static class a implements t5.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f53791a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ WeakReference f53792b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ WeakReference f53793c;

        /* JADX INFO: renamed from: com.tiktok.appevents.edp.TTHierarchyHelper$a$a, reason: collision with other inner class name */
        class RunnableC0742a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f53794a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ MotionEvent f53795b;

            RunnableC0742a(String str, MotionEvent motionEvent) {
                this.f53794a = str;
                this.f53795b = motionEvent;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTEDPEventTrack.trackClick(this.f53794a, this.f53795b.getRawX(), this.f53795b.getRawY(), ((View) a.this.f53793c.get()).getMeasuredWidth(), ((View) a.this.f53793c.get()).getMeasuredHeight(), a.this.f53793c.get() instanceof TextView ? ((TextView) a.this.f53793c.get()).getText().toString() : "", ((Activity) a.this.f53792b.get()).getClass().getSimpleName(), TTHierarchyHelper.getViewHierarchy(new WeakReference(((Activity) a.this.f53792b.get()).getWindow().getDecorView()), EDPConfig.f53779g), TTHierarchyHelper.getViewHierarchyCount(new WeakReference(((Activity) a.this.f53792b.get()).getWindow().getDecorView())), System.currentTimeMillis() - a.this.f53791a);
                } catch (Throwable unused) {
                }
            }
        }

        a(WeakReference weakReference, WeakReference weakReference2) {
            this.f53792b = weakReference;
            this.f53793c = weakReference2;
        }

        @Override // t5.a
        public boolean onTouch(View view, MotionEvent motionEvent) {
            try {
                int action = motionEvent.getAction();
                if (action == 0) {
                    this.f53791a = System.currentTimeMillis();
                } else if (action == 1) {
                    WeakReference weakReference = this.f53792b;
                    if (weakReference == null || weakReference.get() == null || EDPConfig.f53782j.contains(((View) this.f53793c.get()).getClass().getCanonicalName()) || !TTEDPEventTrack.checkUpload() || TTEDPEventTrack.f53788d || System.currentTimeMillis() - TTEDPEventTrack.f53786b <= EDPConfig.f53780h * 1000.0d) {
                        return false;
                    }
                    TTEDPEventTrack.f53788d = true;
                    TikTokBusinessSdk.getAppEventLogger().addToQ(new RunnableC0742a(view.getClass().getCanonicalName(), motionEvent));
                }
            } catch (Throwable unused) {
            }
            return false;
        }
    }

    static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ WeakReference f53797a;

        b(WeakReference weakReference) {
            this.f53797a = weakReference;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                String originalUrl = ((WebView) this.f53797a.get()).getOriginalUrl();
                if (TextUtils.isEmpty(originalUrl)) {
                    return;
                }
                TTEDPEventTrack.trackWebviewRequest(originalUrl);
            } catch (Throwable unused) {
            }
        }
    }

    static class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ WeakReference f53798a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ WeakReference f53799b;

        c(WeakReference weakReference, WeakReference weakReference2) {
            this.f53798a = weakReference;
            this.f53799b = weakReference2;
        }

        @Override // java.lang.Runnable
        public void run() {
            TTHierarchyHelper.proxyOnTouch(this.f53798a, this.f53799b);
        }
    }

    static class d implements ViewGroup.OnHierarchyChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ WeakReference f53800a;

        d(WeakReference weakReference) {
            this.f53800a = weakReference;
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            TTHierarchyHelper.getViewHierarchyCountAndRegisterOnTouch(new WeakReference(view2), this.f53800a);
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
        }
    }

    public static Handler getHandler() {
        if (f53790a == null) {
            f53790a = new Handler(Looper.getMainLooper());
        }
        return f53790a;
    }

    public static JSONObject getViewHierarchy(WeakReference<View> weakReference, int i10) {
        JSONObject jSONObject = new JSONObject();
        if (i10 <= 0) {
            return jSONObject;
        }
        try {
            jSONObject.put("class_name", weakReference.get().getClass().getCanonicalName());
            if (weakReference.get() instanceof TextView) {
                String string = ((TextView) weakReference.get()).getText() != null ? ((TextView) weakReference.get()).getText().toString() : "";
                if (!TextUtils.isEmpty(string)) {
                    string = RegexUtil.replaceAllToHash(EDPConfig.f53783k, string);
                }
                jSONObject.put("text", string);
                jSONObject.put(ViewHierarchyConstants.TEXT_SIZE, ((TextView) weakReference.get()).getTextSize());
            }
            int[] iArr = new int[2];
            weakReference.get().getLocationOnScreen(iArr);
            jSONObject.put("left", iArr[0]);
            jSONObject.put(ViewHierarchyConstants.DIMENSION_TOP_KEY, iArr[1]);
            jSONObject.put("width", weakReference.get().getMeasuredWidth());
            jSONObject.put("height", weakReference.get().getMeasuredHeight());
            jSONObject.put("scroll_x", weakReference.get().getScrollX());
            jSONObject.put("scroll_y", weakReference.get().getScrollY());
            if (weakReference.get() instanceof ViewGroup) {
                JSONArray jSONArray = new JSONArray();
                for (int i11 = 0; i11 < ((ViewGroup) weakReference.get()).getChildCount(); i11++) {
                    jSONArray.put(getViewHierarchy(new WeakReference(((ViewGroup) weakReference.get()).getChildAt(i11)), i10 - 1));
                }
                try {
                    jSONObject.put("child_views", jSONArray);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public static int getViewHierarchyCount(WeakReference<View> weakReference) {
        try {
            if (!(weakReference.get() instanceof ViewGroup)) {
                return 1;
            }
            int iMax = 1;
            for (int i10 = 0; i10 < ((ViewGroup) weakReference.get()).getChildCount(); i10++) {
                iMax = Math.max(getViewHierarchyCount(new WeakReference(((ViewGroup) weakReference.get()).getChildAt(i10))) + 1, iMax);
            }
            return iMax;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static int getViewHierarchyCountAndRegisterOnTouch(WeakReference<View> weakReference, WeakReference<Activity> weakReference2) {
        try {
            if ((weakReference.get() instanceof WebView) && EDPConfig.f53777e) {
                getHandler().post(new b(weakReference));
            }
            getHandler().post(new c(weakReference, weakReference2));
            if (!(weakReference.get() instanceof ViewGroup)) {
                return 1;
            }
            int iMax = 1;
            for (int i10 = 0; i10 < ((ViewGroup) weakReference.get()).getChildCount(); i10++) {
                iMax = Math.max(getViewHierarchyCountAndRegisterOnTouch(new WeakReference(((ViewGroup) weakReference.get()).getChildAt(i10)), weakReference2) + 1, iMax);
            }
            ((ViewGroup) weakReference.get()).setOnHierarchyChangeListener(new d(weakReference2));
            return iMax;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static void proxyOnTouch(WeakReference<View> weakReference, WeakReference<Activity> weakReference2) {
        if (EDPConfig.f53776d) {
            TouchProxyHelper.proxy(weakReference, new a(weakReference2, weakReference));
        }
    }
}
