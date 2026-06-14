package com.fyber.inneractive.sdk.player.exoplayer2;

import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes5.dex */
public final class s {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final s f17747d = new s(1.0f, 1.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f17748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f17749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17750c;

    public s(float f10, float f11) {
        this.f17748a = f10;
        this.f17749b = f11;
        this.f17750c = Math.round(f10 * 1000.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || s.class != obj.getClass()) {
            return false;
        }
        s sVar = (s) obj;
        return this.f17748a == sVar.f17748a && this.f17749b == sVar.f17749b;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.f17749b) + ((Float.floatToRawIntBits(this.f17748a) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31);
    }
}
