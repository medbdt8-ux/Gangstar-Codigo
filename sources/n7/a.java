package n7;

import androidx.annotation.Nullable;
import com.google.common.base.Joiner;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MediaMetadata;
import io.bidmachine.media3.common.r;
import io.bidmachine.media3.common.util.Assertions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements r.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f79999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f80000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f80001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f80002d;

    public a(String str, byte[] bArr, int i10) {
        this(str, bArr, 0, i10);
    }

    private static String a(List list) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("track types = ");
        Joiner.on(',').appendTo(sb2, (Iterable<? extends Object>) list);
        return sb2.toString();
    }

    private static void b(String str, byte[] bArr, int i10) {
        boolean z10;
        byte b10;
        str.hashCode();
        switch (str) {
            case "com.android.capture.fps":
                if (i10 == 23 && bArr.length == 4) {
                    z10 = true;
                }
                Assertions.checkArgument(z10);
                break;
            case "auxiliary.tracks.interleaved":
                if (i10 == 75 && bArr.length == 1 && ((b10 = bArr[0]) == 0 || b10 == 1)) {
                    z10 = true;
                }
                Assertions.checkArgument(z10);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                if (i10 == 78 && bArr.length == 8) {
                    z10 = true;
                }
                Assertions.checkArgument(z10);
                break;
            case "auxiliary.tracks.map":
                Assertions.checkArgument(i10 == 0);
                break;
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return this.f79999a.equals(aVar.f79999a) && Arrays.equals(this.f80000b, aVar.f80000b) && this.f80001c == aVar.f80001c && this.f80002d == aVar.f80002d;
    }

    public List<Integer> getAuxiliaryTrackTypesFromMap() {
        Assertions.checkState(this.f79999a.equals("auxiliary.tracks.map"), "Metadata is not an auxiliary tracks map");
        byte b10 = this.f80000b[1];
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < b10; i10++) {
            arrayList.add(Integer.valueOf(this.f80000b[i10 + 2]));
        }
        return arrayList;
    }

    @Override // io.bidmachine.media3.common.r.a
    @Nullable
    public /* bridge */ /* synthetic */ byte[] getWrappedMetadataBytes() {
        return super.getWrappedMetadataBytes();
    }

    @Override // io.bidmachine.media3.common.r.a
    @Nullable
    public /* bridge */ /* synthetic */ Format getWrappedMetadataFormat() {
        return super.getWrappedMetadataFormat();
    }

    public int hashCode() {
        return ((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f79999a.hashCode()) * 31) + Arrays.hashCode(this.f80000b)) * 31) + this.f80001c) * 31) + this.f80002d;
    }

    @Override // io.bidmachine.media3.common.r.a
    public /* bridge */ /* synthetic */ void populateMediaMetadata(MediaMetadata.b bVar) {
        super.populateMediaMetadata(bVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            r3 = this;
            int r0 = r3.f80002d
            if (r0 == 0) goto L57
            r1 = 1
            if (r0 == r1) goto L50
            r1 = 23
            if (r0 == r1) goto L41
            r1 = 67
            if (r0 == r1) goto L36
            r1 = 75
            if (r0 == r1) goto L28
            r1 = 78
            if (r0 == r1) goto L18
            goto L6a
        L18:
            io.bidmachine.media3.common.util.v r0 = new io.bidmachine.media3.common.util.v
            byte[] r1 = r3.f80000b
            r0.<init>(r1)
            long r0 = r0.readUnsignedLongToLong()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            goto L70
        L28:
            byte[] r0 = r3.f80000b
            r1 = 0
            r0 = r0[r1]
            int r0 = com.google.android.gms.internal.ads.j.a(r0)
            java.lang.String r0 = java.lang.String.valueOf(r0)
            goto L70
        L36:
            byte[] r0 = r3.f80000b
            int r0 = com.google.common.primitives.Ints.fromByteArray(r0)
            java.lang.String r0 = java.lang.String.valueOf(r0)
            goto L70
        L41:
            byte[] r0 = r3.f80000b
            int r0 = com.google.common.primitives.Ints.fromByteArray(r0)
            float r0 = java.lang.Float.intBitsToFloat(r0)
            java.lang.String r0 = java.lang.String.valueOf(r0)
            goto L70
        L50:
            byte[] r0 = r3.f80000b
            java.lang.String r0 = io.bidmachine.media3.common.util.Util.fromUtf8Bytes(r0)
            goto L70
        L57:
            java.lang.String r0 = r3.f79999a
            java.lang.String r1 = "auxiliary.tracks.map"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L6a
            java.util.List r0 = r3.getAuxiliaryTrackTypesFromMap()
            java.lang.String r0 = a(r0)
            goto L70
        L6a:
            byte[] r0 = r3.f80000b
            java.lang.String r0 = io.bidmachine.media3.common.util.Util.toHexString(r0)
        L70:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "mdta: key="
            r1.append(r2)
            java.lang.String r2 = r3.f79999a
            r1.append(r2)
            java.lang.String r2 = ", value="
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: n7.a.toString():java.lang.String");
    }

    public a(String str, byte[] bArr, int i10, int i11) {
        b(str, bArr, i11);
        this.f79999a = str;
        this.f80000b = bArr;
        this.f80001c = i10;
        this.f80002d = i11;
    }
}
