package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f10745a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f10746b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f10747c = new c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h f10748d = new d();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h f10749e = new e();

    class a extends h {
        a() {
        }

        @Override // com.bumptech.glide.load.engine.h
        public boolean decodeCachedData() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.h
        public boolean decodeCachedResource() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.h
        public boolean isDataCacheable(DataSource dataSource) {
            return dataSource == DataSource.REMOTE;
        }

        @Override // com.bumptech.glide.load.engine.h
        public boolean isResourceCacheable(boolean z10, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return (dataSource == DataSource.RESOURCE_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }
    }

    class b extends h {
        b() {
        }

        @Override // com.bumptech.glide.load.engine.h
        public boolean decodeCachedData() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.h
        public boolean decodeCachedResource() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.h
        public boolean isDataCacheable(DataSource dataSource) {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.h
        public boolean isResourceCacheable(boolean z10, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return false;
        }
    }

    class c extends h {
        c() {
        }

        @Override // com.bumptech.glide.load.engine.h
        public boolean decodeCachedData() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.h
        public boolean decodeCachedResource() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.h
        public boolean isDataCacheable(DataSource dataSource) {
            return (dataSource == DataSource.DATA_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }

        @Override // com.bumptech.glide.load.engine.h
        public boolean isResourceCacheable(boolean z10, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return false;
        }
    }

    class d extends h {
        d() {
        }

        @Override // com.bumptech.glide.load.engine.h
        public boolean decodeCachedData() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.h
        public boolean decodeCachedResource() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.h
        public boolean isDataCacheable(DataSource dataSource) {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.h
        public boolean isResourceCacheable(boolean z10, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return (dataSource == DataSource.RESOURCE_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }
    }

    class e extends h {
        e() {
        }

        @Override // com.bumptech.glide.load.engine.h
        public boolean decodeCachedData() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.h
        public boolean decodeCachedResource() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.h
        public boolean isDataCacheable(DataSource dataSource) {
            return dataSource == DataSource.REMOTE;
        }

        @Override // com.bumptech.glide.load.engine.h
        public boolean isResourceCacheable(boolean z10, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return ((z10 && dataSource == DataSource.DATA_DISK_CACHE) || dataSource == DataSource.LOCAL) && encodeStrategy == EncodeStrategy.TRANSFORMED;
        }
    }

    public abstract boolean decodeCachedData();

    public abstract boolean decodeCachedResource();

    public abstract boolean isDataCacheable(DataSource dataSource);

    public abstract boolean isResourceCacheable(boolean z10, DataSource dataSource, EncodeStrategy encodeStrategy);
}
