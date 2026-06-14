package com.iab.omid.library.bytedance2.walking.async;

import com.iab.omid.library.bytedance2.walking.async.b;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final HashSet<String> f32891c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final JSONObject f32892d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final long f32893e;

    public a(b.InterfaceC0389b interfaceC0389b, HashSet<String> hashSet, JSONObject jSONObject, long j10) {
        super(interfaceC0389b);
        this.f32891c = new HashSet<>(hashSet);
        this.f32892d = jSONObject;
        this.f32893e = j10;
    }
}
