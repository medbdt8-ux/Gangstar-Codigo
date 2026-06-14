package io.bidmachine.media3.exoplayer.audio;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.work.WorkRequest;
import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableList;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.bidmachine.media3.common.AudioAttributes;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MimeTypes;
import io.bidmachine.media3.common.PlaybackParameters;
import io.bidmachine.media3.common.audio.AudioProcessor;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.MediaFormatUtil;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.decoder.DecoderInputBuffer;
import io.bidmachine.media3.exoplayer.ExoPlaybackException;
import io.bidmachine.media3.exoplayer.RendererCapabilities;
import io.bidmachine.media3.exoplayer.audio.AudioSink;
import io.bidmachine.media3.exoplayer.audio.DefaultAudioSink;
import io.bidmachine.media3.exoplayer.audio.o;
import io.bidmachine.media3.exoplayer.i3;
import io.bidmachine.media3.exoplayer.j4;
import io.bidmachine.media3.exoplayer.m3;
import io.bidmachine.media3.exoplayer.mediacodec.MediaCodecAdapter;
import io.bidmachine.media3.exoplayer.mediacodec.MediaCodecInfo;
import io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer;
import io.bidmachine.media3.exoplayer.mediacodec.MediaCodecUtil;
import io.bidmachine.media3.extractor.VorbisUtil;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public class MediaCodecAudioRenderer extends MediaCodecRenderer implements m3 {
    private final Context G0;
    private final o.a H0;
    private final AudioSink I0;
    private final io.bidmachine.media3.exoplayer.mediacodec.j J0;
    private int K0;
    private boolean L0;
    private boolean M0;
    private Format N0;
    private Format O0;
    private long P0;
    private boolean Q0;
    private boolean R0;
    private boolean S0;
    private int T0;
    private boolean U0;
    private long V0;
    private boolean W0;

    @RequiresApi(23)
    private static final class Api23 {
        public static void setAudioSinkPreferredDevice(AudioSink audioSink, @Nullable Object obj) {
            audioSink.setPreferredDevice((AudioDeviceInfo) obj);
        }
    }

    private final class b implements AudioSink.b {
        private b() {
        }

        @Override // io.bidmachine.media3.exoplayer.audio.AudioSink.b
        public void onAudioCapabilitiesChanged() {
            MediaCodecAudioRenderer.this.r();
        }

        @Override // io.bidmachine.media3.exoplayer.audio.AudioSink.b
        public void onAudioSinkError(Exception exc) {
            Log.e("MediaCodecAudioRenderer", "Audio sink error", exc);
            MediaCodecAudioRenderer.this.H0.audioSinkError(exc);
        }

        @Override // io.bidmachine.media3.exoplayer.audio.AudioSink.b
        public void onAudioTrackInitialized(AudioSink.a aVar) {
            MediaCodecAudioRenderer.this.H0.audioTrackInitialized(aVar);
        }

        @Override // io.bidmachine.media3.exoplayer.audio.AudioSink.b
        public void onAudioTrackReleased(AudioSink.a aVar) {
            MediaCodecAudioRenderer.this.H0.audioTrackReleased(aVar);
        }

        @Override // io.bidmachine.media3.exoplayer.audio.AudioSink.b
        public void onOffloadBufferEmptying() {
            j4.a aVarI0 = MediaCodecAudioRenderer.this.i0();
            if (aVarI0 != null) {
                aVarI0.onWakeup();
            }
        }

        @Override // io.bidmachine.media3.exoplayer.audio.AudioSink.b
        public void onOffloadBufferFull() {
            j4.a aVarI0 = MediaCodecAudioRenderer.this.i0();
            if (aVarI0 != null) {
                aVarI0.onSleep();
            }
        }

        @Override // io.bidmachine.media3.exoplayer.audio.AudioSink.b
        public void onPositionAdvancing(long j10) {
            MediaCodecAudioRenderer.this.H0.positionAdvancing(j10);
        }

        @Override // io.bidmachine.media3.exoplayer.audio.AudioSink.b
        public void onPositionDiscontinuity() {
            MediaCodecAudioRenderer.this.t1();
        }

        @Override // io.bidmachine.media3.exoplayer.audio.AudioSink.b
        public void onSilenceSkipped() {
            MediaCodecAudioRenderer.this.S0 = true;
        }

        @Override // io.bidmachine.media3.exoplayer.audio.AudioSink.b
        public void onSkipSilenceEnabledChanged(boolean z10) {
            MediaCodecAudioRenderer.this.H0.skipSilenceEnabledChanged(z10);
        }

        @Override // io.bidmachine.media3.exoplayer.audio.AudioSink.b
        public void onUnderrun(int i10, long j10, long j11) {
            MediaCodecAudioRenderer.this.H0.underrun(i10, j10, j11);
        }
    }

    public MediaCodecAudioRenderer(Context context, io.bidmachine.media3.exoplayer.mediacodec.o oVar) {
        this(context, oVar, null, null);
    }

    private int getCodecMaxInputSize(MediaCodecInfo mediaCodecInfo, Format format) {
        int i10;
        if (!"OMX.google.raw.decoder".equals(mediaCodecInfo.f59995a) || (i10 = Util.f58026a) >= 24 || (i10 == 23 && Util.isTv(this.G0))) {
            return format.f57310p;
        }
        return -1;
    }

    private static boolean m1(String str) {
        if (Util.f58026a < 24 && "OMX.SEC.aac.dec".equals(str) && "samsung".equals(Build.MANUFACTURER)) {
            String str2 = Build.DEVICE;
            if (str2.startsWith("zeroflte") || str2.startsWith("herolte") || str2.startsWith("heroqlte")) {
                return true;
            }
        }
        return false;
    }

    private static boolean n1(String str) {
        return str.equals("OMX.google.opus.decoder") || str.equals("c2.android.opus.decoder") || str.equals("OMX.google.vorbis.decoder") || str.equals("c2.android.vorbis.decoder");
    }

    private static boolean o1() {
        if (Util.f58026a == 23) {
            String str = Build.MODEL;
            if ("ZTE B2017G".equals(str) || "AXON 7 mini".equals(str)) {
                return true;
            }
        }
        return false;
    }

    private int p1(Format format) {
        io.bidmachine.media3.exoplayer.audio.b formatOffloadSupport = this.I0.getFormatOffloadSupport(format);
        if (!formatOffloadSupport.f58839a) {
            return 0;
        }
        int i10 = formatOffloadSupport.f58840b ? 1536 : 512;
        return formatOffloadSupport.f58841c ? i10 | 2048 : i10;
    }

    private static List r1(io.bidmachine.media3.exoplayer.mediacodec.o oVar, Format format, boolean z10, AudioSink audioSink) {
        MediaCodecInfo decryptOnlyDecoderInfo;
        return format.f57309o == null ? ImmutableList.of() : (!audioSink.supportsFormat(format) || (decryptOnlyDecoderInfo = MediaCodecUtil.getDecryptOnlyDecoderInfo()) == null) ? MediaCodecUtil.getDecoderInfosSoftMatch(oVar, format, z10, false) : ImmutableList.of(decryptOnlyDecoderInfo);
    }

    private void u1(int i10) {
        io.bidmachine.media3.exoplayer.mediacodec.j jVar;
        this.I0.setAudioSessionId(i10);
        if (Util.f58026a < 35 || (jVar = this.J0) == null) {
            return;
        }
        jVar.setAudioSessionId(i10);
    }

    private void v1() {
        MediaCodecAdapter mediaCodecAdapterV = V();
        if (mediaCodecAdapterV != null && Util.f58026a >= 35) {
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.T0));
            mediaCodecAdapterV.setParameters(bundle);
        }
    }

    private void w1() {
        long currentPositionUs = this.I0.getCurrentPositionUs(isEnded());
        if (currentPositionUs != Long.MIN_VALUE) {
            if (!this.Q0) {
                currentPositionUs = Math.max(this.P0, currentPositionUs);
            }
            this.P0 = currentPositionUs;
            this.Q0 = false;
        }
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void A0(Format format, MediaFormat mediaFormat) throws ExoPlaybackException {
        int i10;
        Format format2 = this.O0;
        int[] vorbisToAndroidChannelLayoutMapping = null;
        if (format2 != null) {
            format = format2;
        } else if (V() != null) {
            Assertions.checkNotNull(mediaFormat);
            Format formatBuild = new Format.b().setSampleMimeType("audio/raw").setPcmEncoding("audio/raw".equals(format.f57309o) ? format.G : (Util.f58026a < 24 || !mediaFormat.containsKey("pcm-encoding")) ? mediaFormat.containsKey("v-bits-per-sample") ? Util.getPcmEncoding(mediaFormat.getInteger("v-bits-per-sample")) : 2 : mediaFormat.getInteger("pcm-encoding")).setEncoderDelay(format.H).setEncoderPadding(format.I).setMetadata(format.f57306l).setCustomData(format.f57307m).setId(format.f57295a).setLabel(format.f57296b).setLabels(format.f57297c).setLanguage(format.f57298d).setSelectionFlags(format.f57299e).setRoleFlags(format.f57300f).setChannelCount(mediaFormat.getInteger("channel-count")).setSampleRate(mediaFormat.getInteger("sample-rate")).build();
            if (this.L0 && formatBuild.E == 6 && (i10 = format.E) < 6) {
                vorbisToAndroidChannelLayoutMapping = new int[i10];
                for (int i11 = 0; i11 < format.E; i11++) {
                    vorbisToAndroidChannelLayoutMapping[i11] = i11;
                }
            } else if (this.M0) {
                vorbisToAndroidChannelLayoutMapping = VorbisUtil.getVorbisToAndroidChannelLayoutMapping(formatBuild.E);
            }
            format = formatBuild;
        }
        try {
            if (Util.f58026a >= 29) {
                if (!p0() || d().f59963a == 0) {
                    this.I0.setOffloadMode(0);
                } else {
                    this.I0.setOffloadMode(d().f59963a);
                }
            }
            this.I0.configure(format, 0, vorbisToAndroidChannelLayoutMapping);
        } catch (AudioSink.ConfigurationException e10) {
            throw a(e10, e10.format, 5001);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void B0(long j10) {
        this.I0.setOutputStreamOffsetUs(j10);
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected io.bidmachine.media3.exoplayer.j D(MediaCodecInfo mediaCodecInfo, Format format, Format format2) {
        io.bidmachine.media3.exoplayer.j jVarCanReuseCodec = mediaCodecInfo.canReuseCodec(format, format2);
        int i10 = jVarCanReuseCodec.f59887e;
        if (q0(format2)) {
            i10 |= 32768;
        }
        if (getCodecMaxInputSize(mediaCodecInfo, format2) > this.K0) {
            i10 |= 64;
        }
        int i11 = i10;
        return new io.bidmachine.media3.exoplayer.j(mediaCodecInfo.f59995a, format, format2, i11 != 0 ? 0 : jVarCanReuseCodec.f59886d, i11);
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void D0() {
        super.D0();
        this.I0.handleDiscontinuity();
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected boolean H0(long j10, long j11, MediaCodecAdapter mediaCodecAdapter, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, Format format) throws ExoPlaybackException {
        Assertions.checkNotNull(byteBuffer);
        this.V0 = -9223372036854775807L;
        if (this.O0 != null && (i11 & 2) != 0) {
            ((MediaCodecAdapter) Assertions.checkNotNull(mediaCodecAdapter)).releaseOutputBuffer(i10, false);
            return true;
        }
        if (z10) {
            if (mediaCodecAdapter != null) {
                mediaCodecAdapter.releaseOutputBuffer(i10, false);
            }
            this.A0.f59860f += i12;
            this.I0.handleDiscontinuity();
            return true;
        }
        try {
            if (!this.I0.handleBuffer(byteBuffer, j12, i12)) {
                this.V0 = j12;
                return false;
            }
            if (mediaCodecAdapter != null) {
                mediaCodecAdapter.releaseOutputBuffer(i10, false);
            }
            this.A0.f59859e += i12;
            return true;
        } catch (AudioSink.InitializationException e10) {
            throw b(e10, this.N0, e10.isRecoverable, (!p0() || d().f59963a == 0) ? 5001 : IronSourceConstants.errorCode_showInProgress);
        } catch (AudioSink.WriteException e11) {
            throw b(e11, format, e11.isRecoverable, (!p0() || d().f59963a == 0) ? 5002 : IronSourceConstants.errorCode_loadInProgress);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void M0() throws ExoPlaybackException {
        try {
            this.I0.playToEndOfStream();
            if (d0() != -9223372036854775807L) {
                this.V0 = d0();
            }
            this.W0 = true;
        } catch (AudioSink.WriteException e10) {
            throw b(e10, e10.format, e10.isRecoverable, p0() ? IronSourceConstants.errorCode_loadInProgress : 5002);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected float Z(float f10, Format format, Format[] formatArr) {
        int iMax = -1;
        for (Format format2 : formatArr) {
            int i10 = format2.F;
            if (i10 != -1) {
                iMax = Math.max(iMax, i10);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return f10 * iMax;
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected List b0(io.bidmachine.media3.exoplayer.mediacodec.o oVar, Format format, boolean z10) {
        return MediaCodecUtil.getDecoderInfosSortedByFormatSupport(r1(oVar, format, z10, this.I0), format);
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected boolean b1(Format format) {
        if (d().f59963a != 0) {
            int iP1 = p1(format);
            if ((iP1 & 512) != 0) {
                if (d().f59963a == 2 || (iP1 & 1024) != 0) {
                    return true;
                }
                if (format.H == 0 && format.I == 0) {
                    return true;
                }
            }
        }
        return this.I0.supportsFormat(format);
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected long c0(long j10, long j11, boolean z10) {
        if (this.V0 == -9223372036854775807L) {
            return super.c0(j10, j11, z10);
        }
        long audioTrackBufferSizeUs = this.I0.getAudioTrackBufferSizeUs();
        if (!this.W0 && audioTrackBufferSizeUs == -9223372036854775807L) {
            return super.c0(j10, j11, z10);
        }
        long jMin = this.V0 - j10;
        if (audioTrackBufferSizeUs != -9223372036854775807L) {
            jMin = Math.min(audioTrackBufferSizeUs, jMin);
        }
        long jMsToUs = (long) ((jMin / (getPlaybackParameters() != null ? getPlaybackParameters().f57594a : 1.0f)) / 2.0f);
        if (this.U0) {
            jMsToUs -= Util.msToUs(c().elapsedRealtime()) - j11;
        }
        return Math.max(WorkRequest.MIN_BACKOFF_MILLIS, jMsToUs);
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected int c1(io.bidmachine.media3.exoplayer.mediacodec.o oVar, Format format) throws MediaCodecUtil.DecoderQueryException {
        int i10;
        boolean z10;
        if (!MimeTypes.isAudio(format.f57309o)) {
            return RendererCapabilities.create(0);
        }
        boolean z11 = true;
        boolean z12 = format.N != 0;
        boolean zD1 = MediaCodecRenderer.d1(format);
        int i11 = 8;
        if (!zD1 || (z12 && MediaCodecUtil.getDecryptOnlyDecoderInfo() == null)) {
            i10 = 0;
        } else {
            int iP1 = p1(format);
            if (this.I0.supportsFormat(format)) {
                return RendererCapabilities.create(4, 8, 32, iP1);
            }
            i10 = iP1;
        }
        if ("audio/raw".equals(format.f57309o) && !this.I0.supportsFormat(format)) {
            return RendererCapabilities.create(1);
        }
        if (!this.I0.supportsFormat(Util.getPcmFormat(2, format.E, format.F))) {
            return RendererCapabilities.create(1);
        }
        List listR1 = r1(oVar, format, false, this.I0);
        if (listR1.isEmpty()) {
            return RendererCapabilities.create(1);
        }
        if (!zD1) {
            return RendererCapabilities.create(2);
        }
        MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) listR1.get(0);
        boolean zIsFormatSupported = mediaCodecInfo.isFormatSupported(format);
        if (zIsFormatSupported) {
            z10 = true;
            z11 = zIsFormatSupported;
        } else {
            for (int i12 = 1; i12 < listR1.size(); i12++) {
                MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) listR1.get(i12);
                if (mediaCodecInfo2.isFormatSupported(format)) {
                    z10 = false;
                    mediaCodecInfo = mediaCodecInfo2;
                    break;
                }
            }
            z10 = true;
            z11 = zIsFormatSupported;
        }
        int i13 = z11 ? 4 : 3;
        if (z11 && mediaCodecInfo.isSeamlessAdaptationSupported(format)) {
            i11 = 16;
        }
        return RendererCapabilities.create(i13, i11, 32, mediaCodecInfo.f60002h ? 64 : 0, z10 ? 128 : 0, i10);
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected MediaCodecAdapter.Configuration e0(MediaCodecInfo mediaCodecInfo, Format format, MediaCrypto mediaCrypto, float f10) {
        this.K0 = q1(mediaCodecInfo, format, i());
        this.L0 = m1(mediaCodecInfo.f59995a);
        this.M0 = n1(mediaCodecInfo.f59995a);
        MediaFormat mediaFormatS1 = s1(format, mediaCodecInfo.f59997c, this.K0, f10);
        this.O0 = (!"audio/raw".equals(mediaCodecInfo.f59996b) || "audio/raw".equals(format.f57309o)) ? null : format;
        return MediaCodecAdapter.Configuration.createForAudioDecoding(mediaCodecInfo, mediaFormatS1, format, mediaCrypto, this.J0);
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer, io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4
    public /* bridge */ /* synthetic */ void enableMayRenderStartOfStream() {
        super.enableMayRenderStartOfStream();
    }

    @Override // io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4
    @Nullable
    public m3 getMediaClock() {
        return this;
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer, io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4, io.bidmachine.media3.exoplayer.RendererCapabilities
    public String getName() {
        return "MediaCodecAudioRenderer";
    }

    @Override // io.bidmachine.media3.exoplayer.m3
    public PlaybackParameters getPlaybackParameters() {
        return this.I0.getPlaybackParameters();
    }

    @Override // io.bidmachine.media3.exoplayer.m3
    public long getPositionUs() {
        if (getState() == 2) {
            w1();
        }
        return this.P0;
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer, io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4, io.bidmachine.media3.exoplayer.h4.b
    public void handleMessage(int i10, @Nullable Object obj) throws ExoPlaybackException {
        if (i10 == 2) {
            this.I0.setVolume(((Float) Assertions.checkNotNull(obj)).floatValue());
            return;
        }
        if (i10 == 3) {
            this.I0.setAudioAttributes((AudioAttributes) Assertions.checkNotNull((AudioAttributes) obj));
            return;
        }
        if (i10 == 6) {
            this.I0.setAuxEffectInfo((io.bidmachine.media3.common.d) Assertions.checkNotNull((io.bidmachine.media3.common.d) obj));
            return;
        }
        if (i10 == 12) {
            if (Util.f58026a >= 23) {
                Api23.setAudioSinkPreferredDevice(this.I0, obj);
            }
        } else if (i10 == 16) {
            this.T0 = ((Integer) Assertions.checkNotNull(obj)).intValue();
            v1();
        } else if (i10 == 9) {
            this.I0.setSkipSilenceEnabled(((Boolean) Assertions.checkNotNull(obj)).booleanValue());
        } else if (i10 != 10) {
            super.handleMessage(i10, obj);
        } else {
            u1(((Integer) Assertions.checkNotNull(obj)).intValue());
        }
    }

    @Override // io.bidmachine.media3.exoplayer.m3
    public boolean hasSkippedSilenceSinceLastCall() {
        boolean z10 = this.S0;
        this.S0 = false;
        return z10;
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer, io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4
    public boolean isEnded() {
        return super.isEnded() && this.I0.isEnded();
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer, io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4
    public boolean isReady() {
        return this.I0.hasPendingData() || super.isReady();
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void j0(DecoderInputBuffer decoderInputBuffer) {
        Format format;
        if (Util.f58026a < 29 || (format = decoderInputBuffer.f58452b) == null || !Objects.equals(format.f57309o, "audio/opus") || !p0()) {
            return;
        }
        ByteBuffer byteBuffer = (ByteBuffer) Assertions.checkNotNull(decoderInputBuffer.f58457h);
        int i10 = ((Format) Assertions.checkNotNull(decoderInputBuffer.f58452b)).H;
        if (byteBuffer.remaining() == 8) {
            this.I0.setOffloadDelayPadding(i10, (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000));
        }
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer, io.bidmachine.media3.exoplayer.h
    protected void m() {
        this.R0 = true;
        this.N0 = null;
        this.V0 = -9223372036854775807L;
        this.W0 = false;
        try {
            this.I0.flush();
            try {
                super.m();
            } finally {
            }
        } catch (Throwable th) {
            try {
                super.m();
                throw th;
            } finally {
            }
        }
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer, io.bidmachine.media3.exoplayer.h
    protected void n(boolean z10, boolean z11) {
        super.n(z10, z11);
        this.H0.enabled(this.A0);
        if (d().f59964b) {
            this.I0.enableTunnelingV21();
        } else {
            this.I0.disableTunneling();
        }
        this.I0.setPlayerId(h());
        this.I0.setClock(c());
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer, io.bidmachine.media3.exoplayer.h
    protected void p(long j10, boolean z10) {
        super.p(j10, z10);
        this.I0.flush();
        this.P0 = j10;
        this.V0 = -9223372036854775807L;
        this.W0 = false;
        this.S0 = false;
        this.Q0 = true;
    }

    @Override // io.bidmachine.media3.exoplayer.h
    protected void q() {
        io.bidmachine.media3.exoplayer.mediacodec.j jVar;
        this.I0.release();
        if (Util.f58026a < 35 || (jVar = this.J0) == null) {
            return;
        }
        jVar.release();
    }

    protected int q1(MediaCodecInfo mediaCodecInfo, Format format, Format[] formatArr) {
        int codecMaxInputSize = getCodecMaxInputSize(mediaCodecInfo, format);
        if (formatArr.length == 1) {
            return codecMaxInputSize;
        }
        for (Format format2 : formatArr) {
            if (mediaCodecInfo.canReuseCodec(format, format2).f59886d != 0) {
                codecMaxInputSize = Math.max(codecMaxInputSize, getCodecMaxInputSize(mediaCodecInfo, format2));
            }
        }
        return codecMaxInputSize;
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer, io.bidmachine.media3.exoplayer.h
    protected void s() {
        this.S0 = false;
        this.V0 = -9223372036854775807L;
        this.W0 = false;
        try {
            super.s();
        } finally {
            if (this.R0) {
                this.R0 = false;
                this.I0.reset();
            }
        }
    }

    protected MediaFormat s1(Format format, String str, int i10, float f10) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("channel-count", format.E);
        mediaFormat.setInteger("sample-rate", format.F);
        MediaFormatUtil.setCsdBuffers(mediaFormat, format.f57312r);
        MediaFormatUtil.maybeSetInteger(mediaFormat, "max-input-size", i10);
        int i11 = Util.f58026a;
        if (i11 >= 23) {
            mediaFormat.setInteger(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, 0);
            if (f10 != -1.0f && !o1()) {
                mediaFormat.setFloat("operating-rate", f10);
            }
        }
        if (i11 <= 28 && androidx.media3.common.MimeTypes.AUDIO_AC4.equals(format.f57309o)) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        if (i11 >= 24 && this.I0.getFormatSupport(Util.getPcmFormat(4, format.E, format.F)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        if (i11 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        if (i11 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.T0));
        }
        return mediaFormat;
    }

    @Override // io.bidmachine.media3.exoplayer.m3
    public void setPlaybackParameters(PlaybackParameters playbackParameters) {
        this.I0.setPlaybackParameters(playbackParameters);
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer, io.bidmachine.media3.exoplayer.h
    protected void t() {
        super.t();
        this.I0.play();
        this.U0 = true;
    }

    protected void t1() {
        this.Q0 = true;
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer, io.bidmachine.media3.exoplayer.h
    protected void u() {
        w1();
        this.U0 = false;
        this.I0.pause();
        super.u();
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void w0(Exception exc) {
        Log.e("MediaCodecAudioRenderer", "Audio codec error", exc);
        this.H0.audioCodecError(exc);
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void x0(String str, MediaCodecAdapter.Configuration configuration, long j10, long j11) {
        this.H0.decoderInitialized(str, j10, j11);
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void y0(String str) {
        this.H0.decoderReleased(str);
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected io.bidmachine.media3.exoplayer.j z0(i3 i3Var) {
        Format format = (Format) Assertions.checkNotNull(i3Var.f59870b);
        this.N0 = format;
        io.bidmachine.media3.exoplayer.j jVarZ0 = super.z0(i3Var);
        this.H0.inputFormatChanged(format, jVarZ0);
        return jVarZ0;
    }

    public MediaCodecAudioRenderer(Context context, io.bidmachine.media3.exoplayer.mediacodec.o oVar, @Nullable Handler handler, @Nullable o oVar2) {
        this(context, oVar, handler, oVar2, new DefaultAudioSink.f(context).build());
    }

    @Deprecated
    public MediaCodecAudioRenderer(Context context, io.bidmachine.media3.exoplayer.mediacodec.o oVar, @Nullable Handler handler, @Nullable o oVar2, AudioCapabilities audioCapabilities, AudioProcessor... audioProcessorArr) {
        this(context, oVar, handler, oVar2, new DefaultAudioSink.f().setAudioCapabilities((AudioCapabilities) MoreObjects.firstNonNull(audioCapabilities, AudioCapabilities.f58706c)).setAudioProcessors(audioProcessorArr).build());
    }

    public MediaCodecAudioRenderer(Context context, io.bidmachine.media3.exoplayer.mediacodec.o oVar, @Nullable Handler handler, @Nullable o oVar2, AudioSink audioSink) {
        this(context, MediaCodecAdapter.Factory.getDefault(context), oVar, false, handler, oVar2, audioSink);
    }

    public MediaCodecAudioRenderer(Context context, io.bidmachine.media3.exoplayer.mediacodec.o oVar, boolean z10, @Nullable Handler handler, @Nullable o oVar2, AudioSink audioSink) {
        this(context, MediaCodecAdapter.Factory.getDefault(context), oVar, z10, handler, oVar2, audioSink);
    }

    public MediaCodecAudioRenderer(Context context, MediaCodecAdapter.Factory factory, io.bidmachine.media3.exoplayer.mediacodec.o oVar, boolean z10, @Nullable Handler handler, @Nullable o oVar2, AudioSink audioSink) {
        this(context, factory, oVar, z10, handler, oVar2, audioSink, Util.f58026a >= 35 ? new io.bidmachine.media3.exoplayer.mediacodec.j() : null);
    }

    public MediaCodecAudioRenderer(Context context, MediaCodecAdapter.Factory factory, io.bidmachine.media3.exoplayer.mediacodec.o oVar, boolean z10, @Nullable Handler handler, @Nullable o oVar2, AudioSink audioSink, @Nullable io.bidmachine.media3.exoplayer.mediacodec.j jVar) {
        super(1, factory, oVar, z10, 44100.0f);
        this.G0 = context.getApplicationContext();
        this.I0 = audioSink;
        this.J0 = jVar;
        this.T0 = -1000;
        this.H0 = new o.a(handler, oVar2);
        this.V0 = -9223372036854775807L;
        audioSink.setListener(new b());
    }
}
