package io.bidmachine.core;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes9.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f56442a = TimeUnit.SECONDS.toMillis(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f56443b = 1.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f56444c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f56445d = false;

    public float getPixelThreshold() {
        return this.f56443b;
    }

    public long getTimeThresholdMs() {
        return this.f56442a;
    }

    public boolean isIgnoreOverlap() {
        return this.f56445d;
    }

    public boolean isIgnoreWindowFocus() {
        return this.f56444c;
    }

    public void setIgnoreOverlap(boolean z10) {
        this.f56445d = z10;
    }

    public void setIgnoreWindowFocus(boolean z10) {
        this.f56444c = z10;
    }

    public void setPixelThreshold(float f10) {
        this.f56443b = f10;
    }

    public void setTimeThresholdMs(long j10) {
        this.f56442a = j10;
    }

    public void setTimeThresholdSec(long j10) {
        setTimeThresholdMs(TimeUnit.SECONDS.toMillis(j10));
    }
}
