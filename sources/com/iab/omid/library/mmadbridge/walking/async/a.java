package com.iab.omid.library.mmadbridge.walking.async;

import com.iab.omid.library.mmadbridge.walking.async.b;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final HashSet<String> f33692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final JSONObject f33693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final long f33694e;

    public a(b.InterfaceC0409b interfaceC0409b, HashSet<String> hashSet, JSONObject jSONObject, long j10) {
        super(interfaceC0409b);
        this.f33692c = new HashSet<>(hashSet);
        this.f33693d = jSONObject;
        this.f33694e = j10;
    }
}
