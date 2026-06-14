package io.odeeo.internal.h;

import android.annotation.SuppressLint;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import io.odeeo.internal.h.e;
import io.odeeo.internal.h.f;
import io.odeeo.internal.h.g;
import io.odeeo.internal.h.m;
import io.odeeo.internal.r0.v;
import io.odeeo.internal.s0.g0;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes10.dex */
@RequiresApi(18)
public class b implements io.odeeo.internal.h.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final List<e.b> f72194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f72195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f72196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC0966b f72197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f72198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f72199f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f72200g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap<String, String> f72201h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final io.odeeo.internal.s0.i<g.a> f72202i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final v f72203j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final r f72204k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final UUID f72205l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final e f72206m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f72207n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f72208o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public HandlerThread f72209p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public c f72210q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public io.odeeo.internal.g.b f72211r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public f.a f72212s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    public byte[] f72213t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public byte[] f72214u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    public m.b f72215v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    public m.h f72216w;

    public interface a {
        void onProvisionCompleted();

        void onProvisionError(Exception exc, boolean z10);

        void provisionRequired(b bVar);
    }

    /* JADX INFO: renamed from: io.odeeo.internal.h.b$b, reason: collision with other inner class name */
    public interface InterfaceC0966b {
        void onReferenceCountDecremented(b bVar, int i10);

        void onReferenceCountIncremented(b bVar, int i10);
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f72219a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f72220b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f72221c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Object f72222d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f72223e;

        public d(long j10, boolean z10, long j11, Object obj) {
            this.f72219a = j10;
            this.f72220b = z10;
            this.f72221c = j11;
            this.f72222d = obj;
        }
    }

    @SuppressLint({"HandlerLeak"})
    public class e extends Handler {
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
                b.this.b(obj, obj2);
            } else {
                if (i10 != 1) {
                    return;
                }
                b.this.a(obj, obj2);
            }
        }
    }

    public static final class f extends IOException {
        public f(@Nullable Throwable th) {
            super(th);
        }
    }

    public b(UUID uuid, m mVar, a aVar, InterfaceC0966b interfaceC0966b, @Nullable List<e.b> list, int i10, boolean z10, boolean z11, @Nullable byte[] bArr, HashMap<String, String> map, r rVar, Looper looper, v vVar) {
        if (i10 == 1 || i10 == 3) {
            io.odeeo.internal.s0.a.checkNotNull(bArr);
        }
        this.f72205l = uuid;
        this.f72196c = aVar;
        this.f72197d = interfaceC0966b;
        this.f72195b = mVar;
        this.f72198e = i10;
        this.f72199f = z10;
        this.f72200g = z11;
        if (bArr != null) {
            this.f72214u = bArr;
            this.f72194a = null;
        } else {
            this.f72194a = Collections.unmodifiableList((List) io.odeeo.internal.s0.a.checkNotNull(list));
        }
        this.f72201h = map;
        this.f72204k = rVar;
        this.f72202i = new io.odeeo.internal.s0.i<>();
        this.f72203j = vVar;
        this.f72207n = 2;
        this.f72206m = new e(looper);
    }

    @Override // io.odeeo.internal.h.f
    public void acquire(@Nullable g.a aVar) {
        if (this.f72208o < 0) {
            io.odeeo.internal.s0.p.e("DefaultDrmSession", "Session reference count less than zero: " + this.f72208o);
            this.f72208o = 0;
        }
        if (aVar != null) {
            this.f72202i.add(aVar);
        }
        int i10 = this.f72208o + 1;
        this.f72208o = i10;
        if (i10 == 1) {
            io.odeeo.internal.s0.a.checkState(this.f72207n == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.f72209p = handlerThread;
            handlerThread.start();
            this.f72210q = new c(this.f72209p.getLooper());
            if (d()) {
                a(true);
            }
        } else if (aVar != null && b() && this.f72202i.count(aVar) == 1) {
            aVar.drmSessionAcquired(this.f72207n);
        }
        this.f72197d.onReferenceCountIncremented(this, this.f72208o);
    }

    public final void c() {
        if (this.f72198e == 0 && this.f72207n == 4) {
            g0.castNonNull(this.f72213t);
            a(false);
        }
    }

    public final boolean d() {
        if (b()) {
            return true;
        }
        try {
            byte[] bArrOpenSession = this.f72195b.openSession();
            this.f72213t = bArrOpenSession;
            this.f72211r = this.f72195b.createCryptoConfig(bArrOpenSession);
            final int i10 = 3;
            this.f72207n = 3;
            a(new io.odeeo.internal.s0.h() { // from class: gb.a
                @Override // io.odeeo.internal.s0.h
                public final void accept(Object obj) {
                    ((g.a) obj).drmSessionAcquired(i10);
                }
            });
            io.odeeo.internal.s0.a.checkNotNull(this.f72213t);
            return true;
        } catch (NotProvisionedException unused) {
            this.f72196c.provisionRequired(this);
            return false;
        } catch (Exception e10) {
            a(e10, 1);
            return false;
        }
    }

    public final boolean e() {
        try {
            this.f72195b.restoreKeys(this.f72213t, this.f72214u);
            return true;
        } catch (Exception e10) {
            a(e10, 1);
            return false;
        }
    }

    @Override // io.odeeo.internal.h.f
    @Nullable
    public final io.odeeo.internal.g.b getCryptoConfig() {
        return this.f72211r;
    }

    @Override // io.odeeo.internal.h.f
    @Nullable
    public final f.a getError() {
        if (this.f72207n == 1) {
            return this.f72212s;
        }
        return null;
    }

    @Override // io.odeeo.internal.h.f
    @Nullable
    public byte[] getOfflineLicenseKeySetId() {
        return this.f72214u;
    }

    @Override // io.odeeo.internal.h.f
    public final UUID getSchemeUuid() {
        return this.f72205l;
    }

    @Override // io.odeeo.internal.h.f
    public final int getState() {
        return this.f72207n;
    }

    public boolean hasSessionId(byte[] bArr) {
        return Arrays.equals(this.f72213t, bArr);
    }

    public void onMediaDrmEvent(int i10) {
        if (i10 != 2) {
            return;
        }
        c();
    }

    public void onProvisionCompleted() {
        if (d()) {
            a(true);
        }
    }

    public void onProvisionError(Exception exc, boolean z10) {
        a(exc, z10 ? 1 : 3);
    }

    @Override // io.odeeo.internal.h.f
    public boolean playClearSamplesWithoutKeys() {
        return this.f72199f;
    }

    public void provision() {
        this.f72216w = this.f72195b.getProvisionRequest();
        ((c) g0.castNonNull(this.f72210q)).a(0, io.odeeo.internal.s0.a.checkNotNull(this.f72216w), true);
    }

    @Override // io.odeeo.internal.h.f
    @Nullable
    public Map<String, String> queryKeyStatus() {
        byte[] bArr = this.f72213t;
        if (bArr == null) {
            return null;
        }
        return this.f72195b.queryKeyStatus(bArr);
    }

    @Override // io.odeeo.internal.h.f
    public void release(@Nullable g.a aVar) {
        int i10 = this.f72208o;
        if (i10 <= 0) {
            io.odeeo.internal.s0.p.e("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i11 = i10 - 1;
        this.f72208o = i11;
        if (i11 == 0) {
            this.f72207n = 0;
            ((e) g0.castNonNull(this.f72206m)).removeCallbacksAndMessages(null);
            ((c) g0.castNonNull(this.f72210q)).release();
            this.f72210q = null;
            ((HandlerThread) g0.castNonNull(this.f72209p)).quit();
            this.f72209p = null;
            this.f72211r = null;
            this.f72212s = null;
            this.f72215v = null;
            this.f72216w = null;
            byte[] bArr = this.f72213t;
            if (bArr != null) {
                this.f72195b.closeSession(bArr);
                this.f72213t = null;
            }
        }
        if (aVar != null) {
            this.f72202i.remove(aVar);
            if (this.f72202i.count(aVar) == 0) {
                aVar.drmSessionReleased();
            }
        }
        this.f72197d.onReferenceCountDecremented(this, this.f72208o);
    }

    @Override // io.odeeo.internal.h.f
    public boolean requiresSecureDecoder(String str) {
        return this.f72195b.requiresSecureDecoder((byte[]) io.odeeo.internal.s0.a.checkStateNotNull(this.f72213t), str);
    }

    public final void b(Object obj, Object obj2) {
        if (obj == this.f72216w) {
            if (this.f72207n == 2 || b()) {
                this.f72216w = null;
                if (obj2 instanceof Exception) {
                    this.f72196c.onProvisionError((Exception) obj2, false);
                    return;
                }
                try {
                    this.f72195b.provideProvisionResponse((byte[]) obj2);
                    this.f72196c.onProvisionCompleted();
                } catch (Exception e10) {
                    this.f72196c.onProvisionError(e10, true);
                }
            }
        }
    }

    @SuppressLint({"HandlerLeak"})
    public class c extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @GuardedBy("this")
        public boolean f72217a;

        public c(Looper looper) {
            super(looper);
        }

        public void a(int i10, Object obj, boolean z10) {
            obtainMessage(i10, new d(io.odeeo.internal.c0.n.getNewId(), z10, SystemClock.elapsedRealtime(), obj)).sendToTarget();
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object objExecuteProvisionRequest;
            d dVar = (d) message.obj;
            try {
                int i10 = message.what;
                if (i10 == 0) {
                    b bVar = b.this;
                    objExecuteProvisionRequest = bVar.f72204k.executeProvisionRequest(bVar.f72205l, (m.h) dVar.f72222d);
                } else {
                    if (i10 != 1) {
                        throw new RuntimeException();
                    }
                    b bVar2 = b.this;
                    objExecuteProvisionRequest = bVar2.f72204k.executeKeyRequest(bVar2.f72205l, (m.b) dVar.f72222d);
                }
            } catch (s e10) {
                boolean zA = a(message, e10);
                objExecuteProvisionRequest = e10;
                if (zA) {
                    return;
                }
            } catch (Exception e11) {
                io.odeeo.internal.s0.p.w("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e11);
                objExecuteProvisionRequest = e11;
            }
            b.this.f72203j.onLoadTaskConcluded(dVar.f72219a);
            synchronized (this) {
                try {
                    if (!this.f72217a) {
                        b.this.f72206m.obtainMessage(message.what, Pair.create(dVar.f72222d, objExecuteProvisionRequest)).sendToTarget();
                    }
                } finally {
                }
            }
        }

        public synchronized void release() {
            removeCallbacksAndMessages(null);
            this.f72217a = true;
        }

        public final boolean a(Message message, s sVar) {
            IOException fVar;
            d dVar = (d) message.obj;
            if (!dVar.f72220b) {
                return false;
            }
            int i10 = dVar.f72223e + 1;
            dVar.f72223e = i10;
            if (i10 > b.this.f72203j.getMinimumLoadableRetryCount(3)) {
                return false;
            }
            io.odeeo.internal.c0.n nVar = new io.odeeo.internal.c0.n(dVar.f72219a, sVar.f72310a, sVar.f72311b, sVar.f72312c, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - dVar.f72221c, sVar.f72313d);
            io.odeeo.internal.c0.q qVar = new io.odeeo.internal.c0.q(3);
            if (sVar.getCause() instanceof IOException) {
                fVar = (IOException) sVar.getCause();
            } else {
                fVar = new f(sVar.getCause());
            }
            long retryDelayMsFor = b.this.f72203j.getRetryDelayMsFor(new v.c(nVar, qVar, fVar, dVar.f72223e));
            if (retryDelayMsFor == -9223372036854775807L) {
                return false;
            }
            synchronized (this) {
                try {
                    if (this.f72217a) {
                        return false;
                    }
                    sendMessageDelayed(Message.obtain(message), retryDelayMsFor);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void a(boolean z10) {
        if (this.f72200g) {
            return;
        }
        byte[] bArr = (byte[]) g0.castNonNull(this.f72213t);
        int i10 = this.f72198e;
        if (i10 != 0 && i10 != 1) {
            if (i10 == 2) {
                if (this.f72214u == null || e()) {
                    a(bArr, 2, z10);
                    return;
                }
                return;
            }
            if (i10 != 3) {
                return;
            }
            io.odeeo.internal.s0.a.checkNotNull(this.f72214u);
            io.odeeo.internal.s0.a.checkNotNull(this.f72213t);
            a(this.f72214u, 3, z10);
            return;
        }
        if (this.f72214u == null) {
            a(bArr, 1, z10);
            return;
        }
        if (this.f72207n == 4 || e()) {
            long jA = a();
            if (this.f72198e != 0 || jA > 60) {
                if (jA <= 0) {
                    a(new q(), 2);
                    return;
                } else {
                    this.f72207n = 4;
                    a(new io.odeeo.internal.s0.h() { // from class: gb.b
                        @Override // io.odeeo.internal.s0.h
                        public final void accept(Object obj) {
                            ((g.a) obj).drmKeysRestored();
                        }
                    });
                    return;
                }
            }
            io.odeeo.internal.s0.p.d("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + jA);
            a(bArr, 2, z10);
        }
    }

    public final boolean b() {
        int i10 = this.f72207n;
        return i10 == 3 || i10 == 4;
    }

    public final long a() {
        if (!io.odeeo.internal.d.h.f70989d.equals(this.f72205l)) {
            return Long.MAX_VALUE;
        }
        Pair pair = (Pair) io.odeeo.internal.s0.a.checkNotNull(u.getLicenseDurationRemainingSec(this));
        return Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
    }

    public final void a(byte[] bArr, int i10, boolean z10) {
        try {
            this.f72215v = this.f72195b.getKeyRequest(bArr, this.f72194a, i10, this.f72201h);
            ((c) g0.castNonNull(this.f72210q)).a(1, io.odeeo.internal.s0.a.checkNotNull(this.f72215v), z10);
        } catch (Exception e10) {
            a(e10, true);
        }
    }

    public final void a(Object obj, Object obj2) {
        if (obj == this.f72215v && b()) {
            this.f72215v = null;
            if (obj2 instanceof Exception) {
                a((Exception) obj2, false);
                return;
            }
            try {
                byte[] bArr = (byte[]) obj2;
                if (this.f72198e == 3) {
                    this.f72195b.provideKeyResponse((byte[]) g0.castNonNull(this.f72214u), bArr);
                    a(new io.odeeo.internal.s0.h() { // from class: gb.c
                        @Override // io.odeeo.internal.s0.h
                        public final void accept(Object obj3) {
                            ((g.a) obj3).drmKeysRemoved();
                        }
                    });
                    return;
                }
                byte[] bArrProvideKeyResponse = this.f72195b.provideKeyResponse(this.f72213t, bArr);
                int i10 = this.f72198e;
                if ((i10 == 2 || (i10 == 0 && this.f72214u != null)) && bArrProvideKeyResponse != null && bArrProvideKeyResponse.length != 0) {
                    this.f72214u = bArrProvideKeyResponse;
                }
                this.f72207n = 4;
                a(new io.odeeo.internal.s0.h() { // from class: gb.d
                    @Override // io.odeeo.internal.s0.h
                    public final void accept(Object obj3) {
                        ((g.a) obj3).drmKeysLoaded();
                    }
                });
            } catch (Exception e10) {
                a(e10, true);
            }
        }
    }

    public final void a(Exception exc, boolean z10) {
        if (exc instanceof NotProvisionedException) {
            this.f72196c.provisionRequired(this);
        } else {
            a(exc, z10 ? 1 : 2);
        }
    }

    public final void a(final Exception exc, int i10) {
        this.f72212s = new f.a(exc, j.getErrorCodeForMediaDrmException(exc, i10));
        io.odeeo.internal.s0.p.e("DefaultDrmSession", "DRM session error", exc);
        a(new io.odeeo.internal.s0.h() { // from class: gb.e
            @Override // io.odeeo.internal.s0.h
            public final void accept(Object obj) {
                ((g.a) obj).drmSessionManagerError(exc);
            }
        });
        if (this.f72207n != 4) {
            this.f72207n = 1;
        }
    }

    public final void a(io.odeeo.internal.s0.h<g.a> hVar) {
        Iterator<g.a> it = this.f72202i.elementSet().iterator();
        while (it.hasNext()) {
            hVar.accept(it.next());
        }
    }
}
