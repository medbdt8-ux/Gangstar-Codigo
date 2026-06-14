package com.facebook.share;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public interface Sharer {

    public static final class Result {

        @Nullable
        private final String postId;

        public Result(@Nullable String str) {
            this.postId = str;
        }

        @Nullable
        public final String getPostId() {
            return this.postId;
        }
    }

    boolean getShouldFailOnDataError();

    void setShouldFailOnDataError(boolean z10);
}
