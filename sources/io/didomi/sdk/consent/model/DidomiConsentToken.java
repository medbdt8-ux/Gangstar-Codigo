package io.didomi.sdk.consent.model;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.ironsource.X1;
import io.didomi.sdk.Didomi;
import java.util.Set;
import kotlin.collections.s0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class DidomiConsentToken {

    @SerializedName("created")
    @NotNull
    private final String created;

    @SerializedName("purposes")
    @Nullable
    private final a purposes;

    @SerializedName("regulationId")
    private final int regulationId;

    @SerializedName("sync")
    @Nullable
    private final String sync;

    @SerializedName("updated")
    @NotNull
    private final String updated;

    @SerializedName("userId")
    @NotNull
    private final String userId;

    @SerializedName(Didomi.VIEW_VENDORS)
    @Nullable
    private final a vendors;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName("optin")
        @Nullable
        private final C0896a f65502a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("optout")
        @Nullable
        private final C0896a f65503b;

        /* JADX INFO: renamed from: io.didomi.sdk.consent.model.DidomiConsentToken$a$a, reason: collision with other inner class name */
        public static final class C0896a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @SerializedName("enabled")
            @NotNull
            private final Set<Integer> f65504a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @SerializedName(X1.f36027e)
            @NotNull
            private final Set<Integer> f65505b;

            /* JADX WARN: Multi-variable type inference failed */
            public C0896a() {
                this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0896a)) {
                    return false;
                }
                C0896a c0896a = (C0896a) obj;
                return Intrinsics.areEqual(this.f65504a, c0896a.f65504a) && Intrinsics.areEqual(this.f65505b, c0896a.f65505b);
            }

            public int hashCode() {
                return (this.f65504a.hashCode() * 31) + this.f65505b.hashCode();
            }

            @NotNull
            public String toString() {
                return "Ids(enabled=" + this.f65504a + ", disabled=" + this.f65505b + ")";
            }

            public C0896a(@NotNull Set<Integer> enabled, @NotNull Set<Integer> disabled) {
                Intrinsics.checkNotNullParameter(enabled, "enabled");
                Intrinsics.checkNotNullParameter(disabled, "disabled");
                this.f65504a = enabled;
                this.f65505b = disabled;
            }

            public /* synthetic */ C0896a(Set set, Set set2, int i10, l lVar) {
                this((i10 & 1) != 0 ? s0.emptySet() : set, (i10 & 2) != 0 ? s0.emptySet() : set2);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f65502a, aVar.f65502a) && Intrinsics.areEqual(this.f65503b, aVar.f65503b);
        }

        public int hashCode() {
            C0896a c0896a = this.f65502a;
            int iHashCode = (c0896a == null ? 0 : c0896a.hashCode()) * 31;
            C0896a c0896a2 = this.f65503b;
            return iHashCode + (c0896a2 != null ? c0896a2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Status(optin=" + this.f65502a + ", optout=" + this.f65503b + ")";
        }

        public a(@Nullable C0896a c0896a, @Nullable C0896a c0896a2) {
            this.f65502a = c0896a;
            this.f65503b = c0896a2;
        }

        public /* synthetic */ a(C0896a c0896a, C0896a c0896a2, int i10, l lVar) {
            this((i10 & 1) != 0 ? null : c0896a, (i10 & 2) != 0 ? null : c0896a2);
        }
    }

    public DidomiConsentToken(@NotNull String userId, @NotNull String created, @NotNull String updated, @Nullable String str, @Nullable a aVar, @Nullable a aVar2, int i10) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(created, "created");
        Intrinsics.checkNotNullParameter(updated, "updated");
        this.userId = userId;
        this.created = created;
        this.updated = updated;
        this.sync = str;
        this.vendors = aVar;
        this.purposes = aVar2;
        this.regulationId = i10;
    }

    public static /* synthetic */ DidomiConsentToken copy$default(DidomiConsentToken didomiConsentToken, String str, String str2, String str3, String str4, a aVar, a aVar2, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = didomiConsentToken.userId;
        }
        if ((i11 & 2) != 0) {
            str2 = didomiConsentToken.created;
        }
        String str5 = str2;
        if ((i11 & 4) != 0) {
            str3 = didomiConsentToken.updated;
        }
        String str6 = str3;
        if ((i11 & 8) != 0) {
            str4 = didomiConsentToken.sync;
        }
        String str7 = str4;
        if ((i11 & 16) != 0) {
            aVar = didomiConsentToken.vendors;
        }
        a aVar3 = aVar;
        if ((i11 & 32) != 0) {
            aVar2 = didomiConsentToken.purposes;
        }
        a aVar4 = aVar2;
        if ((i11 & 64) != 0) {
            i10 = didomiConsentToken.regulationId;
        }
        return didomiConsentToken.copy(str, str5, str6, str7, aVar3, aVar4, i10);
    }

    @NotNull
    public final String component1() {
        return this.userId;
    }

    @NotNull
    public final String component2() {
        return this.created;
    }

    @NotNull
    public final String component3() {
        return this.updated;
    }

    @Nullable
    public final String component4() {
        return this.sync;
    }

    @Nullable
    public final a component5() {
        return this.vendors;
    }

    @Nullable
    public final a component6() {
        return this.purposes;
    }

    public final int component7() {
        return this.regulationId;
    }

    @NotNull
    public final DidomiConsentToken copy(@NotNull String userId, @NotNull String created, @NotNull String updated, @Nullable String str, @Nullable a aVar, @Nullable a aVar2, int i10) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(created, "created");
        Intrinsics.checkNotNullParameter(updated, "updated");
        return new DidomiConsentToken(userId, created, updated, str, aVar, aVar2, i10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DidomiConsentToken)) {
            return false;
        }
        DidomiConsentToken didomiConsentToken = (DidomiConsentToken) obj;
        return Intrinsics.areEqual(this.userId, didomiConsentToken.userId) && Intrinsics.areEqual(this.created, didomiConsentToken.created) && Intrinsics.areEqual(this.updated, didomiConsentToken.updated) && Intrinsics.areEqual(this.sync, didomiConsentToken.sync) && Intrinsics.areEqual(this.vendors, didomiConsentToken.vendors) && Intrinsics.areEqual(this.purposes, didomiConsentToken.purposes) && this.regulationId == didomiConsentToken.regulationId;
    }

    @NotNull
    public final String getCreated() {
        return this.created;
    }

    @Nullable
    public final a getPurposes() {
        return this.purposes;
    }

    public final int getRegulationId() {
        return this.regulationId;
    }

    @Nullable
    public final String getSync() {
        return this.sync;
    }

    @NotNull
    public final String getUpdated() {
        return this.updated;
    }

    @NotNull
    public final String getUserId() {
        return this.userId;
    }

    @Nullable
    public final a getVendors() {
        return this.vendors;
    }

    public int hashCode() {
        int iHashCode = ((((this.userId.hashCode() * 31) + this.created.hashCode()) * 31) + this.updated.hashCode()) * 31;
        String str = this.sync;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        a aVar = this.vendors;
        int iHashCode3 = (iHashCode2 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        a aVar2 = this.purposes;
        return ((iHashCode3 + (aVar2 != null ? aVar2.hashCode() : 0)) * 31) + Integer.hashCode(this.regulationId);
    }

    @NotNull
    public String toString() {
        return "DidomiConsentToken(userId=" + this.userId + ", created=" + this.created + ", updated=" + this.updated + ", sync=" + this.sync + ", vendors=" + this.vendors + ", purposes=" + this.purposes + ", regulationId=" + this.regulationId + ")";
    }

    public /* synthetic */ DidomiConsentToken(String str, String str2, String str3, String str4, a aVar, a aVar2, int i10, int i11, l lVar) {
        this(str, str2, str3, (i11 & 8) != 0 ? null : str4, (i11 & 16) != 0 ? null : aVar, (i11 & 32) != 0 ? null : aVar2, (i11 & 64) != 0 ? 0 : i10);
    }
}
