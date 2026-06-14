package io.odeeo.internal.f;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import androidx.media3.common.MimeTypes;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.odeeo.internal.d.k0;
import io.odeeo.internal.d.p0;
import io.odeeo.internal.d.q0;
import io.odeeo.internal.d.t;
import io.odeeo.internal.f.g;
import io.odeeo.internal.f.h;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.t.h;
import io.odeeo.internal.t.m;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class q extends io.odeeo.internal.t.k implements io.odeeo.internal.s0.r {
    public final Context G0;
    public final g.a H0;
    public final h I0;
    public int J0;
    public boolean K0;

    @Nullable
    public io.odeeo.internal.d.t L0;
    public long M0;
    public boolean N0;
    public boolean O0;
    public boolean P0;
    public boolean Q0;

    @Nullable
    public p0.a R0;

    public final class b implements h.c {
        public b() {
        }

        @Override // io.odeeo.internal.f.h.c
        public void onAudioSinkError(Exception exc) {
            io.odeeo.internal.s0.p.e("MediaCodecAudioRenderer", "Audio sink error", exc);
            q.this.H0.audioSinkError(exc);
        }

        @Override // io.odeeo.internal.f.h.c
        public void onOffloadBufferEmptying() {
            if (q.this.R0 != null) {
                q.this.R0.onWakeup();
            }
        }

        @Override // io.odeeo.internal.f.h.c
        public void onOffloadBufferFull(long j10) {
            if (q.this.R0 != null) {
                q.this.R0.onSleep(j10);
            }
        }

        @Override // io.odeeo.internal.f.h.c
        public void onPositionAdvancing(long j10) {
            q.this.H0.positionAdvancing(j10);
        }

        @Override // io.odeeo.internal.f.h.c
        public void onPositionDiscontinuity() {
            q.this.N();
        }

        @Override // io.odeeo.internal.f.h.c
        public void onSkipSilenceEnabledChanged(boolean z10) {
            q.this.H0.skipSilenceEnabledChanged(z10);
        }

        @Override // io.odeeo.internal.f.h.c
        public void onUnderrun(int i10, long j10, long j11) {
            q.this.H0.underrun(i10, j10, j11);
        }
    }

    public q(Context context, io.odeeo.internal.t.l lVar) {
        this(context, lVar, null, null);
    }

    public static boolean M() {
        if (g0.f74881a == 23) {
            String str = g0.f74884d;
            if ("ZTE B2017G".equals(str) || "AXON 7 mini".equals(str)) {
                return true;
            }
        }
        return false;
    }

    @Override // io.odeeo.internal.t.k
    public void A() {
        super.A();
        this.I0.handleDiscontinuity();
    }

    @Override // io.odeeo.internal.t.k
    public void F() throws io.odeeo.internal.d.n {
        try {
            this.I0.playToEndOfStream();
        } catch (h.e e10) {
            throw a(e10, e10.f71697c, e10.f71696b, 5002);
        }
    }

    @CallSuper
    public void N() {
        this.O0 = true;
    }

    public final void O() {
        long currentPositionUs = this.I0.getCurrentPositionUs(isEnded());
        if (currentPositionUs != Long.MIN_VALUE) {
            if (!this.O0) {
                currentPositionUs = Math.max(this.M0, currentPositionUs);
            }
            this.M0 = currentPositionUs;
            this.O0 = false;
        }
    }

    public void experimentalSetEnableKeepAudioTrackOnSeek(boolean z10) {
        this.Q0 = z10;
    }

    @Override // io.odeeo.internal.t.k, io.odeeo.internal.d.e
    public void f() {
        this.P0 = true;
        try {
            this.I0.flush();
            try {
                super.f();
            } finally {
            }
        } catch (Throwable th) {
            try {
                super.f();
                throw th;
            } finally {
            }
        }
    }

    @Override // io.odeeo.internal.t.k
    public void g(String str) {
        this.H0.decoderReleased(str);
    }

    @Override // io.odeeo.internal.d.e, io.odeeo.internal.d.p0
    @Nullable
    public io.odeeo.internal.s0.r getMediaClock() {
        return this;
    }

    @Override // io.odeeo.internal.d.e, io.odeeo.internal.d.p0, io.odeeo.internal.d.q0
    public String getName() {
        return "MediaCodecAudioRenderer";
    }

    @Override // io.odeeo.internal.s0.r
    public k0 getPlaybackParameters() {
        return this.I0.getPlaybackParameters();
    }

    @Override // io.odeeo.internal.s0.r
    public long getPositionUs() {
        if (getState() == 2) {
            O();
        }
        return this.M0;
    }

    @Override // io.odeeo.internal.t.k, io.odeeo.internal.d.e
    public void h() {
        super.h();
        this.I0.play();
    }

    @Override // io.odeeo.internal.d.e, io.odeeo.internal.d.p0, io.odeeo.internal.d.m0.b
    public void handleMessage(int i10, @Nullable Object obj) throws io.odeeo.internal.d.n {
        if (i10 == 2) {
            this.I0.setVolume(((Float) obj).floatValue());
        }
        if (i10 == 3) {
            this.I0.setAudioAttributes((d) obj);
            return;
        }
        if (i10 == 6) {
            this.I0.setAuxEffectInfo((k) obj);
            return;
        }
        switch (i10) {
            case 9:
                this.I0.setSkipSilenceEnabled(((Boolean) obj).booleanValue());
                break;
            case 10:
                this.I0.setAudioSessionId(((Integer) obj).intValue());
                break;
            case 11:
                this.R0 = (p0.a) obj;
                break;
            default:
                super.handleMessage(i10, obj);
                break;
        }
    }

    @Override // io.odeeo.internal.t.k, io.odeeo.internal.d.e
    public void i() {
        O();
        this.I0.pause();
        super.i();
    }

    @Override // io.odeeo.internal.t.k, io.odeeo.internal.d.e, io.odeeo.internal.d.p0
    public boolean isEnded() {
        return super.isEnded() && this.I0.isEnded();
    }

    @Override // io.odeeo.internal.t.k, io.odeeo.internal.d.e, io.odeeo.internal.d.p0
    public boolean isReady() {
        return this.I0.hasPendingData() || super.isReady();
    }

    @Override // io.odeeo.internal.s0.r
    public void setPlaybackParameters(k0 k0Var) {
        this.I0.setPlaybackParameters(k0Var);
    }

    public q(Context context, io.odeeo.internal.t.l lVar, @Nullable Handler handler, @Nullable g gVar) {
        this(context, lVar, handler, gVar, (e) null, new f[0]);
    }

    @Override // io.odeeo.internal.t.k
    public int a(io.odeeo.internal.t.l lVar, io.odeeo.internal.d.t tVar) throws m.c {
        if (!io.odeeo.internal.s0.t.isAudio(tVar.f71248l)) {
            return q0.create(0);
        }
        int i10 = g0.f74881a >= 21 ? 32 : 0;
        boolean z10 = tVar.E != 0;
        boolean zC = io.odeeo.internal.t.k.c(tVar);
        int i11 = 8;
        if (zC && this.I0.supportsFormat(tVar) && (!z10 || io.odeeo.internal.t.m.getDecryptOnlyDecoderInfo() != null)) {
            return q0.create(4, 8, i10);
        }
        if ("audio/raw".equals(tVar.f71248l) && !this.I0.supportsFormat(tVar)) {
            return q0.create(1);
        }
        if (!this.I0.supportsFormat(g0.getPcmFormat(2, tVar.f71261y, tVar.f71262z))) {
            return q0.create(1);
        }
        List<io.odeeo.internal.t.j> listA = a(lVar, tVar, false);
        if (listA.isEmpty()) {
            return q0.create(1);
        }
        if (!zC) {
            return q0.create(2);
        }
        io.odeeo.internal.t.j jVar = listA.get(0);
        boolean zIsFormatSupported = jVar.isFormatSupported(tVar);
        if (zIsFormatSupported && jVar.isSeamlessAdaptationSupported(tVar)) {
            i11 = 16;
        }
        return q0.create(zIsFormatSupported ? 4 : 3, i11, i10);
    }

    @Override // io.odeeo.internal.t.k
    public boolean b(io.odeeo.internal.d.t tVar) {
        return this.I0.supportsFormat(tVar);
    }

    @Override // io.odeeo.internal.t.k, io.odeeo.internal.d.e
    public void g() {
        try {
            super.g();
        } finally {
            if (this.P0) {
                this.P0 = false;
                this.I0.reset();
            }
        }
    }

    public q(Context context, io.odeeo.internal.t.l lVar, @Nullable Handler handler, @Nullable g gVar, @Nullable e eVar, f... fVarArr) {
        this(context, lVar, handler, gVar, new n(eVar, fVarArr));
    }

    public static boolean h(String str) {
        if (g0.f74881a < 24 && "OMX.SEC.aac.dec".equals(str) && "samsung".equals(g0.f74883c)) {
            String str2 = g0.f74882b;
            if (str2.startsWith("zeroflte") || str2.startsWith("herolte") || str2.startsWith("heroqlte")) {
                return true;
            }
        }
        return false;
    }

    @Override // io.odeeo.internal.t.k
    public void b(io.odeeo.internal.g.g gVar) {
        if (!this.N0 || gVar.isDecodeOnly()) {
            return;
        }
        if (Math.abs(gVar.f72048e - this.M0) > 500000) {
            this.M0 = gVar.f72048e;
        }
        this.N0 = false;
    }

    public q(Context context, io.odeeo.internal.t.l lVar, @Nullable Handler handler, @Nullable g gVar, h hVar) {
        this(context, h.b.f75063a, lVar, false, handler, gVar, hVar);
    }

    public q(Context context, io.odeeo.internal.t.l lVar, boolean z10, @Nullable Handler handler, @Nullable g gVar, h hVar) {
        this(context, h.b.f75063a, lVar, z10, handler, gVar, hVar);
    }

    public q(Context context, h.b bVar, io.odeeo.internal.t.l lVar, boolean z10, @Nullable Handler handler, @Nullable g gVar, h hVar) {
        super(1, bVar, lVar, z10, 44100.0f);
        this.G0 = context.getApplicationContext();
        this.I0 = hVar;
        this.H0 = new g.a(handler, gVar);
        hVar.setListener(new b());
    }

    @Override // io.odeeo.internal.t.k
    public List<io.odeeo.internal.t.j> a(io.odeeo.internal.t.l lVar, io.odeeo.internal.d.t tVar, boolean z10) throws m.c {
        io.odeeo.internal.t.j decryptOnlyDecoderInfo;
        String str = tVar.f71248l;
        if (str == null) {
            return Collections.emptyList();
        }
        if (this.I0.supportsFormat(tVar) && (decryptOnlyDecoderInfo = io.odeeo.internal.t.m.getDecryptOnlyDecoderInfo()) != null) {
            return Collections.singletonList(decryptOnlyDecoderInfo);
        }
        List<io.odeeo.internal.t.j> decoderInfosSortedByFormatSupport = io.odeeo.internal.t.m.getDecoderInfosSortedByFormatSupport(lVar.getDecoderInfos(str, z10, false), tVar);
        if ("audio/eac3-joc".equals(str)) {
            ArrayList arrayList = new ArrayList(decoderInfosSortedByFormatSupport);
            arrayList.addAll(lVar.getDecoderInfos("audio/eac3", z10, false));
            decoderInfosSortedByFormatSupport = arrayList;
        }
        return Collections.unmodifiableList(decoderInfosSortedByFormatSupport);
    }

    @Override // io.odeeo.internal.t.k
    public h.a a(io.odeeo.internal.t.j jVar, io.odeeo.internal.d.t tVar, @Nullable MediaCrypto mediaCrypto, float f10) {
        this.J0 = a(jVar, tVar, d());
        this.K0 = h(jVar.f75066a);
        MediaFormat mediaFormatA = a(tVar, jVar.f75068c, this.J0, f10);
        this.L0 = (!"audio/raw".equals(jVar.f75067b) || "audio/raw".equals(tVar.f71248l)) ? null : tVar;
        return h.a.createForAudioDecoding(jVar, mediaFormatA, tVar, mediaCrypto);
    }

    @Override // io.odeeo.internal.t.k
    public io.odeeo.internal.g.i a(io.odeeo.internal.t.j jVar, io.odeeo.internal.d.t tVar, io.odeeo.internal.d.t tVar2) {
        io.odeeo.internal.g.i iVarCanReuseCodec = jVar.canReuseCodec(tVar, tVar2);
        int i10 = iVarCanReuseCodec.f72060e;
        if (a(jVar, tVar2) > this.J0) {
            i10 |= 64;
        }
        int i11 = i10;
        return new io.odeeo.internal.g.i(jVar.f75066a, tVar, tVar2, i11 != 0 ? 0 : iVarCanReuseCodec.f72059d, i11);
    }

    @Override // io.odeeo.internal.t.k
    public float a(float f10, io.odeeo.internal.d.t tVar, io.odeeo.internal.d.t[] tVarArr) {
        int iMax = -1;
        for (io.odeeo.internal.d.t tVar2 : tVarArr) {
            int i10 = tVar2.f71262z;
            if (i10 != -1) {
                iMax = Math.max(iMax, i10);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return f10 * iMax;
    }

    @Override // io.odeeo.internal.t.k
    public void a(String str, long j10, long j11) {
        this.H0.decoderInitialized(str, j10, j11);
    }

    @Override // io.odeeo.internal.t.k
    public void a(Exception exc) {
        io.odeeo.internal.s0.p.e("MediaCodecAudioRenderer", "Audio codec error", exc);
        this.H0.audioCodecError(exc);
    }

    @Override // io.odeeo.internal.t.k
    @Nullable
    public io.odeeo.internal.g.i a(io.odeeo.internal.d.u uVar) throws io.odeeo.internal.d.n {
        io.odeeo.internal.g.i iVarA = super.a(uVar);
        this.H0.inputFormatChanged(uVar.f71297b, iVarA);
        return iVarA;
    }

    @Override // io.odeeo.internal.t.k
    public void a(io.odeeo.internal.d.t tVar, @Nullable MediaFormat mediaFormat) throws io.odeeo.internal.d.n {
        int pcmEncoding;
        int i10;
        io.odeeo.internal.d.t tVar2 = this.L0;
        int[] iArr = null;
        if (tVar2 != null) {
            tVar = tVar2;
        } else if (s() != null) {
            if ("audio/raw".equals(tVar.f71248l)) {
                pcmEncoding = tVar.A;
            } else if (g0.f74881a >= 24 && mediaFormat.containsKey("pcm-encoding")) {
                pcmEncoding = mediaFormat.getInteger("pcm-encoding");
            } else if (mediaFormat.containsKey("v-bits-per-sample")) {
                pcmEncoding = g0.getPcmEncoding(mediaFormat.getInteger("v-bits-per-sample"));
            } else {
                pcmEncoding = "audio/raw".equals(tVar.f71248l) ? tVar.A : 2;
            }
            io.odeeo.internal.d.t tVarBuild = new t.b().setSampleMimeType("audio/raw").setPcmEncoding(pcmEncoding).setEncoderDelay(tVar.B).setEncoderPadding(tVar.C).setChannelCount(mediaFormat.getInteger("channel-count")).setSampleRate(mediaFormat.getInteger("sample-rate")).build();
            if (this.K0 && tVarBuild.f71261y == 6 && (i10 = tVar.f71261y) < 6) {
                iArr = new int[i10];
                for (int i11 = 0; i11 < tVar.f71261y; i11++) {
                    iArr[i11] = i11;
                }
            }
            tVar = tVarBuild;
        }
        try {
            this.I0.configure(tVar, 0, iArr);
        } catch (h.a e10) {
            throw a(e10, e10.f71689a, 5001);
        }
    }

    @Override // io.odeeo.internal.t.k, io.odeeo.internal.d.e
    public void a(boolean z10, boolean z11) throws io.odeeo.internal.d.n {
        super.a(z10, z11);
        this.H0.enabled(this.B0);
        if (a().f71235a) {
            this.I0.enableTunnelingV21();
        } else {
            this.I0.disableTunneling();
        }
    }

    @Override // io.odeeo.internal.t.k, io.odeeo.internal.d.e
    public void a(long j10, boolean z10) throws io.odeeo.internal.d.n {
        super.a(j10, z10);
        if (this.Q0) {
            this.I0.experimentalFlushWithoutAudioTrackRelease();
        } else {
            this.I0.flush();
        }
        this.M0 = j10;
        this.N0 = true;
        this.O0 = true;
    }

    @Override // io.odeeo.internal.t.k
    public boolean a(long j10, long j11, @Nullable io.odeeo.internal.t.h hVar, @Nullable ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, io.odeeo.internal.d.t tVar) throws io.odeeo.internal.d.n {
        io.odeeo.internal.s0.a.checkNotNull(byteBuffer);
        if (this.L0 != null && (i11 & 2) != 0) {
            ((io.odeeo.internal.t.h) io.odeeo.internal.s0.a.checkNotNull(hVar)).releaseOutputBuffer(i10, false);
            return true;
        }
        if (z10) {
            if (hVar != null) {
                hVar.releaseOutputBuffer(i10, false);
            }
            this.B0.f72039f += i12;
            this.I0.handleDiscontinuity();
            return true;
        }
        try {
            if (!this.I0.handleBuffer(byteBuffer, j12, i12)) {
                return false;
            }
            if (hVar != null) {
                hVar.releaseOutputBuffer(i10, false);
            }
            this.B0.f72038e += i12;
            return true;
        } catch (h.b e10) {
            throw a(e10, e10.f71692c, e10.f71691b, 5001);
        } catch (h.e e11) {
            throw a(e11, tVar, e11.f71696b, 5002);
        }
    }

    public int a(io.odeeo.internal.t.j jVar, io.odeeo.internal.d.t tVar, io.odeeo.internal.d.t[] tVarArr) {
        int iA = a(jVar, tVar);
        if (tVarArr.length == 1) {
            return iA;
        }
        for (io.odeeo.internal.d.t tVar2 : tVarArr) {
            if (jVar.canReuseCodec(tVar, tVar2).f72059d != 0) {
                iA = Math.max(iA, a(jVar, tVar2));
            }
        }
        return iA;
    }

    public final int a(io.odeeo.internal.t.j jVar, io.odeeo.internal.d.t tVar) {
        int i10;
        if (!"OMX.google.raw.decoder".equals(jVar.f75066a) || (i10 = g0.f74881a) >= 24 || (i10 == 23 && g0.isTv(this.G0))) {
            return tVar.f71249m;
        }
        return -1;
    }

    @SuppressLint({"InlinedApi"})
    public MediaFormat a(io.odeeo.internal.d.t tVar, String str, int i10, float f10) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("channel-count", tVar.f71261y);
        mediaFormat.setInteger("sample-rate", tVar.f71262z);
        io.odeeo.internal.s0.s.setCsdBuffers(mediaFormat, tVar.f71250n);
        io.odeeo.internal.s0.s.maybeSetInteger(mediaFormat, "max-input-size", i10);
        int i11 = g0.f74881a;
        if (i11 >= 23) {
            mediaFormat.setInteger(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, 0);
            if (f10 != -1.0f && !M()) {
                mediaFormat.setFloat("operating-rate", f10);
            }
        }
        if (i11 <= 28 && MimeTypes.AUDIO_AC4.equals(tVar.f71248l)) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        if (i11 >= 24 && this.I0.getFormatSupport(g0.getPcmFormat(4, tVar.f71261y, tVar.f71262z)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        return mediaFormat;
    }
}
