package com.iab.omid.library.odeeoio.walking.async;

import com.iab.omid.library.odeeoio.walking.async.b;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final HashSet<String> f33827c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final JSONObject f33828d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final long f33829e;

    public a(b.InterfaceC0413b interfaceC0413b, HashSet<String> hashSet, JSONObject jSONObject, long j10) {
        super(interfaceC0413b);
        this.f33827c = new HashSet<>(hashSet);
        this.f33828d = jSONObject;
        this.f33829e = j10;
    }
}
