package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.i.hv;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class cx extends cy {
    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static List<Method> m6429(List<Object> list) {
        hv hvVar = (hv) cy.m6435(list, 1, hv.class);
        return list.get(0) instanceof Class ? hr.m6895((Class) cy.m6435(list, 0, Class.class), hvVar) : hr.m6895(cy.m6435(list, 0, Object.class).getClass(), hvVar);
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static hv.a m6430() {
        return new hv.a();
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static Method m6431(List<Object> list) {
        hv hvVar = (hv) cy.m6435(list, 1, hv.class);
        return list.get(0) instanceof Class ? hr.m6893((Class) cy.m6435(list, 0, Class.class), hvVar) : hr.m6893(cy.m6435(list, 0, Object.class).getClass(), hvVar);
    }
}
