package com.bykv.vk.openvk.preload.geckox;

import android.content.Context;
import android.text.TextUtils;
import com.bykv.vk.openvk.preload.geckox.net.INetWork;
import com.bykv.vk.openvk.preload.geckox.statistic.IStatisticMonitor;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static IThreadPoolCallback f11341r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static ThreadPoolExecutor f11342s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f11343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bykv.vk.openvk.preload.geckox.a.a.c f11344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final IStatisticMonitor f11345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final INetWork f11346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<String> f11347e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<String> f11348f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.bykv.vk.openvk.preload.geckox.a.a.a f11349g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Long f11350h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f11351i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f11352j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f11353k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f11354l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f11355m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final File f11356n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f11357o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final long f11358p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private JSONObject f11359q;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private INetWork f11360a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<String> f11361b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List<String> f11362c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Context f11363d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private com.bykv.vk.openvk.preload.geckox.a.a.c f11364e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private IStatisticMonitor f11365f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f11366g = true;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private com.bykv.vk.openvk.preload.geckox.a.a.a f11367h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Long f11368i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f11369j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private String f11370k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private String f11371l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private File f11372m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private String f11373n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private String f11374o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private long f11375p;

        public a(Context context) {
            this.f11363d = context.getApplicationContext();
        }

        public final a a(String... strArr) {
            this.f11362c = Arrays.asList(strArr);
            return this;
        }

        public final a b(String... strArr) {
            this.f11361b = Arrays.asList(strArr);
            return this;
        }

        public final a c(String str) {
            this.f11371l = str;
            return this;
        }

        public final a a(INetWork iNetWork) {
            this.f11360a = iNetWork;
            return this;
        }

        public final a b() {
            this.f11368i = 38L;
            return this;
        }

        public final a a(long j10) {
            this.f11375p = j10;
            return this;
        }

        public final a b(String str) {
            this.f11370k = str;
            return this;
        }

        public final a a(IStatisticMonitor iStatisticMonitor) {
            this.f11365f = iStatisticMonitor;
            return this;
        }

        public final a a() {
            this.f11366g = false;
            return this;
        }

        public final a a(com.bykv.vk.openvk.preload.geckox.a.a.a aVar) {
            this.f11367h = aVar;
            return this;
        }

        public final a a(String str) {
            this.f11369j = str;
            return this;
        }

        public final a a(File file) {
            this.f11372m = file;
            return this;
        }
    }

    /* synthetic */ b(a aVar, byte b10) {
        this(aVar);
    }

    public static Executor g() {
        return t();
    }

    public static Executor h() {
        return t();
    }

    public static ExecutorService t() {
        IThreadPoolCallback iThreadPoolCallback = f11341r;
        ExecutorService threadPool = iThreadPoolCallback != null ? iThreadPoolCallback.getThreadPool() : null;
        if (threadPool != null) {
            return threadPool;
        }
        if (f11342s == null) {
            synchronized (b.class) {
                try {
                    if (f11342s == null) {
                        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 2, 20L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                        f11342s = threadPoolExecutor;
                        threadPoolExecutor.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f11342s;
    }

    public final Context a() {
        return this.f11343a;
    }

    public final com.bykv.vk.openvk.preload.geckox.a.a.a b() {
        return this.f11349g;
    }

    public final boolean c() {
        return this.f11357o;
    }

    public final List<String> d() {
        return this.f11348f;
    }

    public final List<String> e() {
        return this.f11347e;
    }

    public final JSONObject f() {
        return this.f11359q;
    }

    public final INetWork i() {
        return this.f11346d;
    }

    public final String j() {
        return this.f11353k;
    }

    public final long k() {
        return this.f11350h.longValue();
    }

    public final String l() {
        return this.f11355m;
    }

    public final String m() {
        return this.f11354l;
    }

    public final File n() {
        return this.f11356n;
    }

    public final String o() {
        return this.f11351i;
    }

    public final com.bykv.vk.openvk.preload.geckox.a.a.c p() {
        return this.f11344b;
    }

    public final IStatisticMonitor q() {
        return this.f11345c;
    }

    public final String r() {
        return this.f11352j;
    }

    public final long s() {
        return this.f11358p;
    }

    private b(a aVar) {
        Context context = aVar.f11363d;
        this.f11343a = context;
        if (context == null) {
            throw new IllegalArgumentException("context == null");
        }
        List<String> list = aVar.f11361b;
        this.f11347e = list;
        this.f11348f = aVar.f11362c;
        this.f11344b = aVar.f11364e;
        this.f11349g = aVar.f11367h;
        Long l10 = aVar.f11368i;
        this.f11350h = l10;
        if (TextUtils.isEmpty(aVar.f11369j)) {
            this.f11351i = com.bykv.vk.openvk.preload.geckox.utils.a.a(context);
        } else {
            this.f11351i = aVar.f11369j;
        }
        String str = aVar.f11370k;
        this.f11352j = str;
        this.f11354l = aVar.f11373n;
        this.f11355m = aVar.f11374o;
        this.f11358p = aVar.f11375p;
        if (aVar.f11372m == null) {
            this.f11356n = new File(context.getFilesDir(), "gecko_offline_res_x");
        } else {
            this.f11356n = aVar.f11372m;
        }
        String str2 = aVar.f11371l;
        this.f11353k = str2;
        if (TextUtils.isEmpty(str2)) {
            throw new IllegalArgumentException("host == null");
        }
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("access key empty");
        }
        if (l10 == null) {
            throw new IllegalArgumentException("appId == null");
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("deviceId key empty");
        }
        this.f11346d = aVar.f11360a;
        this.f11345c = aVar.f11365f;
        this.f11357o = aVar.f11366g;
    }

    public final void a(JSONObject jSONObject) {
        this.f11359q = jSONObject;
    }

    public static void a(IThreadPoolCallback iThreadPoolCallback) {
        f11341r = iThreadPoolCallback;
    }
}
