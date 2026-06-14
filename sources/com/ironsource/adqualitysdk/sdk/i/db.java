package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.i.cp;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes7.dex */
public final class db extends cy {
    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static cp.b m6445(List<Object> list) {
        return new cp.b((List) cy.m6435(list, 0, List.class), ((Integer) cy.m6435(list, 1, Integer.class)).intValue());
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static List<Object> m6447(List<Object> list) {
        Object objM6435;
        ho hoVar;
        Class<?> cls;
        int size = list.size();
        Class<?> cls2 = null;
        cls2 = null;
        Object objM64352 = null;
        if (size == 2) {
            if (list.get(0) instanceof Class) {
                cls2 = (Class) cy.m6435(list, 0, Class.class);
                objM6435 = null;
            } else {
                objM6435 = cy.m6435(list, 0, Object.class);
                if (objM6435 != null) {
                    cls2 = objM6435.getClass();
                }
            }
            hoVar = (ho) cy.m6435(list, 1, ho.class);
        } else if (size != 3) {
            hoVar = null;
            objM6435 = null;
        } else {
            if (list.get(0) instanceof Class) {
                cls = (Class) cy.m6435(list, 0, Class.class);
                if (list.get(1) instanceof ho) {
                    hoVar = (ho) cy.m6435(list, 1, ho.class);
                } else {
                    objM64352 = cy.m6435(list, 1, Object.class);
                    hoVar = (ho) cy.m6435(list, 2, ho.class);
                }
            } else {
                objM64352 = cy.m6435(list, 0, Object.class);
                cls = objM64352.getClass();
                hoVar = (ho) cy.m6435(list, 1, ho.class);
            }
            Object obj = objM64352;
            cls2 = cls;
            objM6435 = obj;
        }
        hs.m6907().m6910();
        return hx.m6957(cls2, objM6435, hoVar);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static Object m6448(List<Object> list) {
        Object objM6435;
        Class<?> cls;
        ho hoVar;
        Object objM64352;
        ho hoVar2;
        Object objM64353;
        int size = list.size();
        Object objM64354 = null;
        Class<?> cls2 = null;
        if (size != 2) {
            if (size == 3) {
                if (list.get(0) instanceof Class) {
                    cls = (Class) cy.m6435(list, 0, Class.class);
                    if (list.get(1) instanceof ho) {
                        hoVar2 = (ho) cy.m6435(list, 1, ho.class);
                        objM64353 = cy.m6435(list, 2, Object.class);
                    } else {
                        objM6435 = cy.m6435(list, 1, Object.class);
                        hoVar = (ho) cy.m6435(list, 2, ho.class);
                    }
                } else {
                    objM64354 = cy.m6435(list, 0, Object.class);
                    cls = objM64354.getClass();
                    hoVar2 = (ho) cy.m6435(list, 1, ho.class);
                    objM64353 = cy.m6435(list, 2, Object.class);
                }
                Class<?> cls3 = cls;
                objM64352 = objM64353;
                hoVar = hoVar2;
                objM6435 = objM64354;
                cls2 = cls3;
            } else if (size != 4) {
                hoVar = null;
                objM64352 = null;
                objM6435 = null;
            } else {
                cls2 = (Class) cy.m6435(list, 0, Class.class);
                Object objM64355 = cy.m6435(list, 1, Object.class);
                ho hoVar3 = (ho) cy.m6435(list, 2, ho.class);
                objM64352 = cy.m6435(list, 3, Object.class);
                hoVar = hoVar3;
                objM6435 = objM64355;
            }
            hs.m6907().m6910();
            return hx.m6964(cls2, objM6435, hoVar, objM64352);
        }
        if (list.get(0) instanceof Class) {
            cls = (Class) cy.m6435(list, 0, Class.class);
            objM6435 = null;
        } else {
            Object objM64356 = cy.m6435(list, 0, Object.class);
            if (objM64356 != null) {
                objM6435 = objM64356;
                cls = objM64356.getClass();
            } else {
                objM6435 = objM64356;
                cls = null;
            }
        }
        hoVar = (ho) cy.m6435(list, 1, ho.class);
        cls2 = cls;
        objM64352 = null;
        hs.m6907().m6910();
        return hx.m6964(cls2, objM6435, hoVar, objM64352);
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final List<Object> m6449(ds dsVar, cq cqVar, List<Object> list) {
        ArrayList arrayList = new ArrayList();
        for (hu huVar : m6451(dsVar, cqVar, list)) {
            if (huVar != null) {
                arrayList.add(huVar.mo6916());
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final List<hu> m6451(final ds dsVar, final cq cqVar, List<Object> list) {
        Object objM6435 = cy.m6435(list, 0, Object.class);
        final cp cpVar = (cp) cy.m6435(list, 1, cp.class);
        final List<Object> listM6433 = cy.m6433(list, 2);
        if (cpVar == null) {
            return null;
        }
        return hs.m6907().m6910().m6973(objM6435, cpVar.m6220(new hy() { // from class: com.ironsource.adqualitysdk.sdk.i.db.5
            @Override // com.ironsource.adqualitysdk.sdk.i.hy
            /* JADX INFO: renamed from: ﻐ */
            public final boolean mo6453(hu huVar) {
                return cpVar.m6221().m6180(huVar, dsVar, cqVar, listM6433);
            }
        }));
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final <T> hu<T> m6450(final ds dsVar, final cq cqVar, List<Object> list) {
        Object objM6435 = cy.m6435(list, 0, Object.class);
        final cp cpVar = (cp) cy.m6435(list, 1, cp.class);
        final List<Object> listM6433 = cy.m6433(list, 2);
        if (cpVar == null) {
            return null;
        }
        return hs.m6907().m6910().m6976(objM6435, cpVar.m6220(new hy() { // from class: com.ironsource.adqualitysdk.sdk.i.db.3
            @Override // com.ironsource.adqualitysdk.sdk.i.hy
            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            public final boolean mo6453(hu huVar) {
                return cpVar.m6221().m6180(huVar, dsVar, cqVar, listM6433);
            }
        }));
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static String m6446(List<Object> list) {
        if (list.get(0) instanceof Class) {
            return hs.m6907().m6910().m6977((Class) cy.m6435(list, 0, Class.class), (String) cy.m6435(list, 1, String.class));
        }
        Object objM6435 = cy.m6435(list, 0, Object.class);
        if (list.get(1) instanceof List) {
            return hs.m6907().m6910().m6979(objM6435, new JSONArray((Collection) cy.m6435(list, 1, List.class)));
        }
        if (list.get(1) instanceof JSONArray) {
            return hs.m6907().m6910().m6979(objM6435, (JSONArray) cy.m6435(list, 1, JSONArray.class));
        }
        return hs.m6907().m6910().m6978(objM6435, (String) cy.m6435(list, 1, String.class));
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final Object m6452(ds dsVar, cq cqVar, List<Object> list) {
        hu huVarM6450 = m6450(dsVar, cqVar, list);
        if (huVarM6450 != null) {
            return huVarM6450.mo6916();
        }
        return null;
    }
}
