package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes6.dex */
final class zzcbr extends ScheduledThreadPoolExecutor {
    zzcbr(int i10, ThreadFactory threadFactory) {
        super(3, threadFactory);
    }
}
