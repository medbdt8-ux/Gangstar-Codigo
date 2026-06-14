package com.bytedance.sdk.component;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.RequiresApi;
import com.facebook.internal.security.CertificateUtil;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public class qdl {
    private static ArrayMap<File, qdl> exu = null;

    @GuardedBy("TTPropHelper.class")
    private static ArrayMap<String, File> fs = null;
    protected static InterfaceC0201qdl qdl = null;

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    private static boolean f12287ud = false;

    @GuardedBy("this")
    private long jpc;
    private final Object lnr;
    private final Object mml;
    private volatile boolean mo;

    @GuardedBy("mLoadLock")
    private Properties mzz;
    private final File rq;
    private final File to;

    @GuardedBy("mWriteLock")
    private long tvp;

    /* JADX INFO: renamed from: wd, reason: collision with root package name */
    @GuardedBy("mLoadLock")
    private int f12288wd;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.qdl$qdl, reason: collision with other inner class name */
    public interface InterfaceC0201qdl {
        ExecutorService getExecutorService();

        HandlerThread getSafeHandlerThread(String str, int i10);
    }

    private static class ud {
        final CountDownLatch lnr;

        @GuardedBy("mWritingToDiskLock")
        volatile boolean mml;
        boolean mzz;
        final long qdl;

        /* JADX INFO: renamed from: ud, reason: collision with root package name */
        final Properties f12291ud;

        void qdl(boolean z10, boolean z11) {
            this.mzz = z10;
            this.mml = z11;
            this.lnr.countDown();
        }

        private ud(long j10, Properties properties) {
            this.lnr = new CountDownLatch(1);
            this.mml = false;
            this.mzz = false;
            this.qdl = j10;
            this.f12291ud = properties;
        }
    }

    private qdl(File file) {
        Object obj = new Object();
        this.lnr = obj;
        this.mml = new Object();
        this.mzz = new Properties();
        this.mo = false;
        this.f12288wd = 0;
        this.to = file;
        this.rq = qdl(file);
        synchronized (obj) {
            this.mo = false;
        }
        InterfaceC0201qdl interfaceC0201qdl = qdl;
        if (interfaceC0201qdl == null || interfaceC0201qdl.getExecutorService() == null) {
            new Thread("TTPropHelper") { // from class: com.bytedance.sdk.component.qdl.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    qdl.this.qdl();
                }
            }.start();
        } else {
            qdl.getExecutorService().execute(new Runnable() { // from class: com.bytedance.sdk.component.qdl.2
                @Override // java.lang.Runnable
                public void run() {
                    qdl.this.qdl();
                }
            });
        }
    }

    static /* synthetic */ long mo(qdl qdlVar) {
        long j10 = qdlVar.jpc;
        qdlVar.jpc = 1 + j10;
        return j10;
    }

    static /* synthetic */ int mzz(qdl qdlVar) {
        int i10 = qdlVar.f12288wd;
        qdlVar.f12288wd = i10 + 1;
        return i10;
    }

    static /* synthetic */ int tvp(qdl qdlVar) {
        int i10 = qdlVar.f12288wd;
        qdlVar.f12288wd = i10 - 1;
        return i10;
    }

    private void mml() {
        while (!this.mo) {
            try {
                this.lnr.wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public lnr ud() {
        return new lnr();
    }

    public class lnr implements SharedPreferences.Editor {

        /* JADX INFO: renamed from: ud, reason: collision with root package name */
        private final Object f12290ud = new Object();

        @GuardedBy("mEditorLock")
        private final Map<String, Object> lnr = new HashMap();

        @GuardedBy("mEditorLock")
        private boolean mml = false;

        public lnr() {
        }

        private ud ud() {
            Properties properties;
            long j10;
            Object obj;
            boolean z10;
            synchronized (qdl.this.lnr) {
                try {
                    if (qdl.this.f12288wd > 0) {
                        Properties properties2 = new Properties();
                        properties2.putAll(qdl.this.mzz);
                        qdl.this.mzz = properties2;
                    }
                    properties = qdl.this.mzz;
                    qdl.mzz(qdl.this);
                    synchronized (this.f12290ud) {
                        try {
                            boolean z11 = false;
                            if (this.mml) {
                                if (properties.isEmpty()) {
                                    z10 = false;
                                } else {
                                    properties.clear();
                                    z10 = true;
                                }
                                this.mml = false;
                                z11 = z10;
                            }
                            for (Map.Entry<String, Object> entry : this.lnr.entrySet()) {
                                String key = entry.getKey();
                                Object value = entry.getValue();
                                if (value == this || value == null) {
                                    if (properties.containsKey(key)) {
                                        properties.remove(key);
                                        z11 = true;
                                    }
                                } else if (!properties.containsKey(key) || (obj = properties.get(key)) == null || !obj.equals(String.valueOf(value))) {
                                    properties.put(key, String.valueOf(value));
                                    z11 = true;
                                }
                            }
                            this.lnr.clear();
                            if (z11) {
                                qdl.mo(qdl.this);
                            }
                            j10 = qdl.this.jpc;
                        } finally {
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return new ud(j10, properties);
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            qdl.this.qdl(ud(), false);
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            long jCurrentTimeMillis = qdl.f12287ud ? System.currentTimeMillis() : 0L;
            ud udVarUd = ud();
            qdl.this.qdl(udVarUd, true);
            try {
                udVarUd.lnr.await();
                if (qdl.f12287ud) {
                    Log.d("TTPropHelper", qdl.this.to.getName() + CertificateUtil.DELIMITER + udVarUd.qdl + " committed after " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
                }
                return udVarUd.mml;
            } catch (InterruptedException unused) {
                if (!qdl.f12287ud) {
                    return false;
                }
                Log.d("TTPropHelper", qdl.this.to.getName() + CertificateUtil.DELIMITER + udVarUd.qdl + " committed after " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
                return false;
            } catch (Throwable th) {
                if (qdl.f12287ud) {
                    Log.d("TTPropHelper", qdl.this.to.getName() + CertificateUtil.DELIMITER + udVarUd.qdl + " committed after " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
                }
                throw th;
            }
        }

        @Override // android.content.SharedPreferences.Editor
        public /* synthetic */ SharedPreferences.Editor putStringSet(String str, Set set) {
            return qdl(str, (Set<String>) set);
        }

        public lnr qdl(String str, Set<String> set) {
            synchronized (this.f12290ud) {
                this.lnr.put(str, set == null ? null : new HashSet(set));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: qdl, reason: merged with bridge method [inline-methods] */
        public lnr putInt(String str, int i10) {
            synchronized (this.f12290ud) {
                this.lnr.put(str, Integer.valueOf(i10));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: qdl, reason: merged with bridge method [inline-methods] */
        public lnr putLong(String str, long j10) {
            synchronized (this.f12290ud) {
                this.lnr.put(str, Long.valueOf(j10));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: qdl, reason: merged with bridge method [inline-methods] */
        public lnr putFloat(String str, float f10) {
            synchronized (this.f12290ud) {
                this.lnr.put(str, Float.valueOf(f10));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: qdl, reason: merged with bridge method [inline-methods] */
        public lnr putString(String str, String str2) {
            synchronized (this.f12290ud) {
                this.lnr.put(str, str2);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: qdl, reason: merged with bridge method [inline-methods] */
        public lnr putBoolean(String str, boolean z10) {
            synchronized (this.f12290ud) {
                this.lnr.put(str, Boolean.valueOf(z10));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: qdl, reason: merged with bridge method [inline-methods] */
        public lnr remove(String str) {
            synchronized (this.f12290ud) {
                this.lnr.put(str, this);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: qdl, reason: merged with bridge method [inline-methods] */
        public lnr clear() {
            synchronized (this.f12290ud) {
                this.mml = true;
            }
            return this;
        }
    }

    public static void qdl(@NotNull InterfaceC0201qdl interfaceC0201qdl) {
        qdl = interfaceC0201qdl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0116 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0128 A[Catch: all -> 0x012d, TryCatch #9 {all -> 0x012d, blocks: (B:39:0x0090, B:40:0x0092, B:80:0x0124, B:82:0x0128, B:86:0x0131, B:88:0x013a, B:90:0x0142, B:92:0x014e, B:101:0x019a, B:102:0x019b, B:79:0x0123, B:63:0x00f6, B:64:0x00fc, B:78:0x011c, B:100:0x0199, B:99:0x0190, B:59:0x00f0, B:74:0x0116, B:95:0x018a), top: B:123:0x0090, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x013a A[Catch: all -> 0x012d, TryCatch #9 {all -> 0x012d, blocks: (B:39:0x0090, B:40:0x0092, B:80:0x0124, B:82:0x0128, B:86:0x0131, B:88:0x013a, B:90:0x0142, B:92:0x014e, B:101:0x019a, B:102:0x019b, B:79:0x0123, B:63:0x00f6, B:64:0x00fc, B:78:0x011c, B:100:0x0199, B:99:0x0190, B:59:0x00f0, B:74:0x0116, B:95:0x018a), top: B:123:0x0090, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x014e A[Catch: all -> 0x012d, TRY_LEAVE, TryCatch #9 {all -> 0x012d, blocks: (B:39:0x0090, B:40:0x0092, B:80:0x0124, B:82:0x0128, B:86:0x0131, B:88:0x013a, B:90:0x0142, B:92:0x014e, B:101:0x019a, B:102:0x019b, B:79:0x0123, B:63:0x00f6, B:64:0x00fc, B:78:0x011c, B:100:0x0199, B:99:0x0190, B:59:0x00f0, B:74:0x0116, B:95:0x018a), top: B:123:0x0090, inners: #0 }] */
    @androidx.annotation.GuardedBy("mWriteLock")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void ud(com.bytedance.sdk.component.qdl.ud r18, boolean r19) {
        /*
            Method dump skipped, instruction units count: 461
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.qdl.ud(com.bytedance.sdk.component.qdl$ud, boolean):void");
    }

    @RequiresApi(api = 19)
    public static qdl qdl(@NotNull Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            str = "tt_prop";
        }
        synchronized (qdl.class) {
            try {
                if (fs == null) {
                    fs = new ArrayMap<>();
                }
                File file = fs.get(str);
                if (file == null) {
                    file = new File(context.getFilesDir(), str);
                    fs.put(str, file);
                }
                if (exu == null) {
                    exu = new ArrayMap<>();
                }
                qdl qdlVar = exu.get(file);
                if (qdlVar != null) {
                    return qdlVar;
                }
                qdl qdlVar2 = new qdl(file);
                exu.put(file, qdlVar2);
                return qdlVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static File qdl(File file) {
        return new File(file.getPath() + ".bak");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00d2  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00a1 -> B:62:0x00bb). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void qdl() {
        /*
            Method dump skipped, instruction units count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.qdl.qdl():void");
    }

    public String qdl(String str, String str2) {
        String property;
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        synchronized (this.lnr) {
            mml();
            property = this.mzz.getProperty(str, str2);
        }
        return property;
    }

    public int qdl(String str, int i10) {
        int i11;
        if (TextUtils.isEmpty(str)) {
            return i10;
        }
        synchronized (this.lnr) {
            try {
                try {
                    mml();
                    i11 = Integer.parseInt(this.mzz.getProperty(str, String.valueOf(i10)));
                } catch (NumberFormatException e10) {
                    Log.e("TTPropHelper", e10.getMessage());
                    return i10;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i11;
    }

    public long qdl(String str, long j10) {
        long j11;
        if (TextUtils.isEmpty(str)) {
            return j10;
        }
        synchronized (this.lnr) {
            try {
                try {
                    mml();
                    j11 = Long.parseLong(this.mzz.getProperty(str, String.valueOf(j10)));
                } catch (NumberFormatException e10) {
                    Log.e("TTPropHelper", e10.getMessage());
                    return j10;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return j11;
    }

    public float qdl(String str, float f10) {
        float f11;
        if (TextUtils.isEmpty(str)) {
            return f10;
        }
        synchronized (this.lnr) {
            try {
                try {
                    mml();
                    f11 = Float.parseFloat(this.mzz.getProperty(str, String.valueOf(f10)));
                } catch (NumberFormatException e10) {
                    Log.e("TTPropHelper", e10.getMessage());
                    return f10;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f11;
    }

    public boolean qdl(String str, boolean z10) {
        boolean z11;
        if (TextUtils.isEmpty(str)) {
            return z10;
        }
        synchronized (this.lnr) {
            try {
                try {
                    mml();
                    z11 = Boolean.parseBoolean(this.mzz.getProperty(str, String.valueOf(z10)));
                } catch (NumberFormatException e10) {
                    Log.e("TTPropHelper", e10.getMessage());
                    return z10;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z11;
    }

    public boolean qdl(String str) {
        boolean zContainsKey;
        synchronized (this.lnr) {
            try {
                try {
                    mml();
                    zContainsKey = this.mzz.containsKey(str);
                } catch (NumberFormatException e10) {
                    Log.e("TTPropHelper", e10.getMessage());
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zContainsKey;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qdl(final ud udVar, final boolean z10) {
        boolean z11;
        Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.qdl.3
            @Override // java.lang.Runnable
            public void run() {
                synchronized (qdl.this.mml) {
                    try {
                        qdl.this.ud(udVar, z10);
                    } catch (OutOfMemoryError unused) {
                    }
                }
                synchronized (qdl.this.lnr) {
                    qdl.tvp(qdl.this);
                }
            }
        };
        if (z10) {
            synchronized (this.lnr) {
                z11 = this.f12288wd == 1;
            }
            if (z11) {
                runnable.run();
                return;
            }
        }
        com.bytedance.sdk.component.ud.qdl(runnable, true ^ z10);
    }
}
