package com.applovin.mediation.nativeAds.adPlacer;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.impl.sdk.o;
import java.util.Set;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes3.dex */
public class MaxAdPlacerSettings {
    public static final int MIN_REPEATING_INTERVAL = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f10276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f10277c = new TreeSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f10278d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10279e = 256;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f10280f = 4;

    public MaxAdPlacerSettings(String str) {
        this.f10275a = str;
    }

    public void addFixedPosition(int i10) {
        this.f10277c.add(Integer.valueOf(i10));
    }

    public String getAdUnitId() {
        return this.f10275a;
    }

    public Set<Integer> getFixedPositions() {
        return this.f10277c;
    }

    public int getMaxAdCount() {
        return this.f10279e;
    }

    public int getMaxPreloadedAdCount() {
        return this.f10280f;
    }

    @Nullable
    public String getPlacement() {
        return this.f10276b;
    }

    public int getRepeatingInterval() {
        return this.f10278d;
    }

    public boolean hasValidPositioning() {
        return !this.f10277c.isEmpty() || isRepeatingEnabled();
    }

    public boolean isRepeatingEnabled() {
        return this.f10278d >= 2;
    }

    public void resetFixedPositions() {
        this.f10277c.clear();
    }

    public void setMaxAdCount(int i10) {
        this.f10279e = i10;
    }

    public void setMaxPreloadedAdCount(int i10) {
        this.f10280f = i10;
    }

    public void setPlacement(@Nullable String str) {
        this.f10276b = str;
    }

    public void setRepeatingInterval(int i10) {
        if (i10 >= 2) {
            this.f10278d = i10;
            o.g("MaxAdPlacerSettings", "Repeating interval set to " + i10);
            return;
        }
        this.f10278d = 0;
        o.j("MaxAdPlacerSettings", "Repeating interval has been disabled, since it has been set to " + i10 + ", which is less than minimum value of 2");
    }

    @NonNull
    public String toString() {
        return "MaxAdPlacerSettings{adUnitId='" + this.f10275a + "', fixedPositions=" + this.f10277c + ", repeatingInterval=" + this.f10278d + ", maxAdCount=" + this.f10279e + ", maxPreloadedAdCount=" + this.f10280f + '}';
    }
}
