package com.fyber.inneractive.sdk.player.exoplayer2.upstream;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f18021a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map f18022b;

    public final synchronized Map a() {
        try {
            if (this.f18022b == null) {
                this.f18022b = Collections.unmodifiableMap(new HashMap(this.f18021a));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f18022b;
    }
}
