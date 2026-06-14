package com.iab.omid.library.unity3d.walking.async;

import com.iab.omid.library.unity3d.walking.async.b;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final HashSet<String> f33955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final JSONObject f33956d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final long f33957e;

    public a(b.InterfaceC0417b interfaceC0417b, HashSet<String> hashSet, JSONObject jSONObject, long j10) {
        super(interfaceC0417b);
        this.f33955c = new HashSet<>(hashSet);
        this.f33956d = jSONObject;
        this.f33957e = j10;
    }
}
