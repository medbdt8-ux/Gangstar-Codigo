package io.bidmachine.util;

import android.content.SharedPreferences;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class SharedPreferenceUtilsKt {
    public static final void clear(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        for (String key : sharedPreferences.getAll().keySet()) {
            Intrinsics.checkNotNullExpressionValue(key, "key");
            remove(sharedPreferences, key);
        }
    }

    public static final void edit(@NotNull SharedPreferences sharedPreferences, @NotNull oc.l editAction) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(editAction, "editAction");
        try {
            SharedPreferences.Editor edit$lambda$8$lambda$7 = sharedPreferences.edit();
            Intrinsics.checkNotNullExpressionValue(edit$lambda$8$lambda$7, "edit$lambda$8$lambda$7");
            editAction.invoke(edit$lambda$8$lambda$7);
            edit$lambda$8$lambda$7.apply();
            kotlin.m mVar = kotlin.m.f77947a;
        } catch (Throwable unused) {
        }
    }

    public static final int optInt(@NotNull SharedPreferences sharedPreferences, @NotNull String key, int i10) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (sharedPreferences.contains(key)) {
            return sharedPreferences.getInt(key, i10);
        }
        kotlin.m mVar = kotlin.m.f77947a;
        return i10;
    }

    public static final long optLong(@NotNull SharedPreferences sharedPreferences, @NotNull String key, long j10) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (sharedPreferences.contains(key)) {
            return sharedPreferences.getLong(key, j10);
        }
        kotlin.m mVar = kotlin.m.f77947a;
        return j10;
    }

    @NotNull
    public static final String optString(@NotNull SharedPreferences sharedPreferences, @NotNull String key, @NotNull String defValue) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defValue, "defValue");
        String strOptStringOrNull = optStringOrNull(sharedPreferences, key, null);
        return strOptStringOrNull == null ? defValue : strOptStringOrNull;
    }

    @Nullable
    public static final String optStringOrNull(@NotNull SharedPreferences sharedPreferences, @NotNull String key, @Nullable String str) {
        String string;
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            if (sharedPreferences.contains(key) && (string = sharedPreferences.getString(key, str)) != null) {
                return string;
            }
            kotlin.m mVar = kotlin.m.f77947a;
        } catch (Throwable unused) {
        }
        return str;
    }

    public static /* synthetic */ String optStringOrNull$default(SharedPreferences sharedPreferences, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        return optStringOrNull(sharedPreferences, str, str2);
    }

    public static final void putIntOrRemove(@NotNull SharedPreferences sharedPreferences, @NotNull String key, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (num == null) {
            remove(sharedPreferences, key);
            return;
        }
        SharedPreferences.Editor putOrRemove$lambda$12 = sharedPreferences.edit();
        Intrinsics.checkNotNullExpressionValue(putOrRemove$lambda$12, "putOrRemove$lambda$12");
        putOrRemove$lambda$12.putInt(key, num.intValue());
        putOrRemove$lambda$12.apply();
    }

    public static final void putLongOrRemove(@NotNull SharedPreferences sharedPreferences, @NotNull String key, @Nullable Long l10) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (l10 == null) {
            remove(sharedPreferences, key);
            return;
        }
        SharedPreferences.Editor putOrRemove$lambda$12 = sharedPreferences.edit();
        Intrinsics.checkNotNullExpressionValue(putOrRemove$lambda$12, "putOrRemove$lambda$12");
        putOrRemove$lambda$12.putLong(key, l10.longValue());
        putOrRemove$lambda$12.apply();
    }

    public static final void putStringOrRemove(@NotNull SharedPreferences sharedPreferences, @NotNull String key, @Nullable String str) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (str == null) {
            remove(sharedPreferences, key);
            return;
        }
        SharedPreferences.Editor putOrRemove$lambda$12 = sharedPreferences.edit();
        Intrinsics.checkNotNullExpressionValue(putOrRemove$lambda$12, "putOrRemove$lambda$12");
        putOrRemove$lambda$12.putString(key, str);
        putOrRemove$lambda$12.apply();
    }

    public static final void remove(@NotNull SharedPreferences sharedPreferences, @NotNull String key) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        sharedPreferences.edit().remove(key).apply();
    }

    public static final void remove(@NotNull SharedPreferences sharedPreferences, @NotNull String... keys) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(keys, "keys");
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        for (String str : keys) {
            editorEdit.remove(str);
        }
        editorEdit.apply();
    }

    @NotNull
    public static final SharedPreferences.Editor putIntOrRemove(@NotNull SharedPreferences.Editor editor, @NotNull String key, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(editor, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (num == null) {
            editor.remove(key);
        } else {
            editor.putInt(key, num.intValue());
        }
        return editor;
    }

    @NotNull
    public static final SharedPreferences.Editor putLongOrRemove(@NotNull SharedPreferences.Editor editor, @NotNull String key, @Nullable Long l10) {
        Intrinsics.checkNotNullParameter(editor, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (l10 == null) {
            editor.remove(key);
        } else {
            editor.putLong(key, l10.longValue());
        }
        return editor;
    }

    @NotNull
    public static final SharedPreferences.Editor putStringOrRemove(@NotNull SharedPreferences.Editor editor, @NotNull String key, @Nullable String str) {
        Intrinsics.checkNotNullParameter(editor, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (str == null) {
            editor.remove(key);
        } else {
            editor.putString(key, str);
        }
        return editor;
    }
}
