package ld;

import androidx.compose.material.MenuKt;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import java.io.IOException;
import kotlin.collections.n;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f79849c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f79847a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f79848b = {8184, 8388568, 268435426, 268435427, 268435428, 268435429, 268435430, 268435431, 268435432, 16777194, 1073741820, 268435433, 268435434, 1073741821, 268435435, 268435436, 268435437, 268435438, 268435439, 268435440, 268435441, 268435442, 1073741822, 268435443, 268435444, 268435445, 268435446, 268435447, 268435448, 268435449, 268435450, 268435451, 20, 1016, 1017, 4090, 8185, 21, 248, 2042, 1018, 1019, 249, 2043, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, 22, 23, 24, 0, 1, 2, 25, 26, 27, 28, 29, 30, 31, 92, 251, 32764, 32, 4091, 1020, 8186, 33, 93, 94, 95, 96, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE, 108, 109, 110, 111, 112, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE, 252, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE, 253, 8187, 524272, 8188, 16380, 34, 32765, 3, 35, 4, 36, 5, 37, 38, 39, 6, 116, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE, 40, 41, 42, 7, 43, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, 44, 8, 9, 45, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, MenuKt.InTransitionDuration, Sdk.SDKError.Reason.TPAT_ERROR_VALUE, Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, 32766, 2044, 16381, 8189, 268435452, 1048550, 4194258, 1048551, 1048552, 4194259, 4194260, 4194261, 8388569, 4194262, 8388570, 8388571, 8388572, 8388573, 8388574, 16777195, 8388575, 16777196, 16777197, 4194263, 8388576, 16777198, 8388577, 8388578, 8388579, 8388580, 2097116, 4194264, 8388581, 4194265, 8388582, 8388583, 16777199, 4194266, 2097117, 1048553, 4194267, 4194268, 8388584, 8388585, 2097118, 8388586, 4194269, 4194270, 16777200, 2097119, 4194271, 8388587, 8388588, 2097120, 2097121, 4194272, 2097122, 8388589, 4194273, 8388590, 8388591, 1048554, 4194274, 4194275, 4194276, 8388592, 4194277, 4194278, 8388593, 67108832, 67108833, 1048555, 524273, 4194279, 8388594, 4194280, 33554412, 67108834, 67108835, 67108836, 134217694, 134217695, 67108837, 16777201, 33554413, 524274, 2097123, 67108838, 134217696, 134217697, 67108839, 134217698, 16777202, 2097124, 2097125, 67108840, 67108841, 268435453, 134217699, 134217700, 134217701, 1048556, 16777203, 1048557, 2097126, 4194281, 2097127, 2097128, 8388595, 4194282, 4194283, 33554414, 33554415, 16777204, 16777205, 67108842, 8388596, 67108843, 134217702, 67108844, 67108845, 134217703, 134217704, 134217705, 134217706, 134217707, 268435454, 134217708, 134217709, 134217710, 134217711, 134217712, 67108846};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final a f79850d = new a();

    static {
        byte[] bArr = {13, 23, 28, 28, 28, 28, 28, 28, 28, 24, 30, 28, 28, 30, 28, 28, 28, 28, 28, 28, 28, 28, 30, 28, 28, 28, 28, 28, 28, 28, 28, 28, 6, 10, 10, 12, 13, 6, 8, 11, 10, 10, 8, 11, 8, 6, 6, 6, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 7, 8, 15, 6, 12, 10, 13, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 7, 8, 13, 19, 13, 14, 6, 15, 5, 6, 5, 6, 5, 6, 6, 6, 5, 7, 7, 6, 6, 6, 5, 6, 7, 6, 5, 5, 6, 7, 7, 7, 7, 7, 15, 11, 14, 13, 28, 20, 22, 20, 20, 22, 22, 22, 23, 22, 23, 23, 23, 23, 23, 24, 23, 24, 24, 22, 23, 24, 23, 23, 23, 23, 21, 22, 23, 22, 23, 23, 24, 22, 21, 20, 22, 22, 23, 23, 21, 23, 22, 22, 24, 21, 22, 23, 23, 21, 21, 22, 21, 23, 22, 23, 23, 20, 22, 22, 22, 23, 22, 22, 23, 26, 26, 20, 19, 22, 23, 22, 25, 26, 26, 26, 27, 27, 26, 24, 25, 19, 21, 26, 27, 27, 26, 27, 24, 21, 21, 26, 26, 28, 27, 27, 27, 20, 24, 20, 21, 22, 21, 21, 23, 22, 22, 25, 25, 24, 24, 26, 23, 26, 27, 26, 26, 27, 27, 27, 27, 27, 28, 27, 27, 27, 27, 27, 26};
        f79849c = bArr;
        int length = bArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            f79847a.a(i10, f79848b[i10], f79849c[i10]);
        }
    }

    private e() {
    }

    private final void a(int i10, int i11, int i12) {
        a aVar = new a(i10, i12);
        a aVar2 = f79850d;
        while (i12 > 8) {
            i12 -= 8;
            int i13 = (i11 >>> i12) & 255;
            a[] children = aVar2.getChildren();
            Intrinsics.checkNotNull(children);
            a aVar3 = children[i13];
            if (aVar3 == null) {
                aVar3 = new a();
                children[i13] = aVar3;
            }
            aVar2 = aVar3;
        }
        int i14 = 8 - i12;
        int i15 = (i11 << i14) & 255;
        a[] children2 = aVar2.getChildren();
        Intrinsics.checkNotNull(children2);
        n.fill(children2, aVar, i15, (1 << i14) + i15);
    }

    public final void decode(@NotNull okio.e source, long j10, @NotNull okio.d sink) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sink, "sink");
        a aVar = f79850d;
        int iAnd = 0;
        long j11 = 0;
        int terminalBitCount = 0;
        while (j11 < j10) {
            j11++;
            iAnd = (iAnd << 8) | Util.and(source.readByte(), 255);
            terminalBitCount += 8;
            while (terminalBitCount >= 8) {
                a[] children = aVar.getChildren();
                Intrinsics.checkNotNull(children);
                aVar = children[(iAnd >>> (terminalBitCount - 8)) & 255];
                Intrinsics.checkNotNull(aVar);
                if (aVar.getChildren() == null) {
                    sink.writeByte(aVar.getSymbol());
                    terminalBitCount -= aVar.getTerminalBitCount();
                    aVar = f79850d;
                } else {
                    terminalBitCount -= 8;
                }
            }
        }
        while (terminalBitCount > 0) {
            a[] children2 = aVar.getChildren();
            Intrinsics.checkNotNull(children2);
            a aVar2 = children2[(iAnd << (8 - terminalBitCount)) & 255];
            Intrinsics.checkNotNull(aVar2);
            if (aVar2.getChildren() != null || aVar2.getTerminalBitCount() > terminalBitCount) {
                return;
            }
            sink.writeByte(aVar2.getSymbol());
            terminalBitCount -= aVar2.getTerminalBitCount();
            aVar = f79850d;
        }
    }

    public final void encode(@NotNull ByteString source, @NotNull okio.d sink) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sink, "sink");
        int size = source.size();
        long j10 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i10 < size) {
            int i12 = i10 + 1;
            int iAnd = Util.and(source.getByte(i10), 255);
            int i13 = f79848b[iAnd];
            byte b10 = f79849c[iAnd];
            j10 = (j10 << b10) | ((long) i13);
            i11 += b10;
            while (i11 >= 8) {
                i11 -= 8;
                sink.writeByte((int) (j10 >> i11));
            }
            i10 = i12;
        }
        if (i11 > 0) {
            sink.writeByte((int) ((j10 << (8 - i11)) | (255 >>> i11)));
        }
    }

    public final int encodedLength(@NotNull ByteString bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        int size = bytes.size();
        long j10 = 0;
        int i10 = 0;
        while (i10 < size) {
            int i11 = i10 + 1;
            j10 += (long) f79849c[Util.and(bytes.getByte(i10), 255)];
            i10 = i11;
        }
        return (int) ((j10 + ((long) 7)) >> 3);
    }

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a[] f79851a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f79852b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f79853c;

        public a() {
            this.f79851a = new a[256];
            this.f79852b = 0;
            this.f79853c = 0;
        }

        @Nullable
        public final a[] getChildren() {
            return this.f79851a;
        }

        public final int getSymbol() {
            return this.f79852b;
        }

        public final int getTerminalBitCount() {
            return this.f79853c;
        }

        public a(int i10, int i11) {
            this.f79851a = null;
            this.f79852b = i10;
            int i12 = i11 & 7;
            this.f79853c = i12 == 0 ? 8 : i12;
        }
    }
}
