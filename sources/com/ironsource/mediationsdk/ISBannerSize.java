package com.ironsource.mediationsdk;

import android.content.Context;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.ironsource.V7;
import com.unity3d.mediation.LevelPlayAdSize;

/* JADX INFO: loaded from: classes7.dex */
public class ISBannerSize {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f37780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f37781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f37782c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f37783d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    V7 f37784e;
    public static final ISBannerSize BANNER = l.a(l.f38098a, 320, 50);
    public static final ISBannerSize LARGE = l.a(l.f38099b, 320, 90);
    public static final ISBannerSize RECTANGLE = l.a(l.f38100c, 300, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected static final ISBannerSize f37779f = l.a();
    public static final ISBannerSize SMART = l.a(l.f38102e, 0, 0);

    public ISBannerSize(int i10, int i11) {
        this("CUSTOM", i10, i11);
    }

    public static int getMaximalAdaptiveHeight(int i10) {
        return l.b(i10);
    }

    void a(V7 v72) {
        if (l.a(v72, this.f37780a, this.f37781b)) {
            this.f37784e = v72;
        }
    }

    public String getDescription() {
        return this.f37782c;
    }

    public int getHeight() {
        return this.f37781b;
    }

    public int getWidth() {
        return this.f37780a;
    }

    public boolean isAdaptive() {
        return this.f37783d;
    }

    public boolean isSmart() {
        return this.f37782c.equals(l.f38102e);
    }

    public void setAdaptive(boolean z10) {
        this.f37783d = z10;
    }

    public LevelPlayAdSize toLevelPlayAdSize(Context context) {
        if (isAdaptive()) {
            return LevelPlayAdSize.createAdaptiveAdSize(context, Integer.valueOf(this.f37784e.d()));
        }
        String description = getDescription();
        description.hashCode();
        switch (description) {
            case "RECTANGLE":
            case "MEDIUM_RECTANGLE":
                return LevelPlayAdSize.MEDIUM_RECTANGLE;
            case "LARGE":
                return LevelPlayAdSize.LARGE;
            case "BANNER":
                return LevelPlayAdSize.BANNER;
            case "CUSTOM":
                return LevelPlayAdSize.createCustomSize(this.f37780a, this.f37781b);
            default:
                return LevelPlayAdSize.BANNER;
        }
    }

    public ISBannerSize(String str, int i10, int i11) {
        this.f37782c = str;
        this.f37780a = i10;
        this.f37781b = i11;
        this.f37784e = new V7(i10, i11);
    }
}
