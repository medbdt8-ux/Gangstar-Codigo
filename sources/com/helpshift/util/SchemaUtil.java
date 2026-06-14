package com.helpshift.util;

import com.helpshift.HelpshiftInstallException;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public class SchemaUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f31278a = Pattern.compile("^[\\p{L}\\p{N}-]+_platform_\\d{17}-[0-9a-z]{15}$");

    private static boolean a(String str) {
        if (Utils.isEmpty(str)) {
            return false;
        }
        List listAsList = Arrays.asList(str.trim().split("\\."));
        return listAsList.size() >= 3 && !listAsList.contains("");
    }

    private static boolean b(String str) {
        return Utils.isNotEmpty(str) && f31278a.matcher(str.trim()).matches();
    }

    public static boolean validateInstallCredentials(String str, String str2) throws HelpshiftInstallException {
        if (!a(str)) {
            throw new HelpshiftInstallException("The domain name used in the Helpshift.install() is not valid!");
        }
        if (b(str2)) {
            return true;
        }
        throw new HelpshiftInstallException("The platform id used in the Helpshift.install() is not valid!");
    }
}
