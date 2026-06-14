package io.ktor.util.debug;

import java.lang.management.ManagementFactory;
import kotlin.f;
import kotlin.g;
import kotlin.text.j;

/* JADX INFO: loaded from: classes10.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f69896a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final f f69897b = g.lazy(new oc.a() { // from class: io.ktor.util.debug.a
        @Override // oc.a
        public final Object invoke() {
            return Boolean.valueOf(b.b());
        }
    });

    private b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b() {
        try {
            return j.contains$default((CharSequence) ManagementFactory.getRuntimeMXBean().getInputArguments().toString(), (CharSequence) "jdwp", false, 2, (Object) null);
        } catch (Throwable unused) {
            return false;
        }
    }

    public final boolean isDebuggerConnected() {
        return ((Boolean) f69897b.getValue()).booleanValue();
    }
}
