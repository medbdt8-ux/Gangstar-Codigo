package com.google.firebase.dynamiclinks;

import android.content.Intent;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.dynamiclinks.DynamicLink;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public abstract class FirebaseDynamicLinks {
    @NonNull
    @Deprecated
    public static synchronized FirebaseDynamicLinks getInstance() {
        return getInstance(FirebaseApp.getInstance());
    }

    @NonNull
    @Deprecated
    public abstract DynamicLink.Builder createDynamicLink();

    @NonNull
    @Deprecated
    public abstract Task<PendingDynamicLinkData> getDynamicLink(@Nullable Intent intent);

    @NonNull
    @Deprecated
    public abstract Task<PendingDynamicLinkData> getDynamicLink(@NonNull Uri uri);

    @NonNull
    @Deprecated
    public static synchronized FirebaseDynamicLinks getInstance(@NonNull FirebaseApp firebaseApp) {
        return (FirebaseDynamicLinks) firebaseApp.get(FirebaseDynamicLinks.class);
    }
}
