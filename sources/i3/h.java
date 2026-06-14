package i3;

import android.content.SharedPreferences;
import android.util.Log;
import com.google.android.vending.licensing.ValidationException;

/* JADX INFO: loaded from: classes5.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f55242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f55243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SharedPreferences.Editor f55244c = null;

    public h(SharedPreferences sharedPreferences, f fVar) {
        this.f55242a = sharedPreferences;
        this.f55243b = fVar;
    }

    public void commit() {
        SharedPreferences.Editor editor = this.f55244c;
        if (editor != null) {
            editor.commit();
            this.f55244c = null;
        }
    }

    public String getString(String str, String str2) {
        String string = this.f55242a.getString(str, null);
        if (string == null) {
            return str2;
        }
        try {
            return this.f55243b.unobfuscate(string, str);
        } catch (ValidationException unused) {
            Log.w("PreferenceObfuscator", "Validation error while reading preference: " + str);
            return str2;
        }
    }

    public void putString(String str, String str2) {
        if (this.f55244c == null) {
            this.f55244c = this.f55242a.edit();
        }
        this.f55244c.putString(str, this.f55243b.obfuscate(str2, str));
    }
}
