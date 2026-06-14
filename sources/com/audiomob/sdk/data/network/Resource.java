package com.audiomob.sdk.data.network;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Resource<T> {

    public static final class Failed extends Resource {

        @NotNull
        private final Throwable error;
        private final int errorType;

        @Nullable
        private final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failed(int i10, @NotNull Throwable error, @Nullable String str) {
            super(null);
            Intrinsics.checkNotNullParameter(error, "error");
            this.errorType = i10;
            this.error = error;
            this.message = str;
        }

        public static /* synthetic */ Failed copy$default(Failed failed, int i10, Throwable th, String str, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = failed.errorType;
            }
            if ((i11 & 2) != 0) {
                th = failed.error;
            }
            if ((i11 & 4) != 0) {
                str = failed.message;
            }
            return failed.copy(i10, th, str);
        }

        public final int component1() {
            return this.errorType;
        }

        @NotNull
        public final Throwable component2() {
            return this.error;
        }

        @Nullable
        public final String component3() {
            return this.message;
        }

        @NotNull
        public final Failed copy(int i10, @NotNull Throwable error, @Nullable String str) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new Failed(i10, error, str);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Failed)) {
                return false;
            }
            Failed failed = (Failed) obj;
            return this.errorType == failed.errorType && Intrinsics.areEqual(this.error, failed.error) && Intrinsics.areEqual(this.message, failed.message);
        }

        @NotNull
        public final Throwable getError() {
            return this.error;
        }

        public final int getErrorType() {
            return this.errorType;
        }

        @Nullable
        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            int iHashCode = ((Integer.hashCode(this.errorType) * 31) + this.error.hashCode()) * 31;
            String str = this.message;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "Failed(errorType=" + this.errorType + ", error=" + this.error + ", message=" + this.message + ')';
        }
    }

    public static final class Loading extends Resource {
        private final boolean loading;

        public Loading(boolean z10) {
            super(null);
            this.loading = z10;
        }

        public static /* synthetic */ Loading copy$default(Loading loading, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = loading.loading;
            }
            return loading.copy(z10);
        }

        public final boolean component1() {
            return this.loading;
        }

        @NotNull
        public final Loading copy(boolean z10) {
            return new Loading(z10);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Loading) && this.loading == ((Loading) obj).loading;
        }

        public final boolean getLoading() {
            return this.loading;
        }

        public int hashCode() {
            boolean z10 = this.loading;
            if (z10) {
                return 1;
            }
            return z10 ? 1 : 0;
        }

        @NotNull
        public String toString() {
            return "Loading(loading=" + this.loading + ')';
        }
    }

    public static final class Success<T> extends Resource<T> {
        private final T value;

        public Success(T t10) {
            super(null);
            this.value = t10;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Success copy$default(Success success, Object obj, int i10, Object obj2) {
            if ((i10 & 1) != 0) {
                obj = success.value;
            }
            return success.copy(obj);
        }

        public final T component1() {
            return this.value;
        }

        @NotNull
        public final Success<T> copy(T t10) {
            return new Success<>(t10);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Success) && Intrinsics.areEqual(this.value, ((Success) obj).value);
        }

        public final T getValue() {
            return this.value;
        }

        public int hashCode() {
            T t10 = this.value;
            if (t10 == null) {
                return 0;
            }
            return t10.hashCode();
        }

        @NotNull
        public String toString() {
            return "Success(value=" + this.value + ')';
        }
    }

    public /* synthetic */ Resource(l lVar) {
        this();
    }

    private Resource() {
    }
}
