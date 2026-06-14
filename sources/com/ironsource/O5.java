package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public class O5 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f35514e = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Runnable f35515a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f35516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC3628o f35517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C3758vb f35518d;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            IronLog.INTERNAL.verbose("loaded ads are expired");
            InterfaceC3628o interfaceC3628o = O5.this.f35517c;
            if (interfaceC3628o != null) {
                interfaceC3628o.a();
            }
        }
    }

    public O5(int i10, InterfaceC3628o interfaceC3628o) {
        this.f35517c = interfaceC3628o;
        this.f35516b = i10;
    }

    public boolean b() {
        return this.f35516b > 0;
    }

    public void a(long j10) {
        if (b()) {
            long millis = TimeUnit.MINUTES.toMillis(this.f35516b) - Math.max(j10, 0L);
            if (millis <= 0) {
                IronLog.INTERNAL.verbose("no delay - onAdExpired called");
                this.f35517c.a();
                return;
            }
            a();
            this.f35518d = new C3758vb(millis, this.f35515a, true);
            Calendar calendar = Calendar.getInstance();
            calendar.add(14, (int) millis);
            IronLog.INTERNAL.verbose("loaded ads will expire on: " + calendar.getTime() + " in " + String.format(Locale.getDefault(), "%.2f", Double.valueOf((millis / 1000.0d) / 60.0d)) + " minutes");
        }
    }

    public void a() {
        if (!b() || this.f35518d == null) {
            return;
        }
        IronLog.INTERNAL.verbose("canceling expiration timer");
        this.f35518d.e();
        this.f35518d = null;
    }
}
