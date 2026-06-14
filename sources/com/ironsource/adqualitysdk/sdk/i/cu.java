package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.i.ho;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class cu extends cy {
    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static Field m6375(List<Object> list) {
        return hs.m6907().m6909().m6886((Class) cy.m6435(list, 0, Class.class), (ho) cy.m6435(list, 1, ho.class));
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static Field m6376(List<Object> list) {
        if (!(list.get(0) instanceof Class)) {
            Object objM6435 = cy.m6435(list, 0, Object.class);
            return hs.m6907().m6909().m6887(objM6435.getClass(), (Class) cy.m6435(list, 1, Class.class));
        }
        Class cls = (Class) cy.m6435(list, 0, Class.class);
        if (list.get(1) instanceof Class) {
            return hs.m6907().m6909().m6887(cls, (Class) cy.m6435(list, 1, Class.class));
        }
        return hs.m6907().m6909().m6886(cls, (ho) cy.m6435(list, 1, ho.class));
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static Field m6377(List<Object> list) {
        return hs.m6907().m6909().m6888((Class) cy.m6435(list, 0, Class.class), (String) cy.m6435(list, 1, String.class));
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static List<Field> m6378(List<Object> list) {
        if (!(list.get(0) instanceof Class)) {
            Object objM6435 = cy.m6435(list, 0, Object.class);
            boolean zBooleanValue = list.size() > 1 ? ((Boolean) cy.m6435(list, 1, Boolean.class)).booleanValue() : false;
            hs.m6907().m6909();
            Field[] fieldArrM6884 = hq.m6884(objM6435.getClass(), zBooleanValue, -1, null);
            if (fieldArrM6884 != null) {
                return Arrays.asList(fieldArrM6884);
            }
        } else if (list.size() > 1) {
            return hs.m6907().m6909().m6889((Class) cy.m6435(list, 0, Class.class), (ho) cy.m6435(list, 1, ho.class));
        }
        return new ArrayList();
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static ho.a m6374() {
        hs.m6907().m6909();
        return hq.m6881();
    }
}
