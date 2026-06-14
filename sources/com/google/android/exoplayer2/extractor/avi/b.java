package com.google.android.exoplayer2.extractor.avi;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.media3.extractor.avi.AviExtractor;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.g;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.q;
import com.google.common.collect.z5;
import java.io.IOException;
import java.util.ArrayList;
import l2.e;
import l2.f;
import l2.h;
import l2.n;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f22008c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AviMainHeaderChunk f22010e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f22013h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.google.android.exoplayer2.extractor.avi.c f22014i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f22018m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f22019n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f22006a = new q(12);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f22007b = new c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private h f22009d = new e();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.google.android.exoplayer2.extractor.avi.c[] f22012g = new com.google.android.exoplayer2.extractor.avi.c[0];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f22016k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f22017l = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f22015j = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f22011f = -9223372036854775807L;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.extractor.avi.b$b, reason: collision with other inner class name */
    private class C0304b implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f22020a;

        public C0304b(long j10) {
            this.f22020a = j10;
        }

        @Override // com.google.android.exoplayer2.extractor.g
        public long getDurationUs() {
            return this.f22020a;
        }

        @Override // com.google.android.exoplayer2.extractor.g
        public g.a getSeekPoints(long j10) {
            g.a seekPoints = b.this.f22012g[0].getSeekPoints(j10);
            for (int i10 = 1; i10 < b.this.f22012g.length; i10++) {
                g.a seekPoints2 = b.this.f22012g[i10].getSeekPoints(j10);
                if (seekPoints2.f22096a.f79718b < seekPoints.f22096a.f79718b) {
                    seekPoints = seekPoints2;
                }
            }
            return seekPoints;
        }

        @Override // com.google.android.exoplayer2.extractor.g
        public boolean isSeekable() {
            return true;
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f22022a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f22023b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f22024c;

        private c() {
        }

        public void populateFrom(q qVar) {
            this.f22022a = qVar.readLittleEndianInt();
            this.f22023b = qVar.readLittleEndianInt();
            this.f22024c = 0;
        }

        public void populateWithListHeaderFrom(q qVar) throws ParserException {
            populateFrom(qVar);
            if (this.f22022a == 1414744396) {
                this.f22024c = qVar.readLittleEndianInt();
                return;
            }
            throw ParserException.createForMalformedContainer("LIST expected, found: " + this.f22022a, null);
        }
    }

    private static void b(l2.g gVar) throws IOException {
        if ((gVar.getPosition() & 1) == 1) {
            gVar.skipFully(1);
        }
    }

    private com.google.android.exoplayer2.extractor.avi.c c(int i10) {
        for (com.google.android.exoplayer2.extractor.avi.c cVar : this.f22012g) {
            if (cVar.handlesChunkId(i10)) {
                return cVar;
            }
        }
        return null;
    }

    private void d(q qVar) throws ParserException {
        ListChunk from = ListChunk.parseFrom(AviExtractor.FOURCC_hdrl, qVar);
        if (from.getType() != 1819436136) {
            throw ParserException.createForMalformedContainer("Unexpected header list type " + from.getType(), null);
        }
        AviMainHeaderChunk aviMainHeaderChunk = (AviMainHeaderChunk) from.getChild(AviMainHeaderChunk.class);
        if (aviMainHeaderChunk == null) {
            throw ParserException.createForMalformedContainer("AviHeader not found", null);
        }
        this.f22010e = aviMainHeaderChunk;
        this.f22011f = ((long) aviMainHeaderChunk.f21994c) * ((long) aviMainHeaderChunk.f21992a);
        ArrayList arrayList = new ArrayList();
        z5 it = from.f22002a.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            com.google.android.exoplayer2.extractor.avi.a aVar = (com.google.android.exoplayer2.extractor.avi.a) it.next();
            if (aVar.getType() == 1819440243) {
                int i11 = i10 + 1;
                com.google.android.exoplayer2.extractor.avi.c cVarG = g((ListChunk) aVar, i10);
                if (cVarG != null) {
                    arrayList.add(cVarG);
                }
                i10 = i11;
            }
        }
        this.f22012g = (com.google.android.exoplayer2.extractor.avi.c[]) arrayList.toArray(new com.google.android.exoplayer2.extractor.avi.c[0]);
        this.f22009d.endTracks();
    }

    private void e(q qVar) {
        long jF = f(qVar);
        while (qVar.bytesLeft() >= 16) {
            int littleEndianInt = qVar.readLittleEndianInt();
            int littleEndianInt2 = qVar.readLittleEndianInt();
            long littleEndianInt3 = ((long) qVar.readLittleEndianInt()) + jF;
            qVar.readLittleEndianInt();
            com.google.android.exoplayer2.extractor.avi.c cVarC = c(littleEndianInt);
            if (cVarC != null) {
                if ((littleEndianInt2 & 16) == 16) {
                    cVarC.appendKeyFrameToIndex(littleEndianInt3);
                }
                cVarC.incrementIndexChunkCount();
            }
        }
        for (com.google.android.exoplayer2.extractor.avi.c cVar : this.f22012g) {
            cVar.compactIndex();
        }
        this.f22019n = true;
        this.f22009d.seekMap(new C0304b(this.f22011f));
    }

    private long f(q qVar) {
        if (qVar.bytesLeft() < 16) {
            return 0L;
        }
        int position = qVar.getPosition();
        qVar.skipBytes(8);
        long littleEndianInt = qVar.readLittleEndianInt();
        long j10 = this.f22016k;
        long j11 = littleEndianInt <= j10 ? j10 + 8 : 0L;
        qVar.setPosition(position);
        return j11;
    }

    private com.google.android.exoplayer2.extractor.avi.c g(ListChunk listChunk, int i10) {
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
        Format format = streamFormatChunk.f22004a;
        Format.b bVarBuildUpon = format.buildUpon();
        bVarBuildUpon.setId(i10);
        int i11 = aviStreamHeaderChunk.f22001f;
        if (i11 != 0) {
            bVarBuildUpon.setMaxInputSize(i11);
        }
        StreamNameChunk streamNameChunk = (StreamNameChunk) listChunk.getChild(StreamNameChunk.class);
        if (streamNameChunk != null) {
            bVarBuildUpon.setLabel(streamNameChunk.f22005a);
        }
        int trackType = MimeTypes.getTrackType(format.f21098m);
        if (trackType != 1 && trackType != 2) {
            return null;
        }
        com.google.android.exoplayer2.extractor.h hVarTrack = this.f22009d.track(i10, trackType);
        hVarTrack.format(bVarBuildUpon.build());
        com.google.android.exoplayer2.extractor.avi.c cVar = new com.google.android.exoplayer2.extractor.avi.c(i10, trackType, durationUs, aviStreamHeaderChunk.f22000e, hVarTrack);
        this.f22011f = durationUs;
        return cVar;
    }

    private int h(l2.g gVar) throws IOException {
        if (gVar.getPosition() >= this.f22017l) {
            return -1;
        }
        com.google.android.exoplayer2.extractor.avi.c cVar = this.f22014i;
        if (cVar == null) {
            b(gVar);
            gVar.peekFully(this.f22006a.getData(), 0, 12);
            this.f22006a.setPosition(0);
            int littleEndianInt = this.f22006a.readLittleEndianInt();
            if (littleEndianInt == 1414744396) {
                this.f22006a.setPosition(8);
                gVar.skipFully(this.f22006a.readLittleEndianInt() != 1769369453 ? 8 : 12);
                gVar.resetPeekPosition();
                return 0;
            }
            int littleEndianInt2 = this.f22006a.readLittleEndianInt();
            if (littleEndianInt == 1263424842) {
                this.f22013h = gVar.getPosition() + ((long) littleEndianInt2) + 8;
                return 0;
            }
            gVar.skipFully(8);
            gVar.resetPeekPosition();
            com.google.android.exoplayer2.extractor.avi.c cVarC = c(littleEndianInt);
            if (cVarC == null) {
                this.f22013h = gVar.getPosition() + ((long) littleEndianInt2);
                return 0;
            }
            cVarC.onChunkStart(littleEndianInt2);
            this.f22014i = cVarC;
        } else if (cVar.onChunkData(gVar)) {
            this.f22014i = null;
        }
        return 0;
    }

    private boolean i(l2.g gVar, n nVar) throws IOException {
        boolean z10;
        if (this.f22013h != -1) {
            long position = gVar.getPosition();
            long j10 = this.f22013h;
            if (j10 < position || j10 > PlaybackStateCompat.ACTION_SET_REPEAT_MODE + position) {
                nVar.f79715a = j10;
                z10 = true;
            } else {
                gVar.skipFully((int) (j10 - position));
                z10 = false;
            }
        } else {
            z10 = false;
        }
        this.f22013h = -1L;
        return z10;
    }

    @Override // l2.f
    public void init(h hVar) {
        this.f22008c = 0;
        this.f22009d = hVar;
        this.f22013h = -1L;
    }

    @Override // l2.f
    public int read(l2.g gVar, n nVar) throws IOException {
        if (i(gVar, nVar)) {
            return 1;
        }
        switch (this.f22008c) {
            case 0:
                if (!sniff(gVar)) {
                    throw ParserException.createForMalformedContainer("AVI Header List not found", null);
                }
                gVar.skipFully(12);
                this.f22008c = 1;
                return 0;
            case 1:
                gVar.readFully(this.f22006a.getData(), 0, 12);
                this.f22006a.setPosition(0);
                this.f22007b.populateWithListHeaderFrom(this.f22006a);
                c cVar = this.f22007b;
                if (cVar.f22024c == 1819436136) {
                    this.f22015j = cVar.f22023b;
                    this.f22008c = 2;
                    return 0;
                }
                throw ParserException.createForMalformedContainer("hdrl expected, found: " + this.f22007b.f22024c, null);
            case 2:
                int i10 = this.f22015j - 4;
                q qVar = new q(i10);
                gVar.readFully(qVar.getData(), 0, i10);
                d(qVar);
                this.f22008c = 3;
                return 0;
            case 3:
                if (this.f22016k != -1) {
                    long position = gVar.getPosition();
                    long j10 = this.f22016k;
                    if (position != j10) {
                        this.f22013h = j10;
                        return 0;
                    }
                }
                gVar.peekFully(this.f22006a.getData(), 0, 12);
                gVar.resetPeekPosition();
                this.f22006a.setPosition(0);
                this.f22007b.populateFrom(this.f22006a);
                int littleEndianInt = this.f22006a.readLittleEndianInt();
                int i11 = this.f22007b.f22022a;
                if (i11 == 1179011410) {
                    gVar.skipFully(12);
                    return 0;
                }
                if (i11 != 1414744396 || littleEndianInt != 1769369453) {
                    this.f22013h = gVar.getPosition() + ((long) this.f22007b.f22023b) + 8;
                    return 0;
                }
                long position2 = gVar.getPosition();
                this.f22016k = position2;
                this.f22017l = position2 + ((long) this.f22007b.f22023b) + 8;
                if (!this.f22019n) {
                    if (((AviMainHeaderChunk) Assertions.checkNotNull(this.f22010e)).hasIndex()) {
                        this.f22008c = 4;
                        this.f22013h = this.f22017l;
                        return 0;
                    }
                    this.f22009d.seekMap(new g.b(this.f22011f));
                    this.f22019n = true;
                }
                this.f22013h = gVar.getPosition() + 12;
                this.f22008c = 6;
                return 0;
            case 4:
                gVar.readFully(this.f22006a.getData(), 0, 8);
                this.f22006a.setPosition(0);
                int littleEndianInt2 = this.f22006a.readLittleEndianInt();
                int littleEndianInt3 = this.f22006a.readLittleEndianInt();
                if (littleEndianInt2 == 829973609) {
                    this.f22008c = 5;
                    this.f22018m = littleEndianInt3;
                } else {
                    this.f22013h = gVar.getPosition() + ((long) littleEndianInt3);
                }
                return 0;
            case 5:
                q qVar2 = new q(this.f22018m);
                gVar.readFully(qVar2.getData(), 0, this.f22018m);
                e(qVar2);
                this.f22008c = 6;
                this.f22013h = this.f22016k;
                return 0;
            case 6:
                return h(gVar);
            default:
                throw new AssertionError();
        }
    }

    @Override // l2.f
    public void release() {
    }

    @Override // l2.f
    public void seek(long j10, long j11) {
        this.f22013h = -1L;
        this.f22014i = null;
        for (com.google.android.exoplayer2.extractor.avi.c cVar : this.f22012g) {
            cVar.seekToPosition(j10);
        }
        if (j10 != 0) {
            this.f22008c = 6;
        } else if (this.f22012g.length == 0) {
            this.f22008c = 0;
        } else {
            this.f22008c = 3;
        }
    }

    @Override // l2.f
    public boolean sniff(l2.g gVar) throws IOException {
        gVar.peekFully(this.f22006a.getData(), 0, 12);
        this.f22006a.setPosition(0);
        if (this.f22006a.readLittleEndianInt() != 1179011410) {
            return false;
        }
        this.f22006a.skipBytes(4);
        return this.f22006a.readLittleEndianInt() == 541677121;
    }
}
