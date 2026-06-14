package com.apm.insight.runtime;

import android.content.Context;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.apm.insight.l.c;
import com.unity3d.ads.BuildConfig;
import com.vungle.ads.internal.signals.SignalManager;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f6625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HashMap<String, Long> f6626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6628d;

    public f(Context context) {
        this.f6626b = null;
        this.f6627c = 50;
        this.f6628d = 100;
        this.f6625a = context;
        this.f6626b = b();
        this.f6627c = a.a(this.f6627c, "custom_event_settings", "npth_simple_setting", "crash_limit_issue");
        this.f6628d = a.a(this.f6628d, "custom_event_settings", "npth_simple_setting", "crash_limit_all");
    }

    private HashMap<String, Long> b() {
        JSONArray jSONArrayA;
        File fileH = com.apm.insight.l.j.h(this.f6625a);
        HashMap<String, Long> map = new HashMap<>();
        map.put("time", Long.valueOf(System.currentTimeMillis()));
        try {
            jSONArrayA = com.apm.insight.l.f.a(fileH.getAbsolutePath());
        } catch (IOException unused) {
        } catch (Throwable th) {
            com.apm.insight.c.a();
            j.a(th, "NPTH_CATCH");
        }
        if (com.apm.insight.a.a(jSONArrayA)) {
            return map;
        }
        Long lDecode = Long.decode(jSONArrayA.optString(0, null));
        if (System.currentTimeMillis() - lDecode.longValue() > SignalManager.TWENTY_FOUR_HOURS_MILLIS) {
            File fileG = com.apm.insight.l.j.g(this.f6625a);
            fileH.renameTo(new File(fileG, String.valueOf(System.currentTimeMillis())));
            String[] list = fileG.list();
            if (list != null && list.length > 5) {
                Arrays.sort(list);
                new File(fileG, list[0]).delete();
            }
            return map;
        }
        map.put("time", lDecode);
        for (int i10 = 1; i10 < jSONArrayA.length(); i10++) {
            String[] strArrSplit = jSONArrayA.optString(i10, "").split(" ");
            if (strArrSplit.length == 2) {
                map.put(strArrSplit[0], Long.decode(strArrSplit[1]));
            }
        }
        return map;
    }

    public final void a() throws Throwable {
        HashMap<String, Long> map = this.f6626b;
        Long lRemove = map.remove("time");
        if (lRemove == null) {
            com.apm.insight.c.a();
            j.a(new RuntimeException("err times, no time"), "NPTH_CATCH");
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(lRemove);
        sb2.append('\n');
        for (Map.Entry<String, Long> entry : map.entrySet()) {
            sb2.append(entry.getKey());
            sb2.append(' ');
            sb2.append(entry.getValue());
            sb2.append('\n');
        }
        try {
            com.apm.insight.l.f.a(com.apm.insight.l.j.h(this.f6625a), sb2.toString(), false);
        } catch (IOException unused) {
        }
    }

    public final boolean a(String str) {
        if (str == null) {
            str = BuildConfig.FLAVOR;
        }
        return c.AnonymousClass1.a(this.f6626b, str, 1L).longValue() < ((long) this.f6627c) && c.AnonymousClass1.a(this.f6626b, TtmlNode.COMBINE_ALL, 1L).longValue() < ((long) this.f6628d);
    }
}
