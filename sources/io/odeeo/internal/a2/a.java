package io.odeeo.internal.a2;

import io.odeeo.internal.k2.t;
import java.io.Serializable;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class a implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final C0942a f70297d = new C0942a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f70298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f70299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f70300c;

    /* JADX INFO: renamed from: io.odeeo.internal.a2.a$a, reason: collision with other inner class name */
    public static final class C0942a {
        public C0942a() {
        }

        @NotNull
        public final a generateFreshAdvertisingId() {
            return new a("00000000-0000-0000-0000-000000000000", generateIdString(), false);
        }

        @NotNull
        public final String generateIdString() {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
            return string;
        }

        public /* synthetic */ C0942a(l lVar) {
            this();
        }
    }

    public a(@NotNull String ifaId, @NotNull String odeeoId, boolean z10) {
        Intrinsics.checkNotNullParameter(ifaId, "ifaId");
        Intrinsics.checkNotNullParameter(odeeoId, "odeeoId");
        t tVar = t.f72922a;
        tVar.checkNotNull(ifaId);
        tVar.checkNotNull(odeeoId);
        this.f70298a = ifaId;
        this.f70299b = odeeoId;
        this.f70300c = z10;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f70300c != aVar.f70300c) {
            return false;
        }
        return Intrinsics.areEqual(this.f70298a, aVar.f70298a);
    }

    @NotNull
    public final String getAdvertiserIdentifier() {
        return this.f70298a;
    }

    @NotNull
    public final String getOdeeoSDKIdentifier() {
        return this.f70299b;
    }

    public int hashCode() {
        return (((this.f70298a.hashCode() * 31) + this.f70299b.hashCode()) * 31) + (this.f70300c ? 1 : 0);
    }

    public final boolean isDoNotTrack() {
        return this.f70300c;
    }

    @NotNull
    public String toString() {
        return "AdvertisingId{, mAdvertisingId='" + this.f70298a + "', mOdeeoSDKId='" + this.f70299b + "', mDoNotTrack=" + this.f70300c + '}';
    }
}
