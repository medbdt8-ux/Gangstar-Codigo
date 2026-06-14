package com.iab.omid.library.kidoznet.walking;

import androidx.annotation.VisibleForTesting;
import com.iab.omid.library.kidoznet.walking.async.b;
import com.iab.omid.library.kidoznet.walking.async.d;
import com.iab.omid.library.kidoznet.walking.async.e;
import com.iab.omid.library.kidoznet.walking.async.f;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class b implements b.InterfaceC0405b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private JSONObject f33566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.iab.omid.library.kidoznet.walking.async.c f33567b;

    public b(com.iab.omid.library.kidoznet.walking.async.c cVar) {
        this.f33567b = cVar;
    }

    @Override // com.iab.omid.library.kidoznet.walking.async.b.InterfaceC0405b
    @VisibleForTesting
    public JSONObject a() {
        return this.f33566a;
    }

    public void b() {
        this.f33567b.b(new d(this));
    }

    @Override // com.iab.omid.library.kidoznet.walking.async.b.InterfaceC0405b
    @VisibleForTesting
    public void a(JSONObject jSONObject) {
        this.f33566a = jSONObject;
    }

    public void b(JSONObject jSONObject, HashSet<String> hashSet, long j10) {
        this.f33567b.b(new f(this, hashSet, jSONObject, j10));
    }

    public void a(JSONObject jSONObject, HashSet<String> hashSet, long j10) {
        this.f33567b.b(new e(this, hashSet, jSONObject, j10));
    }
}
