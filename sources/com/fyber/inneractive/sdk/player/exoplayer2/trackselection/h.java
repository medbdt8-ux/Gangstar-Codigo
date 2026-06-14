package com.fyber.inneractive.sdk.player.exoplayer2.trackselection;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b[] f17867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17868c;

    public h(b... bVarArr) {
        this.f17867b = bVarArr;
        this.f17866a = bVarArr.length;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f17867b, ((h) obj).f17867b);
    }

    public final int hashCode() {
        if (this.f17868c == 0) {
            this.f17868c = Arrays.hashCode(this.f17867b) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE;
        }
        return this.f17868c;
    }
}
