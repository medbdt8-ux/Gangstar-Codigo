package com.google.android.exoplayer2.drm;

import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.p;
import com.google.android.exoplayer2.drm.t;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.upstream.i;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import i2.u1;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
class DefaultDrmSession implements DrmSession {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f21784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t f21785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f21786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f21787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f21788e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f21789f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f21790g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HashMap f21791h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.e f21792i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.i f21793j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final u1 f21794k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final a0 f21795l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final UUID f21796m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final e f21797n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f21798o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f21799p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private HandlerThread f21800q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private c f21801r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private k2.b f21802s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private DrmSession.DrmSessionException f21803t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private byte[] f21804u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private byte[] f21805v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private t.b f21806w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private t.h f21807x;

    public static final class UnexpectedDrmSessionException extends IOException {
        public UnexpectedDrmSessionException(@Nullable Throwable th) {
            super(th);
        }
    }

    public interface a {
        void onProvisionCompleted();

        void onProvisionError(Exception exc, boolean z10);

        void provisionRequired(DefaultDrmSession defaultDrmSession);
    }

    public interface b {
        void onReferenceCountDecremented(DefaultDrmSession defaultDrmSession, int i10);

        void onReferenceCountIncremented(DefaultDrmSession defaultDrmSession, int i10);
    }

    private class c extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f21808a;

        public c(Looper looper) {
            super(looper);
        }

