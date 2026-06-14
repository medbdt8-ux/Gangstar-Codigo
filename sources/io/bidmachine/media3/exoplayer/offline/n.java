package io.bidmachine.media3.exoplayer.offline;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.datasource.a;
import io.bidmachine.media3.datasource.cache.Cache;
import io.bidmachine.media3.datasource.cache.a;
import io.bidmachine.media3.exoplayer.offline.s;
import io.bidmachine.media3.exoplayer.scheduler.Requirements;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import y7.a;

/* JADX INFO: loaded from: classes9.dex */
public final class n {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Requirements f60258q = new Requirements(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f60259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z f60260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f60261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f60262d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a.c f60263e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final CopyOnWriteArraySet f60264f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f60265g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f60266h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f60267i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f60268j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f60269k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f60270l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f60271m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f60272n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List f60273o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private y7.a f60274p;

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final io.bidmachine.media3.exoplayer.offline.c f60275a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f60276b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List f60277c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Exception f60278d;

        public b(io.bidmachine.media3.exoplayer.offline.c cVar, boolean z10, List<io.bidmachine.media3.exoplayer.offline.c> list, @Nullable Exception exc) {
            this.f60275a = cVar;
            this.f60276b = z10;
            this.f60277c = list;
            this.f60278d = exc;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f60279a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final HandlerThread f60280b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final z f60281c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final t f60282d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Handler f60283e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final ArrayList f60284f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final HashMap f60285g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f60286h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f60287i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f60288j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f60289k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f60290l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f60291m;

        public c(HandlerThread handlerThread, z zVar, t tVar, Handler handler, int i10, int i11, boolean z10) {
            super(handlerThread.getLooper());
            this.f60280b = handlerThread;
            this.f60281c = zVar;
            this.f60282d = tVar;
            this.f60283e = handler;
            this.f60288j = i10;
            this.f60289k = i11;
            this.f60287i = z10;
            this.f60284f = new ArrayList();
            this.f60285g = new HashMap();
        }

        private void A(e eVar) {
            if (eVar != null) {
                Assertions.checkState(!eVar.f60295e);
                eVar.cancel(false);
            }
        }

        private void B() {
            int i10 = 0;
            for (int i11 = 0; i11 < this.f60284f.size(); i11++) {
                io.bidmachine.media3.exoplayer.offline.c cVar = (io.bidmachine.media3.exoplayer.offline.c) this.f60284f.get(i11);
                e eVarY = (e) this.f60285g.get(cVar.f60242a.f60192a);
                int i12 = cVar.f60243b;
                if (i12 == 0) {
                    eVarY = y(eVarY, cVar);
                } else if (i12 == 1) {
                    A(eVarY);
                } else if (i12 == 2) {
                    Assertions.checkNotNull(eVarY);
                    x(eVarY, cVar, i10);
                } else {
                    if (i12 != 5 && i12 != 7) {
                        throw new IllegalStateException();
                    }
                    z(eVarY, cVar);
                }
                if (eVarY != null && !eVarY.f60295e) {
                    i10++;
                }
            }
        }

        private void C() {
            for (int i10 = 0; i10 < this.f60284f.size(); i10++) {
                io.bidmachine.media3.exoplayer.offline.c cVar = (io.bidmachine.media3.exoplayer.offline.c) this.f60284f.get(i10);
                if (cVar.f60243b == 2) {
                    try {
                        this.f60281c.putDownload(cVar);
                    } catch (IOException e10) {
                        Log.e("DownloadManager", "Failed to update index.", e10);
                    }
                }
            }
            sendEmptyMessageDelayed(12, 5000L);
        }

        private void b(DownloadRequest downloadRequest, int i10) {
            io.bidmachine.media3.exoplayer.offline.c cVarF = f(downloadRequest.f60192a, true);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (cVarF != null) {
                m(n.d(cVarF, downloadRequest, i10, jCurrentTimeMillis));
            } else {
                m(new io.bidmachine.media3.exoplayer.offline.c(downloadRequest, i10 == 0 ? 0 : 1, jCurrentTimeMillis, jCurrentTimeMillis, -1L, i10, 0));
            }
            B();
        }

        private boolean c() {
            return !this.f60287i && this.f60286h == 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int d(io.bidmachine.media3.exoplayer.offline.c cVar, io.bidmachine.media3.exoplayer.offline.c cVar2) {
            return Util.compareLong(cVar.f60244c, cVar2.f60244c);
        }

        private static io.bidmachine.media3.exoplayer.offline.c e(io.bidmachine.media3.exoplayer.offline.c cVar, int i10, int i11) {
            return new io.bidmachine.media3.exoplayer.offline.c(cVar.f60242a, i10, cVar.f60244c, System.currentTimeMillis(), cVar.f60246e, i11, 0, cVar.f60249h);
        }

        private io.bidmachine.media3.exoplayer.offline.c f(String str, boolean z10) {
            int iG = g(str);
            if (iG != -1) {
                return (io.bidmachine.media3.exoplayer.offline.c) this.f60284f.get(iG);
            }
            if (!z10) {
                return null;
            }
            try {
                return this.f60281c.getDownload(str);
            } catch (IOException e10) {
                Log.e("DownloadManager", "Failed to load download: " + str, e10);
                return null;
            }
        }

        private int g(String str) {
            for (int i10 = 0; i10 < this.f60284f.size(); i10++) {
                if (((io.bidmachine.media3.exoplayer.offline.c) this.f60284f.get(i10)).f60242a.f60192a.equals(str)) {
                    return i10;
                }
            }
            return -1;
        }

        private void h(int i10) {
            this.f60286h = i10;
            io.bidmachine.media3.exoplayer.offline.d downloads = null;
            try {
                try {
                    this.f60281c.setDownloadingStatesToQueued();
                    downloads = this.f60281c.getDownloads(0, 1, 2, 5, 7);
                    while (downloads.moveToNext()) {
                        this.f60284f.add(downloads.getDownload());
                    }
                } catch (IOException e10) {
                    Log.e("DownloadManager", "Failed to load index.", e10);
                    this.f60284f.clear();
                }
                this.f60283e.obtainMessage(1, new ArrayList(this.f60284f)).sendToTarget();
                B();
            } finally {
                Util.closeQuietly(downloads);
            }
        }

        private void i(e eVar, long j10) {
            io.bidmachine.media3.exoplayer.offline.c cVar = (io.bidmachine.media3.exoplayer.offline.c) Assertions.checkNotNull(f(eVar.f60292a.f60192a, false));
            if (j10 == cVar.f60246e || j10 == -1) {
                return;
            }
            m(new io.bidmachine.media3.exoplayer.offline.c(cVar.f60242a, cVar.f60243b, cVar.f60244c, System.currentTimeMillis(), j10, cVar.f60247f, cVar.f60248g, cVar.f60249h));
        }

        private void j(io.bidmachine.media3.exoplayer.offline.c cVar, Exception exc) {
            io.bidmachine.media3.exoplayer.offline.c cVar2 = new io.bidmachine.media3.exoplayer.offline.c(cVar.f60242a, exc == null ? 3 : 4, cVar.f60244c, System.currentTimeMillis(), cVar.f60246e, cVar.f60247f, exc == null ? 0 : 1, cVar.f60249h);
            this.f60284f.remove(g(cVar2.f60242a.f60192a));
            try {
                this.f60281c.putDownload(cVar2);
            } catch (IOException e10) {
                Log.e("DownloadManager", "Failed to update index.", e10);
            }
            this.f60283e.obtainMessage(3, new b(cVar2, false, new ArrayList(this.f60284f), exc)).sendToTarget();
        }

        private void k(io.bidmachine.media3.exoplayer.offline.c cVar) {
            if (cVar.f60243b == 7) {
                int i10 = cVar.f60247f;
                n(cVar, i10 == 0 ? 0 : 1, i10);
                B();
            } else {
                this.f60284f.remove(g(cVar.f60242a.f60192a));
                try {
                    this.f60281c.removeDownload(cVar.f60242a.f60192a);
                } catch (IOException unused) {
                    Log.e("DownloadManager", "Failed to remove from database");
                }
                this.f60283e.obtainMessage(3, new b(cVar, true, new ArrayList(this.f60284f), null)).sendToTarget();
            }
        }

        private void l(e eVar) {
            String str = eVar.f60292a.f60192a;
            this.f60285g.remove(str);
            boolean z10 = eVar.f60295e;
            if (z10) {
                this.f60291m = false;
            } else {
                int i10 = this.f60290l - 1;
                this.f60290l = i10;
                if (i10 == 0) {
                    removeMessages(12);
                }
            }
            if (eVar.f60298h) {
                B();
                return;
            }
            Exception exc = eVar.f60299i;
            if (exc != null) {
                Log.e("DownloadManager", "Task failed: " + eVar.f60292a + ", " + z10, exc);
            }
            io.bidmachine.media3.exoplayer.offline.c cVar = (io.bidmachine.media3.exoplayer.offline.c) Assertions.checkNotNull(f(str, false));
            int i11 = cVar.f60243b;
            if (i11 == 2) {
                Assertions.checkState(!z10);
                j(cVar, exc);
            } else {
                if (i11 != 5 && i11 != 7) {
                    throw new IllegalStateException();
                }
                Assertions.checkState(z10);
                k(cVar);
            }
            B();
        }

        private io.bidmachine.media3.exoplayer.offline.c m(io.bidmachine.media3.exoplayer.offline.c cVar) {
            int i10 = cVar.f60243b;
            Assertions.checkState((i10 == 3 || i10 == 4) ? false : true);
            int iG = g(cVar.f60242a.f60192a);
            if (iG == -1) {
                this.f60284f.add(cVar);
                Collections.sort(this.f60284f, new o());
            } else {
                boolean z10 = cVar.f60244c != ((io.bidmachine.media3.exoplayer.offline.c) this.f60284f.get(iG)).f60244c;
                this.f60284f.set(iG, cVar);
                if (z10) {
                    Collections.sort(this.f60284f, new o());
                }
            }
            try {
                this.f60281c.putDownload(cVar);
            } catch (IOException e10) {
                Log.e("DownloadManager", "Failed to update index.", e10);
            }
            this.f60283e.obtainMessage(3, new b(cVar, false, new ArrayList(this.f60284f), null)).sendToTarget();
            return cVar;
        }

        private io.bidmachine.media3.exoplayer.offline.c n(io.bidmachine.media3.exoplayer.offline.c cVar, int i10, int i11) {
            Assertions.checkState((i10 == 3 || i10 == 4) ? false : true);
            return m(e(cVar, i10, i11));
        }

        private void o() {
            Iterator it = this.f60285g.values().iterator();
            while (it.hasNext()) {
                ((e) it.next()).cancel(true);
            }
            try {
                this.f60281c.setDownloadingStatesToQueued();
            } catch (IOException e10) {
                Log.e("DownloadManager", "Failed to update index.", e10);
            }
            this.f60284f.clear();
            this.f60280b.quit();
            synchronized (this) {
                this.f60279a = true;
                notifyAll();
            }
        }

        private void p() {
            ArrayList arrayList = new ArrayList();
            try {
                io.bidmachine.media3.exoplayer.offline.d downloads = this.f60281c.getDownloads(3, 4);
                while (downloads.moveToNext()) {
                    try {
                        arrayList.add(downloads.getDownload());
                    } finally {
                    }
                }
                downloads.close();
            } catch (IOException unused) {
                Log.e("DownloadManager", "Failed to load downloads.");
            }
            for (int i10 = 0; i10 < this.f60284f.size(); i10++) {
                ArrayList arrayList2 = this.f60284f;
                arrayList2.set(i10, e((io.bidmachine.media3.exoplayer.offline.c) arrayList2.get(i10), 5, 0));
            }
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                this.f60284f.add(e((io.bidmachine.media3.exoplayer.offline.c) arrayList.get(i11), 5, 0));
            }
            Collections.sort(this.f60284f, new o());
            try {
                this.f60281c.setStatesToRemoving();
            } catch (IOException e10) {
                Log.e("DownloadManager", "Failed to update index.", e10);
            }
            ArrayList arrayList3 = new ArrayList(this.f60284f);
            for (int i12 = 0; i12 < this.f60284f.size(); i12++) {
                this.f60283e.obtainMessage(3, new b((io.bidmachine.media3.exoplayer.offline.c) this.f60284f.get(i12), false, arrayList3, null)).sendToTarget();
            }
            B();
        }

        private void q(String str) {
            io.bidmachine.media3.exoplayer.offline.c cVarF = f(str, true);
            if (cVarF != null) {
                n(cVarF, 5, 0);
                B();
            } else {
                Log.e("DownloadManager", "Failed to remove nonexistent download: " + str);
            }
        }

        private void r(boolean z10) {
            this.f60287i = z10;
            B();
        }

        private void s(int i10) {
            this.f60288j = i10;
            B();
        }

        private void t(int i10) {
            this.f60289k = i10;
        }

        private void u(int i10) {
            this.f60286h = i10;
            B();
        }

        private void v(io.bidmachine.media3.exoplayer.offline.c cVar, int i10) {
            if (i10 == 0) {
                if (cVar.f60243b == 1) {
                    n(cVar, 0, 0);
                }
            } else if (i10 != cVar.f60247f) {
                int i11 = cVar.f60243b;
                if (i11 == 0 || i11 == 2) {
                    i11 = 1;
                }
                m(new io.bidmachine.media3.exoplayer.offline.c(cVar.f60242a, i11, cVar.f60244c, System.currentTimeMillis(), cVar.f60246e, i10, 0, cVar.f60249h));
            }
        }

        private void w(String str, int i10) {
            if (str == null) {
                for (int i11 = 0; i11 < this.f60284f.size(); i11++) {
                    v((io.bidmachine.media3.exoplayer.offline.c) this.f60284f.get(i11), i10);
                }
                try {
                    this.f60281c.setStopReason(i10);
                } catch (IOException e10) {
                    Log.e("DownloadManager", "Failed to set manual stop reason", e10);
                }
            } else {
                io.bidmachine.media3.exoplayer.offline.c cVarF = f(str, false);
                if (cVarF != null) {
                    v(cVarF, i10);
                } else {
                    try {
                        this.f60281c.setStopReason(str, i10);
                    } catch (IOException e11) {
                        Log.e("DownloadManager", "Failed to set manual stop reason: " + str, e11);
                    }
                }
            }
            B();
        }

        private void x(e eVar, io.bidmachine.media3.exoplayer.offline.c cVar, int i10) {
            Assertions.checkState(!eVar.f60295e);
            if (!c() || i10 >= this.f60288j) {
                n(cVar, 0, 0);
                eVar.cancel(false);
            }
        }

        private e y(e eVar, io.bidmachine.media3.exoplayer.offline.c cVar) {
            if (eVar != null) {
                Assertions.checkState(!eVar.f60295e);
                eVar.cancel(false);
                return eVar;
            }
            if (!c() || this.f60290l >= this.f60288j) {
                return null;
            }
            io.bidmachine.media3.exoplayer.offline.c cVarN = n(cVar, 2, 0);
            e eVar2 = new e(cVarN.f60242a, this.f60282d.createDownloader(cVarN.f60242a), cVarN.f60249h, false, this.f60289k, this);
            this.f60285g.put(cVarN.f60242a.f60192a, eVar2);
            int i10 = this.f60290l;
            this.f60290l = i10 + 1;
            if (i10 == 0) {
                sendEmptyMessageDelayed(12, 5000L);
            }
            eVar2.start();
            return eVar2;
        }

        private void z(e eVar, io.bidmachine.media3.exoplayer.offline.c cVar) {
            if (eVar != null) {
                if (eVar.f60295e) {
                    return;
                }
                eVar.cancel(false);
            } else {
                if (this.f60291m) {
                    return;
                }
                e eVar2 = new e(cVar.f60242a, this.f60282d.createDownloader(cVar.f60242a), cVar.f60249h, true, this.f60289k, this);
                this.f60285g.put(cVar.f60242a.f60192a, eVar2);
                this.f60291m = true;
                eVar2.start();
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i10 = 0;
            switch (message.what) {
                case 1:
                    h(message.arg1);
                    i10 = 1;
                    this.f60283e.obtainMessage(2, i10, this.f60285g.size()).sendToTarget();
                    return;
                case 2:
                    r(message.arg1 != 0);
                    i10 = 1;
                    this.f60283e.obtainMessage(2, i10, this.f60285g.size()).sendToTarget();
                    return;
                case 3:
                    u(message.arg1);
                    i10 = 1;
                    this.f60283e.obtainMessage(2, i10, this.f60285g.size()).sendToTarget();
                    return;
                case 4:
                    w((String) message.obj, message.arg1);
                    i10 = 1;
                    this.f60283e.obtainMessage(2, i10, this.f60285g.size()).sendToTarget();
                    return;
                case 5:
                    s(message.arg1);
                    i10 = 1;
                    this.f60283e.obtainMessage(2, i10, this.f60285g.size()).sendToTarget();
                    return;
                case 6:
                    t(message.arg1);
                    i10 = 1;
                    this.f60283e.obtainMessage(2, i10, this.f60285g.size()).sendToTarget();
                    return;
                case 7:
                    b((DownloadRequest) message.obj, message.arg1);
                    i10 = 1;
                    this.f60283e.obtainMessage(2, i10, this.f60285g.size()).sendToTarget();
                    return;
                case 8:
                    q((String) message.obj);
                    i10 = 1;
                    this.f60283e.obtainMessage(2, i10, this.f60285g.size()).sendToTarget();
                    return;
                case 9:
                    p();
                    i10 = 1;
                    this.f60283e.obtainMessage(2, i10, this.f60285g.size()).sendToTarget();
                    return;
                case 10:
                    l((e) message.obj);
                    this.f60283e.obtainMessage(2, i10, this.f60285g.size()).sendToTarget();
                    return;
                case 11:
                    i((e) message.obj, Util.toLong(message.arg1, message.arg2));
                    return;
                case 12:
                    C();
                    return;
                case 13:
                    o();
                    return;
                default:
                    throw new IllegalStateException();
            }
        }
    }

    public interface d {
        default void onDownloadChanged(n nVar, io.bidmachine.media3.exoplayer.offline.c cVar, @Nullable Exception exc) {
        }

        default void onDownloadRemoved(n nVar, io.bidmachine.media3.exoplayer.offline.c cVar) {
        }

        default void onDownloadsPausedChanged(n nVar, boolean z10) {
        }

        default void onIdle(n nVar) {
        }

        default void onInitialized(n nVar) {
        }

        default void onRequirementsStateChanged(n nVar, Requirements requirements, int i10) {
        }

        default void onWaitingForRequirementsChanged(n nVar, boolean z10) {
        }
    }

    private static class e extends Thread implements s.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DownloadRequest f60292a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final s f60293b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p f60294c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f60295e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f60296f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private volatile c f60297g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private volatile boolean f60298h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Exception f60299i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f60300j;

        private static int e(int i10) {
            return Math.min((i10 - 1) * 1000, 5000);
        }

        public void cancel(boolean z10) {
            if (z10) {
                this.f60297g = null;
            }
            if (this.f60298h) {
                return;
            }
            this.f60298h = true;
            this.f60293b.cancel();
            interrupt();
        }

        @Override // io.bidmachine.media3.exoplayer.offline.s.a
        public void onProgress(long j10, long j11, float f10) {
            this.f60294c.f60301a = j11;
            this.f60294c.f60302b = f10;
            if (j10 != this.f60300j) {
                this.f60300j = j10;
                c cVar = this.f60297g;
                if (cVar != null) {
                    cVar.obtainMessage(11, (int) (j10 >> 32), (int) j10, this).sendToTarget();
                }
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                if (this.f60295e) {
                    this.f60293b.remove();
                } else {
                    long j10 = -1;
                    int i10 = 0;
                    while (!this.f60298h) {
                        try {
                            this.f60293b.download(this);
                            break;
                        } catch (IOException e10) {
                            if (!this.f60298h) {
                                long j11 = this.f60294c.f60301a;
                                if (j11 != j10) {
                                    i10 = 0;
                                    j10 = j11;
                                }
                                i10++;
                                if (i10 > this.f60296f) {
                                    throw e10;
                                }
                                Thread.sleep(e(i10));
                            }
                        }
                    }
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (Exception e11) {
                this.f60299i = e11;
            }
            c cVar = this.f60297g;
            if (cVar != null) {
                cVar.obtainMessage(10, this).sendToTarget();
            }
        }

        private e(DownloadRequest downloadRequest, s sVar, p pVar, boolean z10, int i10, c cVar) {
            this.f60292a = downloadRequest;
            this.f60293b = sVar;
            this.f60294c = pVar;
            this.f60295e = z10;
            this.f60296f = i10;
            this.f60297g = cVar;
            this.f60300j = -1L;
        }
    }

    public n(Context context, o7.a aVar, Cache cache, a.InterfaceC0832a interfaceC0832a, Executor executor) {
        this(context, new io.bidmachine.media3.exoplayer.offline.a(aVar), new io.bidmachine.media3.exoplayer.offline.b(new a.c().setCache(cache).setUpstreamDataSourceFactory(interfaceC0832a), executor));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c(Message message) {
        int i10 = message.what;
        if (i10 == 1) {
            g((List) message.obj);
        } else if (i10 == 2) {
            h(message.arg1, message.arg2);
        } else {
            if (i10 != 3) {
                throw new IllegalStateException();
            }
            f((b) message.obj);
        }
        return true;
    }

    static io.bidmachine.media3.exoplayer.offline.c d(io.bidmachine.media3.exoplayer.offline.c cVar, DownloadRequest downloadRequest, int i10, long j10) {
        int i11;
        int i12 = cVar.f60243b;
        long j11 = (i12 == 5 || cVar.isTerminalState()) ? j10 : cVar.f60244c;
        if (i12 == 5 || i12 == 7) {
            i11 = 7;
        } else {
            i11 = i10 != 0 ? 1 : 0;
        }
        return new io.bidmachine.media3.exoplayer.offline.c(cVar.f60242a.copyWithMergedRequest(downloadRequest), i11, j11, j10, -1L, i10, 0);
    }

    private void e() {
        Iterator it = this.f60264f.iterator();
        while (it.hasNext()) {
            ((d) it.next()).onWaitingForRequirementsChanged(this, this.f60272n);
        }
    }

    private void f(b bVar) {
        this.f60273o = Collections.unmodifiableList(bVar.f60277c);
        io.bidmachine.media3.exoplayer.offline.c cVar = bVar.f60275a;
        boolean zK = k();
        if (bVar.f60276b) {
            Iterator it = this.f60264f.iterator();
            while (it.hasNext()) {
                ((d) it.next()).onDownloadRemoved(this, cVar);
            }
        } else {
            Iterator it2 = this.f60264f.iterator();
            while (it2.hasNext()) {
                ((d) it2.next()).onDownloadChanged(this, cVar, bVar.f60278d);
            }
        }
        if (zK) {
            e();
        }
    }

    private void g(List list) {
        this.f60267i = true;
        this.f60273o = Collections.unmodifiableList(list);
        boolean zK = k();
        Iterator it = this.f60264f.iterator();
        while (it.hasNext()) {
            ((d) it.next()).onInitialized(this);
        }
        if (zK) {
            e();
        }
    }

    private void h(int i10, int i11) {
        this.f60265g -= i10;
        this.f60266h = i11;
        if (isIdle()) {
            Iterator it = this.f60264f.iterator();
            while (it.hasNext()) {
                ((d) it.next()).onIdle(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(y7.a aVar, int i10) {
        Requirements requirements = aVar.getRequirements();
        if (this.f60271m != i10) {
            this.f60271m = i10;
            this.f60265g++;
            this.f60262d.obtainMessage(3, i10, 0).sendToTarget();
        }
        boolean zK = k();
        Iterator it = this.f60264f.iterator();
        while (it.hasNext()) {
            ((d) it.next()).onRequirementsStateChanged(this, requirements, i10);
        }
        if (zK) {
            e();
        }
    }

    private void j(boolean z10) {
        if (this.f60268j == z10) {
            return;
        }
        this.f60268j = z10;
        this.f60265g++;
        this.f60262d.obtainMessage(2, z10 ? 1 : 0, 0).sendToTarget();
        boolean zK = k();
        Iterator it = this.f60264f.iterator();
        while (it.hasNext()) {
            ((d) it.next()).onDownloadsPausedChanged(this, z10);
        }
        if (zK) {
            e();
        }
    }

    private boolean k() {
        boolean z10;
        if (this.f60268j || this.f60271m == 0) {
            z10 = false;
        } else {
            for (int i10 = 0; i10 < this.f60273o.size(); i10++) {
                if (((io.bidmachine.media3.exoplayer.offline.c) this.f60273o.get(i10)).f60243b == 0) {
                    z10 = true;
                    break;
                }
            }
            z10 = false;
        }
        boolean z11 = this.f60272n != z10;
        this.f60272n = z10;
        return z11;
    }

    public void addDownload(DownloadRequest downloadRequest) {
        addDownload(downloadRequest, 0);
    }

    public void addListener(d dVar) {
        Assertions.checkNotNull(dVar);
        this.f60264f.add(dVar);
    }

    public Looper getApplicationLooper() {
        return this.f60261c.getLooper();
    }

    public List<io.bidmachine.media3.exoplayer.offline.c> getCurrentDownloads() {
        return this.f60273o;
    }

    public k getDownloadIndex() {
        return this.f60260b;
    }

    public boolean getDownloadsPaused() {
        return this.f60268j;
    }

    public int getMaxParallelDownloads() {
        return this.f60269k;
    }

    public int getMinRetryCount() {
        return this.f60270l;
    }

    public int getNotMetRequirements() {
        return this.f60271m;
    }

    public Requirements getRequirements() {
        return this.f60274p.getRequirements();
    }

    public boolean isIdle() {
        return this.f60266h == 0 && this.f60265g == 0;
    }

    public boolean isInitialized() {
        return this.f60267i;
    }

    public boolean isWaitingForRequirements() {
        return this.f60272n;
    }

    public void pauseDownloads() {
        j(true);
    }

    public void release() {
        synchronized (this.f60262d) {
            try {
                c cVar = this.f60262d;
                if (cVar.f60279a) {
                    return;
                }
                cVar.sendEmptyMessage(13);
                boolean z10 = false;
                while (true) {
                    c cVar2 = this.f60262d;
                    if (cVar2.f60279a) {
                        break;
                    }
                    try {
                        cVar2.wait();
                    } catch (InterruptedException unused) {
                        z10 = true;
                    }
                }
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                this.f60261c.removeCallbacksAndMessages(null);
                this.f60274p.stop();
                this.f60273o = Collections.emptyList();
                this.f60265g = 0;
                this.f60266h = 0;
                this.f60267i = false;
                this.f60271m = 0;
                this.f60272n = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void removeAllDownloads() {
        this.f60265g++;
        this.f60262d.obtainMessage(9).sendToTarget();
    }

    public void removeDownload(String str) {
        this.f60265g++;
        this.f60262d.obtainMessage(8, str).sendToTarget();
    }

    public void removeListener(d dVar) {
        this.f60264f.remove(dVar);
    }

    public void resumeDownloads() {
        j(false);
    }

    public void setMaxParallelDownloads(@IntRange(from = 1) int i10) {
        Assertions.checkArgument(i10 > 0);
        if (this.f60269k == i10) {
            return;
        }
        this.f60269k = i10;
        this.f60265g++;
        this.f60262d.obtainMessage(5, i10, 0).sendToTarget();
    }

    public void setMinRetryCount(int i10) {
        Assertions.checkArgument(i10 >= 0);
        if (this.f60270l == i10) {
            return;
        }
        this.f60270l = i10;
        this.f60265g++;
        this.f60262d.obtainMessage(6, i10, 0).sendToTarget();
    }

    public void setRequirements(Requirements requirements) {
        if (requirements.equals(this.f60274p.getRequirements())) {
            return;
        }
        this.f60274p.stop();
        y7.a aVar = new y7.a(this.f60259a, this.f60263e, requirements);
        this.f60274p = aVar;
        i(this.f60274p, aVar.start());
    }

    public void setStopReason(@Nullable String str, int i10) {
        this.f60265g++;
        this.f60262d.obtainMessage(4, i10, 0, str).sendToTarget();
    }

    public void addDownload(DownloadRequest downloadRequest, int i10) {
        this.f60265g++;
        this.f60262d.obtainMessage(7, i10, 0, downloadRequest).sendToTarget();
    }

    public n(Context context, z zVar, t tVar) {
        this.f60259a = context.getApplicationContext();
        this.f60260b = zVar;
        this.f60269k = 3;
        this.f60270l = 5;
        this.f60268j = true;
        this.f60273o = Collections.emptyList();
        this.f60264f = new CopyOnWriteArraySet();
        Handler handlerCreateHandlerForCurrentOrMainLooper = Util.createHandlerForCurrentOrMainLooper(new Handler.Callback() { // from class: io.bidmachine.media3.exoplayer.offline.l
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f60256a.c(message);
            }
        });
        this.f60261c = handlerCreateHandlerForCurrentOrMainLooper;
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:DownloadManager");
        handlerThread.start();
        c cVar = new c(handlerThread, zVar, tVar, handlerCreateHandlerForCurrentOrMainLooper, this.f60269k, this.f60270l, this.f60268j);
        this.f60262d = cVar;
        a.c cVar2 = new a.c() { // from class: io.bidmachine.media3.exoplayer.offline.m
            @Override // y7.a.c
            public final void onRequirementsStateChanged(y7.a aVar, int i10) {
                this.f60257a.i(aVar, i10);
            }
        };
        this.f60263e = cVar2;
        y7.a aVar = new y7.a(context, cVar2, f60258q);
        this.f60274p = aVar;
        int iStart = aVar.start();
        this.f60271m = iStart;
        this.f60265g = 1;
        cVar.obtainMessage(1, iStart, 0).sendToTarget();
    }
}
