package io.bidmachine.analytics.internal.p;

import java.text.ParseException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.text.MatchResult;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0807a f56077c = new C0807a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Regex f56078a = new Regex("^(\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}\\.\\d{3}) ([A-Z])\\/(\\S+)\\(\\s*(\\d+)\\): (.*)$");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f56079b = new i();

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.p.a$a, reason: collision with other inner class name */
    public static final class C0807a {
        public /* synthetic */ C0807a(l lVar) {
            this();
        }

        private C0807a() {
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f56080a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f56081b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f56082c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f56083d;

        public b(long j10, String str, String str2, String str3) {
            this.f56080a = j10;
            this.f56081b = str;
            this.f56082c = str2;
            this.f56083d = str3;
        }

        public final String a() {
            return this.f56082c;
        }

        public final String b() {
            return this.f56083d;
        }

        public final String c() {
            return this.f56081b;
        }

        public final long d() {
            return this.f56080a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f56080a == bVar.f56080a && Intrinsics.areEqual(this.f56081b, bVar.f56081b) && Intrinsics.areEqual(this.f56082c, bVar.f56082c) && Intrinsics.areEqual(this.f56083d, bVar.f56083d);
        }

        public int hashCode() {
            return (((((Long.hashCode(this.f56080a) * 31) + this.f56081b.hashCode()) * 31) + this.f56082c.hashCode()) * 31) + this.f56083d.hashCode();
        }

        public String toString() {
            return super.toString();
        }
    }

    public final b a(String str) throws ParseException {
        MatchResult matchResultFind$default = Regex.find$default(this.f56078a, str, 0, 2, null);
        if (matchResultFind$default == null) {
            return null;
        }
        MatchResult.a destructured = matchResultFind$default.getDestructured();
        String str2 = destructured.getMatch().getGroupValues().get(1);
        String str3 = destructured.getMatch().getGroupValues().get(2);
        String str4 = destructured.getMatch().getGroupValues().get(3);
        String str5 = destructured.getMatch().getGroupValues().get(5);
        Long lA = this.f56079b.a(str2);
        return new b(lA != null ? lA.longValue() : 0L, str4, str3, str5);
    }
}
