package com.mbridge.msdk.config.component.trans;

import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.config.component.base.a;
import com.mbridge.msdk.config.component.common.express.d;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class TransCpt extends a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.mbridge.msdk.config.component.trans.model.a f41157h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Map<String, Object> f41158i;

    @Override // com.mbridge.msdk.config.component.base.a
    protected void b(Map<String, Object> map) {
        this.f40509f = "911001";
        if (this.f40504a.containsKey(NotificationCompat.CATEGORY_EVENT) && (this.f40504a.get(NotificationCompat.CATEGORY_EVENT) instanceof Map)) {
            this.f41158i = (Map) this.f40504a.get(NotificationCompat.CATEGORY_EVENT);
        }
        this.f41157h = new com.mbridge.msdk.config.component.trans.model.a(map);
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public void d() {
        super.d();
        Object objA = new d().a(this.f41157h.a(), this.f40507d);
        HashMap map = new HashMap();
        if (objA != null) {
            map.put("result", objA);
            q0.b("TransformComponent", "当前算子结果 " + map.toString());
        }
        a(a("911002", map));
    }
}
