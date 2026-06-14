package com.mbridge.msdk.config.component.common.express.node;

import com.ironsource.C3411b4;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class b extends d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set<String> f40563d = l.a(new Object[]{C3411b4.j.f36696b, "+=", "-=", "*=", "/=", "%="});

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f40564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    d f40565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    d f40566c;

    public b(String str, d dVar, d dVar2) {
        this.f40564a = str;
        this.f40565b = dVar;
        this.f40566c = dVar2;
    }

    @Override // com.mbridge.msdk.config.component.common.express.node.d
    public Object a(com.mbridge.msdk.config.component.common.express.d dVar, com.mbridge.msdk.config.component.common.express.e eVar, com.mbridge.msdk.config.dynamic.binddata.wrapper.a aVar) {
        Object objA = this.f40565b.a(dVar, com.mbridge.msdk.config.component.common.express.e.ASSIGNMENT, aVar);
        Object objA2 = this.f40566c.a(dVar, eVar, aVar);
        ArrayList arrayList = new ArrayList();
        arrayList.add(objA2);
        return dVar.a(objA, arrayList, this.f40564a, aVar);
    }
}
