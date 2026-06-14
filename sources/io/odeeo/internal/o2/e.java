package io.odeeo.internal.o2;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes10.dex */
public final class e extends ScheduledThreadPoolExecutor {

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f73620a = new e();
    }

    public static e a() {
        return b.f73620a;
    }

    public e() {
        super(1, new ThreadPoolExecutor.DiscardPolicy());
    }
}
