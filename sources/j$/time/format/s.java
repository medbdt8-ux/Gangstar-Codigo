package j$.time.format;

import java.util.Calendar;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class s extends j {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private char f77120g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f77121h;

    s(char c10, int i10, int i11, int i12, int i13) {
        super(null, i11, i12, G.NOT_NEGATIVE, i13);
        this.f77120g = c10;
        this.f77121h = i10;
    }

    @Override // j$.time.format.j
    final j e() {
        if (this.f77093e == -1) {
            return this;
        }
        return new s(this.f77120g, this.f77121h, this.f77090b, this.f77091c, -1);
    }

    @Override // j$.time.format.j
    final j f(int i10) {
        int i11 = this.f77093e + i10;
        return new s(this.f77120g, this.f77121h, this.f77090b, this.f77091c, i11);
    }

    @Override // j$.time.format.j, j$.time.format.InterfaceC4107f
    public final boolean p(z zVar, StringBuilder sb2) {
        return g(zVar.c()).p(zVar, sb2);
    }

    @Override // j$.time.format.j, j$.time.format.InterfaceC4107f
    public final int r(w wVar, CharSequence charSequence, int i10) {
        return g(wVar.i()).r(wVar, charSequence, i10);
    }

    private j g(Locale locale) {
        j$.time.temporal.q qVarI;
        j$.time.temporal.t tVar = j$.time.temporal.x.f77231h;
        Objects.requireNonNull(locale, "locale");
        j$.time.temporal.x xVarG = j$.time.temporal.x.g(j$.time.e.SUNDAY.C(r7.getFirstDayOfWeek() - 1), Calendar.getInstance(new Locale(locale.getLanguage(), locale.getCountry())).getMinimalDaysInFirstWeek());
        char c10 = this.f77120g;
        if (c10 == 'W') {
            qVarI = xVarG.i();
        } else {
            if (c10 == 'Y') {
                j$.time.temporal.q qVarH = xVarG.h();
                int i10 = this.f77121h;
                if (i10 == 2) {
                    return new p(qVarH, p.f77113h, this.f77093e);
                }
                return new j(qVarH, i10, 19, i10 < 4 ? G.NORMAL : G.EXCEEDS_PAD, this.f77093e);
            }
            if (c10 == 'c' || c10 == 'e') {
                qVarI = xVarG.d();
            } else if (c10 == 'w') {
                qVarI = xVarG.j();
            } else {
                throw new IllegalStateException("unreachable");
            }
        }
        return new j(qVarI, this.f77090b, this.f77091c, G.NOT_NEGATIVE, this.f77093e);
    }

    @Override // j$.time.format.j
    public final String toString() {
        StringBuilder sb2 = new StringBuilder(30);
        sb2.append("Localized(");
        int i10 = this.f77121h;
        char c10 = this.f77120g;
        if (c10 != 'Y') {
            if (c10 == 'W') {
                sb2.append("WeekOfMonth");
            } else if (c10 == 'c' || c10 == 'e') {
                sb2.append("DayOfWeek");
            } else if (c10 == 'w') {
                sb2.append("WeekOfWeekBasedYear");
            }
            sb2.append(",");
            sb2.append(i10);
        } else if (i10 == 1) {
            sb2.append("WeekBasedYear");
        } else if (i10 == 2) {
            sb2.append("ReducedValue(WeekBasedYear,2,2,2000-01-01)");
        } else {
            sb2.append("WeekBasedYear,");
            sb2.append(i10);
            sb2.append(",19,");
            sb2.append(i10 < 4 ? G.NORMAL : G.EXCEEDS_PAD);
        }
        sb2.append(")");
        return sb2.toString();
    }
}
