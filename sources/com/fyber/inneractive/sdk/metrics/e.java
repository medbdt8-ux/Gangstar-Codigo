package com.fyber.inneractive.sdk.metrics;

import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class e implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Long f16075a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Long f16076b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Long f16077c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Long f16078d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Long f16079e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Long f16080f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Long f16081g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Long f16082h = null;

    @Override // com.fyber.inneractive.sdk.metrics.g
    public final boolean a() {
        return true;
    }

    @Override // com.fyber.inneractive.sdk.metrics.g
    public final Long b() {
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        this.f16081g = lValueOf;
        return lValueOf;
    }

    @Override // com.fyber.inneractive.sdk.metrics.g
    public final Long c() {
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        this.f16075a = lValueOf;
        return lValueOf;
    }

    @Override // com.fyber.inneractive.sdk.metrics.g
    public final Long d() {
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        this.f16078d = lValueOf;
        return lValueOf;
    }

    @Override // com.fyber.inneractive.sdk.metrics.g
    public final Long e() {
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        this.f16080f = lValueOf;
        return lValueOf;
    }

    @Override // com.fyber.inneractive.sdk.metrics.g
    public final Long f() {
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        this.f16076b = lValueOf;
        return lValueOf;
    }

    @Override // com.fyber.inneractive.sdk.metrics.g
    public final Long g() {
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        this.f16077c = lValueOf;
        return lValueOf;
    }

    @Override // com.fyber.inneractive.sdk.metrics.g
    public final Long h() {
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        this.f16082h = lValueOf;
        return lValueOf;
    }

    @Override // com.fyber.inneractive.sdk.metrics.g
    public final Long i() {
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        this.f16079e = lValueOf;
        return lValueOf;
    }

    @Override // com.fyber.inneractive.sdk.metrics.g
    public final HashMap j() {
        HashMap map = new HashMap();
        Long l10 = this.f16076b;
        if (l10 != null && this.f16075a != null) {
            map.put("sdk_init_network_req", Long.valueOf(l10.longValue() - this.f16075a.longValue()));
        }
        Long l11 = this.f16082h;
        if (l11 != null && this.f16076b != null) {
            map.put("sdk_got_response_from_markup_url", Long.valueOf(l11.longValue() - this.f16076b.longValue()));
        }
        Long l12 = this.f16078d;
        if (l12 != null && this.f16082h != null) {
            map.put("sdk_parsed_res", Long.valueOf(l12.longValue() - this.f16082h.longValue()));
        }
        Long l13 = this.f16077c;
        if (l13 != null && this.f16076b != null) {
            map.put("sdk_got_server_res", Long.valueOf(l13.longValue() - this.f16076b.longValue()));
        }
        Long l14 = this.f16078d;
        if (l14 != null && this.f16077c != null) {
            map.put("sdk_parsed_res", Long.valueOf(l14.longValue() - this.f16077c.longValue()));
        }
        Long l15 = this.f16079e;
        if (l15 != null && this.f16078d != null) {
            map.put("ad_loaded_result", Long.valueOf(l15.longValue() - this.f16078d.longValue()));
        }
        Long l16 = this.f16080f;
        if (l16 != null && this.f16079e != null) {
            map.put("publisher_notified", Long.valueOf(l16.longValue() - this.f16079e.longValue()));
        }
        Long l17 = this.f16081g;
        if (l17 != null && this.f16075a != null) {
            map.put("roundtrip", Long.valueOf(l17.longValue() - this.f16075a.longValue()));
        }
        return map;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MetricsCollectorData{");
        if (this.f16075a != null && this.f16076b != null) {
            sb2.append(" sdk_init_network_req=");
            sb2.append(this.f16076b.longValue() - this.f16075a.longValue());
        }
        if (this.f16082h != null && this.f16076b != null) {
            sb2.append(", sdk_got_response_from_markup_url=");
            sb2.append(this.f16082h.longValue() - this.f16076b.longValue());
        }
        if (this.f16077c != null && this.f16076b != null) {
            sb2.append(", sdk_got_server_res=");
            sb2.append(this.f16077c.longValue() - this.f16076b.longValue());
        }
        if (this.f16078d != null && this.f16077c != null) {
            sb2.append(", sdk_parsed_res=");
            sb2.append(this.f16078d.longValue() - this.f16077c.longValue());
        }
        if (this.f16079e != null && this.f16078d != null) {
            sb2.append(", ad_loaded_result=");
            sb2.append(this.f16079e.longValue() - this.f16078d.longValue());
        }
        if (this.f16080f != null && this.f16079e != null) {
            sb2.append(", publisher_notified=");
            sb2.append(this.f16080f.longValue() - this.f16079e.longValue());
        }
        if (this.f16081g != null && this.f16075a != null) {
            sb2.append(", roundtrip=");
            sb2.append(this.f16081g.longValue() - this.f16075a.longValue());
        }
        sb2.append(" }");
        return sb2.toString();
    }
}
