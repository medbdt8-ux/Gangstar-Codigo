package com.google.firebase.concurrent;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
final class PausableScheduledExecutorServiceImpl extends DelegatingScheduledExecutorService implements PausableScheduledExecutorService {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PausableExecutorService f28635c;

    PausableScheduledExecutorServiceImpl(PausableExecutorService pausableExecutorService, ScheduledExecutorService scheduledExecutorService) {
        super(pausableExecutorService, scheduledExecutorService);
        this.f28635c = pausableExecutorService;
    }

    @Override // com.google.firebase.concurrent.PausableScheduledExecutorService, com.google.firebase.concurrent.PausableExecutorService, com.google.firebase.concurrent.PausableExecutor
    public boolean isPaused() {
        return this.f28635c.isPaused();
    }

    @Override // com.google.firebase.concurrent.PausableScheduledExecutorService, com.google.firebase.concurrent.PausableExecutorService, com.google.firebase.concurrent.PausableExecutor
    public void pause() {
        this.f28635c.pause();
    }

    @Override // com.google.firebase.concurrent.PausableScheduledExecutorService, com.google.firebase.concurrent.PausableExecutorService, com.google.firebase.concurrent.PausableExecutor
    public void resume() {
        this.f28635c.resume();
    }

    @Override // com.google.firebase.concurrent.DelegatingScheduledExecutorService, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleAtFixedRate(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.firebase.concurrent.DelegatingScheduledExecutorService, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleWithFixedDelay(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }
}
