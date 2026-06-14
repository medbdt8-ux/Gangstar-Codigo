package com.iab.omid.library.vungle.walking.async;

import com.iab.omid.library.vungle.walking.async.b;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final HashSet<String> f34096c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final JSONObject f34097d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final long f34098e;

    public a(b.InterfaceC0422b interfaceC0422b, HashSet<String> hashSet, JSONObject jSONObject, long j10) {
        super(interfaceC0422b);
        this.f34096c = new HashSet<>(hashSet);
        this.f34097d = jSONObject;
        this.f34098e = j10;
    }
}
