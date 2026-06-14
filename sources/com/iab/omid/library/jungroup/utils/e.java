package com.iab.omid.library.jungroup.utils;

import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes7.dex */
public abstract class e {
    public static void a(String str, Exception exc) {
        if (com.iab.omid.library.jungroup.b.f33353a.booleanValue()) {
            TextUtils.isEmpty(str);
        }
        Log.e("OMIDLIB", str, exc);
    }
}
