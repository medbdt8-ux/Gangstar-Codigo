package com.google.android.exoplayer2.analytics;

import android.util.Base64;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.analytics.a;
import com.google.android.exoplayer2.analytics.d;
import com.google.android.exoplayer2.s3;
import com.google.android.exoplayer2.source.w;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.k;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final k f21386h = new k() { // from class: i2.t1
        @Override // com.google.common.base.k
        public final Object get() {
            return com.google.android.exoplayer2.analytics.c.d();
        }
    };

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Random f21387i = new Random();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s3.d f21388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s3.b f21389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap f21390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final k f21391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private d.a f21392e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private s3 f21393f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f21394g;

    private final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f21395a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f21396b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f21397c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private w.b f21398d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f21399e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f21400f;

        public a(String str, int i10, @Nullable w.b bVar) {
            this.f21395a = str;
            this.f21396b = i10;
            this.f21397c = bVar == null ? -1L : bVar.f23927d;
            if (bVar == null || !bVar.isAd()) {
                return;
            }
            this.f21398d = bVar;
        }

        private int i(s3 s3Var, s3 s3Var2, int i10) {
            if (i10 >= s3Var.getWindowCount()) {
                if (i10 < s3Var2.getWindowCount()) {
                    return i10;
                }
                return -1;
            }
            s3Var.getWindow(i10, c.this.f21388a);
            for (int i11 = c.this.f21388a.f23576p; i11 <= c.this.f21388a.f23577q; i11++) {
                int indexOfPeriod = s3Var2.getIndexOfPeriod(s3Var.getUidOfPeriod(i11));
                if (indexOfPeriod != -1) {
                    return s3Var2.getPeriod(indexOfPeriod, c.this.f21389b).f23549c;
                }
            }
            return -1;
        }

        public boolean belongsToSession(int i10, @Nullable w.b bVar) {
            if (bVar == null) {
                return i10 == this.f21396b;
            }
            w.b bVar2 = this.f21398d;
            return bVar2 == null ? !bVar.isAd() && bVar.f23927d == this.f21397c : bVar.f23927d == bVar2.f23927d && bVar.f23925b == bVar2.f23925b && bVar.f23926c == bVar2.f23926c;
        }

        public boolean isFinishedAtEventTime(a.C0302a c0302a) {
            w.b bVar = c0302a.f21362d;
            if (bVar == null) {
                return this.f21396b != c0302a.f21361c;
            }
            long j10 = this.f21397c;
            if (j10 == -1) {
                return false;
            }
            if (bVar.f23927d > j10) {
                return true;
            }
            if (this.f21398d == null) {
                return false;
            }
            int indexOfPeriod = c0302a.f21360b.getIndexOfPeriod(bVar.f23924a);
            int indexOfPeriod2 = c0302a.f21360b.getIndexOfPeriod(this.f21398d.f23924a);
            w.b bVar2 = c0302a.f21362d;
            if (bVar2.f23927d < this.f21398d.f23927d || indexOfPeriod < indexOfPeriod2) {
                return false;
            }
            if (indexOfPeriod > indexOfPeriod2) {
                return true;
            }
            if (!bVar2.isAd()) {
                int i10 = c0302a.f21362d.f23928e;
                return i10 == -1 || i10 > this.f21398d.f23925b;
            }
            w.b bVar3 = c0302a.f21362d;
            int i11 = bVar3.f23925b;
            int i12 = bVar3.f23926c;
            w.b bVar4 = this.f21398d;
            int i13 = bVar4.f23925b;
            if (i11 <= i13) {
                return i11 == i13 && i12 > bVar4.f23926c;
            }
            return true;
        }

        public void maybeSetWindowSequenceNumber(int i10, @Nullable w.b bVar) {
            if (this.f21397c == -1 && i10 == this.f21396b && bVar != null) {
                this.f21397c = bVar.f23927d;
            }
        }

        public boolean tryResolvingToNewTimeline(s3 s3Var, s3 s3Var2) {
            int i10 = i(s3Var, s3Var2, this.f21396b);
            this.f21396b = i10;
            if (i10 == -1) {
                return false;
            }
            w.b bVar = this.f21398d;
            return bVar == null || s3Var2.getIndexOfPeriod(bVar.f23924a) != -1;
        }
    }

    public c() {
        this(f21386h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String d() {
        byte[] bArr = new byte[12];
        f21387i.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }

    private a e(int i10, w.b bVar) {
        a aVar = null;
        long j10 = Long.MAX_VALUE;
        for (a aVar2 : this.f21390c.values()) {
            aVar2.maybeSetWindowSequenceNumber(i10, bVar);
            if (aVar2.belongsToSession(i10, bVar)) {
                long j11 = aVar2.f21397c;
                if (j11 == -1 || j11 < j10) {
                    aVar = aVar2;
                    j10 = j11;
                } else if (j11 == j10 && ((a) Util.castNonNull(aVar)).f21398d != null && aVar2.f21398d != null) {
                    aVar = aVar2;
                }
            }
        }
        if (aVar != null) {
            return aVar;
        }
        String str = (String) this.f21391d.get();
        a aVar3 = new a(str, i10, bVar);
        this.f21390c.put(str, aVar3);
        return aVar3;
    }

    private void f(a.C0302a c0302a) {
        if (c0302a.f21360b.isEmpty()) {
            this.f21394g = null;
            return;
        }
        a aVar = (a) this.f21390c.get(this.f21394g);
        a aVarE = e(c0302a.f21361c, c0302a.f21362d);
        this.f21394g = aVarE.f21395a;
        updateSessions(c0302a);
        w.b bVar = c0302a.f21362d;
        if (bVar == null || !bVar.isAd()) {
            return;
        }
        if (aVar != null && aVar.f21397c == c0302a.f21362d.f23927d && aVar.f21398d != null && aVar.f21398d.f23925b == c0302a.f21362d.f23925b && aVar.f21398d.f23926c == c0302a.f21362d.f23926c) {
            return;
        }
        w.b bVar2 = c0302a.f21362d;
        this.f21392e.onAdPlaybackStarted(c0302a, e(c0302a.f21361c, new w.b(bVar2.f23924a, bVar2.f23927d)).f21395a, aVarE.f21395a);
    }

    @Override // com.google.android.exoplayer2.analytics.d
    public synchronized boolean belongsToSession(a.C0302a c0302a, String str) {
        a aVar = (a) this.f21390c.get(str);
        if (aVar == null) {
            return false;
        }
        aVar.maybeSetWindowSequenceNumber(c0302a.f21361c, c0302a.f21362d);
        return aVar.belongsToSession(c0302a.f21361c, c0302a.f21362d);
    }

    @Override // com.google.android.exoplayer2.analytics.d
    public synchronized void finishAllSessions(a.C0302a c0302a) {
        d.a aVar;
        this.f21394g = null;
        Iterator it = this.f21390c.values().iterator();
        while (it.hasNext()) {
            a aVar2 = (a) it.next();
            it.remove();
            if (aVar2.f21399e && (aVar = this.f21392e) != null) {
                aVar.onSessionFinished(c0302a, aVar2.f21395a, false);
            }
        }
    }

    @Override // com.google.android.exoplayer2.analytics.d
    @Nullable
    public synchronized String getActiveSessionId() {
        return this.f21394g;
    }

    @Override // com.google.android.exoplayer2.analytics.d
    public synchronized String getSessionForMediaPeriodId(s3 s3Var, w.b bVar) {
        return e(s3Var.getPeriodByUid(bVar.f23924a, this.f21389b).f23549c, bVar).f21395a;
    }

    @Override // com.google.android.exoplayer2.analytics.d
    public void setListener(d.a aVar) {
        this.f21392e = aVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0044, code lost:
    
        if (r25.f21362d.f23927d < r2.f21397c) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d7  */
    @Override // com.google.android.exoplayer2.analytics.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void updateSessions(com.google.android.exoplayer2.analytics.a.C0302a r25) {
        /*
            Method dump skipped, instruction units count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.analytics.c.updateSessions(com.google.android.exoplayer2.analytics.a$a):void");
    }

    @Override // com.google.android.exoplayer2.analytics.d
    public synchronized void updateSessionsWithDiscontinuity(a.C0302a c0302a, int i10) {
        try {
            Assertions.checkNotNull(this.f21392e);
            boolean z10 = i10 == 0;
            Iterator it = this.f21390c.values().iterator();
            while (it.hasNext()) {
                a aVar = (a) it.next();
                if (aVar.isFinishedAtEventTime(c0302a)) {
                    it.remove();
                    if (aVar.f21399e) {
                        boolean zEquals = aVar.f21395a.equals(this.f21394g);
                        boolean z11 = z10 && zEquals && aVar.f21400f;
                        if (zEquals) {
                            this.f21394g = null;
                        }
                        this.f21392e.onSessionFinished(c0302a, aVar.f21395a, z11);
                    }
                }
            }
            f(c0302a);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.analytics.d
    public synchronized void updateSessionsWithTimelineChange(a.C0302a c0302a) {
        try {
            Assertions.checkNotNull(this.f21392e);
            s3 s3Var = this.f21393f;
            this.f21393f = c0302a.f21360b;
            Iterator it = this.f21390c.values().iterator();
            while (it.hasNext()) {
                a aVar = (a) it.next();
                if (!aVar.tryResolvingToNewTimeline(s3Var, this.f21393f) || aVar.isFinishedAtEventTime(c0302a)) {
                    it.remove();
                    if (aVar.f21399e) {
                        if (aVar.f21395a.equals(this.f21394g)) {
                            this.f21394g = null;
                        }
                        this.f21392e.onSessionFinished(c0302a, aVar.f21395a, false);
                    }
                }
            }
            f(c0302a);
        } catch (Throwable th) {
            throw th;
        }
    }

    public c(k kVar) {
        this.f21391d = kVar;
        this.f21388a = new s3.d();
        this.f21389b = new s3.b();
        this.f21390c = new HashMap();
        this.f21393f = s3.f23544a;
    }
}
