package com.tiktok.appevents;

import com.tiktok.TikTokBusinessSdk;
import com.tiktok.util.TTUtil;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
class TTAppEventsQueue {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f53633a = "com.tiktok.appevents.TTAppEventsQueue";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static List f53634b = new ArrayList();

    private static void a() {
        boolean z10 = TikTokBusinessSdk.f53544c;
    }

    public static synchronized void addEvent(TTAppEvent tTAppEvent) {
        TTUtil.checkThread(f53633a);
        f53634b.add(tTAppEvent);
        a();
    }

    public static synchronized void clearAll() {
        TTUtil.checkThread(f53633a);
        f53634b = new ArrayList();
        a();
    }

    public static synchronized List<TTAppEvent> exportAllEvents() {
        List<TTAppEvent> list;
        list = f53634b;
        f53634b = new ArrayList();
        a();
        return list;
    }

    public static synchronized int size() {
        return f53634b.size();
    }
}
