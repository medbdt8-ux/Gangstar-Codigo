package com.iab.omid.library.jungroup.walking.async;

import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet f33411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final JSONObject f33412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f33413e;

    public a(com.iab.omid.library.jungroup.walking.g gVar, HashSet hashSet, JSONObject jSONObject, long j10) {
        super(gVar);
        this.f33411c = new HashSet(hashSet);
        this.f33412d = jSONObject;
        this.f33413e = j10;
    }
}
