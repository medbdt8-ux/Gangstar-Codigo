package com.audiomob.sdk.utility;

import android.content.Context;
import android.content.SharedPreferences;
import com.audiomob.sdk.data.requests.CustomUser;
import com.audiomob.sdk.data.requests.DeveloperData;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class DeveloperUtility {
    private static final int CUSTOM_USER_CHARACTER_LIMIT = 500;

    @NotNull
    private static final String CUSTOM_USER_ID_KEY = "AUDIOMOB_customUserId";

    @NotNull
    private static final String CUSTOM_USER_TYPE_KEY = "AUDIOMOB_customUserType";

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final int MAXIMUM_CUSTOM_ATTRIBUTES_COUNT = 5;
    private static final int MAXIMUM_CUSTOM_ATTRIBUTE_KEY_CHARACTERS = 50;
    private static final int MAXIMUM_CUSTOM_ATTRIBUTE_VALUE_CHARACTERS = 100;

    @NotNull
    private static final String PREF_NAME = "AudiomobDeveloperData";

    @NotNull
    private final Map<String, String> customAttributes;

    @Nullable
    private CustomUser customUser;

    @NotNull
    private final SharedPreferences sharedPreferences;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        private Companion() {
        }
    }

    public DeveloperUtility(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREF_NAME, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.sharedPreferences = sharedPreferences;
        this.customAttributes = new LinkedHashMap();
        loadCustomUser();
    }

    private final List<String> convertAttributesToStringArray() {
        if (this.customAttributes.isEmpty()) {
            return b0.emptyList();
        }
        Map<String, String> map = this.customAttributes;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(sanitizeString(entry.getKey(), false) + ':' + sanitizeString(entry.getValue(), false));
        }
        return arrayList;
    }

    private final void loadCustomUser() {
        String string = this.sharedPreferences.getString(CUSTOM_USER_TYPE_KEY, null);
        String string2 = this.sharedPreferences.getString(CUSTOM_USER_ID_KEY, null);
        if (string == null || string.length() == 0 || string2 == null || string2.length() == 0) {
            return;
        }
        this.customUser = new CustomUser(string, string2);
    }

    private final String sanitizeString(String str, boolean z10) throws IOException {
        String strReplace$default = j.replace$default(j.replace$default(str, "\\", "\\\\", false, 4, (Object) null), "\"", "\\\"", false, 4, (Object) null);
        StringBuilder sb2 = new StringBuilder();
        int length = strReplace$default.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = strReplace$default.charAt(i10);
            if (!Character.isISOControl(cCharAt)) {
                sb2.append(cCharAt);
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "filterTo(StringBuilder(), predicate).toString()");
        String string2 = j.trimEnd(string).toString();
        if (!z10) {
            return string2;
        }
        return '\"' + string2 + '\"';
    }

    static /* synthetic */ String sanitizeString$default(DeveloperUtility developerUtility, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return developerUtility.sanitizeString(str, z10);
    }

    public final void addCustomAttribute(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (key.length() == 0) {
            new AMDebug().print("Failed to add custom attribute: Key is null or empty.");
            return;
        }
        if (value.length() == 0) {
            new AMDebug().print("Failed to add custom attribute: Value for " + key + " is null or empty.");
            return;
        }
        if (key.length() > 50) {
            new AMDebug().print("Failed to add custom attribute: Key characters count limit reached.");
            return;
        }
        if (value.length() > 100) {
            new AMDebug().print("Failed to add custom attribute: Value characters count limit reached.");
        } else if (this.customAttributes.size() < 5 || this.customAttributes.containsKey(key)) {
            this.customAttributes.put(key, value);
        } else {
            new AMDebug().print("Failed to add custom attribute: Custom attributes count limit reached.");
        }
    }

    @Nullable
    public final CustomUser getCustomUser() {
        return this.customUser;
    }

    @Nullable
    public final DeveloperData getDeveloperData() {
        CustomUser customUser = this.customUser;
        List<String> listConvertAttributesToStringArray = convertAttributesToStringArray();
        if (customUser == null && listConvertAttributesToStringArray.isEmpty()) {
            return null;
        }
        return new DeveloperData(customUser, listConvertAttributesToStringArray);
    }

    public final void removeAllCustomAttributes() {
        this.customAttributes.clear();
    }

    public final void removeCustomAttribute(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (key.length() == 0) {
            new AMDebug().print("Failed to remove custom attribute: Key is null or empty.");
        } else if (this.customAttributes.isEmpty()) {
            new AMDebug().print("Failed to remove custom attribute: No custom attributes exist.");
        } else {
            this.customAttributes.remove(key);
        }
    }

    public final void setCustomUser(@Nullable String str, @Nullable String str2) {
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            this.customUser = null;
            SharedPreferences.Editor editor = this.sharedPreferences.edit();
            Intrinsics.checkNotNullExpressionValue(editor, "editor");
            editor.remove(CUSTOM_USER_TYPE_KEY).remove(CUSTOM_USER_ID_KEY);
            editor.apply();
            return;
        }
        if (str.length() > 500 || str2.length() > 500) {
            new AMDebug().print("Can't save Custom User value as it exceeds the allowed character limit of 500");
            return;
        }
        this.customUser = new CustomUser(str, str2);
        SharedPreferences.Editor editor2 = this.sharedPreferences.edit();
        Intrinsics.checkNotNullExpressionValue(editor2, "editor");
        editor2.putString(CUSTOM_USER_TYPE_KEY, str).putString(CUSTOM_USER_ID_KEY, str2);
        editor2.apply();
    }
}
