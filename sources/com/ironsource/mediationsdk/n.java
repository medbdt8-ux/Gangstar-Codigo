package com.ironsource.mediationsdk;

import com.ironsource.C3466e8;
import com.ironsource.C3715t2;
import com.ironsource.C3777wd;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class n {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final n f38173f = new n();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, Long> f38174a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, Boolean> f38175b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f38176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f38177d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f38178e;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ IronSource.a f38179a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ IronSourceError f38180b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f38181c;

        a(IronSource.a aVar, IronSourceError ironSourceError, String str) {
            this.f38179a = aVar;
            this.f38180b = ironSourceError;
            this.f38181c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            IronLog.INTERNAL.verbose("onAdLoadFailed - invokeCallback after delaying");
            n.this.a(this.f38179a, this.f38180b);
            n.this.f38175b.put(this.f38181c, Boolean.FALSE);
        }
    }

    private n() {
    }

    public static synchronized n a() {
        return f38173f;
    }

    public synchronized void b(IronSource.a aVar, IronSourceError ironSourceError) {
        if (b(aVar)) {
            return;
        }
        String string = aVar.toString();
        if (!this.f38174a.containsKey(string)) {
            a(aVar, ironSourceError);
            return;
        }
        long jA = ((long) a(aVar)) * 1000;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f38174a.get(string).longValue();
        if (jCurrentTimeMillis > jA) {
            a(aVar, ironSourceError);
            return;
        }
        this.f38175b.put(string, Boolean.TRUE);
        long j10 = jA - jCurrentTimeMillis;
        IronLog.INTERNAL.verbose("delaying callback by " + j10);
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new a(aVar, ironSourceError, string), j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(IronSource.a aVar, IronSourceError ironSourceError) {
        this.f38174a.put(aVar.toString(), Long.valueOf(System.currentTimeMillis()));
        if (aVar == IronSource.a.REWARDED_VIDEO) {
            C3777wd.a().a(ironSourceError);
            return;
        }
        if (aVar == IronSource.a.INTERSTITIAL) {
            C3466e8.a().a(ironSourceError);
            return;
        }
        if (aVar == IronSource.a.BANNER) {
            C3715t2.a().a(ironSourceError);
            return;
        }
        IronLog.INTERNAL.warning("ad unit not supported - " + aVar);
    }

    public void a(IronSource.a aVar, int i10) {
        if (aVar == IronSource.a.REWARDED_VIDEO) {
            this.f38177d = i10;
            return;
        }
        if (aVar == IronSource.a.INTERSTITIAL) {
            this.f38176c = i10;
            return;
        }
        if (aVar == IronSource.a.BANNER) {
            this.f38178e = i10;
            return;
        }
        IronLog.INTERNAL.warning("ad unit not supported - " + aVar);
    }

    public synchronized boolean b(IronSource.a aVar) {
        if (!this.f38175b.containsKey(aVar.toString())) {
            return false;
        }
        return this.f38175b.get(aVar.toString()).booleanValue();
    }

    private int a(IronSource.a aVar) {
        if (aVar == IronSource.a.REWARDED_VIDEO) {
            return this.f38177d;
        }
        if (aVar == IronSource.a.INTERSTITIAL) {
            return this.f38176c;
        }
        if (aVar == IronSource.a.BANNER) {
            return this.f38178e;
        }
        IronLog.INTERNAL.warning("ad unit not supported - " + aVar);
        return 0;
    }
}
