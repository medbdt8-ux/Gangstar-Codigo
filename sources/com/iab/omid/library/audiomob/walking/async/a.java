package com.iab.omid.library.audiomob.walking.async;

import com.iab.omid.library.audiomob.walking.async.b;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final HashSet<String> f32762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final JSONObject f32763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final long f32764e;

    public a(b.InterfaceC0385b interfaceC0385b, HashSet<String> hashSet, JSONObject jSONObject, long j10) {
        super(interfaceC0385b);
        this.f32762c = new HashSet<>(hashSet);
        this.f32763d = jSONObject;
        this.f32764e = j10;
    }
}
