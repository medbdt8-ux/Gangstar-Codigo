package s2;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.icy.IcyInfo;
import com.google.common.base.Ascii;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p2.c;
import p2.e;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f82392c = Pattern.compile("(.+?)='(.*?)';", 32);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharsetDecoder f82393a = com.google.common.base.a.f26137c.newDecoder();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharsetDecoder f82394b = com.google.common.base.a.f26136b.newDecoder();

    private String b(ByteBuffer byteBuffer) {
        try {
            return this.f82393a.decode(byteBuffer).toString();
        } catch (CharacterCodingException unused) {
            try {
                String string = this.f82394b.decode(byteBuffer).toString();
                this.f82394b.reset();
                byteBuffer.rewind();
                return string;
            } catch (CharacterCodingException unused2) {
                this.f82394b.reset();
                byteBuffer.rewind();
                return null;
            } catch (Throwable th) {
                this.f82394b.reset();
                byteBuffer.rewind();
                throw th;
            }
        } finally {
            this.f82393a.reset();
            byteBuffer.rewind();
        }
    }

    @Override // p2.e
    protected Metadata a(c cVar, ByteBuffer byteBuffer) {
        String strB = b(byteBuffer);
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        String str = null;
        if (strB == null) {
            return new Metadata(new IcyInfo(bArr, null, null));
        }
        Matcher matcher = f82392c.matcher(strB);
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
        return new Metadata(new IcyInfo(bArr, str, str2));
    }
}
