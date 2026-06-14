package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.util.Preconditions;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class Option<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final b f10555e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f10556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f10557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f10558c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile byte[] f10559d;

    class a implements b {
        a() {
        }

        @Override // com.bumptech.glide.load.Option.b
        public void update(@NonNull byte[] bArr, @NonNull Object obj, @NonNull MessageDigest messageDigest) {
        }
    }

    public interface b {
        void update(@NonNull byte[] bArr, @NonNull Object obj, @NonNull MessageDigest messageDigest);
    }

    private Option(String str, Object obj, b bVar) {
        this.f10558c = Preconditions.checkNotEmpty(str);
        this.f10556a = obj;
        this.f10557b = (b) Preconditions.checkNotNull(bVar);
    }

    private static b a() {
        return f10555e;
    }

    private byte[] b() {
        if (this.f10559d == null) {
            this.f10559d = this.f10558c.getBytes(s.b.f82371a);
        }
        return this.f10559d;
    }

    @NonNull
    public static <T> Option<T> disk(@NonNull String str, @NonNull b bVar) {
        return new Option<>(str, null, bVar);
    }

    @NonNull
    public static <T> Option<T> memory(@NonNull String str) {
        return new Option<>(str, null, a());
    }

    public boolean equals(Object obj) {
        if (obj instanceof Option) {
            return this.f10558c.equals(((Option) obj).f10558c);
        }
        return false;
    }

    @Nullable
    public T getDefaultValue() {
        return (T) this.f10556a;
    }

    public int hashCode() {
        return this.f10558c.hashCode();
    }

    public String toString() {
        return "Option{key='" + this.f10558c + "'}";
    }

    public void update(@NonNull T t10, @NonNull MessageDigest messageDigest) {
        this.f10557b.update(b(), t10, messageDigest);
    }

    @NonNull
    public static <T> Option<T> disk(@NonNull String str, @Nullable T t10, @NonNull b bVar) {
        return new Option<>(str, t10, bVar);
    }

    @NonNull
    public static <T> Option<T> memory(@NonNull String str, @NonNull T t10) {
        return new Option<>(str, t10, a());
    }
}
