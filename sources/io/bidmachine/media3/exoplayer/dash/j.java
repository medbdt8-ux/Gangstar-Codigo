package io.bidmachine.media3.exoplayer.dash;

import android.os.Handler;
import android.os.Message;
import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.r;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.exoplayer.i3;
import io.bidmachine.media3.exoplayer.source.SampleQueue;
import io.bidmachine.media3.extractor.k;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes9.dex */
public final class j implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c8.b f59117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f59118b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private s7.c f59122g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f59123h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f59124i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f59125j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f59126k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final TreeMap f59121f = new TreeMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Handler f59120e = Util.createHandlerForCurrentLooper(this);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n8.b f59119c = new n8.b();

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f59127a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f59128b;

        public a(long j10, long j11) {
            this.f59127a = j10;
            this.f59128b = j11;
        }
    }

    public interface b {
        void onDashManifestPublishTimeExpired(long j10);

        void onDashManifestRefreshRequested();
    }

    public final class c implements k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SampleQueue f59129a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final i3 f59130b = new i3();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final l8.b f59131c = new l8.b();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f59132d = -9223372036854775807L;

        c(c8.b bVar) {
            this.f59129a = SampleQueue.createWithoutDrm(bVar);
        }

        private l8.b a() {
            this.f59131c.clear();
            if (this.f59129a.read(this.f59130b, this.f59131c, 0, false) != -4) {
                return null;
            }
            this.f59131c.flip();
            return this.f59131c;
        }

        private void b(long j10, long j11) {
            j.this.f59120e.sendMessage(j.this.f59120e.obtainMessage(1, new a(j10, j11)));
        }

        private void c() {
            while (this.f59129a.isReady(false)) {
                l8.b bVarA = a();
                if (bVarA != null) {
                    long j10 = bVarA.f58456g;
                    r rVarDecode = j.this.f59119c.decode(bVarA);
                    if (rVarDecode != null) {
                        n8.a aVar = (n8.a) rVarDecode.get(0);
                        if (j.h(aVar.f80020a, aVar.f80021b)) {
                            d(j10, aVar);
                        }
                    }
                }
            }
            this.f59129a.discardToRead();
        }

        private void d(long j10, n8.a aVar) {
            long jF = j.f(aVar);
            if (jF == -9223372036854775807L) {
                return;
            }
            b(j10, jF);
        }

        @Override // io.bidmachine.media3.extractor.k
        public /* bridge */ /* synthetic */ void durationUs(long j10) {
            super.durationUs(j10);
        }

        @Override // io.bidmachine.media3.extractor.k
        public void format(Format format) {
            this.f59129a.format(format);
        }

        public boolean maybeRefreshManifestBeforeLoadingNextChunk(long j10) {
            return j.this.j(j10);
        }

        public void onChunkLoadCompleted(a8.e eVar) {
            long j10 = this.f59132d;
            if (j10 == -9223372036854775807L || eVar.f3362h > j10) {
                this.f59132d = eVar.f3362h;
            }
            j.this.l(eVar);
        }

        public boolean onChunkLoadError(a8.e eVar) {
            long j10 = this.f59132d;
            return j.this.m(j10 != -9223372036854775807L && j10 < eVar.f3361g);
        }

        public void release() {
            this.f59129a.release();
        }

        @Override // io.bidmachine.media3.extractor.k
        public /* bridge */ /* synthetic */ int sampleData(io.bidmachine.media3.common.f fVar, int i10, boolean z10) throws IOException {
            return super.sampleData(fVar, i10, z10);
        }

        @Override // io.bidmachine.media3.extractor.k
        public void sampleMetadata(long j10, int i10, int i11, int i12, @Nullable k.a aVar) {
            this.f59129a.sampleMetadata(j10, i10, i11, i12, aVar);
            c();
        }

        @Override // io.bidmachine.media3.extractor.k
        public /* bridge */ /* synthetic */ void sampleData(v vVar, int i10) {
            super.sampleData(vVar, i10);
        }

        @Override // io.bidmachine.media3.extractor.k
        public int sampleData(io.bidmachine.media3.common.f fVar, int i10, boolean z10, int i11) throws IOException {
            return this.f59129a.sampleData(fVar, i10, z10);
        }

        @Override // io.bidmachine.media3.extractor.k
        public void sampleData(v vVar, int i10, int i11) {
            this.f59129a.sampleData(vVar, i10);
        }
    }

    public j(s7.c cVar, b bVar, c8.b bVar2) {
        this.f59122g = cVar;
        this.f59118b = bVar;
        this.f59117a = bVar2;
    }

    private Map.Entry e(long j10) {
        return this.f59121f.ceilingEntry(Long.valueOf(j10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long f(n8.a aVar) {
        try {
            return Util.parseXsDateTime(Util.fromUtf8Bytes(aVar.f80024e));
        } catch (ParserException unused) {
            return -9223372036854775807L;
        }
    }

    private void g(long j10, long j11) {
        Long l10 = (Long) this.f59121f.get(Long.valueOf(j11));
        if (l10 == null) {
            this.f59121f.put(Long.valueOf(j11), Long.valueOf(j10));
        } else if (l10.longValue() > j10) {
            this.f59121f.put(Long.valueOf(j11), Long.valueOf(j10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean h(String str, String str2) {
        return "urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || ExifInterface.GPS_MEASUREMENT_3D.equals(str2));
    }

    private void i() {
        if (this.f59124i) {
            this.f59125j = true;
            this.f59124i = false;
            this.f59118b.onDashManifestRefreshRequested();
        }
    }

    private void k() {
        this.f59118b.onDashManifestPublishTimeExpired(this.f59123h);
    }

    private void n() {
        Iterator it = this.f59121f.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getKey()).longValue() < this.f59122g.f82460h) {
                it.remove();
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (this.f59126k) {
            return true;
        }
        if (message.what != 1) {
            return false;
        }
        a aVar = (a) message.obj;
        g(aVar.f59127a, aVar.f59128b);
        return true;
    }

    boolean j(long j10) {
        s7.c cVar = this.f59122g;
        boolean z10 = false;
        if (!cVar.f82456d) {
            return false;
        }
        if (this.f59125j) {
            return true;
        }
        Map.Entry entryE = e(cVar.f82460h);
        if (entryE != null && ((Long) entryE.getValue()).longValue() < j10) {
            this.f59123h = ((Long) entryE.getKey()).longValue();
            k();
            z10 = true;
        }
        if (z10) {
            i();
        }
        return z10;
    }

    void l(a8.e eVar) {
        this.f59124i = true;
    }

    boolean m(boolean z10) {
        if (!this.f59122g.f82456d) {
            return false;
        }
        if (this.f59125j) {
            return true;
        }
        if (!z10) {
            return false;
        }
        i();
        return true;
    }

    public c newPlayerTrackEmsgHandler() {
        return new c(this.f59117a);
    }

    public void release() {
        this.f59126k = true;
        this.f59120e.removeCallbacksAndMessages(null);
    }

    public void updateManifest(s7.c cVar) {
        this.f59125j = false;
        this.f59123h = -9223372036854775807L;
        this.f59122g = cVar;
        n();
    }
}
