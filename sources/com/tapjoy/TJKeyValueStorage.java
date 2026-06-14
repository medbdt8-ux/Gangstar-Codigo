package com.tapjoy;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Map;
import kotlin.jvm.internal.DoubleCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class TJKeyValueStorage {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f53038a;

    public TJKeyValueStorage(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f53038a = context.getSharedPreferences("tjJSSharedPreference", 0);
    }

    public final boolean contains(@Nullable String str) {
        SharedPreferences sharedPreferences = this.f53038a;
        if (sharedPreferences != null) {
            return sharedPreferences.contains(str);
        }
        return false;
    }

    @Nullable
    public final Map<String, ?> getAll() {
        SharedPreferences sharedPreferences = this.f53038a;
        if (sharedPreferences != null) {
            return sharedPreferences.getAll();
        }
        return null;
    }

    public final boolean getBoolean(@Nullable String str, boolean z10) {
        SharedPreferences sharedPreferences = this.f53038a;
        if (sharedPreferences != null) {
            return sharedPreferences.getBoolean(str, z10);
        }
        return false;
    }

    public final double getDouble(@Nullable String str, double d10) {
        DoubleCompanionObject doubleCompanionObject = DoubleCompanionObject.f77904a;
        SharedPreferences sharedPreferences = this.f53038a;
        return Double.longBitsToDouble(sharedPreferences != null ? sharedPreferences.getLong(str, (long) d10) : -1L);
    }

    public final float getFloat(@Nullable String str, float f10) {
        SharedPreferences sharedPreferences = this.f53038a;
        if (sharedPreferences != null) {
            return sharedPreferences.getFloat(str, f10);
        }
        return -1.0f;
    }

    public final int getInt(@Nullable String str, int i10) {
        SharedPreferences sharedPreferences = this.f53038a;
        if (sharedPreferences != null) {
            return sharedPreferences.getInt(str, i10);
        }
        return -1;
    }

    public final long getLong(@Nullable String str, long j10) {
        SharedPreferences sharedPreferences = this.f53038a;
        if (sharedPreferences != null) {
            return sharedPreferences.getLong(str, j10);
        }
        return -1L;
    }

    public final int getSize() {
        Map<String, ?> all;
        SharedPreferences sharedPreferences = this.f53038a;
        if (sharedPreferences == null || (all = sharedPreferences.getAll()) == null) {
            return 0;
        }
        return all.size();
    }

    @Nullable
    public final String getString(@Nullable String str, @Nullable String str2) {
        SharedPreferences sharedPreferences = this.f53038a;
        if (sharedPreferences != null) {
            return sharedPreferences.getString(str, str2);
        }
        return null;
    }

    @Nullable
    public final Object getValue(@Nullable String str) {
        Map<String, ?> all;
        SharedPreferences sharedPreferences = this.f53038a;
        Object obj = (sharedPreferences == null || (all = sharedPreferences.getAll()) == null) ? null : all.get(str);
        if (obj == null) {
            return null;
        }
        if (obj instanceof String) {
            CharSequence charSequence = (CharSequence) obj;
            return kotlin.text.j.contains$default(charSequence, (CharSequence) "tjJSON@", false, 2, (Object) null) ? new JSONObject(kotlin.text.j.replace$default((String) obj, "tjJSON@", "", false, 4, (Object) null)) : kotlin.text.j.contains$default(charSequence, (CharSequence) "tjJSONArray@", false, 2, (Object) null) ? new JSONArray(kotlin.text.j.replace$default((String) obj, "tjJSONArray@", "", false, 4, (Object) null)) : obj;
        }
        if (!(obj instanceof Long)) {
            return obj;
        }
        DoubleCompanionObject doubleCompanionObject = DoubleCompanionObject.f77904a;
        return Double.valueOf(Double.longBitsToDouble(((Number) obj).longValue()));
    }

    @Nullable
    public final Object getValueType(@Nullable String str) {
        Map<String, ?> all;
        Object obj;
        SharedPreferences sharedPreferences = this.f53038a;
        if (sharedPreferences == null || (all = sharedPreferences.getAll()) == null || (obj = all.get(str)) == null) {
            return null;
        }
        return obj.getClass();
    }

    public final void remove(@Nullable String str) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorRemove;
        SharedPreferences sharedPreferences = this.f53038a;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null || (editorRemove = editorEdit.remove(str)) == null) {
            return;
        }
        editorRemove.apply();
    }

    public final void reset() {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorClear;
        SharedPreferences sharedPreferences = this.f53038a;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null || (editorClear = editorEdit.clear()) == null) {
            return;
        }
        editorClear.apply();
    }

    public final void setValue(@Nullable String str, @Nullable Object obj) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorRemove;
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit2;
        SharedPreferences.Editor editorPutBoolean;
        SharedPreferences.Editor editorEdit3;
        SharedPreferences.Editor editorPutFloat;
        SharedPreferences.Editor editorEdit4;
        SharedPreferences.Editor editorPutLong;
        SharedPreferences.Editor editorEdit5;
        SharedPreferences.Editor editorPutLong2;
        SharedPreferences.Editor editorEdit6;
        SharedPreferences.Editor editorEdit7;
        SharedPreferences.Editor editorEdit8;
        SharedPreferences.Editor editorPutInt;
        SharedPreferences.Editor editorEdit9;
        SharedPreferences.Editor editorPutString;
        if (obj == null || obj == JSONObject.NULL) {
            SharedPreferences sharedPreferences2 = this.f53038a;
            if (sharedPreferences2 == null || (editorEdit = sharedPreferences2.edit()) == null || (editorRemove = editorEdit.remove(str)) == null) {
                return;
            }
            editorRemove.apply();
            return;
        }
        if (obj instanceof String) {
            SharedPreferences sharedPreferences3 = this.f53038a;
            if (sharedPreferences3 == null || (editorEdit9 = sharedPreferences3.edit()) == null || (editorPutString = editorEdit9.putString(str, (String) obj)) == null) {
                return;
            }
            editorPutString.apply();
            return;
        }
        if (obj instanceof Integer) {
            SharedPreferences sharedPreferences4 = this.f53038a;
            if (sharedPreferences4 == null || (editorEdit8 = sharedPreferences4.edit()) == null || (editorPutInt = editorEdit8.putInt(str, ((Number) obj).intValue())) == null) {
                return;
            }
            editorPutInt.apply();
            return;
        }
        if (obj instanceof JSONObject) {
            SharedPreferences sharedPreferences5 = this.f53038a;
            if (sharedPreferences5 == null || (editorEdit7 = sharedPreferences5.edit()) == null) {
                return;
            }
            SharedPreferences.Editor editorPutString2 = editorEdit7.putString(str, "tjJSON@" + obj);
            if (editorPutString2 != null) {
                editorPutString2.apply();
                return;
            }
            return;
        }
        if (obj instanceof JSONArray) {
            SharedPreferences sharedPreferences6 = this.f53038a;
            if (sharedPreferences6 == null || (editorEdit6 = sharedPreferences6.edit()) == null) {
                return;
            }
            SharedPreferences.Editor editorPutString3 = editorEdit6.putString(str, "tjJSONArray@" + obj);
            if (editorPutString3 != null) {
                editorPutString3.apply();
                return;
            }
            return;
        }
        if (obj instanceof Long) {
            SharedPreferences sharedPreferences7 = this.f53038a;
            if (sharedPreferences7 == null || (editorEdit5 = sharedPreferences7.edit()) == null || (editorPutLong2 = editorEdit5.putLong(str, ((Number) obj).longValue())) == null) {
                return;
            }
            editorPutLong2.apply();
            return;
        }
        if (obj instanceof Double) {
            SharedPreferences sharedPreferences8 = this.f53038a;
            if (sharedPreferences8 == null || (editorEdit4 = sharedPreferences8.edit()) == null || (editorPutLong = editorEdit4.putLong(str, Double.doubleToRawLongBits(((Number) obj).doubleValue()))) == null) {
                return;
            }
            editorPutLong.apply();
            return;
        }
        if (obj instanceof Float) {
            SharedPreferences sharedPreferences9 = this.f53038a;
            if (sharedPreferences9 == null || (editorEdit3 = sharedPreferences9.edit()) == null || (editorPutFloat = editorEdit3.putFloat(str, ((Number) obj).floatValue())) == null) {
                return;
            }
            editorPutFloat.apply();
            return;
        }
        if (!(obj instanceof Boolean) || (sharedPreferences = this.f53038a) == null || (editorEdit2 = sharedPreferences.edit()) == null || (editorPutBoolean = editorEdit2.putBoolean(str, ((Boolean) obj).booleanValue())) == null) {
            return;
        }
        editorPutBoolean.apply();
    }

    public TJKeyValueStorage(@NotNull Context context, @Nullable String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f53038a = context.getSharedPreferences(str, 0);
    }
}
