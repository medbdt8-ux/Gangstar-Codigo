package com.iab.omid.library.audiomob.walking;

import androidx.annotation.VisibleForTesting;
import com.iab.omid.library.audiomob.walking.async.b;
import com.iab.omid.library.audiomob.walking.async.d;
import com.iab.omid.library.audiomob.walking.async.e;
import com.iab.omid.library.audiomob.walking.async.f;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class b implements b.InterfaceC0385b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private JSONObject f32771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.iab.omid.library.audiomob.walking.async.c f32772b;

    public b(com.iab.omid.library.audiomob.walking.async.c cVar) {
        this.f32772b = cVar;
    }

    @Override // com.iab.omid.library.audiomob.walking.async.b.InterfaceC0385b
    @VisibleForTesting
    public JSONObject a() {
        return this.f32771a;
    }

    public void b() {
        this.f32772b.b(new d(this));
    }

    @Override // com.iab.omid.library.audiomob.walking.async.b.InterfaceC0385b
    @VisibleForTesting
    public void a(JSONObject jSONObject) {
        this.f32771a = jSONObject;
    }

    public void b(JSONObject jSONObject, HashSet<String> hashSet, long j10) {
        this.f32772b.b(new f(this, hashSet, jSONObject, j10));
    }

    public void a(JSONObject jSONObject, HashSet<String> hashSet, long j10) {
        this.f32772b.b(new e(this, hashSet, jSONObject, j10));
    }
}
