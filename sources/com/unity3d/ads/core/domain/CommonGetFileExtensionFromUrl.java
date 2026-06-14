package com.unity3d.ads.core.domain;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class CommonGetFileExtensionFromUrl implements GetFileExtensionFromUrl {

    @NotNull
    private final RemoveUrlQuery removeUrlQuery;

    public CommonGetFileExtensionFromUrl(@NotNull RemoveUrlQuery removeUrlQuery) {
        Intrinsics.checkNotNullParameter(removeUrlQuery, "removeUrlQuery");
        this.removeUrlQuery = removeUrlQuery;
    }

    @NotNull
    public final RemoveUrlQuery getRemoveUrlQuery() {
        return this.removeUrlQuery;
    }

    @Override // com.unity3d.ads.core.domain.GetFileExtensionFromUrl
    @Nullable
    public String invoke(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String strInvoke = this.removeUrlQuery.invoke(url);
        if (strInvoke == null) {
            return null;
        }
        String strSubstringAfterLast$default = j.substringAfterLast$default(strInvoke, '/', (String) null, 2, (Object) null);
        if (!j.contains$default((CharSequence) strSubstringAfterLast$default, '.', false, 2, (Object) null)) {
            return null;
        }
        String strSubstringAfterLast$default2 = j.substringAfterLast$default(strSubstringAfterLast$default, '.', (String) null, 2, (Object) null);
        if (strSubstringAfterLast$default2.length() == 0) {
            return null;
        }
        return strSubstringAfterLast$default2;
    }
}
