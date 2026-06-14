package io.bidmachine.media3.extractor.avi;

import e8.f;
import e8.o;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.extractor.h;
import io.bidmachine.media3.extractor.k;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AviStreamHeaderChunk f61635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f61636b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f61637c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f61638d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f61639e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f61640f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f61641g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f61642h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f61643i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f61644j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f61645k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f61646l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long[] f61647m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int[] f61648n;

    public c(int i10, AviStreamHeaderChunk aviStreamHeaderChunk, k kVar) {
        this.f61635a = aviStreamHeaderChunk;
        int trackType = aviStreamHeaderChunk.getTrackType();
        boolean z10 = true;
        if (trackType != 1 && trackType != 2) {
            z10 = false;
        }
        Assertions.checkArgument(z10);
        this.f61637c = a(i10, trackType == 2 ? 1667497984 : 1651965952);
        this.f61639e = aviStreamHeaderChunk.getDurationUs();
        this.f61636b = kVar;
        this.f61638d = trackType == 2 ? a(i10, 1650720768) : -1;
        this.f61646l = -1L;
        this.f61647m = new long[512];
        this.f61648n = new int[512];
        this.f61640f = aviStreamHeaderChunk.f61607e;
    }

    private static int a(int i10, int i11) {
        return (((i10 % 10) + 48) << 8) | ((i10 / 10) + 48) | i11;
    }

    private long b(int i10) {
        return (this.f61639e * ((long) i10)) / ((long) this.f61640f);
    }

    private o c(int i10) {
        return new o(((long) this.f61648n[i10]) * getFrameDurationUs(), this.f61647m[i10]);
    }

    public void advanceCurrentChunk() {
        this.f61643i++;
    }

    public void appendIndexChunk(long j10, boolean z10) {
        if (this.f61646l == -1) {
            this.f61646l = j10;
        }
        if (z10) {
            if (this.f61645k == this.f61648n.length) {
                long[] jArr = this.f61647m;
                this.f61647m = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                int[] iArr = this.f61648n;
                this.f61648n = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
            }
            long[] jArr2 = this.f61647m;
            int i10 = this.f61645k;
            jArr2[i10] = j10;
            this.f61648n[i10] = this.f61644j;
            this.f61645k = i10 + 1;
        }
        this.f61644j++;
    }

    public void commitIndex() {
        int i10;
        this.f61647m = Arrays.copyOf(this.f61647m, this.f61645k);
        this.f61648n = Arrays.copyOf(this.f61648n, this.f61645k);
        if (!isAudio() || this.f61635a.f61609g == 0 || (i10 = this.f61645k) <= 0) {
            return;
        }
        this.f61640f = i10;
    }

    public long getCurrentChunkTimestampUs() {
        return b(this.f61643i);
    }

    public long getFrameDurationUs() {
        return b(1);
    }

    public h.a getSeekPoints(long j10) {
        if (this.f61645k == 0) {
            return new h.a(new o(0L, this.f61646l));
        }
        int frameDurationUs = (int) (j10 / getFrameDurationUs());
        int iBinarySearchFloor = Util.binarySearchFloor(this.f61648n, frameDurationUs, true, true);
        if (this.f61648n[iBinarySearchFloor] == frameDurationUs) {
            return new h.a(c(iBinarySearchFloor));
        }
        o oVarC = c(iBinarySearchFloor);
        int i10 = iBinarySearchFloor + 1;
        return i10 < this.f61647m.length ? new h.a(oVarC, c(i10)) : new h.a(oVarC);
    }

    public boolean handlesChunkId(int i10) {
        return this.f61637c == i10 || this.f61638d == i10;
    }

    public boolean isAudio() {
        return (this.f61637c & 1651965952) == 1651965952;
    }

    public boolean isCurrentFrameAKeyFrame() {
        return Arrays.binarySearch(this.f61648n, this.f61643i) >= 0;
    }

    public boolean isVideo() {
        return (this.f61637c & 1667497984) == 1667497984;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public boolean onChunkData(f fVar) throws IOException {
        int i10 = this.f61642h;
        int iSampleData = i10 - this.f61636b.sampleData((io.bidmachine.media3.common.f) fVar, i10, false);
        this.f61642h = iSampleData;
        boolean z10 = iSampleData == 0;
        if (z10) {
            if (this.f61641g > 0) {
                this.f61636b.sampleMetadata(getCurrentChunkTimestampUs(), isCurrentFrameAKeyFrame() ? 1 : 0, this.f61641g, 0, null);
            }
            advanceCurrentChunk();
        }
        return z10;
    }

    public void onChunkStart(int i10) {
        this.f61641g = i10;
        this.f61642h = i10;
    }

    public void seekToPosition(long j10) {
        if (this.f61645k == 0) {
            this.f61643i = 0;
        } else {
            this.f61643i = this.f61648n[Util.binarySearchFloor(this.f61647m, j10, true, true)];
        }
    }
}
