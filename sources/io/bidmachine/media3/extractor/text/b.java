package io.bidmachine.media3.extractor.text;

import androidx.annotation.Nullable;
import com.google.common.primitives.Ints;
import e8.f;
import e8.g;
import e8.n;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.h;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.extractor.k;
import io.bidmachine.media3.extractor.text.SubtitleParser;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class b implements e8.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SubtitleParser f62170a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Format f62172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f62173d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private k f62176g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f62177h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f62178i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long[] f62179j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f62180k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v8.c f62171b = new v8.c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f62175f = Util.f58031f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final v f62174e = new v();

    /* JADX INFO: renamed from: io.bidmachine.media3.extractor.text.b$b, reason: collision with other inner class name */
    private static class C0856b implements Comparable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f62181a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f62182b;

        private C0856b(long j10, byte[] bArr) {
            this.f62181a = j10;
            this.f62182b = bArr;
        }

        @Override // java.lang.Comparable
        public int compareTo(C0856b c0856b) {
            return Long.compare(this.f62181a, c0856b.f62181a);
        }
    }

    public b(SubtitleParser subtitleParser, @Nullable Format format) {
        this.f62170a = subtitleParser;
        this.f62172c = format != null ? format.buildUpon().setSampleMimeType("application/x-media3-cues").setCodecs(format.f57309o).setCueReplacementBehavior(subtitleParser.getCueReplacementBehavior()).build() : null;
        this.f62173d = new ArrayList();
        this.f62178i = 0;
        this.f62179j = Util.f58032g;
        this.f62180k = -9223372036854775807L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(v8.d dVar) {
        C0856b c0856b = new C0856b(dVar.f82869b, this.f62171b.encode(dVar.f82868a, dVar.f82870c));
        this.f62173d.add(c0856b);
        long j10 = this.f62180k;
        if (j10 == -9223372036854775807L || dVar.f82869b >= j10) {
            g(c0856b);
        }
    }

    private void c() throws ParserException {
        try {
            long j10 = this.f62180k;
            this.f62170a.parse(this.f62175f, 0, this.f62177h, j10 != -9223372036854775807L ? SubtitleParser.OutputOptions.cuesAfterThenRemainingCuesBefore(j10) : SubtitleParser.OutputOptions.allCues(), new h() { // from class: v8.j
                @Override // io.bidmachine.media3.common.util.h
                public final void accept(Object obj) {
                    this.f82877a.b((d) obj);
                }
            });
            Collections.sort(this.f62173d);
            this.f62179j = new long[this.f62173d.size()];
            for (int i10 = 0; i10 < this.f62173d.size(); i10++) {
                this.f62179j[i10] = ((C0856b) this.f62173d.get(i10)).f62181a;
            }
            this.f62175f = Util.f58031f;
        } catch (RuntimeException e10) {
            throw ParserException.createForMalformedContainer("SubtitleParser failed.", e10);
        }
    }

    private boolean d(f fVar) throws IOException {
        byte[] bArr = this.f62175f;
        if (bArr.length == this.f62177h) {
            this.f62175f = Arrays.copyOf(bArr, bArr.length + 1024);
        }
        byte[] bArr2 = this.f62175f;
        int i10 = this.f62177h;
        int i11 = fVar.read(bArr2, i10, bArr2.length - i10);
        if (i11 != -1) {
            this.f62177h += i11;
        }
        long length = fVar.getLength();
        return (length != -1 && ((long) this.f62177h) == length) || i11 == -1;
    }

    private boolean e(f fVar) {
        return fVar.skip((fVar.getLength() > (-1L) ? 1 : (fVar.getLength() == (-1L) ? 0 : -1)) != 0 ? Ints.checkedCast(fVar.getLength()) : 1024) == -1;
    }

    private void f() {
        long j10 = this.f62180k;
        for (int iBinarySearchFloor = j10 == -9223372036854775807L ? 0 : Util.binarySearchFloor(this.f62179j, j10, true, true); iBinarySearchFloor < this.f62173d.size(); iBinarySearchFloor++) {
            g((C0856b) this.f62173d.get(iBinarySearchFloor));
        }
    }

    private void g(C0856b c0856b) {
        Assertions.checkStateNotNull(this.f62176g);
        int length = c0856b.f62182b.length;
        this.f62174e.reset(c0856b.f62182b);
        this.f62176g.sampleData(this.f62174e, length);
        this.f62176g.sampleMetadata(c0856b.f62181a, 1, length, 0, null);
    }

    @Override // e8.e
    public /* bridge */ /* synthetic */ List getSniffFailureDetails() {
        return super.getSniffFailureDetails();
    }

    @Override // e8.e
    public /* bridge */ /* synthetic */ e8.e getUnderlyingImplementation() {
        return super.getUnderlyingImplementation();
    }

    @Override // e8.e
    public void init(g gVar) {
        Assertions.checkState(this.f62178i == 0);
        k kVarTrack = gVar.track(0, 3);
        this.f62176g = kVarTrack;
        Format format = this.f62172c;
        if (format != null) {
            kVarTrack.format(format);
            gVar.endTracks();
            gVar.seekMap(new io.bidmachine.media3.extractor.g(new long[]{0}, new long[]{0}, -9223372036854775807L));
        }
        this.f62178i = 1;
    }

    @Override // e8.e
    public int read(f fVar, n nVar) throws IOException {
        int i10 = this.f62178i;
        Assertions.checkState((i10 == 0 || i10 == 5) ? false : true);
        if (this.f62178i == 1) {
            int iCheckedCast = fVar.getLength() != -1 ? Ints.checkedCast(fVar.getLength()) : 1024;
            if (iCheckedCast > this.f62175f.length) {
                this.f62175f = new byte[iCheckedCast];
            }
            this.f62177h = 0;
            this.f62178i = 2;
        }
        if (this.f62178i == 2 && d(fVar)) {
            c();
            this.f62178i = 4;
        }
        if (this.f62178i == 3 && e(fVar)) {
            f();
            this.f62178i = 4;
        }
        return this.f62178i == 4 ? -1 : 0;
    }

    @Override // e8.e
    public void release() {
        if (this.f62178i == 5) {
            return;
        }
        this.f62170a.reset();
        this.f62178i = 5;
    }

    @Override // e8.e
    public void seek(long j10, long j11) {
        int i10 = this.f62178i;
        Assertions.checkState((i10 == 0 || i10 == 5) ? false : true);
        this.f62180k = j11;
        if (this.f62178i == 2) {
            this.f62178i = 1;
        }
        if (this.f62178i == 4) {
            this.f62178i = 3;
        }
    }

    @Override // e8.e
    public boolean sniff(f fVar) throws IOException {
        return true;
    }
}
