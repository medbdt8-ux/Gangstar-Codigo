package org.slf4j.helpers;

import java.io.PrintStream;

/* JADX INFO: loaded from: classes3.dex */
public class Reporter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f81473a = {"System.out", "stdout", "sysout"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final TargetChoice f81474b = b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Level f81475c = c();

    private enum Level {
        DEBUG(0),
        INFO(1),
        WARN(2),
        ERROR(3);

        int levelInt;

        Level(int i10) {
            this.levelInt = i10;
        }
    }

    private enum TargetChoice {
        Stderr,
        Stdout
    }

    private static PrintStream a() {
        return f81474b.ordinal() != 1 ? System.err : System.out;
    }

    private static TargetChoice b() {
        String property = System.getProperty("slf4j.internal.report.stream");
        if (property == null || property.isEmpty()) {
            return TargetChoice.Stderr;
        }
        for (String str : f81473a) {
            if (str.equalsIgnoreCase(property)) {
                return TargetChoice.Stdout;
            }
        }
        return TargetChoice.Stderr;
    }

    private static Level c() {
        String property = System.getProperty("slf4j.internal.verbosity");
        return (property == null || property.isEmpty()) ? Level.INFO : property.equalsIgnoreCase("DEBUG") ? Level.DEBUG : property.equalsIgnoreCase("ERROR") ? Level.ERROR : property.equalsIgnoreCase("WARN") ? Level.WARN : Level.INFO;
    }

    static boolean d(Level level) {
        return level.levelInt >= f81475c.levelInt;
    }

    public static void debug(String str) {
        if (d(Level.DEBUG)) {
            a().println("SLF4J(D): " + str);
        }
    }

    public static final void error(String str, Throwable th) {
        a().println("SLF4J(E): " + str);
        a().println("SLF4J(E): Reported exception:");
        th.printStackTrace(a());
    }

    public static void info(String str) {
        if (d(Level.INFO)) {
            a().println("SLF4J(I): " + str);
        }
    }

    public static final void warn(String str) {
        if (d(Level.WARN)) {
            a().println("SLF4J(W): " + str);
        }
    }

    public static final void error(String str) {
        a().println("SLF4J(E): " + str);
    }
}
