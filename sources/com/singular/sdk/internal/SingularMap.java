package com.singular.sdk.internal;

import java.util.HashMap;

/* JADX INFO: loaded from: classes8.dex */
public abstract class SingularMap extends HashMap<String, String> {
    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public String put(String str, String str2) {
        if (Utils.isEmptyOrNull(str2)) {
            return null;
        }
        return (String) super.put(str, str2);
    }
}
