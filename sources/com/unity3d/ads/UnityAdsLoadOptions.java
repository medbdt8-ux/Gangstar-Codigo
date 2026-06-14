package com.unity3d.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes8.dex */
public class UnityAdsLoadOptions extends UnityAdsBaseOptions {
    private String AD_MARKUP = "adMarkup";

    public void setAdMarkup(String str) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        set(this.AD_MARKUP, str);
    }
}
