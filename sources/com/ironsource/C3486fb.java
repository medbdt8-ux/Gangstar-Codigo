package com.ironsource;

import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.fb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3486fb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final String f37142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f37143b;

    public C3486fb(@Nullable String str, int i10) {
        this.f37142a = str;
        this.f37143b = i10;
    }

    private final String b() {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "stackTrace");
        String strA = a(stackTrace, 4);
        String strB = b(stackTrace, 4);
        kotlin.jvm.internal.r rVar = kotlin.jvm.internal.r.f77944a;
        String str = String.format("%s %s", Arrays.copyOf(new Object[]{strA, strB}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        return str;
    }

    public final int a() {
        return this.f37143b;
    }

    @NotNull
    public final String c() {
        String str = this.f37142a;
        if (str == null || str.length() == 0) {
            return b();
        }
        return b() + " - " + this.f37142a;
    }

    private final String a(StackTraceElement[] stackTraceElementArr, int i10) {
        List listEmptyList;
        List listEmptyList2;
        if (stackTraceElementArr.length <= i10) {
            return "";
        }
        String className = stackTraceElementArr[i10].getClassName();
        Intrinsics.checkNotNullExpressionValue(className, "stackTrace[depth]\n              .className");
        List<String> listSplit = new Regex("\\.").split(className, 0);
        if (listSplit.isEmpty()) {
            listEmptyList = kotlin.collections.b0.emptyList();
        } else {
            ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
            while (listIterator.hasPrevious()) {
                if (listIterator.previous().length() != 0) {
                    listEmptyList = kotlin.collections.b0.take(listSplit, listIterator.nextIndex() + 1);
                    break;
                }
            }
            listEmptyList = kotlin.collections.b0.emptyList();
        }
        String str = ((String[]) listEmptyList.toArray(new String[0]))[r4.length - 1];
        if (!kotlin.text.j.contains$default((CharSequence) str, (CharSequence) "$", false, 2, (Object) null)) {
            return str;
        }
        List<String> listSplit2 = new Regex("\\$").split(str, 0);
        if (listSplit2.isEmpty()) {
            listEmptyList2 = kotlin.collections.b0.emptyList();
        } else {
            ListIterator<String> listIterator2 = listSplit2.listIterator(listSplit2.size());
            while (listIterator2.hasPrevious()) {
                if (listIterator2.previous().length() != 0) {
                    listEmptyList2 = kotlin.collections.b0.take(listSplit2, listIterator2.nextIndex() + 1);
                    break;
                }
            }
            listEmptyList2 = kotlin.collections.b0.emptyList();
        }
        return ((String[]) listEmptyList2.toArray(new String[0]))[0];
    }

    private final String b(StackTraceElement[] stackTraceElementArr, int i10) {
        List listEmptyList;
        int i11;
        List listEmptyList2;
        List listEmptyList3;
        if (stackTraceElementArr.length > i10) {
            String className = stackTraceElementArr[i10].getClassName();
            Intrinsics.checkNotNullExpressionValue(className, "stackTrace[depth]\n              .className");
            List<String> listSplit = new Regex("\\.").split(className, 0);
            if (!listSplit.isEmpty()) {
                ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                while (listIterator.hasPrevious()) {
                    if (listIterator.previous().length() != 0) {
                        listEmptyList = kotlin.collections.b0.take(listSplit, listIterator.nextIndex() + 1);
                        break;
                    }
                }
                listEmptyList = kotlin.collections.b0.emptyList();
            } else {
                listEmptyList = kotlin.collections.b0.emptyList();
            }
            String[] strArr = (String[]) listEmptyList.toArray(new String[0]);
            String str = strArr[strArr.length - 1];
            if (kotlin.text.j.contains$default((CharSequence) str, (CharSequence) "$", false, 2, (Object) null)) {
                List<String> listSplit2 = new Regex("\\$").split(str, 0);
                if (!listSplit2.isEmpty()) {
                    ListIterator<String> listIterator2 = listSplit2.listIterator(listSplit2.size());
                    while (listIterator2.hasPrevious()) {
                        if (listIterator2.previous().length() != 0) {
                            listEmptyList3 = kotlin.collections.b0.take(listSplit2, listIterator2.nextIndex() + 1);
                            break;
                        }
                    }
                    listEmptyList3 = kotlin.collections.b0.emptyList();
                } else {
                    listEmptyList3 = kotlin.collections.b0.emptyList();
                }
                return ((String[]) listEmptyList3.toArray(new String[0]))[1] + "." + stackTraceElementArr[i10].getMethodName();
            }
            String methodName = stackTraceElementArr[i10].getMethodName();
            Intrinsics.checkNotNullExpressionValue(methodName, "stackTrace[depth].methodName");
            if (kotlin.text.j.contains$default((CharSequence) methodName, (CharSequence) "$", false, 2, (Object) null) && stackTraceElementArr.length > (i11 = i10 + 1)) {
                String className2 = stackTraceElementArr[i11].getClassName();
                Intrinsics.checkNotNullExpressionValue(className2, "stackTrace[depth + 1]\n                .className");
                List<String> listSplit3 = new Regex("\\$").split(className2, 0);
                if (!listSplit3.isEmpty()) {
                    ListIterator<String> listIterator3 = listSplit3.listIterator(listSplit3.size());
                    while (listIterator3.hasPrevious()) {
                        if (listIterator3.previous().length() != 0) {
                            listEmptyList2 = kotlin.collections.b0.take(listSplit3, listIterator3.nextIndex() + 1);
                            break;
                        }
                    }
                    listEmptyList2 = kotlin.collections.b0.emptyList();
                } else {
                    listEmptyList2 = kotlin.collections.b0.emptyList();
                }
                String[] strArr2 = (String[]) listEmptyList2.toArray(new String[0]);
                if (strArr2.length > 1) {
                    return strArr2[1] + "." + stackTraceElementArr[i11].getMethodName();
                }
                String methodName2 = stackTraceElementArr[i11].getMethodName();
                Intrinsics.checkNotNullExpressionValue(methodName2, "{\n              stackTra….methodName\n            }");
                return methodName2;
            }
            String methodName3 = stackTraceElementArr[i10].getMethodName();
            Intrinsics.checkNotNullExpressionValue(methodName3, "stackTrace[depth].methodName");
            return methodName3;
        }
        return "";
    }
}
