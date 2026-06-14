package com.iab.omid.library.vungle.internal;

import android.view.View;
import androidx.annotation.Nullable;
import com.iab.omid.library.vungle.adsession.FriendlyObstructionPurpose;

/* JADX INFO: loaded from: classes7.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.iab.omid.library.vungle.weakreference.a f34018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f34019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final FriendlyObstructionPurpose f34020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f34021d;

    public e(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, @Nullable String str) {
        this.f34018a = new com.iab.omid.library.vungle.weakreference.a(view);
        this.f34019b = view.getClass().getCanonicalName();
        this.f34020c = friendlyObstructionPurpose;
        this.f34021d = str;
    }

    public String a() {
        return this.f34021d;
    }

    public FriendlyObstructionPurpose b() {
        return this.f34020c;
    }

    public com.iab.omid.library.vungle.weakreference.a c() {
        return this.f34018a;
    }

    public String d() {
        return this.f34019b;
    }
}
