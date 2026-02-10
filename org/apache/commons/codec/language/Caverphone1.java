package org.apache.commons.codec.language;

import com.meizu.cloud.pushsdk.notification.model.NotifyType;
import com.xckj.base.Constant.ISMsgConstant;
import java.util.Locale;

public class Caverphone1 extends AbstractCaverphone {
    private static final String SIX_1 = "111111";

    @Override // org.apache.commons.codec.StringEncoder
    public String encode(String str) {
        if (str == null || str.length() == 0) {
            return SIX_1;
        }
        String replaceAll = str.toLowerCase(Locale.ENGLISH).replaceAll("[^a-z]", "").replaceAll("^cough", "cou2f").replaceAll("^rough", "rou2f").replaceAll("^tough", "tou2f").replaceAll("^enough", "enou2f").replaceAll("^gn", "2n").replaceAll("mb$", "m2").replaceAll("cq", "2q").replaceAll("ci", "si").replaceAll("ce", "se").replaceAll("cy", "sy").replaceAll("tch", "2ch").replaceAll("c", "k").replaceAll("q", "k").replaceAll("x", "k").replaceAll(NotifyType.VIBRATE, "f").replaceAll("dg", "2g").replaceAll("tio", "sio").replaceAll("tia", "sia").replaceAll("d", "t").replaceAll("ph", "fh").replaceAll("b", "p").replaceAll("sh", "s2").replaceAll("z", NotifyType.SOUND).replaceAll("^[aeiou]", "A").replaceAll("[aeiou]", ISMsgConstant.CHAT_TYPE_CHARGE_YES).replaceAll("3gh3", "3kh3").replaceAll("gh", "22").replaceAll("g", "k").replaceAll("s+", "S").replaceAll("t+", "T").replaceAll("p+", "P").replaceAll("k+", "K").replaceAll("f+", "F").replaceAll("m+", "M").replaceAll("n+", "N").replaceAll("w3", "W3").replaceAll("wy", "Wy").replaceAll("wh3", "Wh3").replaceAll("why", "Why").replaceAll("w", ISMsgConstant.CHAT_TYPE_CHARGE_NO).replaceAll("^h", "A").replaceAll("h", ISMsgConstant.CHAT_TYPE_CHARGE_NO).replaceAll("r3", "R3").replaceAll("ry", "Ry").replaceAll("r", ISMsgConstant.CHAT_TYPE_CHARGE_NO).replaceAll("l3", "L3").replaceAll("ly", "Ly").replaceAll(NotifyType.LIGHTS, ISMsgConstant.CHAT_TYPE_CHARGE_NO).replaceAll("j", "y").replaceAll("y3", "Y3").replaceAll("y", ISMsgConstant.CHAT_TYPE_CHARGE_NO).replaceAll(ISMsgConstant.CHAT_TYPE_CHARGE_NO, "").replaceAll(ISMsgConstant.CHAT_TYPE_CHARGE_YES, "");
        return (replaceAll + SIX_1).substring(0, 6);
    }
}