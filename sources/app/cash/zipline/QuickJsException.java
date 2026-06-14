package app.cash.zipline;

import androidx.annotation.Keep;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.collections.b0;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public final class QuickJsException extends RuntimeException {

    @NotNull
    private static final String STACK_TRACE_CLASS_NAME = "JavaScript";

    @NotNull
    private static final a Companion = new a(null);
    private static final Pattern STACK_TRACE_PATTERN = Pattern.compile("\\s*at ([^\\s]+) \\(([^\\s]+(?<!cpp))[:(\\d+)]?\\).*$");

    private static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private final boolean a(StackTraceElement stackTraceElement) {
            return Intrinsics.areEqual(stackTraceElement.getClassName(), QuickJs.class.getName()) || Intrinsics.areEqual(stackTraceElement.getClassName(), JniCallChannel.class.getName());
        }

        private final StackTraceElement b(String str) {
            int i10;
            Matcher matcher = QuickJsException.STACK_TRACE_PATTERN.matcher(str);
            if (!matcher.matches()) {
                return null;
            }
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            if (matcher.groupCount() > 3) {
                String strGroup3 = matcher.group(3);
                Intrinsics.checkNotNull(strGroup3);
                i10 = Integer.parseInt(strGroup3);
            } else {
                i10 = -1;
            }
            return new StackTraceElement(QuickJsException.STACK_TRACE_CLASS_NAME, strGroup, strGroup2, i10);
        }

        public final /* synthetic */ void addJavaScriptStack(Throwable th, String detailMessage) {
            List listEmptyList;
            Intrinsics.checkNotNullParameter(th, "<this>");
            Intrinsics.checkNotNullParameter(detailMessage, "detailMessage");
            List listSplit$default = j.split$default((CharSequence) detailMessage, new char[]{'\n'}, false, 0, 6, (Object) null);
            if (listSplit$default.isEmpty()) {
                listEmptyList = b0.emptyList();
            } else {
                ListIterator listIterator = listSplit$default.listIterator(listSplit$default.size());
                while (listIterator.hasPrevious()) {
                    if (((String) listIterator.previous()).length() != 0) {
                        listEmptyList = b0.take(listSplit$default, listIterator.nextIndex() + 1);
                        break;
                    }
                }
                listEmptyList = b0.emptyList();
            }
            if (listEmptyList.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = ArrayIteratorKt.iterator(th.getStackTrace());
            boolean z10 = false;
            while (it.hasNext()) {
                StackTraceElement stackTraceElement = (StackTraceElement) it.next();
                if (!z10 && stackTraceElement.isNativeMethod()) {
                    Intrinsics.checkNotNull(stackTraceElement);
                    if (a(stackTraceElement)) {
                        Iterator it2 = listEmptyList.iterator();
                        while (it2.hasNext()) {
                            StackTraceElement stackTraceElementB = b((String) it2.next());
                            if (stackTraceElementB != null) {
                                arrayList.add(stackTraceElementB);
                            }
                        }
                        z10 = true;
                    }
                }
                arrayList.add(stackTraceElement);
            }
            th.setStackTrace((StackTraceElement[]) arrayList.toArray(new StackTraceElement[0]));
        }

        private a() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public QuickJsException(@NotNull String detailMessage) {
        this(detailMessage, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(detailMessage, "detailMessage");
    }

    public /* synthetic */ QuickJsException(String str, String str2, int i10, l lVar) {
        this(str, (i10 & 2) != 0 ? null : str2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickJsException(@NotNull String detailMessage, @Nullable String str) {
        super(detailMessage);
        Intrinsics.checkNotNullParameter(detailMessage, "detailMessage");
        if (str != null) {
            Companion.addJavaScriptStack(this, str);
        }
    }
}
