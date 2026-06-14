package okio;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class w {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f81231h = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f81232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f81233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f81234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f81235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f81236e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public w f81237f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public w f81238g;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    public w() {
        this.f81232a = new byte[8192];
        this.f81236e = true;
        this.f81235d = false;
    }

    public final void compact() {
        int i10;
        w wVar = this.f81238g;
        if (wVar == this) {
            throw new IllegalStateException("cannot compact");
        }
        Intrinsics.checkNotNull(wVar);
        if (wVar.f81236e) {
            int i11 = this.f81234c - this.f81233b;
            w wVar2 = this.f81238g;
            Intrinsics.checkNotNull(wVar2);
            int i12 = 8192 - wVar2.f81234c;
            w wVar3 = this.f81238g;
            Intrinsics.checkNotNull(wVar3);
            if (wVar3.f81235d) {
                i10 = 0;
            } else {
                w wVar4 = this.f81238g;
                Intrinsics.checkNotNull(wVar4);
                i10 = wVar4.f81233b;
            }
            if (i11 > i12 + i10) {
                return;
            }
            w wVar5 = this.f81238g;
            Intrinsics.checkNotNull(wVar5);
            writeTo(wVar5, i11);
            pop();
            SegmentPool.recycle(this);
        }
    }

    @Nullable
    public final w pop() {
        w wVar = this.f81237f;
        if (wVar == this) {
            wVar = null;
        }
        w wVar2 = this.f81238g;
        Intrinsics.checkNotNull(wVar2);
        wVar2.f81237f = this.f81237f;
        w wVar3 = this.f81237f;
        Intrinsics.checkNotNull(wVar3);
        wVar3.f81238g = this.f81238g;
        this.f81237f = null;
        this.f81238g = null;
        return wVar;
    }

    @NotNull
    public final w push(@NotNull w segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        segment.f81238g = this;
        segment.f81237f = this.f81237f;
        w wVar = this.f81237f;
        Intrinsics.checkNotNull(wVar);
        wVar.f81238g = segment;
        this.f81237f = segment;
        return segment;
    }

    @NotNull
    public final w sharedCopy() {
        this.f81235d = true;
        return new w(this.f81232a, this.f81233b, this.f81234c, true, false);
    }

    @NotNull
    public final w split(int i10) {
        w wVarTake;
        if (i10 <= 0 || i10 > this.f81234c - this.f81233b) {
            throw new IllegalArgumentException("byteCount out of range");
        }
        if (i10 >= 1024) {
            wVarTake = sharedCopy();
        } else {
            wVarTake = SegmentPool.take();
            byte[] bArr = this.f81232a;
            byte[] bArr2 = wVarTake.f81232a;
            int i11 = this.f81233b;
            kotlin.collections.n.copyInto$default(bArr, bArr2, 0, i11, i11 + i10, 2, (Object) null);
        }
        wVarTake.f81234c = wVarTake.f81233b + i10;
        this.f81233b += i10;
        w wVar = this.f81238g;
        Intrinsics.checkNotNull(wVar);
        wVar.push(wVarTake);
        return wVarTake;
    }

    @NotNull
    public final w unsharedCopy() {
        byte[] bArr = this.f81232a;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return new w(bArrCopyOf, this.f81233b, this.f81234c, false, true);
    }

    public final void writeTo(@NotNull w sink, int i10) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (!sink.f81236e) {
            throw new IllegalStateException("only owner can write");
        }
        int i11 = sink.f81234c;
        if (i11 + i10 > 8192) {
            if (sink.f81235d) {
                throw new IllegalArgumentException();
            }
            int i12 = sink.f81233b;
            if ((i11 + i10) - i12 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = sink.f81232a;
            kotlin.collections.n.copyInto$default(bArr, bArr, 0, i12, i11, 2, (Object) null);
            sink.f81234c -= sink.f81233b;
            sink.f81233b = 0;
        }
        byte[] bArr2 = this.f81232a;
        byte[] bArr3 = sink.f81232a;
        int i13 = sink.f81234c;
        int i14 = this.f81233b;
        kotlin.collections.n.copyInto(bArr2, bArr3, i13, i14, i14 + i10);
        sink.f81234c += i10;
        this.f81233b += i10;
    }

    public w(@NotNull byte[] data, int i10, int i11, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.f81232a = data;
        this.f81233b = i10;
        this.f81234c = i11;
        this.f81235d = z10;
        this.f81236e = z11;
    }
}
