package s8;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MediaMetadata;
import io.bidmachine.media3.common.util.v;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class f extends s8.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f82517a;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f82518a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f82519b;

        private b(int i10, long j10) {
            this.f82518a = i10;
            this.f82519b = j10;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f82520a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f82521b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f82522c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f82523d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f82524e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final List f82525f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f82526g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final long f82527h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f82528i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f82529j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f82530k;

        private c(long j10, boolean z10, boolean z11, boolean z12, List list, long j11, boolean z13, long j12, int i10, int i11, int i12) {
            this.f82520a = j10;
            this.f82521b = z10;
            this.f82522c = z11;
            this.f82523d = z12;
            this.f82525f = Collections.unmodifiableList(list);
            this.f82524e = j11;
            this.f82526g = z13;
            this.f82527h = j12;
            this.f82528i = i10;
            this.f82529j = i11;
            this.f82530k = i12;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static c b(v vVar) {
            ArrayList arrayList;
            boolean z10;
            long j10;
            boolean z11;
            long j11;
            int i10;
            int i11;
            int unsignedByte;
            boolean z12;
            boolean z13;
            long unsignedInt;
            long unsignedInt2 = vVar.readUnsignedInt();
            boolean z14 = (vVar.readUnsignedByte() & 128) != 0;
            ArrayList arrayList2 = new ArrayList();
            if (z14) {
                arrayList = arrayList2;
                z10 = false;
                j10 = -9223372036854775807L;
                z11 = false;
                j11 = -9223372036854775807L;
                i10 = 0;
                i11 = 0;
                unsignedByte = 0;
                z12 = false;
            } else {
                int unsignedByte2 = vVar.readUnsignedByte();
                boolean z15 = (unsignedByte2 & 128) != 0;
                boolean z16 = (unsignedByte2 & 64) != 0;
                boolean z17 = (unsignedByte2 & 32) != 0;
                long unsignedInt3 = z16 ? vVar.readUnsignedInt() : -9223372036854775807L;
                if (!z16) {
                    int unsignedByte3 = vVar.readUnsignedByte();
                    ArrayList arrayList3 = new ArrayList(unsignedByte3);
                    for (int i12 = 0; i12 < unsignedByte3; i12++) {
                        arrayList3.add(new b(vVar.readUnsignedByte(), vVar.readUnsignedInt()));
                    }
                    arrayList2 = arrayList3;
                }
                if (z17) {
                    long unsignedByte4 = vVar.readUnsignedByte();
                    boolean z18 = (128 & unsignedByte4) != 0;
                    unsignedInt = ((((unsignedByte4 & 1) << 32) | vVar.readUnsignedInt()) * 1000) / 90;
                    z13 = z18;
                } else {
                    z13 = false;
                    unsignedInt = -9223372036854775807L;
                }
                int unsignedShort = vVar.readUnsignedShort();
                int unsignedByte5 = vVar.readUnsignedByte();
                z12 = z16;
                unsignedByte = vVar.readUnsignedByte();
                j11 = unsignedInt;
                arrayList = arrayList2;
                long j12 = unsignedInt3;
                i10 = unsignedShort;
                i11 = unsignedByte5;
                j10 = j12;
                boolean z19 = z15;
                z11 = z13;
                z10 = z19;
            }
            return new c(unsignedInt2, z14, z10, z12, arrayList, j10, z11, j11, i10, i11, unsignedByte);
        }
    }

    private f(List list) {
        this.f82517a = Collections.unmodifiableList(list);
    }

    static f a(v vVar) {
        int unsignedByte = vVar.readUnsignedByte();
        ArrayList arrayList = new ArrayList(unsignedByte);
        for (int i10 = 0; i10 < unsignedByte; i10++) {
            arrayList.add(c.b(vVar));
        }
        return new f(arrayList);
    }

    @Override // s8.b, io.bidmachine.media3.common.r.a
    @Nullable
    public /* bridge */ /* synthetic */ byte[] getWrappedMetadataBytes() {
        return super.getWrappedMetadataBytes();
    }

    @Override // s8.b, io.bidmachine.media3.common.r.a
    @Nullable
    public /* bridge */ /* synthetic */ Format getWrappedMetadataFormat() {
        return super.getWrappedMetadataFormat();
    }

    @Override // s8.b, io.bidmachine.media3.common.r.a
    public /* bridge */ /* synthetic */ void populateMediaMetadata(MediaMetadata.b bVar) {
        super.populateMediaMetadata(bVar);
    }
}
