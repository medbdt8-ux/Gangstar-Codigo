package com.fyber.inneractive.sdk.config;

import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f15352a = new HashMap();

    public final boolean a() {
        try {
            if (this.f15352a.containsKey("dsos")) {
                return Boolean.parseBoolean((String) this.f15352a.get("dsos"));
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}
