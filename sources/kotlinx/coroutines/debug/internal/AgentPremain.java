package kotlinx.coroutines.debug.internal;

import android.annotation.SuppressLint;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.lang.instrument.ClassFileTransformer;
import java.lang.instrument.Instrumentation;
import java.security.ProtectionDomain;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sun.misc.Signal;
import sun.misc.SignalHandler;

/* JADX INFO: loaded from: classes10.dex */
@SuppressLint({TtmlNode.COMBINE_ALL})
@IgnoreJRERequirement
public final class AgentPremain {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AgentPremain f78557a = new AgentPremain();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final boolean f78558b;

    public static final class a implements ClassFileTransformer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f78559a = new a();

        private a() {
        }

        @Nullable
        public byte[] transform(@Nullable ClassLoader classLoader, @NotNull String str, @Nullable Class<?> cls, @NotNull ProtectionDomain protectionDomain, @Nullable byte[] bArr) {
            if (classLoader == null || !Intrinsics.areEqual(str, "kotlin/coroutines/jvm/internal/DebugProbesKt")) {
                return null;
            }
            kotlinx.coroutines.debug.internal.a.f78600a.setInstalledStatically$kotlinx_coroutines_core(true);
            return ByteStreamsKt.readBytes(classLoader.getResourceAsStream("DebugProbesKt.bin"));
        }
    }

    static {
        Object objM8231constructorimpl;
        try {
            Result.a aVar = Result.f77513a;
            String property = System.getProperty("kotlinx.coroutines.debug.enable.creation.stack.trace");
            objM8231constructorimpl = Result.m8231constructorimpl(property != null ? Boolean.valueOf(Boolean.parseBoolean(property)) : null);
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
        Boolean bool = (Boolean) (Result.m8236isFailureimpl(objM8231constructorimpl) ? null : objM8231constructorimpl);
        f78558b = bool != null ? bool.booleanValue() : DebugProbesImpl.f78586a.getEnableCreationStackTraces$kotlinx_coroutines_core();
    }

    private AgentPremain() {
    }

    private final void a() {
        try {
            Signal.handle(new Signal("TRAP"), new SignalHandler() { // from class: kotlinx.coroutines.debug.internal.b
            });
        } catch (Throwable unused) {
        }
    }

    public static final void premain(@Nullable String str, @NotNull Instrumentation instrumentation) {
        kotlinx.coroutines.debug.internal.a.f78600a.setInstalledStatically$kotlinx_coroutines_core(true);
        instrumentation.addTransformer(a.f78559a);
        DebugProbesImpl debugProbesImpl = DebugProbesImpl.f78586a;
        debugProbesImpl.setEnableCreationStackTraces$kotlinx_coroutines_core(f78558b);
        debugProbesImpl.install$kotlinx_coroutines_core();
        f78557a.a();
    }
}
