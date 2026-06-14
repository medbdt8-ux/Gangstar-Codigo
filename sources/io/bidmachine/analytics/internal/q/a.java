package io.bidmachine.analytics.internal.q;

import java.util.Collection;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f56113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0809a f56114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C0809a f56115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final kotlin.f f56116d = kotlin.g.lazy(new c());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final kotlin.f f56117e = kotlin.g.lazy(new b());

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$a, reason: collision with other inner class name */
    public static final class C0809a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f56118a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f56119b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f56120c;

        public C0809a(List list, List list2, List list3) {
            this.f56118a = list;
            this.f56119b = list2;
            this.f56120c = list3;
        }

        public final C0809a a(List list, List list2, List list3) {
            return new C0809a(list, list2, list3);
        }

        public final List b() {
            return this.f56120c;
        }

        public final List c() {
            return this.f56119b;
        }

        public final boolean d() {
            return this.f56118a.isEmpty() && this.f56119b.isEmpty() && this.f56120c.isEmpty();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0809a)) {
                return false;
            }
            C0809a c0809a = (C0809a) obj;
            return Intrinsics.areEqual(this.f56118a, c0809a.f56118a) && Intrinsics.areEqual(this.f56119b, c0809a.f56119b) && Intrinsics.areEqual(this.f56120c, c0809a.f56120c);
        }

        public int hashCode() {
            return (((this.f56118a.hashCode() * 31) + this.f56119b.hashCode()) * 31) + this.f56120c.hashCode();
        }

        public String toString() {
            return super.toString();
        }

        public static /* synthetic */ C0809a a(C0809a c0809a, List list, List list2, List list3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                list = c0809a.f56118a;
            }
            if ((i10 & 2) != 0) {
                list2 = c0809a.f56119b;
            }
            if ((i10 & 4) != 0) {
                list3 = c0809a.f56120c;
            }
            return c0809a.a(list, list2, list3);
        }

        public final List a() {
            return this.f56118a;
        }

        public /* synthetic */ C0809a(List list, List list2, List list3, int i10, l lVar) {
            this((i10 & 1) != 0 ? b0.emptyList() : list, (i10 & 2) != 0 ? b0.emptyList() : list2, (i10 & 4) != 0 ? b0.emptyList() : list3);
        }
    }

    static final class b extends Lambda implements oc.a {
        b() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return a.this.d().hashCode() + '_' + b0.joinToString$default(b0.listOf((Object[]) new Integer[]{Integer.valueOf(a.this.c().a().size()), Integer.valueOf(a.this.c().c().size()), Integer.valueOf(a.this.c().b().size()), Integer.valueOf(a.this.e().a().size()), Integer.valueOf(a.this.e().c().size()), Integer.valueOf(a.this.e().b().size())}), "_", null, null, 0, null, null, 62, null);
        }
    }

    static final class c extends Lambda implements oc.a {
        c() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            a aVar = a.this;
            jSONObject.put("ver", aVar.a());
            jSONObject.put("iaa", new JSONArray((Collection) aVar.c().a()));
            jSONObject.put("iah", new JSONArray((Collection) aVar.c().c()));
            jSONObject.put("iad", new JSONArray((Collection) aVar.c().b()));
            jSONObject.put("sua", new JSONArray((Collection) aVar.e().a()));
            jSONObject.put("suh", new JSONArray((Collection) aVar.e().c()));
            jSONObject.put("sud", new JSONArray((Collection) aVar.e().b()));
            return jSONObject.toString();
        }
    }

    public a(String str, C0809a c0809a, C0809a c0809a2) {
        this.f56113a = str;
        this.f56114b = c0809a;
        this.f56115c = c0809a2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String d() {
        return (String) this.f56116d.getValue();
    }

    public final String b() {
        return (String) this.f56117e.getValue();
    }

    public final C0809a c() {
        return this.f56114b;
    }

    public final C0809a e() {
        return this.f56115c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.f56113a, aVar.f56113a) && Intrinsics.areEqual(this.f56114b, aVar.f56114b) && Intrinsics.areEqual(this.f56115c, aVar.f56115c);
    }

    public final boolean f() {
        return this.f56114b.d() && this.f56115c.d();
    }

    public int hashCode() {
        return (((this.f56113a.hashCode() * 31) + this.f56114b.hashCode()) * 31) + this.f56115c.hashCode();
    }

    public String toString() {
        return d();
    }

    public final String a() {
        return this.f56113a;
    }
}
