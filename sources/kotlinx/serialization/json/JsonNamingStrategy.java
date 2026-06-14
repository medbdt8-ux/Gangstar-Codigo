package kotlinx.serialization.json;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface JsonNamingStrategy {

    public static final class Builtins {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Builtins f79496a = new Builtins();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final JsonNamingStrategy f79497b = new b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final JsonNamingStrategy f79498c = new a();

        public static final class a implements JsonNamingStrategy {
            a() {
            }

            @Override // kotlinx.serialization.json.JsonNamingStrategy
            public String serialNameForJson(SerialDescriptor descriptor, int i10, String serialName) {
                Intrinsics.checkNotNullParameter(descriptor, "descriptor");
                Intrinsics.checkNotNullParameter(serialName, "serialName");
                return Builtins.f79496a.a(serialName, '-');
            }

            public String toString() {
                return "kotlinx.serialization.json.JsonNamingStrategy.KebabCase";
            }
        }

        public static final class b implements JsonNamingStrategy {
            b() {
            }

            @Override // kotlinx.serialization.json.JsonNamingStrategy
            public String serialNameForJson(SerialDescriptor descriptor, int i10, String serialName) {
                Intrinsics.checkNotNullParameter(descriptor, "descriptor");
                Intrinsics.checkNotNullParameter(serialName, "serialName");
                return Builtins.f79496a.a(serialName, '_');
            }

            public String toString() {
                return "kotlinx.serialization.json.JsonNamingStrategy.SnakeCase";
            }
        }

        private Builtins() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String a(String str, char c10) {
            StringBuilder sb2 = new StringBuilder(str.length() * 2);
            Character chValueOf = null;
            int i10 = 0;
            for (int i11 = 0; i11 < str.length(); i11++) {
                char cCharAt = str.charAt(i11);
                if (Character.isUpperCase(cCharAt)) {
                    if (i10 == 0 && sb2.length() > 0 && kotlin.text.j.last(sb2) != c10) {
                        sb2.append(c10);
                    }
                    if (chValueOf != null) {
                        sb2.append(chValueOf.charValue());
                    }
                    i10++;
                    chValueOf = Character.valueOf(Character.toLowerCase(cCharAt));
                } else {
                    if (chValueOf != null) {
                        if (i10 > 1 && Character.isLetter(cCharAt)) {
                            sb2.append(c10);
                        }
                        sb2.append(chValueOf.charValue());
                        chValueOf = null;
                        i10 = 0;
                    }
                    sb2.append(cCharAt);
                }
            }
            if (chValueOf != null) {
                sb2.append(chValueOf.charValue());
            }
            return sb2.toString();
        }

        public static /* synthetic */ void getKebabCase$annotations() {
        }

        public static /* synthetic */ void getSnakeCase$annotations() {
        }

        @NotNull
        public final JsonNamingStrategy getKebabCase() {
            return f79498c;
        }

        @NotNull
        public final JsonNamingStrategy getSnakeCase() {
            return f79497b;
        }
    }

    @NotNull
    String serialNameForJson(@NotNull SerialDescriptor serialDescriptor, int i10, @NotNull String str);
}
