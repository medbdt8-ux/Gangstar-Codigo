package com.fyber.inneractive.sdk.metrics;

import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.r;
import java.util.HashMap;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f16062g = String.valueOf(24);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f16063h = String.valueOf(3);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f16064i = String.valueOf(24);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f16065j = String.valueOf(3);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f16066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final UnitDisplayType f16067c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.response.e f16068d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final InneractiveAdRequest f16069e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final JSONArray f16070f;

    public c(com.fyber.inneractive.sdk.response.e eVar, InneractiveAdRequest inneractiveAdRequest, String str, UnitDisplayType unitDisplayType, JSONArray jSONArray) {
        super("send_metric_report");
        this.f16068d = eVar;
        this.f16069e = inneractiveAdRequest;
        this.f16066b = str;
        this.f16067c = unitDisplayType;
        this.f16070f = jSONArray;
    }

    public final void a() {
        d dVar = d.f16071d;
        g gVarA = dVar.a(this.f16066b);
        HashMap mapJ = gVarA.j();
        if (!gVarA.a()) {
            IAlog.a("MetricCreativeReporter: Metric data not valid, data: %s", dVar.a(this.f16066b).toString());
            return;
        }
        dVar.f16072a.remove(this.f16066b);
        r.f18827a.execute(new b(this, gVarA, mapJ));
    }
}
