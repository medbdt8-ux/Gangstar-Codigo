package com.mbridge.msdk.config.component.log.model;

import com.tapjoy.TJAdUnitConstants;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f40971a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f40972b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f40973c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f40974d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f40975e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f40976f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f40977g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Map<String, Object> f40978h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Map<String, Object> f40979i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Map<String, Object> f40980j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f40981k;

    public void a(Map<String, Object> map) {
        if (map != null) {
            if (map.containsKey(TJAdUnitConstants.String.SIZE)) {
                this.f40971a = ((Integer) map.get(TJAdUnitConstants.String.SIZE)).intValue();
            }
            if (map.containsKey("timeout")) {
                this.f40972b = ((Integer) map.get("timeout")).intValue();
            }
            if (map.containsKey("report_on_network_changed")) {
                this.f40973c = ((Integer) map.get("report_on_network_changed")).intValue();
            }
            if (map.containsKey("report_on_succeed")) {
                this.f40974d = ((Integer) map.get("report_on_succeed")).intValue();
            }
            if (map.containsKey("retry")) {
                this.f40975e = ((Integer) map.get("retry")).intValue();
            }
            if (map.containsKey("max_count")) {
                this.f40976f = ((Integer) map.get("max_count")).intValue();
            }
            if (map.containsKey("ttl")) {
                this.f40977g = ((Integer) map.get("ttl")).intValue();
            }
            if (map.containsKey("http_config")) {
                this.f40978h = (Map) map.get("http_config");
            }
            if (map.containsKey("tcp_config")) {
                this.f40979i = (Map) map.get("tcp_config");
            }
            if (map.containsKey("shared_info")) {
                this.f40980j = (Map) map.get("shared_info");
            }
            this.f40981k = map.containsKey("trigger_report") ? ((Integer) map.get("trigger_report")).intValue() : 0;
        }
    }

    public int b() {
        return this.f40972b;
    }

    public String c() {
        Map<String, Object> map = this.f40978h;
        return (map == null || !map.containsKey("url")) ? "" : (String) this.f40978h.get("url");
    }

    public int d() {
        return this.f40976f;
    }

    public int e() {
        return this.f40981k;
    }

    public int f() {
        Map<String, Object> map = this.f40978h;
        return (map == null || map.isEmpty()) ? 1 : 0;
    }

    public int g() {
        return this.f40975e;
    }

    public Map<String, Object> h() {
        return this.f40980j;
    }

    public String i() {
        Map<String, Object> map = this.f40979i;
        return (map == null || !map.containsKey("host")) ? "" : (String) this.f40979i.get("host");
    }

    public int j() {
        Map<String, Object> map = this.f40979i;
        if (map == null || !map.containsKey("port")) {
            return 0;
        }
        return ((Integer) this.f40979i.get("port")).intValue();
    }

    public int k() {
        return this.f40977g;
    }

    public int a() {
        return this.f40971a;
    }
}
