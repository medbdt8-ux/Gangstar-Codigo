package com.tapjoy.internal;

import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: classes8.dex */
public final class k extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ssZ");
    }
}
