package com.ironsource;

import com.ironsource.sdk.utils.SDKUtils;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ironsource.s8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3704s8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashMap<String, Object> f38937a = new HashMap<>();

    public HashMap<String, Object> a() {
        return this.f38937a;
    }

    public C3704s8 a(String str, Object obj) {
        if (obj != null) {
            this.f38937a.put(str, SDKUtils.encodeString(obj.toString()));
        }
        return this;
    }
}
