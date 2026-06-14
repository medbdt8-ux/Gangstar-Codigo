package com.iab.omid.library.unity3d.internal;

import android.view.View;
import androidx.annotation.Nullable;
import com.iab.omid.library.unity3d.adsession.FriendlyObstructionPurpose;

/* JADX INFO: loaded from: classes7.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.iab.omid.library.unity3d.weakreference.a f33885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f33886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final FriendlyObstructionPurpose f33887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f33888d;

    public e(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, @Nullable String str) {
        this.f33885a = new com.iab.omid.library.unity3d.weakreference.a(view);
        this.f33886b = view.getClass().getCanonicalName();
        this.f33887c = friendlyObstructionPurpose;
        this.f33888d = str;
    }

    public String a() {
        return this.f33888d;
    }

    public FriendlyObstructionPurpose b() {
        return this.f33887c;
    }

    public com.iab.omid.library.unity3d.weakreference.a c() {
        return this.f33885a;
    }

    public String d() {
        return this.f33886b;
    }
}
