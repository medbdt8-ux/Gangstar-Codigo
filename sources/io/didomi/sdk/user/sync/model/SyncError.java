package io.didomi.sdk.user.sync.model;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class SyncError {

    @SerializedName("code")
    private final int code;

    @SerializedName("message")
    @NotNull
    private final String message;

    @SerializedName("name")
    @NotNull
    private final String name;

    public SyncError(int i10, @NotNull String message, @NotNull String name) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(name, "name");
        this.code = i10;
        this.message = message;
        this.name = name;
    }

    public static /* synthetic */ SyncError copy$default(SyncError syncError, int i10, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = syncError.code;
        }
        if ((i11 & 2) != 0) {
            str = syncError.message;
        }
        if ((i11 & 4) != 0) {
            str2 = syncError.name;
        }
        return syncError.copy(i10, str, str2);
    }

    public final int component1() {
        return this.code;
    }

    @NotNull
    public final String component2() {
        return this.message;
    }

    @NotNull
    public final String component3() {
        return this.name;
    }

    @NotNull
    public final SyncError copy(int i10, @NotNull String message, @NotNull String name) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(name, "name");
        return new SyncError(i10, message, name);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SyncError)) {
            return false;
        }
        SyncError syncError = (SyncError) obj;
        return this.code == syncError.code && Intrinsics.areEqual(this.message, syncError.message) && Intrinsics.areEqual(this.name, syncError.name);
    }

    public final int getCode() {
        return this.code;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.code) * 31) + this.message.hashCode()) * 31) + this.name.hashCode();
    }

    @NotNull
    public String toString() {
        return "SyncError(code=" + this.code + ", message=" + this.message + ", name=" + this.name + ")";
    }
}
