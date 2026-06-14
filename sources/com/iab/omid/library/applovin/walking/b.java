package com.iab.omid.library.applovin.walking;

import androidx.annotation.VisibleForTesting;
import com.iab.omid.library.applovin.walking.async.b;
import com.iab.omid.library.applovin.walking.async.d;
import com.iab.omid.library.applovin.walking.async.e;
import com.iab.omid.library.applovin.walking.async.f;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class b implements b.InterfaceC0377b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private JSONObject f32500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.iab.omid.library.applovin.walking.async.c f32501b;

    public b(com.iab.omid.library.applovin.walking.async.c cVar) {
        this.f32501b = cVar;
    }

    @Override // com.iab.omid.library.applovin.walking.async.b.InterfaceC0377b
    @VisibleForTesting
    public JSONObject a() {
        return this.f32500a;
    }

    public void b() {
        this.f32501b.b(new d(this));
    }

    @Override // com.iab.omid.library.applovin.walking.async.b.InterfaceC0377b
    @VisibleForTesting
    public void a(JSONObject jSONObject) {
        this.f32500a = jSONObject;
    }

    public void b(JSONObject jSONObject, HashSet<String> hashSet, long j10) {
        this.f32501b.b(new f(this, hashSet, jSONObject, j10));
    }

    public void a(JSONObject jSONObject, HashSet<String> hashSet, long j10) {
        this.f32501b.b(new e(this, hashSet, jSONObject, j10));
    }
}
