package com.google.android.datatransport.runtime.backends;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
final class c extends CreationContext {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f20806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h2.a f20807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h2.a f20808c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f20809d;

    c(Context context, h2.a aVar, h2.a aVar2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f20806a = context;
        if (aVar == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.f20807b = aVar;
        if (aVar2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.f20808c = aVar2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f20809d = str;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CreationContext)) {
            return false;
        }
        CreationContext creationContext = (CreationContext) obj;
        return this.f20806a.equals(creationContext.getApplicationContext()) && this.f20807b.equals(creationContext.getWallClock()) && this.f20808c.equals(creationContext.getMonotonicClock()) && this.f20809d.equals(creationContext.getBackendName());
    }

    @Override // com.google.android.datatransport.runtime.backends.CreationContext
    public Context getApplicationContext() {
        return this.f20806a;
    }

    @Override // com.google.android.datatransport.runtime.backends.CreationContext
    @NonNull
    public String getBackendName() {
        return this.f20809d;
    }

    @Override // com.google.android.datatransport.runtime.backends.CreationContext
    public h2.a getMonotonicClock() {
        return this.f20808c;
    }

    @Override // com.google.android.datatransport.runtime.backends.CreationContext
    public h2.a getWallClock() {
        return this.f20807b;
    }

    public int hashCode() {
        return ((((((this.f20806a.hashCode() ^ 1000003) * 1000003) ^ this.f20807b.hashCode()) * 1000003) ^ this.f20808c.hashCode()) * 1000003) ^ this.f20809d.hashCode();
    }

    public String toString() {
        return "CreationContext{applicationContext=" + this.f20806a + ", wallClock=" + this.f20807b + ", monotonicClock=" + this.f20808c + ", backendName=" + this.f20809d + "}";
    }
}
