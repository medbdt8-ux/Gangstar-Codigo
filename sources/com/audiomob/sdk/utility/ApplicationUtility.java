package com.audiomob.sdk.utility;

import android.annotation.SuppressLint;
import android.net.Uri;
import com.audiomob.sdk.interfaces.utility.IAMDebug;
import com.facebook.internal.security.CertificateUtil;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.TimeZone;
import kotlin.Pair;
import kotlin.collections.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.text.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class ApplicationUtility {

    @NotNull
    public static final Companion Companion = new Companion(null);

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        @SuppressLint({"SimpleDateFormat"})
        @NotNull
        public final String getCurrentIso8601Timestamp() {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
            simpleDateFormat.setTimeZone(TimeZone.getDefault());
            String str = simpleDateFormat.format(new Date());
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("Z");
            simpleDateFormat2.setTimeZone(TimeZone.getDefault());
            String string = new StringBuilder(simpleDateFormat2.format(new Date())).insert(3, CertificateUtil.DELIMITER).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return str + string;
        }

        @NotNull
        public final String hashString(@NotNull String type, @NotNull String input, @NotNull IAMDebug amDebug) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(amDebug, "amDebug");
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(type);
                byte[] bytes = input.getBytes(c.f78271b);
                Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                byte[] bArrDigest = messageDigest.digest(bytes);
                Intrinsics.checkNotNull(bArrDigest);
                return n.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (oc.l) new oc.l() { // from class: com.audiomob.sdk.utility.ApplicationUtility$Companion$hashString$1
                    @NotNull
                    public final CharSequence invoke(byte b10) {
                        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(this, *args)");
                        return str;
                    }

                    @Override // oc.l
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return invoke(((Number) obj).byteValue());
                    }
                }, 30, (Object) null);
            } catch (Exception e10) {
                amDebug.log("An error occurred while hashing the input: " + e10.getMessage());
                return "";
            }
        }

        @NotNull
        public final Pair<String, String> splitURL(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            Uri uri = Uri.parse(url);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
            String str = uri.getScheme() + "://" + uri.getAuthority();
            String strSubstring = url.substring(str.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
            return new Pair<>(str, strSubstring);
        }

        private Companion() {
        }
    }
}
