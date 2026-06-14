package com.google.android.exoplayer2.metadata.scte35;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.p;
import com.google.android.exoplayer2.util.q;
import java.nio.ByteBuffer;
import p2.c;
import p2.e;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f23258a = new q();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f23259b = new p();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TimestampAdjuster f23260c;

    @Override // p2.e
    protected Metadata a(c cVar, ByteBuffer byteBuffer) {
        TimestampAdjuster timestampAdjuster = this.f23260c;
        if (timestampAdjuster == null || cVar.f81517j != timestampAdjuster.getTimestampOffsetUs()) {
            TimestampAdjuster timestampAdjuster2 = new TimestampAdjuster(cVar.f21780f);
            this.f23260c = timestampAdjuster2;
            timestampAdjuster2.adjustSampleTimestamp(cVar.f21780f - cVar.f81517j);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        this.f23258a.reset(bArrArray, iLimit);
        this.f23259b.reset(bArrArray, iLimit);
        this.f23259b.skipBits(39);
        long bits = (((long) this.f23259b.readBits(1)) << 32) | ((long) this.f23259b.readBits(32));
        this.f23259b.skipBits(20);
        int bits2 = this.f23259b.readBits(12);
        int bits3 = this.f23259b.readBits(8);
        this.f23258a.skipBytes(14);
        Metadata.Entry entryC = bits3 != 0 ? bits3 != 255 ? bits3 != 4 ? bits3 != 5 ? bits3 != 6 ? null : TimeSignalCommand.c(this.f23258a, bits, this.f23260c) : SpliceInsertCommand.c(this.f23258a, bits, this.f23260c) : SpliceScheduleCommand.c(this.f23258a) : PrivateCommand.c(this.f23258a, bits2, bits) : new SpliceNullCommand();
        return entryC == null ? new Metadata(new Metadata.Entry[0]) : new Metadata(entryC);
    }
}
