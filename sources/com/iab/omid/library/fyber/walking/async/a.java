package com.iab.omid.library.fyber.walking.async;

import com.iab.omid.library.fyber.walking.async.b;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final HashSet<String> f33027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final JSONObject f33028d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final long f33029e;

    public a(b.InterfaceC0393b interfaceC0393b, HashSet<String> hashSet, JSONObject jSONObject, long j10) {
        super(interfaceC0393b);
        this.f33027c = new HashSet<>(hashSet);
        this.f33028d = jSONObject;
        this.f33029e = j10;
    }
}