        private boolean a(Message message, MediaDrmCallbackException mediaDrmCallbackException) {
            d dVar = (d) message.obj;
            if (!dVar.f21811b) {
                return false;
            }
            int i10 = dVar.f21814e + 1;
            dVar.f21814e = i10;
            if (i10 > DefaultDrmSession.this.f21793j.getMinimumLoadableRetryCount(3)) {
                return false;
            }
            long retryDelayMsFor = DefaultDrmSession.this.f21793j.getRetryDelayMsFor(new i.c(new LoadEventInfo(dVar.f21810a, mediaDrmCallbackException.dataSpec, mediaDrmCallbackException.uriAfterRedirects, mediaDrmCallbackException.responseHeaders, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - dVar.f21812c, mediaDrmCallbackException.bytesLoaded), new com.google.android.exoplayer2.source.t(3), mediaDrmCallbackException.getCause() instanceof IOException ? (IOException) mediaDrmCallbackException.getCause() : new UnexpectedDrmSessionException(mediaDrmCallbackException.getCause()), dVar.f21814e));
            if (retryDelayMsFor == -9223372036854775807L) {
                return false;
            }
            synchronized (this) {
                try {
                    if (this.f21808a) {
                        return false;
                    }
                    sendMessageDelayed(Message.obtain(message), retryDelayMsFor);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        void b(int i10, Object obj, boolean z10) {
            obtainMessage(i10, new d(LoadEventInfo.getNewId(), z10, SystemClock.elapsedRealtime(), obj)).sendToTarget();
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object objExecuteProvisionRequest;
            d dVar = (d) message.obj;
            try {
                int i10 = message.what;
                if (i10 == 0) {
                    DefaultDrmSession defaultDrmSession = DefaultDrmSession.this;
                    objExecuteProvisionRequest = defaultDrmSession.f21795l.executeProvisionRequest(defaultDrmSession.f21796m, (t.h) dVar.f21813d);
                } else {
                    if (i10 != 1) {
                        throw new RuntimeException();
                    }
                    DefaultDrmSession defaultDrmSession2 = DefaultDrmSession.this;
                    objExecuteProvisionRequest = defaultDrmSession2.f21795l.executeKeyRequest(defaultDrmSession2.f21796m, (t.b) dVar.f21813d);
                }
            } catch (MediaDrmCallbackException e10) {
                boolean zA = a(message, e10);
                objExecuteProvisionRequest = e10;
                if (zA) {
                    return;
                }
            } catch (Exception e11) {
                Log.w("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e11);
                objExecuteProvisionRequest = e11;
            }
            DefaultDrmSession.this.f21793j.onLoadTaskConcluded(dVar.f21810a);
            synchronized (this) {
                try {
                    if (!this.f21808a) {
                        DefaultDrmSession.this.f21797n.obtainMessage(message.what, Pair.create(dVar.f21813d, objExecuteProvisionRequest)).sendToTarget();
                    }
                } finally {
                }
            }
        }

        public synchronized void release() {
            removeCallbacksAndMessages(null);
            this.f21808a = true;
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f21810a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f21811b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f21812c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Object f21813d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f21814e;

        public d(long j10, boolean z10, long j11, Object obj) {
            this.f21810a = j10;
            this.f21811b = z10;
            this.f21812c = j11;
            this.f21813d = obj;
        }
    }

    private class e extends Handler {
        public e(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Pair pair = (Pair) message.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            int i10 = message.what;
            if (i10 == 0) {
                DefaultDrmSession.this.p(obj, obj2);
            } else {
                if (i10 != 1) {
                    return;
                }
                DefaultDrmSession.this.m(obj, obj2);
            }
        }
    }

    public DefaultDrmSession(UUID uuid, t tVar, a aVar, b bVar, @Nullable List<DrmInitData.SchemeData> list, int i10, boolean z10, boolean z11, @Nullable byte[] bArr, HashMap<String, String> map, a0 a0Var, Looper looper, com.google.android.exoplayer2.upstream.i iVar, u1 u1Var) {
        if (i10 == 1 || i10 == 3) {
            Assertions.checkNotNull(bArr);
        }
        this.f21796m = uuid;
        this.f21786c = aVar;
        this.f21787d = bVar;
        this.f21785b = tVar;
        this.f21788e = i10;
        this.f21789f = z10;
        this.f21790g = z11;
        if (bArr != null) {
            this.f21805v = bArr;
            this.f21784a = null;
        } else {
            this.f21784a = Collections.unmodifiableList((List) Assertions.checkNotNull(list));
        }
        this.f21791h = map;
        this.f21795l = a0Var;
        this.f21792i = new com.google.android.exoplayer2.util.e();
        this.f21793j = iVar;
        this.f21794k = u1Var;
        this.f21798o = 2;
        this.f21797n = new e(looper);
    }

    private void f(com.google.android.exoplayer2.util.d dVar) {
        Iterator<Object> it = this.f21792i.elementSet().iterator();
        while (it.hasNext()) {
            dVar.accept((p.a) it.next());
        }
    }

    private void g(boolean z10) {
        if (this.f21790g) {
            return;
        }
        byte[] bArr = (byte[]) Util.castNonNull(this.f21804u);
        int i10 = this.f21788e;
        if (i10 != 0 && i10 != 1) {
            if (i10 == 2) {
                if (this.f21805v == null || s()) {
                    r(bArr, 2, z10);
                    return;
                }
                return;
            }
            if (i10 != 3) {
                return;
            }
            Assertions.checkNotNull(this.f21805v);
            Assertions.checkNotNull(this.f21804u);
            r(this.f21805v, 3, z10);
            return;
        }
        if (this.f21805v == null) {
            r(bArr, 1, z10);
            return;
        }
        if (this.f21798o == 4 || s()) {
            long jH = h();
            if (this.f21788e != 0 || jH > 60) {
                if (jH <= 0) {
                    l(new KeysExpiredException(), 2);
                    return;
                } else {
                    this.f21798o = 4;
                    f(new com.google.android.exoplayer2.util.d() { // from class: com.google.android.exoplayer2.drm.b
                        @Override // com.google.android.exoplayer2.util.d
                        public final void accept(Object obj) {
                            ((p.a) obj).drmKeysRestored();
                        }
                    });
                    return;
                }
            }
            Log.d("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + jH);
            r(bArr, 2, z10);
        }
    }

    private long h() {
        if (!C.f21025d.equals(this.f21796m)) {
            return Long.MAX_VALUE;
        }
        Pair pair = (Pair) Assertions.checkNotNull(WidevineUtil.getLicenseDurationRemainingSec(this));
        return Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
    }

    private boolean i() {
        int i10 = this.f21798o;
        return i10 == 3 || i10 == 4;
    }

    private void l(final Exception exc, int i10) {
        this.f21803t = new DrmSession.DrmSessionException(exc, DrmUtil.getErrorCodeForMediaDrmException(exc, i10));
        Log.e("DefaultDrmSession", "DRM session error", exc);
        f(new com.google.android.exoplayer2.util.d() { // from class: com.google.android.exoplayer2.drm.c
            @Override // com.google.android.exoplayer2.util.d
            public final void accept(Object obj) {
                ((p.a) obj).drmSessionManagerError(exc);
            }
        });
        if (this.f21798o != 4) {
            this.f21798o = 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(Object obj, Object obj2) {
        if (obj == this.f21806w && i()) {
            this.f21806w = null;
            if (obj2 instanceof Exception) {
                n((Exception) obj2, false);
                return;
            }
            try {
                byte[] bArr = (byte[]) obj2;
                if (this.f21788e == 3) {
                    this.f21785b.provideKeyResponse((byte[]) Util.castNonNull(this.f21805v), bArr);
                    f(new com.google.android.exoplayer2.util.d() { // from class: com.google.android.exoplayer2.drm.d
                        @Override // com.google.android.exoplayer2.util.d
                        public final void accept(Object obj3) {
                            ((p.a) obj3).drmKeysRemoved();
                        }
                    });
                    return;
                }
                byte[] bArrProvideKeyResponse = this.f21785b.provideKeyResponse(this.f21804u, bArr);
                int i10 = this.f21788e;
                if ((i10 == 2 || (i10 == 0 && this.f21805v != null)) && bArrProvideKeyResponse != null && bArrProvideKeyResponse.length != 0) {
                    this.f21805v = bArrProvideKeyResponse;
                }
                this.f21798o = 4;
                f(new com.google.android.exoplayer2.util.d() { // from class: com.google.android.exoplayer2.drm.e
                    @Override // com.google.android.exoplayer2.util.d
                    public final void accept(Object obj3) {
                        ((p.a) obj3).drmKeysLoaded();
                    }
                });
            } catch (Exception e10) {
                n(e10, true);
            }
        }
    }

    private void n(Exception exc, boolean z10) {
        if (exc instanceof NotProvisionedException) {
            this.f21786c.provisionRequired(this);
        } else {
            l(exc, z10 ? 1 : 2);
        }
    }

    private void o() {
        if (this.f21788e == 0 && this.f21798o == 4) {
            Util.castNonNull(this.f21804u);
            g(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(Object obj, Object obj2) {
        if (obj == this.f21807x) {
            if (this.f21798o == 2 || i()) {
                this.f21807x = null;
                if (obj2 instanceof Exception) {
                    this.f21786c.onProvisionError((Exception) obj2, false);
                    return;
                }
                try {
                    this.f21785b.provideProvisionResponse((byte[]) obj2);
                    this.f21786c.onProvisionCompleted();
                } catch (Exception e10) {
                    this.f21786c.onProvisionError(e10, true);
                }
            }
        }
    }

    private boolean q() {
        if (i()) {
            return true;
        }
        try {
            byte[] bArrOpenSession = this.f21785b.openSession();
            this.f21804u = bArrOpenSession;
            this.f21785b.setPlayerIdForSession(bArrOpenSession, this.f21794k);
            this.f21802s = this.f21785b.createCryptoConfig(this.f21804u);
            final int i10 = 3;
            this.f21798o = 3;
            f(new com.google.android.exoplayer2.util.d() { // from class: com.google.android.exoplayer2.drm.a
                @Override // com.google.android.exoplayer2.util.d
                public final void accept(Object obj) {
                    ((p.a) obj).drmSessionAcquired(i10);
                }
            });
            Assertions.checkNotNull(this.f21804u);
            return true;
        } catch (NotProvisionedException unused) {
            this.f21786c.provisionRequired(this);
            return false;
        } catch (Exception e10) {
            l(e10, 1);
            return false;
        }
    }

    private void r(byte[] bArr, int i10, boolean z10) {
        try {
            this.f21806w = this.f21785b.getKeyRequest(bArr, this.f21784a, i10, this.f21791h);
            ((c) Util.castNonNull(this.f21801r)).b(1, Assertions.checkNotNull(this.f21806w), z10);
        } catch (Exception e10) {
            n(e10, true);
        }
    }

    private boolean s() {
        try {
            this.f21785b.restoreKeys(this.f21804u, this.f21805v);
            return true;
        } catch (Exception e10) {
            l(e10, 1);
            return false;
        }
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public void acquire(@Nullable p.a aVar) {
        if (this.f21799p < 0) {
            Log.e("DefaultDrmSession", "Session reference count less than zero: " + this.f21799p);
            this.f21799p = 0;
        }
        if (aVar != null) {
            this.f21792i.add(aVar);
        }
        int i10 = this.f21799p + 1;
        this.f21799p = i10;
        if (i10 == 1) {
            Assertions.checkState(this.f21798o == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.f21800q = handlerThread;
            handlerThread.start();
            this.f21801r = new c(this.f21800q.getLooper());
            if (q()) {
                g(true);
            }
        } else if (aVar != null && i() && this.f21792i.count(aVar) == 1) {
            aVar.drmSessionAcquired(this.f21798o);
        }
        this.f21787d.onReferenceCountIncremented(this, this.f21799p);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    @Nullable
    public final k2.b getCryptoConfig() {
        return this.f21802s;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    @Nullable
    public final DrmSession.DrmSessionException getError() {
        if (this.f21798o == 1) {
            return this.f21803t;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    @Nullable
    public byte[] getOfflineLicenseKeySetId() {
        return this.f21805v;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public final UUID getSchemeUuid() {
        return this.f21796m;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public final int getState() {
        return this.f21798o;
    }

    public boolean hasSessionId(byte[] bArr) {
        return Arrays.equals(this.f21804u, bArr);
    }

    public void onMediaDrmEvent(int i10) {
        if (i10 != 2) {
            return;
        }
        o();
    }

    public void onProvisionCompleted() {
        if (q()) {
            g(true);
        }
    }

    public void onProvisionError(Exception exc, boolean z10) {
        l(exc, z10 ? 1 : 3);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public boolean playClearSamplesWithoutKeys() {
        return this.f21789f;
    }

    public void provision() {
        this.f21807x = this.f21785b.getProvisionRequest();
        ((c) Util.castNonNull(this.f21801r)).b(0, Assertions.checkNotNull(this.f21807x), true);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    @Nullable
    public Map<String, String> queryKeyStatus() {
        byte[] bArr = this.f21804u;
        if (bArr == null) {
            return null;
        }
        return this.f21785b.queryKeyStatus(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public void release(@Nullable p.a aVar) {
        int i10 = this.f21799p;
        if (i10 <= 0) {
            Log.e("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i11 = i10 - 1;
        this.f21799p = i11;
        if (i11 == 0) {
            this.f21798o = 0;
            ((e) Util.castNonNull(this.f21797n)).removeCallbacksAndMessages(null);
            ((c) Util.castNonNull(this.f21801r)).release();
            this.f21801r = null;
            ((HandlerThread) Util.castNonNull(this.f21800q)).quit();
            this.f21800q = null;
            this.f21802s = null;
            this.f21803t = null;
            this.f21806w = null;
            this.f21807x = null;
            byte[] bArr = this.f21804u;
            if (bArr != null) {
                this.f21785b.closeSession(bArr);
                this.f21804u = null;
            }
        }
        if (aVar != null) {
            this.f21792i.remove(aVar);
            if (this.f21792i.count(aVar) == 0) {
                aVar.drmSessionReleased();
            }
        }
        this.f21787d.onReferenceCountDecremented(this, this.f21799p);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public boolean requiresSecureDecoder(String str) {
        return this.f21785b.requiresSecureDecoder((byte[]) Assertions.checkStateNotNull(this.f21804u), str);
    }
}
