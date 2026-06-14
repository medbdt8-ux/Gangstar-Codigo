package com.google.android.exoplayer2.metadata;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.RendererCapabilities;
import com.google.android.exoplayer2.d2;
import com.google.android.exoplayer2.f;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import p2.b;
import p2.c;
import p2.d;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends f implements Handler.Callback {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final b f23129o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final d f23130p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Handler f23131q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final c f23132r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f23133s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private p2.a f23134t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f23135u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f23136v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f23137w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Metadata f23138x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f23139y;

    public a(d dVar, @Nullable Looper looper) {
        this(dVar, looper, b.f81516a);
    }

    private void s(Metadata metadata, List list) {
        for (int i10 = 0; i10 < metadata.length(); i10++) {
            Format wrappedMetadataFormat = metadata.get(i10).getWrappedMetadataFormat();
            if (wrappedMetadataFormat == null || !this.f23129o.supportsFormat(wrappedMetadataFormat)) {
                list.add(metadata.get(i10));
            } else {
                p2.a aVarCreateDecoder = this.f23129o.createDecoder(wrappedMetadataFormat);
                byte[] bArr = (byte[]) Assertions.checkNotNull(metadata.get(i10).getWrappedMetadataBytes());
                this.f23132r.clear();
                this.f23132r.ensureSpaceForWrite(bArr.length);
                ((ByteBuffer) Util.castNonNull(this.f23132r.f21778c)).put(bArr);
                this.f23132r.flip();
                Metadata metadataDecode = aVarCreateDecoder.decode(this.f23132r);
                if (metadataDecode != null) {
                    s(metadataDecode, list);
                }
            }
        }
    }

    private long t(long j10) {
        Assertions.checkState(j10 != -9223372036854775807L);
        Assertions.checkState(this.f23139y != -9223372036854775807L);
        return j10 - this.f23139y;
    }

    private void u(Metadata metadata) {
        Handler handler = this.f23131q;
        if (handler != null) {
            handler.obtainMessage(0, metadata).sendToTarget();
        } else {
            v(metadata);
        }
    }

    private void v(Metadata metadata) {
        this.f23130p.onMetadata(metadata);
    }

    private boolean w(long j10) {
        boolean z10;
        Metadata metadata = this.f23138x;
        if (metadata == null || (!this.f23133s && metadata.f23128b > t(j10))) {
            z10 = false;
        } else {
            u(this.f23138x);
            this.f23138x = null;
            z10 = true;
        }
        if (this.f23135u && this.f23138x == null) {
            this.f23136v = true;
        }
        return z10;
    }

    private void x() {
        if (this.f23135u || this.f23138x != null) {
            return;
        }
        this.f23132r.clear();
        d2 d2VarD = d();
        int iP = p(d2VarD, this.f23132r, 0);
        if (iP != -4) {
            if (iP == -5) {
                this.f23137w = ((Format) Assertions.checkNotNull(d2VarD.f21762b)).f21102q;
            }
        } else {
            if (this.f23132r.isEndOfStream()) {
                this.f23135u = true;
                return;
            }
            c cVar = this.f23132r;
            cVar.f81517j = this.f23137w;
            cVar.flip();
            Metadata metadataDecode = ((p2.a) Util.castNonNull(this.f23134t)).decode(this.f23132r);
            if (metadataDecode != null) {
                ArrayList arrayList = new ArrayList(metadataDecode.length());
                s(metadataDecode, arrayList);
                if (arrayList.isEmpty()) {
                    return;
                }
                this.f23138x = new Metadata(t(this.f23132r.f21780f), arrayList);
            }
        }
    }

    @Override // com.google.android.exoplayer2.f, com.google.android.exoplayer2.h3, com.google.android.exoplayer2.RendererCapabilities
    public String getName() {
        return "MetadataRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 0) {
            throw new IllegalStateException();
        }
        v((Metadata) message.obj);
        return true;
    }

    @Override // com.google.android.exoplayer2.f
    protected void i() {
        this.f23138x = null;
        this.f23134t = null;
        this.f23139y = -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.f, com.google.android.exoplayer2.h3
    public boolean isEnded() {
        return this.f23136v;
    }

    @Override // com.google.android.exoplayer2.f, com.google.android.exoplayer2.h3
    public boolean isReady() {
        return true;
    }

    @Override // com.google.android.exoplayer2.f
    protected void k(long j10, boolean z10) {
        this.f23138x = null;
        this.f23135u = false;
        this.f23136v = false;
    }

    @Override // com.google.android.exoplayer2.f
    protected void o(Format[] formatArr, long j10, long j11) {
        this.f23134t = this.f23129o.createDecoder(formatArr[0]);
        Metadata metadata = this.f23138x;
        if (metadata != null) {
            this.f23138x = metadata.copyWithPresentationTimeUs((metadata.f23128b + this.f23139y) - j11);
        }
        this.f23139y = j11;
    }

    @Override // com.google.android.exoplayer2.f, com.google.android.exoplayer2.h3
    public void render(long j10, long j11) {
        boolean zW = true;
        while (zW) {
            x();
            zW = w(j10);
        }
    }

    @Override // com.google.android.exoplayer2.f, com.google.android.exoplayer2.h3
    public /* bridge */ /* synthetic */ void setPlaybackSpeed(float f10, float f11) throws ExoPlaybackException {
        super.setPlaybackSpeed(f10, f11);
    }

    @Override // com.google.android.exoplayer2.f, com.google.android.exoplayer2.RendererCapabilities
    public int supportsFormat(Format format) {
        if (this.f23129o.supportsFormat(format)) {
            return RendererCapabilities.create(format.F == 0 ? 4 : 2);
        }
        return RendererCapabilities.create(0);
    }

    public a(d dVar, @Nullable Looper looper, b bVar) {
        this(dVar, looper, bVar, false);
    }

    public a(d dVar, @Nullable Looper looper, b bVar, boolean z10) {
        super(5);
        this.f23130p = (d) Assertions.checkNotNull(dVar);
        this.f23131q = looper == null ? null : Util.createHandler(looper, this);
        this.f23129o = (b) Assertions.checkNotNull(bVar);
        this.f23133s = z10;
        this.f23132r = new c();
        this.f23139y = -9223372036854775807L;
    }
}
