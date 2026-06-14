package com.gameloft.android.ANMP.GloftGGHM.GLUtils;

import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes5.dex */
public class ConnectionTimer extends TimerTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Timer f19166a;

    public static void start(long j10) {
        Timer timer = new Timer();
        f19166a = timer;
        timer.schedule(new ConnectionTimer(), j10);
    }

    public static void stop() {
        f19166a.cancel();
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        c whttp = XPlayer.getWHTTP();
        whttp.cancel();
        whttp.f19313k = true;
        whttp.f19312j = false;
    }
}
