package io.odeeo.internal.v0;

import java.util.Arrays;
import java.util.BitSet;

/* JADX INFO: loaded from: classes10.dex */
public abstract class d implements io.odeeo.internal.v0.v<Character> {

    public class a extends x {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f75417b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(d dVar, String str) {
            super(dVar);
            this.f75417b = str;
        }

        @Override // io.odeeo.internal.v0.d.w, io.odeeo.internal.v0.d
        public String toString() {
            return this.f75417b;
        }
    }

    public static class a0 extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f75419a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final char[] f75420b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final char[] f75421c;

        public a0(String str, char[] cArr, char[] cArr2) {
            this.f75419a = str;
            this.f75420b = cArr;
            this.f75421c = cArr2;
            io.odeeo.internal.v0.u.checkArgument(cArr.length == cArr2.length);
            int i10 = 0;
            while (i10 < cArr.length) {
                io.odeeo.internal.v0.u.checkArgument(cArr[i10] <= cArr2[i10]);
                int i11 = i10 + 1;
                if (i11 < cArr.length) {
                    io.odeeo.internal.v0.u.checkArgument(cArr2[i10] < cArr[i11]);
                }
                i10 = i11;
            }
        }

        @Override // io.odeeo.internal.v0.d, io.odeeo.internal.v0.v
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        @Override // io.odeeo.internal.v0.d
        public boolean matches(char c10) {
            int iBinarySearch = Arrays.binarySearch(this.f75420b, c10);
            if (iBinarySearch >= 0) {
                return true;
            }
            int i10 = (~iBinarySearch) - 1;
            return i10 >= 0 && c10 <= this.f75421c[i10];
        }

