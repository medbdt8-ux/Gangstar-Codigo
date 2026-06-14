package io.didomi.sdk.models;

import androidx.annotation.Keep;
import io.didomi.sdk.user.model.UserAuth;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class LoadUserStatusResult {

    @Nullable
    private final CurrentUserStatus currentUserStatus;

    @Nullable
    private final Error error;

    @NotNull
    private final Status status;

    @Nullable
    private final String syncDate;

    @NotNull
    private final UserAuth userAuth;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Keep
    public static final class Error {
        private static final /* synthetic */ kc.a $ENTRIES;
        private static final /* synthetic */ Error[] $VALUES;

        @NotNull
        private final String description;
        public static final Error MultiStorageDisabled = new Error("MultiStorageDisabled", 0, "Multi-Storage disabled");
        public static final Error SyncDisabled = new Error("SyncDisabled", 1, "Sync disabled");
        public static final Error SyncFailed = new Error("SyncFailed", 2, "Sync failed");
        public static final Error DcsSignatureFailed = new Error("DcsSignatureFailed", 3, "DCS signature failed");

        private static final /* synthetic */ Error[] $values() {
            return new Error[]{MultiStorageDisabled, SyncDisabled, SyncFailed, DcsSignatureFailed};
        }

        static {
            Error[] errorArr$values = $values();
            $VALUES = errorArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(errorArr$values);
        }

        private Error(String str, int i10, String str2) {
            this.description = str2;
        }

        @NotNull
        public static kc.a getEntries() {
            return $ENTRIES;
        }

        public static Error valueOf(String str) {
            return (Error) Enum.valueOf(Error.class, str);
        }

        public static Error[] values() {
            return (Error[]) $VALUES.clone();
        }

        @NotNull
        public final String getDescription() {
            return this.description;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Keep
    public static final class Status {
        private static final /* synthetic */ kc.a $ENTRIES;
        private static final /* synthetic */ Status[] $VALUES;
        public static final Status Cached = new Status("Cached", 0, "User status (consent) was loaded from cache");
        public static final Status Invalid = new Status("Invalid", 1, "Invalid - See `error` for more details");
        public static final Status NewUser = new Status("NewUser", 2, "New User - no consent");
        public static final Status Synced = new Status("Synced", 3, "User status (consent) was successfully synced");

        @NotNull
        private final String description;

        private static final /* synthetic */ Status[] $values() {
            return new Status[]{Cached, Invalid, NewUser, Synced};
        }

        static {
            Status[] statusArr$values = $values();
            $VALUES = statusArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(statusArr$values);
        }

        private Status(String str, int i10, String str2) {
            this.description = str2;
        }

        @NotNull
        public static kc.a getEntries() {
            return $ENTRIES;
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }

        @NotNull
        public final String getDescription() {
            return this.description;
        }
    }

    public LoadUserStatusResult(@Nullable CurrentUserStatus currentUserStatus, @NotNull UserAuth userAuth, @Nullable String str, @NotNull Status status, @Nullable Error error) {
        Intrinsics.checkNotNullParameter(userAuth, "userAuth");
        Intrinsics.checkNotNullParameter(status, "status");
        this.currentUserStatus = currentUserStatus;
        this.userAuth = userAuth;
        this.syncDate = str;
        this.status = status;
        this.error = error;
    }

    public static /* synthetic */ LoadUserStatusResult copy$default(LoadUserStatusResult loadUserStatusResult, CurrentUserStatus currentUserStatus, UserAuth userAuth, String str, Status status, Error error, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            currentUserStatus = loadUserStatusResult.currentUserStatus;
        }
        if ((i10 & 2) != 0) {
            userAuth = loadUserStatusResult.userAuth;
        }
        UserAuth userAuth2 = userAuth;
        if ((i10 & 4) != 0) {
            str = loadUserStatusResult.syncDate;
        }
        String str2 = str;
        if ((i10 & 8) != 0) {
            status = loadUserStatusResult.status;
        }
        Status status2 = status;
        if ((i10 & 16) != 0) {
            error = loadUserStatusResult.error;
        }
        return loadUserStatusResult.copy(currentUserStatus, userAuth2, str2, status2, error);
    }

    @Nullable
    public final CurrentUserStatus component1() {
        return this.currentUserStatus;
    }

    @NotNull
    public final UserAuth component2() {
        return this.userAuth;
    }

    @Nullable
    public final String component3() {
        return this.syncDate;
    }

    @NotNull
    public final Status component4() {
        return this.status;
    }

    @Nullable
    public final Error component5() {
        return this.error;
    }

    @NotNull
    public final LoadUserStatusResult copy(@Nullable CurrentUserStatus currentUserStatus, @NotNull UserAuth userAuth, @Nullable String str, @NotNull Status status, @Nullable Error error) {
        Intrinsics.checkNotNullParameter(userAuth, "userAuth");
        Intrinsics.checkNotNullParameter(status, "status");
        return new LoadUserStatusResult(currentUserStatus, userAuth, str, status, error);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LoadUserStatusResult)) {
            return false;
        }
        LoadUserStatusResult loadUserStatusResult = (LoadUserStatusResult) obj;
        return Intrinsics.areEqual(this.currentUserStatus, loadUserStatusResult.currentUserStatus) && Intrinsics.areEqual(this.userAuth, loadUserStatusResult.userAuth) && Intrinsics.areEqual(this.syncDate, loadUserStatusResult.syncDate) && this.status == loadUserStatusResult.status && this.error == loadUserStatusResult.error;
    }

    @Nullable
    public final CurrentUserStatus getCurrentUserStatus() {
        return this.currentUserStatus;
    }

    @Nullable
    public final Error getError() {
        return this.error;
    }

    @NotNull
    public final Status getStatus() {
        return this.status;
    }

    @Nullable
    public final String getSyncDate() {
        return this.syncDate;
    }

    @NotNull
    public final UserAuth getUserAuth() {
        return this.userAuth;
    }

    public int hashCode() {
        CurrentUserStatus currentUserStatus = this.currentUserStatus;
        int iHashCode = (((currentUserStatus == null ? 0 : currentUserStatus.hashCode()) * 31) + this.userAuth.hashCode()) * 31;
        String str = this.syncDate;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.status.hashCode()) * 31;
        Error error = this.error;
        return iHashCode2 + (error != null ? error.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LoadUserStatusResult(currentUserStatus=" + this.currentUserStatus + ", userAuth=" + this.userAuth + ", syncDate=" + this.syncDate + ", status=" + this.status + ", error=" + this.error + ")";
    }
}
