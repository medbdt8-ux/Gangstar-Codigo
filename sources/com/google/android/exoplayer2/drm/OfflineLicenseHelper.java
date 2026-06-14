package com.google.android.exoplayer2.drm;

import android.os.ConditionVariable;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManager;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.p;
import com.google.android.exoplayer2.drm.t;
import com.google.android.exoplayer2.source.w;
import com.google.android.exoplayer2.upstream.c;
import com.google.android.exoplayer2.util.Assertions;
import i2.u1;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
@RequiresApi(18)
public final class OfflineLicenseHelper {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Format f21873e = new Format.b().setDrmInitData(new DrmInitData(new DrmInitData.SchemeData[0])).build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConditionVariable f21874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DefaultDrmSessionManager f21875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HandlerThread f21876c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p.a f21877d;

    class a implements p {
        a() {
        }

        @Override // com.google.android.exoplayer2.drm.p
        public void onDrmKeysLoaded(int i10, @Nullable w.b bVar) {
            OfflineLicenseHelper.this.f21874a.open();
        }

        @Override // com.google.android.exoplayer2.drm.p
        public void onDrmKeysRemoved(int i10, @Nullable w.b bVar) {
            OfflineLicenseHelper.this.f21874a.open();
        }

        @Override // com.google.android.exoplayer2.drm.p
        public void onDrmKeysRestored(int i10, @Nullable w.b bVar) {
            OfflineLicenseHelper.this.f21874a.open();
        }

        @Override // com.google.android.exoplayer2.drm.p
        @Deprecated
        public /* bridge */ /* synthetic */ void onDrmSessionAcquired(int i10, @Nullable w.b bVar) {
            super.onDrmSessionAcquired(i10, bVar);
        }

        @Override // com.google.android.exoplayer2.drm.p
        public void onDrmSessionManagerError(int i10, @Nullable w.b bVar, Exception exc) {
            OfflineLicenseHelper.this.f21874a.open();
        }

        @Override // com.google.android.exoplayer2.drm.p
        public /* bridge */ /* synthetic */ void onDrmSessionReleased(int i10, @Nullable w.b bVar) {
            super.onDrmSessionReleased(i10, bVar);
        }

        @Override // com.google.android.exoplayer2.drm.p
        public /* bridge */ /* synthetic */ void onDrmSessionAcquired(int i10, @Nullable w.b bVar, int i11) {
            super.onDrmSessionAcquired(i10, bVar, i11);
        }
    }

    @Deprecated
    public OfflineLicenseHelper(UUID uuid, t.g gVar, a0 a0Var, @Nullable Map<String, String> map, p.a aVar) {
        this(new DefaultDrmSessionManager.b().setUuidAndExoMediaDrmProvider(uuid, gVar).setKeyRequestParameters(map).build(a0Var), aVar);
    }

    private byte[] b(int i10, byte[] bArr, Format format) throws DrmSession.DrmSessionException {
        this.f21875b.setPlayer(this.f21876c.getLooper(), u1.f55202b);
        this.f21875b.prepare();
        DrmSession drmSessionC = c(i10, bArr, format);
        DrmSession.DrmSessionException error = drmSessionC.getError();
        byte[] offlineLicenseKeySetId = drmSessionC.getOfflineLicenseKeySetId();
        drmSessionC.release(this.f21877d);
        this.f21875b.release();
        if (error == null) {
            return (byte[]) Assertions.checkNotNull(offlineLicenseKeySetId);
        }
        throw error;
    }

    private DrmSession c(int i10, byte[] bArr, Format format) {
        Assertions.checkNotNull(format.f21101p);
        this.f21875b.setMode(i10, bArr);
        this.f21874a.close();
        DrmSession drmSessionAcquireSession = this.f21875b.acquireSession(this.f21877d, format);
        this.f21874a.block();
        return (DrmSession) Assertions.checkNotNull(drmSessionAcquireSession);
    }

    public static OfflineLicenseHelper newWidevineInstance(String str, c.a aVar, p.a aVar2) {
        return newWidevineInstance(str, false, aVar, aVar2);
    }

    public synchronized byte[] downloadLicense(Format format) throws DrmSession.DrmSessionException {
        Assertions.checkArgument(format.f21101p != null);
        return b(2, null, format);
    }

    public synchronized Pair<Long, Long> getLicenseDurationRemainingSec(byte[] bArr) throws DrmSession.DrmSessionException {
        Assertions.checkNotNull(bArr);
        this.f21875b.setPlayer(this.f21876c.getLooper(), u1.f55202b);
        this.f21875b.prepare();
        DrmSession drmSessionC = c(1, bArr, f21873e);
        DrmSession.DrmSessionException error = drmSessionC.getError();
        Pair<Long, Long> licenseDurationRemainingSec = WidevineUtil.getLicenseDurationRemainingSec(drmSessionC);
        drmSessionC.release(this.f21877d);
        this.f21875b.release();
        if (error == null) {
            return (Pair) Assertions.checkNotNull(licenseDurationRemainingSec);
        }
        if (!(error.getCause() instanceof KeysExpiredException)) {
            throw error;
        }
        return Pair.create(0L, 0L);
    }

    public void release() {
        this.f21876c.quit();
    }

    public synchronized void releaseLicense(byte[] bArr) throws DrmSession.DrmSessionException {
        Assertions.checkNotNull(bArr);
        b(3, bArr, f21873e);
    }

    public synchronized byte[] renewLicense(byte[] bArr) throws DrmSession.DrmSessionException {
        Assertions.checkNotNull(bArr);
        return b(2, bArr, f21873e);
    }

    public static OfflineLicenseHelper newWidevineInstance(String str, boolean z10, c.a aVar, p.a aVar2) {
        return newWidevineInstance(str, z10, aVar, null, aVar2);
    }

    public static OfflineLicenseHelper newWidevineInstance(String str, boolean z10, c.a aVar, @Nullable Map<String, String> map, p.a aVar2) {
        return new OfflineLicenseHelper(new DefaultDrmSessionManager.b().setKeyRequestParameters(map).build(new z(str, z10, aVar)), aVar2);
    }

    public OfflineLicenseHelper(DefaultDrmSessionManager defaultDrmSessionManager, p.a aVar) {
        this.f21875b = defaultDrmSessionManager;
        this.f21877d = aVar;
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:OfflineLicenseHelper");
        this.f21876c = handlerThread;
        handlerThread.start();
        this.f21874a = new ConditionVariable();
        aVar.addEventListener(new Handler(handlerThread.getLooper()), new a());
    }
}
