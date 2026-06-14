package b9;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public interface m {
    @NonNull
    Object setConsentConfig(boolean z10, @Nullable String str);

    @NonNull
    Object setCoppa(@Nullable Boolean bool);

    @NonNull
    Object setGPP(@Nullable String str, @Nullable List<Integer> list);

    @NonNull
    Object setSubjectToGDPR(@Nullable Boolean bool);

    @NonNull
    Object setUSPrivacyString(@Nullable String str);
}
