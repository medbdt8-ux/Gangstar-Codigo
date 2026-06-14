package io.bidmachine.media3.exoplayer.drm;

import android.os.ConditionVariable;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.common.util.concurrent.SettableFuture;
import io.bidmachine.media3.common.DrmInitData;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.datasource.a;
import io.bidmachine.media3.exoplayer.drm.DefaultDrmSessionManager;
import io.bidmachine.media3.exoplayer.drm.DrmSession;
import io.bidmachine.media3.exoplayer.drm.p;
import io.bidmachine.media3.exoplayer.source.z;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import r7.b2;

/* JADX INFO: loaded from: classes9.dex */
public final class OfflineLicenseHelper {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Format f59263f = new Format.b().setDrmInitData(new DrmInitData(new DrmInitData.SchemeData[0])).build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConditionVariable f59264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DefaultDrmSessionManager f59265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HandlerThread f59266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f59267d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p.a f59268e;

    class a implements p {
        a() {
        }

        @Override // io.bidmachine.media3.exoplayer.drm.p
        public void onDrmKeysLoaded(int i10, @Nullable z.b bVar) {
            OfflineLicenseHelper.this.f59264a.open();
        }

        @Override // io.bidmachine.media3.exoplayer.drm.p
        public void onDrmKeysRemoved(int i10, @Nullable z.b bVar) {
            OfflineLicenseHelper.this.f59264a.open();
        }

        @Override // io.bidmachine.media3.exoplayer.drm.p
        public void onDrmKeysRestored(int i10, @Nullable z.b bVar) {
            OfflineLicenseHelper.this.f59264a.open();
        }

        @Override // io.bidmachine.media3.exoplayer.drm.p
        public /* bridge */ /* synthetic */ void onDrmSessionAcquired(int i10, @Nullable z.b bVar, int i11) {
            super.onDrmSessionAcquired(i10, bVar, i11);
        }

        @Override // io.bidmachine.media3.exoplayer.drm.p
        public void onDrmSessionManagerError(int i10, @Nullable z.b bVar, Exception exc) {
            OfflineLicenseHelper.this.f59264a.open();
        }

        @Override // io.bidmachine.media3.exoplayer.drm.p
        public /* bridge */ /* synthetic */ void onDrmSessionReleased(int i10, @Nullable z.b bVar) {
            super.onDrmSessionReleased(i10, bVar);
        }
    }

    public OfflineLicenseHelper(DefaultDrmSessionManager defaultDrmSessionManager, p.a aVar) {
        this.f59265b = defaultDrmSessionManager;
        this.f59268e = aVar;
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:OfflineLicenseHelper");
        this.f59266c = handlerThread;
        handlerThread.start();
        this.f59267d = new Handler(handlerThread.getLooper());
        this.f59264a = new ConditionVariable();
        aVar.addEventListener(new Handler(handlerThread.getLooper()), new a());
    }

