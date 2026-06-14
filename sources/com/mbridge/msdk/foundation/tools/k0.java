package com.mbridge.msdk.foundation.tools;

import android.text.TextUtils;
import com.applovin.shadow.okio.Utf8;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map<Character, Character> f42878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Map<Character, Character> f42879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static byte[] f42880c = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, Utf8.REPLACEMENT_BYTE, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static char[] f42881d = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};

    static {
        HashMap map = new HashMap();
        f42878a = map;
        map.put('v', 'A');
        f42878a.put('S', 'B');
        f42878a.put('o', 'C');
        f42878a.put('a', 'D');
        f42878a.put('j', 'E');
        f42878a.put('c', 'F');
        f42878a.put('7', 'G');
        f42878a.put('d', 'H');
        f42878a.put('R', 'I');
        f42878a.put('z', 'J');
        f42878a.put('p', 'K');
        f42878a.put('W', 'L');
        f42878a.put('i', 'M');
        f42878a.put('f', 'N');
        f42878a.put('G', 'O');
        f42878a.put('y', 'P');
        f42878a.put('N', 'Q');
        f42878a.put('x', 'R');
        f42878a.put('Z', 'S');
        f42878a.put('n', 'T');
        f42878a.put('V', 'U');
        f42878a.put('5', 'V');
        f42878a.put('k', 'W');
        f42878a.put('+', 'X');
        f42878a.put('D', 'Y');
        f42878a.put('H', 'Z');
        f42878a.put('L', 'a');
        f42878a.put('Y', 'b');
        f42878a.put('h', 'c');
        f42878a.put('J', 'd');
        f42878a.put('4', 'e');
        f42878a.put('6', 'f');
        f42878a.put('l', 'g');
        f42878a.put('t', 'h');
        f42878a.put('0', 'i');
        f42878a.put('U', 'j');
        f42878a.put('3', 'k');
        f42878a.put('Q', 'l');
        f42878a.put('r', 'm');
        f42878a.put('g', 'n');
        f42878a.put('E', 'o');
        f42878a.put('u', 'p');
        f42878a.put('q', 'q');
        f42878a.put('8', 'r');
        f42878a.put('s', 's');
        f42878a.put('w', 't');
        f42878a.put('/', 'u');
        f42878a.put('X', 'v');
        f42878a.put('M', 'w');
        f42878a.put('e', 'x');
        f42878a.put('B', 'y');
        f42878a.put('A', 'z');
        f42878a.put('T', '0');
        f42878a.put('2', '1');
        f42878a.put('F', '2');
        f42878a.put('b', '3');
        f42878a.put('9', '4');
        f42878a.put('P', '5');
        f42878a.put('1', '6');
        f42878a.put('O', '7');
        f42878a.put('I', '8');
        f42878a.put('K', '9');
        f42878a.put('m', '+');
        f42878a.put('C', '/');
        HashMap map2 = new HashMap();
        f42879b = map2;
        map2.put('A', 'v');
        f42879b.put('B', 'S');
        f42879b.put('C', 'o');
        f42879b.put('D', 'a');
        f42879b.put('E', 'j');
        f42879b.put('F', 'c');
        f42879b.put('G', '7');
        f42879b.put('H', 'd');
        f42879b.put('I', 'R');
        f42879b.put('J', 'z');
        f42879b.put('K', 'p');
        f42879b.put('L', 'W');
        f42879b.put('M', 'i');
        f42879b.put('N', 'f');
        f42879b.put('O', 'G');
        f42879b.put('P', 'y');
        f42879b.put('Q', 'N');
        f42879b.put('R', 'x');
        f42879b.put('S', 'Z');
        f42879b.put('T', 'n');
        f42879b.put('U', 'V');
        f42879b.put('V', '5');
        f42879b.put('W', 'k');
        f42879b.put('X', '+');
        f42879b.put('Y', 'D');
        f42879b.put('Z', 'H');
        f42879b.put('a', 'L');
        f42879b.put('b', 'Y');
        f42879b.put('c', 'h');
        f42879b.put('d', 'J');
        f42879b.put('e', '4');
        f42879b.put('f', '6');
        f42879b.put('g', 'l');
        f42879b.put('h', 't');
        f42879b.put('i', '0');
        f42879b.put('j', 'U');
        f42879b.put('k', '3');
        f42879b.put('l', 'Q');
        f42879b.put('m', 'r');
        f42879b.put('n', 'g');
        f42879b.put('o', 'E');
        f42879b.put('p', 'u');
        f42879b.put('q', 'q');
        f42879b.put('r', '8');
        f42879b.put('s', 's');
        f42879b.put('t', 'w');
        f42879b.put('u', '/');
        f42879b.put('v', 'X');
        f42879b.put('w', 'M');
        f42879b.put('x', 'e');
        f42879b.put('y', 'B');
        f42879b.put('z', 'A');
        f42879b.put('0', 'T');
        f42879b.put('1', '2');
        f42879b.put('2', 'F');
        f42879b.put('3', 'b');
        f42879b.put('4', '9');
        f42879b.put('5', 'P');
        f42879b.put('6', '1');
        f42879b.put('7', 'O');
        f42879b.put('8', 'I');
        f42879b.put('9', 'K');
        f42879b.put('+', 'm');
        f42879b.put('/', 'C');
    }

    public static String a(String str) {
        return r0.b(str);
    }

    public static String b(String str) {
        return TextUtils.isEmpty(str) ? "" : r0.c(str);
    }
}
