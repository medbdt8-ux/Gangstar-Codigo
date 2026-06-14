package z2;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.RendererCapabilities;
import com.google.android.exoplayer2.d2;
import com.google.android.exoplayer2.decoder.DecoderException;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes5.dex */
public final class p extends com.google.android.exoplayer2.f implements Handler.Callback {
    private n A;
    private int B;
    private long C;
    private long D;
    private long E;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Handler f83525o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final o f83526p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final k f83527q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final d2 f83528r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f83529s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f83530t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f83531u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f83532v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Format f83533w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private j f83534x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private m f83535y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private n f83536z;

    public p(o oVar, @Nullable Looper looper) {
        this(oVar, looper, k.f83510a);
    }

    private void A() {
        z();
        ((j) Assertions.checkNotNull(this.f83534x)).release();
        this.f83534x = null;
        this.f83532v = 0;
    }

    private void B() {
        A();
        x();
    }

    private void C(f fVar) {
        Handler handler = this.f83525o;
        if (handler != null) {
            handler.obtainMessage(0, fVar).sendToTarget();
        } else {
            y(fVar);
        }
    }

    private void s() {
        C(new f(ImmutableList.of(), v(this.E)));
    }

    private long t(long j10) {
        int nextEventTimeIndex = this.f83536z.getNextEventTimeIndex(j10);
        if (nextEventTimeIndex == 0) {
            return this.f83536z.f77388b;
        }
        if (nextEventTimeIndex != -1) {
            return this.f83536z.getEventTime(nextEventTimeIndex - 1);
        }
        return this.f83536z.getEventTime(r2.getEventTimeCount() - 1);
    }

    private long u() {
        if (this.B == -1) {
            return Long.MAX_VALUE;
        }
        Assertions.checkNotNull(this.f83536z);
        if (this.B >= this.f83536z.getEventTimeCount()) {
            return Long.MAX_VALUE;
        }
        return this.f83536z.getEventTime(this.B);
    }

    private long v(long j10) {
        Assertions.checkState(j10 != -9223372036854775807L);
        Assertions.checkState(this.D != -9223372036854775807L);
        return j10 - this.D;
    }

    private void w(SubtitleDecoderException subtitleDecoderException) {
        Log.e("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.f83533w, subtitleDecoderException);
        s();
        B();
    }

    private void x() {
        this.f83531u = true;
        this.f83534x = this.f83527q.createDecoder((Format) Assertions.checkNotNull(this.f83533w));
    }

    private void y(f fVar) {
        this.f83526p.onCues(fVar.f83498a);
        this.f83526p.onCues(fVar);
    }

    private void z() {
        this.f83535y = null;
        this.B = -1;
        n nVar = this.f83536z;
        if (nVar != null) {
            nVar.release();
            this.f83536z = null;
        }
        n nVar2 = this.A;
        if (nVar2 != null) {
            nVar2.release();
            this.A = null;
        }
    }

    @Override // com.google.android.exoplayer2.f, com.google.android.exoplayer2.h3, com.google.android.exoplayer2.RendererCapabilities
    public String getName() {
        return "TextRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 0) {
            throw new IllegalStateException();
        }
        y((f) message.obj);
        return true;
    }

    @Override // com.google.android.exoplayer2.f
    protected void i() {
        this.f83533w = null;
        this.C = -9223372036854775807L;
        s();
        this.D = -9223372036854775807L;
        this.E = -9223372036854775807L;
        A();
    }

    @Override // com.google.android.exoplayer2.f, com.google.android.exoplayer2.h3
    public boolean isEnded() {
        return this.f83530t;
    }

    @Override // com.google.android.exoplayer2.f, com.google.android.exoplayer2.h3
    public boolean isReady() {
        return true;
    }

    @Override // com.google.android.exoplayer2.f
    protected void k(long j10, boolean z10) {
        this.E = j10;
        s();
        this.f83529s = false;
        this.f83530t = false;
        this.C = -9223372036854775807L;
        if (this.f83532v != 0) {
            B();
        } else {
            z();
            ((j) Assertions.checkNotNull(this.f83534x)).flush();
        }
    }

    @Override // com.google.android.exoplayer2.f
    protected void o(Format[] formatArr, long j10, long j11) {
        this.D = j11;
        this.f83533w = formatArr[0];
        if (this.f83534x != null) {
            this.f83532v = 1;
        } else {
            x();
        }
    }

