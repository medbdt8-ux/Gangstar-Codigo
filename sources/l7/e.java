package l7;

import io.bidmachine.internal.version.VersionMilestone;
import io.bidmachine.util.version.Version;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f79738a = new a(null);

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    @NotNull
    public final List<VersionMilestone> deserialize(@NotNull JSONArray jsonArray) {
        VersionMilestone versionMilestoneDeserialize;
        Intrinsics.checkNotNullParameter(jsonArray, "jsonArray");
        ArrayList arrayList = new ArrayList();
        int length = jsonArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObjectOptJSONObject = jsonArray.optJSONObject(i10);
            if (jSONObjectOptJSONObject != null && (versionMilestoneDeserialize = deserialize(jSONObjectOptJSONObject)) != null) {
                arrayList.add(versionMilestoneDeserialize);
            }
        }
        return b0.toList(arrayList);
    }

    @NotNull
    public final JSONArray serialize(@NotNull List<VersionMilestone> versionMilestoneList) {
        Intrinsics.checkNotNullParameter(versionMilestoneList, "versionMilestoneList");
        JSONArray jSONArray = new JSONArray();
        Iterator<T> it = versionMilestoneList.iterator();
        while (it.hasNext()) {
            jSONArray.put(serialize((VersionMilestone) it.next()));
        }
        return jSONArray;
    }

    @NotNull
    public final JSONObject serialize(@NotNull VersionMilestone versionMilestone) throws JSONException {
        Intrinsics.checkNotNullParameter(versionMilestone, "versionMilestone");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("ver", versionMilestone.getVersion().toString());
        jSONObject.put("scn", versionMilestone.getSessionCount());
        jSONObject.put("fst", versionMilestone.getFirstSessionTime());
        jSONObject.put("lst", versionMilestone.getLastSessionTime());
        jSONObject.put("csd", versionMilestone.getCurrentSessionDuration());
        jSONObject.put("lsd", versionMilestone.getLastSessionDuration());
        return jSONObject;
    }

    @Nullable
    public final VersionMilestone deserialize(@NotNull JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        try {
            Version version = Version.f65002e.parseVersion(jsonObject.getString("ver"));
            if (version != null) {
                return new VersionMilestone(version, jsonObject.getInt("scn"), jsonObject.getLong("fst"), jsonObject.getLong("lst"), jsonObject.getLong("csd"), jsonObject.getLong("lsd"));
            }
            throw new IllegalArgumentException("Required value was null.");
        } catch (Throwable unused) {
            return null;
        }
    }
}
