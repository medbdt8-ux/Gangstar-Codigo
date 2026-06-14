package a4;

import com.helpshift.util.Utils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r4.c f3314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o4.a f3315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f3316c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f3317d = new HashMap();

    public f(r4.c cVar, o4.a aVar) {
        this.f3314a = cVar;
        this.f3315b = aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(java.util.Map r4) {
        /*
            r3 = this;
            java.util.Map r0 = r3.f3317d
            o4.a r1 = r3.f3315b
            java.lang.String r1 = r1.getSDKVersion()
            java.lang.String r2 = "v"
            r0.put(r2, r1)
            java.util.Map r0 = r3.f3317d
            o4.a r1 = r3.f3315b
            java.lang.String r1 = r1.getDeviceModel()
            java.lang.String r2 = "dm"
            r0.put(r2, r1)
            java.util.Map r0 = r3.f3317d
            o4.a r1 = r3.f3315b
            java.lang.String r1 = r1.getAppVersion()
            java.lang.String r2 = "av"
            r0.put(r2, r1)
            java.util.Map r0 = r3.f3317d
            o4.a r1 = r3.f3315b
            java.lang.String r1 = r1.getOSVersion()
            java.lang.String r2 = "os"
            r0.put(r2, r1)
            java.lang.String r0 = "sdkType"
            java.lang.Object r0 = r4.get(r0)
            boolean r1 = r0 instanceof java.lang.String
            java.lang.String r2 = "s"
            if (r1 == 0) goto L4e
            java.lang.String r0 = (java.lang.String) r0
            boolean r1 = com.helpshift.util.Utils.isNotEmpty(r0)
            if (r1 == 0) goto L4e
            java.util.Map r1 = r3.f3317d
            r1.put(r2, r0)
            goto L55
        L4e:
            java.util.Map r0 = r3.f3317d
            java.lang.String r1 = "androidx"
            r0.put(r2, r1)
        L55:
            java.lang.String r0 = "pluginVersion"
            java.lang.Object r0 = r4.get(r0)
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L6e
            java.lang.String r0 = (java.lang.String) r0
            boolean r1 = com.helpshift.util.Utils.isNotEmpty(r0)
            if (r1 == 0) goto L6e
            java.util.Map r1 = r3.f3317d
            java.lang.String r2 = "pv"
            r1.put(r2, r0)
        L6e:
            java.lang.String r0 = "runtimeVersion"
            java.lang.Object r4 = r4.get(r0)
            boolean r0 = r4 instanceof java.lang.String
            if (r0 == 0) goto L87
            java.lang.String r4 = (java.lang.String) r4
            boolean r0 = com.helpshift.util.Utils.isNotEmpty(r4)
            if (r0 == 0) goto L87
            java.util.Map r0 = r3.f3317d
            java.lang.String r1 = "rv"
            r0.put(r1, r4)
        L87:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a4.f.a(java.util.Map):void");
    }

    private void b(Map map) {
        map.put("ln", this.f3315b.getLanguage());
        String language = this.f3314a.getLanguage();
        if (Utils.isNotEmpty(language)) {
            map.put("dln", language);
        }
    }

    public Map<String, String> getAnalyticsDataMap() {
        b(this.f3316c);
        return this.f3316c;
    }

    public Map<String, String> getCommonAnalyticsMap() {
        b(this.f3317d);
        return this.f3317d;
    }

    public void setAnalyticsEventsData(Map<String, Object> map) {
        a(map);
        this.f3316c.putAll(this.f3317d);
        this.f3316c.put("rs", this.f3315b.getRom());
        String countryCode = this.f3315b.getCountryCode();
        if (Utils.isNotEmpty(countryCode)) {
            this.f3316c.put("cc", countryCode);
        }
    }
}
