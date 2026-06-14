package io.ktor.client.plugins.cache.storage;

import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: loaded from: classes10.dex */
public final class h implements oc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f68938a = new h();

    @Override // oc.a
    public final Mutex invoke() {
        return MutexKt.Mutex$default(false, 1, null);
    }
}
