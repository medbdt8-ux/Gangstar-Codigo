package com.iab.omid.library.kidoznet.walking.async;

import com.iab.omid.library.kidoznet.walking.async.b;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final HashSet<String> f33557c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final JSONObject f33558d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final long f33559e;

    public a(b.InterfaceC0405b interfaceC0405b, HashSet<String> hashSet, JSONObject jSONObject, long j10) {
        super(interfaceC0405b);
        this.f33557c = new HashSet<>(hashSet);
        this.f33558d = jSONObject;
        this.f33559e = j10;
    }
}
