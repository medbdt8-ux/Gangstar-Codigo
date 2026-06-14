package coil.decode;

import androidx.media3.common.MimeTypes;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.s0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class ExifUtilsKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set f5465a = s0.setOf((Object[]) new String[]{MimeTypes.IMAGE_JPEG, MimeTypes.IMAGE_WEBP, MimeTypes.IMAGE_HEIC, MimeTypes.IMAGE_HEIF});

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ExifOrientationPolicy.values().length];
            iArr[ExifOrientationPolicy.RESPECT_PERFORMANCE.ordinal()] = 1;
            iArr[ExifOrientationPolicy.IGNORE.ordinal()] = 2;
            iArr[ExifOrientationPolicy.RESPECT_ALL.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final boolean isRotated(@NotNull e eVar) {
        return eVar.getRotationDegrees() > 0;
    }

    public static final boolean isSwapped(@NotNull e eVar) {
        return eVar.getRotationDegrees() == 90 || eVar.getRotationDegrees() == 270;
    }

    public static final boolean supports(@NotNull ExifOrientationPolicy exifOrientationPolicy, @Nullable String str) {
        int i10 = a.$EnumSwitchMapping$0[exifOrientationPolicy.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                return false;
            }
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        } else if (str == null || !f5465a.contains(str)) {
            return false;
        }
        return true;
    }
}
