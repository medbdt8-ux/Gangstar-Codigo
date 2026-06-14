package qa;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pa.j;
import pa.k;

/* JADX INFO: loaded from: classes10.dex */
public final class a implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Regex f82005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f82006b;

    public a(@NotNull Regex expression, @NotNull Map<String, ? extends List<Integer>> indexes) {
        Intrinsics.checkNotNullParameter(expression, "expression");
        Intrinsics.checkNotNullParameter(indexes, "indexes");
        this.f82005a = expression;
        this.f82006b = indexes;
    }

    @Override // pa.k
    public boolean match(@NotNull String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return this.f82005a.matches(input);
    }

    @Override // pa.k
    @Nullable
    public j parse(@NotNull String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        MatchResult matchResultMatchEntire = this.f82005a.matchEntire(input);
        if (matchResultMatchEntire == null || matchResultMatchEntire.getValue().length() != input.length()) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : this.f82006b.entrySet()) {
            String str = (String) entry.getKey();
            Iterator it = ((List) entry.getValue()).iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                ArrayList arrayList = new ArrayList();
                MatchGroup matchGroup = matchResultMatchEntire.getGroups().get(iIntValue);
                if (matchGroup != null) {
                    arrayList.add(matchGroup.getValue());
                }
                if (!arrayList.isEmpty()) {
                    linkedHashMap.put(str, arrayList);
                }
            }
        }
        return new j(linkedHashMap);
    }
}
