package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.util.Preconditions;
import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class l implements s.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f10808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10809c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f10810d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Class f10811e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Class f10812f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final s.b f10813g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map f10814h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final s.d f10815i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f10816j;

    l(Object obj, s.b bVar, int i10, int i11, Map map, Class cls, Class cls2, s.d dVar) {
        this.f10808b = Preconditions.checkNotNull(obj);
        this.f10813g = (s.b) Preconditions.checkNotNull(bVar, "Signature must not be null");
        this.f10809c = i10;
        this.f10810d = i11;
        this.f10814h = (Map) Preconditions.checkNotNull(map);
        this.f10811e = (Class) Preconditions.checkNotNull(cls, "Resource class must not be null");
        this.f10812f = (Class) Preconditions.checkNotNull(cls2, "Transcode class must not be null");
        this.f10815i = (s.d) Preconditions.checkNotNull(dVar);
    }

    @Override // s.b
    public boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f10808b.equals(lVar.f10808b) && this.f10813g.equals(lVar.f10813g) && this.f10810d == lVar.f10810d && this.f10809c == lVar.f10809c && this.f10814h.equals(lVar.f10814h) && this.f10811e.equals(lVar.f10811e) && this.f10812f.equals(lVar.f10812f) && this.f10815i.equals(lVar.f10815i);
    }

    @Override // s.b
    public int hashCode() {
        if (this.f10816j == 0) {
            int iHashCode = this.f10808b.hashCode();
            this.f10816j = iHashCode;
            int iHashCode2 = (((((iHashCode * 31) + this.f10813g.hashCode()) * 31) + this.f10809c) * 31) + this.f10810d;
            this.f10816j = iHashCode2;
            int iHashCode3 = (iHashCode2 * 31) + this.f10814h.hashCode();
            this.f10816j = iHashCode3;
            int iHashCode4 = (iHashCode3 * 31) + this.f10811e.hashCode();
            this.f10816j = iHashCode4;
            int iHashCode5 = (iHashCode4 * 31) + this.f10812f.hashCode();
            this.f10816j = iHashCode5;
            this.f10816j = (iHashCode5 * 31) + this.f10815i.hashCode();
        }
        return this.f10816j;
    }

    public String toString() {
        return "EngineKey{model=" + this.f10808b + ", width=" + this.f10809c + ", height=" + this.f10810d + ", resourceClass=" + this.f10811e + ", transcodeClass=" + this.f10812f + ", signature=" + this.f10813g + ", hashCode=" + this.f10816j + ", transformations=" + this.f10814h + ", options=" + this.f10815i + '}';
    }

    @Override // s.b
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }
}
