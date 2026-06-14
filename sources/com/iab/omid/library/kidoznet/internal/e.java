package com.iab.omid.library.kidoznet.internal;

import android.view.View;
import androidx.annotation.Nullable;
import com.iab.omid.library.kidoznet.adsession.FriendlyObstructionPurpose;

/* JADX INFO: loaded from: classes7.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.iab.omid.library.kidoznet.weakreference.a f33485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f33486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final FriendlyObstructionPurpose f33487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f33488d;

    public e(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, @Nullable String str) {
        this.f33485a = new com.iab.omid.library.kidoznet.weakreference.a(view);
        this.f33486b = view.getClass().getCanonicalName();
        this.f33487c = friendlyObstructionPurpose;
        this.f33488d = str;
    }

    public String a() {
        return this.f33488d;
    }

    public FriendlyObstructionPurpose b() {
        return this.f33487c;
    }

    public com.iab.omid.library.kidoznet.weakreference.a c() {
        return this.f33485a;
    }

    public String d() {
        return this.f33486b;
    }
}
