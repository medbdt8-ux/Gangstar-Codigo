package com.helpshift.core;

import a4.e;
import a4.f;
import android.content.Context;
import android.util.Log;
import androidx.work.WorkRequest;
import com.helpshift.network.j;
import com.helpshift.network.n;
import com.helpshift.notification.m;
import com.helpshift.notification.o;
import com.helpshift.notification.r;
import com.helpshift.notification.v;
import com.helpshift.user.s;
import com.helpshift.util.SdkURLs;
import com.helpshift.util.Utils;
import d4.y;
import e4.g;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import m4.d;
import p4.h;
import r4.a;
import r4.b;
import u4.c;

/* JADX INFO: loaded from: classes7.dex */
public class HSContext {
    private static HSContext E;
    private static final HashMap F = new HashMap();
    public static AtomicBoolean G = new AtomicBoolean(false);
    private final d A;
    private c B;
    private a C;
    public final Context D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f30952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f30953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f30954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f30955d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f30956e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f30957f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private f4.a f30958g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private s f30959h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private j f30960i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private o f30961j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.helpshift.notification.a f30962k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private com.helpshift.proactive.a f30963l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private f f30964m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private e f30965n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private c4.d f30966o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private c4.d f30967p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private r f30968q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private c4.c f30969r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final r4.c f30970s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private b f30971t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final e4.e f30972u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private y f30973v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private o4.a f30974w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private p4.a f30975x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private f4.b f30976y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private v f30977z;

    public HSContext(Context context) {
        this.D = context;
        r4.c cVar = new r4.c(new r4.e(context, "__hs_lite_sdk_store", 0));
        this.f30970s = cVar;
        this.f30972u = new e4.e(new g(Executors.newFixedThreadPool(2)), new g(Executors.newSingleThreadExecutor()), new e4.f());
        this.A = new d(context, cVar);
    }

