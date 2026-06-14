package com.audiomob.sdk.data.requests;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class ErrorRequestModel {

    /* JADX INFO: renamed from: ad, reason: collision with root package name */
    @Nullable
    private final ErrorAd f10340ad;

    @SerializedName("ad_request")
    @Nullable
    private final ErrorAdRequest adRequest;

    /* JADX INFO: renamed from: app, reason: collision with root package name */
    @NotNull
    private final ErrorApp f10341app;

    @NotNull
    private final Error error;

    @Nullable
    private final ErrorSession session;

    public static final class ErrorAd {

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        @NotNull
        private final String f10342id;

        public ErrorAd(@NotNull String id2) {
            Intrinsics.checkNotNullParameter(id2, "id");
            this.f10342id = id2;
        }

        public static /* synthetic */ ErrorAd copy$default(ErrorAd errorAd, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = errorAd.f10342id;
            }
            return errorAd.copy(str);
        }

        @NotNull
        public final String component1() {
            return this.f10342id;
        }

        @NotNull
        public final ErrorAd copy(@NotNull String id2) {
            Intrinsics.checkNotNullParameter(id2, "id");
            return new ErrorAd(id2);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ErrorAd) && Intrinsics.areEqual(this.f10342id, ((ErrorAd) obj).f10342id);
        }

        @NotNull
        public final String getId() {
            return this.f10342id;
        }

        public int hashCode() {
            return this.f10342id.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorAd(id=" + this.f10342id + ')';
        }
    }

    public static final class ErrorAdRequest {

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        @NotNull
        private final String f10343id;

        public ErrorAdRequest(@NotNull String id2) {
            Intrinsics.checkNotNullParameter(id2, "id");
            this.f10343id = id2;
        }

        public static /* synthetic */ ErrorAdRequest copy$default(ErrorAdRequest errorAdRequest, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = errorAdRequest.f10343id;
            }
            return errorAdRequest.copy(str);
        }

        @NotNull
        public final String component1() {
            return this.f10343id;
        }

        @NotNull
        public final ErrorAdRequest copy(@NotNull String id2) {
            Intrinsics.checkNotNullParameter(id2, "id");
            return new ErrorAdRequest(id2);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ErrorAdRequest) && Intrinsics.areEqual(this.f10343id, ((ErrorAdRequest) obj).f10343id);
        }

        @NotNull
        public final String getId() {
            return this.f10343id;
        }

        public int hashCode() {
            return this.f10343id.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorAdRequest(id=" + this.f10343id + ')';
        }
    }

    public static final class ErrorSession {

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        @NotNull
        private final String f10344id;

        public ErrorSession(@NotNull String id2) {
            Intrinsics.checkNotNullParameter(id2, "id");
            this.f10344id = id2;
        }

        public static /* synthetic */ ErrorSession copy$default(ErrorSession errorSession, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = errorSession.f10344id;
            }
            return errorSession.copy(str);
        }

        @NotNull
        public final String component1() {
            return this.f10344id;
        }

        @NotNull
        public final ErrorSession copy(@NotNull String id2) {
            Intrinsics.checkNotNullParameter(id2, "id");
            return new ErrorSession(id2);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ErrorSession) && Intrinsics.areEqual(this.f10344id, ((ErrorSession) obj).f10344id);
        }

        @NotNull
        public final String getId() {
            return this.f10344id;
        }

        public int hashCode() {
            return this.f10344id.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorSession(id=" + this.f10344id + ')';
        }
    }

    public ErrorRequestModel(@NotNull Error error, @NotNull ErrorApp app2, @Nullable ErrorSession errorSession, @Nullable ErrorAd errorAd, @Nullable ErrorAdRequest errorAdRequest) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(app2, "app");
        this.error = error;
        this.f10341app = app2;
        this.session = errorSession;
        this.f10340ad = errorAd;
        this.adRequest = errorAdRequest;
    }

    public static /* synthetic */ ErrorRequestModel copy$default(ErrorRequestModel errorRequestModel, Error error, ErrorApp errorApp, ErrorSession errorSession, ErrorAd errorAd, ErrorAdRequest errorAdRequest, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            error = errorRequestModel.error;
        }
        if ((i10 & 2) != 0) {
            errorApp = errorRequestModel.f10341app;
        }
        ErrorApp errorApp2 = errorApp;
        if ((i10 & 4) != 0) {
            errorSession = errorRequestModel.session;
        }
        ErrorSession errorSession2 = errorSession;
        if ((i10 & 8) != 0) {
            errorAd = errorRequestModel.f10340ad;
        }
        ErrorAd errorAd2 = errorAd;
        if ((i10 & 16) != 0) {
            errorAdRequest = errorRequestModel.adRequest;
        }
        return errorRequestModel.copy(error, errorApp2, errorSession2, errorAd2, errorAdRequest);
    }

    @NotNull
    public final Error component1() {
        return this.error;
    }

    @NotNull
    public final ErrorApp component2() {
        return this.f10341app;
    }

    @Nullable
    public final ErrorSession component3() {
        return this.session;
    }

    @Nullable
    public final ErrorAd component4() {
        return this.f10340ad;
    }

    @Nullable
    public final ErrorAdRequest component5() {
        return this.adRequest;
    }

    @NotNull
    public final ErrorRequestModel copy(@NotNull Error error, @NotNull ErrorApp app2, @Nullable ErrorSession errorSession, @Nullable ErrorAd errorAd, @Nullable ErrorAdRequest errorAdRequest) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(app2, "app");
        return new ErrorRequestModel(error, app2, errorSession, errorAd, errorAdRequest);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ErrorRequestModel)) {
            return false;
        }
        ErrorRequestModel errorRequestModel = (ErrorRequestModel) obj;
        return Intrinsics.areEqual(this.error, errorRequestModel.error) && Intrinsics.areEqual(this.f10341app, errorRequestModel.f10341app) && Intrinsics.areEqual(this.session, errorRequestModel.session) && Intrinsics.areEqual(this.f10340ad, errorRequestModel.f10340ad) && Intrinsics.areEqual(this.adRequest, errorRequestModel.adRequest);
    }

    @Nullable
    public final ErrorAd getAd() {
        return this.f10340ad;
    }

    @Nullable
    public final ErrorAdRequest getAdRequest() {
        return this.adRequest;
    }

    @NotNull
    public final ErrorApp getApp() {
        return this.f10341app;
    }

    @NotNull
    public final Error getError() {
        return this.error;
    }

    @Nullable
    public final ErrorSession getSession() {
        return this.session;
    }

    public int hashCode() {
        int iHashCode = ((this.error.hashCode() * 31) + this.f10341app.hashCode()) * 31;
        ErrorSession errorSession = this.session;
        int iHashCode2 = (iHashCode + (errorSession == null ? 0 : errorSession.hashCode())) * 31;
        ErrorAd errorAd = this.f10340ad;
        int iHashCode3 = (iHashCode2 + (errorAd == null ? 0 : errorAd.hashCode())) * 31;
        ErrorAdRequest errorAdRequest = this.adRequest;
        return iHashCode3 + (errorAdRequest != null ? errorAdRequest.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ErrorRequestModel(error=" + this.error + ", app=" + this.f10341app + ", session=" + this.session + ", ad=" + this.f10340ad + ", adRequest=" + this.adRequest + ')';
    }

    public static final class Error {
        private final int code;

        @Nullable
        private final String message;

        public Error(int i10, @Nullable String str) {
            this.code = i10;
            this.message = str;
        }

        public static /* synthetic */ Error copy$default(Error error, int i10, String str, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = error.code;
            }
            if ((i11 & 2) != 0) {
                str = error.message;
            }
            return error.copy(i10, str);
        }

        public final int component1() {
            return this.code;
        }

        @Nullable
        public final String component2() {
            return this.message;
        }

        @NotNull
        public final Error copy(int i10, @Nullable String str) {
            return new Error(i10, str);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Error)) {
                return false;
            }
            Error error = (Error) obj;
            return this.code == error.code && Intrinsics.areEqual(this.message, error.message);
        }

        public final int getCode() {
            return this.code;
        }

        @Nullable
        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.code) * 31;
            String str = this.message;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "Error(code=" + this.code + ", message=" + this.message + ')';
        }

        public /* synthetic */ Error(int i10, String str, int i11, l lVar) {
            this(i10, (i11 & 2) != 0 ? null : str);
        }
    }

    public static final class ErrorApp {

        @SerializedName("bundle_id")
        @Nullable
        private final String bundleId;

        @SerializedName("package_name")
        @NotNull
        private final String packageName;

        public ErrorApp(@NotNull String packageName, @Nullable String str) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            this.packageName = packageName;
            this.bundleId = str;
        }

        public static /* synthetic */ ErrorApp copy$default(ErrorApp errorApp, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = errorApp.packageName;
            }
            if ((i10 & 2) != 0) {
                str2 = errorApp.bundleId;
            }
            return errorApp.copy(str, str2);
        }

        @NotNull
        public final String component1() {
            return this.packageName;
        }

        @Nullable
        public final String component2() {
            return this.bundleId;
        }

        @NotNull
        public final ErrorApp copy(@NotNull String packageName, @Nullable String str) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            return new ErrorApp(packageName, str);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ErrorApp)) {
                return false;
            }
            ErrorApp errorApp = (ErrorApp) obj;
            return Intrinsics.areEqual(this.packageName, errorApp.packageName) && Intrinsics.areEqual(this.bundleId, errorApp.bundleId);
        }

        @Nullable
        public final String getBundleId() {
            return this.bundleId;
        }

        @NotNull
        public final String getPackageName() {
            return this.packageName;
        }

        public int hashCode() {
            int iHashCode = this.packageName.hashCode() * 31;
            String str = this.bundleId;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "ErrorApp(packageName=" + this.packageName + ", bundleId=" + this.bundleId + ')';
        }

        public /* synthetic */ ErrorApp(String str, String str2, int i10, l lVar) {
            this(str, (i10 & 2) != 0 ? null : str2);
        }
    }

    public /* synthetic */ ErrorRequestModel(Error error, ErrorApp errorApp, ErrorSession errorSession, ErrorAd errorAd, ErrorAdRequest errorAdRequest, int i10, l lVar) {
        this(error, errorApp, (i10 & 4) != 0 ? null : errorSession, (i10 & 8) != 0 ? null : errorAd, (i10 & 16) != 0 ? null : errorAdRequest);
    }
}
