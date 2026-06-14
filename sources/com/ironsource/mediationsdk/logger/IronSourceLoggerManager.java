package com.ironsource.mediationsdk.logger;

import com.ironsource.C3486fb;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes7.dex */
public class IronSourceLoggerManager extends IronSourceLogger {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile IronSourceLoggerManager f38123d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<IronSourceLogger> f38124c;

    private IronSourceLoggerManager(String str) {
        super(str);
        this.f38124c = new CopyOnWriteArrayList();
        c();
    }

    private void c() {
        this.f38124c.add(new a(0));
    }

    public static IronSourceLoggerManager getLogger() {
        if (f38123d == null) {
            synchronized (IronSourceLoggerManager.class) {
                try {
                    if (f38123d == null) {
                        f38123d = new IronSourceLoggerManager(IronSourceLoggerManager.class.getSimpleName());
                    }
                } finally {
                }
            }
        }
        return f38123d;
    }

    void a(IronSourceLogger.IronSourceTag ironSourceTag, C3486fb c3486fb) {
        if (a(c3486fb.a())) {
            return;
        }
        a(ironSourceTag, c3486fb.c(), c3486fb.a());
    }

    public void addLogger(IronSourceLogger ironSourceLogger) {
        this.f38124c.add(ironSourceLogger);
    }

    @Override // com.ironsource.mediationsdk.logger.IronSourceLogger
    @Deprecated(forRemoval = true, since = "8.3.0")
    public void log(IronSourceLogger.IronSourceTag ironSourceTag, String str, int i10) {
        if (a(i10)) {
            return;
        }
        a(ironSourceTag, str, i10);
    }

    @Override // com.ironsource.mediationsdk.logger.IronSourceLogger
    public void logException(IronSourceLogger.IronSourceTag ironSourceTag, String str, Throwable th) {
        if (th == null) {
            Iterator<IronSourceLogger> it = this.f38124c.iterator();
            while (it.hasNext()) {
                it.next().log(ironSourceTag, str, 3);
            }
        } else {
            Iterator<IronSourceLogger> it2 = this.f38124c.iterator();
            while (it2.hasNext()) {
                it2.next().logException(ironSourceTag, str, th);
            }
        }
    }

    public void onLog(IronSourceLogger.IronSourceTag ironSourceTag, String str, int i10) {
        log(ironSourceTag, str, i10);
    }

    public void setLoggerDebugLevel(String str, int i10) {
        if (str == null) {
            return;
        }
        IronSourceLogger ironSourceLoggerA = a(str);
        if (ironSourceLoggerA == null) {
            log(IronSourceLogger.IronSourceTag.NATIVE, "Failed to find logger:setLoggerDebugLevel(loggerName:" + str + " ,debugLevel:" + i10 + ")", 0);
            return;
        }
        if (i10 < 0 || i10 > 3) {
            this.f38124c.remove(ironSourceLoggerA);
            return;
        }
        log(IronSourceLogger.IronSourceTag.NATIVE, "setLoggerDebugLevel(loggerName:" + str + " ,debugLevel:" + i10 + ")", 0);
        ironSourceLoggerA.setDebugLevel(i10);
    }

    void a(IronSourceLogger.IronSourceTag ironSourceTag, C3486fb c3486fb, Throwable th) {
        if (a(c3486fb.a())) {
            return;
        }
        logException(ironSourceTag, c3486fb.c(), th);
    }

    private IronSourceLoggerManager(String str, int i10) {
        super(str, i10);
        this.f38124c = new CopyOnWriteArrayList();
        c();
    }

    private boolean a(int i10) {
        return i10 < this.f38119a;
    }

    protected void a(IronSourceLogger.IronSourceTag ironSourceTag, String str, int i10) {
        for (IronSourceLogger ironSourceLogger : this.f38124c) {
            if (ironSourceLogger.a() <= i10) {
                ironSourceLogger.log(ironSourceTag, str, i10);
            }
        }
    }

    public static IronSourceLoggerManager getLogger(int i10) {
        IronSourceLoggerManager logger = getLogger();
        logger.f38119a = i10;
        return logger;
    }

    private IronSourceLogger a(String str) {
        for (IronSourceLogger ironSourceLogger : this.f38124c) {
            if (ironSourceLogger.b().equals(str)) {
                return ironSourceLogger;
            }
        }
        return null;
    }
}
