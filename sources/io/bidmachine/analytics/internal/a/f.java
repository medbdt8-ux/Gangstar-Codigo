package io.bidmachine.analytics.internal.a;

import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.text.j;

/* JADX INFO: loaded from: classes9.dex */
public final class f implements Comparable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f55901d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f55902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f55903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f55904c;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        public final f a(String str) {
            Object objM8231constructorimpl;
            try {
                Result.a aVar = Result.f77513a;
                if (j.isBlank(str)) {
                    return null;
                }
                List listSplit$default = j.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null);
                if (listSplit$default.isEmpty()) {
                    return null;
                }
                int size = listSplit$default.size();
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                while (i10 < size && i10 <= 6) {
                    if (i10 == 0) {
                        i11 = Integer.parseInt((String) listSplit$default.get(0));
                    } else if (i10 != 1) {
                        i13 = i10 != 2 ? (i13 * 100) + Integer.parseInt((String) listSplit$default.get(i10)) : Integer.parseInt((String) listSplit$default.get(2));
                    } else {
                        i12 = Integer.parseInt((String) listSplit$default.get(1));
                    }
                    i10++;
                }
                objM8231constructorimpl = Result.m8231constructorimpl(new f(i11, i12, i13));
            } catch (Throwable th) {
                Result.a aVar2 = Result.f77513a;
                objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
            }
            return (f) (Result.m8236isFailureimpl(objM8231constructorimpl) ? null : objM8231constructorimpl);
        }

        private a() {
        }
    }

    public f(int i10, int i11, int i12) {
        this.f55902a = i10;
        this.f55903b = i11;
        this.f55904c = i12;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(f fVar) {
        int iCompare = Intrinsics.compare(this.f55902a, fVar.f55902a);
        if (iCompare != 0) {
            return iCompare;
        }
        int iCompare2 = Intrinsics.compare(this.f55903b, fVar.f55903b);
        return iCompare2 != 0 ? iCompare2 : Intrinsics.compare(this.f55904c, fVar.f55904c);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f55902a == fVar.f55902a && this.f55903b == fVar.f55903b && this.f55904c == fVar.f55904c;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f55902a) * 31) + Integer.hashCode(this.f55903b)) * 31) + Integer.hashCode(this.f55904c);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f55902a);
        sb2.append('.');
        sb2.append(this.f55903b);
        sb2.append('.');
        sb2.append(this.f55904c);
        return sb2.toString();
    }
}
