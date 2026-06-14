package com.mbridge.msdk.videocommon;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ConcurrentHashMap<String, C0583a> f47022a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ConcurrentHashMap<String, C0583a> f47023b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static ConcurrentHashMap<String, C0583a> f47024c = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static ConcurrentHashMap<String, C0583a> f47025d = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static ConcurrentHashMap<String, C0583a> f47026e = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static ConcurrentHashMap<String, C0583a> f47027f = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static ConcurrentHashMap<String, C0583a> f47028g = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static ConcurrentHashMap<String, C0583a> f47029h = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static ConcurrentHashMap<String, C0583a> f47030i = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static ConcurrentHashMap<String, C0583a> f47031j = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.mbridge.msdk.videocommon.a$a, reason: collision with other inner class name */
    public static class C0583a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WindVaneWebView f47032a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f47033b;

        public void a(WindVaneWebView windVaneWebView) {
            this.f47032a = windVaneWebView;
        }

        public WindVaneWebView b() {
            return this.f47032a;
        }

        public boolean c() {
            return this.f47033b;
        }

        public void a(String str) {
            WindVaneWebView windVaneWebView = this.f47032a;
            if (windVaneWebView != null) {
                windVaneWebView.setTag(str);
            }
        }

        public String a() {
            WindVaneWebView windVaneWebView = this.f47032a;
            if (windVaneWebView != null) {
                return (String) windVaneWebView.getTag();
            }
            return "";
        }

        public void a(boolean z10) {
            this.f47033b = z10;
        }
    }

    public static void a(String str, C0583a c0583a, boolean z10, boolean z11) {
        if (z10) {
            if (z11) {
                f47029h.put(str, c0583a);
                return;
            } else {
                f47028g.put(str, c0583a);
                return;
            }
        }
        if (z11) {
            f47031j.put(str, c0583a);
        } else {
            f47030i.put(str, c0583a);
        }
    }

    public static C0583a b(String str) {
        if (f47028g.containsKey(str)) {
            return f47028g.get(str);
        }
        if (f47029h.containsKey(str)) {
            return f47029h.get(str);
        }
        if (f47030i.containsKey(str)) {
            return f47030i.get(str);
        }
        if (f47031j.containsKey(str)) {
            return f47031j.get(str);
        }
        return null;
    }

    public static void c(String str) {
        for (Map.Entry<String, C0583a> entry : f47028g.entrySet()) {
            if (entry.getKey().contains(str)) {
                f47028g.remove(entry.getKey());
            }
        }
    }

    public static void d(String str) {
        for (Map.Entry<String, C0583a> entry : f47029h.entrySet()) {
            if (entry.getKey().contains(str)) {
                f47029h.remove(entry.getKey());
            }
        }
    }

    public static void e(String str) {
        if (f47028g.containsKey(str)) {
            f47028g.remove(str);
        }
        if (f47030i.containsKey(str)) {
            f47030i.remove(str);
        }
        if (f47029h.containsKey(str)) {
            f47029h.remove(str);
        }
        if (f47031j.containsKey(str)) {
            f47031j.remove(str);
        }
    }

    public static void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : f47028g.keySet()) {
                if (!TextUtils.isEmpty(str2) && str2.startsWith(str)) {
                    f47028g.remove(str2);
                }
            }
        } else {
            f47028g.clear();
        }
        f47029h.clear();
    }

    public static void b(int i10, CampaignEx campaignEx) {
        if (campaignEx == null) {
            return;
        }
        try {
            String requestIdNotice = campaignEx.getRequestIdNotice();
            if (i10 == 288) {
                requestIdNotice = campaignEx.getKeyIaUrl();
            }
            if (i10 == 94) {
                if (campaignEx.isBidCampaign()) {
                    ConcurrentHashMap<String, C0583a> concurrentHashMap = f47023b;
                    if (concurrentHashMap != null) {
                        concurrentHashMap.remove(requestIdNotice);
                        return;
                    }
                    return;
                }
                ConcurrentHashMap<String, C0583a> concurrentHashMap2 = f47026e;
                if (concurrentHashMap2 != null) {
                    concurrentHashMap2.remove(requestIdNotice);
                    return;
                }
                return;
            }
            if (i10 != 287) {
                if (i10 != 288) {
                    ConcurrentHashMap<String, C0583a> concurrentHashMap3 = f47022a;
                    if (concurrentHashMap3 != null) {
                        concurrentHashMap3.remove(requestIdNotice);
                        return;
                    }
                    return;
                }
                ConcurrentHashMap<String, C0583a> concurrentHashMap4 = f47025d;
                if (concurrentHashMap4 != null) {
                    concurrentHashMap4.remove(requestIdNotice);
                    return;
                }
                return;
            }
            if (campaignEx.isBidCampaign()) {
                ConcurrentHashMap<String, C0583a> concurrentHashMap5 = f47024c;
                if (concurrentHashMap5 != null) {
                    concurrentHashMap5.remove(requestIdNotice);
                    return;
                }
                return;
            }
            ConcurrentHashMap<String, C0583a> concurrentHashMap6 = f47027f;
            if (concurrentHashMap6 != null) {
                concurrentHashMap6.remove(requestIdNotice);
            }
        } catch (Exception e10) {
            if (MBridgeConstans.DEBUG) {
                e10.printStackTrace();
            }
        }
    }

    public static void a() {
        f47030i.clear();
        f47031j.clear();
    }

    public static C0583a a(int i10, CampaignEx campaignEx) {
        if (campaignEx == null) {
            return null;
        }
        try {
            String requestIdNotice = campaignEx.getRequestIdNotice();
            if (i10 == 288) {
                requestIdNotice = campaignEx.getKeyIaUrl();
            }
            if (i10 != 94) {
                if (i10 != 287) {
                    if (i10 != 288) {
                        ConcurrentHashMap<String, C0583a> concurrentHashMap = f47022a;
                        if (concurrentHashMap != null && concurrentHashMap.size() > 0) {
                            return f47022a.get(requestIdNotice);
                        }
                    } else {
                        ConcurrentHashMap<String, C0583a> concurrentHashMap2 = f47025d;
                        if (concurrentHashMap2 != null && concurrentHashMap2.size() > 0) {
                            return f47025d.get(requestIdNotice);
                        }
                    }
                } else if (campaignEx.isBidCampaign()) {
                    ConcurrentHashMap<String, C0583a> concurrentHashMap3 = f47024c;
                    if (concurrentHashMap3 != null && concurrentHashMap3.size() > 0) {
                        return f47024c.get(requestIdNotice);
                    }
                } else {
                    ConcurrentHashMap<String, C0583a> concurrentHashMap4 = f47027f;
                    if (concurrentHashMap4 != null && concurrentHashMap4.size() > 0) {
                        return f47027f.get(requestIdNotice);
                    }
                }
            } else if (campaignEx.isBidCampaign()) {
                ConcurrentHashMap<String, C0583a> concurrentHashMap5 = f47023b;
                if (concurrentHashMap5 != null && concurrentHashMap5.size() > 0) {
                    return f47023b.get(requestIdNotice);
                }
            } else {
                ConcurrentHashMap<String, C0583a> concurrentHashMap6 = f47026e;
                if (concurrentHashMap6 != null && concurrentHashMap6.size() > 0) {
                    return f47026e.get(requestIdNotice);
                }
            }
        } catch (Exception e10) {
            if (MBridgeConstans.DEBUG) {
                e10.printStackTrace();
            }
        }
        return null;
    }

    public static void b(int i10, String str, C0583a c0583a) {
        try {
            if (i10 == 94) {
                if (f47026e == null) {
                    f47026e = new ConcurrentHashMap<>();
                }
                f47026e.put(str, c0583a);
            } else if (i10 == 287) {
                if (f47027f == null) {
                    f47027f = new ConcurrentHashMap<>();
                }
                f47027f.put(str, c0583a);
            } else if (i10 != 288) {
                if (f47022a == null) {
                    f47022a = new ConcurrentHashMap<>();
                }
                f47022a.put(str, c0583a);
            } else {
                if (f47025d == null) {
                    f47025d = new ConcurrentHashMap<>();
                }
                f47025d.put(str, c0583a);
            }
        } catch (Exception e10) {
            if (MBridgeConstans.DEBUG) {
                e10.printStackTrace();
            }
        }
    }

    public static void a(int i10, String str, C0583a c0583a) {
        try {
            if (i10 == 94) {
                if (f47023b == null) {
                    f47023b = new ConcurrentHashMap<>();
                }
                f47023b.put(str, c0583a);
            } else {
                if (i10 != 287) {
                    return;
                }
                if (f47024c == null) {
                    f47024c = new ConcurrentHashMap<>();
                }
                f47024c.put(str, c0583a);
            }
        } catch (Exception e10) {
            if (MBridgeConstans.DEBUG) {
                e10.printStackTrace();
            }
        }
    }
}
