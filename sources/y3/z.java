package y3;

import androidx.annotation.NonNull;
import com.helpshift.HelpshiftAuthenticationFailureReason;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public interface z {
    void onEventOccurred(@NonNull String str, Map<String, Object> map);

    void onUserAuthenticationFailure(HelpshiftAuthenticationFailureReason helpshiftAuthenticationFailureReason);
}
