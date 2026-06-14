package com.iab.omid.library.ironsrc.walking.async;

import com.iab.omid.library.ironsrc.walking.async.b;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final HashSet<String> f33291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final JSONObject f33292d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final long f33293e;

    public a(b.InterfaceC0401b interfaceC0401b, HashSet<String> hashSet, JSONObject jSONObject, long j10) {
        super(interfaceC0401b);
        this.f33291c = new HashSet<>(hashSet);
        this.f33292d = jSONObject;
        this.f33293e = j10;
    }
}
