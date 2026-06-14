package com.iab.omid.library.ironsrc.internal;

import android.view.View;
import androidx.annotation.Nullable;
import com.iab.omid.library.ironsrc.adsession.FriendlyObstructionPurpose;

/* JADX INFO: loaded from: classes7.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.iab.omid.library.ironsrc.weakreference.a f33213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f33214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final FriendlyObstructionPurpose f33215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f33216d;

    public e(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, @Nullable String str) {
        this.f33213a = new com.iab.omid.library.ironsrc.weakreference.a(view);
        this.f33214b = view.getClass().getCanonicalName();
        this.f33215c = friendlyObstructionPurpose;
        this.f33216d = str;
    }

    public String a() {
        return this.f33216d;
    }

    public FriendlyObstructionPurpose b() {
        return this.f33215c;
    }

    public com.iab.omid.library.ironsrc.weakreference.a c() {
        return this.f33213a;
    }

    public String d() {
        return this.f33214b;
    }
}
