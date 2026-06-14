package r4;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes7.dex */
public class e implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f82139a;

    public e(Context context, String str, int i10) {
        this.f82139a = context.getSharedPreferences(str, i10);
    }

    @Override // r4.d
    public void clear() {
        this.f82139a.edit().clear().commit();
    }

    @Override // r4.d
    public boolean getBoolean(String str) {
        return this.f82139a.getBoolean(str, false);
    }

    @Override // r4.d
    public int getInt(String str) {
        return this.f82139a.getInt(str, 0);
    }

    @Override // r4.d
    public long getLong(String str) {
        return this.f82139a.getLong(str, 0L);
    }

    @Override // r4.d
    public String getString(String str) {
        return this.f82139a.getString(str, "");
    }

    @Override // r4.d
    public void putBoolean(String str, boolean z10) {
        SharedPreferences.Editor editorEdit = this.f82139a.edit();
        editorEdit.putBoolean(str, z10);
        if (editorEdit.commit()) {
            return;
        }
        editorEdit.commit();
    }

    @Override // r4.d
    public void putInt(String str, int i10) {
        SharedPreferences.Editor editorEdit = this.f82139a.edit();
        editorEdit.putInt(str, i10);
        if (editorEdit.commit()) {
            return;
        }
        editorEdit.commit();
    }

    @Override // r4.d
    public void putLong(String str, long j10) {
        SharedPreferences.Editor editorEdit = this.f82139a.edit();
        editorEdit.putLong(str, j10);
        if (editorEdit.commit()) {
            return;
        }
        editorEdit.commit();
    }

    @Override // r4.d
    public void putString(String str, String str2) {
        SharedPreferences.Editor editorEdit = this.f82139a.edit();
        editorEdit.putString(str, str2);
        if (editorEdit.commit()) {
            return;
        }
        editorEdit.commit();
    }

    @Override // r4.d
    public void remove(String str) {
        SharedPreferences.Editor editorEdit = this.f82139a.edit();
        editorEdit.remove(str);
        if (editorEdit.commit()) {
            return;
        }
        editorEdit.commit();
    }

    @Override // r4.d
    public int getInt(String str, int i10) {
        return this.f82139a.getInt(str, i10);
    }
}
