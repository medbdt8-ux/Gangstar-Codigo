package b8;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MimeTypes;
import io.bidmachine.media3.common.text.Cue;
import io.bidmachine.media3.common.text.CueGroup;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.decoder.DecoderException;
import io.bidmachine.media3.decoder.DecoderInputBuffer;
import io.bidmachine.media3.exoplayer.ExoPlaybackException;
import io.bidmachine.media3.exoplayer.RendererCapabilities;
import io.bidmachine.media3.exoplayer.i3;
import io.bidmachine.media3.exoplayer.source.z;
import io.bidmachine.media3.extractor.text.SubtitleDecoderException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Objects;
import v8.k;
import v8.l;

/* JADX INFO: loaded from: classes9.dex */
public final class i extends io.bidmachine.media3.exoplayer.h implements Handler.Callback {
    private l A;
    private l B;
    private int C;
    private final Handler D;
    private final h E;
    private final i3 F;
    private boolean G;
    private boolean H;
    private Format I;
    private long J;
    private long K;
    private boolean L;
    private IOException M;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final v8.a f4950s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final DecoderInputBuffer f4951t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private a f4952u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final g f4953v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f4954w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f4955x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private v8.i f4956y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private k f4957z;

    public i(h hVar, @Nullable Looper looper) {
        this(hVar, looper, g.f4948a);
    }

    private void A() {
        Assertions.checkState(this.L || Objects.equals(this.I.f57309o, "application/cea-608") || Objects.equals(this.I.f57309o, "application/x-mp4-cea-608") || Objects.equals(this.I.f57309o, "application/cea-708"), "Legacy decoding is disabled, can't handle " + this.I.f57309o + " samples (expected application/x-media3-cues).");
    }

    private void B() {
        Q(new CueGroup(ImmutableList.of(), E(this.J)));
    }

    private long C(long j10) {
        int nextEventTimeIndex = this.A.getNextEventTimeIndex(j10);
        if (nextEventTimeIndex == 0 || this.A.getEventTimeCount() == 0) {
            return this.A.f81929b;
        }
        if (nextEventTimeIndex != -1) {
            return this.A.getEventTime(nextEventTimeIndex - 1);
        }
        return this.A.getEventTime(r2.getEventTimeCount() - 1);
    }

    private long D() {
        if (this.C == -1) {
            return Long.MAX_VALUE;
        }
        Assertions.checkNotNull(this.A);
        if (this.C >= this.A.getEventTimeCount()) {
            return Long.MAX_VALUE;
        }
        return this.A.getEventTime(this.C);
    }

    private long E(long j10) {
        Assertions.checkState(j10 != -9223372036854775807L);
        return j10 - j();
    }

