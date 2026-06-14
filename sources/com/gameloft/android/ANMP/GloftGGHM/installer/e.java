package com.gameloft.android.ANMP.GloftGGHM.installer;

import com.facebook.internal.security.CertificateUtil;
import java.util.HashMap;
import java.util.Vector;

/* JADX INFO: loaded from: classes5.dex */
class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static HashMap f20134c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f20135d = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Vector f20136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f20137b;

    public e(Long l10) {
        Vector vector = new Vector();
        this.f20136a = vector;
        vector.add(l10);
        this.f20137b = false;
    }

    public void add(Long l10) {
        if (this.f20137b) {
            this.f20136a.add(l10);
            this.f20137b = false;
            return;
        }
        long jLongValue = ((Long) this.f20136a.lastElement()).longValue();
        Vector vector = this.f20136a;
        vector.remove(vector.size() - 1);
        this.f20136a.add(Long.valueOf(l10.longValue() - jLongValue));
        this.f20137b = true;
    }

    public void clear() {
        this.f20136a.clear();
    }

    public String timersToString(boolean z10) {
        Long lValueOf = 0L;
        String str = "";
        for (int i10 = 0; i10 < this.f20136a.size(); i10++) {
            lValueOf = Long.valueOf(lValueOf.longValue() + ((Long) this.f20136a.elementAt(i10)).longValue());
            if (z10) {
                str = str + "\t" + this.f20136a.elementAt(i10) + "\n";
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f20136a.size() > 1 ? "(" + this.f20136a.size() + ") <Average: " + (lValueOf.longValue() / ((long) this.f20136a.size())) + "> " : "");
        sb2.append("<Total Time: ");
        sb2.append(lValueOf);
        sb2.append(">\n");
        sb2.append(str);
        return sb2.toString();
    }

    public String timersToString(int i10, int i11) {
        Long lValueOf = 0L;
        String str = "";
        for (int i12 = 0; i12 < this.f20136a.size(); i12++) {
            lValueOf = Long.valueOf(lValueOf.longValue() + ((Long) this.f20136a.elementAt(i12)).longValue());
            if (i12 >= i10 && i12 < i10 + i11) {
                str = str + "\t" + this.f20136a.elementAt(i12) + "\n";
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f20136a.size() > 1 ? "(" + this.f20136a.size() + ") <Average: " + (lValueOf.longValue() / ((long) this.f20136a.size())) + "> " : "");
        sb2.append("<Total Time: ");
        sb2.append(lValueOf);
        sb2.append("> [");
        sb2.append(i10);
        sb2.append(CertificateUtil.DELIMITER);
        sb2.append(i10 + i11);
        sb2.append("]\n");
        sb2.append(str);
        return sb2.toString();
    }
}
