package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;

/* JADX INFO: loaded from: classes7.dex */
class H5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String f35051a = "ironbeast";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final String f35052b = "outcome";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f35053c = 4;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f35054d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int f35055e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final int f35056f = 0;

    H5() {
    }

    static AbstractC3457e a(String str, int i10) {
        if (f35051a.equals(str)) {
            return new C3519ha(i10);
        }
        if (f35052b.equals(str)) {
            return new Rc(i10);
        }
        if (i10 == 2) {
            return new C3519ha(i10);
        }
        if (i10 == 3) {
            return new Rc(i10);
        }
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.NATIVE, "EventsFormatterFactory failed to instantiate a formatter (type: " + str + ", adUnit: " + i10 + ")", 2);
        return null;
    }
}
