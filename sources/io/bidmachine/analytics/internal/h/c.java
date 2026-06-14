package io.bidmachine.analytics.internal.h;

import io.bidmachine.analytics.ReaderConfig;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes9.dex */
public interface c {
    void a(List list);

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ReaderConfig.Rule f55951a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f55952b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final io.bidmachine.analytics.internal.g.e f55953c;

        public a(ReaderConfig.Rule rule, String str, io.bidmachine.analytics.internal.g.e eVar) {
            this.f55951a = rule;
            this.f55952b = str;
            this.f55953c = eVar;
        }

        public final String a() {
            return this.f55952b;
        }

        public final io.bidmachine.analytics.internal.g.e b() {
            return this.f55953c;
        }

        public final ReaderConfig.Rule c() {
            return this.f55951a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f55951a, aVar.f55951a) && Intrinsics.areEqual(this.f55952b, aVar.f55952b) && Intrinsics.areEqual(this.f55953c, aVar.f55953c);
        }

        public int hashCode() {
            int iHashCode = this.f55951a.hashCode() * 31;
            String str = this.f55952b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            io.bidmachine.analytics.internal.g.e eVar = this.f55953c;
            return iHashCode2 + (eVar != null ? eVar.hashCode() : 0);
        }

        public String toString() {
            return "Data(rule=" + this.f55951a + ", dataHash=" + this.f55952b + ", error=" + this.f55953c + ')';
        }

        public /* synthetic */ a(ReaderConfig.Rule rule, String str, io.bidmachine.analytics.internal.g.e eVar, int i10, l lVar) {
            this(rule, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : eVar);
        }
    }
}
