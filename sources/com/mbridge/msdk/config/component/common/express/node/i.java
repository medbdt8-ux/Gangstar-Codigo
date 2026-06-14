package com.mbridge.msdk.config.component.common.express.node;

/* JADX INFO: loaded from: classes7.dex */
public class i extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f40578a;

    public i(String str) {
        this.f40578a = str;
    }

    @Override // com.mbridge.msdk.config.component.common.express.node.d
    public Object a(com.mbridge.msdk.config.component.common.express.d dVar, com.mbridge.msdk.config.component.common.express.e eVar, com.mbridge.msdk.config.dynamic.binddata.wrapper.a aVar) {
        Object objSubstring;
        if (this.f40578a.startsWith("$")) {
            objSubstring = com.mbridge.msdk.config.component.common.express.c.a(this.f40578a, aVar);
        } else if (this.f40578a.startsWith("\\") && this.f40578a.endsWith("\\\"")) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f40578a.substring(1, r2.length() - 2));
            sb2.append("\"");
            objSubstring = sb2.toString();
        } else if (this.f40578a.startsWith("\"") && this.f40578a.endsWith("\"")) {
            String str = this.f40578a;
            objSubstring = str.substring(1, str.length() - 1);
        } else {
            objSubstring = this.f40578a;
        }
        if (eVar != com.mbridge.msdk.config.component.common.express.e.ASSIGNMENT) {
            return objSubstring;
        }
        com.mbridge.msdk.config.component.common.express.entities.a aVar2 = new com.mbridge.msdk.config.component.common.express.entities.a();
        aVar2.a(aVar);
        aVar2.a(this.f40578a.substring(1));
        return aVar2;
    }
}
