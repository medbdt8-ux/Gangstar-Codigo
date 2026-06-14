package com.iab.omid.library.audiomob.internal;

import android.view.View;
import androidx.annotation.Nullable;
import com.iab.omid.library.audiomob.adsession.FriendlyObstructionPurpose;

/* JADX INFO: loaded from: classes7.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.iab.omid.library.audiomob.weakreference.a f32684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f32685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final FriendlyObstructionPurpose f32686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f32687d;

    public e(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, @Nullable String str) {
        this.f32684a = new com.iab.omid.library.audiomob.weakreference.a(view);
        this.f32685b = view.getClass().getCanonicalName();
        this.f32686c = friendlyObstructionPurpose;
        this.f32687d = str;
    }

    public String a() {
        return this.f32687d;
    }

    public FriendlyObstructionPurpose b() {
        return this.f32686c;
    }

    public com.iab.omid.library.audiomob.weakreference.a c() {
        return this.f32684a;
    }

    public String d() {
        return this.f32685b;
    }
}
