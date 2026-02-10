package com.example.is.utils.pinyin;

import net.sourceforge.pinyin4j.PinyinHelper;
import net.sourceforge.pinyin4j.format.HanyuPinyinCaseType;
import net.sourceforge.pinyin4j.format.HanyuPinyinOutputFormat;
import net.sourceforge.pinyin4j.format.HanyuPinyinToneType;
import net.sourceforge.pinyin4j.format.HanyuPinyinVCharType;
import net.sourceforge.pinyin4j.format.exception.BadHanyuPinyinOutputFormatCombination;

public class PinYinKit {
    public static boolean isChinese(char c) {
        return c >= 19968 && c <= 40869;
    }

    public static String getPingYin(String str) throws BadHanyuPinyinOutputFormatCombination {
        String[] hanyuPinyinStringArray;
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        String str2 = "";
        int i = 0;
        char c = 0;
        while (i < length) {
            char c2 = charArray[i];
            if (c != 0 && (isChinese(c) || isChinese(c2))) {
                str2 = str2 + "";
            }
            if (PinyinHelper.toHanyuPinyinStringArray(c2, getDefaultOutputFormat()) != null) {
                str2 = str2 + hanyuPinyinStringArray[0];
            } else {
                str2 = str2 + c2;
            }
            if (c == 0 && !isChinese(c2)) {
                str2 = str2 + "ZZZZZ";
            }
            i++;
            c = c2;
        }
        return str2.replaceAll("\\s+", "");
    }

    public static String getFirstPingYin(String str) throws BadHanyuPinyinOutputFormatCombination {
        char[] charArray;
        StringBuilder sb = new StringBuilder();
        for (char c : str.toCharArray()) {
            String[] hanyuPinyinStringArray = PinyinHelper.toHanyuPinyinStringArray(c, getDefaultOutputFormat());
            if (hanyuPinyinStringArray != null) {
                sb.append(hanyuPinyinStringArray[0].substring(0, 1));
            } else {
                sb.append(c);
            }
        }
        return new StringBuilder(sb.toString().replaceAll("\\s+", "")).toString();
    }

    private static HanyuPinyinOutputFormat getDefaultOutputFormat() {
        HanyuPinyinOutputFormat hanyuPinyinOutputFormat = new HanyuPinyinOutputFormat();
        hanyuPinyinOutputFormat.setCaseType(HanyuPinyinCaseType.UPPERCASE);
        hanyuPinyinOutputFormat.setToneType(HanyuPinyinToneType.WITHOUT_TONE);
        hanyuPinyinOutputFormat.setVCharType(HanyuPinyinVCharType.WITH_U_AND_COLON);
        return hanyuPinyinOutputFormat;
    }
}