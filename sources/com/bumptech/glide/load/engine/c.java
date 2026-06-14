package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
final class c implements s.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s.b f10677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s.b f10678c;

    c(s.b bVar, s.b bVar2) {
        this.f10677b = bVar;
        this.f10678c = bVar2;
    }

    @Override // s.b
    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f10677b.equals(cVar.f10677b) && this.f10678c.equals(cVar.f10678c);
    }

    @Override // s.b
    public int hashCode() {
        return (this.f10677b.hashCode() * 31) + this.f10678c.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f10677b + ", signature=" + this.f10678c + '}';
    }

    @Override // s.b
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        this.f10677b.updateDiskCacheKey(messageDigest);
        this.f10678c.updateDiskCacheKey(messageDigest);
    }
}
