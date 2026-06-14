package io.ktor.utils.io;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlinx.io.Buffer;
import kotlinx.io.Source;
import kotlinx.io.bytestring.ByteString;
import kotlinx.io.bytestring.ByteStringKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ByteChannelScanner {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteReadChannel f70014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ByteString f70015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ByteWriteChannel f70016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f70017d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Source f70018e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int[] f70019f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Buffer f70020g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f70021h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f70022i;

    public ByteChannelScanner(@NotNull ByteReadChannel channel, @NotNull ByteString matchString, @NotNull ByteWriteChannel writeChannel, long j10) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(matchString, "matchString");
        Intrinsics.checkNotNullParameter(writeChannel, "writeChannel");
        this.f70014a = channel;
        this.f70015b = matchString;
        this.f70016c = writeChannel;
        this.f70017d = j10;
        if (matchString.getSize() <= 0) {
            throw new IllegalArgumentException("Empty match string not permitted for scanning");
        }
        this.f70018e = channel.getReadBuffer();
        this.f70019f = b();
        this.f70020g = new Buffer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00a8 -> B:18:0x0044). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(jc.c r18) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteChannelScanner.a(jc.c):java.lang.Object");
    }

    private final int[] b() {
        int[] iArr = new int[this.f70015b.getSize()];
        int size = this.f70015b.getSize();
        int i10 = 0;
        for (int i11 = 1; i11 < size; i11++) {
            while (i10 > 0 && this.f70015b.get(i11) != this.f70015b.get(i10)) {
                i10 = iArr[i10 - 1];
            }
            if (this.f70015b.get(i11) == this.f70015b.get(i10)) {
                i10++;
            }
            iArr[i11] = i10;
        }
        return iArr;
    }

    private final void c(long j10) throws IOException {
        if (this.f70021h + j10 <= this.f70017d) {
            return;
        }
        throw new IOException("Limit of " + this.f70017d + " bytes exceeded while searching for \"" + e(this.f70015b) + '\"');
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00bf A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0043 -> B:27:0x005f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x004e -> B:22:0x0051). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(jc.c r13) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteChannelScanner.d(jc.c):java.lang.Object");
    }

    private final String e(ByteString byteString) {
        return kotlin.text.j.replace$default(ByteStringKt.decodeToString(byteString), "\n", "\\n", false, 4, (Object) null);
    }

    public static /* synthetic */ Object findNext$ktor_io$default(ByteChannelScanner byteChannelScanner, boolean z10, jc.c cVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return byteChannelScanner.findNext$ktor_io(z10, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00cf -> B:43:0x00d2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object findNext$ktor_io(boolean r10, @org.jetbrains.annotations.NotNull jc.c<? super java.lang.Long> r11) {
        /*
            Method dump skipped, instruction units count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteChannelScanner.findNext$ktor_io(boolean, jc.c):java.lang.Object");
    }

    public /* synthetic */ ByteChannelScanner(ByteReadChannel byteReadChannel, ByteString byteString, ByteWriteChannel byteWriteChannel, long j10, int i10, l lVar) {
        this(byteReadChannel, byteString, byteWriteChannel, (i10 & 8) != 0 ? Long.MAX_VALUE : j10);
    }
}
