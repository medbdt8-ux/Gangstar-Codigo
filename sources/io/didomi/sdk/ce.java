package io.didomi.sdk;

import android.content.SharedPreferences;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ce implements SharedPreferences {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final pl f65437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final SharedPreferences f65438b;

    public static final class a implements SharedPreferences.Editor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final pl f65439a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final SharedPreferences.Editor f65440b;

        public a(@NotNull pl userStorageRepository, @NotNull SharedPreferences.Editor editor) {
            Intrinsics.checkNotNullParameter(userStorageRepository, "userStorageRepository");
            Intrinsics.checkNotNullParameter(editor, "editor");
            this.f65439a = userStorageRepository;
            this.f65440b = editor;
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            this.f65440b.apply();
        }

        @Override // android.content.SharedPreferences.Editor
        @NotNull
        public SharedPreferences.Editor clear() {
            SharedPreferences.Editor editorClear = this.f65440b.clear();
            Intrinsics.checkNotNullExpressionValue(editorClear, "clear(...)");
            return editorClear;
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            return this.f65440b.commit();
        }

        @Override // android.content.SharedPreferences.Editor
        @NotNull
        public SharedPreferences.Editor putBoolean(@NotNull String key, boolean z10) {
            Intrinsics.checkNotNullParameter(key, "key");
            SharedPreferences.Editor editor = this.f65440b;
            for (String str : this.f65439a.b(key)) {
                editor.putBoolean(str, z10);
            }
            return editor;
        }

        @Override // android.content.SharedPreferences.Editor
        @NotNull
        public SharedPreferences.Editor putFloat(@NotNull String key, float f10) {
            Intrinsics.checkNotNullParameter(key, "key");
            SharedPreferences.Editor editor = this.f65440b;
            for (String str : this.f65439a.b(key)) {
                editor.putFloat(str, f10);
            }
            return editor;
        }

        @Override // android.content.SharedPreferences.Editor
        @NotNull
        public SharedPreferences.Editor putInt(@NotNull String key, int i10) {
            Intrinsics.checkNotNullParameter(key, "key");
            SharedPreferences.Editor editor = this.f65440b;
            for (String str : this.f65439a.b(key)) {
                editor.putInt(str, i10);
            }
            return editor;
        }

        @Override // android.content.SharedPreferences.Editor
        @NotNull
        public SharedPreferences.Editor putLong(@NotNull String key, long j10) {
            Intrinsics.checkNotNullParameter(key, "key");
            SharedPreferences.Editor editor = this.f65440b;
            for (String str : this.f65439a.b(key)) {
                editor.putLong(str, j10);
            }
            return editor;
        }

        @Override // android.content.SharedPreferences.Editor
        @NotNull
        public SharedPreferences.Editor putString(@NotNull String key, @Nullable String str) {
            Intrinsics.checkNotNullParameter(key, "key");
            SharedPreferences.Editor editor = this.f65440b;
            for (String str2 : this.f65439a.b(key)) {
                editor.putString(str2, str);
            }
            return editor;
        }

        @Override // android.content.SharedPreferences.Editor
        @NotNull
        public SharedPreferences.Editor putStringSet(@NotNull String key, @Nullable Set<String> set) {
            Intrinsics.checkNotNullParameter(key, "key");
            SharedPreferences.Editor editor = this.f65440b;
            for (String str : this.f65439a.b(key)) {
                editor.putStringSet(str, set);
            }
            return editor;
        }

        @Override // android.content.SharedPreferences.Editor
        @NotNull
        public SharedPreferences.Editor remove(@NotNull String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            SharedPreferences.Editor editor = this.f65440b;
            for (String str : this.f65439a.b(key)) {
                editor.remove(str);
            }
            return editor;
        }
    }

    public ce(@NotNull pl userStorageRepository, @NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(userStorageRepository, "userStorageRepository");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.f65437a = userStorageRepository;
        this.f65438b = sharedPreferences;
    }

    @Override // android.content.SharedPreferences
    public boolean contains(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f65438b.contains(this.f65437a.a(key));
    }

    @Override // android.content.SharedPreferences
    @NotNull
    public SharedPreferences.Editor edit() {
        pl plVar = this.f65437a;
        SharedPreferences.Editor editorEdit = this.f65438b.edit();
        Intrinsics.checkNotNullExpressionValue(editorEdit, "edit(...)");
        return new a(plVar, editorEdit);
    }

    @Override // android.content.SharedPreferences
    @NotNull
    public Map<String, ?> getAll() {
        Map<String, ?> all = this.f65438b.getAll();
        Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
        return all;
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(@NotNull String key, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f65438b.getBoolean(this.f65437a.a(key), z10);
    }

    @Override // android.content.SharedPreferences
    public float getFloat(@NotNull String key, float f10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f65438b.getFloat(this.f65437a.a(key), f10);
    }

    @Override // android.content.SharedPreferences
    public int getInt(@NotNull String key, int i10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f65438b.getInt(this.f65437a.a(key), i10);
    }

    @Override // android.content.SharedPreferences
    public long getLong(@NotNull String key, long j10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f65438b.getLong(this.f65437a.a(key), j10);
    }

    @Override // android.content.SharedPreferences
    @Nullable
    public String getString(@NotNull String key, @Nullable String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f65438b.getString(this.f65437a.a(key), str);
    }

    @Override // android.content.SharedPreferences
    @Nullable
    public Set<String> getStringSet(@NotNull String key, @Nullable Set<String> set) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f65438b.getStringSet(this.f65437a.a(key), set);
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(@Nullable SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f65438b.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(@Nullable SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f65438b.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }
}
