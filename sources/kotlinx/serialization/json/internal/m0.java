package kotlinx.serialization.json.internal;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class m0 implements a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private char[] f79590a = j.f79575c.take();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f79591b;

    private final void a(int i10, int i11, String str) {
        byte b10;
        int length = str.length();
        while (i10 < length) {
            int iC = c(i11, 2);
            char cCharAt = str.charAt(i10);
            if (cCharAt >= StringOpsKt.getESCAPE_MARKERS().length || (b10 = StringOpsKt.getESCAPE_MARKERS()[cCharAt]) == 0) {
                int i12 = iC + 1;
                this.f79590a[iC] = cCharAt;
                i11 = i12;
                i10++;
            } else {
                if (b10 == 1) {
                    String str2 = StringOpsKt.getESCAPE_STRINGS()[cCharAt];
                    Intrinsics.checkNotNull(str2);
                    int iC2 = c(iC, str2.length());
                    str2.getChars(0, str2.length(), this.f79590a, iC2);
                    i11 = iC2 + str2.length();
                    this.f79591b = i11;
                } else {
                    char[] cArr = this.f79590a;
                    cArr[iC] = '\\';
                    cArr[iC + 1] = (char) b10;
                    i11 = iC + 2;
                    this.f79591b = i11;
                }
                i10++;
            }
        }
        int iC3 = c(i11, 1);
        this.f79590a[iC3] = '\"';
        this.f79591b = iC3 + 1;
    }

    private final void b(int i10) {
        c(this.f79591b, i10);
    }

    private final int c(int i10, int i11) {
        int i12 = i11 + i10;
        char[] cArr = this.f79590a;
        if (cArr.length <= i12) {
            char[] cArrCopyOf = Arrays.copyOf(cArr, kotlin.ranges.m.coerceAtLeast(i12, i10 * 2));
            Intrinsics.checkNotNullExpressionValue(cArrCopyOf, "copyOf(...)");
            this.f79590a = cArrCopyOf;
        }
        return i10;
    }

    @Override // kotlinx.serialization.json.internal.a0
    public void release() {
        j.f79575c.release(this.f79590a);
    }

    @NotNull
    public String toString() {
        return new String(this.f79590a, 0, this.f79591b);
    }

    @Override // kotlinx.serialization.json.internal.a0
    public void write(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        int length = text.length();
        if (length == 0) {
            return;
        }
        b(length);
        text.getChars(0, text.length(), this.f79590a, this.f79591b);
        this.f79591b += length;
    }

    @Override // kotlinx.serialization.json.internal.a0
    public void writeChar(char c10) {
        b(1);
        char[] cArr = this.f79590a;
        int i10 = this.f79591b;
        this.f79591b = i10 + 1;
        cArr[i10] = c10;
    }

    @Override // kotlinx.serialization.json.internal.a0
    public void writeLong(long j10) {
        write(String.valueOf(j10));
    }

    @Override // kotlinx.serialization.json.internal.a0
    public void writeQuoted(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        b(text.length() + 2);
        char[] cArr = this.f79590a;
        int i10 = this.f79591b;
        int i11 = i10 + 1;
        cArr[i10] = '\"';
        int length = text.length();
        text.getChars(0, length, cArr, i11);
        int i12 = length + i11;
        for (int i13 = i11; i13 < i12; i13++) {
            char c10 = cArr[i13];
            if (c10 < StringOpsKt.getESCAPE_MARKERS().length && StringOpsKt.getESCAPE_MARKERS()[c10] != 0) {
                a(i13 - i11, i13, text);
                return;
            }
        }
        cArr[i12] = '\"';
        this.f79591b = i12 + 1;
    }
}
