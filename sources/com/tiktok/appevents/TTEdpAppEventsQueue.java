package com.tiktok.appevents;

import com.tiktok.TikTokBusinessSdk;
import com.tiktok.util.TTUtil;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
class TTEdpAppEventsQueue {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f53637a = "com.tiktok.appevents.TTEdpAppEventsQueue";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static List f53638b = new ArrayList();

    private static void a() {
        boolean z10 = TikTokBusinessSdk.f53544c;
    }

    public static synchronized void addEvent(TTAppEvent tTAppEvent) {
        TTUtil.checkThread(f53637a);
        f53638b.add(tTAppEvent);
        a();
    }

    public static synchronized void clearAll() {
        try {
            TTUtil.checkThread(f53637a);
            f53638b = new ArrayList();
            a();
        } catch (Throwable unused) {
        }
    }

    public static synchronized List<TTAppEvent> exportAllEvents() {
        List<TTAppEvent> list;
        list = f53638b;
        f53638b = new ArrayList();
        a();
        return list;
    }

    public static synchronized int size() {
        return f53638b.size();
    }
}
