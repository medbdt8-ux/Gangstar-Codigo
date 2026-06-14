package com.tapjoy;

import android.app.Activity;
import android.util.DisplayMetrics;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.core.view.GravityCompat;
import com.tapjoy.TapjoyPluginAPI;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes8.dex */
public class TapjoyPluginAPI {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static TJOfferwallDiscoverView f53191a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static PopupWindow f53192b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static float f53193c = -1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static float f53194d = -1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f53195e = "native";

    public static PopupWindow CreatePopupWindow(Activity activity, ViewGroup viewGroup, int i10, int i11) {
        PopupWindow popupWindow = new PopupWindow(viewGroup, i10, i11);
        popupWindow.getContentView().setSystemUiVisibility(activity.getWindow().getAttributes().flags);
        try {
            Method declaredMethod = PopupWindow.class.getDeclaredMethod("setWindowLayoutType", Integer.TYPE);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(popupWindow, 1002);
            return popupWindow;
        } catch (IllegalAccessException e10) {
            TapjoyLog.d("Unable to set popUpWindow window layout type: " + e10.getLocalizedMessage());
            return popupWindow;
        } catch (NoSuchMethodException e11) {
            TapjoyLog.d("Unable to set popUpWindow window layout type: " + e11.getLocalizedMessage());
            return popupWindow;
        } catch (InvocationTargetException e12) {
            TapjoyLog.d("Unable to set popUpWindow window layout type: " + e12.getLocalizedMessage());
            return popupWindow;
        }
    }

    public static void DestroyOWDiscover() {
        TapjoyUtil.runOnMainThread(new Runnable() { // from class: q5.q0
            @Override // java.lang.Runnable
            public final void run() {
                TapjoyPluginAPI.a();
            }
        });
    }

    public static void RequestOWDiscover(Activity activity, String str, float f10, TJOfferwallDiscoverListener tJOfferwallDiscoverListener) {
        RequestOWDiscover(activity, str, -1.0f, -1.0f, -1.0f, f10, tJOfferwallDiscoverListener);
    }

    public static void ShowOWDiscover(final Activity activity) {
        final DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        TapjoyUtil.runOnMainThread(new Runnable() { // from class: q5.r0
            @Override // java.lang.Runnable
            public final void run() {
                TapjoyPluginAPI.a(activity, displayMetrics);
            }
        });
    }

    public static /* synthetic */ void a(Activity activity, TJOfferwallDiscoverListener tJOfferwallDiscoverListener, String str, float f10, float f11, float f12, float f13) {
        DestroyOWDiscover();
        TJOfferwallDiscoverView tJOfferwallDiscoverView = new TJOfferwallDiscoverView(activity);
        f53191a = tJOfferwallDiscoverView;
        tJOfferwallDiscoverView.setListener(tJOfferwallDiscoverListener);
        f53191a.requestContent(activity, str);
        float density = TJDeviceUtils.INSTANCE.getDensity(activity);
        activity.getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
        TJOfferwallDiscoverView tJOfferwallDiscoverView2 = f53191a;
        if (f10 != -1.0f) {
            f10 *= density;
        }
        PopupWindow popupWindowCreatePopupWindow = CreatePopupWindow(activity, tJOfferwallDiscoverView2, (int) f10, (int) (f11 * density));
        f53192b = popupWindowCreatePopupWindow;
        popupWindowCreatePopupWindow.setInputMethodMode(1);
        if (f12 != -1.0f) {
            f12 *= density;
        }
        f53194d = f12;
        if (f13 != -1.0f) {
            f13 *= density;
        }
        f53193c = f13;
    }

    public static String getPlugin() {
        return f53195e;
    }

    public static void setPlugin(String str) {
        f53195e = str;
    }

    public static void RequestOWDiscover(final Activity activity, final String str, final float f10, final float f11, final float f12, final float f13, final TJOfferwallDiscoverListener tJOfferwallDiscoverListener) {
        TapjoyUtil.runOnMainThread(new Runnable() { // from class: q5.p0
            @Override // java.lang.Runnable
            public final void run() {
                TapjoyPluginAPI.a(activity, tJOfferwallDiscoverListener, str, f12, f13, f10, f11);
            }
        });
    }

    public static /* synthetic */ void a(Activity activity, DisplayMetrics displayMetrics) {
        PopupWindow popupWindow = f53192b;
        if (popupWindow == null || popupWindow.isShowing() || activity.isFinishing()) {
            return;
        }
        float f10 = f53194d;
        if (f10 == -1.0f) {
            f10 = 0.0f;
        }
        float height = f53193c;
        if (height == -1.0f) {
            height = displayMetrics.heightPixels - f53192b.getHeight();
        }
        if (activity.isDestroyed()) {
            return;
        }
        f53192b.showAtLocation(activity.getWindow().getDecorView().getRootView(), f53193c != -1.0f ? 8388659 : GravityCompat.END, (int) f10, (int) height);
        f53193c = -1.0f;
        f53194d = -1.0f;
    }

    public static /* synthetic */ void a() {
        if (f53192b == null || !f53192b.isAttachedInDecor()) {
            return;
        }
        f53192b.dismiss();
        f53192b = null;
        TJOfferwallDiscoverView tJOfferwallDiscoverView = f53191a;
        if (tJOfferwallDiscoverView != null) {
            tJOfferwallDiscoverView.clearContent();
            f53191a = null;
        }
    }
}
