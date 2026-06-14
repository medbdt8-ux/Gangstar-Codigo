package j$.time.format;

import java.text.ParsePosition;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected String f77103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f77104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected char f77105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected n f77106d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected n f77107e;

    /* synthetic */ n(String str, String str2, n nVar, int i10) {
        this(str, str2, nVar);
    }

    protected boolean c(char c10, char c11) {
        return c10 == c11;
    }

    private n(String str, String str2, n nVar) {
        this.f77103a = str;
        this.f77104b = str2;
        this.f77106d = nVar;
        if (str.isEmpty()) {
            this.f77105c = (char) 65535;
        } else {
            this.f77105c = this.f77103a.charAt(0);
        }
    }

    public static n f(w wVar) {
        return wVar.k() ? new n("", null, null) : new m("", null, null);
    }

    public static n g(Set set, w wVar) {
        n nVarF = f(wVar);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            nVarF.b(str, str);
        }
        return nVarF;
    }

    public final void a(String str, String str2) {
        b(str, str2);
    }

    public final String d(CharSequence charSequence, ParsePosition parsePosition) {
        int index = parsePosition.getIndex();
        int length = charSequence.length();
        if (!h(charSequence, index, length)) {
            return null;
        }
        int length2 = this.f77103a.length() + index;
        n nVar = this.f77106d;
        if (nVar != null && length2 != length) {
            while (true) {
                if (c(nVar.f77105c, charSequence.charAt(length2))) {
                    parsePosition.setIndex(length2);
                    String strD = nVar.d(charSequence, parsePosition);
                    if (strD != null) {
                        return strD;
                    }
                } else {
                    nVar = nVar.f77107e;
                    if (nVar == null) {
                        break;
                    }
                }
            }
        }
        parsePosition.setIndex(length2);
        return this.f77104b;
    }

    protected n e(String str, String str2, n nVar) {
        return new n(str, str2, nVar);
    }

    protected boolean h(CharSequence charSequence, int i10, int i11) {
        if (charSequence instanceof String) {
            return ((String) charSequence).startsWith(this.f77103a, i10);
        }
        int length = this.f77103a.length();
        if (length > i11 - i10) {
            return false;
        }
        int i12 = 0;
        while (true) {
            int i13 = length - 1;
            if (length <= 0) {
                return true;
            }
            int i14 = i12 + 1;
            int i15 = i10 + 1;
            if (!c(this.f77103a.charAt(i12), charSequence.charAt(i10))) {
                return false;
            }
            i10 = i15;
            length = i13;
            i12 = i14;
        }
    }

    private boolean b(String str, String str2) {
        int i10 = 0;
        while (i10 < str.length() && i10 < this.f77103a.length() && c(str.charAt(i10), this.f77103a.charAt(i10))) {
            i10++;
        }
        if (i10 == this.f77103a.length()) {
            if (i10 < str.length()) {
                String strSubstring = str.substring(i10);
                for (n nVar = this.f77106d; nVar != null; nVar = nVar.f77107e) {
                    if (c(nVar.f77105c, strSubstring.charAt(0))) {
                        return nVar.b(strSubstring, str2);
                    }
                }
                n nVarE = e(strSubstring, str2, null);
                nVarE.f77107e = this.f77106d;
                this.f77106d = nVarE;
                return true;
            }
            this.f77104b = str2;
            return true;
        }
        n nVarE2 = e(this.f77103a.substring(i10), this.f77104b, this.f77106d);
        this.f77103a = str.substring(0, i10);
        this.f77106d = nVarE2;
        if (i10 < str.length()) {
            this.f77106d.f77107e = e(str.substring(i10), str2, null);
            this.f77104b = null;
        } else {
            this.f77104b = str2;
        }
        return true;
    }
}
