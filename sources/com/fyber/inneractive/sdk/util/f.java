package com.fyber.inneractive.sdk.util;

import java.nio.ByteBuffer;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes5.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f18798b = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentLinkedQueue f18799a = new ConcurrentLinkedQueue();

    public f() {
        for (int i10 = 0; i10 < 2; i10++) {
            this.f18799a.offer(ByteBuffer.allocateDirect(16384));
        }
    }
}
