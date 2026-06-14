package com.applovin.sdk;

import androidx.recyclerview.widget.ItemTouchHelper;
import com.ironsource.mediationsdk.l;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class AppLovinAdSize {
    public static final int SPAN = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10302c;
    public static final AppLovinAdSize BANNER = new AppLovinAdSize(-1, 50, l.f38098a);
    public static final AppLovinAdSize LEADER = new AppLovinAdSize(-1, 90, "LEADER");
    public static final AppLovinAdSize MREC = new AppLovinAdSize(300, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, "MREC");
    public static final AppLovinAdSize INTERSTITIAL = new AppLovinAdSize(-1, -1, "INTER");
    public static final AppLovinAdSize NATIVE = new AppLovinAdSize(-1, -1, "NATIVE");

    private AppLovinAdSize(int i10, int i11, String str) {
        this.f10301b = i10;
        this.f10302c = i11;
        this.f10300a = str;
    }

    public static AppLovinAdSize fromString(String str) {
        if (l.f38098a.equalsIgnoreCase(str)) {
            return BANNER;
        }
        if ("MREC".equalsIgnoreCase(str)) {
            return MREC;
        }
        if ("LEADER".equalsIgnoreCase(str)) {
            return LEADER;
        }
        if ("INTERSTITIAL".equalsIgnoreCase(str) || "INTER".equalsIgnoreCase(str)) {
            return INTERSTITIAL;
        }
        if ("NATIVE".equalsIgnoreCase(str)) {
            return NATIVE;
        }
        throw new IllegalArgumentException("Unknown Ad Size: " + str);
    }

    public int getHeight() {
        return this.f10302c;
    }

    public String getLabel() {
        return this.f10300a.toUpperCase(Locale.ENGLISH);
    }

    public int getWidth() {
        return this.f10301b;
    }

    public String toString() {
        return getLabel();
    }
}
