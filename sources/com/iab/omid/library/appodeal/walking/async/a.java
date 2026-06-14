package com.iab.omid.library.appodeal.walking.async;

import com.iab.omid.library.appodeal.walking.async.b;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final HashSet<String> f32627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final JSONObject f32628d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final long f32629e;

    public a(b.InterfaceC0381b interfaceC0381b, HashSet<String> hashSet, JSONObject jSONObject, long j10) {
        super(interfaceC0381b);
        this.f32627c = new HashSet<>(hashSet);
        this.f32628d = jSONObject;
        this.f32629e = j10;
    }
}
