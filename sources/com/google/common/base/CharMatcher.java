package com.google.common.base;

import java.util.Arrays;
import java.util.BitSet;

/* JADX INFO: loaded from: classes6.dex */
public abstract class CharMatcher implements com.google.common.base.i {

    class a extends x {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f25986b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CharMatcher f25987c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(CharMatcher charMatcher, CharMatcher charMatcher2, String str) {
            super(charMatcher2);
            this.f25986b = str;
            this.f25987c = charMatcher;
        }

        @Override // com.google.common.base.CharMatcher.w, com.google.common.base.CharMatcher
        public String toString() {
            return this.f25986b;
        }
    }

    private static class a0 extends CharMatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f25988a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final char[] f25989b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final char[] f25990c;

        a0(String str, char[] cArr, char[] cArr2) {
            this.f25988a = str;
            this.f25989b = cArr;
            this.f25990c = cArr2;
            Preconditions.checkArgument(cArr.length == cArr2.length);
            int i10 = 0;
            while (i10 < cArr.length) {
                Preconditions.checkArgument(cArr[i10] <= cArr2[i10]);
                int i11 = i10 + 1;
                if (i11 < cArr.length) {
                    Preconditions.checkArgument(cArr2[i10] < cArr[i11]);
                }
                i10 = i11;
            }
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.i
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Object obj) {
            return super.apply((Character) obj);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c10) {
            int iBinarySearch = Arrays.binarySearch(this.f25989b, c10);
            if (iBinarySearch >= 0) {
                return true;
            }
            int i10 = (~iBinarySearch) - 1;
            return i10 >= 0 && c10 <= this.f25990c[i10];
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return this.f25988a;
        }
    }

    private static final class b extends CharMatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final CharMatcher f25991a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final CharMatcher f25992b;

        b(CharMatcher charMatcher, CharMatcher charMatcher2) {
            this.f25991a = (CharMatcher) Preconditions.checkNotNull(charMatcher);
            this.f25992b = (CharMatcher) Preconditions.checkNotNull(charMatcher2);
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.i
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Object obj) {
            return super.apply((Character) obj);
        }

        @Override // com.google.common.base.CharMatcher
        void g(BitSet bitSet) {
            BitSet bitSet2 = new BitSet();
            this.f25991a.g(bitSet2);
            BitSet bitSet3 = new BitSet();
            this.f25992b.g(bitSet3);
            bitSet2.and(bitSet3);
            bitSet.or(bitSet2);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c10) {
            return this.f25991a.matches(c10) && this.f25992b.matches(c10);
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.and(" + this.f25991a + ", " + this.f25992b + ")";
        }
    }

    private static final class b0 extends a0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final CharMatcher f25993e = new b0();

        private b0() {
            super("CharMatcher.singleWidth()", "\u0000־א׳\u0600ݐ\u0e00Ḁ℀ﭐﹰ｡".toCharArray(), "ӹ־ת״ۿݿ\u0e7f₯℺﷿\ufeffￜ".toCharArray());
        }
    }

    private static final class c extends v {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final CharMatcher f25994b = new c();

        private c() {
            super("CharMatcher.any()");
        }

        @Override // com.google.common.base.CharMatcher
        public CharMatcher and(CharMatcher charMatcher) {
            return (CharMatcher) Preconditions.checkNotNull(charMatcher);
        }

        @Override // com.google.common.base.CharMatcher
        public String collapseFrom(CharSequence charSequence, char c10) {
            return charSequence.length() == 0 ? "" : String.valueOf(c10);
        }

        @Override // com.google.common.base.CharMatcher
        public int countIn(CharSequence charSequence) {
            return charSequence.length();
        }

        @Override // com.google.common.base.CharMatcher
        public int indexIn(CharSequence charSequence) {
            return charSequence.length() == 0 ? -1 : 0;
        }

        @Override // com.google.common.base.CharMatcher
        public int lastIndexIn(CharSequence charSequence) {
            return charSequence.length() - 1;
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c10) {
            return true;
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matchesAllOf(CharSequence charSequence) {
            Preconditions.checkNotNull(charSequence);
            return true;
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matchesNoneOf(CharSequence charSequence) {
            return charSequence.length() == 0;
        }

        @Override // com.google.common.base.CharMatcher.i, com.google.common.base.CharMatcher
        public CharMatcher negate() {
            return CharMatcher.none();
        }

        @Override // com.google.common.base.CharMatcher
        public CharMatcher or(CharMatcher charMatcher) {
            Preconditions.checkNotNull(charMatcher);
            return this;
        }

        @Override // com.google.common.base.CharMatcher
        public String removeFrom(CharSequence charSequence) {
            Preconditions.checkNotNull(charSequence);
            return "";
        }

        @Override // com.google.common.base.CharMatcher
        public String replaceFrom(CharSequence charSequence, char c10) {
            char[] cArr = new char[charSequence.length()];
            Arrays.fill(cArr, c10);
            return new String(cArr);
        }

        @Override // com.google.common.base.CharMatcher
        public String trimFrom(CharSequence charSequence) {
            Preconditions.checkNotNull(charSequence);
            return "";
        }

        @Override // com.google.common.base.CharMatcher
        public int indexIn(CharSequence charSequence, int i10) {
            int length = charSequence.length();
            Preconditions.checkPositionIndex(i10, length);
            if (i10 == length) {
                return -1;
            }
            return i10;
        }

        @Override // com.google.common.base.CharMatcher
        public String replaceFrom(CharSequence charSequence, CharSequence charSequence2) {
            StringBuilder sb2 = new StringBuilder(charSequence.length() * charSequence2.length());
            for (int i10 = 0; i10 < charSequence.length(); i10++) {
                sb2.append(charSequence2);
            }
            return sb2.toString();
        }
    }

    static final class c0 extends v {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final int f25995b = Integer.numberOfLeadingZeros(31);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final CharMatcher f25996c = new c0();

        c0() {
            super("CharMatcher.whitespace()");
        }

        @Override // com.google.common.base.CharMatcher
        void g(BitSet bitSet) {
            for (int i10 = 0; i10 < 32; i10++) {
                bitSet.set("\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001  \f\u2009\u3000\u2004\u3000\u3000\u2028\n \u3000".charAt(i10));
            }
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c10) {
            return "\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001  \f\u2009\u3000\u2004\u3000\u3000\u2028\n \u3000".charAt((48906 * c10) >>> f25995b) == c10;
        }
    }

    private static final class d extends CharMatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final char[] f25997a;

        public d(CharSequence charSequence) {
            char[] charArray = charSequence.toString().toCharArray();
            this.f25997a = charArray;
            Arrays.sort(charArray);
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.i
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Object obj) {
            return super.apply((Character) obj);
        }

        @Override // com.google.common.base.CharMatcher
        void g(BitSet bitSet) {
            for (char c10 : this.f25997a) {
                bitSet.set(c10);
            }
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c10) {
            return Arrays.binarySearch(this.f25997a, c10) >= 0;
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            StringBuilder sb2 = new StringBuilder("CharMatcher.anyOf(\"");
            for (char c10 : this.f25997a) {
                sb2.append(CharMatcher.h(c10));
            }
            sb2.append("\")");
            return sb2.toString();
        }
    }

    private static final class e extends v {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final CharMatcher f25998b = new e();

        e() {
            super("CharMatcher.ascii()");
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c10) {
            return c10 <= 127;
        }
    }

    private static final class f extends v {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final BitSet f25999b;

        /* synthetic */ f(BitSet bitSet, String str, a aVar) {
            this(bitSet, str);
        }

        @Override // com.google.common.base.CharMatcher
        void g(BitSet bitSet) {
            bitSet.or(this.f25999b);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c10) {
            return this.f25999b.get(c10);
        }

        private f(BitSet bitSet, String str) {
            super(str);
            this.f25999b = bitSet.length() + 64 < bitSet.size() ? (BitSet) bitSet.clone() : bitSet;
        }
    }

    private static final class g extends CharMatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final CharMatcher f26000a = new g();

        private g() {
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.i
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Object obj) {
            return super.apply((Character) obj);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c10) {
            if (c10 != ' ' && c10 != 133 && c10 != 5760) {
                if (c10 == 8199) {
                    return false;
                }
                if (c10 != 8287 && c10 != 12288 && c10 != 8232 && c10 != 8233) {
                    switch (c10) {
                        case '\t':
                        case '\n':
                        case 11:
                        case '\f':
                        case '\r':
                            break;
                        default:
                            if (c10 < 8192 || c10 > 8202) {
                            }
                            break;
                    }
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.breakingWhitespace()";
        }
    }

    private static final class h extends a0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final CharMatcher f26001e = new h();

        private h() {
            super("CharMatcher.digit()", j(), i());
        }

        private static char[] i() {
            char[] cArr = new char[37];
            for (int i10 = 0; i10 < 37; i10++) {
                cArr[i10] = (char) ("0٠۰߀०০੦૦୦௦౦೦൦෦๐໐༠၀႐០᠐᥆᧐᪀᪐᭐᮰᱀᱐꘠꣐꤀꧐꧰꩐꯰０".charAt(i10) + '\t');
            }
            return cArr;
        }

        private static char[] j() {
            return "0٠۰߀०০੦૦୦௦౦೦൦෦๐໐༠၀႐០᠐᥆᧐᪀᪐᭐᮰᱀᱐꘠꣐꤀꧐꧰꩐꯰０".toCharArray();
        }
    }

    static abstract class i extends CharMatcher {
        i() {
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.i
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Object obj) {
            return super.apply((Character) obj);
        }

        @Override // com.google.common.base.CharMatcher
        public CharMatcher negate() {
            return new x(this);
        }

        @Override // com.google.common.base.CharMatcher
        public final CharMatcher precomputed() {
            return this;
        }
    }

    private static final class j extends CharMatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.common.base.i f26002a;

        j(com.google.common.base.i iVar) {
            this.f26002a = (com.google.common.base.i) Preconditions.checkNotNull(iVar);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c10) {
            return this.f26002a.apply(Character.valueOf(c10));
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.forPredicate(" + this.f26002a + ")";
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.i
        public boolean apply(Character ch) {
            return this.f26002a.apply(Preconditions.checkNotNull(ch));
        }
    }

    private static final class k extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final char f26003a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final char f26004b;

        k(char c10, char c11) {
            Preconditions.checkArgument(c11 >= c10);
            this.f26003a = c10;
            this.f26004b = c11;
        }

        @Override // com.google.common.base.CharMatcher
        void g(BitSet bitSet) {
            bitSet.set(this.f26003a, this.f26004b + 1);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c10) {
            return this.f26003a <= c10 && c10 <= this.f26004b;
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.inRange('" + CharMatcher.h(this.f26003a) + "', '" + CharMatcher.h(this.f26004b) + "')";
        }
    }

    private static final class l extends a0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final CharMatcher f26005e = new l();

        private l() {
            super("CharMatcher.invisible()", "\u0000\u007f\u00ad\u0600\u061c\u06dd\u070f\u0890\u08e2\u1680\u180e\u2000\u2028\u205f\u2066\u3000\ud800\ufeff\ufff9".toCharArray(), "  \u00ad\u0605\u061c\u06dd\u070f\u0891\u08e2\u1680\u180e\u200f \u2064\u206f\u3000\uf8ff\ufeff\ufffb".toCharArray());
        }
    }

    private static final class m extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final char f26006a;

        m(char c10) {
            this.f26006a = c10;
        }

        @Override // com.google.common.base.CharMatcher
        public CharMatcher and(CharMatcher charMatcher) {
            return charMatcher.matches(this.f26006a) ? this : CharMatcher.none();
        }

        @Override // com.google.common.base.CharMatcher
        void g(BitSet bitSet) {
            bitSet.set(this.f26006a);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c10) {
            return c10 == this.f26006a;
        }

        @Override // com.google.common.base.CharMatcher.i, com.google.common.base.CharMatcher
        public CharMatcher negate() {
            return CharMatcher.isNot(this.f26006a);
        }

        @Override // com.google.common.base.CharMatcher
        public CharMatcher or(CharMatcher charMatcher) {
            return charMatcher.matches(this.f26006a) ? charMatcher : super.or(charMatcher);
        }

        @Override // com.google.common.base.CharMatcher
        public String replaceFrom(CharSequence charSequence, char c10) {
            return charSequence.toString().replace(this.f26006a, c10);
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.is('" + CharMatcher.h(this.f26006a) + "')";
        }
    }

    private static final class n extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final char f26007a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final char f26008b;

        n(char c10, char c11) {
            this.f26007a = c10;
            this.f26008b = c11;
        }

        @Override // com.google.common.base.CharMatcher
        void g(BitSet bitSet) {
            bitSet.set(this.f26007a);
            bitSet.set(this.f26008b);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c10) {
            return c10 == this.f26007a || c10 == this.f26008b;
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.anyOf(\"" + CharMatcher.h(this.f26007a) + CharMatcher.h(this.f26008b) + "\")";
        }
    }

    private static final class o extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final char f26009a;

        o(char c10) {
            this.f26009a = c10;
        }

        @Override // com.google.common.base.CharMatcher
        public CharMatcher and(CharMatcher charMatcher) {
            return charMatcher.matches(this.f26009a) ? super.and(charMatcher) : charMatcher;
        }

        @Override // com.google.common.base.CharMatcher
        void g(BitSet bitSet) {
            bitSet.set(0, this.f26009a);
            bitSet.set(this.f26009a + 1, 65536);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c10) {
            return c10 != this.f26009a;
        }

        @Override // com.google.common.base.CharMatcher.i, com.google.common.base.CharMatcher
        public CharMatcher negate() {
            return CharMatcher.is(this.f26009a);
        }

        @Override // com.google.common.base.CharMatcher
        public CharMatcher or(CharMatcher charMatcher) {
            return charMatcher.matches(this.f26009a) ? CharMatcher.any() : this;
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.isNot('" + CharMatcher.h(this.f26009a) + "')";
        }
    }

    private static final class p extends CharMatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final CharMatcher f26010a = new p();

        private p() {
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.i
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Object obj) {
            return super.apply((Character) obj);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c10) {
            return Character.isDigit(c10);
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.javaDigit()";
        }
    }

    private static final class q extends v {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final CharMatcher f26011b = new q();

        private q() {
            super("CharMatcher.javaIsoControl()");
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c10) {
            return c10 <= 31 || (c10 >= 127 && c10 <= 159);
        }
    }

    private static final class r extends CharMatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final CharMatcher f26012a = new r();

        private r() {
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.i
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Object obj) {
            return super.apply((Character) obj);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c10) {
            return Character.isLetter(c10);
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.javaLetter()";
        }
    }

    private static final class s extends CharMatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final CharMatcher f26013a = new s();

        private s() {
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.i
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Object obj) {
            return super.apply((Character) obj);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c10) {
            return Character.isLetterOrDigit(c10);
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.javaLetterOrDigit()";
        }
    }

    private static final class t extends CharMatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final CharMatcher f26014a = new t();

        private t() {
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.i
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Object obj) {
            return super.apply((Character) obj);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c10) {
            return Character.isLowerCase(c10);
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.javaLowerCase()";
        }
    }

    private static final class u extends CharMatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final CharMatcher f26015a = new u();

        private u() {
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.i
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Object obj) {
            return super.apply((Character) obj);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c10) {
            return Character.isUpperCase(c10);
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.javaUpperCase()";
        }
    }

    static abstract class v extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f26016a;

        v(String str) {
            this.f26016a = (String) Preconditions.checkNotNull(str);
        }

        @Override // com.google.common.base.CharMatcher
        public final String toString() {
            return this.f26016a;
        }
    }

    private static class w extends CharMatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final CharMatcher f26017a;

        w(CharMatcher charMatcher) {
            this.f26017a = (CharMatcher) Preconditions.checkNotNull(charMatcher);
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.i
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Object obj) {
            return super.apply((Character) obj);
        }

        @Override // com.google.common.base.CharMatcher
        public int countIn(CharSequence charSequence) {
            return charSequence.length() - this.f26017a.countIn(charSequence);
        }

        @Override // com.google.common.base.CharMatcher
        void g(BitSet bitSet) {
            BitSet bitSet2 = new BitSet();
            this.f26017a.g(bitSet2);
            bitSet2.flip(0, 65536);
            bitSet.or(bitSet2);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c10) {
            return !this.f26017a.matches(c10);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matchesAllOf(CharSequence charSequence) {
            return this.f26017a.matchesNoneOf(charSequence);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matchesNoneOf(CharSequence charSequence) {
            return this.f26017a.matchesAllOf(charSequence);
        }

        @Override // com.google.common.base.CharMatcher
        public CharMatcher negate() {
            return this.f26017a;
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return this.f26017a + ".negate()";
        }
    }

    private static class x extends w {
        x(CharMatcher charMatcher) {
            super(charMatcher);
        }

        @Override // com.google.common.base.CharMatcher
        public final CharMatcher precomputed() {
            return this;
        }
    }

    private static final class y extends v {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final CharMatcher f26018b = new y();

        private y() {
            super("CharMatcher.none()");
        }

        @Override // com.google.common.base.CharMatcher
        public CharMatcher and(CharMatcher charMatcher) {
            Preconditions.checkNotNull(charMatcher);
            return this;
        }

        @Override // com.google.common.base.CharMatcher
        public String collapseFrom(CharSequence charSequence, char c10) {
            return charSequence.toString();
        }

        @Override // com.google.common.base.CharMatcher
        public int countIn(CharSequence charSequence) {
            Preconditions.checkNotNull(charSequence);
            return 0;
        }

        @Override // com.google.common.base.CharMatcher
        public int indexIn(CharSequence charSequence) {
            Preconditions.checkNotNull(charSequence);
            return -1;
        }

        @Override // com.google.common.base.CharMatcher
        public int lastIndexIn(CharSequence charSequence) {
            Preconditions.checkNotNull(charSequence);
            return -1;
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c10) {
            return false;
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matchesAllOf(CharSequence charSequence) {
            return charSequence.length() == 0;
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matchesNoneOf(CharSequence charSequence) {
            Preconditions.checkNotNull(charSequence);
            return true;
        }

        @Override // com.google.common.base.CharMatcher.i, com.google.common.base.CharMatcher
        public CharMatcher negate() {
            return CharMatcher.any();
        }

        @Override // com.google.common.base.CharMatcher
        public CharMatcher or(CharMatcher charMatcher) {
            return (CharMatcher) Preconditions.checkNotNull(charMatcher);
        }

        @Override // com.google.common.base.CharMatcher
        public String removeFrom(CharSequence charSequence) {
            return charSequence.toString();
        }

        @Override // com.google.common.base.CharMatcher
        public String replaceFrom(CharSequence charSequence, char c10) {
            return charSequence.toString();
        }

        @Override // com.google.common.base.CharMatcher
        public String trimFrom(CharSequence charSequence) {
            return charSequence.toString();
        }

        @Override // com.google.common.base.CharMatcher
        public String trimLeadingFrom(CharSequence charSequence) {
            return charSequence.toString();
        }

        @Override // com.google.common.base.CharMatcher
        public String trimTrailingFrom(CharSequence charSequence) {
            return charSequence.toString();
        }

        @Override // com.google.common.base.CharMatcher
        public int indexIn(CharSequence charSequence, int i10) {
            Preconditions.checkPositionIndex(i10, charSequence.length());
            return -1;
        }

        @Override // com.google.common.base.CharMatcher
        public String replaceFrom(CharSequence charSequence, CharSequence charSequence2) {
            Preconditions.checkNotNull(charSequence2);
            return charSequence.toString();
        }
    }

    private static final class z extends CharMatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final CharMatcher f26019a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final CharMatcher f26020b;

        z(CharMatcher charMatcher, CharMatcher charMatcher2) {
            this.f26019a = (CharMatcher) Preconditions.checkNotNull(charMatcher);
            this.f26020b = (CharMatcher) Preconditions.checkNotNull(charMatcher2);
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.i
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Object obj) {
            return super.apply((Character) obj);
        }

        @Override // com.google.common.base.CharMatcher
        void g(BitSet bitSet) {
            this.f26019a.g(bitSet);
            this.f26020b.g(bitSet);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c10) {
            return this.f26019a.matches(c10) || this.f26020b.matches(c10);
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.or(" + this.f26019a + ", " + this.f26020b + ")";
        }
    }

    protected CharMatcher() {
    }

    public static CharMatcher any() {
        return c.f25994b;
    }

    public static CharMatcher anyOf(CharSequence charSequence) {
        int length = charSequence.length();
        return length != 0 ? length != 1 ? length != 2 ? new d(charSequence) : c(charSequence.charAt(0), charSequence.charAt(1)) : is(charSequence.charAt(0)) : none();
    }

    public static CharMatcher ascii() {
        return e.f25998b;
    }

    private String b(CharSequence charSequence, int i10, int i11, char c10, StringBuilder sb2, boolean z10) {
        while (i10 < i11) {
            char cCharAt = charSequence.charAt(i10);
            if (!matches(cCharAt)) {
                sb2.append(cCharAt);
                z10 = false;
            } else if (!z10) {
                sb2.append(c10);
                z10 = true;
            }
            i10++;
        }
        return sb2.toString();
    }

    public static CharMatcher breakingWhitespace() {
        return g.f26000a;
    }

    private static n c(char c10, char c11) {
        return new n(c10, c11);
    }

    private static boolean d(int i10, int i11) {
        return i10 <= 1023 && i11 > i10 * 64;
    }

    @Deprecated
    public static CharMatcher digit() {
        return h.f26001e;
    }

    private static CharMatcher f(int i10, BitSet bitSet, String str) {
        if (i10 == 0) {
            return none();
        }
        if (i10 == 1) {
            return is((char) bitSet.nextSetBit(0));
        }
        if (i10 != 2) {
            return d(i10, bitSet.length()) ? com.google.common.base.j.k(bitSet, str) : new f(bitSet, str, null);
        }
        char cNextSetBit = (char) bitSet.nextSetBit(0);
        return c(cNextSetBit, (char) bitSet.nextSetBit(cNextSetBit + 1));
    }

    public static CharMatcher forPredicate(com.google.common.base.i iVar) {
        return iVar instanceof CharMatcher ? (CharMatcher) iVar : new j(iVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String h(char c10) {
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        for (int i10 = 0; i10 < 4; i10++) {
            cArr[5 - i10] = "0123456789ABCDEF".charAt(c10 & 15);
            c10 = (char) (c10 >> 4);
        }
        return String.copyValueOf(cArr);
    }

    public static CharMatcher inRange(char c10, char c11) {
        return new k(c10, c11);
    }

    @Deprecated
    public static CharMatcher invisible() {
        return l.f26005e;
    }

    public static CharMatcher is(char c10) {
        return new m(c10);
    }

    public static CharMatcher isNot(char c10) {
        return new o(c10);
    }

    @Deprecated
    public static CharMatcher javaDigit() {
        return p.f26010a;
    }

    public static CharMatcher javaIsoControl() {
        return q.f26011b;
    }

    @Deprecated
    public static CharMatcher javaLetter() {
        return r.f26012a;
    }

    @Deprecated
    public static CharMatcher javaLetterOrDigit() {
        return s.f26013a;
    }

    @Deprecated
    public static CharMatcher javaLowerCase() {
        return t.f26014a;
    }

    @Deprecated
    public static CharMatcher javaUpperCase() {
        return u.f26015a;
    }

    public static CharMatcher none() {
        return y.f26018b;
    }

    public static CharMatcher noneOf(CharSequence charSequence) {
        return anyOf(charSequence).negate();
    }

    @Deprecated
    public static CharMatcher singleWidth() {
        return b0.f25993e;
    }

    public static CharMatcher whitespace() {
        return c0.f25996c;
    }

    public CharMatcher and(CharMatcher charMatcher) {
        return new b(this, charMatcher);
    }

    public String collapseFrom(CharSequence charSequence, char c10) {
        int length = charSequence.length();
        int i10 = 0;
        while (i10 < length) {
            char cCharAt = charSequence.charAt(i10);
            if (matches(cCharAt)) {
                if (cCharAt != c10 || (i10 != length - 1 && matches(charSequence.charAt(i10 + 1)))) {
                    StringBuilder sb2 = new StringBuilder(length);
                    sb2.append(charSequence, 0, i10);
                    sb2.append(c10);
                    return b(charSequence, i10 + 1, length, c10, sb2, true);
                }
                i10++;
            }
            i10++;
        }
        return charSequence.toString();
    }

    public int countIn(CharSequence charSequence) {
        int i10 = 0;
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            if (matches(charSequence.charAt(i11))) {
                i10++;
            }
        }
        return i10;
    }

    CharMatcher e() {
        String strSubstring;
        BitSet bitSet = new BitSet();
        g(bitSet);
        int iCardinality = bitSet.cardinality();
        if (iCardinality * 2 <= 65536) {
            return f(iCardinality, bitSet, toString());
        }
        bitSet.flip(0, 65536);
        int i10 = 65536 - iCardinality;
        String string = toString();
        if (string.endsWith(".negate()")) {
            strSubstring = string.substring(0, string.length() - 9);
        } else {
            strSubstring = string + ".negate()";
        }
        return new a(this, f(i10, bitSet, strSubstring), string);
    }

    void g(BitSet bitSet) {
        for (int i10 = 65535; i10 >= 0; i10--) {
            if (matches((char) i10)) {
                bitSet.set(i10);
            }
        }
    }

    public int indexIn(CharSequence charSequence) {
        return indexIn(charSequence, 0);
    }

    public int lastIndexIn(CharSequence charSequence) {
        for (int length = charSequence.length() - 1; length >= 0; length--) {
            if (matches(charSequence.charAt(length))) {
                return length;
            }
        }
        return -1;
    }

    public abstract boolean matches(char c10);

    public boolean matchesAllOf(CharSequence charSequence) {
        for (int length = charSequence.length() - 1; length >= 0; length--) {
            if (!matches(charSequence.charAt(length))) {
                return false;
            }
        }
        return true;
    }

    public boolean matchesAnyOf(CharSequence charSequence) {
        return !matchesNoneOf(charSequence);
    }

    public boolean matchesNoneOf(CharSequence charSequence) {
        return indexIn(charSequence) == -1;
    }

    public CharMatcher negate() {
        return new w(this);
    }

    public CharMatcher or(CharMatcher charMatcher) {
        return new z(this, charMatcher);
    }

    public CharMatcher precomputed() {
        return com.google.common.base.h.h(this);
    }

    public String removeFrom(CharSequence charSequence) {
        String string = charSequence.toString();
        int iIndexIn = indexIn(string);
        if (iIndexIn == -1) {
            return string;
        }
        char[] charArray = string.toCharArray();
        int i10 = 1;
        while (true) {
            iIndexIn++;
            while (iIndexIn != charArray.length) {
                if (matches(charArray[iIndexIn])) {
                    break;
                }
                charArray[iIndexIn - i10] = charArray[iIndexIn];
                iIndexIn++;
            }
            return new String(charArray, 0, iIndexIn - i10);
            i10++;
        }
    }

    public String replaceFrom(CharSequence charSequence, char c10) {
        String string = charSequence.toString();
        int iIndexIn = indexIn(string);
        if (iIndexIn == -1) {
            return string;
        }
        char[] charArray = string.toCharArray();
        charArray[iIndexIn] = c10;
        while (true) {
            iIndexIn++;
            if (iIndexIn >= charArray.length) {
                return new String(charArray);
            }
            if (matches(charArray[iIndexIn])) {
                charArray[iIndexIn] = c10;
            }
        }
    }

    public String retainFrom(CharSequence charSequence) {
        return negate().removeFrom(charSequence);
    }

    public String toString() {
        return super.toString();
    }

    public String trimAndCollapseFrom(CharSequence charSequence, char c10) {
        int length = charSequence.length();
        int i10 = length - 1;
        int i11 = 0;
        while (i11 < length && matches(charSequence.charAt(i11))) {
            i11++;
        }
        int i12 = i10;
        while (i12 > i11 && matches(charSequence.charAt(i12))) {
            i12--;
        }
        if (i11 == 0 && i12 == i10) {
            return collapseFrom(charSequence, c10);
        }
        int i13 = i12 + 1;
        return b(charSequence, i11, i13, c10, new StringBuilder(i13 - i11), false);
    }

    public String trimFrom(CharSequence charSequence) {
        int length = charSequence.length();
        int i10 = 0;
        while (i10 < length && matches(charSequence.charAt(i10))) {
            i10++;
        }
        int i11 = length - 1;
        while (i11 > i10 && matches(charSequence.charAt(i11))) {
            i11--;
        }
        return charSequence.subSequence(i10, i11 + 1).toString();
    }

    public String trimLeadingFrom(CharSequence charSequence) {
        int length = charSequence.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (!matches(charSequence.charAt(i10))) {
                return charSequence.subSequence(i10, length).toString();
            }
        }
        return "";
    }

    public String trimTrailingFrom(CharSequence charSequence) {
        for (int length = charSequence.length() - 1; length >= 0; length--) {
            if (!matches(charSequence.charAt(length))) {
                return charSequence.subSequence(0, length + 1).toString();
            }
        }
        return "";
    }

    @Override // com.google.common.base.i
    @Deprecated
    public boolean apply(Character ch) {
        return matches(ch.charValue());
    }

    public int indexIn(CharSequence charSequence, int i10) {
        int length = charSequence.length();
        Preconditions.checkPositionIndex(i10, length);
        while (i10 < length) {
            if (matches(charSequence.charAt(i10))) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public String replaceFrom(CharSequence charSequence, CharSequence charSequence2) {
        int length = charSequence2.length();
        if (length == 0) {
            return removeFrom(charSequence);
        }
        int i10 = 0;
        if (length == 1) {
            return replaceFrom(charSequence, charSequence2.charAt(0));
        }
        String string = charSequence.toString();
        int iIndexIn = indexIn(string);
        if (iIndexIn == -1) {
            return string;
        }
        int length2 = string.length();
        StringBuilder sb2 = new StringBuilder(((length2 * 3) / 2) + 16);
        do {
            sb2.append((CharSequence) string, i10, iIndexIn);
            sb2.append(charSequence2);
            i10 = iIndexIn + 1;
            iIndexIn = indexIn(string, i10);
        } while (iIndexIn != -1);
        sb2.append((CharSequence) string, i10, length2);
        return sb2.toString();
    }
}
