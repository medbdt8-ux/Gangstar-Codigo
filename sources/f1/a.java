package f1;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.digitalturbine.ignite.authenticator.events.c;
import com.digitalturbine.ignite.authenticator.events.d;
import d1.b;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.NoSuchPaddingException;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f54678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f54679b = new b();

    public a(Context context) {
        this.f54678a = context.getSharedPreferences("odt_storage", 0);
    }

    public final void a(String str) {
        try {
            Pair pairA = this.f54679b.a(str);
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(pairA.first).put(pairA.second);
            this.f54678a.edit().putString("odt", jSONArray.toString()).apply();
        } catch (IOException e10) {
            e = e10;
            com.digitalturbine.ignite.authenticator.events.b.a(d.ENCRYPTION_EXCEPTION, com.digitalturbine.ignite.authenticator.utils.events.a.a(e, c.FAILED_STORE_ENCRYPTED_DATA));
        } catch (InvalidAlgorithmParameterException e11) {
            e = e11;
            com.digitalturbine.ignite.authenticator.events.b.a(d.ENCRYPTION_EXCEPTION, com.digitalturbine.ignite.authenticator.utils.events.a.a(e, c.FAILED_STORE_ENCRYPTED_DATA));
        } catch (InvalidKeyException e12) {
            e = e12;
            com.digitalturbine.ignite.authenticator.events.b.a(d.ENCRYPTION_EXCEPTION, com.digitalturbine.ignite.authenticator.utils.events.a.a(e, c.FAILED_STORE_ENCRYPTED_DATA));
        } catch (NoSuchAlgorithmException e13) {
            e = e13;
            com.digitalturbine.ignite.authenticator.events.b.a(d.ENCRYPTION_EXCEPTION, com.digitalturbine.ignite.authenticator.utils.events.a.a(e, c.FAILED_STORE_ENCRYPTED_DATA));
        } catch (NoSuchPaddingException e14) {
            e = e14;
            com.digitalturbine.ignite.authenticator.events.b.a(d.ENCRYPTION_EXCEPTION, com.digitalturbine.ignite.authenticator.utils.events.a.a(e, c.FAILED_STORE_ENCRYPTED_DATA));
        } catch (Exception e15) {
            com.digitalturbine.ignite.authenticator.events.b.a(d.ENCRYPTION_EXCEPTION, com.digitalturbine.ignite.authenticator.utils.events.a.a(e15, c.FAILED_STORE_ENCRYPTED_DATA));
        }
    }

    public final String a() {
        String string = this.f54678a.getString("odt", null);
        if (!TextUtils.isEmpty(string)) {
            try {
                JSONArray jSONArray = new JSONArray(string);
                String string2 = jSONArray.getString(0);
                return this.f54679b.a(jSONArray.getString(1), Base64.decode(string2, 0));
            } catch (IOException e10) {
                e = e10;
                com.digitalturbine.ignite.authenticator.events.b.a(d.ENCRYPTION_EXCEPTION, com.digitalturbine.ignite.authenticator.utils.events.a.a(e, c.FAILED_EXTRACT_ENCRYPTED_DATA));
                return "";
            } catch (InvalidAlgorithmParameterException e11) {
                e = e11;
                com.digitalturbine.ignite.authenticator.events.b.a(d.ENCRYPTION_EXCEPTION, com.digitalturbine.ignite.authenticator.utils.events.a.a(e, c.FAILED_EXTRACT_ENCRYPTED_DATA));
                return "";
            } catch (InvalidKeyException e12) {
                e = e12;
                com.digitalturbine.ignite.authenticator.events.b.a(d.ENCRYPTION_EXCEPTION, com.digitalturbine.ignite.authenticator.utils.events.a.a(e, c.FAILED_EXTRACT_ENCRYPTED_DATA));
                return "";
            } catch (NoSuchAlgorithmException e13) {
                e = e13;
                com.digitalturbine.ignite.authenticator.events.b.a(d.ENCRYPTION_EXCEPTION, com.digitalturbine.ignite.authenticator.utils.events.a.a(e, c.FAILED_EXTRACT_ENCRYPTED_DATA));
                return "";
            } catch (NoSuchPaddingException e14) {
                e = e14;
                com.digitalturbine.ignite.authenticator.events.b.a(d.ENCRYPTION_EXCEPTION, com.digitalturbine.ignite.authenticator.utils.events.a.a(e, c.FAILED_EXTRACT_ENCRYPTED_DATA));
                return "";
            } catch (JSONException e15) {
                e = e15;
                com.digitalturbine.ignite.authenticator.events.b.a(d.ENCRYPTION_EXCEPTION, com.digitalturbine.ignite.authenticator.utils.events.a.a(e, c.FAILED_EXTRACT_ENCRYPTED_DATA));
                return "";
            } catch (Exception e16) {
                com.digitalturbine.ignite.authenticator.events.b.a(d.ENCRYPTION_EXCEPTION, com.digitalturbine.ignite.authenticator.utils.events.a.a(e16, c.FAILED_EXTRACT_ENCRYPTED_DATA));
                return "";
            }
        }
        return "";
    }
}
