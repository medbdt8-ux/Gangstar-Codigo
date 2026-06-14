package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.persistence.FileStore;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
class CrashlyticsFileMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f28844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FileStore f28845b;

    public CrashlyticsFileMarker(String str, FileStore fileStore) {
        this.f28844a = str;
        this.f28845b = fileStore;
    }

    private File a() {
        return this.f28845b.getCommonFile(this.f28844a);
    }

    public boolean create() {
        try {
            return a().createNewFile();
        } catch (IOException e10) {
            Logger.getLogger().e("Error creating marker: " + this.f28844a, e10);
            return false;
        }
    }

    public boolean isPresent() {
        return a().exists();
    }

    public boolean remove() {
        return a().delete();
    }
}