        @Override // io.odeeo.internal.v0.d
        public String toString() {
            return this.f75419a;
        }
    }

    public static final class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d f75422a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d f75423b;

        public b(d dVar, d dVar2) {
            this.f75422a = (d) io.odeeo.internal.v0.u.checkNotNull(dVar);
            this.f75423b = (d) io.odeeo.internal.v0.u.checkNotNull(dVar2);
        }

        @Override // io.odeeo.internal.v0.d
        public void a(BitSet bitSet) {
            BitSet bitSet2 = new BitSet();
            this.f75422a.a(bitSet2);
            BitSet bitSet3 = new BitSet();
            this.f75423b.a(bitSet3);
            bitSet2.and(bitSet3);
            bitSet.or(bitSet2);
        }

        @Override // io.odeeo.internal.v0.d, io.odeeo.internal.v0.v
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        @Override // io.odeeo.internal.v0.d
        public boolean matches(char c10) {
            return this.f75422a.matches(c10) && this.f75423b.matches(c10);
        }

        @Override // io.odeeo.internal.v0.d
        public String toString() {
            return "CharMatcher.and(" + this.f75422a + ", " + this.f75423b + ")";
        }
    }

    public static final class b0 extends a0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final b0 f75424d = new b0();

        public b0() {
            super("CharMatcher.singleWidth()", "\u0000־א׳\u0600ݐ\u0e00Ḁ℀ﭐﹰ｡".toCharArray(), "ӹ־ת״ۿݿ\u0e7f₯℺﷿\ufeffￜ".toCharArray());
        }
    }

    public static final class c extends v {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f75425b = new c();

        public c() {
            super("CharMatcher.any()");
        }

        @Override // io.odeeo.internal.v0.d
        public d and(d dVar) {
            return (d) io.odeeo.internal.v0.u.checkNotNull(dVar);
        }

        @Override // io.odeeo.internal.v0.d
        public String collapseFrom(CharSequence charSequence, char c10) {
            return charSequence.length() == 0 ? "" : String.valueOf(c10);
        }

        @Override // io.odeeo.internal.v0.d
        public int countIn(CharSequence charSequence) {
            return charSequence.length();
        }

        @Override // io.odeeo.internal.v0.d
        public int indexIn(CharSequence charSequence) {
            return charSequence.length() == 0 ? -1 : 0;
        }

        @Override // io.odeeo.internal.v0.d
        public int lastIndexIn(CharSequence charSequence) {
            return charSequence.length() - 1;
        }

        @Override // io.odeeo.internal.v0.d
        public boolean matches(char c10) {
            return true;
        }

        @Override // io.odeeo.internal.v0.d
        public boolean matchesAllOf(CharSequence charSequence) {
            io.odeeo.internal.v0.u.checkNotNull(charSequence);
            return true;
        }

        @Override // io.odeeo.internal.v0.d
        public boolean matchesNoneOf(CharSequence charSequence) {
            return charSequence.length() == 0;
        }

        @Override // io.odeeo.internal.v0.d.i, io.odeeo.internal.v0.d
        public d negate() {
            return d.none();
        }

        @Override // io.odeeo.internal.v0.d
        public d or(d dVar) {
            io.odeeo.internal.v0.u.checkNotNull(dVar);
            return this;
        }

        @Override // io.odeeo.internal.v0.d
        public String removeFrom(CharSequence charSequence) {
            io.odeeo.internal.v0.u.checkNotNull(charSequence);
            return "";
        }

        @Override // io.odeeo.internal.v0.d
        public String replaceFrom(CharSequence charSequence, char c10) {
            char[] cArr = new char[charSequence.length()];
            Arrays.fill(cArr, c10);
            return new String(cArr);
        }

        @Override // io.odeeo.internal.v0.d
        public String trimFrom(CharSequence charSequence) {
            io.odeeo.internal.v0.u.checkNotNull(charSequence);
            return "";
        }

        @Override // io.odeeo.internal.v0.d
        public int indexIn(CharSequence charSequence, int i10) {
            int length = charSequence.length();
            io.odeeo.internal.v0.u.checkPositionIndex(i10, length);
            if (i10 == length) {
                return -1;
            }
            return i10;
        }

        @Override // io.odeeo.internal.v0.d
        public String replaceFrom(CharSequence charSequence, CharSequence charSequence2) {
            StringBuilder sb2 = new StringBuilder(charSequence.length() * charSequence2.length());
            for (int i10 = 0; i10 < charSequence.length(); i10++) {
                sb2.append(charSequence2);
            }
            return sb2.toString();
        }
    }

    public static final class c0 extends v {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f75426b = Integer.numberOfLeadingZeros(31);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c0 f75427c = new c0();

        public c0() {
            super("CharMatcher.whitespace()");
        }

        @Override // io.odeeo.internal.v0.d
        public void a(BitSet bitSet) {
            for (int i10 = 0; i10 < 32; i10++) {
                bitSet.set("\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001  \f\u2009\u3000\u2004\u3000\u3000\u2028\n \u3000".charAt(i10));
            }
        }

        @Override // io.odeeo.internal.v0.d
        public boolean matches(char c10) {
            return "\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001  \f\u2009\u3000\u2004\u3000\u3000\u2028\n \u3000".charAt((48906 * c10) >>> f75426b) == c10;
        }
    }

    /* JADX INFO: renamed from: io.odeeo.internal.v0.d$d, reason: collision with other inner class name */
    public static final class C1021d extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final char[] f75428a;

        public C1021d(CharSequence charSequence) {
            char[] charArray = charSequence.toString().toCharArray();
            this.f75428a = charArray;
            Arrays.sort(charArray);
        }

        @Override // io.odeeo.internal.v0.d
        public void a(BitSet bitSet) {
            for (char c10 : this.f75428a) {
                bitSet.set(c10);
            }
        }

        @Override // io.odeeo.internal.v0.d, io.odeeo.internal.v0.v
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        @Override // io.odeeo.internal.v0.d
        public boolean matches(char c10) {
            return Arrays.binarySearch(this.f75428a, c10) >= 0;
        }

        @Override // io.odeeo.internal.v0.d
        public String toString() {
            StringBuilder sb2 = new StringBuilder("CharMatcher.anyOf(\"");
            for (char c10 : this.f75428a) {
                sb2.append(d.b(c10));
            }
            sb2.append("\")");
            return sb2.toString();
        }
    }

    public static final class e extends v {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f75429b = new e();

        public e() {
            super("CharMatcher.ascii()");
        }

        @Override // io.odeeo.internal.v0.d
        public boolean matches(char c10) {
            return c10 <= 127;
        }
    }

    public static final class f extends v {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final BitSet f75430b;

        public /* synthetic */ f(BitSet bitSet, String str, a aVar) {
            this(bitSet, str);
        }

        @Override // io.odeeo.internal.v0.d
        public void a(BitSet bitSet) {
            bitSet.or(this.f75430b);
        }

        @Override // io.odeeo.internal.v0.d
        public boolean matches(char c10) {
            return this.f75430b.get(c10);
        }

        public f(BitSet bitSet, String str) {
            super(str);
            this.f75430b = bitSet.length() + 64 < bitSet.size() ? (BitSet) bitSet.clone() : bitSet;
        }
    }

    public static final class g extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f75431a = new g();

        @Override // io.odeeo.internal.v0.d, io.odeeo.internal.v0.v
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        @Override // io.odeeo.internal.v0.d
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

        @Override // io.odeeo.internal.v0.d
        public String toString() {
            return "CharMatcher.breakingWhitespace()";
        }
    }

    public static final class h extends a0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final h f75432d = new h();

        public h() {
            super("CharMatcher.digit()", c(), b());
        }

        public static char[] b() {
            char[] cArr = new char[37];
            for (int i10 = 0; i10 < 37; i10++) {
                cArr[i10] = (char) ("0٠۰߀०০੦૦୦௦౦೦൦෦๐໐༠၀႐០᠐᥆᧐᪀᪐᭐᮰᱀᱐꘠꣐꤀꧐꧰꩐꯰０".charAt(i10) + '\t');
            }
            return cArr;
        }

        public static char[] c() {
            return "0٠۰߀०০੦૦୦௦౦೦൦෦๐໐༠၀႐០᠐᥆᧐᪀᪐᭐᮰᱀᱐꘠꣐꤀꧐꧰꩐꯰０".toCharArray();
        }
    }

    public static abstract class i extends d {
        @Override // io.odeeo.internal.v0.d, io.odeeo.internal.v0.v
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        @Override // io.odeeo.internal.v0.d
        public d negate() {
            return new x(this);
        }

        @Override // io.odeeo.internal.v0.d
        public final d precomputed() {
            return this;
        }
    }

    public static final class j extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final io.odeeo.internal.v0.v<? super Character> f75433a;

        public j(io.odeeo.internal.v0.v<? super Character> vVar) {
            this.f75433a = (io.odeeo.internal.v0.v) io.odeeo.internal.v0.u.checkNotNull(vVar);
        }

        @Override // io.odeeo.internal.v0.d
        public boolean matches(char c10) {
            return this.f75433a.apply(Character.valueOf(c10));
        }

        @Override // io.odeeo.internal.v0.d
        public String toString() {
            return "CharMatcher.forPredicate(" + this.f75433a + ")";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.odeeo.internal.v0.d, io.odeeo.internal.v0.v
        public boolean apply(Character ch) {
            return this.f75433a.apply(io.odeeo.internal.v0.u.checkNotNull(ch));
        }
    }

    public static final class k extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final char f75434a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final char f75435b;

        public k(char c10, char c11) {
            io.odeeo.internal.v0.u.checkArgument(c11 >= c10);
            this.f75434a = c10;
            this.f75435b = c11;
        }

        @Override // io.odeeo.internal.v0.d
        public void a(BitSet bitSet) {
            bitSet.set(this.f75434a, this.f75435b + 1);
        }

        @Override // io.odeeo.internal.v0.d
        public boolean matches(char c10) {
            return this.f75434a <= c10 && c10 <= this.f75435b;
        }

        @Override // io.odeeo.internal.v0.d
        public String toString() {
            return "CharMatcher.inRange('" + d.b(this.f75434a) + "', '" + d.b(this.f75435b) + "')";
        }
    }

    public static final class l extends a0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final l f75436d = new l();

        public l() {
            super("CharMatcher.invisible()", "\u0000\u007f\u00ad\u0600\u061c\u06dd\u070f\u08e2\u1680\u180e\u2000\u2028\u205f\u2066\u3000\ud800\ufeff\ufff9".toCharArray(), "  \u00ad\u0605\u061c\u06dd\u070f\u08e2\u1680\u180e\u200f \u2064\u206f\u3000\uf8ff\ufeff\ufffb".toCharArray());
        }
    }

    public static final class m extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final char f75437a;

        public m(char c10) {
            this.f75437a = c10;
        }

        @Override // io.odeeo.internal.v0.d
        public void a(BitSet bitSet) {
            bitSet.set(this.f75437a);
        }

        @Override // io.odeeo.internal.v0.d
        public d and(d dVar) {
            return dVar.matches(this.f75437a) ? this : d.none();
        }

        @Override // io.odeeo.internal.v0.d
        public boolean matches(char c10) {
            return c10 == this.f75437a;
        }

        @Override // io.odeeo.internal.v0.d.i, io.odeeo.internal.v0.d
        public d negate() {
            return d.isNot(this.f75437a);
        }

        @Override // io.odeeo.internal.v0.d
        public d or(d dVar) {
            return dVar.matches(this.f75437a) ? dVar : super.or(dVar);
        }

        @Override // io.odeeo.internal.v0.d
        public String replaceFrom(CharSequence charSequence, char c10) {
            return charSequence.toString().replace(this.f75437a, c10);
        }

        @Override // io.odeeo.internal.v0.d
        public String toString() {
            return "CharMatcher.is('" + d.b(this.f75437a) + "')";
        }
    }

    public static final class n extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final char f75438a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final char f75439b;

        public n(char c10, char c11) {
            this.f75438a = c10;
            this.f75439b = c11;
        }

        @Override // io.odeeo.internal.v0.d
        public void a(BitSet bitSet) {
            bitSet.set(this.f75438a);
            bitSet.set(this.f75439b);
        }

        @Override // io.odeeo.internal.v0.d
        public boolean matches(char c10) {
            return c10 == this.f75438a || c10 == this.f75439b;
        }

        @Override // io.odeeo.internal.v0.d
        public String toString() {
            return "CharMatcher.anyOf(\"" + d.b(this.f75438a) + d.b(this.f75439b) + "\")";
        }
    }

    public static final class o extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final char f75440a;

        public o(char c10) {
            this.f75440a = c10;
        }

        @Override // io.odeeo.internal.v0.d
        public void a(BitSet bitSet) {
            bitSet.set(0, this.f75440a);
            bitSet.set(this.f75440a + 1, 65536);
        }

        @Override // io.odeeo.internal.v0.d
        public d and(d dVar) {
            return dVar.matches(this.f75440a) ? super.and(dVar) : dVar;
        }

        @Override // io.odeeo.internal.v0.d
        public boolean matches(char c10) {
            return c10 != this.f75440a;
        }

        @Override // io.odeeo.internal.v0.d.i, io.odeeo.internal.v0.d
        public d negate() {
            return d.is(this.f75440a);
        }

        @Override // io.odeeo.internal.v0.d
        public d or(d dVar) {
            return dVar.matches(this.f75440a) ? d.any() : this;
        }

        @Override // io.odeeo.internal.v0.d
        public String toString() {
            return "CharMatcher.isNot('" + d.b(this.f75440a) + "')";
        }
    }

    public static final class p extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p f75441a = new p();

        @Override // io.odeeo.internal.v0.d, io.odeeo.internal.v0.v
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        @Override // io.odeeo.internal.v0.d
        public boolean matches(char c10) {
            return Character.isDigit(c10);
        }

        @Override // io.odeeo.internal.v0.d
        public String toString() {
            return "CharMatcher.javaDigit()";
        }
    }

    public static final class q extends v {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final q f75442b = new q();

        public q() {
            super("CharMatcher.javaIsoControl()");
        }

        @Override // io.odeeo.internal.v0.d
        public boolean matches(char c10) {
            return c10 <= 31 || (c10 >= 127 && c10 <= 159);
        }
    }

    public static final class r extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final r f75443a = new r();

        @Override // io.odeeo.internal.v0.d, io.odeeo.internal.v0.v
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        @Override // io.odeeo.internal.v0.d
        public boolean matches(char c10) {
            return Character.isLetter(c10);
        }

        @Override // io.odeeo.internal.v0.d
        public String toString() {
            return "CharMatcher.javaLetter()";
        }
    }

    public static final class s extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final s f75444a = new s();

        @Override // io.odeeo.internal.v0.d, io.odeeo.internal.v0.v
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        @Override // io.odeeo.internal.v0.d
        public boolean matches(char c10) {
            return Character.isLetterOrDigit(c10);
        }

        @Override // io.odeeo.internal.v0.d
        public String toString() {
            return "CharMatcher.javaLetterOrDigit()";
        }
    }

    public static final class t extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final t f75445a = new t();

        @Override // io.odeeo.internal.v0.d, io.odeeo.internal.v0.v
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        @Override // io.odeeo.internal.v0.d
        public boolean matches(char c10) {
            return Character.isLowerCase(c10);
        }

        @Override // io.odeeo.internal.v0.d
        public String toString() {
            return "CharMatcher.javaLowerCase()";
        }
    }

    public static final class u extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final u f75446a = new u();

        @Override // io.odeeo.internal.v0.d, io.odeeo.internal.v0.v
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        @Override // io.odeeo.internal.v0.d
        public boolean matches(char c10) {
            return Character.isUpperCase(c10);
        }

        @Override // io.odeeo.internal.v0.d
        public String toString() {
            return "CharMatcher.javaUpperCase()";
        }
    }

    public static abstract class v extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f75447a;

        public v(String str) {
            this.f75447a = (String) io.odeeo.internal.v0.u.checkNotNull(str);
        }

        @Override // io.odeeo.internal.v0.d
        public final String toString() {
            return this.f75447a;
        }
    }

    public static class w extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d f75448a;

        public w(d dVar) {
            this.f75448a = (d) io.odeeo.internal.v0.u.checkNotNull(dVar);
        }

        @Override // io.odeeo.internal.v0.d
        public void a(BitSet bitSet) {
            BitSet bitSet2 = new BitSet();
            this.f75448a.a(bitSet2);
            bitSet2.flip(0, 65536);
            bitSet.or(bitSet2);
        }

        @Override // io.odeeo.internal.v0.d, io.odeeo.internal.v0.v
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        @Override // io.odeeo.internal.v0.d
        public int countIn(CharSequence charSequence) {
            return charSequence.length() - this.f75448a.countIn(charSequence);
        }

        @Override // io.odeeo.internal.v0.d
        public boolean matches(char c10) {
            return !this.f75448a.matches(c10);
        }

        @Override // io.odeeo.internal.v0.d
        public boolean matchesAllOf(CharSequence charSequence) {
            return this.f75448a.matchesNoneOf(charSequence);
        }

        @Override // io.odeeo.internal.v0.d
        public boolean matchesNoneOf(CharSequence charSequence) {
            return this.f75448a.matchesAllOf(charSequence);
        }

        @Override // io.odeeo.internal.v0.d
        public d negate() {
            return this.f75448a;
        }

        @Override // io.odeeo.internal.v0.d
        public String toString() {
            return this.f75448a + ".negate()";
        }
    }

    public static class x extends w {
        public x(d dVar) {
            super(dVar);
        }

        @Override // io.odeeo.internal.v0.d
        public final d precomputed() {
            return this;
        }
    }

    public static final class y extends v {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final y f75449b = new y();

        public y() {
            super("CharMatcher.none()");
        }

        @Override // io.odeeo.internal.v0.d
        public d and(d dVar) {
            io.odeeo.internal.v0.u.checkNotNull(dVar);
            return this;
        }

        @Override // io.odeeo.internal.v0.d
        public String collapseFrom(CharSequence charSequence, char c10) {
            return charSequence.toString();
        }

        @Override // io.odeeo.internal.v0.d
        public int countIn(CharSequence charSequence) {
            io.odeeo.internal.v0.u.checkNotNull(charSequence);
            return 0;
        }

        @Override // io.odeeo.internal.v0.d
        public int indexIn(CharSequence charSequence) {
            io.odeeo.internal.v0.u.checkNotNull(charSequence);
            return -1;
        }

        @Override // io.odeeo.internal.v0.d
        public int lastIndexIn(CharSequence charSequence) {
            io.odeeo.internal.v0.u.checkNotNull(charSequence);
            return -1;
        }

        @Override // io.odeeo.internal.v0.d
        public boolean matches(char c10) {
            return false;
        }

        @Override // io.odeeo.internal.v0.d
        public boolean matchesAllOf(CharSequence charSequence) {
            return charSequence.length() == 0;
        }

        @Override // io.odeeo.internal.v0.d
        public boolean matchesNoneOf(CharSequence charSequence) {
            io.odeeo.internal.v0.u.checkNotNull(charSequence);
            return true;
        }

        @Override // io.odeeo.internal.v0.d.i, io.odeeo.internal.v0.d
        public d negate() {
            return d.any();
        }

        @Override // io.odeeo.internal.v0.d
        public d or(d dVar) {
            return (d) io.odeeo.internal.v0.u.checkNotNull(dVar);
        }

        @Override // io.odeeo.internal.v0.d
        public String removeFrom(CharSequence charSequence) {
            return charSequence.toString();
        }

        @Override // io.odeeo.internal.v0.d
        public String replaceFrom(CharSequence charSequence, char c10) {
            return charSequence.toString();
        }

        @Override // io.odeeo.internal.v0.d
        public String trimFrom(CharSequence charSequence) {
            return charSequence.toString();
        }

        @Override // io.odeeo.internal.v0.d
        public String trimLeadingFrom(CharSequence charSequence) {
            return charSequence.toString();
        }

        @Override // io.odeeo.internal.v0.d
        public String trimTrailingFrom(CharSequence charSequence) {
            return charSequence.toString();
        }

        @Override // io.odeeo.internal.v0.d
        public int indexIn(CharSequence charSequence, int i10) {
            io.odeeo.internal.v0.u.checkPositionIndex(i10, charSequence.length());
            return -1;
        }

        @Override // io.odeeo.internal.v0.d
        public String replaceFrom(CharSequence charSequence, CharSequence charSequence2) {
            io.odeeo.internal.v0.u.checkNotNull(charSequence2);
            return charSequence.toString();
        }
    }

    public static final class z extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d f75450a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d f75451b;

        public z(d dVar, d dVar2) {
            this.f75450a = (d) io.odeeo.internal.v0.u.checkNotNull(dVar);
            this.f75451b = (d) io.odeeo.internal.v0.u.checkNotNull(dVar2);
        }

        @Override // io.odeeo.internal.v0.d
        public void a(BitSet bitSet) {
            this.f75450a.a(bitSet);
            this.f75451b.a(bitSet);
        }

        @Override // io.odeeo.internal.v0.d, io.odeeo.internal.v0.v
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        @Override // io.odeeo.internal.v0.d
        public boolean matches(char c10) {
            return this.f75450a.matches(c10) || this.f75451b.matches(c10);
        }

        @Override // io.odeeo.internal.v0.d
        public String toString() {
            return "CharMatcher.or(" + this.f75450a + ", " + this.f75451b + ")";
        }
    }

    public static boolean a(int i10, int i11) {
        return i10 <= 1023 && i11 > i10 * 64;
    }

    public static d any() {
        return c.f75425b;
    }

    public static d anyOf(CharSequence charSequence) {
        int length = charSequence.length();
        return length != 0 ? length != 1 ? length != 2 ? new C1021d(charSequence) : a(charSequence.charAt(0), charSequence.charAt(1)) : is(charSequence.charAt(0)) : none();
    }

    public static d ascii() {
        return e.f75429b;
    }

    public static String b(char c10) {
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

    public static d breakingWhitespace() {
        return g.f75431a;
    }

    @Deprecated
    public static d digit() {
        return h.f75432d;
    }

    public static d forPredicate(io.odeeo.internal.v0.v<? super Character> vVar) {
        return vVar instanceof d ? (d) vVar : new j(vVar);
    }

    public static d inRange(char c10, char c11) {
        return new k(c10, c11);
    }

    @Deprecated
    public static d invisible() {
        return l.f75436d;
    }

    public static d is(char c10) {
        return new m(c10);
    }

    public static d isNot(char c10) {
        return new o(c10);
    }

    @Deprecated
    public static d javaDigit() {
        return p.f75441a;
    }

    public static d javaIsoControl() {
        return q.f75442b;
    }

    @Deprecated
    public static d javaLetter() {
        return r.f75443a;
    }

    @Deprecated
    public static d javaLetterOrDigit() {
        return s.f75444a;
    }

    @Deprecated
    public static d javaLowerCase() {
        return t.f75445a;
    }

    @Deprecated
    public static d javaUpperCase() {
        return u.f75446a;
    }

    public static d none() {
        return y.f75449b;
    }

    public static d noneOf(CharSequence charSequence) {
        return anyOf(charSequence).negate();
    }

    @Deprecated
    public static d singleWidth() {
        return b0.f75424d;
    }

    public static d whitespace() {
        return c0.f75427c;
    }

    public d and(d dVar) {
        return new b(this, dVar);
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
                    return a(charSequence, i10 + 1, length, c10, sb2, true);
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

    public d negate() {
        return new w(this);
    }

    public d or(d dVar) {
        return new z(this, dVar);
    }

    public d precomputed() {
        return io.odeeo.internal.v0.t.a(this);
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
        return a(charSequence, i11, i13, c10, new StringBuilder(i13 - i11), false);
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

    @Override // io.odeeo.internal.v0.v
    @Deprecated
    public boolean apply(Character ch) {
        return matches(ch.charValue());
    }

    public int indexIn(CharSequence charSequence, int i10) {
        int length = charSequence.length();
        io.odeeo.internal.v0.u.checkPositionIndex(i10, length);
        while (i10 < length) {
            if (matches(charSequence.charAt(i10))) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public d a() {
        String strSubstring;
        BitSet bitSet = new BitSet();
        a(bitSet);
        int iCardinality = bitSet.cardinality();
        if (iCardinality * 2 <= 65536) {
            return a(iCardinality, bitSet, toString());
        }
        bitSet.flip(0, 65536);
        int i10 = 65536 - iCardinality;
        String string = toString();
        if (!string.endsWith(".negate()")) {
            strSubstring = string + ".negate()";
        } else {
            strSubstring = string.substring(0, string.length() - 9);
        }
        return new a(a(i10, bitSet, strSubstring), string);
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

    public static d a(int i10, BitSet bitSet, String str) {
        if (i10 == 0) {
            return none();
        }
        if (i10 == 1) {
            return is((char) bitSet.nextSetBit(0));
        }
        if (i10 != 2) {
            return a(i10, bitSet.length()) ? io.odeeo.internal.v0.y.a(bitSet, str) : new f(bitSet, str, null);
        }
        char cNextSetBit = (char) bitSet.nextSetBit(0);
        return a(cNextSetBit, (char) bitSet.nextSetBit(cNextSetBit + 1));
    }

    public void a(BitSet bitSet) {
        for (int i10 = 65535; i10 >= 0; i10--) {
            if (matches((char) i10)) {
                bitSet.set(i10);
            }
        }
    }

    public final String a(CharSequence charSequence, int i10, int i11, char c10, StringBuilder sb2, boolean z10) {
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

    public static n a(char c10, char c11) {
        return new n(c10, c11);
    }
}
