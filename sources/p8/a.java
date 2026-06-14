package p8;

import com.google.common.base.Ascii;
import io.bidmachine.media3.common.r;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import l8.c;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f81595c = Pattern.compile("(.+?)='(.*?)';", 32);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharsetDecoder f81596a = StandardCharsets.UTF_8.newDecoder();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharsetDecoder f81597b = StandardCharsets.ISO_8859_1.newDecoder();

    private String b(ByteBuffer byteBuffer) {
        try {
            return this.f81596a.decode(byteBuffer).toString();
        } catch (CharacterCodingException unused) {
            try {
                String string = this.f81597b.decode(byteBuffer).toString();
                this.f81597b.reset();
                byteBuffer.rewind();
                return string;
            } catch (CharacterCodingException unused2) {
                this.f81597b.reset();
                byteBuffer.rewind();
                return null;
            } catch (Throwable th) {
                this.f81597b.reset();
                byteBuffer.rewind();
                throw th;
            }
        } finally {
            this.f81596a.reset();
            byteBuffer.rewind();
        }
    }

    @Override // l8.c
    protected r a(l8.b bVar, ByteBuffer byteBuffer) {
        String strB = b(byteBuffer);
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        String str = null;
        if (strB == null) {
            return new r(new b(bArr, null, null));
        }
        Matcher matcher = f81595c.matcher(strB);
        String str2 = null;
        for (int iEnd = 0; matcher.find(iEnd); iEnd = matcher.end()) {
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            if (strGroup != null) {
                String lowerCase = Ascii.toLowerCase(strGroup);
                lowerCase.hashCode();
                if (lowerCase.equals("streamurl")) {
                    str2 = strGroup2;
                } else if (lowerCase.equals("streamtitle")) {
                    str = strGroup2;
                }
            }
        }
        return new r(new b(bArr, str, str2));
    }
}