    private void F(SubtitleDecoderException subtitleDecoderException) {
        Log.e("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.I, subtitleDecoderException);
        B();
        P();
    }

    private static boolean G(v8.h hVar, long j10) {
        return hVar == null || hVar.getEventTime(hVar.getEventTimeCount() - 1) <= j10;
    }

    private void H() {
        this.f4954w = true;
        v8.i iVarCreateDecoder = this.f4953v.createDecoder((Format) Assertions.checkNotNull(this.I));
        this.f4956y = iVarCreateDecoder;
        iVarCreateDecoder.setOutputStartTimeUs(g());
    }

    private void I(CueGroup cueGroup) {
        this.E.onCues(cueGroup.f57955a);
        this.E.onCues(cueGroup);
    }

    private static boolean J(Format format) {
        return Objects.equals(format.f57309o, "application/x-media3-cues");
    }

    private boolean K(long j10) {
        if (this.G || x(this.F, this.f4951t, 0) != -4) {
            return false;
        }
        if (this.f4951t.isEndOfStream()) {
            this.G = true;
            return false;
        }
        this.f4951t.flip();
        ByteBuffer byteBuffer = (ByteBuffer) Assertions.checkNotNull(this.f4951t.f58454e);
        v8.d dVarDecode = this.f4950s.decode(this.f4951t.f58456g, byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.limit());
        this.f4951t.clear();
        return this.f4952u.addCues(dVarDecode, j10);
    }

    private void L() {
        this.f4957z = null;
        this.C = -1;
        l lVar = this.A;
        if (lVar != null) {
            lVar.release();
            this.A = null;
        }
        l lVar2 = this.B;
        if (lVar2 != null) {
            lVar2.release();
            this.B = null;
        }
    }

    private void M() {
        L();
        ((v8.i) Assertions.checkNotNull(this.f4956y)).release();
        this.f4956y = null;
        this.f4955x = 0;
    }

    private void N(long j10) {
        boolean zK = K(j10);
        long nextCueChangeTimeUs = this.f4952u.getNextCueChangeTimeUs(this.J);
        if (nextCueChangeTimeUs == Long.MIN_VALUE && this.G && !zK) {
            this.H = true;
        }
        if (nextCueChangeTimeUs != Long.MIN_VALUE && nextCueChangeTimeUs <= j10) {
            zK = true;
        }
        if (zK) {
            ImmutableList<Cue> cuesAtTimeUs = this.f4952u.getCuesAtTimeUs(j10);
            long previousCueChangeTimeUs = this.f4952u.getPreviousCueChangeTimeUs(j10);
            Q(new CueGroup(cuesAtTimeUs, E(previousCueChangeTimeUs)));
            this.f4952u.discardCuesBeforeTimeUs(previousCueChangeTimeUs);
        }
        this.J = j10;
    }

    private void O(long j10) throws DecoderException {
        boolean z10;
        this.J = j10;
        if (this.B == null) {
            ((v8.i) Assertions.checkNotNull(this.f4956y)).setPositionUs(j10);
            try {
                this.B = (l) ((v8.i) Assertions.checkNotNull(this.f4956y)).dequeueOutputBuffer();
            } catch (SubtitleDecoderException e10) {
                F(e10);
                return;
            }
        }
        if (getState() != 2) {
            return;
        }
        if (this.A != null) {
            long jD = D();
            z10 = false;
            while (jD <= j10) {
                this.C++;
                jD = D();
                z10 = true;
            }
        } else {
            z10 = false;
        }
        l lVar = this.B;
        if (lVar != null) {
            if (lVar.isEndOfStream()) {
                if (!z10 && D() == Long.MAX_VALUE) {
                    if (this.f4955x == 2) {
                        P();
                    } else {
                        L();
                        this.H = true;
                    }
                }
            } else if (lVar.f81929b <= j10) {
                l lVar2 = this.A;
                if (lVar2 != null) {
                    lVar2.release();
                }
                this.C = lVar.getNextEventTimeIndex(j10);
                this.A = lVar;
                this.B = null;
                z10 = true;
            }
        }
        if (z10) {
            Assertions.checkNotNull(this.A);
            Q(new CueGroup(this.A.getCues(j10), E(C(j10))));
        }
        if (this.f4955x == 2) {
            return;
        }
        while (!this.G) {
            try {
                k kVar = this.f4957z;
                if (kVar == null) {
                    kVar = (k) ((v8.i) Assertions.checkNotNull(this.f4956y)).dequeueInputBuffer();
                    if (kVar == null) {
                        return;
                    } else {
                        this.f4957z = kVar;
                    }
                }
                if (this.f4955x == 1) {
                    kVar.setFlags(4);
                    ((v8.i) Assertions.checkNotNull(this.f4956y)).queueInputBuffer(kVar);
                    this.f4957z = null;
                    this.f4955x = 2;
                    return;
                }
                int iX = x(this.F, kVar, 0);
                if (iX == -4) {
                    if (kVar.isEndOfStream()) {
                        this.G = true;
                        this.f4954w = false;
                    } else {
                        Format format = this.F.f59870b;
                        if (format == null) {
                            return;
                        }
                        kVar.f82878k = format.f57314t;
                        kVar.flip();
                        this.f4954w &= !kVar.isKeyFrame();
                    }
                    if (!this.f4954w) {
                        ((v8.i) Assertions.checkNotNull(this.f4956y)).queueInputBuffer(kVar);
                        this.f4957z = null;
                    }
                } else if (iX == -3) {
                    return;
                }
            } catch (SubtitleDecoderException e11) {
                F(e11);
                return;
            }
        }
    }

    private void P() {
        M();
        H();
    }

    private void Q(CueGroup cueGroup) {
        Handler handler = this.D;
        if (handler != null) {
            handler.obtainMessage(1, cueGroup).sendToTarget();
        } else {
            I(cueGroup);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4
    public /* bridge */ /* synthetic */ void enableMayRenderStartOfStream() {
        super.enableMayRenderStartOfStream();
    }

    @Deprecated
    public void experimentalSetLegacyDecodingEnabled(boolean z10) {
        this.L = z10;
    }

    @Override // io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4
    public /* bridge */ /* synthetic */ long getDurationToProgressUs(long j10, long j11) {
        return super.getDurationToProgressUs(j10, j11);
    }

    @Override // io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4, io.bidmachine.media3.exoplayer.RendererCapabilities
    public String getName() {
        return "TextRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        I((CueGroup) message.obj);
        return true;
    }

    @Override // io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4
    public boolean isEnded() {
        return this.H;
    }

    @Override // io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4
    public boolean isReady() {
        if (this.I == null) {
            return true;
        }
        if (this.M == null) {
            try {
                maybeThrowStreamError();
            } catch (IOException e10) {
                this.M = e10;
            }
        }
        if (this.M != null) {
            if (J((Format) Assertions.checkNotNull(this.I))) {
                return ((a) Assertions.checkNotNull(this.f4952u)).getNextCueChangeTimeUs(this.J) != Long.MIN_VALUE;
            }
            if (this.H || (this.G && G(this.A, this.J) && G(this.B, this.J) && this.f4957z != null)) {
                return false;
            }
        }
        return true;
    }

    @Override // io.bidmachine.media3.exoplayer.h
    protected void m() {
        this.I = null;
        this.K = -9223372036854775807L;
        B();
        this.J = -9223372036854775807L;
        if (this.f4956y != null) {
            M();
        }
    }

    @Override // io.bidmachine.media3.exoplayer.h
    protected void p(long j10, boolean z10) {
        this.J = j10;
        a aVar = this.f4952u;
        if (aVar != null) {
            aVar.clear();
        }
        B();
        this.G = false;
        this.H = false;
        this.K = -9223372036854775807L;
        Format format = this.I;
        if (format == null || J(format)) {
            return;
        }
        if (this.f4955x != 0) {
            P();
            return;
        }
        L();
        v8.i iVar = (v8.i) Assertions.checkNotNull(this.f4956y);
        iVar.flush();
        iVar.setOutputStartTimeUs(g());
    }

    @Override // io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4
    public void render(long j10, long j11) throws DecoderException {
        if (isCurrentStreamFinal()) {
            long j12 = this.K;
            if (j12 != -9223372036854775807L && j10 >= j12) {
                L();
                this.H = true;
            }
        }
        if (this.H) {
            return;
        }
        if (J((Format) Assertions.checkNotNull(this.I))) {
            Assertions.checkNotNull(this.f4952u);
            N(j10);
        } else {
            A();
            O(j10);
        }
    }

    public void setFinalStreamEndPositionUs(long j10) {
        Assertions.checkState(isCurrentStreamFinal());
        this.K = j10;
    }

    @Override // io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4
    public /* bridge */ /* synthetic */ void setPlaybackSpeed(float f10, float f11) throws ExoPlaybackException {
        super.setPlaybackSpeed(f10, f11);
    }

    @Override // io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.RendererCapabilities
    public int supportsFormat(Format format) {
        if (J(format) || this.f4953v.supportsFormat(format)) {
            return RendererCapabilities.create(format.N == 0 ? 4 : 2);
        }
        return MimeTypes.isText(format.f57309o) ? RendererCapabilities.create(1) : RendererCapabilities.create(0);
    }

    @Override // io.bidmachine.media3.exoplayer.h
    protected void v(Format[] formatArr, long j10, long j11, z.b bVar) {
        Format format = formatArr[0];
        this.I = format;
        if (J(format)) {
            this.f4952u = this.I.K == 1 ? new e() : new f();
            return;
        }
        A();
        if (this.f4956y != null) {
            this.f4955x = 1;
        } else {
            H();
        }
    }

    public i(h hVar, @Nullable Looper looper, g gVar) {
        super(3);
        this.E = (h) Assertions.checkNotNull(hVar);
        this.D = looper == null ? null : Util.createHandler(looper, this);
        this.f4953v = gVar;
        this.f4950s = new v8.a();
        this.f4951t = new DecoderInputBuffer(1);
        this.F = new i3();
        this.K = -9223372036854775807L;
        this.J = -9223372036854775807L;
        this.L = false;
    }
}
