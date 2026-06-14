package b9;

import android.location.Location;
import androidx.annotation.NonNull;
import io.bidmachine.ExternalUserId;
import io.bidmachine.utils.Gender;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public interface l extends g {
    @Override // b9.g
    /* synthetic */ Object addBlockedAdvertiserDomain(@NonNull String str);

    @Override // b9.g
    /* synthetic */ Object addBlockedAdvertiserIABCategory(@NonNull String str);

    @Override // b9.g
    /* synthetic */ Object addBlockedApplication(@NonNull String str);

    Object setBirthdayYear(Integer num);

    Object setCity(String str);

    Object setCountry(String str);

    Object setDeviceLocation(Location location);

    Object setExternalUserIds(List<ExternalUserId> list);

    Object setFramework(String str);

    Object setGender(Gender gender);

    Object setKeywords(String... strArr);

    Object setPaid(Boolean bool);

    Object setStoreCategory(String str);

    Object setStoreSubCategories(String... strArr);

    Object setStoreUrl(String str);

    Object setUserId(String str);

    Object setZip(String str);
}
