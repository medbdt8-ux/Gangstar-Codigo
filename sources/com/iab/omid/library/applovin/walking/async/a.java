package com.iab.omid.library.applovin.walking.async;

import com.iab.omid.library.applovin.walking.async.b;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final HashSet<String> f32491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final JSONObject f32492d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final long f32493e;

    public a(b.InterfaceC0377b interfaceC0377b, HashSet<String> hashSet, JSONObject jSONObject, long j10) {
        super(interfaceC0377b);
        this.f32491c = new HashSet<>(hashSet);
        this.f32492d = jSONObject;
        this.f32493e = j10;
    }
}
