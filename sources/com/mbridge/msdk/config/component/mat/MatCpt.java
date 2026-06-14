package com.mbridge.msdk.config.component.mat;

import com.mbridge.msdk.config.component.base.a;
import com.mbridge.msdk.config.component.common.express.d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class MatCpt extends a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    ArrayList<Map<String, Object>> f40982h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    d f40983i;

    @Override // com.mbridge.msdk.config.component.base.a
    protected void b(Map<String, Object> map) {
        super.b(map);
        this.f40509f = "920001";
        Object obj = map.get("expression");
        if (obj instanceof List) {
            this.f40982h = (ArrayList) obj;
        }
        this.f40983i = new d();
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public void d() {
        super.d();
        ArrayList<Map<String, Object>> arrayList = this.f40982h;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Object objA = null;
        for (Map<String, Object> map : this.f40982h) {
            String strValueOf = String.valueOf(map.get("condition"));
            String strValueOf2 = String.valueOf(map.get("expression"));
            String strValueOf3 = String.valueOf(map.get("can_continue"));
            Object objA2 = this.f40983i.a(strValueOf, this.f40507d);
            boolean zEquals = false;
            if (objA2 instanceof Integer) {
                if (((Integer) objA2).intValue() == 1) {
                    zEquals = true;
                }
            } else if (objA2 instanceof String) {
                zEquals = String.valueOf(objA2).equals("1");
            }
            if (zEquals) {
                objA = this.f40983i.a(strValueOf2, this.f40507d);
                if (strValueOf3.equals("N")) {
                    break;
                }
            }
        }
        HashMap map2 = new HashMap();
        map2.put("data", objA);
        a(a("920002", map2));
    }
}
