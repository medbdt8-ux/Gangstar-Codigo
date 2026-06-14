package com.google.firebase.sessions;

import android.os.SystemClock;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* JADX INFO: loaded from: classes5.dex */
public final class WallClock implements TimeProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final WallClock f30302a = new WallClock();

    private WallClock() {
    }

    @Override // com.google.firebase.sessions.TimeProvider
    public long currentTimeUs() {
        return System.currentTimeMillis() * 1000;
    }

    @Override // com.google.firebase.sessions.TimeProvider
    /* JADX INFO: renamed from: elapsedRealtime-UwyO8pc */
    public long mo4797elapsedRealtimeUwyO8pc() {
        Duration.Companion companion = Duration.f78311b;
        return DurationKt.toDuration(SystemClock.elapsedRealtime(), DurationUnit.f78320c);
    }
}
