package com.iab.omid.library.appodeal.internal;

import android.view.View;
import androidx.annotation.Nullable;
import com.iab.omid.library.appodeal.adsession.FriendlyObstructionPurpose;

/* JADX INFO: loaded from: classes7.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.iab.omid.library.appodeal.weakreference.a f32549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f32550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final FriendlyObstructionPurpose f32551c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f32552d;

    public e(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, @Nullable String str) {
        this.f32549a = new com.iab.omid.library.appodeal.weakreference.a(view);
        this.f32550b = view.getClass().getCanonicalName();
        this.f32551c = friendlyObstructionPurpose;
        this.f32552d = str;
    }

    public String a() {
        return this.f32552d;
    }

    public FriendlyObstructionPurpose b() {
        return this.f32551c;
    }

    public com.iab.omid.library.appodeal.weakreference.a c() {
        return this.f32549a;
    }

    public String d() {
        return this.f32550b;
    }
}
