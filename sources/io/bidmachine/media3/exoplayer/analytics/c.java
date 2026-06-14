package io.bidmachine.media3.exoplayer.analytics;

import android.util.Base64;
import androidx.annotation.Nullable;
import com.google.common.base.k;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.analytics.a;
import io.bidmachine.media3.exoplayer.analytics.d;
import io.bidmachine.media3.exoplayer.source.z;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* JADX INFO: loaded from: classes9.dex */
public final class c implements d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final k f58689i = new k() { // from class: r7.v1
        @Override // com.google.common.base.k
        public final Object get() {
            return io.bidmachine.media3.exoplayer.analytics.c.f();
        }
    };

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Random f58690j = new Random();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Timeline.Window f58691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Timeline.Period f58692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap f58693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final k f58694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private d.a f58695e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Timeline f58696f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f58697g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f58698h;

    private final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f58699a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f58700b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f58701c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private z.b f58702d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f58703e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f58704f;

        public a(String str, int i10, @Nullable z.b bVar) {
            this.f58699a = str;
            this.f58700b = i10;
            this.f58701c = bVar == null ? -1L : bVar.f60803d;
            if (bVar == null || !bVar.isAd()) {
                return;
            }
            this.f58702d = bVar;
        }

        private int i(Timeline timeline, Timeline timeline2, int i10) {
            if (i10 >= timeline.getWindowCount()) {
                if (i10 < timeline2.getWindowCount()) {
                    return i10;
                }
                return -1;
            }
            timeline.getWindow(i10, c.this.f58691a);
            for (int i11 = c.this.f58691a.f57678n; i11 <= c.this.f58691a.f57679o; i11++) {
                int indexOfPeriod = timeline2.getIndexOfPeriod(timeline.getUidOfPeriod(i11));
                if (indexOfPeriod != -1) {
                    return timeline2.getPeriod(indexOfPeriod, c.this.f58692b).f57650c;
                }
            }
            return -1;
        }

        public boolean belongsToSession(int i10, @Nullable z.b bVar) {
            if (bVar == null) {
                return i10 == this.f58700b;
            }
            z.b bVar2 = this.f58702d;
            return bVar2 == null ? !bVar.isAd() && bVar.f60803d == this.f58701c : bVar.f60803d == bVar2.f60803d && bVar.f60801b == bVar2.f60801b && bVar.f60802c == bVar2.f60802c;
        }

        public boolean isFinishedAtEventTime(a.C0837a c0837a) {
            z.b bVar = c0837a.f58665d;
            if (bVar == null) {
                return this.f58700b != c0837a.f58664c;
            }
            long j10 = this.f58701c;
            if (j10 == -1) {
                return false;
            }
            if (bVar.f60803d > j10) {
                return true;
            }
            if (this.f58702d == null) {
                return false;
            }
            int indexOfPeriod = c0837a.f58663b.getIndexOfPeriod(bVar.f60800a);
            int indexOfPeriod2 = c0837a.f58663b.getIndexOfPeriod(this.f58702d.f60800a);
            z.b bVar2 = c0837a.f58665d;
            if (bVar2.f60803d < this.f58702d.f60803d || indexOfPeriod < indexOfPeriod2) {
                return false;
            }
            if (indexOfPeriod > indexOfPeriod2) {
                return true;
            }
            if (!bVar2.isAd()) {
                int i10 = c0837a.f58665d.f60804e;
                return i10 == -1 || i10 > this.f58702d.f60801b;
            }
            z.b bVar3 = c0837a.f58665d;
            int i11 = bVar3.f60801b;
            int i12 = bVar3.f60802c;
            z.b bVar4 = this.f58702d;
            int i13 = bVar4.f60801b;
            if (i11 <= i13) {
                return i11 == i13 && i12 > bVar4.f60802c;
            }
            return true;
        }

        public void maybeSetWindowSequenceNumber(int i10, @Nullable z.b bVar) {
            if (this.f58701c != -1 || i10 != this.f58700b || bVar == null || bVar.f60803d < c.this.g()) {
                return;
            }
            this.f58701c = bVar.f60803d;
        }

        public boolean tryResolvingToNewTimeline(Timeline timeline, Timeline timeline2) {
            int i10 = i(timeline, timeline2, this.f58700b);
            this.f58700b = i10;
            if (i10 == -1) {
                return false;
            }
            z.b bVar = this.f58702d;
            return bVar == null || timeline2.getIndexOfPeriod(bVar.f60800a) != -1;
        }
    }

    public c() {
        this(f58689i);
    }

    private void e(a aVar) {
        if (aVar.f58701c != -1) {
            this.f58698h = aVar.f58701c;
        }
        this.f58697g = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String f() {
        byte[] bArr = new byte[12];
        f58690j.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long g() {
        a aVar = (a) this.f58693c.get(this.f58697g);
        return (aVar == null || aVar.f58701c == -1) ? this.f58698h + 1 : aVar.f58701c;
    }

    private a h(int i10, z.b bVar) {
        a aVar = null;
        long j10 = Long.MAX_VALUE;
        for (a aVar2 : this.f58693c.values()) {
            aVar2.maybeSetWindowSequenceNumber(i10, bVar);
            if (aVar2.belongsToSession(i10, bVar)) {
                long j11 = aVar2.f58701c;
                if (j11 == -1 || j11 < j10) {
                    aVar = aVar2;
                    j10 = j11;
                } else if (j11 == j10 && ((a) Util.castNonNull(aVar)).f58702d != null && aVar2.f58702d != null) {
                    aVar = aVar2;
                }
            }
        }
        if (aVar != null) {
            return aVar;
        }
        String str = (String) this.f58694d.get();
        a aVar3 = new a(str, i10, bVar);
        this.f58693c.put(str, aVar3);
        return aVar3;
    }

    private void i(a.C0837a c0837a) {
        if (c0837a.f58663b.isEmpty()) {
            String str = this.f58697g;
            if (str != null) {
                e((a) Assertions.checkNotNull((a) this.f58693c.get(str)));
                return;
            }
            return;
        }
        a aVar = (a) this.f58693c.get(this.f58697g);
        a aVarH = h(c0837a.f58664c, c0837a.f58665d);
        this.f58697g = aVarH.f58699a;
        updateSessions(c0837a);
        z.b bVar = c0837a.f58665d;
        if (bVar == null || !bVar.isAd()) {
            return;
        }
        if (aVar != null && aVar.f58701c == c0837a.f58665d.f60803d && aVar.f58702d != null && aVar.f58702d.f60801b == c0837a.f58665d.f60801b && aVar.f58702d.f60802c == c0837a.f58665d.f60802c) {
            return;
        }
        z.b bVar2 = c0837a.f58665d;
        this.f58695e.onAdPlaybackStarted(c0837a, h(c0837a.f58664c, new z.b(bVar2.f60800a, bVar2.f60803d)).f58699a, aVarH.f58699a);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.d
    public synchronized boolean belongsToSession(a.C0837a c0837a, String str) {
        a aVar = (a) this.f58693c.get(str);
        if (aVar == null) {
            return false;
        }
        aVar.maybeSetWindowSequenceNumber(c0837a.f58664c, c0837a.f58665d);
        return aVar.belongsToSession(c0837a.f58664c, c0837a.f58665d);
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.d
    public synchronized void finishAllSessions(a.C0837a c0837a) {
        d.a aVar;
        try {
            String str = this.f58697g;
            if (str != null) {
                e((a) Assertions.checkNotNull((a) this.f58693c.get(str)));
            }
            Iterator it = this.f58693c.values().iterator();
            while (it.hasNext()) {
                a aVar2 = (a) it.next();
                it.remove();
                if (aVar2.f58703e && (aVar = this.f58695e) != null) {
                    aVar.onSessionFinished(c0837a, aVar2.f58699a, false);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.d
    @Nullable
    public synchronized String getActiveSessionId() {
        return this.f58697g;
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.d
    public synchronized String getSessionForMediaPeriodId(Timeline timeline, z.b bVar) {
        return h(timeline.getPeriodByUid(bVar.f60800a, this.f58692b).f57650c, bVar).f58699a;
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.d
    public void setListener(d.a aVar) {
        this.f58695e = aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00de A[Catch: all -> 0x0044, TryCatch #0 {, blocks: (B:4:0x0005, B:8:0x0014, B:10:0x0018, B:15:0x0024, B:17:0x0030, B:19:0x003a, B:25:0x0047, B:27:0x0053, B:28:0x0059, B:30:0x005e, B:32:0x0064, B:34:0x007d, B:36:0x00d8, B:38:0x00de, B:40:0x00f4, B:42:0x0100, B:44:0x0106), top: B:49:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f0  */
    @Override // io.bidmachine.media3.exoplayer.analytics.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void updateSessions(io.bidmachine.media3.exoplayer.analytics.a.C0837a r25) {
        /*
            Method dump skipped, instruction units count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.exoplayer.analytics.c.updateSessions(io.bidmachine.media3.exoplayer.analytics.a$a):void");
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.d
    public synchronized void updateSessionsWithDiscontinuity(a.C0837a c0837a, int i10) {
        try {
            Assertions.checkNotNull(this.f58695e);
            boolean z10 = i10 == 0;
            Iterator it = this.f58693c.values().iterator();
            while (it.hasNext()) {
                a aVar = (a) it.next();
                if (aVar.isFinishedAtEventTime(c0837a)) {
                    it.remove();
                    if (aVar.f58703e) {
                        boolean zEquals = aVar.f58699a.equals(this.f58697g);
                        boolean z11 = z10 && zEquals && aVar.f58704f;
                        if (zEquals) {
                            e(aVar);
                        }
                        this.f58695e.onSessionFinished(c0837a, aVar.f58699a, z11);
                    }
                }
            }
            i(c0837a);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // io.bidmachine.media3.exoplayer.analytics.d
    public synchronized void updateSessionsWithTimelineChange(a.C0837a c0837a) {
        try {
            Assertions.checkNotNull(this.f58695e);
            Timeline timeline = this.f58696f;
            this.f58696f = c0837a.f58663b;
            Iterator it = this.f58693c.values().iterator();
            while (it.hasNext()) {
                a aVar = (a) it.next();
                if (!aVar.tryResolvingToNewTimeline(timeline, this.f58696f) || aVar.isFinishedAtEventTime(c0837a)) {
                    it.remove();
                    if (aVar.f58703e) {
                        if (aVar.f58699a.equals(this.f58697g)) {
                            e(aVar);
                        }
                        this.f58695e.onSessionFinished(c0837a, aVar.f58699a, false);
                    }
                }
            }
            i(c0837a);
        } catch (Throwable th) {
            throw th;
        }
    }

    public c(k kVar) {
        this.f58694d = kVar;
        this.f58691a = new Timeline.Window();
        this.f58692b = new Timeline.Period();
        this.f58693c = new HashMap();
        this.f58696f = Timeline.f57639a;
        this.f58698h = -1L;
    }
}
