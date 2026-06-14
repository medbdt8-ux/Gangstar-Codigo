package com.iab.omid.library.vungle.walking;

import androidx.annotation.VisibleForTesting;
import com.iab.omid.library.vungle.walking.async.b;
import com.iab.omid.library.vungle.walking.async.d;
import com.iab.omid.library.vungle.walking.async.e;
import com.iab.omid.library.vungle.walking.async.f;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class b implements b.InterfaceC0422b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private JSONObject f34105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.iab.omid.library.vungle.walking.async.c f34106b;

    public b(com.iab.omid.library.vungle.walking.async.c cVar) {
        this.f34106b = cVar;
    }

    @Override // com.iab.omid.library.vungle.walking.async.b.InterfaceC0422b
    @VisibleForTesting
    public JSONObject a() {
        return this.f34105a;
    }

    public void b() {
        this.f34106b.b(new d(this));
    }

    @Override // com.iab.omid.library.vungle.walking.async.b.InterfaceC0422b
    @VisibleForTesting
    public void a(JSONObject jSONObject) {
        this.f34105a = jSONObject;
    }

    public void b(JSONObject jSONObject, HashSet<String> hashSet, long j10) {
        this.f34106b.b(new f(this, hashSet, jSONObject, j10));
    }

    public void a(JSONObject jSONObject, HashSet<String> hashSet, long j10) {
        this.f34106b.b(new e(this, hashSet, jSONObject, j10));
    }
}
