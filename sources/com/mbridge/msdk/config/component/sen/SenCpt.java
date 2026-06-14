package com.mbridge.msdk.config.component.sen;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class SenCpt extends com.mbridge.msdk.config.component.base.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static b f41090k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static Map<String, a> f41091l;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f41092h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f41093i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f41094j;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(com.mbridge.msdk.config.component.base.b bVar) {
        a(a(bVar.c(), bVar.b()));
    }

    private void h() {
        if (f41090k == null) {
            f41090k = new b();
        }
        if (f41091l == null) {
            f41091l = new HashMap();
        }
        a aVar = new a() { // from class: com.mbridge.msdk.config.component.sen.c
            @Override // com.mbridge.msdk.config.component.sen.a
            public final void a(com.mbridge.msdk.config.component.base.b bVar) {
                this.f41099a.c(bVar);
            }
        };
        f41091l.put(this.f41093i, aVar);
        f41090k.a(aVar);
        f41090k.a(g(), this.f41093i, this.f41094j);
    }

    @Override // com.mbridge.msdk.config.component.base.a
    protected void b(Map<String, Object> map) {
        this.f40509f = "917001";
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String key = entry.getKey();
            if (!TextUtils.isEmpty(key)) {
                key.hashCode();
                switch (key) {
                    case "action":
                        this.f41092h = String.valueOf(entry.getValue());
                        break;
                    case "frequency":
                        double d10 = Double.parseDouble(String.valueOf(entry.getValue()));
                        if (d10 > 0.0d) {
                            this.f41094j = (int) (d10 * 1000.0d * 1000.0d);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "sensor_type":
                        this.f41093i = String.valueOf(entry.getValue());
                        break;
                }
            }
        }
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public void d() {
        Map<String, a> map;
        super.d();
        if (this.f41092h.equals("start")) {
            h();
        }
        if (!this.f41092h.equals("end") || f41090k == null || (map = f41091l) == null) {
            return;
        }
        f41090k.b(map.get(this.f41093i));
        f41091l.remove(this.f41093i);
        if (f41091l.isEmpty()) {
            f41090k.a();
            f41090k = null;
        }
    }

    private int g() {
        String str = this.f41093i;
        str.hashCode();
        switch (str) {
            case "magnetic":
                return 2;
            case "rotation":
                return 11;
            case "gyroscope":
                return 4;
            case "accelerometer":
                return 1;
            default:
                return -1;
        }
    }
}
