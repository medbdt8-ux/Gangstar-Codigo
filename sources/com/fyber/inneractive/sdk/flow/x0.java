package com.fyber.inneractive.sdk.flow;

import android.content.Context;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes5.dex */
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f15974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t0 f15975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InneractiveAdRequest f15976c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.response.g f15977d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.model.vast.b f15978e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final JSONArray f15979f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.config.global.features.u f15980g;

    public x0(Context context, t0 t0Var) {
        com.fyber.inneractive.sdk.config.global.features.u uVar;
        JSONArray jSONArrayB;
        com.fyber.inneractive.sdk.config.global.r rVar = t0Var.f15970c;
        InneractiveAdRequest inneractiveAdRequest = t0Var.f15968a;
        com.fyber.inneractive.sdk.response.g gVar = (com.fyber.inneractive.sdk.response.g) t0Var.f15969b;
        com.fyber.inneractive.sdk.model.vast.b bVar = gVar.O;
        if (rVar != null) {
            uVar = (com.fyber.inneractive.sdk.config.global.features.u) rVar.a(com.fyber.inneractive.sdk.config.global.features.u.class);
            jSONArrayB = rVar.b();
        } else {
            uVar = null;
            jSONArrayB = null;
        }
        this.f15974a = context;
        this.f15975b = t0Var;
        this.f15976c = inneractiveAdRequest;
        this.f15977d = gVar;
        this.f15978e = bVar;
        this.f15980g = uVar;
        this.f15979f = jSONArrayB;
    }
}
