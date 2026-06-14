package com.google.android.datatransport.runtime.time;

import com.google.android.datatransport.runtime.dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class TimeModule_UptimeClockFactory implements b2.a {

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final TimeModule_UptimeClockFactory f21014a = new TimeModule_UptimeClockFactory();
    }

    public static TimeModule_UptimeClockFactory create() {
        return a.f21014a;
    }

    public static h2.a uptimeClock() {
        return (h2.a) Preconditions.checkNotNullFromProvides(com.google.android.datatransport.runtime.time.a.b());
    }

    @Override // b2.a, gc.a
    public h2.a get() {
        return uptimeClock();
    }
}
