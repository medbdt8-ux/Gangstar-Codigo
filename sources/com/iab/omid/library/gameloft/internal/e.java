package com.iab.omid.library.gameloft.internal;

import android.view.View;
import androidx.annotation.Nullable;
import com.iab.omid.library.gameloft.adsession.FriendlyObstructionPurpose;

/* JADX INFO: loaded from: classes7.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.iab.omid.library.gameloft.weakreference.a f33084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f33085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final FriendlyObstructionPurpose f33086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f33087d;

    public e(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, @Nullable String str) {
        this.f33084a = new com.iab.omid.library.gameloft.weakreference.a(view);
        this.f33085b = view.getClass().getCanonicalName();
        this.f33086c = friendlyObstructionPurpose;
        this.f33087d = str;
    }

    public String a() {
        return this.f33087d;
    }

    public FriendlyObstructionPurpose b() {
        return this.f33086c;
    }

    public com.iab.omid.library.gameloft.weakreference.a c() {
        return this.f33084a;
    }

    public String d() {
        return this.f33085b;
    }
}
