package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.view.View;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class df extends cy {
    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static boolean m6470(List<Object> list) {
        return kg.m7481((View) cy.m6435(list, 0, View.class));
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static WebView m6471(List<Object> list) {
        int iIntValue;
        Activity activity = (Activity) cy.m6435(list, 0, Activity.class);
        List arrayList = new ArrayList();
        String str = null;
        if (list.size() > 1) {
            iIntValue = ((Integer) cy.m6435(list, 1, Integer.class)).intValue();
            if (list.size() > 2) {
                str = (String) cy.m6435(list, 2, String.class);
                if (list.size() > 3) {
                    arrayList = (List) cy.m6435(list, 3, List.class);
                }
            }
        } else {
            iIntValue = -1;
        }
        return (WebView) kg.m7484(activity, WebView.class, iIntValue, arrayList, str);
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static <E extends View> E m6472(List<Object> list) {
        return (E) kg.m7480((View) cy.m6435(list, 0, View.class), (Class) cy.m6435(list, 1, Class.class), ((Boolean) cy.m6435(list, 2, Boolean.class)).booleanValue());
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static View m6473(List<Object> list) {
        return kg.m7483((Activity) cy.m6435(list, 0, Activity.class));
    }
}