    @Override // com.google.android.exoplayer2.f, com.google.android.exoplayer2.h3
    public void render(long j10, long j11) throws DecoderException {
        boolean z10;
        this.E = j10;
        if (isCurrentStreamFinal()) {
            long j12 = this.C;
            if (j12 != -9223372036854775807L && j10 >= j12) {
                z();
                this.f83530t = true;
            }
        }
        if (this.f83530t) {
            return;
        }
        if (this.A == null) {
            ((j) Assertions.checkNotNull(this.f83534x)).setPositionUs(j10);
            try {
                this.A = (n) ((j) Assertions.checkNotNull(this.f83534x)).dequeueOutputBuffer();
            } catch (SubtitleDecoderException e10) {
                w(e10);
                return;
            }
        }
        if (getState() != 2) {
            return;
        }
        if (this.f83536z != null) {
            long jU = u();
            z10 = false;
            while (jU <= j10) {
                this.B++;
                jU = u();
                z10 = true;
            }
        } else {
            z10 = false;
        }
        n nVar = this.A;
        if (nVar != null) {
            if (nVar.isEndOfStream()) {
                if (!z10 && u() == Long.MAX_VALUE) {
                    if (this.f83532v == 2) {
                        B();
                    } else {
                        z();
                        this.f83530t = true;
                    }
                }
            } else if (nVar.f77388b <= j10) {
                n nVar2 = this.f83536z;
                if (nVar2 != null) {
                    nVar2.release();
                }
                this.B = nVar.getNextEventTimeIndex(j10);
                this.f83536z = nVar;
                this.A = null;
                z10 = true;
            }
        }
        if (z10) {
            Assertions.checkNotNull(this.f83536z);
            C(new f(this.f83536z.getCues(j10), v(t(j10))));
        }
        if (this.f83532v == 2) {
            return;
        }
        while (!this.f83529s) {
            try {
                m mVar = this.f83535y;
                if (mVar == null) {
                    mVar = (m) ((j) Assertions.checkNotNull(this.f83534x)).dequeueInputBuffer();
                    if (mVar == null) {
                        return;
                    } else {
                        this.f83535y = mVar;
                    }
                }
                if (this.f83532v == 1) {
                    mVar.setFlags(4);
                    ((j) Assertions.checkNotNull(this.f83534x)).queueInputBuffer(mVar);
                    this.f83535y = null;
                    this.f83532v = 2;
                    return;
                }
                int iP = p(this.f83528r, mVar, 0);
                if (iP == -4) {
                    if (mVar.isEndOfStream()) {
                        this.f83529s = true;
                        this.f83531u = false;
                    } else {
                        Format format = this.f83528r.f21762b;
                        if (format == null) {
                            return;
                        }
                        mVar.f83522j = format.f21102q;
                        mVar.flip();
                        this.f83531u &= !mVar.isKeyFrame();
                    }
                    if (!this.f83531u) {
                        ((j) Assertions.checkNotNull(this.f83534x)).queueInputBuffer(mVar);
                        this.f83535y = null;
                    }
                } else if (iP == -3) {
                    return;
                }
            } catch (SubtitleDecoderException e11) {
                w(e11);
                return;
            }
        }
    }

    public void setFinalStreamEndPositionUs(long j10) {
        Assertions.checkState(isCurrentStreamFinal());
        this.C = j10;
    }

    @Override // com.google.android.exoplayer2.f, com.google.android.exoplayer2.h3
    public /* bridge */ /* synthetic */ void setPlaybackSpeed(float f10, float f11) throws ExoPlaybackException {
        super.setPlaybackSpeed(f10, f11);
    }

    @Override // com.google.android.exoplayer2.f, com.google.android.exoplayer2.RendererCapabilities
    public int supportsFormat(Format format) {
        if (this.f83527q.supportsFormat(format)) {
            return RendererCapabilities.create(format.F == 0 ? 4 : 2);
        }
        return MimeTypes.isText(format.f21098m) ? RendererCapabilities.create(1) : RendererCapabilities.create(0);
    }

    public p(o oVar, @Nullable Looper looper, k kVar) {
        super(3);
        this.f83526p = (o) Assertions.checkNotNull(oVar);
        this.f83525o = looper == null ? null : Util.createHandler(looper, this);
        this.f83527q = kVar;
        this.f83528r = new d2();
        this.C = -9223372036854775807L;
        this.D = -9223372036854775807L;
        this.E = -9223372036854775807L;
    }
}
