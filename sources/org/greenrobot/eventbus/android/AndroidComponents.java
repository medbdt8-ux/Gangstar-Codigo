package org.greenrobot.eventbus.android;

import org.greenrobot.eventbus.Logger;
import rd.a;

/* JADX INFO: loaded from: classes10.dex */
public abstract class AndroidComponents {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AndroidComponents f81373c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Logger f81374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f81375b;

    static {
        f81373c = AndroidDependenciesDetector.isAndroidSDKAvailable() ? AndroidDependenciesDetector.instantiateAndroidComponents() : null;
    }

    public AndroidComponents(Logger logger, a aVar) {
        this.f81374a = logger;
        this.f81375b = aVar;
    }

    public static boolean areAvailable() {
        return f81373c != null;
    }

    public static AndroidComponents get() {
        return f81373c;
    }
}
