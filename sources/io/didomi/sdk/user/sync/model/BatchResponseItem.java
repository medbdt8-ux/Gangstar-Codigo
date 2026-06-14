package io.didomi.sdk.user.sync.model;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.Iterator;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class BatchResponseItem {

    @SerializedName("organization_user_id")
    @NotNull
    private final String organizationUserId;

    @SerializedName("status")
    @NotNull
    private final String statusStr;

    @SerializedName("user")
    @Nullable
    private final ResponseUser user;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final C0927a f68127b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f68128c = new a("SUCCESS", 0, "success");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f68129d = new a("NOT_FOUND", 1, "not_found");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f68130e = new a("ERROR", 2, "error");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f68131f = new a("UNKNOWN", 3, "unknown");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final /* synthetic */ a[] f68132g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final /* synthetic */ kc.a f68133h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f68134a;

        /* JADX INFO: renamed from: io.didomi.sdk.user.sync.model.BatchResponseItem$a$a, reason: collision with other inner class name */
        public static final class C0927a {
            public /* synthetic */ C0927a(l lVar) {
                this();
            }

            @NotNull
            public final a a(@NotNull String value) {
                Object next;
                Intrinsics.checkNotNullParameter(value, "value");
                Iterator<E> it = a.b().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (Intrinsics.areEqual(((a) next).c(), value)) {
                        break;
                    }
                }
                a aVar = (a) next;
                return aVar == null ? a.f68131f : aVar;
            }

            private C0927a() {
            }
        }

        static {
            a[] aVarArrA = a();
            f68132g = aVarArrA;
            f68133h = EnumEntriesKt.enumEntries(aVarArrA);
            f68127b = new C0927a(null);
        }

        private a(String str, int i10, String str2) {
            this.f68134a = str2;
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{f68128c, f68129d, f68130e, f68131f};
        }

        @NotNull
        public static kc.a b() {
            return f68133h;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f68132g.clone();
        }

        @NotNull
        public final String c() {
            return this.f68134a;
        }
    }

    public BatchResponseItem(@NotNull String organizationUserId, @Nullable ResponseUser responseUser, @NotNull String statusStr) {
        Intrinsics.checkNotNullParameter(organizationUserId, "organizationUserId");
        Intrinsics.checkNotNullParameter(statusStr, "statusStr");
        this.organizationUserId = organizationUserId;
        this.user = responseUser;
        this.statusStr = statusStr;
    }

    private final String component3() {
        return this.statusStr;
    }

    public static /* synthetic */ BatchResponseItem copy$default(BatchResponseItem batchResponseItem, String str, ResponseUser responseUser, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = batchResponseItem.organizationUserId;
        }
        if ((i10 & 2) != 0) {
            responseUser = batchResponseItem.user;
        }
        if ((i10 & 4) != 0) {
            str2 = batchResponseItem.statusStr;
        }
        return batchResponseItem.copy(str, responseUser, str2);
    }

    @NotNull
    public final String component1() {
        return this.organizationUserId;
    }

    @Nullable
    public final ResponseUser component2() {
        return this.user;
    }

    @NotNull
    public final BatchResponseItem copy(@NotNull String organizationUserId, @Nullable ResponseUser responseUser, @NotNull String statusStr) {
        Intrinsics.checkNotNullParameter(organizationUserId, "organizationUserId");
        Intrinsics.checkNotNullParameter(statusStr, "statusStr");
        return new BatchResponseItem(organizationUserId, responseUser, statusStr);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BatchResponseItem)) {
            return false;
        }
        BatchResponseItem batchResponseItem = (BatchResponseItem) obj;
        return Intrinsics.areEqual(this.organizationUserId, batchResponseItem.organizationUserId) && Intrinsics.areEqual(this.user, batchResponseItem.user) && Intrinsics.areEqual(this.statusStr, batchResponseItem.statusStr);
    }

    @NotNull
    public final String getOrganizationUserId() {
        return this.organizationUserId;
    }

    @Nullable
    public final ResponseUser getUser() {
        return this.user;
    }

    public int hashCode() {
        int iHashCode = this.organizationUserId.hashCode() * 31;
        ResponseUser responseUser = this.user;
        return ((iHashCode + (responseUser == null ? 0 : responseUser.hashCode())) * 31) + this.statusStr.hashCode();
    }

    @NotNull
    public final a status() {
        return a.f68127b.a(this.statusStr);
    }

    @NotNull
    public String toString() {
        return "BatchResponseItem(organizationUserId=" + this.organizationUserId + ", user=" + this.user + ", statusStr=" + this.statusStr + ")";
    }
}
