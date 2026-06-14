package com.helpshift.notification;

import com.helpshift.log.HSLogger;
import com.helpshift.util.Utils;
import d4.y;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes7.dex */
public class v {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final r4.c f31141d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p4.c f31142e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.helpshift.user.s f31143f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final y f31144g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final e4.e f31145h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f31138a = 21600000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f31139b = 60000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f31140c = 300000;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ConcurrentHashMap f31146i = new ConcurrentHashMap();

    public v(r4.c cVar, p4.c cVar2, com.helpshift.user.s sVar, y yVar, e4.e eVar) {
        this.f31141d = cVar;
        this.f31142e = cVar2;
        this.f31143f = sVar;
        this.f31144g = yVar;
        this.f31145h = eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(String str) {
        try {
            try {
                if (!this.f31146i.containsKey(str)) {
                    this.f31146i.put(str, new AtomicBoolean(false));
                }
                ((AtomicBoolean) this.f31146i.get(str)).compareAndSet(false, true);
                int iExecute = this.f31142e.execute("sdkx_request_unread_message_count", str, false);
                boolean z10 = iExecute >= 200 && iExecute < 300;
                HashMap map = new HashMap();
                map.put("count", Integer.valueOf(this.f31143f.getUnreadNotificationCount()));
                map.put("fromCache", Boolean.valueOf(!z10));
                this.f31144g.sendEvent("receivedUnreadMessageCount", map);
            } catch (Exception e10) {
                HSLogger.e("rqUnrdCntHdlr", "Error in fetching unread count from remote", e10);
            }
            ((AtomicBoolean) this.f31146i.get(str)).set(false);
        } catch (Throwable th) {
            ((AtomicBoolean) this.f31146i.get(str)).set(false);
            throw th;
        }
    }

    public void handleLocalCacheRequest() {
        HSLogger.d("rqUnrdCntHdlr", "Serving count from local cache.");
        HashMap map = new HashMap();
        map.put("count", Integer.valueOf(Math.max(this.f31143f.getUnreadNotificationCount(), this.f31143f.getPushUnreadNotificationCount())));
        map.put("fromCache", Boolean.TRUE);
        this.f31144g.sendEvent("receivedUnreadMessageCount", map);
    }

    public synchronized void handleRemoteRequest(final String str) {
        if (this.f31146i.containsKey(str) && ((AtomicBoolean) this.f31146i.get(str)).get()) {
            HSLogger.d("rqUnrdCntHdlr", "Call already in progress for user " + Utils.getMaskedString(str));
            return;
        }
        if (!this.f31143f.isRequestUnreadMessageCountAllowed(str).booleanValue()) {
            HSLogger.d("rqUnrdCntHdlr", "requestUnreadMessageCount call not allowed for the user " + Utils.getMaskedString(str));
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long lastRequestUnreadCountApiAccess = this.f31141d.getLastRequestUnreadCountApiAccess();
        boolean zShouldPoll = this.f31143f.shouldPoll();
        int iMin = Math.min(zShouldPoll ? this.f31143f.getActiveRemoteFetchInterval() : this.f31143f.getPassiveRemoteFetchInterval(), 21600000);
        if (iMin <= 0) {
            iMin = zShouldPoll ? 60000 : 300000;
        }
        if (lastRequestUnreadCountApiAccess != 0 && jCurrentTimeMillis - lastRequestUnreadCountApiAccess < iMin) {
            handleLocalCacheRequest();
            return;
        }
        this.f31141d.setLastRequestUnreadCountApiAccess(jCurrentTimeMillis);
        HSLogger.d("rqUnrdCntHdlr", "Fetching unread count from remote.");
        this.f31145h.getNetworkService().submit(new Runnable() { // from class: com.helpshift.notification.u
            @Override // java.lang.Runnable
            public final void run() {
                this.f31136a.b(str);
            }
        });
    }
}
