package com.iab.omid.library.mmadbridge.walking;

import androidx.annotation.VisibleForTesting;
import com.iab.omid.library.mmadbridge.walking.async.b;
import com.iab.omid.library.mmadbridge.walking.async.d;
import com.iab.omid.library.mmadbridge.walking.async.e;
import com.iab.omid.library.mmadbridge.walking.async.f;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class b implements b.InterfaceC0409b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private JSONObject f33701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.iab.omid.library.mmadbridge.walking.async.c f33702b;

    public b(com.iab.omid.library.mmadbridge.walking.async.c cVar) {
        this.f33702b = cVar;
    }

    @Override // com.iab.omid.library.mmadbridge.walking.async.b.InterfaceC0409b
    @VisibleForTesting
    public JSONObject a() {
        return this.f33701a;
    }

    public void b() {
        this.f33702b.b(new d(this));
    }

    @Override // com.iab.omid.library.mmadbridge.walking.async.b.InterfaceC0409b
    @VisibleForTesting
    public void a(JSONObject jSONObject) {
        this.f33701a = jSONObject;
    }

    public void b(JSONObject jSONObject, HashSet<String> hashSet, long j10) {
        this.f33702b.b(new f(this, hashSet, jSONObject, j10));
    }

    public void a(JSONObject jSONObject, HashSet<String> hashSet, long j10) {
        this.f33702b.b(new e(this, hashSet, jSONObject, j10));
    }
}