    private c4.d b(r4.e eVar, c4.e eVar2, String str, String str2, String str3) {
        return new c4.d(eVar, new com.helpshift.network.d(new n()), eVar2, this.D.getCacheDir().getAbsolutePath(), str, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean c() {
        return this.f30959h.scheduleAttributeDataSyncPoller();
    }

    public static HSContext getInstance() {
        return E;
    }

    public static synchronized void initInstance(Context context) {
        if (E == null) {
            E = new HSContext(context);
        }
    }

    public static boolean verifyInstall() {
        if (G.get()) {
            return true;
        }
        Log.e("HSContext", "Helpshift install() is not called or has failed. Not logging errors since the app is not in DEBUG build.");
        return false;
    }

    public void clearHSActivityHandler(Integer num) {
        if (this.f30956e) {
            return;
        }
        F.remove(num);
    }

    public void closeHSActivities() {
        this.f30956e = true;
        Iterator it = F.entrySet().iterator();
        while (it.hasNext()) {
            y3.a aVar = (y3.a) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
            if (aVar != null) {
                aVar.closeActivity();
            }
        }
        F.clear();
        this.f30956e = false;
    }

    public e getAnalyticsEventDM() {
        return this.f30965n;
    }

    public a getAssetStore() {
        return this.C;
    }

    public c4.d getChatResourceCacheManager() {
        if (this.f30966o == null) {
            this.f30966o = b(new r4.e(this.D, "__hs_chat_resource_cache", 0), new c4.a(), SdkURLs.f31280b, "chat_cacheURLs", "webchat");
        }
        return this.f30966o;
    }

    public f4.a getConfigManager() {
        return this.f30958g;
    }

    public p4.a getConversationPoller() {
        return this.f30975x;
    }

    public o4.a getDevice() {
        return this.f30974w;
    }

    public b getGenericDataManager() {
        return this.f30971t;
    }

    public c4.c getHelpcenterCacheEvictionManager() {
        if (this.f30969r == null) {
            this.f30969r = new c4.c(this.f30970s, this.D.getCacheDir().getAbsolutePath(), "helpcenter");
        }
        return this.f30969r;
    }

    public c4.d getHelpcenterResourceCacheManager() {
        if (this.f30967p == null) {
            this.f30967p = b(new r4.e(this.D, "__hs_helpcenter_resource_cache", 0), new c4.b(), SdkURLs.f31281c, "helpcenter_cacheURLs", "helpcenter");
        }
        return this.f30967p;
    }

    public c getHsConnectivityManager() {
        return this.B;
    }

    public y getHsEventProxy() {
        return this.f30973v;
    }

    public e4.e getHsThreadingService() {
        return this.f30972u;
    }

    public com.helpshift.proactive.a getInAppViewManager() {
        return this.f30963l;
    }

    public f4.b getJsGenerator() {
        return this.f30976y;
    }

    public d getNativeToSdkxMigrator() {
        return this.A;
    }

    public com.helpshift.notification.a getNotificationManager() {
        return this.f30962k;
    }

    public r getNotificationResourceCacheManager() {
        if (this.f30968q == null) {
            this.f30968q = new r(new com.helpshift.network.d(new n()), this.D.getCacheDir().getAbsolutePath(), this.f30972u);
        }
        return this.f30968q;
    }

    public r4.c getPersistentStorage() {
        return this.f30970s;
    }

    public o getPushTokenManager() {
        return this.f30961j;
    }

    public v getRequestUnreadMessageCountHandler() {
        return this.f30977z;
    }

    public s getUserManager() {
        return this.f30959h;
    }

    public f getWebchatAnalyticsManager() {
        return this.f30964m;
    }

    public void initialiseComponents(Context context) {
        Utils.setScheduledExecutorService(Executors.newSingleThreadScheduledExecutor());
        this.f30974w = new g4.a(context, this.f30970s);
        this.f30963l = new com.helpshift.proactive.a(this.f30970s);
        this.f30971t = new b(this.f30970s);
        this.f30960i = new com.helpshift.network.f();
        this.f30964m = new f(this.f30970s, this.f30974w);
        y yVar = new y(this.f30972u);
        this.f30973v = yVar;
        this.f30961j = new o(this.f30974w, this.f30970s, this.f30972u, yVar, this.f30960i, this.f30971t);
        s sVar = new s(this.f30970s, this.f30961j, this.f30971t, this.f30972u, this.f30960i, this.f30974w, this.f30973v, this.f30964m);
        this.f30959h = sVar;
        m mVar = new m(context, this.f30974w, sVar, this.f30970s, this.f30972u, this.f30963l);
        this.f30962k = mVar;
        this.f30959h.setNotificationEventsProxy(mVar);
        f4.a aVar = new f4.a(this.f30970s, this.f30964m, this.f30974w, this.f30959h);
        this.f30958g = aVar;
        this.f30962k.setConfigManager(aVar);
        p4.c cVar = new p4.c(this.f30974w, this.f30970s, this.f30971t, this.f30959h, this.f30962k, this.f30960i, this.f30973v);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new e4.a("notif_poller"));
        p4.a aVar2 = new p4.a(new p4.f(cVar, this.f30959h, new p4.b(5000, 60000), scheduledThreadPoolExecutor), this.f30959h);
        this.f30975x = aVar2;
        this.f30959h.setConversationPoller(aVar2);
        this.f30959h.setIdentityDataSyncPoller(new h(new p4.d() { // from class: g4.b
            @Override // p4.d
            public final boolean execute() {
                return this.f54842a.c();
            }
        }, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, "identityDataSyncPoller", new ScheduledThreadPoolExecutor(1, new e4.a("usrmngr_datasync_poller"))));
        this.f30959h.setFetchNotificationUpdateFunction(cVar);
        e eVar = new e(this.f30974w, this.f30959h, this.f30970s, this.f30964m, this.f30972u, this.f30960i);
        this.f30965n = eVar;
        this.f30962k.setAnalyticsEventDM(eVar);
        this.f30962k.setResourceCacheManager(getNotificationResourceCacheManager());
        this.f30976y = new f4.b(this.f30958g);
        this.f30977z = new v(this.f30970s, cVar, this.f30959h, this.f30973v, this.f30972u);
        this.C = new a(this.f30974w);
        this.B = new c();
    }

    public boolean isAppInBackground() {
        return this.f30957f;
    }

    public boolean isIsWebchatOpenedFromHelpcenter() {
        return this.f30954c;
    }

    public boolean isSDKLoggingEnabled() {
        return this.f30955d;
    }

    public boolean isSdkOpen() {
        return this.f30953b;
    }

    public boolean isWebchatUIOpen() {
        return this.f30952a;
    }

    public void sendMigrationFailureLogs() {
        new m4.b(new r4.e(this.D, "__hs_migration_prefs", 0), this.f30960i, this.f30970s, this.f30974w, this.f30972u).sendMigrationFailureLogs();
    }

    public void setAppBackgroundStatus(boolean z10) {
        this.f30957f = z10;
    }

    public void setHSActivityHandler(Integer num, y3.a aVar) {
        HashMap map = F;
        if (map.containsKey(num)) {
            return;
        }
        map.put(num, new WeakReference(aVar));
    }

    public void setIsWebchatOpenedFromHelpcenter(boolean z10) {
        this.f30954c = z10;
    }

    public void setSDKLoggingEnabled(boolean z10) {
        this.f30955d = z10;
    }

    public void setSdkIsOpen(boolean z10) {
        this.f30953b = z10;
    }

    public void setWebchatUIIsOpen(boolean z10) {
        this.f30952a = z10;
    }
}
