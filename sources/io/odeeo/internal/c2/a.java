package io.odeeo.internal.c2;

/* JADX INFO: loaded from: classes10.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f70784a;

    public final boolean isReadyToSendEvent(long j10) {
        return j10 - this.f70784a >= 2000;
    }

    public final void pause(long j10) {
        this.f70784a = j10;
    }
}
