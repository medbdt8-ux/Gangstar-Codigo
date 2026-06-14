package io.bidmachine.iab;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public class IabError {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final IabError f56522c = new IabError(1, "No internet connection");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f56523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f56524b;

    public IabError(int i10, @NonNull String str) {
        this.f56523a = i10;
        this.f56524b = str;
    }

    @NonNull
    public static IabError badContent(@NonNull String str) {
        return new IabError(3, str);
    }

    @NonNull
    public static IabError expired(@NonNull String str) {
        return new IabError(6, str);
    }

    @NonNull
    public static IabError incorrectState(@NonNull String str) {
        return new IabError(4, str);
    }

    @NonNull
    public static IabError internal(@NonNull String str) {
        return new IabError(0, str);
    }

    @NonNull
    public static IabError noFIll(@NonNull String str) {
        return new IabError(7, str);
    }

    @NonNull
    public static IabError noRequiredArguments(@NonNull String str) {
        return new IabError(2, str);
    }

    @NonNull
    public static IabError placeholder(@NonNull String str) {
        return new IabError(5, str);
    }

    @NonNull
    public static IabError throwable(@NonNull String str, @Nullable Throwable th) {
        if (th != null) {
            try {
                StringBuilder sb2 = new StringBuilder(str);
                sb2.append(" - ");
                sb2.append(th.getClass().getName());
                String message = th.getMessage();
                if (!TextUtils.isEmpty(message)) {
                    sb2.append(": ");
                    sb2.append(message);
                }
                return internal(sb2.toString());
            } catch (Throwable unused) {
            }
        }
        return internal(str);
    }

    public int getCode() {
        return this.f56523a;
    }

    @NonNull
    public String getMessage() {
        return this.f56524b;
    }

    @NonNull
    public String toString() {
        return String.format("(%s) %s", Integer.valueOf(this.f56523a), this.f56524b);
    }
}
