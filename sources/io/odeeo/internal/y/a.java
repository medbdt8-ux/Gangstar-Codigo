package io.odeeo.internal.y;

import androidx.annotation.Nullable;
import io.odeeo.internal.u.d;
import io.odeeo.internal.u.g;
import io.odeeo.internal.v0.e;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes10.dex */
public final class a extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f76328c = Pattern.compile("(.+?)='(.*?)';", 32);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharsetDecoder f76329a = e.f75454c.newDecoder();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharsetDecoder f76330b = e.f75453b.newDecoder();

    @Override // io.odeeo.internal.u.g
    public io.odeeo.internal.u.a a(d dVar, ByteBuffer byteBuffer) {
        String strA = a(byteBuffer);
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        String str = null;
        if (strA == null) {
            return new io.odeeo.internal.u.a(new c(bArr, null, null));
        }
        Matcher matcher = f76328c.matcher(strA);
        String str2 = null;
        for (int iEnd = 0; matcher.find(iEnd); iEnd = matcher.end()) {
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            if (strGroup != null) {
                String lowerCase = io.odeeo.internal.v0.c.toLowerCase(strGroup);
                lowerCase.hashCode();
                if (lowerCase.equals("streamurl")) {
                    str2 = strGroup2;
                } else if (lowerCase.equals("streamtitle")) {
                    str = strGroup2;
                }
            }
        }
        return new io.odeeo.internal.u.a(new c(bArr, str, str2));
    }

    @Nullable
    public final String a(ByteBuffer byteBuffer) {
        try {
            return this.f76329a.decode(byteBuffer).toString();
        } catch (CharacterCodingException unused) {
            try {
                String string = this.f76330b.decode(byteBuffer).toString();
                this.f76330b.reset();
                byteBuffer.rewind();
                return string;
            } catch (CharacterCodingException unused2) {
                this.f76330b.reset();
                byteBuffer.rewind();
                return null;
            } catch (Throwable th) {
                this.f76330b.reset();
                byteBuffer.rewind();
                throw th;
            }
        } finally {
            this.f76329a.reset();
            byteBuffer.rewind();
        }
    }
}
