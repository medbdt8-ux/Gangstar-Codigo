package io.ktor.http;

import kotlin.text.j;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpHeadersKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean a(char c10) {
        return j.contains$default((CharSequence) "\"(),/:;<=>?@[\\]{}", c10, false, 2, (Object) null);
    }
}
