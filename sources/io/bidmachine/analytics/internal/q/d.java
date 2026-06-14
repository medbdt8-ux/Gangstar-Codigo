package io.bidmachine.analytics.internal.q;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes9.dex */
public interface d extends IInterface {

    public static final class a implements d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final C0813d f56206d = new C0813d(null);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final kotlin.f f56207e = kotlin.g.lazy(c.f56234a);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final b f56208f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final b f56209g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final b f56210h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final b f56211i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final b f56212j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final b f56213k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final b f56214l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final b f56215m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final b f56216n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final b f56217o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final b f56218p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final b f56219q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final b f56220r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final b f56221s;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final IBinder f56222a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private b f56223b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final oc.a f56224c;

        /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.d$a$a, reason: collision with other inner class name */
        static final class C0812a extends Lambda implements oc.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0812a f56225a = new C0812a();

            C0812a() {
                super(0);
            }

            @Override // oc.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Parcel invoke() {
                return Parcel.obtain();
            }
        }

        public static final class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f56226a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final int f56227b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final int f56228c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final int f56229d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private final int f56230e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private final int f56231f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private final int f56232g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private final int f56233h;

            public b(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                this.f56226a = i10;
                this.f56227b = i11;
                this.f56228c = i12;
                this.f56229d = i13;
                this.f56230e = i14;
                this.f56231f = i15;
                this.f56232g = i16;
                this.f56233h = i17;
            }

            public final b a(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                return new b(i10, i11, i12, i13, i14, i15, i16, i17);
            }

            public final int b() {
                return this.f56233h;
            }

            public final int c() {
                return this.f56231f;
            }

            public final int d() {
                return this.f56227b;
            }

            public final int e() {
                return this.f56228c;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return this.f56226a == bVar.f56226a && this.f56227b == bVar.f56227b && this.f56228c == bVar.f56228c && this.f56229d == bVar.f56229d && this.f56230e == bVar.f56230e && this.f56231f == bVar.f56231f && this.f56232g == bVar.f56232g && this.f56233h == bVar.f56233h;
            }

            public final int f() {
                return this.f56232g;
            }

            public final int g() {
                return this.f56230e;
            }

            public final int h() {
                return this.f56226a;
            }

            public int hashCode() {
                return (((((((((((((Integer.hashCode(this.f56226a) * 31) + Integer.hashCode(this.f56227b)) * 31) + Integer.hashCode(this.f56228c)) * 31) + Integer.hashCode(this.f56229d)) * 31) + Integer.hashCode(this.f56230e)) * 31) + Integer.hashCode(this.f56231f)) * 31) + Integer.hashCode(this.f56232g)) * 31) + Integer.hashCode(this.f56233h);
            }

            public String toString() {
                return super.toString();
            }

            public static /* synthetic */ b a(b bVar, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, Object obj) {
                return bVar.a((i18 & 1) != 0 ? bVar.f56226a : i10, (i18 & 2) != 0 ? bVar.f56227b : i11, (i18 & 4) != 0 ? bVar.f56228c : i12, (i18 & 8) != 0 ? bVar.f56229d : i13, (i18 & 16) != 0 ? bVar.f56230e : i14, (i18 & 32) != 0 ? bVar.f56231f : i15, (i18 & 64) != 0 ? bVar.f56232g : i16, (i18 & 128) != 0 ? bVar.f56233h : i17);
            }

            public final int a() {
                return this.f56229d;
            }
        }

        static final class c extends Lambda implements oc.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final c f56234a = new c();

            c() {
                super(0);
            }

            @Override // oc.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return io.bidmachine.analytics.internal.a.e.a("Y29tLmFuZHJvaWQudmVuZGluZy5iaWxsaW5nLklJbkFwcEJpbGxpbmdTZXJ2aWNl");
            }
        }

        /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.d$a$d, reason: collision with other inner class name */
        public static final class C0813d {
            public /* synthetic */ C0813d(l lVar) {
                this();
            }

            public final String a() {
                return (String) a.f56207e.getValue();
            }

            public final b b() {
                return a.f56209g;
            }

            public final b c() {
                return a.f56210h;
            }

            public final b d() {
                return a.f56211i;
            }

            public final b e() {
                return a.f56212j;
            }

            public final b f() {
                return a.f56213k;
            }

            public final b g() {
                return a.f56214l;
            }

            public final b h() {
                return a.f56215m;
            }

            public final b i() {
                return a.f56216n;
            }

            public final b j() {
                return a.f56217o;
            }

            public final b k() {
                return a.f56218p;
            }

            public final b l() {
                return a.f56219q;
            }

            public final b m() {
                return a.f56220r;
            }

            public final b n() {
                return a.f56221s;
            }

            public final b o() {
                return a.f56208f;
            }

            private C0813d() {
            }

            public final b a(io.bidmachine.analytics.internal.a.f fVar) {
                return fVar.compareTo(new io.bidmachine.analytics.internal.a.f(5, 1, 0)) < 0 ? b() : fVar.compareTo(new io.bidmachine.analytics.internal.a.f(5, 2, 0)) < 0 ? c() : fVar.compareTo(new io.bidmachine.analytics.internal.a.f(5, 2, 1)) < 0 ? d() : fVar.compareTo(new io.bidmachine.analytics.internal.a.f(6, 0, 0)) < 0 ? e() : fVar.compareTo(new io.bidmachine.analytics.internal.a.f(6, 0, 1)) < 0 ? f() : fVar.compareTo(new io.bidmachine.analytics.internal.a.f(6, 1, 0)) < 0 ? g() : fVar.compareTo(new io.bidmachine.analytics.internal.a.f(6, 2, 0)) < 0 ? h() : fVar.compareTo(new io.bidmachine.analytics.internal.a.f(6, 2, 1)) < 0 ? i() : fVar.compareTo(new io.bidmachine.analytics.internal.a.f(7, 0, 0)) < 0 ? j() : fVar.compareTo(new io.bidmachine.analytics.internal.a.f(7, 1, 0)) < 0 ? k() : fVar.compareTo(new io.bidmachine.analytics.internal.a.f(7, 1, 1)) < 0 ? l() : fVar.compareTo(new io.bidmachine.analytics.internal.a.f(7, 2, 0)) < 0 ? m() : fVar.compareTo(new io.bidmachine.analytics.internal.a.f(8, 0, 1)) < 0 ? n() : o();
            }
        }

        static {
            b bVar = new b(1, 25, 11, 24, 9, 6, 901, 20);
            f56208f = bVar;
            b bVarA = b.a(bVar, 0, 17, 0, 9, 0, 0, 0, 17, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE, null);
            f56209g = bVarA;
            f56210h = bVarA;
            b bVarA2 = b.a(bVarA, 0, 19, 0, 19, 0, 0, 0, 0, 245, null);
            f56211i = bVarA2;
            f56212j = bVarA2;
            b bVarA3 = b.a(bVarA2, 0, 20, 0, 0, 0, 0, 0, 20, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, null);
            f56213k = bVarA3;
            f56214l = bVarA3;
            b bVarA4 = b.a(bVarA3, 0, 21, 0, 0, 0, 0, 0, 0, 253, null);
            f56215m = bVarA4;
            b bVarA5 = b.a(bVarA4, 0, 22, 0, 0, 0, 0, 0, 0, 253, null);
            f56216n = bVarA5;
            f56217o = bVarA5;
            f56218p = bVarA5;
            b bVarA6 = b.a(bVarA5, 0, 23, 0, 0, 0, 0, 0, 0, 253, null);
            f56219q = bVarA6;
            b bVarA7 = b.a(bVarA6, 0, 23, 0, 0, 0, 0, 0, 0, 253, null);
            f56220r = bVarA7;
            f56221s = b.a(bVarA7, 0, 25, 0, 24, 0, 0, 0, 0, 245, null);
        }

        public a(IBinder iBinder, b bVar, oc.a aVar) {
            this.f56222a = iBinder;
            this.f56223b = bVar;
            this.f56224c = aVar;
        }

        private final Parcel p() {
            Parcel parcel = (Parcel) this.f56224c.invoke();
            parcel.writeInterfaceToken(f56206d.a());
            return parcel;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.f56222a;
        }

        @Override // io.bidmachine.analytics.internal.q.d
        public int a(String str, String str2) {
            Parcel parcelP = p();
            parcelP.writeInt(this.f56223b.d());
            parcelP.writeString(str);
            parcelP.writeString(str2);
            Parcel parcelA = a(this.f56223b.h(), parcelP);
            int i10 = parcelA.readInt();
            parcelA.recycle();
            return i10;
        }

        @Override // io.bidmachine.analytics.internal.q.d
        public Bundle b(String str, String str2, Bundle bundle) {
            Parcel parcelP = p();
            parcelP.writeInt(this.f56223b.c());
            parcelP.writeString(str);
            parcelP.writeString(str2);
            parcelP.writeString(null);
            a(parcelP, bundle);
            Parcel parcelA = a(this.f56223b.g(), parcelP);
            Bundle bundle2 = (Bundle) a(parcelA, Bundle.CREATOR);
            parcelA.recycle();
            return bundle2;
        }

        public /* synthetic */ a(IBinder iBinder, b bVar, oc.a aVar, int i10, l lVar) {
            this(iBinder, bVar, (i10 & 4) != 0 ? C0812a.f56225a : aVar);
        }

        @Override // io.bidmachine.analytics.internal.q.d
        public Bundle a(String str, String str2, Bundle bundle) {
            Parcel parcelP = p();
            parcelP.writeInt(this.f56223b.a());
            parcelP.writeString(str);
            parcelP.writeString(str2);
            parcelP.writeString(null);
            a(parcelP, bundle);
            Parcel parcelA = a(this.f56223b.e(), parcelP);
            Bundle bundle2 = (Bundle) a(parcelA, Bundle.CREATOR);
            parcelA.recycle();
            return bundle2;
        }

        @Override // io.bidmachine.analytics.internal.q.d
        public Bundle a(String str, String str2, Bundle bundle, Bundle bundle2) {
            Parcel parcelP = p();
            parcelP.writeInt(this.f56223b.b());
            parcelP.writeString(str);
            parcelP.writeString(str2);
            a(parcelP, bundle);
            a(parcelP, bundle2);
            Parcel parcelA = a(this.f56223b.f(), parcelP);
            Bundle bundle3 = (Bundle) a(parcelA, Bundle.CREATOR);
            parcelA.recycle();
            return bundle3;
        }

        private final void a(Parcel parcel, Parcelable parcelable) {
            parcel.writeInt(1);
            parcelable.writeToParcel(parcel, 0);
        }

        public final Parcel a(int i10, Parcel parcel) {
            Parcel parcel2 = (Parcel) this.f56224c.invoke();
            try {
                try {
                    this.f56222a.transact(i10, parcel, parcel2, 0);
                    parcel2.readException();
                    return parcel2;
                } catch (RuntimeException e10) {
                    parcel2.recycle();
                    throw e10;
                }
            } finally {
                parcel.recycle();
            }
        }

        private final Parcelable a(Parcel parcel, Parcelable.Creator creator) {
            if (parcel.readInt() == 0) {
                return null;
            }
            Object objCreateFromParcel = creator.createFromParcel(parcel);
            Intrinsics.checkNotNull(objCreateFromParcel, "null cannot be cast to non-null type android.os.Parcelable");
            return (Parcelable) objCreateFromParcel;
        }
    }

    int a(String str, String str2);

    Bundle a(String str, String str2, Bundle bundle);

    Bundle a(String str, String str2, Bundle bundle, Bundle bundle2);

    Bundle b(String str, String str2, Bundle bundle);
}
