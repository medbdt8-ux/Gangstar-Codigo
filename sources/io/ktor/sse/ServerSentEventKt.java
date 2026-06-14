package io.ktor.sse;

import androidx.core.app.NotificationCompat;
import java.util.Iterator;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ServerSentEventKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Regex f69799a = new Regex("\r\n|\r|\n");

    private static final void a(StringBuilder sb2, String str, Object obj) {
        if (obj != null) {
            Iterator<T> it = f69799a.split(obj.toString(), 0).iterator();
            while (it.hasNext()) {
                sb2.append(str + ": " + ((String) it.next()) + "\r\n");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String b(String str, String str2, String str3, Long l10, String str4) {
        StringBuilder sb2 = new StringBuilder();
        a(sb2, NotificationCompat.CATEGORY_EVENT, str2);
        a(sb2, "data", str);
        a(sb2, "id", str3);
        a(sb2, "retry", l10);
        a(sb2, "", str4);
        return sb2.toString();
    }

    public static /* synthetic */ void getCOLON$annotations() {
    }

    public static /* synthetic */ void getEND_OF_LINE$annotations() {
    }

    @NotNull
    public static final Regex getEND_OF_LINE_VARIANTS() {
        return f69799a;
    }

    public static /* synthetic */ void getEND_OF_LINE_VARIANTS$annotations() {
    }

    public static /* synthetic */ void getSPACE$annotations() {
    }
}
