package com.google.android.exoplayer2.offline;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.offline.h;
import com.google.android.exoplayer2.scheduler.Requirements;
import com.google.android.exoplayer2.upstream.c;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.upstream.cache.a;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import v2.j;
import v2.m;
import v2.n;
import v2.p;
import w2.a;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Requirements f23446q = new Requirements(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f23447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f23448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f23449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f23450d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a.c f23451e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final CopyOnWriteArraySet f23452f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f23453g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f23454h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f23455i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f23456j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f23457k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f23458l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f23459m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f23460n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List f23461o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private w2.a f23462p;

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.google.android.exoplayer2.offline.b f23463a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f23464b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List f23465c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Exception f23466d;

        public b(com.google.android.exoplayer2.offline.b bVar, boolean z10, List<com.google.android.exoplayer2.offline.b> list, @Nullable Exception exc) {
            this.f23463a = bVar;
            this.f23464b = z10;
            this.f23465c = list;
            this.f23466d = exc;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f23467a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final HandlerThread f23468b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p f23469c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final n f23470d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Handler f23471e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final ArrayList f23472f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final HashMap f23473g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f23474h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f23475i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f23476j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f23477k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f23478l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f23479m;

        public c(HandlerThread handlerThread, p pVar, n nVar, Handler handler, int i10, int i11, boolean z10) {
            super(handlerThread.getLooper());
            this.f23468b = handlerThread;
            this.f23469c = pVar;
            this.f23470d = nVar;
            this.f23471e = handler;
            this.f23476j = i10;
            this.f23477k = i11;
            this.f23475i = z10;
            this.f23472f = new ArrayList();
            this.f23473g = new HashMap();
        }

        private void A(e eVar) {
            if (eVar != null) {
                Assertions.checkState(!eVar.f23483e);
                eVar.cancel(false);
            }
        }

        private void B() {
            int i10 = 0;
            for (int i11 = 0; i11 < this.f23472f.size(); i11++) {
                com.google.android.exoplayer2.offline.b bVar = (com.google.android.exoplayer2.offline.b) this.f23472f.get(i11);
                e eVarY = (e) this.f23473g.get(bVar.f23437a.f23390a);
                int i12 = bVar.f23438b;
                if (i12 == 0) {
                    eVarY = y(eVarY, bVar);
                } else if (i12 == 1) {
                    A(eVarY);
                } else if (i12 == 2) {
                    Assertions.checkNotNull(eVarY);
                    x(eVarY, bVar, i10);
                } else {
                    if (i12 != 5 && i12 != 7) {
                        throw new IllegalStateException();
                    }
                    z(eVarY, bVar);
                }
                if (eVarY != null && !eVarY.f23483e) {
                    i10++;
                }
            }
        }

        private void C() {
            for (int i10 = 0; i10 < this.f23472f.size(); i10++) {
                com.google.android.exoplayer2.offline.b bVar = (com.google.android.exoplayer2.offline.b) this.f23472f.get(i10);
                if (bVar.f23438b == 2) {
                    try {
                        this.f23469c.putDownload(bVar);
                    } catch (IOException e10) {
                        Log.e("DownloadManager", "Failed to update index.", e10);
                    }
                }
            }
            sendEmptyMessageDelayed(11, 5000L);
        }

        private void b(DownloadRequest downloadRequest, int i10) {
            com.google.android.exoplayer2.offline.b bVarF = f(downloadRequest.f23390a, true);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (bVarF != null) {
                m(d.d(bVarF, downloadRequest, i10, jCurrentTimeMillis));
            } else {
                m(new com.google.android.exoplayer2.offline.b(downloadRequest, i10 == 0 ? 0 : 1, jCurrentTimeMillis, jCurrentTimeMillis, -1L, i10, 0));
            }
            B();
        }

        private boolean c() {
            return !this.f23475i && this.f23474h == 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int d(com.google.android.exoplayer2.offline.b bVar, com.google.android.exoplayer2.offline.b bVar2) {
            return Util.compareLong(bVar.f23439c, bVar2.f23439c);
        }

        private static com.google.android.exoplayer2.offline.b e(com.google.android.exoplayer2.offline.b bVar, int i10, int i11) {
            return new com.google.android.exoplayer2.offline.b(bVar.f23437a, i10, bVar.f23439c, System.currentTimeMillis(), bVar.f23441e, i11, 0, bVar.f23444h);
        }

        private com.google.android.exoplayer2.offline.b f(String str, boolean z10) {
            int iG = g(str);
            if (iG != -1) {
                return (com.google.android.exoplayer2.offline.b) this.f23472f.get(iG);
            }
            if (!z10) {
                return null;
            }
            try {
                return this.f23469c.getDownload(str);
            } catch (IOException e10) {
                Log.e("DownloadManager", "Failed to load download: " + str, e10);
                return null;
            }
        }

        private int g(String str) {
            for (int i10 = 0; i10 < this.f23472f.size(); i10++) {
                if (((com.google.android.exoplayer2.offline.b) this.f23472f.get(i10)).f23437a.f23390a.equals(str)) {
                    return i10;
                }
            }
            return -1;
        }

        private void h(int i10) {
            this.f23474h = i10;
            v2.b downloads = null;
            try {
                try {
                    this.f23469c.setDownloadingStatesToQueued();
                    downloads = this.f23469c.getDownloads(0, 1, 2, 5, 7);
                    while (downloads.moveToNext()) {
                        this.f23472f.add(downloads.getDownload());
                    }
                } catch (IOException e10) {
                    Log.e("DownloadManager", "Failed to load index.", e10);
                    this.f23472f.clear();
                }
                this.f23471e.obtainMessage(0, new ArrayList(this.f23472f)).sendToTarget();
                B();
            } finally {
                Util.closeQuietly(downloads);
            }
        }

        private void i(e eVar, long j10) {
            com.google.android.exoplayer2.offline.b bVar = (com.google.android.exoplayer2.offline.b) Assertions.checkNotNull(f(eVar.f23480a.f23390a, false));
            if (j10 == bVar.f23441e || j10 == -1) {
                return;
            }
            m(new com.google.android.exoplayer2.offline.b(bVar.f23437a, bVar.f23438b, bVar.f23439c, System.currentTimeMillis(), j10, bVar.f23442f, bVar.f23443g, bVar.f23444h));
        }

        private void j(com.google.android.exoplayer2.offline.b bVar, Exception exc) {
            com.google.android.exoplayer2.offline.b bVar2 = new com.google.android.exoplayer2.offline.b(bVar.f23437a, exc == null ? 3 : 4, bVar.f23439c, System.currentTimeMillis(), bVar.f23441e, bVar.f23442f, exc == null ? 0 : 1, bVar.f23444h);
            this.f23472f.remove(g(bVar2.f23437a.f23390a));
            try {
                this.f23469c.putDownload(bVar2);
            } catch (IOException e10) {
                Log.e("DownloadManager", "Failed to update index.", e10);
            }
            this.f23471e.obtainMessage(2, new b(bVar2, false, new ArrayList(this.f23472f), exc)).sendToTarget();
        }

        private void k(com.google.android.exoplayer2.offline.b bVar) {
            if (bVar.f23438b == 7) {
                int i10 = bVar.f23442f;
                n(bVar, i10 == 0 ? 0 : 1, i10);
                B();
            } else {
                this.f23472f.remove(g(bVar.f23437a.f23390a));
                try {
                    this.f23469c.removeDownload(bVar.f23437a.f23390a);
                } catch (IOException unused) {
                    Log.e("DownloadManager", "Failed to remove from database");
                }
                this.f23471e.obtainMessage(2, new b(bVar, true, new ArrayList(this.f23472f), null)).sendToTarget();
            }
        }

        private void l(e eVar) {
            String str = eVar.f23480a.f23390a;
            this.f23473g.remove(str);
            boolean z10 = eVar.f23483e;
            if (z10) {
                this.f23479m = false;
            } else {
                int i10 = this.f23478l - 1;
                this.f23478l = i10;
                if (i10 == 0) {
                    removeMessages(11);
                }
            }
            if (eVar.f23486h) {
                B();
                return;
            }
            Exception exc = eVar.f23487i;
            if (exc != null) {
                Log.e("DownloadManager", "Task failed: " + eVar.f23480a + ", " + z10, exc);
            }
            com.google.android.exoplayer2.offline.b bVar = (com.google.android.exoplayer2.offline.b) Assertions.checkNotNull(f(str, false));
            int i11 = bVar.f23438b;
            if (i11 == 2) {
                Assertions.checkState(!z10);
                j(bVar, exc);
            } else {
                if (i11 != 5 && i11 != 7) {
                    throw new IllegalStateException();
                }
                Assertions.checkState(z10);
                k(bVar);
            }
            B();
        }

        private com.google.android.exoplayer2.offline.b m(com.google.android.exoplayer2.offline.b bVar) {
            int i10 = bVar.f23438b;
            Assertions.checkState((i10 == 3 || i10 == 4) ? false : true);
            int iG = g(bVar.f23437a.f23390a);
            if (iG == -1) {
                this.f23472f.add(bVar);
                Collections.sort(this.f23472f, new com.google.android.exoplayer2.offline.e());
            } else {
                boolean z10 = bVar.f23439c != ((com.google.android.exoplayer2.offline.b) this.f23472f.get(iG)).f23439c;
                this.f23472f.set(iG, bVar);
                if (z10) {
                    Collections.sort(this.f23472f, new com.google.android.exoplayer2.offline.e());
                }
            }
            try {
                this.f23469c.putDownload(bVar);
            } catch (IOException e10) {
                Log.e("DownloadManager", "Failed to update index.", e10);
            }
            this.f23471e.obtainMessage(2, new b(bVar, false, new ArrayList(this.f23472f), null)).sendToTarget();
            return bVar;
        }

        private com.google.android.exoplayer2.offline.b n(com.google.android.exoplayer2.offline.b bVar, int i10, int i11) {
            Assertions.checkState((i10 == 3 || i10 == 4) ? false : true);
            return m(e(bVar, i10, i11));
        }

        private void o() {
            Iterator it = this.f23473g.values().iterator();
            while (it.hasNext()) {
                ((e) it.next()).cancel(true);
            }
            try {
                this.f23469c.setDownloadingStatesToQueued();
            } catch (IOException e10) {
                Log.e("DownloadManager", "Failed to update index.", e10);
            }
            this.f23472f.clear();
            this.f23468b.quit();
            synchronized (this) {
                this.f23467a = true;
                notifyAll();
            }
        }

        private void p() {
            ArrayList arrayList = new ArrayList();
            try {
                v2.b downloads = this.f23469c.getDownloads(3, 4);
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
            for (int i10 = 0; i10 < this.f23472f.size(); i10++) {
                ArrayList arrayList2 = this.f23472f;
                arrayList2.set(i10, e((com.google.android.exoplayer2.offline.b) arrayList2.get(i10), 5, 0));
            }
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                this.f23472f.add(e((com.google.android.exoplayer2.offline.b) arrayList.get(i11), 5, 0));
            }
            Collections.sort(this.f23472f, new com.google.android.exoplayer2.offline.e());
            try {
                this.f23469c.setStatesToRemoving();
            } catch (IOException e10) {
                Log.e("DownloadManager", "Failed to update index.", e10);
            }
            ArrayList arrayList3 = new ArrayList(this.f23472f);
            for (int i12 = 0; i12 < this.f23472f.size(); i12++) {
                this.f23471e.obtainMessage(2, new b((com.google.android.exoplayer2.offline.b) this.f23472f.get(i12), false, arrayList3, null)).sendToTarget();
            }
            B();
        }

        private void q(String str) {
            com.google.android.exoplayer2.offline.b bVarF = f(str, true);
            if (bVarF != null) {
                n(bVarF, 5, 0);
                B();
            } else {
                Log.e("DownloadManager", "Failed to remove nonexistent download: " + str);
            }
        }

        private void r(boolean z10) {
            this.f23475i = z10;
            B();
        }

        private void s(int i10) {
            this.f23476j = i10;
            B();
        }

        private void t(int i10) {
            this.f23477k = i10;
        }

        private void u(int i10) {
            this.f23474h = i10;
            B();
        }

        private void v(com.google.android.exoplayer2.offline.b bVar, int i10) {
            if (i10 == 0) {
                if (bVar.f23438b == 1) {
                    n(bVar, 0, 0);
                }
            } else if (i10 != bVar.f23442f) {
                int i11 = bVar.f23438b;
                if (i11 == 0 || i11 == 2) {
                    i11 = 1;
                }
                m(new com.google.android.exoplayer2.offline.b(bVar.f23437a, i11, bVar.f23439c, System.currentTimeMillis(), bVar.f23441e, i10, 0, bVar.f23444h));
            }
        }

        private void w(String str, int i10) {
            if (str == null) {
                for (int i11 = 0; i11 < this.f23472f.size(); i11++) {
                    v((com.google.android.exoplayer2.offline.b) this.f23472f.get(i11), i10);
                }
                try {
                    this.f23469c.setStopReason(i10);
                } catch (IOException e10) {
                    Log.e("DownloadManager", "Failed to set manual stop reason", e10);
                }
            } else {
                com.google.android.exoplayer2.offline.b bVarF = f(str, false);
                if (bVarF != null) {
                    v(bVarF, i10);
                } else {
                    try {
                        this.f23469c.setStopReason(str, i10);
                    } catch (IOException e11) {
                        Log.e("DownloadManager", "Failed to set manual stop reason: " + str, e11);
                    }
                }
            }
            B();
        }

        private void x(e eVar, com.google.android.exoplayer2.offline.b bVar, int i10) {
            Assertions.checkState(!eVar.f23483e);
            if (!c() || i10 >= this.f23476j) {
                n(bVar, 0, 0);
                eVar.cancel(false);
            }
        }

        private e y(e eVar, com.google.android.exoplayer2.offline.b bVar) {
            if (eVar != null) {
                Assertions.checkState(!eVar.f23483e);
                eVar.cancel(false);
                return eVar;
            }
            if (!c() || this.f23478l >= this.f23476j) {
                return null;
            }
            com.google.android.exoplayer2.offline.b bVarN = n(bVar, 2, 0);
            e eVar2 = new e(bVarN.f23437a, this.f23470d.createDownloader(bVarN.f23437a), bVarN.f23444h, false, this.f23477k, this);
            this.f23473g.put(bVarN.f23437a.f23390a, eVar2);
            int i10 = this.f23478l;
            this.f23478l = i10 + 1;
            if (i10 == 0) {
                sendEmptyMessageDelayed(11, 5000L);
            }
            eVar2.start();
            return eVar2;
        }

        private void z(e eVar, com.google.android.exoplayer2.offline.b bVar) {
            if (eVar != null) {
                if (eVar.f23483e) {
                    return;
                }
                eVar.cancel(false);
            } else {
                if (this.f23479m) {
                    return;
                }
                e eVar2 = new e(bVar.f23437a, this.f23470d.createDownloader(bVar.f23437a), bVar.f23444h, true, this.f23477k, this);
                this.f23473g.put(bVar.f23437a.f23390a, eVar2);
                this.f23479m = true;
                eVar2.start();
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i10 = 0;
            switch (message.what) {
                case 0:
                    h(message.arg1);
                    i10 = 1;
                    this.f23471e.obtainMessage(1, i10, this.f23473g.size()).sendToTarget();
                    return;
                case 1:
                    r(message.arg1 != 0);
                    i10 = 1;
                    this.f23471e.obtainMessage(1, i10, this.f23473g.size()).sendToTarget();
                    return;
                case 2:
                    u(message.arg1);
                    i10 = 1;
                    this.f23471e.obtainMessage(1, i10, this.f23473g.size()).sendToTarget();
                    return;
                case 3:
                    w((String) message.obj, message.arg1);
                    i10 = 1;
                    this.f23471e.obtainMessage(1, i10, this.f23473g.size()).sendToTarget();
                    return;
                case 4:
                    s(message.arg1);
                    i10 = 1;
                    this.f23471e.obtainMessage(1, i10, this.f23473g.size()).sendToTarget();
                    return;
                case 5:
                    t(message.arg1);
                    i10 = 1;
                    this.f23471e.obtainMessage(1, i10, this.f23473g.size()).sendToTarget();
                    return;
                case 6:
                    b((DownloadRequest) message.obj, message.arg1);
                    i10 = 1;
                    this.f23471e.obtainMessage(1, i10, this.f23473g.size()).sendToTarget();
                    return;
                case 7:
                    q((String) message.obj);
                    i10 = 1;
                    this.f23471e.obtainMessage(1, i10, this.f23473g.size()).sendToTarget();
                    return;
                case 8:
                    p();
                    i10 = 1;
                    this.f23471e.obtainMessage(1, i10, this.f23473g.size()).sendToTarget();
                    return;
                case 9:
                    l((e) message.obj);
                    this.f23471e.obtainMessage(1, i10, this.f23473g.size()).sendToTarget();
                    return;
                case 10:
                    i((e) message.obj, Util.toLong(message.arg1, message.arg2));
                    return;
                case 11:
                    C();
                    return;
                case 12:
                    o();
                    return;
                default:
                    throw new IllegalStateException();
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.offline.d$d, reason: collision with other inner class name */
    public interface InterfaceC0310d {
        default void onDownloadChanged(d dVar, com.google.android.exoplayer2.offline.b bVar, @Nullable Exception exc) {
        }

        default void onDownloadRemoved(d dVar, com.google.android.exoplayer2.offline.b bVar) {
        }

        default void onDownloadsPausedChanged(d dVar, boolean z10) {
        }

        default void onIdle(d dVar) {
        }

        default void onInitialized(d dVar) {
        }

        default void onRequirementsStateChanged(d dVar, Requirements requirements, int i10) {
        }

        default void onWaitingForRequirementsChanged(d dVar, boolean z10) {
        }
    }

    private static class e extends Thread implements h.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DownloadRequest f23480a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final h f23481b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final m f23482c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f23483e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f23484f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private volatile c f23485g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private volatile boolean f23486h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Exception f23487i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f23488j;

        private static int e(int i10) {
            return Math.min((i10 - 1) * 1000, 5000);
        }

        public void cancel(boolean z10) {
            if (z10) {
                this.f23485g = null;
            }
            if (this.f23486h) {
                return;
            }
            this.f23486h = true;
            this.f23481b.cancel();
            interrupt();
        }

        @Override // com.google.android.exoplayer2.offline.h.a
        public void onProgress(long j10, long j11, float f10) {
            this.f23482c.f82835a = j11;
            this.f23482c.f82836b = f10;
            if (j10 != this.f23488j) {
                this.f23488j = j10;
                c cVar = this.f23485g;
                if (cVar != null) {
                    cVar.obtainMessage(10, (int) (j10 >> 32), (int) j10, this).sendToTarget();
                }
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                if (this.f23483e) {
                    this.f23481b.remove();
                } else {
                    long j10 = -1;
                    int i10 = 0;
                    while (!this.f23486h) {
                        try {
                            this.f23481b.download(this);
                            break;
                        } catch (IOException e10) {
                            if (!this.f23486h) {
                                long j11 = this.f23482c.f82835a;
                                if (j11 != j10) {
                                    i10 = 0;
                                    j10 = j11;
                                }
                                i10++;
                                if (i10 > this.f23484f) {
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
                this.f23487i = e11;
            }
            c cVar = this.f23485g;
            if (cVar != null) {
                cVar.obtainMessage(9, this).sendToTarget();
            }
        }

        private e(DownloadRequest downloadRequest, h hVar, m mVar, boolean z10, int i10, c cVar) {
            this.f23480a = downloadRequest;
            this.f23481b = hVar;
            this.f23482c = mVar;
            this.f23483e = z10;
            this.f23484f = i10;
            this.f23485g = cVar;
            this.f23488j = -1L;
        }
    }

    @Deprecated
    public d(Context context, j2.a aVar, Cache cache, c.a aVar2) {
        this(context, aVar, cache, aVar2, new androidx.media3.exoplayer.offline.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c(Message message) {
        int i10 = message.what;
        if (i10 == 0) {
            g((List) message.obj);
        } else if (i10 == 1) {
            h(message.arg1, message.arg2);
        } else {
            if (i10 != 2) {
                throw new IllegalStateException();
            }
            f((b) message.obj);
        }
        return true;
    }

    static com.google.android.exoplayer2.offline.b d(com.google.android.exoplayer2.offline.b bVar, DownloadRequest downloadRequest, int i10, long j10) {
        int i11;
        int i12 = bVar.f23438b;
        long j11 = (i12 == 5 || bVar.isTerminalState()) ? j10 : bVar.f23439c;
        if (i12 == 5 || i12 == 7) {
            i11 = 7;
        } else {
            i11 = i10 != 0 ? 1 : 0;
        }
        return new com.google.android.exoplayer2.offline.b(bVar.f23437a.copyWithMergedRequest(downloadRequest), i11, j11, j10, -1L, i10, 0);
    }

    private void e() {
        Iterator it = this.f23452f.iterator();
        while (it.hasNext()) {
            ((InterfaceC0310d) it.next()).onWaitingForRequirementsChanged(this, this.f23460n);
        }
    }

    private void f(b bVar) {
        this.f23461o = Collections.unmodifiableList(bVar.f23465c);
        com.google.android.exoplayer2.offline.b bVar2 = bVar.f23463a;
        boolean zK = k();
        if (bVar.f23464b) {
            Iterator it = this.f23452f.iterator();
            while (it.hasNext()) {
                ((InterfaceC0310d) it.next()).onDownloadRemoved(this, bVar2);
            }
        } else {
            Iterator it2 = this.f23452f.iterator();
            while (it2.hasNext()) {
                ((InterfaceC0310d) it2.next()).onDownloadChanged(this, bVar2, bVar.f23466d);
            }
        }
        if (zK) {
            e();
        }
    }

    private void g(List list) {
        this.f23455i = true;
        this.f23461o = Collections.unmodifiableList(list);
        boolean zK = k();
        Iterator it = this.f23452f.iterator();
        while (it.hasNext()) {
            ((InterfaceC0310d) it.next()).onInitialized(this);
        }
        if (zK) {
            e();
        }
    }

    private void h(int i10, int i11) {
        this.f23453g -= i10;
        this.f23454h = i11;
        if (isIdle()) {
            Iterator it = this.f23452f.iterator();
            while (it.hasNext()) {
                ((InterfaceC0310d) it.next()).onIdle(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(w2.a aVar, int i10) {
        Requirements requirements = aVar.getRequirements();
        if (this.f23459m != i10) {
            this.f23459m = i10;
            this.f23453g++;
            this.f23450d.obtainMessage(2, i10, 0).sendToTarget();
        }
        boolean zK = k();
        Iterator it = this.f23452f.iterator();
        while (it.hasNext()) {
            ((InterfaceC0310d) it.next()).onRequirementsStateChanged(this, requirements, i10);
        }
        if (zK) {
            e();
        }
    }

    private void j(boolean z10) {
        if (this.f23456j == z10) {
            return;
        }
        this.f23456j = z10;
        this.f23453g++;
        this.f23450d.obtainMessage(1, z10 ? 1 : 0, 0).sendToTarget();
        boolean zK = k();
        Iterator it = this.f23452f.iterator();
        while (it.hasNext()) {
            ((InterfaceC0310d) it.next()).onDownloadsPausedChanged(this, z10);
        }
        if (zK) {
            e();
        }
    }

    private boolean k() {
        boolean z10;
        if (this.f23456j || this.f23459m == 0) {
            z10 = false;
        } else {
            for (int i10 = 0; i10 < this.f23461o.size(); i10++) {
                if (((com.google.android.exoplayer2.offline.b) this.f23461o.get(i10)).f23438b == 0) {
                    z10 = true;
                    break;
                }
            }
            z10 = false;
        }
        boolean z11 = this.f23460n != z10;
        this.f23460n = z10;
        return z11;
    }

    public void addDownload(DownloadRequest downloadRequest) {
        addDownload(downloadRequest, 0);
    }

    public void addListener(InterfaceC0310d interfaceC0310d) {
        Assertions.checkNotNull(interfaceC0310d);
        this.f23452f.add(interfaceC0310d);
    }

    public Looper getApplicationLooper() {
        return this.f23449c.getLooper();
    }

    public List<com.google.android.exoplayer2.offline.b> getCurrentDownloads() {
        return this.f23461o;
    }

    public j getDownloadIndex() {
        return this.f23448b;
    }

    public boolean getDownloadsPaused() {
        return this.f23456j;
    }

    public int getMaxParallelDownloads() {
        return this.f23457k;
    }

    public int getMinRetryCount() {
        return this.f23458l;
    }

    public int getNotMetRequirements() {
        return this.f23459m;
    }

    public Requirements getRequirements() {
        return this.f23462p.getRequirements();
    }

    public boolean isIdle() {
        return this.f23454h == 0 && this.f23453g == 0;
    }

    public boolean isInitialized() {
        return this.f23455i;
    }

    public boolean isWaitingForRequirements() {
        return this.f23460n;
    }

    public void pauseDownloads() {
        j(true);
    }

    public void release() {
        synchronized (this.f23450d) {
            try {
                c cVar = this.f23450d;
                if (cVar.f23467a) {
                    return;
                }
                cVar.sendEmptyMessage(12);
                boolean z10 = false;
                while (true) {
                    c cVar2 = this.f23450d;
                    if (cVar2.f23467a) {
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
                this.f23449c.removeCallbacksAndMessages(null);
                this.f23462p.stop();
                this.f23461o = Collections.emptyList();
                this.f23453g = 0;
                this.f23454h = 0;
                this.f23455i = false;
                this.f23459m = 0;
                this.f23460n = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void removeAllDownloads() {
        this.f23453g++;
        this.f23450d.obtainMessage(8).sendToTarget();
    }

    public void removeDownload(String str) {
        this.f23453g++;
        this.f23450d.obtainMessage(7, str).sendToTarget();
    }

    public void removeListener(InterfaceC0310d interfaceC0310d) {
        this.f23452f.remove(interfaceC0310d);
    }

    public void resumeDownloads() {
        j(false);
    }

    public void setMaxParallelDownloads(@IntRange(from = 1) int i10) {
        Assertions.checkArgument(i10 > 0);
        if (this.f23457k == i10) {
            return;
        }
        this.f23457k = i10;
        this.f23453g++;
        this.f23450d.obtainMessage(4, i10, 0).sendToTarget();
    }

    public void setMinRetryCount(int i10) {
        Assertions.checkArgument(i10 >= 0);
        if (this.f23458l == i10) {
            return;
        }
        this.f23458l = i10;
        this.f23453g++;
        this.f23450d.obtainMessage(5, i10, 0).sendToTarget();
    }

    public void setRequirements(Requirements requirements) {
        if (requirements.equals(this.f23462p.getRequirements())) {
            return;
        }
        this.f23462p.stop();
        w2.a aVar = new w2.a(this.f23447a, this.f23451e, requirements);
        this.f23462p = aVar;
        i(this.f23462p, aVar.start());
    }

    public void setStopReason(@Nullable String str, int i10) {
        this.f23453g++;
        this.f23450d.obtainMessage(3, i10, 0, str).sendToTarget();
    }

    public d(Context context, j2.a aVar, Cache cache, c.a aVar2, Executor executor) {
        this(context, new com.google.android.exoplayer2.offline.a(aVar), new v2.a(new a.c().setCache(cache).setUpstreamDataSourceFactory(aVar2), executor));
    }

    public void addDownload(DownloadRequest downloadRequest, int i10) {
        this.f23453g++;
        this.f23450d.obtainMessage(6, i10, 0, downloadRequest).sendToTarget();
    }

    public d(Context context, p pVar, n nVar) {
        this.f23447a = context.getApplicationContext();
        this.f23448b = pVar;
        this.f23457k = 3;
        this.f23458l = 5;
        this.f23456j = true;
        this.f23461o = Collections.emptyList();
        this.f23452f = new CopyOnWriteArraySet();
        Handler handlerCreateHandlerForCurrentOrMainLooper = Util.createHandlerForCurrentOrMainLooper(new Handler.Callback() { // from class: v2.k
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f82833a.c(message);
            }
        });
        this.f23449c = handlerCreateHandlerForCurrentOrMainLooper;
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:DownloadManager");
        handlerThread.start();
        c cVar = new c(handlerThread, pVar, nVar, handlerCreateHandlerForCurrentOrMainLooper, this.f23457k, this.f23458l, this.f23456j);
        this.f23450d = cVar;
        a.c cVar2 = new a.c() { // from class: v2.l
            @Override // w2.a.c
            public final void onRequirementsStateChanged(w2.a aVar, int i10) {
                this.f82834a.i(aVar, i10);
            }
        };
        this.f23451e = cVar2;
        w2.a aVar = new w2.a(context, cVar2, f23446q);
        this.f23462p = aVar;
        int iStart = aVar.start();
        this.f23459m = iStart;
        this.f23453g = 1;
        cVar.obtainMessage(0, iStart, 0).sendToTarget();
    }
}
