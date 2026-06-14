package com.iab.omid.library.bytedance2.internal;

import android.view.View;
import androidx.annotation.Nullable;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;

/* JADX INFO: loaded from: classes7.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.iab.omid.library.bytedance2.weakreference.a f32819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f32820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final FriendlyObstructionPurpose f32821c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f32822d;

    public e(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, @Nullable String str) {
        this.f32819a = new com.iab.omid.library.bytedance2.weakreference.a(view);
        this.f32820b = view.getClass().getCanonicalName();
        this.f32821c = friendlyObstructionPurpose;
        this.f32822d = str;
    }

    public String a() {
        return this.f32822d;
    }

    public FriendlyObstructionPurpose b() {
        return this.f32821c;
    }

    public com.iab.omid.library.bytedance2.weakreference.a c() {
        return this.f32819a;
    }

    public String d() {
        return this.f32820b;
    }
}
