package com.iab.omid.library.odeeoio.walking;

import androidx.annotation.VisibleForTesting;
import com.iab.omid.library.odeeoio.walking.async.b;
import com.iab.omid.library.odeeoio.walking.async.d;
import com.iab.omid.library.odeeoio.walking.async.e;
import com.iab.omid.library.odeeoio.walking.async.f;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class b implements b.InterfaceC0413b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private JSONObject f33836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.iab.omid.library.odeeoio.walking.async.c f33837b;

    public b(com.iab.omid.library.odeeoio.walking.async.c cVar) {
        this.f33837b = cVar;
    }

    @Override // com.iab.omid.library.odeeoio.walking.async.b.InterfaceC0413b
    @VisibleForTesting
    public JSONObject a() {
        return this.f33836a;
    }

    public void b() {
        this.f33837b.b(new d(this));
    }

    @Override // com.iab.omid.library.odeeoio.walking.async.b.InterfaceC0413b
    @VisibleForTesting
    public void a(JSONObject jSONObject) {
        this.f33836a = jSONObject;
    }

    public void b(JSONObject jSONObject, HashSet<String> hashSet, long j10) {
        this.f33837b.b(new f(this, hashSet, jSONObject, j10));
    }

    public void a(JSONObject jSONObject, HashSet<String> hashSet, long j10) {
        this.f33837b.b(new e(this, hashSet, jSONObject, j10));
    }
}
