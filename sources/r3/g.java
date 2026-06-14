package r3;

import com.google.zxing.FormatException;
import com.google.zxing.common.CharacterSetECI;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes7.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private StringBuilder f82125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private StringBuilder f82126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Charset f82127c;

    public g() {
        this.f82127c = StandardCharsets.ISO_8859_1;
        this.f82125a = new StringBuilder();
    }

    private void a() {
        Charset charset = this.f82127c;
        Charset charset2 = StandardCharsets.ISO_8859_1;
        if (charset.equals(charset2)) {
            if (this.f82125a.length() > 0) {
                StringBuilder sb2 = this.f82126b;
                if (sb2 == null) {
                    this.f82126b = this.f82125a;
                    this.f82125a = new StringBuilder();
                    return;
                } else {
                    sb2.append((CharSequence) this.f82125a);
                    this.f82125a = new StringBuilder();
                    return;
                }
            }
            return;
        }
        if (this.f82125a.length() > 0) {
            byte[] bytes = this.f82125a.toString().getBytes(charset2);
            this.f82125a = new StringBuilder();
            StringBuilder sb3 = this.f82126b;
            if (sb3 == null) {
                this.f82126b = new StringBuilder(new String(bytes, this.f82127c));
            } else {
                sb3.append(new String(bytes, this.f82127c));
            }
        }
    }

    public void append(char c10) {
        this.f82125a.append((char) (c10 & 255));
    }

    public void appendCharacters(StringBuilder sb2) {
        a();
        this.f82126b.append((CharSequence) sb2);
    }

    public void appendECI(int i10) throws FormatException {
        a();
        CharacterSetECI characterSetECIByValue = CharacterSetECI.getCharacterSetECIByValue(i10);
        if (characterSetECIByValue == null) {
            throw FormatException.getFormatInstance();
        }
        this.f82127c = characterSetECIByValue.getCharset();
    }

    public boolean isEmpty() {
        StringBuilder sb2;
        return this.f82125a.length() == 0 && ((sb2 = this.f82126b) == null || sb2.length() == 0);
    }

    public int length() {
        return toString().length();
    }

    public String toString() {
        a();
        StringBuilder sb2 = this.f82126b;
        return sb2 == null ? "" : sb2.toString();
    }

    public void append(byte b10) {
        this.f82125a.append((char) (b10 & 255));
    }

    public void append(String str) {
        this.f82125a.append(str);
    }

    public g(int i10) {
        this.f82127c = StandardCharsets.ISO_8859_1;
        this.f82125a = new StringBuilder(i10);
    }

    public void append(int i10) {
        append(String.valueOf(i10));
    }
}
