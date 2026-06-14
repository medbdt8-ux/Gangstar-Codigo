package com.tapjoy.internal;

import androidx.core.app.NotificationCompat;
import com.tapjoy.TJAppInfo;
import com.tapjoy.TJTracking;
import com.tapjoy.TJVerifier;
import com.tapjoy.TapjoyConstants;
import com.tapjoy.TapjoyLog;
import com.tapjoy.TapjoyPluginAPI;
import com.tapjoy.TapjoyRevision;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f53331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Boolean f53332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f53333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Long f53334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f53335e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f53336f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f53337g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f53338h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f53339i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f53340j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final i1 f53341k;

    public h1(long j10) {
        i1 session = new i1();
        Intrinsics.checkNotNullParameter(session, "session");
        this.f53331a = null;
        this.f53332b = null;
        this.f53334d = null;
        this.f53335e = null;
        this.f53336f = null;
        this.f53337g = null;
        this.f53338h = null;
        this.f53339i = null;
        this.f53340j = null;
        this.f53341k = session;
        this.f53333c = NotificationCompat.CATEGORY_EVENT;
        this.f53332b = Boolean.valueOf(TapjoyLog.INSTANCE.isLoggingEnabled());
        this.f53334d = Long.valueOf(TJAppInfo.INSTANCE.getInstallTime());
        this.f53335e = TapjoyPluginAPI.getPlugin();
        TJTracking tJTracking = TJTracking.INSTANCE;
        this.f53336f = tJTracking.getTestID();
        this.f53337g = tJTracking.getInstallID();
        this.f53338h = "14.5.0";
        this.f53339i = TapjoyRevision.GIT_REVISION;
        this.f53340j = TapjoyConstants.TJC_BRIDGE_VERSION_NUMBER;
        this.f53331a = TJVerifier.INSTANCE.getVerifier(j10);
    }
}
