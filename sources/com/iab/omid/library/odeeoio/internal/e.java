package com.iab.omid.library.odeeoio.internal;

import android.view.View;
import androidx.annotation.Nullable;
import com.iab.omid.library.odeeoio.adsession.FriendlyObstructionPurpose;

/* JADX INFO: loaded from: classes7.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.iab.omid.library.odeeoio.weakreference.a f33749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f33750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final FriendlyObstructionPurpose f33751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f33752d;

    public e(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, @Nullable String str) {
        this.f33749a = new com.iab.omid.library.odeeoio.weakreference.a(view);
        this.f33750b = view.getClass().getCanonicalName();
        this.f33751c = friendlyObstructionPurpose;
        this.f33752d = str;
    }

    public String a() {
        return this.f33752d;
    }

    public FriendlyObstructionPurpose b() {
        return this.f33751c;
    }

    public com.iab.omid.library.odeeoio.weakreference.a c() {
        return this.f33749a;
    }

    public String d() {
        return this.f33750b;
    }
}
