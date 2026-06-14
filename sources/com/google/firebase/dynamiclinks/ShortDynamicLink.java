package com.google.firebase.dynamiclinks;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public interface ShortDynamicLink {

    @Retention(RetentionPolicy.SOURCE)
    public @interface Suffix {
        public static final int SHORT = 2;
        public static final int UNGUESSABLE = 1;
    }

    @Deprecated
    public interface Warning {
        @Nullable
        @Deprecated
        String getCode();

        @Nullable
        @Deprecated
        String getMessage();
    }

    @Nullable
    @Deprecated
    Uri getPreviewLink();

    @Nullable
    @Deprecated
    Uri getShortLink();

    @NonNull
    @Deprecated
    List<? extends Warning> getWarnings();
}
