package io.bidmachine.analytics.internal.r;

import java.util.Date;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f56254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EnumC0814a f56255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Date f56256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f56257d;

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.r.a$a, reason: collision with other inner class name */
    public enum EnumC0814a {
        INAPP_CONSUMABLE,
        INAPP_NON_CONSUMABLE,
        SUBS_AUTO_RENEWABLE,
        SUBS_NON_AUTO_RENEWABLE
    }

    public a(String str, EnumC0814a enumC0814a, Date date, boolean z10) {
        this.f56254a = str;
        this.f56255b = enumC0814a;
        this.f56256c = date;
        this.f56257d = z10;
    }

    public final a a(String str, EnumC0814a enumC0814a, Date date, boolean z10) {
        return new a(str, enumC0814a, date, z10);
    }

    public final EnumC0814a b() {
        return this.f56255b;
    }

    public final boolean c() {
        return this.f56257d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.f56254a, aVar.f56254a) && this.f56255b == aVar.f56255b && Intrinsics.areEqual(this.f56256c, aVar.f56256c) && this.f56257d == aVar.f56257d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int hashCode() {
        int iHashCode = ((((this.f56254a.hashCode() * 31) + this.f56255b.hashCode()) * 31) + this.f56256c.hashCode()) * 31;
        boolean z10 = this.f56257d;
        ?? r12 = z10;
        if (z10) {
            r12 = 1;
        }
        return iHashCode + r12;
    }

    public String toString() {
        return super.toString();
    }

    public static /* synthetic */ a a(a aVar, String str, EnumC0814a enumC0814a, Date date, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = aVar.f56254a;
        }
        if ((i10 & 2) != 0) {
            enumC0814a = aVar.f56255b;
        }
        if ((i10 & 4) != 0) {
            date = aVar.f56256c;
        }
        if ((i10 & 8) != 0) {
            z10 = aVar.f56257d;
        }
        return aVar.a(str, enumC0814a, date, z10);
    }

    public final Date a() {
        return this.f56256c;
    }
}
