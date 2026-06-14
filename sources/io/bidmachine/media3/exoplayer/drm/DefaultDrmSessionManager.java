package io.bidmachine.media3.exoplayer.drm;

import android.media.ResourceBusyException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Sets;
import com.google.common.collect.z5;
import io.bidmachine.media3.common.C;
import io.bidmachine.media3.common.DrmInitData;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MimeTypes;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.drm.DefaultDrmSession;
import io.bidmachine.media3.exoplayer.drm.DrmSession;
import io.bidmachine.media3.exoplayer.drm.p;
import io.bidmachine.media3.exoplayer.drm.q;
import io.bidmachine.media3.exoplayer.drm.u;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import r7.b2;

/* JADX INFO: loaded from: classes9.dex */
public class DefaultDrmSessionManager implements q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final UUID f59217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final u.f f59218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f0 f59219d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashMap f59220e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f59221f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int[] f59222g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f59223h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final f f59224i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final io.bidmachine.media3.exoplayer.upstream.d f59225j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final g f59226k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f59227l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List f59228m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Set f59229n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Set f59230o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f59231p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private u f59232q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private DefaultDrmSession f59233r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private DefaultDrmSession f59234s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Looper f59235t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Handler f59236u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f59237v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private byte[] f59238w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private b2 f59239x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    volatile d f59240y;

    public static final class MissingSchemeDataException extends Exception {
        private MissingSchemeDataException(UUID uuid) {
            super("Media does not support uuid: " + uuid);
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f59244d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HashMap f59241a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private UUID f59242b = C.f57225d;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private u.f f59243c = FrameworkMediaDrm.f59259d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int[] f59245e = new int[0];

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f59246f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private io.bidmachine.media3.exoplayer.upstream.d f59247g = new io.bidmachine.media3.exoplayer.upstream.c();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f59248h = 300000;

        public DefaultDrmSessionManager build(f0 f0Var) {
            return new DefaultDrmSessionManager(this.f59242b, this.f59243c, f0Var, this.f59241a, this.f59244d, this.f59245e, this.f59246f, this.f59247g, this.f59248h);
        }

        public b setKeyRequestParameters(@Nullable Map<String, String> map) {
            this.f59241a.clear();
            if (map != null) {
                this.f59241a.putAll(map);
            }
            return this;
        }

        public b setLoadErrorHandlingPolicy(io.bidmachine.media3.exoplayer.upstream.d dVar) {
            this.f59247g = (io.bidmachine.media3.exoplayer.upstream.d) Assertions.checkNotNull(dVar);
            return this;
        }

        public b setMultiSession(boolean z10) {
            this.f59244d = z10;
            return this;
        }

        public b setPlayClearSamplesWithoutKeys(boolean z10) {
            this.f59246f = z10;
            return this;
        }

        public b setSessionKeepaliveMs(long j10) {
            Assertions.checkArgument(j10 > 0 || j10 == -9223372036854775807L);
            this.f59248h = j10;
            return this;
        }

        public b setUseDrmSessionsForClearContent(int... iArr) {
            for (int i10 : iArr) {
                boolean z10 = true;
                if (i10 != 2 && i10 != 1) {
                    z10 = false;
                }
                Assertions.checkArgument(z10);
            }
            this.f59245e = (int[]) iArr.clone();
            return this;
        }

        public b setUuidAndExoMediaDrmProvider(UUID uuid, u.f fVar) {
            this.f59242b = (UUID) Assertions.checkNotNull(uuid);
            this.f59243c = (u.f) Assertions.checkNotNull(fVar);
            return this;
        }
    }

    private class c implements u.c {
        private c() {
        }

        @Override // io.bidmachine.media3.exoplayer.drm.u.c
        public void onEvent(u uVar, @Nullable byte[] bArr, int i10, int i11, @Nullable byte[] bArr2) {
            ((d) Assertions.checkNotNull(DefaultDrmSessionManager.this.f59240y)).obtainMessage(i10, bArr).sendToTarget();
        }
    }

    private class d extends Handler {
        public d(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            byte[] bArr = (byte[]) message.obj;
            if (bArr == null) {
                return;
            }
            for (DefaultDrmSession defaultDrmSession : DefaultDrmSessionManager.this.f59228m) {
                if (defaultDrmSession.hasSessionId(bArr)) {
                    defaultDrmSession.s(message.what);
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class e implements q.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p.a f59251b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private DrmSession f59252c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f59253d;

        public e(@Nullable p.a aVar) {
            this.f59251b = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(Format format) {
            if (DefaultDrmSessionManager.this.f59231p == 0 || this.f59253d) {
                return;
            }
            DefaultDrmSessionManager defaultDrmSessionManager = DefaultDrmSessionManager.this;
            this.f59252c = defaultDrmSessionManager.o((Looper) Assertions.checkNotNull(defaultDrmSessionManager.f59235t), this.f59251b, format, false);
            DefaultDrmSessionManager.this.f59229n.add(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e() {
            if (this.f59253d) {
                return;
            }
            DrmSession drmSession = this.f59252c;
            if (drmSession != null) {
                drmSession.release(this.f59251b);
            }
            DefaultDrmSessionManager.this.f59229n.remove(this);
            this.f59253d = true;
        }

        public void acquire(final Format format) {
            ((Handler) Assertions.checkNotNull(DefaultDrmSessionManager.this.f59236u)).post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.drm.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f59281a.d(format);
                }
            });
        }

        @Override // io.bidmachine.media3.exoplayer.drm.q.b
        public void release() {
            Util.postOrRun((Handler) Assertions.checkNotNull(DefaultDrmSessionManager.this.f59236u), new Runnable() { // from class: io.bidmachine.media3.exoplayer.drm.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f59280a.e();
                }
            });
        }
    }

    private class f implements DefaultDrmSession.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set f59255a = new HashSet();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private DefaultDrmSession f59256b;

        public f() {
        }

        @Override // io.bidmachine.media3.exoplayer.drm.DefaultDrmSession.a
        public void onProvisionCompleted() {
            this.f59256b = null;
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) this.f59255a);
            this.f59255a.clear();
            z5 it = immutableListCopyOf.iterator();
            while (it.hasNext()) {
                ((DefaultDrmSession) it.next()).t();
            }
        }

        @Override // io.bidmachine.media3.exoplayer.drm.DefaultDrmSession.a
        public void onProvisionError(Exception exc, boolean z10) {
            this.f59256b = null;
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) this.f59255a);
            this.f59255a.clear();
            z5 it = immutableListCopyOf.iterator();
            while (it.hasNext()) {
                ((DefaultDrmSession) it.next()).u(exc, z10);
            }
        }

        public void onSessionFullyReleased(DefaultDrmSession defaultDrmSession) {
            this.f59255a.remove(defaultDrmSession);
            if (this.f59256b == defaultDrmSession) {
                this.f59256b = null;
                if (this.f59255a.isEmpty()) {
                    return;
                }
                DefaultDrmSession defaultDrmSession2 = (DefaultDrmSession) this.f59255a.iterator().next();
                this.f59256b = defaultDrmSession2;
                defaultDrmSession2.y();
            }
        }

        @Override // io.bidmachine.media3.exoplayer.drm.DefaultDrmSession.a
        public void provisionRequired(DefaultDrmSession defaultDrmSession) {
            this.f59255a.add(defaultDrmSession);
            if (this.f59256b != null) {
                return;
            }
            this.f59256b = defaultDrmSession;
            defaultDrmSession.y();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class g implements DefaultDrmSession.b {
        private g() {
        }

        @Override // io.bidmachine.media3.exoplayer.drm.DefaultDrmSession.b
        public void onReferenceCountDecremented(final DefaultDrmSession defaultDrmSession, int i10) {
            if (i10 == 1 && DefaultDrmSessionManager.this.f59231p > 0 && DefaultDrmSessionManager.this.f59227l != -9223372036854775807L) {
                DefaultDrmSessionManager.this.f59230o.add(defaultDrmSession);
                ((Handler) Assertions.checkNotNull(DefaultDrmSessionManager.this.f59236u)).postAtTime(new Runnable() { // from class: io.bidmachine.media3.exoplayer.drm.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        defaultDrmSession.release(null);
                    }
                }, defaultDrmSession, SystemClock.uptimeMillis() + DefaultDrmSessionManager.this.f59227l);
            } else if (i10 == 0) {
                DefaultDrmSessionManager.this.f59228m.remove(defaultDrmSession);
                if (DefaultDrmSessionManager.this.f59233r == defaultDrmSession) {
                    DefaultDrmSessionManager.this.f59233r = null;
                }
                if (DefaultDrmSessionManager.this.f59234s == defaultDrmSession) {
                    DefaultDrmSessionManager.this.f59234s = null;
                }
                DefaultDrmSessionManager.this.f59224i.onSessionFullyReleased(defaultDrmSession);
                if (DefaultDrmSessionManager.this.f59227l != -9223372036854775807L) {
                    ((Handler) Assertions.checkNotNull(DefaultDrmSessionManager.this.f59236u)).removeCallbacksAndMessages(defaultDrmSession);
                    DefaultDrmSessionManager.this.f59230o.remove(defaultDrmSession);
                }
            }
            DefaultDrmSessionManager.this.x();
        }

        @Override // io.bidmachine.media3.exoplayer.drm.DefaultDrmSession.b
        public void onReferenceCountIncremented(DefaultDrmSession defaultDrmSession, int i10) {
            if (DefaultDrmSessionManager.this.f59227l != -9223372036854775807L) {
                DefaultDrmSessionManager.this.f59230o.remove(defaultDrmSession);
                ((Handler) Assertions.checkNotNull(DefaultDrmSessionManager.this.f59236u)).removeCallbacksAndMessages(defaultDrmSession);
            }
        }
    }

    private void A(DrmSession drmSession, p.a aVar) {
        drmSession.release(aVar);
        if (this.f59227l != -9223372036854775807L) {
            drmSession.release(null);
        }
    }

    private void B(boolean z10) {
        if (z10 && this.f59235t == null) {
            Log.w("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        if (Thread.currentThread() != ((Looper) Assertions.checkNotNull(this.f59235t)).getThread()) {
            Log.w("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.f59235t.getThread().getName(), new IllegalStateException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public DrmSession o(Looper looper, p.a aVar, Format format, boolean z10) {
        List listT;
        w(looper);
        DrmInitData drmInitData = format.f57313s;
        if (drmInitData == null) {
            return v(MimeTypes.getTrackType(format.f57309o), z10);
        }
        DefaultDrmSession defaultDrmSessionS = null;
        Object[] objArr = 0;
        if (this.f59238w == null) {
            listT = t((DrmInitData) Assertions.checkNotNull(drmInitData), this.f59217b, false);
            if (listT.isEmpty()) {
                MissingSchemeDataException missingSchemeDataException = new MissingSchemeDataException(this.f59217b);
                Log.e("DefaultDrmSessionMgr", "DRM error", missingSchemeDataException);
                if (aVar != null) {
                    aVar.drmSessionManagerError(missingSchemeDataException);
                }
                return new t(new DrmSession.DrmSessionException(missingSchemeDataException, 6003));
            }
        } else {
            listT = null;
        }
        if (this.f59221f) {
            Iterator it = this.f59228m.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                DefaultDrmSession defaultDrmSession = (DefaultDrmSession) it.next();
                if (Objects.equals(defaultDrmSession.f59184a, listT)) {
                    defaultDrmSessionS = defaultDrmSession;
                    break;
                }
            }
        } else {
            defaultDrmSessionS = this.f59234s;
        }
        if (defaultDrmSessionS == null) {
            defaultDrmSessionS = s(listT, false, aVar, z10);
            if (!this.f59221f) {
                this.f59234s = defaultDrmSessionS;
            }
            this.f59228m.add(defaultDrmSessionS);
        } else {
            defaultDrmSessionS.acquire(aVar);
        }
        return defaultDrmSessionS;
    }

    private static boolean p(DrmSession drmSession) {
        if (drmSession.getState() != 1) {
            return false;
        }
        Throwable cause = ((DrmSession.DrmSessionException) Assertions.checkNotNull(drmSession.getError())).getCause();
        return (cause instanceof ResourceBusyException) || DrmUtil.isFailureToConstructResourceBusyException(cause);
    }

    private boolean q(DrmInitData drmInitData) {
        if (this.f59238w != null) {
            return true;
        }
        if (t(drmInitData, this.f59217b, true).isEmpty()) {
            if (drmInitData.f57264e != 1 || !drmInitData.get(0).matches(C.f57223b)) {
                return false;
            }
            Log.w("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + this.f59217b);
        }
        String str = drmInitData.f57263c;
        if (str == null || "cenc".equals(str)) {
            return true;
        }
        return "cbcs".equals(str) ? Util.f58026a >= 25 : ("cbc1".equals(str) || "cens".equals(str)) ? false : true;
    }

    private DefaultDrmSession r(List list, boolean z10, p.a aVar) {
        Assertions.checkNotNull(this.f59232q);
        DefaultDrmSession defaultDrmSession = new DefaultDrmSession(this.f59217b, this.f59232q, this.f59224i, this.f59226k, list, this.f59237v, this.f59223h | z10, z10, this.f59238w, this.f59220e, this.f59219d, (Looper) Assertions.checkNotNull(this.f59235t), this.f59225j, (b2) Assertions.checkNotNull(this.f59239x));
        defaultDrmSession.acquire(aVar);
        if (this.f59227l != -9223372036854775807L) {
            defaultDrmSession.acquire(null);
        }
        return defaultDrmSession;
    }

    private DefaultDrmSession s(List list, boolean z10, p.a aVar, boolean z11) {
        DefaultDrmSession defaultDrmSessionR = r(list, z10, aVar);
        if (p(defaultDrmSessionR) && !this.f59230o.isEmpty()) {
            y();
            A(defaultDrmSessionR, aVar);
            defaultDrmSessionR = r(list, z10, aVar);
        }
        if (!p(defaultDrmSessionR) || !z11 || this.f59229n.isEmpty()) {
            return defaultDrmSessionR;
        }
        z();
        if (!this.f59230o.isEmpty()) {
            y();
        }
        A(defaultDrmSessionR, aVar);
        return r(list, z10, aVar);
    }

    private static List t(DrmInitData drmInitData, UUID uuid, boolean z10) {
        ArrayList arrayList = new ArrayList(drmInitData.f57264e);
        for (int i10 = 0; i10 < drmInitData.f57264e; i10++) {
            DrmInitData.SchemeData schemeData = drmInitData.get(i10);
            if ((schemeData.matches(uuid) || (C.f57224c.equals(uuid) && schemeData.matches(C.f57223b))) && (schemeData.f57269f != null || z10)) {
                arrayList.add(schemeData);
            }
        }
        return arrayList;
    }

    private synchronized void u(Looper looper) {
        try {
            Looper looper2 = this.f59235t;
            if (looper2 == null) {
                this.f59235t = looper;
                this.f59236u = new Handler(looper);
            } else {
                Assertions.checkState(looper2 == looper);
                Assertions.checkNotNull(this.f59236u);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private DrmSession v(int i10, boolean z10) {
        u uVar = (u) Assertions.checkNotNull(this.f59232q);
        if ((uVar.getCryptoType() == 2 && v.f59335d) || Util.linearSearch(this.f59222g, i10) == -1 || uVar.getCryptoType() == 1) {
            return null;
        }
        DefaultDrmSession defaultDrmSession = this.f59233r;
        if (defaultDrmSession == null) {
            DefaultDrmSession defaultDrmSessionS = s(ImmutableList.of(), true, null, z10);
            this.f59228m.add(defaultDrmSessionS);
            this.f59233r = defaultDrmSessionS;
        } else {
            defaultDrmSession.acquire(null);
        }
        return this.f59233r;
    }

    private void w(Looper looper) {
        if (this.f59240y == null) {
            this.f59240y = new d(looper);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        if (this.f59232q != null && this.f59231p == 0 && this.f59228m.isEmpty() && this.f59229n.isEmpty()) {
            ((u) Assertions.checkNotNull(this.f59232q)).release();
            this.f59232q = null;
        }
    }

    private void y() {
        z5 it = ImmutableSet.copyOf((Collection) this.f59230o).iterator();
        while (it.hasNext()) {
            ((DrmSession) it.next()).release(null);
        }
    }

    private void z() {
        z5 it = ImmutableSet.copyOf((Collection) this.f59229n).iterator();
        while (it.hasNext()) {
            ((e) it.next()).release();
        }
    }

    @Override // io.bidmachine.media3.exoplayer.drm.q
    @Nullable
    public DrmSession acquireSession(@Nullable p.a aVar, Format format) {
        B(false);
        Assertions.checkState(this.f59231p > 0);
        Assertions.checkStateNotNull(this.f59235t);
        return o(this.f59235t, aVar, format, true);
    }

    @Override // io.bidmachine.media3.exoplayer.drm.q
    public int getCryptoType(Format format) {
        B(false);
        int cryptoType = ((u) Assertions.checkNotNull(this.f59232q)).getCryptoType();
        DrmInitData drmInitData = format.f57313s;
        if (drmInitData != null) {
            if (q(drmInitData)) {
                return cryptoType;
            }
            return 1;
        }
        if (Util.linearSearch(this.f59222g, MimeTypes.getTrackType(format.f57309o)) != -1) {
            return cryptoType;
        }
        return 0;
    }

    @Override // io.bidmachine.media3.exoplayer.drm.q
    public q.b preacquireSession(@Nullable p.a aVar, Format format) {
        Assertions.checkState(this.f59231p > 0);
        Assertions.checkStateNotNull(this.f59235t);
        e eVar = new e(aVar);
        eVar.acquire(format);
        return eVar;
    }

    @Override // io.bidmachine.media3.exoplayer.drm.q
    public final void prepare() {
        B(true);
        int i10 = this.f59231p;
        this.f59231p = i10 + 1;
        if (i10 != 0) {
            return;
        }
        if (this.f59232q == null) {
            u uVarAcquireExoMediaDrm = this.f59218c.acquireExoMediaDrm(this.f59217b);
            this.f59232q = uVarAcquireExoMediaDrm;
            uVarAcquireExoMediaDrm.setOnEventListener(new c());
        } else if (this.f59227l != -9223372036854775807L) {
            for (int i11 = 0; i11 < this.f59228m.size(); i11++) {
                ((DefaultDrmSession) this.f59228m.get(i11)).acquire(null);
            }
        }
    }

    @Override // io.bidmachine.media3.exoplayer.drm.q
    public final void release() {
        B(true);
        int i10 = this.f59231p - 1;
        this.f59231p = i10;
        if (i10 != 0) {
            return;
        }
        if (this.f59227l != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.f59228m);
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                ((DefaultDrmSession) arrayList.get(i11)).release(null);
            }
        }
        z();
        x();
    }

    public void setMode(int i10, @Nullable byte[] bArr) {
        Assertions.checkState(this.f59228m.isEmpty());
        if (i10 == 1 || i10 == 3) {
            Assertions.checkNotNull(bArr);
        }
        this.f59237v = i10;
        this.f59238w = bArr;
    }

    @Override // io.bidmachine.media3.exoplayer.drm.q
    public void setPlayer(Looper looper, b2 b2Var) {
        u(looper);
        this.f59239x = b2Var;
    }

    private DefaultDrmSessionManager(UUID uuid, u.f fVar, f0 f0Var, HashMap map, boolean z10, int[] iArr, boolean z11, io.bidmachine.media3.exoplayer.upstream.d dVar, long j10) {
        Assertions.checkNotNull(uuid);
        Assertions.checkArgument(!C.f57223b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f59217b = uuid;
        this.f59218c = fVar;
        this.f59219d = f0Var;
        this.f59220e = map;
        this.f59221f = z10;
        this.f59222g = iArr;
        this.f59223h = z11;
        this.f59225j = dVar;
        this.f59224i = new f();
        this.f59226k = new g();
        this.f59237v = 0;
        this.f59228m = new ArrayList();
        this.f59229n = Sets.newIdentityHashSet();
        this.f59230o = Sets.newIdentityHashSet();
        this.f59227l = j10;
    }
}
