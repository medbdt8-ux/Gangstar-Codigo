package io.didomi.sdk.models;

import com.google.gson.annotations.SerializedName;
import io.didomi.sdk.Didomi;
import io.didomi.sdk.models.CurrentUserStatus;
import java.util.Map;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("state")
    @NotNull
    private final a f66668a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName("userStatus")
        @NotNull
        private final C0904a f66669a;

        /* JADX INFO: renamed from: io.didomi.sdk.models.b$a$a, reason: collision with other inner class name */
        public static final class C0904a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @SerializedName("purposes")
            @NotNull
            private final Map<String, CurrentUserStatus.PurposeStatus> f66670a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @SerializedName(Didomi.VIEW_VENDORS)
            @NotNull
            private final Map<String, CurrentUserStatus.VendorStatus> f66671b;

            /* JADX WARN: Multi-variable type inference failed */
            public C0904a() {
                this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0904a)) {
                    return false;
                }
                C0904a c0904a = (C0904a) obj;
                return Intrinsics.areEqual(this.f66670a, c0904a.f66670a) && Intrinsics.areEqual(this.f66671b, c0904a.f66671b);
            }

            public int hashCode() {
                return (this.f66670a.hashCode() * 31) + this.f66671b.hashCode();
            }

            @NotNull
            public String toString() {
                return "UserStatus(purposes=" + this.f66670a + ", vendors=" + this.f66671b + ")";
            }

            public C0904a(@NotNull Map<String, CurrentUserStatus.PurposeStatus> purposes, @NotNull Map<String, CurrentUserStatus.VendorStatus> vendors) {
                Intrinsics.checkNotNullParameter(purposes, "purposes");
                Intrinsics.checkNotNullParameter(vendors, "vendors");
                this.f66670a = purposes;
                this.f66671b = vendors;
            }

            public /* synthetic */ C0904a(Map map, Map map2, int i10, l lVar) {
                this((i10 & 1) != 0 ? o0.emptyMap() : map, (i10 & 2) != 0 ? o0.emptyMap() : map2);
            }
        }

        public a(@NotNull C0904a userStatus) {
            Intrinsics.checkNotNullParameter(userStatus, "userStatus");
            this.f66669a = userStatus;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.areEqual(this.f66669a, ((a) obj).f66669a);
        }

        public int hashCode() {
            return this.f66669a.hashCode();
        }

        @NotNull
        public String toString() {
            return "State(userStatus=" + this.f66669a + ")";
        }
    }

    public b(@NotNull a state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.f66668a = state;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.areEqual(this.f66668a, ((b) obj).f66668a);
    }

    public int hashCode() {
        return this.f66668a.hashCode();
    }

    @NotNull
    public String toString() {
        return "PrivacySignalsCurrentUserStatus(state=" + this.f66668a + ")";
    }
}