    private DrmSession g(final int i10, final byte[] bArr, final Format format) {
        Assertions.checkNotNull(format.f57313s);
        final SettableFuture settableFutureCreate = SettableFuture.create();
        this.f59264a.close();
        this.f59267d.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.drm.i0
            @Override // java.lang.Runnable
            public final void run() {
                this.f59296a.i(i10, bArr, settableFutureCreate, format);
            }
        });
        try {
            final DrmSession drmSession = (DrmSession) settableFutureCreate.get();
            this.f59264a.block();
            final SettableFuture settableFutureCreate2 = SettableFuture.create();
            this.f59267d.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.drm.j0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f59304a.j(drmSession, settableFutureCreate2);
                }
            });
            try {
                if (settableFutureCreate2.get() == null) {
                    return drmSession;
                }
                throw ((DrmSession.DrmSessionException) settableFutureCreate2.get());
            } catch (InterruptedException | ExecutionException e10) {
                throw new IllegalStateException(e10);
            }
        } catch (InterruptedException | ExecutionException e11) {
            throw new IllegalStateException(e11);
        }
    }

    private byte[] h(int i10, byte[] bArr, Format format) {
        final DrmSession drmSessionG = g(i10, bArr, format);
        final SettableFuture settableFutureCreate = SettableFuture.create();
        this.f59267d.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.drm.h0
            @Override // java.lang.Runnable
            public final void run() {
                this.f59287a.k(settableFutureCreate, drmSessionG);
            }
        });
        try {
            try {
                return (byte[]) Assertions.checkNotNull((byte[]) settableFutureCreate.get());
            } finally {
                n();
            }
        } catch (InterruptedException | ExecutionException e10) {
            throw new IllegalStateException(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(int i10, byte[] bArr, SettableFuture settableFuture, Format format) {
        try {
            this.f59265b.setPlayer((Looper) Assertions.checkNotNull(Looper.myLooper()), b2.f82171d);
            this.f59265b.prepare();
            try {
                this.f59265b.setMode(i10, bArr);
                settableFuture.set((DrmSession) Assertions.checkNotNull(this.f59265b.acquireSession(this.f59268e, format)));
            } catch (Throwable th) {
                this.f59265b.release();
                throw th;
            }
        } catch (Throwable th2) {
            settableFuture.setException(th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(DrmSession drmSession, SettableFuture settableFuture) {
        try {
            DrmSession.DrmSessionException error = drmSession.getError();
            if (drmSession.getState() == 1) {
                drmSession.release(this.f59268e);
                this.f59265b.release();
            }
            settableFuture.set(error);
        } catch (Throwable th) {
            settableFuture.setException(th);
            drmSession.release(this.f59268e);
            this.f59265b.release();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(SettableFuture settableFuture, DrmSession drmSession) {
        try {
            settableFuture.set(drmSession.getOfflineLicenseKeySetId());
        } finally {
            try {
            } finally {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(SettableFuture settableFuture, DrmSession drmSession) {
        try {
            settableFuture.set((Pair) Assertions.checkNotNull(WidevineUtil.getLicenseDurationRemainingSec(drmSession)));
        } finally {
            try {
            } finally {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(SettableFuture settableFuture) {
        try {
            this.f59265b.release();
            settableFuture.set(null);
        } catch (Throwable th) {
            settableFuture.setException(th);
        }
    }

    private void n() {
        final SettableFuture settableFutureCreate = SettableFuture.create();
        this.f59267d.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.drm.k0
            @Override // java.lang.Runnable
            public final void run() {
                this.f59310a.m(settableFutureCreate);
            }
        });
        try {
            settableFutureCreate.get();
        } catch (InterruptedException | ExecutionException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static OfflineLicenseHelper newWidevineInstance(String str, a.InterfaceC0832a interfaceC0832a, p.a aVar) {
        return newWidevineInstance(str, false, interfaceC0832a, aVar);
    }

    public synchronized byte[] downloadLicense(Format format) throws DrmSession.DrmSessionException {
        Assertions.checkArgument(format.f57313s != null);
        return h(2, null, format);
    }

    public synchronized Pair<Long, Long> getLicenseDurationRemainingSec(byte[] bArr) throws DrmSession.DrmSessionException {
        final SettableFuture settableFutureCreate;
        Assertions.checkNotNull(bArr);
        try {
            final DrmSession drmSessionG = g(1, bArr, f59263f);
            settableFutureCreate = SettableFuture.create();
            this.f59267d.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.drm.g0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f59283a.l(settableFutureCreate, drmSessionG);
                }
            });
            try {
                try {
                } finally {
                    n();
                }
            } catch (InterruptedException | ExecutionException e10) {
                throw new IllegalStateException(e10);
            }
        } catch (DrmSession.DrmSessionException e11) {
            if (e11.getCause() instanceof KeysExpiredException) {
                return Pair.create(0L, 0L);
            }
            throw e11;
        }
        return (Pair) settableFutureCreate.get();
    }

    public void release() {
        this.f59266c.quit();
    }

    public synchronized void releaseLicense(byte[] bArr) throws DrmSession.DrmSessionException {
        Assertions.checkNotNull(bArr);
        h(3, bArr, f59263f);
    }

    public synchronized byte[] renewLicense(byte[] bArr) throws DrmSession.DrmSessionException {
        Assertions.checkNotNull(bArr);
        return h(2, bArr, f59263f);
    }

    public static OfflineLicenseHelper newWidevineInstance(String str, boolean z10, a.InterfaceC0832a interfaceC0832a, p.a aVar) {
        return newWidevineInstance(str, z10, interfaceC0832a, null, aVar);
    }

    public static OfflineLicenseHelper newWidevineInstance(String str, boolean z10, a.InterfaceC0832a interfaceC0832a, @Nullable Map<String, String> map, p.a aVar) {
        return new OfflineLicenseHelper(new DefaultDrmSessionManager.b().setKeyRequestParameters(map).build(new e0(str, z10, interfaceC0832a)), aVar);
    }
}
