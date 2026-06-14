package com.iab.omid.library.fyber.internal;

import android.view.View;
import androidx.annotation.Nullable;
import com.iab.omid.library.fyber.adsession.FriendlyObstructionPurpose;

/* JADX INFO: loaded from: classes7.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.iab.omid.library.fyber.weakreference.a f32949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f32950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final FriendlyObstructionPurpose f32951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f32952d;

    public e(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, @Nullable String str) {
        this.f32949a = new com.iab.omid.library.fyber.weakreference.a(view);
        this.f32950b = view.getClass().getCanonicalName();
        this.f32951c = friendlyObstructionPurpose;
        this.f32952d = str;
    }

    public String a() {
        return this.f32952d;
    }

    public FriendlyObstructionPurpose b() {
        return this.f32951c;
    }

    public com.iab.omid.library.fyber.weakreference.a c() {
        return this.f32949a;
    }

    public String d() {
        return this.f32950b;
    }
}
