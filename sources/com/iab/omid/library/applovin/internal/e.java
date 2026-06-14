package com.iab.omid.library.applovin.internal;

import android.view.View;
import androidx.annotation.Nullable;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;

/* JADX INFO: loaded from: classes7.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.iab.omid.library.applovin.weakreference.a f32413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f32414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final FriendlyObstructionPurpose f32415c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f32416d;

    public e(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, @Nullable String str) {
        this.f32413a = new com.iab.omid.library.applovin.weakreference.a(view);
        this.f32414b = view.getClass().getCanonicalName();
        this.f32415c = friendlyObstructionPurpose;
        this.f32416d = str;
    }

    public String a() {
        return this.f32416d;
    }

    public FriendlyObstructionPurpose b() {
        return this.f32415c;
    }

    public com.iab.omid.library.applovin.weakreference.a c() {
        return this.f32413a;
    }

    public String d() {
        return this.f32414b;
    }
}
