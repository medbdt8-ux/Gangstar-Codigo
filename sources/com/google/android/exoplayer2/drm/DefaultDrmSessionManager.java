package com.google.android.exoplayer2.drm;

import android.media.ResourceBusyException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DefaultDrmSession;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.drm.p;
import com.google.android.exoplayer2.drm.t;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Sets;
import com.google.common.collect.z5;
import i2.u1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class DefaultDrmSessionManager implements DrmSessionManager {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final UUID f21816c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final t.g f21817d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a0 f21818e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashMap f21819f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f21820g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int[] f21821h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f21822i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final f f21823j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.i f21824k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final g f21825l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f21826m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final List f21827n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Set f21828o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Set f21829p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f21830q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private t f21831r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private DefaultDrmSession f21832s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private DefaultDrmSession f21833t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Looper f21834u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Handler f21835v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f21836w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private byte[] f21837x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private u1 f21838y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    volatile d f21839z;

    public static final class MissingSchemeDataException extends Exception {
        private MissingSchemeDataException(UUID uuid) {
            super("Media does not support uuid: " + uuid);
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f21843d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f21845f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HashMap f21840a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private UUID f21841b = C.f21025d;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private t.g f21842c = FrameworkMediaDrm.f21869d;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private com.google.android.exoplayer2.upstream.i f21846g = new com.google.android.exoplayer2.upstream.h();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int[] f21844e = new int[0];

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f21847h = 300000;

        public DefaultDrmSessionManager build(a0 a0Var) {
            return new DefaultDrmSessionManager(this.f21841b, this.f21842c, a0Var, this.f21840a, this.f21843d, this.f21844e, this.f21845f, this.f21846g, this.f21847h);
        }

        public b setKeyRequestParameters(@Nullable Map<String, String> map) {
            this.f21840a.clear();
            if (map != null) {
                this.f21840a.putAll(map);
            }
            return this;
        }

        public b setLoadErrorHandlingPolicy(com.google.android.exoplayer2.upstream.i iVar) {
            this.f21846g = (com.google.android.exoplayer2.upstream.i) Assertions.checkNotNull(iVar);
            return this;
        }

        public b setMultiSession(boolean z10) {
            this.f21843d = z10;
            return this;
        }

        public b setPlayClearSamplesWithoutKeys(boolean z10) {
            this.f21845f = z10;
            return this;
        }

        public b setSessionKeepaliveMs(long j10) {
            Assertions.checkArgument(j10 > 0 || j10 == -9223372036854775807L);
            this.f21847h = j10;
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
            this.f21844e = (int[]) iArr.clone();
            return this;
        }

        public b setUuidAndExoMediaDrmProvider(UUID uuid, t.g gVar) {
            this.f21841b = (UUID) Assertions.checkNotNull(uuid);
            this.f21842c = (t.g) Assertions.checkNotNull(gVar);
            return this;
        }
    }

    private class c implements t.d {
        private c() {
        }

        @Override // com.google.android.exoplayer2.drm.t.d
        public void onEvent(t tVar, @Nullable byte[] bArr, int i10, int i11, @Nullable byte[] bArr2) {
            ((d) Assertions.checkNotNull(DefaultDrmSessionManager.this.f21839z)).obtainMessage(i10, bArr).sendToTarget();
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
            for (DefaultDrmSession defaultDrmSession : DefaultDrmSessionManager.this.f21827n) {
                if (defaultDrmSession.hasSessionId(bArr)) {
                    defaultDrmSession.onMediaDrmEvent(message.what);
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class e implements DrmSessionManager.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p.a f21850b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private DrmSession f21851c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f21852d;

        public e(@Nullable p.a aVar) {
            this.f21850b = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(Format format) {
            if (DefaultDrmSessionManager.this.f21830q == 0 || this.f21852d) {
                return;
            }
            DefaultDrmSessionManager defaultDrmSessionManager = DefaultDrmSessionManager.this;
            this.f21851c = defaultDrmSessionManager.o((Looper) Assertions.checkNotNull(defaultDrmSessionManager.f21834u), this.f21850b, format, false);
            DefaultDrmSessionManager.this.f21828o.add(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e() {
            if (this.f21852d) {
                return;
            }
            DrmSession drmSession = this.f21851c;
            if (drmSession != null) {
                drmSession.release(this.f21850b);
            }
            DefaultDrmSessionManager.this.f21828o.remove(this);
            this.f21852d = true;
        }

        public void acquire(final Format format) {
            ((Handler) Assertions.checkNotNull(DefaultDrmSessionManager.this.f21835v)).post(new Runnable() { // from class: com.google.android.exoplayer2.drm.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f21881a.d(format);
                }
            });
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionManager.b
        public void release() {
            Util.postOrRun((Handler) Assertions.checkNotNull(DefaultDrmSessionManager.this.f21835v), new Runnable() { // from class: com.google.android.exoplayer2.drm.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f21883a.e();
                }
            });
        }
    }

    private class f implements DefaultDrmSession.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set f21854a = new HashSet();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private DefaultDrmSession f21855b;

        public f(DefaultDrmSessionManager defaultDrmSessionManager) {
        }

        @Override // com.google.android.exoplayer2.drm.DefaultDrmSession.a
        public void onProvisionCompleted() {
            this.f21855b = null;
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) this.f21854a);
            this.f21854a.clear();
            z5 it = immutableListCopyOf.iterator();
            while (it.hasNext()) {
                ((DefaultDrmSession) it.next()).onProvisionCompleted();
            }
        }

        @Override // com.google.android.exoplayer2.drm.DefaultDrmSession.a
        public void onProvisionError(Exception exc, boolean z10) {
            this.f21855b = null;
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) this.f21854a);
            this.f21854a.clear();
            z5 it = immutableListCopyOf.iterator();
            while (it.hasNext()) {
                ((DefaultDrmSession) it.next()).onProvisionError(exc, z10);
            }
        }

        public void onSessionFullyReleased(DefaultDrmSession defaultDrmSession) {
            this.f21854a.remove(defaultDrmSession);
            if (this.f21855b == defaultDrmSession) {
                this.f21855b = null;
                if (this.f21854a.isEmpty()) {
                    return;
                }
                DefaultDrmSession defaultDrmSession2 = (DefaultDrmSession) this.f21854a.iterator().next();
                this.f21855b = defaultDrmSession2;
                defaultDrmSession2.provision();
            }
        }

        @Override // com.google.android.exoplayer2.drm.DefaultDrmSession.a
        public void provisionRequired(DefaultDrmSession defaultDrmSession) {
            this.f21854a.add(defaultDrmSession);
            if (this.f21855b != null) {
                return;
            }
            this.f21855b = defaultDrmSession;
            defaultDrmSession.provision();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class g implements DefaultDrmSession.b {
        private g() {
        }

        @Override // com.google.android.exoplayer2.drm.DefaultDrmSession.b
        public void onReferenceCountDecremented(final DefaultDrmSession defaultDrmSession, int i10) {
            if (i10 == 1 && DefaultDrmSessionManager.this.f21830q > 0 && DefaultDrmSessionManager.this.f21826m != -9223372036854775807L) {
                DefaultDrmSessionManager.this.f21829p.add(defaultDrmSession);
                ((Handler) Assertions.checkNotNull(DefaultDrmSessionManager.this.f21835v)).postAtTime(new Runnable() { // from class: com.google.android.exoplayer2.drm.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        defaultDrmSession.release(null);
                    }
                }, defaultDrmSession, SystemClock.uptimeMillis() + DefaultDrmSessionManager.this.f21826m);
            } else if (i10 == 0) {
                DefaultDrmSessionManager.this.f21827n.remove(defaultDrmSession);
                if (DefaultDrmSessionManager.this.f21832s == defaultDrmSession) {
                    DefaultDrmSessionManager.this.f21832s = null;
                }
                if (DefaultDrmSessionManager.this.f21833t == defaultDrmSession) {
                    DefaultDrmSessionManager.this.f21833t = null;
                }
                DefaultDrmSessionManager.this.f21823j.onSessionFullyReleased(defaultDrmSession);
                if (DefaultDrmSessionManager.this.f21826m != -9223372036854775807L) {
                    ((Handler) Assertions.checkNotNull(DefaultDrmSessionManager.this.f21835v)).removeCallbacksAndMessages(defaultDrmSession);
                    DefaultDrmSessionManager.this.f21829p.remove(defaultDrmSession);
                }
            }
            DefaultDrmSessionManager.this.x();
        }

        @Override // com.google.android.exoplayer2.drm.DefaultDrmSession.b
        public void onReferenceCountIncremented(DefaultDrmSession defaultDrmSession, int i10) {
            if (DefaultDrmSessionManager.this.f21826m != -9223372036854775807L) {
                DefaultDrmSessionManager.this.f21829p.remove(defaultDrmSession);
                ((Handler) Assertions.checkNotNull(DefaultDrmSessionManager.this.f21835v)).removeCallbacksAndMessages(defaultDrmSession);
            }
        }
    }

    private void A(DrmSession drmSession, p.a aVar) {
        drmSession.release(aVar);
        if (this.f21826m != -9223372036854775807L) {
            drmSession.release(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public DrmSession o(Looper looper, p.a aVar, Format format, boolean z10) {
        List listT;
        w(looper);
        DrmInitData drmInitData = format.f21101p;
        if (drmInitData == null) {
            return v(MimeTypes.getTrackType(format.f21098m), z10);
        }
        DefaultDrmSession defaultDrmSessionS = null;
        Object[] objArr = 0;
        if (this.f21837x == null) {
            listT = t((DrmInitData) Assertions.checkNotNull(drmInitData), this.f21816c, false);
            if (listT.isEmpty()) {
                MissingSchemeDataException missingSchemeDataException = new MissingSchemeDataException(this.f21816c);
                Log.e("DefaultDrmSessionMgr", "DRM error", missingSchemeDataException);
                if (aVar != null) {
                    aVar.drmSessionManagerError(missingSchemeDataException);
                }
                return new s(new DrmSession.DrmSessionException(missingSchemeDataException, 6003));
            }
        } else {
            listT = null;
        }
        if (this.f21820g) {
            Iterator it = this.f21827n.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                DefaultDrmSession defaultDrmSession = (DefaultDrmSession) it.next();
                if (Util.areEqual(defaultDrmSession.f21784a, listT)) {
                    defaultDrmSessionS = defaultDrmSession;
                    break;
                }
            }
        } else {
            defaultDrmSessionS = this.f21833t;
        }
        if (defaultDrmSessionS == null) {
            defaultDrmSessionS = s(listT, false, aVar, z10);
            if (!this.f21820g) {
                this.f21833t = defaultDrmSessionS;
            }
            this.f21827n.add(defaultDrmSessionS);
        } else {
            defaultDrmSessionS.acquire(aVar);
        }
        return defaultDrmSessionS;
    }

    private static boolean p(DrmSession drmSession) {
        return drmSession.getState() == 1 && (Util.f25287a < 19 || (((DrmSession.DrmSessionException) Assertions.checkNotNull(drmSession.getError())).getCause() instanceof ResourceBusyException));
    }

    private boolean q(DrmInitData drmInitData) {
        if (this.f21837x != null) {
            return true;
        }
        if (t(drmInitData, this.f21816c, true).isEmpty()) {
            if (drmInitData.f21860e != 1 || !drmInitData.get(0).matches(C.f21023b)) {
                return false;
            }
            Log.w("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + this.f21816c);
        }
        String str = drmInitData.f21859c;
        if (str == null || "cenc".equals(str)) {
            return true;
        }
        return "cbcs".equals(str) ? Util.f25287a >= 25 : ("cbc1".equals(str) || "cens".equals(str)) ? false : true;
    }

    private DefaultDrmSession r(List list, boolean z10, p.a aVar) {
        Assertions.checkNotNull(this.f21831r);
        DefaultDrmSession defaultDrmSession = new DefaultDrmSession(this.f21816c, this.f21831r, this.f21823j, this.f21825l, list, this.f21836w, this.f21822i | z10, z10, this.f21837x, this.f21819f, this.f21818e, (Looper) Assertions.checkNotNull(this.f21834u), this.f21824k, (u1) Assertions.checkNotNull(this.f21838y));
        defaultDrmSession.acquire(aVar);
        if (this.f21826m != -9223372036854775807L) {
            defaultDrmSession.acquire(null);
        }
        return defaultDrmSession;
    }

    private DefaultDrmSession s(List list, boolean z10, p.a aVar, boolean z11) {
        DefaultDrmSession defaultDrmSessionR = r(list, z10, aVar);
        if (p(defaultDrmSessionR) && !this.f21829p.isEmpty()) {
            y();
            A(defaultDrmSessionR, aVar);
            defaultDrmSessionR = r(list, z10, aVar);
        }
        if (!p(defaultDrmSessionR) || !z11 || this.f21828o.isEmpty()) {
            return defaultDrmSessionR;
        }
        z();
        if (!this.f21829p.isEmpty()) {
            y();
        }
        A(defaultDrmSessionR, aVar);
        return r(list, z10, aVar);
    }

    private static List t(DrmInitData drmInitData, UUID uuid, boolean z10) {
        ArrayList arrayList = new ArrayList(drmInitData.f21860e);
        for (int i10 = 0; i10 < drmInitData.f21860e; i10++) {
            DrmInitData.SchemeData schemeData = drmInitData.get(i10);
            if ((schemeData.matches(uuid) || (C.f21024c.equals(uuid) && schemeData.matches(C.f21023b))) && (schemeData.f21865f != null || z10)) {
                arrayList.add(schemeData);
            }
        }
        return arrayList;
    }

    private synchronized void u(Looper looper) {
        try {
            Looper looper2 = this.f21834u;
            if (looper2 == null) {
                this.f21834u = looper;
                this.f21835v = new Handler(looper);
            } else {
                Assertions.checkState(looper2 == looper);
                Assertions.checkNotNull(this.f21835v);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private DrmSession v(int i10, boolean z10) {
        t tVar = (t) Assertions.checkNotNull(this.f21831r);
        if ((tVar.getCryptoType() == 2 && u.f21918d) || Util.linearSearch(this.f21821h, i10) == -1 || tVar.getCryptoType() == 1) {
            return null;
        }
        DefaultDrmSession defaultDrmSession = this.f21832s;
        if (defaultDrmSession == null) {
            DefaultDrmSession defaultDrmSessionS = s(ImmutableList.of(), true, null, z10);
            this.f21827n.add(defaultDrmSessionS);
            this.f21832s = defaultDrmSessionS;
        } else {
            defaultDrmSession.acquire(null);
        }
        return this.f21832s;
    }

    private void w(Looper looper) {
        if (this.f21839z == null) {
            this.f21839z = new d(looper);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        if (this.f21831r != null && this.f21830q == 0 && this.f21827n.isEmpty() && this.f21828o.isEmpty()) {
            ((t) Assertions.checkNotNull(this.f21831r)).release();
            this.f21831r = null;
        }
    }

    private void y() {
        z5 it = ImmutableSet.copyOf((Collection) this.f21829p).iterator();
        while (it.hasNext()) {
            ((DrmSession) it.next()).release(null);
        }
    }

    private void z() {
        z5 it = ImmutableSet.copyOf((Collection) this.f21828o).iterator();
        while (it.hasNext()) {
            ((e) it.next()).release();
        }
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionManager
    @Nullable
    public DrmSession acquireSession(@Nullable p.a aVar, Format format) {
        Assertions.checkState(this.f21830q > 0);
        Assertions.checkStateNotNull(this.f21834u);
        return o(this.f21834u, aVar, format, true);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionManager
    public int getCryptoType(Format format) {
        int cryptoType = ((t) Assertions.checkNotNull(this.f21831r)).getCryptoType();
        DrmInitData drmInitData = format.f21101p;
        if (drmInitData != null) {
            if (q(drmInitData)) {
                return cryptoType;
            }
            return 1;
        }
        if (Util.linearSearch(this.f21821h, MimeTypes.getTrackType(format.f21098m)) != -1) {
            return cryptoType;
        }
        return 0;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionManager
    public DrmSessionManager.b preacquireSession(@Nullable p.a aVar, Format format) {
        Assertions.checkState(this.f21830q > 0);
        Assertions.checkStateNotNull(this.f21834u);
        e eVar = new e(aVar);
        eVar.acquire(format);
        return eVar;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionManager
    public final void prepare() {
        int i10 = this.f21830q;
        this.f21830q = i10 + 1;
        if (i10 != 0) {
            return;
        }
        if (this.f21831r == null) {
            t tVarAcquireExoMediaDrm = this.f21817d.acquireExoMediaDrm(this.f21816c);
            this.f21831r = tVarAcquireExoMediaDrm;
            tVarAcquireExoMediaDrm.setOnEventListener(new c());
        } else if (this.f21826m != -9223372036854775807L) {
            for (int i11 = 0; i11 < this.f21827n.size(); i11++) {
                ((DefaultDrmSession) this.f21827n.get(i11)).acquire(null);
            }
        }
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionManager
    public final void release() {
        int i10 = this.f21830q - 1;
        this.f21830q = i10;
        if (i10 != 0) {
            return;
        }
        if (this.f21826m != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.f21827n);
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                ((DefaultDrmSession) arrayList.get(i11)).release(null);
            }
        }
        z();
        x();
    }

    public void setMode(int i10, @Nullable byte[] bArr) {
        Assertions.checkState(this.f21827n.isEmpty());
        if (i10 == 1 || i10 == 3) {
            Assertions.checkNotNull(bArr);
        }
        this.f21836w = i10;
        this.f21837x = bArr;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionManager
    public void setPlayer(Looper looper, u1 u1Var) {
        u(looper);
        this.f21838y = u1Var;
    }

    @Deprecated
    public DefaultDrmSessionManager(UUID uuid, t tVar, a0 a0Var, @Nullable HashMap<String, String> map) {
        this(uuid, tVar, a0Var, map == null ? new HashMap<>() : map, false, 3);
    }

    @Deprecated
    public DefaultDrmSessionManager(UUID uuid, t tVar, a0 a0Var, @Nullable HashMap<String, String> map, boolean z10) {
        this(uuid, tVar, a0Var, map == null ? new HashMap<>() : map, z10, 3);
    }

    @Deprecated
    public DefaultDrmSessionManager(UUID uuid, t tVar, a0 a0Var, @Nullable HashMap<String, String> map, boolean z10, int i10) {
        this(uuid, new t.a(tVar), a0Var, map == null ? new HashMap<>() : map, z10, new int[0], false, new com.google.android.exoplayer2.upstream.h(i10), 300000L);
    }

    private DefaultDrmSessionManager(UUID uuid, t.g gVar, a0 a0Var, HashMap map, boolean z10, int[] iArr, boolean z11, com.google.android.exoplayer2.upstream.i iVar, long j10) {
        Assertions.checkNotNull(uuid);
        Assertions.checkArgument(!C.f21023b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f21816c = uuid;
        this.f21817d = gVar;
        this.f21818e = a0Var;
        this.f21819f = map;
        this.f21820g = z10;
        this.f21821h = iArr;
        this.f21822i = z11;
        this.f21824k = iVar;
        this.f21823j = new f(this);
        this.f21825l = new g();
        this.f21836w = 0;
        this.f21827n = new ArrayList();
        this.f21828o = Sets.newIdentityHashSet();
        this.f21829p = Sets.newIdentityHashSet();
        this.f21826m = j10;
    }
}
