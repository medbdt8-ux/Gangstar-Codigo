package ld;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.j;
import okhttp3.internal.Util;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f79806a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ByteString f79807b = ByteString.f81071c.encodeUtf8("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f79808c = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String[] f79809d = new String[64];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String[] f79810e;

    static {
        String[] strArr = new String[256];
        int i10 = 0;
        for (int i11 = 0; i11 < 256; i11++) {
            String binaryString = Integer.toBinaryString(i11);
            Intrinsics.checkNotNullExpressionValue(binaryString, "toBinaryString(it)");
            strArr[i11] = j.replace$default(Util.format("%8s", binaryString), ' ', '0', false, 4, (Object) null);
        }
        f79810e = strArr;
        String[] strArr2 = f79809d;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i12 = iArr[0];
        strArr2[i12 | 8] = Intrinsics.stringPlus(strArr2[i12], "|PADDED");
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        int i13 = 0;
        while (i13 < 3) {
            int i14 = iArr2[i13];
            i13++;
            int i15 = iArr[0];
            String[] strArr3 = f79809d;
            int i16 = i15 | i14;
            StringBuilder sb2 = new StringBuilder();
            sb2.append((Object) strArr3[i15]);
            sb2.append('|');
            sb2.append((Object) strArr3[i14]);
            strArr3[i16] = sb2.toString();
            strArr3[i16 | 8] = ((Object) strArr3[i15]) + '|' + ((Object) strArr3[i14]) + "|PADDED";
        }
        int length = f79809d.length;
        while (i10 < length) {
            int i17 = i10 + 1;
            String[] strArr4 = f79809d;
            if (strArr4[i10] == null) {
                strArr4[i10] = f79810e[i10];
            }
            i10 = i17;
        }
    }

    private b() {
    }

    @NotNull
    public final String formatFlags(int i10, int i11) {
        String str;
        if (i11 == 0) {
            return "";
        }
        if (i10 != 2 && i10 != 3) {
            if (i10 == 4 || i10 == 6) {
                return i11 == 1 ? "ACK" : f79810e[i11];
            }
            if (i10 != 7 && i10 != 8) {
                String[] strArr = f79809d;
                if (i11 < strArr.length) {
                    str = strArr[i11];
                    Intrinsics.checkNotNull(str);
                } else {
                    str = f79810e[i11];
                }
                String str2 = str;
                return (i10 != 5 || (i11 & 4) == 0) ? (i10 != 0 || (i11 & 32) == 0) ? str2 : j.replace$default(str2, "PRIORITY", "COMPRESSED", false, 4, (Object) null) : j.replace$default(str2, "HEADERS", "PUSH_PROMISE", false, 4, (Object) null);
            }
        }
        return f79810e[i11];
    }

    @NotNull
    public final String formattedType$okhttp(int i10) {
        String[] strArr = f79808c;
        return i10 < strArr.length ? strArr[i10] : Util.format("0x%02x", Integer.valueOf(i10));
    }

    @NotNull
    public final String frameLog(boolean z10, int i10, int i11, int i12, int i13) {
        return Util.format("%s 0x%08x %5d %-13s %s", z10 ? "<<" : ">>", Integer.valueOf(i10), Integer.valueOf(i11), formattedType$okhttp(i12), formatFlags(i12, i13));
    }
}
