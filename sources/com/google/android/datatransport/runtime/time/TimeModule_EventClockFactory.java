package com.google.android.datatransport.runtime.time;

import com.google.android.datatransport.runtime.dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class TimeModule_EventClockFactory implements b2.a {

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final TimeModule_EventClockFactory f21013a = new TimeModule_EventClockFactory();
    }

    public static TimeModule_EventClockFactory create() {
        return a.f21013a;
    }

    public static h2.a eventClock() {
        return (h2.a) Preconditions.checkNotNullFromProvides(com.google.android.datatransport.runtime.time.a.a());
    }

    @Override // b2.a, gc.a
    public h2.a get() {
        return eventClock();
    }
}
