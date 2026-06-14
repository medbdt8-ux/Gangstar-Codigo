package com.google.android.exoplayer2.extractor.avi;

import com.google.android.exoplayer2.extractor.g;
import com.google.android.exoplayer2.extractor.h;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import f3.d;
import java.io.IOException;
import java.util.Arrays;
import l2.o;

/* JADX INFO: loaded from: classes5.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final h f22025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f22026b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f22027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f22028d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f22029e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f22030f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f22031g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f22032h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f22033i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f22034j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long[] f22035k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int[] f22036l;

    public c(int i10, int i11, long j10, int i12, h hVar) {
        boolean z10 = true;
        if (i11 != 1 && i11 != 2) {
            z10 = false;
        }
        Assertions.checkArgument(z10);
        this.f22028d = j10;
        this.f22029e = i12;
        this.f22025a = hVar;
        this.f22026b = a(i10, i11 == 2 ? 1667497984 : 1651965952);
        this.f22027c = i11 == 2 ? a(i10, 1650720768) : -1;
        this.f22035k = new long[512];
        this.f22036l = new int[512];
    }

    private static int a(int i10, int i11) {
        return (((i10 % 10) + 48) << 8) | ((i10 / 10) + 48) | i11;
    }

    private long b(int i10) {
        return (this.f22028d * ((long) i10)) / ((long) this.f22029e);
    }

    private o c(int i10) {
        return new o(((long) this.f22036l[i10]) * getFrameDurationUs(), this.f22035k[i10]);
    }

    public void advanceCurrentChunk() {
        this.f22032h++;
    }

    public void appendKeyFrameToIndex(long j10) {
        if (this.f22034j == this.f22036l.length) {
            long[] jArr = this.f22035k;
            this.f22035k = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
            int[] iArr = this.f22036l;
            this.f22036l = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
        }
        long[] jArr2 = this.f22035k;
        int i10 = this.f22034j;
        jArr2[i10] = j10;
        this.f22036l[i10] = this.f22033i;
        this.f22034j = i10 + 1;
    }

    public void compactIndex() {
        this.f22035k = Arrays.copyOf(this.f22035k, this.f22034j);
        this.f22036l = Arrays.copyOf(this.f22036l, this.f22034j);
    }

    public long getCurrentChunkTimestampUs() {
        return b(this.f22032h);
    }

    public long getFrameDurationUs() {
        return b(1);
    }

    public g.a getSeekPoints(long j10) {
        int frameDurationUs = (int) (j10 / getFrameDurationUs());
        int iBinarySearchFloor = Util.binarySearchFloor(this.f22036l, frameDurationUs, true, true);
        if (this.f22036l[iBinarySearchFloor] == frameDurationUs) {
            return new g.a(c(iBinarySearchFloor));
        }
        o oVarC = c(iBinarySearchFloor);
        int i10 = iBinarySearchFloor + 1;
        return i10 < this.f22035k.length ? new g.a(oVarC, c(i10)) : new g.a(oVarC);
    }

    public boolean handlesChunkId(int i10) {
        return this.f22026b == i10 || this.f22027c == i10;
    }

    public void incrementIndexChunkCount() {
        this.f22033i++;
    }

    public boolean isAudio() {
        return (this.f22026b & 1651965952) == 1651965952;
    }

    public boolean isCurrentFrameAKeyFrame() {
        return Arrays.binarySearch(this.f22036l, this.f22032h) >= 0;
    }

    public boolean isVideo() {
        return (this.f22026b & 1667497984) == 1667497984;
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
    public boolean onChunkData(l2.g gVar) throws IOException {
        int i10 = this.f22031g;
        int iSampleData = i10 - this.f22025a.sampleData((d) gVar, i10, false);
        this.f22031g = iSampleData;
        boolean z10 = iSampleData == 0;
        if (z10) {
            if (this.f22030f > 0) {
                this.f22025a.sampleMetadata(getCurrentChunkTimestampUs(), isCurrentFrameAKeyFrame() ? 1 : 0, this.f22030f, 0, null);
            }
            advanceCurrentChunk();
        }
        return z10;
    }

    public void onChunkStart(int i10) {
        this.f22030f = i10;
        this.f22031g = i10;
    }

    public void seekToPosition(long j10) {
        if (this.f22034j == 0) {
            this.f22032h = 0;
        } else {
            this.f22032h = this.f22036l[Util.binarySearchFloor(this.f22035k, j10, true, true)];
        }
    }
}
