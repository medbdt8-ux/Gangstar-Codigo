package com.ironsource.adqualitysdk.sdk.i;

import java.util.Collection;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes7.dex */
public final class de extends cy {
    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public static String m6464(List<Object> list) {
        return ka.m7422((String) cy.m6435(list, 0, String.class));
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static List<String> m6465(List<Object> list) {
        return hs.m6907().m6910().m6974(cy.m6435(list, 0, Object.class), (List<String>) cy.m6435(list, 1, List.class), ((Integer) cy.m6435(list, 2, Integer.class)).intValue());
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static String m6466(List<Object> list) {
        String str = (String) cy.m6435(list, 0, String.class);
        boolean zBooleanValue = list.size() > 2 ? ((Boolean) cy.m6435(list, 2, Boolean.class)).booleanValue() : true;
        return list.get(1) instanceof String ? ka.m7414(str, (String) cy.m6435(list, 1, String.class), zBooleanValue) : ka.m7421(str, new JSONArray((Collection) cy.m6435(list, 1, List.class)), zBooleanValue);
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static int m6467(List<Object> list) {
        return ka.m7418((String) cy.m6435(list, 0, String.class), (String) cy.m6435(list, 1, String.class));
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static List<String> m6468(List<Object> list) {
        String str = (String) cy.m6435(list, 0, String.class);
        return list.get(1) instanceof String ? ka.m7424(str, (String) cy.m6435(list, 1, String.class)) : ka.m7415(str, new JSONArray((Collection) cy.m6435(list, 1, List.class)));
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static boolean m6469(List<Object> list) {
        return ka.m7425((String) cy.m6435(list, 0, String.class));
    }
}
