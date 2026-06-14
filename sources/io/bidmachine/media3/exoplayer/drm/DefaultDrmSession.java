package io.bidmachine.media3.exoplayer.drm;

import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.C;
import io.bidmachine.media3.common.DrmInitData;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.drm.DrmSession;
import io.bidmachine.media3.exoplayer.drm.p;
import io.bidmachine.media3.exoplayer.drm.u;
import io.bidmachine.media3.exoplayer.source.LoadEventInfo;
import io.bidmachine.media3.exoplayer.upstream.d;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import r7.b2;

/* JADX INFO: loaded from: classes9.dex */
class DefaultDrmSession implements DrmSession {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f59184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u f59185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f59186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f59187d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f59188e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f59189f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f59190g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HashMap f59191h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.i f59192i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final io.bidmachine.media3.exoplayer.upstream.d f59193j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final b2 f59194k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final f0 f59195l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final UUID f59196m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Looper f59197n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final e f59198o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f59199p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f59200q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private HandlerThread f59201r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private c f59202s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private q7.b f59203t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private DrmSession.DrmSessionException f59204u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private byte[] f59205v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private byte[] f59206w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private u.a f59207x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private u.g f59208y;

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
        private boolean f59209a;

        public c(Looper looper) {
            super(looper);
        }

        private boolean a(Message message, MediaDrmCallbackException mediaDrmCallbackException) {
            d dVar = (d) message.obj;
            if (!dVar.f59212b) {
                return false;
            }
            int i10 = dVar.f59215e + 1;
            dVar.f59215e = i10;
            if (i10 > DefaultDrmSession.this.f59193j.getMinimumLoadableRetryCount(3)) {
                return false;
            }
            long retryDelayMsFor = DefaultDrmSession.this.f59193j.getRetryDelayMsFor(new d.c(new LoadEventInfo(dVar.f59211a, mediaDrmCallbackException.dataSpec, mediaDrmCallbackException.uriAfterRedirects, mediaDrmCallbackException.responseHeaders, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - dVar.f59213c, mediaDrmCallbackException.bytesLoaded), new io.bidmachine.media3.exoplayer.source.x(3), mediaDrmCallbackException.getCause() instanceof IOException ? (IOException) mediaDrmCallbackException.getCause() : new UnexpectedDrmSessionException(mediaDrmCallbackException.getCause()), dVar.f59215e));
            if (retryDelayMsFor == -9223372036854775807L) {
                return false;
            }
            synchronized (this) {
                try {
                    if (this.f59209a) {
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
                if (i10 == 1) {
                    objExecuteProvisionRequest = DefaultDrmSession.this.f59195l.executeProvisionRequest(DefaultDrmSession.this.f59196m, (u.g) dVar.f59214d);
                } else {
                    if (i10 != 2) {
                        throw new RuntimeException();
                    }
                    objExecuteProvisionRequest = DefaultDrmSession.this.f59195l.executeKeyRequest(DefaultDrmSession.this.f59196m, (u.a) dVar.f59214d);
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
            DefaultDrmSession.this.f59193j.onLoadTaskConcluded(dVar.f59211a);
            synchronized (this) {
                try {
                    if (!this.f59209a) {
                        DefaultDrmSession.this.f59198o.obtainMessage(message.what, Pair.create(dVar.f59214d, objExecuteProvisionRequest)).sendToTarget();
                    }
                } finally {
                }
            }
        }

        public synchronized void release() {
            removeCallbacksAndMessages(null);
            this.f59209a = true;
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f59211a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f59212b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f59213c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Object f59214d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f59215e;

        public d(long j10, boolean z10, long j11, Object obj) {
            this.f59211a = j10;
            this.f59212b = z10;
            this.f59213c = j11;
            this.f59214d = obj;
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
            if (i10 == 1) {
                DefaultDrmSession.this.v(obj, obj2);
            } else {
                if (i10 != 2) {
                    return;
                }
                DefaultDrmSession.this.p(obj, obj2);
            }
        }
    }

    public DefaultDrmSession(UUID uuid, u uVar, a aVar, b bVar, @Nullable List<DrmInitData.SchemeData> list, int i10, boolean z10, boolean z11, @Nullable byte[] bArr, HashMap<String, String> map, f0 f0Var, Looper looper, io.bidmachine.media3.exoplayer.upstream.d dVar, b2 b2Var) {
        if (i10 == 1 || i10 == 3) {
            Assertions.checkNotNull(bArr);
        }
        this.f59196m = uuid;
        this.f59186c = aVar;
        this.f59187d = bVar;
        this.f59185b = uVar;
        this.f59188e = i10;
        this.f59189f = z10;
        this.f59190g = z11;
        if (bArr != null) {
            this.f59206w = bArr;
            this.f59184a = null;
        } else {
            this.f59184a = Collections.unmodifiableList((List) Assertions.checkNotNull(list));
        }
        this.f59191h = map;
        this.f59195l = f0Var;
        this.f59192i = new io.bidmachine.media3.common.util.i();
        this.f59193j = dVar;
        this.f59194k = b2Var;
        this.f59199p = 2;
        this.f59197n = looper;
        this.f59198o = new e(looper);
    }

    private void A() {
        if (Thread.currentThread() != this.f59197n.getThread()) {
            Log.w("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.f59197n.getThread().getName(), new IllegalStateException());
        }
    }

    private void i(io.bidmachine.media3.common.util.h hVar) {
        Iterator<Object> it = this.f59192i.elementSet().iterator();
        while (it.hasNext()) {
            hVar.accept((p.a) it.next());
        }
    }

    private void j(boolean z10) {
        if (this.f59190g) {
            return;
        }
        byte[] bArr = (byte[]) Util.castNonNull(this.f59205v);
        int i10 = this.f59188e;
        if (i10 != 0 && i10 != 1) {
            if (i10 == 2) {
                if (this.f59206w == null || z()) {
                    x(bArr, 2, z10);
                    return;
                }
                return;
            }
            if (i10 != 3) {
                return;
            }
            Assertions.checkNotNull(this.f59206w);
            Assertions.checkNotNull(this.f59205v);
            x(this.f59206w, 3, z10);
            return;
        }
        if (this.f59206w == null) {
            x(bArr, 1, z10);
            return;
        }
        if (this.f59199p == 4 || z()) {
            long jK = k();
            if (this.f59188e != 0 || jK > 60) {
                if (jK <= 0) {
                    o(new KeysExpiredException(), 2);
                    return;
                } else {
                    this.f59199p = 4;
                    i(new io.bidmachine.media3.common.util.h() { // from class: io.bidmachine.media3.exoplayer.drm.b
                        @Override // io.bidmachine.media3.common.util.h
                        public final void accept(Object obj) {
                            ((p.a) obj).drmKeysRestored();
                        }
                    });
                    return;
                }
            }
            Log.d("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + jK);
            x(bArr, 2, z10);
        }
    }

    private long k() {
        if (!C.f57225d.equals(this.f59196m)) {
            return Long.MAX_VALUE;
        }
        Pair pair = (Pair) Assertions.checkNotNull(WidevineUtil.getLicenseDurationRemainingSec(this));
        return Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
    }

    private boolean l() {
        int i10 = this.f59199p;
        return i10 == 3 || i10 == 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void m(Throwable th, p.a aVar) {
        aVar.drmSessionManagerError((Exception) th);
    }

    private void o(final Throwable th, int i10) {
        this.f59204u = new DrmSession.DrmSessionException(th, DrmUtil.getErrorCodeForMediaDrmException(th, i10));
        Log.e("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            i(new io.bidmachine.media3.common.util.h() { // from class: io.bidmachine.media3.exoplayer.drm.c
                @Override // io.bidmachine.media3.common.util.h
                public final void accept(Object obj) {
                    DefaultDrmSession.m(th, (p.a) obj);
                }
            });
        } else {
            if (!(th instanceof Error)) {
                throw new IllegalStateException("Unexpected Throwable subclass", th);
            }
            if (!DrmUtil.isFailureToConstructResourceBusyException(th) && !DrmUtil.isFailureToConstructNotProvisionedException(th)) {
                throw ((Error) th);
            }
        }
        if (this.f59199p != 4) {
            this.f59199p = 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(Object obj, Object obj2) {
        if (obj == this.f59207x && l()) {
            this.f59207x = null;
            if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                q((Throwable) obj2, false);
                return;
            }
            try {
                byte[] bArr = (byte[]) obj2;
                if (this.f59188e == 3) {
                    this.f59185b.provideKeyResponse((byte[]) Util.castNonNull(this.f59206w), bArr);
                    i(new io.bidmachine.media3.common.util.h() { // from class: io.bidmachine.media3.exoplayer.drm.d
                        @Override // io.bidmachine.media3.common.util.h
                        public final void accept(Object obj3) {
                            ((p.a) obj3).drmKeysRemoved();
                        }
                    });
                    return;
                }
                byte[] bArrProvideKeyResponse = this.f59185b.provideKeyResponse(this.f59205v, bArr);
                int i10 = this.f59188e;
                if ((i10 == 2 || (i10 == 0 && this.f59206w != null)) && bArrProvideKeyResponse != null && bArrProvideKeyResponse.length != 0) {
                    this.f59206w = bArrProvideKeyResponse;
                }
                this.f59199p = 4;
                i(new io.bidmachine.media3.common.util.h() { // from class: io.bidmachine.media3.exoplayer.drm.e
                    @Override // io.bidmachine.media3.common.util.h
                    public final void accept(Object obj3) {
                        ((p.a) obj3).drmKeysLoaded();
                    }
                });
            } catch (Exception e10) {
                e = e10;
                q(e, true);
            } catch (NoSuchMethodError e11) {
                e = e11;
                q(e, true);
            }
        }
    }

    private void q(Throwable th, boolean z10) {
        if ((th instanceof NotProvisionedException) || DrmUtil.isFailureToConstructNotProvisionedException(th)) {
            this.f59186c.provisionRequired(this);
        } else {
            o(th, z10 ? 1 : 2);
        }
    }

    private void r() {
        if (this.f59188e == 0 && this.f59199p == 4) {
            Util.castNonNull(this.f59205v);
            j(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(Object obj, Object obj2) {
        if (obj == this.f59208y) {
            if (this.f59199p == 2 || l()) {
                this.f59208y = null;
                if (obj2 instanceof Exception) {
                    this.f59186c.onProvisionError((Exception) obj2, false);
                    return;
                }
                try {
                    this.f59185b.provideProvisionResponse((byte[]) obj2);
                    this.f59186c.onProvisionCompleted();
                } catch (Exception e10) {
                    this.f59186c.onProvisionError(e10, true);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean w() {
        /*
            r4 = this;
            boolean r0 = r4.l()
            r1 = 1
            if (r0 == 0) goto L8
            return r1
        L8:
            io.bidmachine.media3.exoplayer.drm.u r0 = r4.f59185b     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            byte[] r0 = r0.openSession()     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            r4.f59205v = r0     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            io.bidmachine.media3.exoplayer.drm.u r2 = r4.f59185b     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            r7.b2 r3 = r4.f59194k     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            r2.setPlayerIdForSession(r0, r3)     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            io.bidmachine.media3.exoplayer.drm.u r0 = r4.f59185b     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            byte[] r2 = r4.f59205v     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            q7.b r0 = r0.createCryptoConfig(r2)     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            r4.f59203t = r0     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            r0 = 3
            r4.f59199p = r0     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            io.bidmachine.media3.exoplayer.drm.a r2 = new io.bidmachine.media3.exoplayer.drm.a     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            r2.<init>()     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            r4.i(r2)     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            byte[] r0 = r4.f59205v     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            io.bidmachine.media3.common.util.Assertions.checkNotNull(r0)     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            return r1
        L32:
            r0 = move-exception
            goto L35
        L34:
            r0 = move-exception
        L35:
            boolean r2 = io.bidmachine.media3.exoplayer.drm.DrmUtil.isFailureToConstructNotProvisionedException(r0)
            if (r2 == 0) goto L41
            io.bidmachine.media3.exoplayer.drm.DefaultDrmSession$a r0 = r4.f59186c
            r0.provisionRequired(r4)
            goto L4a
        L41:
            r4.o(r0, r1)
            goto L4a
        L45:
            io.bidmachine.media3.exoplayer.drm.DefaultDrmSession$a r0 = r4.f59186c
            r0.provisionRequired(r4)
        L4a:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.exoplayer.drm.DefaultDrmSession.w():boolean");
    }

    private void x(byte[] bArr, int i10, boolean z10) {
        try {
            this.f59207x = this.f59185b.getKeyRequest(bArr, this.f59184a, i10, this.f59191h);
            ((c) Util.castNonNull(this.f59202s)).b(2, Assertions.checkNotNull(this.f59207x), z10);
        } catch (Exception | NoSuchMethodError e10) {
            q(e10, true);
        }
    }

    private boolean z() {
        try {
            this.f59185b.restoreKeys(this.f59205v, this.f59206w);
            return true;
        } catch (Exception | NoSuchMethodError e10) {
            o(e10, 1);
            return false;
        }
    }

    @Override // io.bidmachine.media3.exoplayer.drm.DrmSession
    public void acquire(@Nullable p.a aVar) {
        A();
        if (this.f59200q < 0) {
            Log.e("DefaultDrmSession", "Session reference count less than zero: " + this.f59200q);
            this.f59200q = 0;
        }
        if (aVar != null) {
            this.f59192i.add(aVar);
        }
        int i10 = this.f59200q + 1;
        this.f59200q = i10;
        if (i10 == 1) {
            Assertions.checkState(this.f59199p == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.f59201r = handlerThread;
            handlerThread.start();
            this.f59202s = new c(this.f59201r.getLooper());
            if (w()) {
                j(true);
            }
        } else if (aVar != null && l() && this.f59192i.count(aVar) == 1) {
            aVar.drmSessionAcquired(this.f59199p);
        }
        this.f59187d.onReferenceCountIncremented(this, this.f59200q);
    }

    @Override // io.bidmachine.media3.exoplayer.drm.DrmSession
    @Nullable
    public final q7.b getCryptoConfig() {
        A();
        return this.f59203t;
    }

    @Override // io.bidmachine.media3.exoplayer.drm.DrmSession
    @Nullable
    public final DrmSession.DrmSessionException getError() {
        A();
        if (this.f59199p == 1) {
            return this.f59204u;
        }
        return null;
    }

    @Override // io.bidmachine.media3.exoplayer.drm.DrmSession
    @Nullable
    public byte[] getOfflineLicenseKeySetId() {
        A();
        return this.f59206w;
    }

    @Override // io.bidmachine.media3.exoplayer.drm.DrmSession
    public final UUID getSchemeUuid() {
        A();
        return this.f59196m;
    }

    @Override // io.bidmachine.media3.exoplayer.drm.DrmSession
    public final int getState() {
        A();
        return this.f59199p;
    }

    public boolean hasSessionId(byte[] bArr) {
        A();
        return Arrays.equals(this.f59205v, bArr);
    }

    @Override // io.bidmachine.media3.exoplayer.drm.DrmSession
    public boolean playClearSamplesWithoutKeys() {
        A();
        return this.f59189f;
    }

    @Override // io.bidmachine.media3.exoplayer.drm.DrmSession
    @Nullable
    public Map<String, String> queryKeyStatus() {
        A();
        byte[] bArr = this.f59205v;
        if (bArr == null) {
            return null;
        }
        return this.f59185b.queryKeyStatus(bArr);
    }

    @Override // io.bidmachine.media3.exoplayer.drm.DrmSession
    public void release(@Nullable p.a aVar) {
        A();
        int i10 = this.f59200q;
        if (i10 <= 0) {
            Log.e("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i11 = i10 - 1;
        this.f59200q = i11;
        if (i11 == 0) {
            this.f59199p = 0;
            ((e) Util.castNonNull(this.f59198o)).removeCallbacksAndMessages(null);
            ((c) Util.castNonNull(this.f59202s)).release();
            this.f59202s = null;
            ((HandlerThread) Util.castNonNull(this.f59201r)).quit();
            this.f59201r = null;
            this.f59203t = null;
            this.f59204u = null;
            this.f59207x = null;
            this.f59208y = null;
            byte[] bArr = this.f59205v;
            if (bArr != null) {
                this.f59185b.closeSession(bArr);
                this.f59205v = null;
            }
        }
        if (aVar != null) {
            this.f59192i.remove(aVar);
            if (this.f59192i.count(aVar) == 0) {
                aVar.drmSessionReleased();
            }
        }
        this.f59187d.onReferenceCountDecremented(this, this.f59200q);
    }

    @Override // io.bidmachine.media3.exoplayer.drm.DrmSession
    public boolean requiresSecureDecoder(String str) {
        A();
        return this.f59185b.requiresSecureDecoder((byte[]) Assertions.checkStateNotNull(this.f59205v), str);
    }

    void s(int i10) {
        if (i10 != 2) {
            return;
        }
        r();
    }

    void t() {
        if (w()) {
            j(true);
        }
    }

    void u(Exception exc, boolean z10) {
        o(exc, z10 ? 1 : 3);
    }

    void y() {
        this.f59208y = this.f59185b.getProvisionRequest();
        ((c) Util.castNonNull(this.f59202s)).b(1, Assertions.checkNotNull(this.f59208y), true);
    }
}
