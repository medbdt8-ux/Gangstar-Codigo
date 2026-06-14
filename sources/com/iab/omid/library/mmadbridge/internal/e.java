package com.iab.omid.library.mmadbridge.internal;

import android.view.View;
import androidx.annotation.Nullable;
import com.iab.omid.library.mmadbridge.adsession.FriendlyObstructionPurpose;

/* JADX INFO: loaded from: classes7.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.iab.omid.library.mmadbridge.weakreference.a f33614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f33615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final FriendlyObstructionPurpose f33616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f33617d;

    public e(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, @Nullable String str) {
        this.f33614a = new com.iab.omid.library.mmadbridge.weakreference.a(view);
        this.f33615b = view.getClass().getCanonicalName();
        this.f33616c = friendlyObstructionPurpose;
        this.f33617d = str;
    }

    public String a() {
        return this.f33617d;
    }

    public FriendlyObstructionPurpose b() {
        return this.f33616c;
    }

    public com.iab.omid.library.mmadbridge.weakreference.a c() {
        return this.f33614a;
    }

    public String d() {
        return this.f33615b;
    }
}
