package io.bidmachine.media3.extractor.avi;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.media3.extractor.avi.AviExtractor;
import com.google.common.collect.z5;
import e8.e;
import e8.f;
import e8.g;
import e8.m;
import e8.n;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MimeTypes;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.extractor.h;
import io.bidmachine.media3.extractor.k;
import io.bidmachine.media3.extractor.text.SubtitleParser;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f61614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f61615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f61616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SubtitleParser.a f61617d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f61618e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private g f61619f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AviMainHeaderChunk f61620g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f61621h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private io.bidmachine.media3.extractor.avi.c[] f61622i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f61623j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private io.bidmachine.media3.extractor.avi.c f61624k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f61625l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f61626m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f61627n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f61628o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f61629p;

    /* JADX INFO: renamed from: io.bidmachine.media3.extractor.avi.b$b, reason: collision with other inner class name */
    private class C0852b implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f61630a;

        public C0852b(long j10) {
            this.f61630a = j10;
        }

        @Override // io.bidmachine.media3.extractor.h
        public long getDurationUs() {
            return this.f61630a;
        }

        @Override // io.bidmachine.media3.extractor.h
        public h.a getSeekPoints(long j10) {
            h.a seekPoints = b.this.f61622i[0].getSeekPoints(j10);
            for (int i10 = 1; i10 < b.this.f61622i.length; i10++) {
                h.a seekPoints2 = b.this.f61622i[i10].getSeekPoints(j10);
                if (seekPoints2.f61708a.f54620b < seekPoints.f61708a.f54620b) {
                    seekPoints = seekPoints2;
                }
            }
            return seekPoints;
        }

        @Override // io.bidmachine.media3.extractor.h
        public boolean isSeekable() {
            return true;
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f61632a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f61633b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f61634c;

        private c() {
        }

        public void populateFrom(v vVar) {
            this.f61632a = vVar.readLittleEndianInt();
            this.f61633b = vVar.readLittleEndianInt();
            this.f61634c = 0;
        }

        public void populateWithListHeaderFrom(v vVar) throws ParserException {
            populateFrom(vVar);
            if (this.f61632a == 1414744396) {
                this.f61634c = vVar.readLittleEndianInt();
                return;
            }
            throw ParserException.createForMalformedContainer("LIST expected, found: " + this.f61632a, null);
        }
    }

    @Deprecated
    public b() {
        this(1, SubtitleParser.a.f62169a);
    }

    private static void b(f fVar) throws IOException {
        if ((fVar.getPosition() & 1) == 1) {
            fVar.skipFully(1);
        }
    }

    private io.bidmachine.media3.extractor.avi.c c(int i10) {
        for (io.bidmachine.media3.extractor.avi.c cVar : this.f61622i) {
            if (cVar.handlesChunkId(i10)) {
                return cVar;
            }
        }
        return null;
    }

    private void d(v vVar) throws ParserException {
        ListChunk from = ListChunk.parseFrom(AviExtractor.FOURCC_hdrl, vVar);
        if (from.getType() != 1819436136) {
            throw ParserException.createForMalformedContainer("Unexpected header list type " + from.getType(), null);
        }
        AviMainHeaderChunk aviMainHeaderChunk = (AviMainHeaderChunk) from.getChild(AviMainHeaderChunk.class);
        if (aviMainHeaderChunk == null) {
            throw ParserException.createForMalformedContainer("AviHeader not found", null);
        }
        this.f61620g = aviMainHeaderChunk;
        this.f61621h = ((long) aviMainHeaderChunk.f61601c) * ((long) aviMainHeaderChunk.f61599a);
        ArrayList arrayList = new ArrayList();
        z5 it = from.f61610a.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            io.bidmachine.media3.extractor.avi.a aVar = (io.bidmachine.media3.extractor.avi.a) it.next();
            if (aVar.getType() == 1819440243) {
                int i11 = i10 + 1;
                io.bidmachine.media3.extractor.avi.c cVarG = g((ListChunk) aVar, i10);
                if (cVarG != null) {
                    arrayList.add(cVarG);
                }
                i10 = i11;
            }
        }
        this.f61622i = (io.bidmachine.media3.extractor.avi.c[]) arrayList.toArray(new io.bidmachine.media3.extractor.avi.c[0]);
        this.f61619f.endTracks();
    }

    private void e(v vVar) {
        int i10;
        long jF = f(vVar);
        while (true) {
            if (vVar.bytesLeft() < 16) {
                break;
            }
            int littleEndianInt = vVar.readLittleEndianInt();
            int littleEndianInt2 = vVar.readLittleEndianInt();
            long littleEndianInt3 = ((long) vVar.readLittleEndianInt()) + jF;
            vVar.skipBytes(4);
            io.bidmachine.media3.extractor.avi.c cVarC = c(littleEndianInt);
            if (cVarC != null) {
                cVarC.appendIndexChunk(littleEndianInt3, (littleEndianInt2 & 16) == 16);
            }
        }
        for (io.bidmachine.media3.extractor.avi.c cVar : this.f61622i) {
            cVar.commitIndex();
        }
        this.f61629p = true;
        if (this.f61622i.length == 0) {
            this.f61619f.seekMap(new h.b(this.f61621h));
        } else {
            this.f61619f.seekMap(new C0852b(this.f61621h));
        }
    }

    private long f(v vVar) {
        if (vVar.bytesLeft() < 16) {
            return 0L;
        }
        int position = vVar.getPosition();
        vVar.skipBytes(8);
        long littleEndianInt = vVar.readLittleEndianInt();
        long j10 = this.f61626m;
        long j11 = littleEndianInt <= j10 ? j10 + 8 : 0L;
        vVar.setPosition(position);
        return j11;
    }

    private io.bidmachine.media3.extractor.avi.c g(ListChunk listChunk, int i10) {
        AviStreamHeaderChunk aviStreamHeaderChunk = (AviStreamHeaderChunk) listChunk.getChild(AviStreamHeaderChunk.class);
        StreamFormatChunk streamFormatChunk = (StreamFormatChunk) listChunk.getChild(StreamFormatChunk.class);
        if (aviStreamHeaderChunk == null) {
            Log.w("AviExtractor", "Missing Stream Header");
            return null;
        }
        if (streamFormatChunk == null) {
            Log.w("AviExtractor", "Missing Stream Format");
            return null;
        }
        long durationUs = aviStreamHeaderChunk.getDurationUs();
        Format format = streamFormatChunk.f61612a;
        Format.b bVarBuildUpon = format.buildUpon();
        bVarBuildUpon.setId(i10);
        int i11 = aviStreamHeaderChunk.f61608f;
        if (i11 != 0) {
            bVarBuildUpon.setMaxInputSize(i11);
        }
        StreamNameChunk streamNameChunk = (StreamNameChunk) listChunk.getChild(StreamNameChunk.class);
        if (streamNameChunk != null) {
            bVarBuildUpon.setLabel(streamNameChunk.f61613a);
        }
        int trackType = MimeTypes.getTrackType(format.f57309o);
        if (trackType != 1 && trackType != 2) {
            return null;
        }
        k kVarTrack = this.f61619f.track(i10, trackType);
        kVarTrack.format(bVarBuildUpon.build());
        kVarTrack.durationUs(durationUs);
        this.f61621h = Math.max(this.f61621h, durationUs);
        return new io.bidmachine.media3.extractor.avi.c(i10, aviStreamHeaderChunk, kVarTrack);
    }

    private int h(f fVar) throws IOException {
        if (fVar.getPosition() >= this.f61627n) {
            return -1;
        }
        io.bidmachine.media3.extractor.avi.c cVar = this.f61624k;
        if (cVar == null) {
            b(fVar);
            fVar.peekFully(this.f61614a.getData(), 0, 12);
            this.f61614a.setPosition(0);
            int littleEndianInt = this.f61614a.readLittleEndianInt();
            if (littleEndianInt == 1414744396) {
                this.f61614a.setPosition(8);
                fVar.skipFully(this.f61614a.readLittleEndianInt() != 1769369453 ? 8 : 12);
                fVar.resetPeekPosition();
                return 0;
            }
            int littleEndianInt2 = this.f61614a.readLittleEndianInt();
            if (littleEndianInt == 1263424842) {
                this.f61623j = fVar.getPosition() + ((long) littleEndianInt2) + 8;
                return 0;
            }
            fVar.skipFully(8);
            fVar.resetPeekPosition();
            io.bidmachine.media3.extractor.avi.c cVarC = c(littleEndianInt);
            if (cVarC == null) {
                this.f61623j = fVar.getPosition() + ((long) littleEndianInt2);
                return 0;
            }
            cVarC.onChunkStart(littleEndianInt2);
            this.f61624k = cVarC;
        } else if (cVar.onChunkData(fVar)) {
            this.f61624k = null;
        }
        return 0;
    }

    private boolean i(f fVar, n nVar) throws IOException {
        boolean z10;
        if (this.f61623j != -1) {
            long position = fVar.getPosition();
            long j10 = this.f61623j;
            if (j10 < position || j10 > PlaybackStateCompat.ACTION_SET_REPEAT_MODE + position) {
                nVar.f54617a = j10;
                z10 = true;
            } else {
                fVar.skipFully((int) (j10 - position));
                z10 = false;
            }
        } else {
            z10 = false;
        }
        this.f61623j = -1L;
        return z10;
    }

    @Override // e8.e
    public /* bridge */ /* synthetic */ List getSniffFailureDetails() {
        return super.getSniffFailureDetails();
    }

    @Override // e8.e
    public /* bridge */ /* synthetic */ e getUnderlyingImplementation() {
        return super.getUnderlyingImplementation();
    }

    @Override // e8.e
    public void init(g gVar) {
        this.f61618e = 0;
        if (this.f61616c) {
            gVar = new io.bidmachine.media3.extractor.text.c(gVar, this.f61617d);
        }
        this.f61619f = gVar;
        this.f61623j = -1L;
    }

    @Override // e8.e
    public int read(f fVar, n nVar) throws IOException {
        if (i(fVar, nVar)) {
            return 1;
        }
        switch (this.f61618e) {
            case 0:
                if (!sniff(fVar)) {
                    throw ParserException.createForMalformedContainer("AVI Header List not found", null);
                }
                fVar.skipFully(12);
                this.f61618e = 1;
                return 0;
            case 1:
                fVar.readFully(this.f61614a.getData(), 0, 12);
                this.f61614a.setPosition(0);
                this.f61615b.populateWithListHeaderFrom(this.f61614a);
                c cVar = this.f61615b;
                if (cVar.f61634c == 1819436136) {
                    this.f61625l = cVar.f61633b;
                    this.f61618e = 2;
                    return 0;
                }
                throw ParserException.createForMalformedContainer("hdrl expected, found: " + this.f61615b.f61634c, null);
            case 2:
                int i10 = this.f61625l - 4;
                v vVar = new v(i10);
                fVar.readFully(vVar.getData(), 0, i10);
                d(vVar);
                this.f61618e = 3;
                return 0;
            case 3:
                if (this.f61626m != -1) {
                    long position = fVar.getPosition();
                    long j10 = this.f61626m;
                    if (position != j10) {
                        this.f61623j = j10;
                        return 0;
                    }
                }
                fVar.peekFully(this.f61614a.getData(), 0, 12);
                fVar.resetPeekPosition();
                this.f61614a.setPosition(0);
                this.f61615b.populateFrom(this.f61614a);
                int littleEndianInt = this.f61614a.readLittleEndianInt();
                int i11 = this.f61615b.f61632a;
                if (i11 == 1179011410) {
                    fVar.skipFully(12);
                    return 0;
                }
                if (i11 != 1414744396 || littleEndianInt != 1769369453) {
                    this.f61623j = fVar.getPosition() + ((long) this.f61615b.f61633b) + 8;
                    return 0;
                }
                long position2 = fVar.getPosition();
                this.f61626m = position2;
                this.f61627n = position2 + ((long) this.f61615b.f61633b) + 8;
                if (!this.f61629p) {
                    if (((AviMainHeaderChunk) Assertions.checkNotNull(this.f61620g)).hasIndex()) {
                        this.f61618e = 4;
                        this.f61623j = this.f61627n;
                        return 0;
                    }
                    this.f61619f.seekMap(new h.b(this.f61621h));
                    this.f61629p = true;
                }
                this.f61623j = fVar.getPosition() + 12;
                this.f61618e = 6;
                return 0;
            case 4:
                fVar.readFully(this.f61614a.getData(), 0, 8);
                this.f61614a.setPosition(0);
                int littleEndianInt2 = this.f61614a.readLittleEndianInt();
                int littleEndianInt3 = this.f61614a.readLittleEndianInt();
                if (littleEndianInt2 == 829973609) {
                    this.f61618e = 5;
                    this.f61628o = littleEndianInt3;
                } else {
                    this.f61623j = fVar.getPosition() + ((long) littleEndianInt3);
                }
                return 0;
            case 5:
                v vVar2 = new v(this.f61628o);
                fVar.readFully(vVar2.getData(), 0, this.f61628o);
                e(vVar2);
                this.f61618e = 6;
                this.f61623j = this.f61626m;
                return 0;
            case 6:
                return h(fVar);
            default:
                throw new AssertionError();
        }
    }

    @Override // e8.e
    public void release() {
    }

    @Override // e8.e
    public void seek(long j10, long j11) {
        this.f61623j = -1L;
        this.f61624k = null;
        for (io.bidmachine.media3.extractor.avi.c cVar : this.f61622i) {
            cVar.seekToPosition(j10);
        }
        if (j10 != 0) {
            this.f61618e = 6;
        } else if (this.f61622i.length == 0) {
            this.f61618e = 0;
        } else {
            this.f61618e = 3;
        }
    }

    @Override // e8.e
    public boolean sniff(f fVar) throws IOException {
        fVar.peekFully(this.f61614a.getData(), 0, 12);
        this.f61614a.setPosition(0);
        if (this.f61614a.readLittleEndianInt() != 1179011410) {
            return false;
        }
        this.f61614a.skipBytes(4);
        return this.f61614a.readLittleEndianInt() == 541677121;
    }

    public b(int i10, SubtitleParser.a aVar) {
        this.f61617d = aVar;
        this.f61616c = (i10 & 1) == 0;
        this.f61614a = new v(12);
        this.f61615b = new c();
        this.f61619f = new m();
        this.f61622i = new io.bidmachine.media3.extractor.avi.c[0];
        this.f61626m = -1L;
        this.f61627n = -1L;
        this.f61625l = -1;
        this.f61621h = -9223372036854775807L;
    }
}
