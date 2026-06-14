package io.ktor.http;

import io.ktor.util.date.Month;
import kotlin.jvm.internal.Intrinsics;
import na.m0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class CookieUtilsKt {

    public static final class a implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f69339a = new a();

        public final Boolean invoke(char c10) {
            return Boolean.valueOf(CookieUtilsKt.isNonDigit(c10));
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Character) obj).charValue());
        }
    }

    public static final class b implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f69340a = new b();

        public final Boolean invoke(char c10) {
            return Boolean.valueOf(CookieUtilsKt.isOctet(c10));
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Character) obj).charValue());
        }
    }

    public static final class c implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f69341a = new c();

        public final Boolean invoke(char c10) {
            return Boolean.valueOf(CookieUtilsKt.isDigit(c10));
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Character) obj).charValue());
        }
    }

    public static final class d implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f69342a = new d();

        public final Boolean invoke(char c10) {
            return Boolean.valueOf(CookieUtilsKt.isDigit(c10));
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Character) obj).charValue());
        }
    }

    public static final class e implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f69343a = new e();

        public final Boolean invoke(char c10) {
            return Boolean.valueOf(c10 == ':');
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Character) obj).charValue());
        }
    }

    public static final class f implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f69344a = new f();

        public final Boolean invoke(char c10) {
            return Boolean.valueOf(c10 == ':');
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Character) obj).charValue());
        }
    }

    public static final class g implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f69345a = new g();

        public final Boolean invoke(char c10) {
            return Boolean.valueOf(CookieUtilsKt.isNonDigit(c10));
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Character) obj).charValue());
        }
    }

    public static final class h implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f69346a = new h();

        public final Boolean invoke(char c10) {
            return Boolean.valueOf(CookieUtilsKt.isOctet(c10));
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Character) obj).charValue());
        }
    }

    public static final class i implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f69347a = new i();

        public final Boolean invoke(char c10) {
            return Boolean.valueOf(CookieUtilsKt.isDigit(c10));
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Character) obj).charValue());
        }
    }

    public static final class j implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f69348a = new j();

        public final Boolean invoke(char c10) {
            return Boolean.valueOf(CookieUtilsKt.isDigit(c10));
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Character) obj).charValue());
        }
    }

    public static final class k implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final k f69349a = new k();

        public final Boolean invoke(char c10) {
            return Boolean.valueOf(CookieUtilsKt.isDigit(c10));
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Character) obj).charValue());
        }
    }

    public static final class l implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final l f69350a = new l();

        public final Boolean invoke(char c10) {
            return Boolean.valueOf(CookieUtilsKt.isDigit(c10));
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Character) obj).charValue());
        }
    }

    public static final class m implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final m f69351a = new m();

        public final Boolean invoke(char c10) {
            return Boolean.valueOf(CookieUtilsKt.isDigit(c10));
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Character) obj).charValue());
        }
    }

    public static final class n implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final n f69352a = new n();

        public final Boolean invoke(char c10) {
            return Boolean.valueOf(CookieUtilsKt.isDigit(c10));
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Character) obj).charValue());
        }
    }

    public static final class o implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final o f69353a = new o();

        public final Boolean invoke(char c10) {
            return Boolean.valueOf(CookieUtilsKt.isNonDigit(c10));
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Character) obj).charValue());
        }
    }

    public static final class p implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p f69354a = new p();

        public final Boolean invoke(char c10) {
            return Boolean.valueOf(CookieUtilsKt.isOctet(c10));
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Character) obj).charValue());
        }
    }

    public static final class q implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final q f69355a = new q();

        public final Boolean invoke(char c10) {
            return Boolean.valueOf(CookieUtilsKt.isDigit(c10));
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Character) obj).charValue());
        }
    }

    public static final class r implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final r f69356a = new r();

        public final Boolean invoke(char c10) {
            return Boolean.valueOf(CookieUtilsKt.isDigit(c10));
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Character) obj).charValue());
        }
    }

    public static final void handleToken(@NotNull na.g gVar, @NotNull String token) {
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        Intrinsics.checkNotNullParameter(token, "token");
        if (gVar.getHours() == null || gVar.getMinutes() == null || gVar.getSeconds() == null) {
            m0 m0Var = new m0(token);
            int index = m0Var.getIndex();
            if (m0Var.accept(i.f69347a)) {
                m0Var.accept(j.f69348a);
                String strSubstring = m0Var.getSource().substring(index, m0Var.getIndex());
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                int i10 = Integer.parseInt(strSubstring);
                if (m0Var.accept(e.f69343a)) {
                    int index2 = m0Var.getIndex();
                    if (m0Var.accept(k.f69349a)) {
                        m0Var.accept(l.f69350a);
                        String strSubstring2 = m0Var.getSource().substring(index2, m0Var.getIndex());
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        int i11 = Integer.parseInt(strSubstring2);
                        if (m0Var.accept(f.f69344a)) {
                            int index3 = m0Var.getIndex();
                            if (m0Var.accept(m.f69351a)) {
                                m0Var.accept(n.f69352a);
                                String strSubstring3 = m0Var.getSource().substring(index3, m0Var.getIndex());
                                Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                                int i12 = Integer.parseInt(strSubstring3);
                                if (m0Var.accept(g.f69345a)) {
                                    m0Var.acceptWhile(h.f69346a);
                                }
                                gVar.setHours(Integer.valueOf(i10));
                                gVar.setMinutes(Integer.valueOf(i11));
                                gVar.setSeconds(Integer.valueOf(i12));
                                return;
                            }
                        }
                    }
                }
            }
        }
        if (gVar.getDayOfMonth() == null) {
            m0 m0Var2 = new m0(token);
            int index4 = m0Var2.getIndex();
            if (m0Var2.accept(c.f69341a)) {
                m0Var2.accept(d.f69342a);
                String strSubstring4 = m0Var2.getSource().substring(index4, m0Var2.getIndex());
                Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                int i13 = Integer.parseInt(strSubstring4);
                if (m0Var2.accept(a.f69339a)) {
                    m0Var2.acceptWhile(b.f69340a);
                }
                gVar.setDayOfMonth(Integer.valueOf(i13));
                return;
            }
        }
        if (gVar.getMonth() == null && token.length() >= 3) {
            for (Month month : Month.getEntries()) {
                if (kotlin.text.j.startsWith(token, month.getValue(), true)) {
                    gVar.setMonth(month);
                    return;
                }
            }
        }
        if (gVar.getYear() == null) {
            m0 m0Var3 = new m0(token);
            int index5 = m0Var3.getIndex();
            for (int i14 = 0; i14 < 2; i14++) {
                if (!m0Var3.accept(q.f69355a)) {
                    return;
                }
            }
            for (int i15 = 0; i15 < 2; i15++) {
                m0Var3.accept(r.f69356a);
            }
            String strSubstring5 = m0Var3.getSource().substring(index5, m0Var3.getIndex());
            Intrinsics.checkNotNullExpressionValue(strSubstring5, "substring(...)");
            int i16 = Integer.parseInt(strSubstring5);
            if (m0Var3.accept(o.f69353a)) {
                m0Var3.acceptWhile(p.f69354a);
            }
            gVar.setYear(Integer.valueOf(i16));
        }
    }

    public static final boolean isDelimiter(char c10) {
        return c10 == '\t' || (' ' <= c10 && c10 < '0') || ((';' <= c10 && c10 < 'A') || (('[' <= c10 && c10 < 'a') || ('{' <= c10 && c10 < 127)));
    }

    public static final boolean isDigit(char c10) {
        return '0' <= c10 && c10 < ':';
    }

    public static final boolean isNonDelimiter(char c10) {
        return (c10 >= 0 && c10 < '\t') || ('\n' <= c10 && c10 < ' ') || (('0' <= c10 && c10 < ':') || c10 == ':' || (('a' <= c10 && c10 < '{') || (('A' <= c10 && c10 < '[') || (127 <= c10 && c10 < 256))));
    }

    public static final boolean isNonDigit(char c10) {
        return (c10 >= 0 && c10 < '0') || ('J' <= c10 && c10 < 256);
    }

    public static final boolean isOctet(char c10) {
        return c10 >= 0 && c10 < 256;
    }

    public static final void otherwise(boolean z10, @NotNull oc.a block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (z10) {
            return;
        }
        block.invoke();
    }

    public static final void tryParseDayOfMonth(@NotNull String str, @NotNull oc.l success) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(success, "success");
        m0 m0Var = new m0(str);
        int index = m0Var.getIndex();
        if (m0Var.accept(c.f69341a)) {
            m0Var.accept(d.f69342a);
            String strSubstring = m0Var.getSource().substring(index, m0Var.getIndex());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            int i10 = Integer.parseInt(strSubstring);
            if (m0Var.accept(a.f69339a)) {
                m0Var.acceptWhile(b.f69340a);
            }
            success.invoke(Integer.valueOf(i10));
        }
    }

    public static final void tryParseMonth(@NotNull String str, @NotNull oc.l success) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(success, "success");
        if (str.length() < 3) {
            return;
        }
        for (Month month : Month.getEntries()) {
            if (kotlin.text.j.startsWith(str, month.getValue(), true)) {
                success.invoke(month);
                return;
            }
        }
    }

    public static final void tryParseTime(@NotNull String str, @NotNull oc.q success) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(success, "success");
        m0 m0Var = new m0(str);
        int index = m0Var.getIndex();
        if (m0Var.accept(i.f69347a)) {
            m0Var.accept(j.f69348a);
            String strSubstring = m0Var.getSource().substring(index, m0Var.getIndex());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            int i10 = Integer.parseInt(strSubstring);
            if (m0Var.accept(e.f69343a)) {
                int index2 = m0Var.getIndex();
                if (m0Var.accept(k.f69349a)) {
                    m0Var.accept(l.f69350a);
                    String strSubstring2 = m0Var.getSource().substring(index2, m0Var.getIndex());
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    int i11 = Integer.parseInt(strSubstring2);
                    if (m0Var.accept(f.f69344a)) {
                        int index3 = m0Var.getIndex();
                        if (m0Var.accept(m.f69351a)) {
                            m0Var.accept(n.f69352a);
                            String strSubstring3 = m0Var.getSource().substring(index3, m0Var.getIndex());
                            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                            int i12 = Integer.parseInt(strSubstring3);
                            if (m0Var.accept(g.f69345a)) {
                                m0Var.acceptWhile(h.f69346a);
                            }
                            success.invoke(Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12));
                        }
                    }
                }
            }
        }
    }

    public static final void tryParseYear(@NotNull String str, @NotNull oc.l success) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(success, "success");
        m0 m0Var = new m0(str);
        int index = m0Var.getIndex();
        for (int i10 = 0; i10 < 2; i10++) {
            if (!m0Var.accept(q.f69355a)) {
                return;
            }
        }
        for (int i11 = 0; i11 < 2; i11++) {
            m0Var.accept(r.f69356a);
        }
        String strSubstring = m0Var.getSource().substring(index, m0Var.getIndex());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        int i12 = Integer.parseInt(strSubstring);
        if (m0Var.accept(o.f69353a)) {
            m0Var.acceptWhile(p.f69354a);
        }
        success.invoke(Integer.valueOf(i12));
    }
}
