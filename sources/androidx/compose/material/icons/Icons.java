package androidx.compose.material.icons;

import androidx.compose.runtime.internal.StabilityInferred;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class Icons {
    public static final int $stable = 0;

    @NotNull
    public static final Icons INSTANCE = new Icons();

    @NotNull
    private static final Filled Default = Filled.INSTANCE;

    @StabilityInferred(parameters = 0)
    public static final class Filled {
        public static final int $stable = 0;

        @NotNull
        public static final Filled INSTANCE = new Filled();

        private Filled() {
        }
    }

    @StabilityInferred(parameters = 0)
    public static final class Outlined {
        public static final int $stable = 0;

        @NotNull
        public static final Outlined INSTANCE = new Outlined();

        private Outlined() {
        }
    }

    @StabilityInferred(parameters = 0)
    public static final class Rounded {
        public static final int $stable = 0;

        @NotNull
        public static final Rounded INSTANCE = new Rounded();

        private Rounded() {
        }
    }

    @StabilityInferred(parameters = 0)
    public static final class Sharp {
        public static final int $stable = 0;

        @NotNull
        public static final Sharp INSTANCE = new Sharp();

        private Sharp() {
        }
    }

    @StabilityInferred(parameters = 0)
    public static final class TwoTone {
        public static final int $stable = 0;

        @NotNull
        public static final TwoTone INSTANCE = new TwoTone();

        private TwoTone() {
        }
    }

    private Icons() {
    }

    @NotNull
    public final Filled getDefault() {
        return Default;
    }
}
