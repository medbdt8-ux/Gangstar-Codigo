package com.mbridge.msdk.config.component.status;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class StatusCpt extends com.mbridge.msdk.config.component.base.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static c f41100k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static e f41101l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static d f41102m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static a f41103n;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    String f41104h = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    Map<String, Object> f41105i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    Map<String, Object> f41106j = null;

    @Override // com.mbridge.msdk.config.component.base.a
    protected void b(Map<String, Object> map) {
        this.f40509f = "916001";
        if (map == null) {
            return;
        }
        this.f41106j = map;
    }

    @Override // com.mbridge.msdk.config.component.base.a
    protected void c(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        this.f41105i = map;
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public void d() {
        String strValueOf;
        List<String> list;
        super.d();
        Map<String, Object> map = this.f41105i;
        if (map == null || map.isEmpty()) {
            return;
        }
        if (f41103n == null) {
            f41103n = new a() { // from class: com.mbridge.msdk.config.component.status.f
                @Override // com.mbridge.msdk.config.component.status.a
                public final void a(com.mbridge.msdk.config.component.base.b bVar) {
                    this.f41131a.c(bVar);
                }
            };
        }
        if (d("916002")) {
            if (!c("916002")) {
                c cVar = f41100k;
                if (cVar != null) {
                    cVar.b(f41103n);
                    f41100k.d();
                }
                f41100k = null;
            } else if (f41100k == null) {
                c cVar2 = new c();
                f41100k = cVar2;
                cVar2.a(f41103n);
            }
        }
        if (d("916003") || d("916004")) {
            if (c("916003") || c("916004")) {
                b bVar = com.mbridge.msdk.foundation.controller.a.f42121s;
                if (bVar != null) {
                    bVar.a(f41103n);
                }
            } else {
                b bVar2 = com.mbridge.msdk.foundation.controller.a.f42121s;
                if (bVar2 != null) {
                    bVar2.b(f41103n);
                }
            }
        }
        if (d("916005")) {
            if (!c("916005")) {
                e eVar = f41101l;
                if (eVar != null) {
                    eVar.b(f41103n);
                    f41101l.d();
                }
                f41101l = null;
            } else if (f41101l == null) {
                e eVar2 = new e();
                f41101l = eVar2;
                eVar2.a(f41103n);
            }
        }
        if (d("916006")) {
            Map<String, Object> map2 = this.f41106j;
            if (map2 != null) {
                Object obj = map2.get(DownloadModel.FILE_NAME);
                if (obj == null) {
                    obj = "";
                }
                strValueOf = String.valueOf(obj);
                list = (this.f41106j.containsKey("key_list") && (this.f41106j.get("key_list") instanceof List)) ? (List) this.f41106j.get("key_list") : null;
            } else {
                strValueOf = null;
                list = null;
            }
            if (!c("916006")) {
                d dVar = f41102m;
                if (dVar != null) {
                    dVar.b(f41103n);
                }
                f41102m = null;
            } else if (f41102m == null) {
                d dVar2 = new d(strValueOf);
                f41102m = dVar2;
                dVar2.a(list);
                f41102m.a(f41103n);
            }
        }
        g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(com.mbridge.msdk.config.component.base.b bVar) {
        String strC = bVar.c();
        strC.hashCode();
        switch (strC) {
            case "916002":
                String strValueOf = String.valueOf(bVar.b().get("networkType"));
                if (!TextUtils.isEmpty(this.f41104h)) {
                    if (!this.f41104h.equals(strValueOf)) {
                        this.f41104h = strValueOf;
                        a(a(bVar.c(), bVar.b()));
                        break;
                    }
                } else {
                    this.f41104h = strValueOf;
                    break;
                }
                break;
            case "916003":
            case "916004":
            case "916005":
            case "916006":
                a(a(bVar.c(), bVar.b()));
                break;
        }
    }

    private void g() {
        boolean zC = c("916002");
        boolean zC2 = c("916005");
        boolean z10 = c("916004") || c("916003");
        boolean zC3 = c("916006");
        if (zC || zC2 || z10 || zC3) {
            return;
        }
        f41103n = null;
    }

    private boolean c(String str) {
        Object obj = this.f41105i.get(str);
        if (obj instanceof Map) {
            return String.valueOf(((Map) obj).get("report")).equals("1");
        }
        return false;
    }

    private boolean d(String str) {
        Object obj;
        Object obj2 = this.f41105i.get(str);
        if (!(obj2 instanceof Map) || (obj = ((Map) obj2).get("report")) == null) {
            return false;
        }
        String strValueOf = String.valueOf(obj);
        return strValueOf.equals("1") || strValueOf.equals("0");
    }
}
