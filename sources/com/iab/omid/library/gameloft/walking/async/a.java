package com.iab.omid.library.gameloft.walking.async;

import com.iab.omid.library.gameloft.walking.async.b;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final HashSet<String> f33156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final JSONObject f33157d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final long f33158e;

    public a(b.InterfaceC0397b interfaceC0397b, HashSet<String> hashSet, JSONObject jSONObject, long j10) {
        super(interfaceC0397b);
        this.f33156c = new HashSet<>(hashSet);
        this.f33157d = jSONObject;
        this.f33158e = j10;
    }
}
