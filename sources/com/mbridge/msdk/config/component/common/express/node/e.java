package com.mbridge.msdk.config.component.common.express.node;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class e extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    d f40570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f40571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    List<d> f40572c;

    public e(d dVar, String str, List<d> list) {
        this.f40570a = dVar;
        this.f40571b = str;
        this.f40572c = list;
    }

    @Override // com.mbridge.msdk.config.component.common.express.node.d
    public Object a(com.mbridge.msdk.config.component.common.express.d dVar, com.mbridge.msdk.config.component.common.express.e eVar, com.mbridge.msdk.config.dynamic.binddata.wrapper.a aVar) {
        if (this.f40572c == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (Arrays.asList("map", "filter", "sorted").contains(this.f40571b)) {
            arrayList.add(new com.mbridge.msdk.config.component.common.express.operator.parts.b(dVar, eVar, this.f40572c.get(0), aVar));
            for (int i10 = 1; i10 < this.f40572c.size(); i10++) {
                arrayList.add(this.f40572c.get(i10).a(dVar, eVar, aVar));
            }
        } else {
            Iterator<d> it = this.f40572c.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().a(dVar, eVar, aVar));
            }
        }
        return dVar.a(this.f40570a.a(dVar, eVar, aVar), arrayList, this.f40571b, aVar);
    }
}
