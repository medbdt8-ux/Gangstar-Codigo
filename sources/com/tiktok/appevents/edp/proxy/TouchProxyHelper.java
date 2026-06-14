package com.tiktok.appevents.edp.proxy;

import android.view.View;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import t5.a;
import t5.b;

/* JADX INFO: loaded from: classes8.dex */
public class TouchProxyHelper {
    public static void proxy(WeakReference<View> weakReference, a aVar) {
        try {
            Method declaredMethod = View.class.getDeclaredMethod("getListenerInfo", null);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(weakReference.get(), null);
            Field declaredField = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnTouchListener");
            declaredField.setAccessible(true);
            View.OnTouchListener onTouchListener = (View.OnTouchListener) declaredField.get(objInvoke);
            b bVar = new b(aVar, onTouchListener);
            if (onTouchListener instanceof b) {
                return;
            }
            declaredField.set(objInvoke, bVar);
        } catch (Throwable unused) {
        }
    }
}
