package io.bidmachine.utils;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.core.Utils;
import io.bidmachine.protobuf.ErrorReason;

/* JADX INFO: loaded from: classes9.dex */
public class BMError {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final BMError f65011e = new BMError(100, "Can't connect to server");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final BMError f65012f = new BMError(102, "Timeout reached");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final BMError f65013g = new BMError(110, "Request contains bad syntax or cannot be fulfilled");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BMError f65014h = new BMError(109, "Server failed to fulfil an apparently valid request");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final BMError f65015i = new BMError(ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE, "AdRequest expired, load new one please");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final BMError f65016j = new BMError(106, "AdRequest destroyed, create new one please");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final BMError f65017k = new BMError(ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE, "AdResponse expired, load new one please");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final BMError f65018l = new BMError(111, "AdResponse already was shown");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final BMError f65019m = new BMError(111, "Ads was already shown, load new one please");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final BMError f65020n = new BMError(ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE, "Ads was expired, load new one please");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final BMError f65021o = new BMError(106, "Ads destroyed, load new one please");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final BMError f65022p = new BMError(201, "Placeholder timeout error");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final BMError f65023q = new BMError(103, "No ads fill");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final BMError f65024r = internal("Unknown error");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final BMError f65025s = new BMError(103, "No bid", false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f65026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f65027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f65028c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final BMError f65029d;

    public BMError(@NonNull BMError bMError, int i10, @Nullable String str) {
        this(bMError.getCode(), bMError.getMessage(), bMError.isTrackError(), new BMError(i10, str));
    }

    public static BMError adapter(@NonNull String str) {
        return new BMError(200, str);
    }

    public static BMError adapterGetsParameter(@NonNull String str) {
        return adapter(str + " not found");
    }

    public static BMError adapterInitialization(@NonNull String str) {
        return adapter("Adapter SDK initialization error: " + str);
    }

    public static BMError adapterNotInitialized() {
        return adapter("Adapter SDK not initialized");
    }

    public static BMError incorrectContent(@NonNull String str) {
        return new BMError(101, str);
    }

    public static BMError internal(@NonNull String str) {
        return new BMError(108, str);
    }

    public static BMError notFound(@NonNull String str) {
        return new BMError(103, str + " not found");
    }

    public static BMError throwable(@NonNull String str, @Nullable Throwable th) {
        BMError bMError = null;
        if (th != null) {
            try {
                StringBuilder sb2 = new StringBuilder(th.getClass().getName());
                String message = th.getMessage();
                if (!TextUtils.isEmpty(message)) {
                    sb2.append(": ");
                    sb2.append(message);
                }
                bMError = new BMError(-1, sb2.toString());
            } catch (Throwable unused) {
            }
        }
        return new BMError(108, str, true, bMError);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BMError bMError = (BMError) obj;
        if (this.f65026a != bMError.f65026a) {
            return false;
        }
        return this.f65027b.equals(bMError.f65027b);
    }

    public int getCode() {
        return this.f65026a;
    }

    @Nullable
    public BMError getErrorExtension() {
        return this.f65029d;
    }

    @NonNull
    public String getMessage() {
        return this.f65027b;
    }

    public int hashCode() {
        return (this.f65026a * 31) + this.f65027b.hashCode();
    }

    public boolean isTrackError() {
        return this.f65028c;
    }

    @NonNull
    public String toString() {
        if (this.f65029d == null) {
            return "(" + this.f65026a + ") " + this.f65027b;
        }
        return "(" + this.f65026a + ") " + this.f65027b + " - (" + this.f65029d.getCode() + " - " + this.f65029d.getMessage() + ")";
    }

    public BMError(@NonNull BMError bMError, @Nullable BMError bMError2) {
        this(bMError.getCode(), bMError.getMessage(), bMError.isTrackError(), bMError2);
    }

    public BMError(int i10, @Nullable String str) {
        this(i10, str, true);
    }

    private BMError(int i10, String str, boolean z10) {
        this(i10, str, z10, null);
    }

    private BMError(int i10, String str, boolean z10, BMError bMError) {
        this.f65026a = i10;
        this.f65027b = Utils.checkIfEmpty(str, "Unknown error");
        this.f65028c = z10;
        this.f65029d = bMError;
    }
}
