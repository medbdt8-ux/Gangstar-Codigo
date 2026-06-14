package io.ktor.http;

import com.ironsource.D5;
import io.ktor.http.CodecsKt;
import io.ktor.utils.io.charsets.EncodingKt;
import io.ktor.utils.io.core.BufferKt;
import io.ktor.utils.io.core.ByteReadPacketKt;
import io.ktor.utils.io.core.StringsKt;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.b0;
import kotlin.collections.s0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlin.ranges.CharRange;
import kotlin.text.j;
import kotlinx.io.Buffer;
import kotlinx.io.Source;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class CodecsKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set f69257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f69258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set f69259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List f69260d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Set f69261e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Set f69262f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final List f69263g;

    static {
        List listPlus = b0.plus((Collection) b0.plus((Iterable) new CharRange('a', 'z'), (Iterable) new CharRange('A', 'Z')), (Iterable) new CharRange('0', '9'));
        ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(listPlus, 10));
        Iterator it = listPlus.iterator();
        while (it.hasNext()) {
            arrayList.add(Byte.valueOf((byte) ((Character) it.next()).charValue()));
        }
        f69257a = b0.toSet(arrayList);
        f69258b = b0.toSet(b0.plus((Collection) b0.plus((Iterable) new CharRange('a', 'z'), (Iterable) new CharRange('A', 'Z')), (Iterable) new CharRange('0', '9')));
        f69259c = b0.toSet(b0.plus((Collection) b0.plus((Iterable) new CharRange('a', 'f'), (Iterable) new CharRange('A', 'F')), (Iterable) new CharRange('0', '9')));
        Set of = s0.setOf((Object[]) new Character[]{':', '/', '?', '#', '[', ']', '@', '!', '$', '&', '\'', '(', ')', '*', ',', ';', Character.valueOf(D5.T), '-', '.', '_', '~', '+'});
        ArrayList arrayList2 = new ArrayList(b0.collectionSizeOrDefault(of, 10));
        Iterator it2 = of.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Byte.valueOf((byte) ((Character) it2.next()).charValue()));
        }
        f69260d = arrayList2;
        f69261e = s0.setOf((Object[]) new Character[]{':', '@', '!', '$', '&', '\'', '(', ')', '*', '+', ',', ';', Character.valueOf(D5.T), '-', '.', '_', '~'});
        f69262f = s0.plus(f69258b, (Iterable) s0.setOf((Object[]) new Character[]{'!', '#', '$', '&', '+', '-', '.', '^', '_', '`', '|', '~'}));
        List listListOf = b0.listOf((Object[]) new Character[]{'-', '.', '_', '~'});
        ArrayList arrayList3 = new ArrayList(b0.collectionSizeOrDefault(listListOf, 10));
        Iterator it3 = listListOf.iterator();
        while (it3.hasNext()) {
            arrayList3.add(Byte.valueOf((byte) ((Character) it3.next()).charValue()));
        }
        f69263g = arrayList3;
    }

    @NotNull
    public static final String decodeURLPart(@NotNull String str, int i10, int i11, @NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        return g(str, i10, i11, false, charset);
    }

    public static /* synthetic */ String decodeURLPart$default(String str, int i10, int i11, Charset charset, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        if ((i12 & 4) != 0) {
            charset = kotlin.text.c.f78271b;
        }
        return decodeURLPart(str, i10, i11, charset);
    }

    @NotNull
    public static final String decodeURLQueryComponent(@NotNull String str, int i10, int i11, boolean z10, @NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        return g(str, i10, i11, z10, charset);
    }

    public static /* synthetic */ String decodeURLQueryComponent$default(String str, int i10, int i11, boolean z10, Charset charset, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        if ((i12 & 4) != 0) {
            z10 = false;
        }
        if ((i12 & 8) != 0) {
            charset = kotlin.text.c.f78271b;
        }
        return decodeURLQueryComponent(str, i10, i11, z10, charset);
    }

    private static final int e(char c10) {
        if ('0' <= c10 && c10 < ':') {
            return c10 - '0';
        }
        if ('A' <= c10 && c10 < 'G') {
            return c10 - '7';
        }
        if ('a' > c10 || c10 >= 'g') {
            return -1;
        }
        return c10 - 'W';
    }

    @NotNull
    public static final String encodeOAuth(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return encodeURLParameter$default(str, false, 1, null);
    }

    @NotNull
    public static final String encodeURLParameter(@NotNull String str, final boolean z10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        final StringBuilder sb2 = new StringBuilder();
        CharsetEncoder charsetEncoderNewEncoder = kotlin.text.c.f78271b.newEncoder();
        Intrinsics.checkNotNullExpressionValue(charsetEncoderNewEncoder, "newEncoder(...)");
        k(EncodingKt.encode$default(charsetEncoderNewEncoder, str, 0, 0, 6, null), new l() { // from class: na.a
            @Override // oc.l
            public final Object invoke(Object obj) {
                return CodecsKt.h(sb2, z10, ((Byte) obj).byteValue());
            }
        });
        return sb2.toString();
    }

    public static /* synthetic */ String encodeURLParameter$default(String str, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return encodeURLParameter(str, z10);
    }

    @NotNull
    public static final String encodeURLParameterValue(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return encodeURLParameter(str, true);
    }

    @NotNull
    public static final String encodeURLPath(@NotNull String str, boolean z10, boolean z11) {
        int i10;
        Intrinsics.checkNotNullParameter(str, "<this>");
        final StringBuilder sb2 = new StringBuilder();
        Charset charset = kotlin.text.c.f78271b;
        int i11 = 0;
        while (i11 < str.length()) {
            char cCharAt = str.charAt(i11);
            if ((!z10 && cCharAt == '/') || f69258b.contains(Character.valueOf(cCharAt)) || f69261e.contains(Character.valueOf(cCharAt))) {
                sb2.append(cCharAt);
                i11++;
            } else {
                if (!z11 && cCharAt == '%' && (i10 = i11 + 2) < str.length()) {
                    Set set = f69259c;
                    int i12 = i11 + 1;
                    if (set.contains(Character.valueOf(str.charAt(i12))) && set.contains(Character.valueOf(str.charAt(i10)))) {
                        sb2.append(cCharAt);
                        sb2.append(str.charAt(i12));
                        sb2.append(str.charAt(i10));
                        i11 += 3;
                    }
                }
                int i13 = kotlin.text.b.isSurrogate(cCharAt) ? 2 : 1;
                CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
                Intrinsics.checkNotNullExpressionValue(charsetEncoderNewEncoder, "newEncoder(...)");
                int i14 = i13 + i11;
                k(EncodingKt.encode(charsetEncoderNewEncoder, str, i11, i14), new l() { // from class: na.c
                    @Override // oc.l
                    public final Object invoke(Object obj) {
                        return CodecsKt.i(sb2, ((Byte) obj).byteValue());
                    }
                });
                i11 = i14;
            }
        }
        return sb2.toString();
    }

    public static /* synthetic */ String encodeURLPath$default(String str, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        return encodeURLPath(str, z10, z11);
    }

    @NotNull
    public static final String encodeURLPathPart(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return encodeURLPath$default(str, true, false, 2, null);
    }

    @NotNull
    public static final String encodeURLQueryComponent(@NotNull String str, final boolean z10, final boolean z11, @NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        final StringBuilder sb2 = new StringBuilder();
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        Intrinsics.checkNotNullExpressionValue(charsetEncoderNewEncoder, "newEncoder(...)");
        k(EncodingKt.encode$default(charsetEncoderNewEncoder, str, 0, 0, 6, null), new l() { // from class: na.b
            @Override // oc.l
            public final Object invoke(Object obj) {
                return CodecsKt.j(z11, sb2, z10, ((Byte) obj).byteValue());
            }
        });
        return sb2.toString();
    }

    public static /* synthetic */ String encodeURLQueryComponent$default(String str, boolean z10, boolean z11, Charset charset, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        if ((i10 & 4) != 0) {
            charset = kotlin.text.c.f78271b;
        }
        return encodeURLQueryComponent(str, z10, z11, charset);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c6, code lost:
    
        r0.append(kotlin.text.j.decodeToString$default(r9, 0, r4, false, 4, null));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final java.lang.String f(java.lang.CharSequence r8, int r9, int r10, int r11, boolean r12, java.nio.charset.Charset r13) throws io.ktor.http.URLDecodeException {
        /*
            Method dump skipped, instruction units count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.CodecsKt.f(java.lang.CharSequence, int, int, int, boolean, java.nio.charset.Charset):java.lang.String");
    }

    private static final String g(String str, int i10, int i11, boolean z10, Charset charset) {
        for (int i12 = i10; i12 < i11; i12++) {
            char cCharAt = str.charAt(i12);
            if (cCharAt == '%' || (z10 && cCharAt == '+')) {
                return f(str, i10, i11, i12, z10, charset);
            }
        }
        if (i10 == 0 && i11 == str.length()) {
            return str.toString();
        }
        String strSubstring = str.substring(i10, i11);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @NotNull
    public static final Set<Character> getATTRIBUTE_CHARACTERS() {
        return f69262f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m h(StringBuilder sb2, boolean z10, byte b10) {
        if (f69257a.contains(Byte.valueOf(b10)) || f69263g.contains(Byte.valueOf(b10))) {
            sb2.append((char) b10);
        } else if (z10 && b10 == 32) {
            sb2.append('+');
        } else {
            sb2.append(n(b10));
        }
        return m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m i(StringBuilder sb2, byte b10) {
        sb2.append(n(b10));
        return m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m j(boolean z10, StringBuilder sb2, boolean z11, byte b10) {
        if (b10 == 32) {
            if (z10) {
                sb2.append('+');
            } else {
                sb2.append("%20");
            }
        } else if (f69257a.contains(Byte.valueOf(b10)) || (!z11 && f69260d.contains(Byte.valueOf(b10)))) {
            sb2.append((char) b10);
        } else {
            sb2.append(n(b10));
        }
        return m.f77947a;
    }

    private static final void k(Source source, final l lVar) {
        ByteReadPacketKt.takeWhile(source, new l() { // from class: na.d
            @Override // oc.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(CodecsKt.l(lVar, (Buffer) obj));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(l lVar, Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        while (BufferKt.canRead(buffer)) {
            lVar.invoke(Byte.valueOf(buffer.readByte()));
        }
        return true;
    }

    private static final char m(int i10) {
        return (char) ((i10 < 0 || i10 >= 10) ? ((char) (i10 + 65)) - '\n' : i10 + 48);
    }

    private static final String n(byte b10) {
        return j.concatToString(new char[]{'%', m((b10 & 255) >> 4), m(b10 & 15)});
    }

    @NotNull
    public static final String percentEncode(@NotNull String str, @NotNull Set<Character> allowedSet) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(allowedSet, "allowedSet");
        int i10 = 0;
        for (int i11 = 0; i11 < str.length(); i11++) {
            if (!allowedSet.contains(Character.valueOf(str.charAt(i11)))) {
                i10++;
            }
        }
        if (i10 == 0) {
            return str;
        }
        byte[] byteArray = StringsKt.toByteArray(str, kotlin.text.c.f78271b);
        int length = str.length() - i10;
        char[] cArr = new char[length + ((byteArray.length - length) * 3)];
        int i12 = 0;
        for (byte b10 : byteArray) {
            char c10 = (char) b10;
            if (allowedSet.contains(Character.valueOf(c10))) {
                cArr[i12] = c10;
                i12++;
            } else {
                cArr[i12] = '%';
                int i13 = i12 + 2;
                cArr[i12 + 1] = m((b10 & 255) >> 4);
                i12 += 3;
                cArr[i13] = m(b10 & 15);
            }
        }
        return j.concatToString(cArr);
    }
}
