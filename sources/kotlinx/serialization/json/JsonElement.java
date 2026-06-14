package kotlinx.serialization.json;

import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@kotlinx.serialization.n(with = k.class)
public abstract class JsonElement {

    @NotNull
    public static final Companion Companion = new Companion(null);

    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final KSerializer serializer() {
            return k.f79644a;
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.l lVar) {
            this();
        }
    }

    public /* synthetic */ JsonElement(kotlin.jvm.internal.l lVar) {
        this();
    }

    private JsonElement() {
    }
}
