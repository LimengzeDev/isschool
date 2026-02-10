package com.example.is.model;

import com.example.is.bean.chat.WatchesChatMessage;
import com.example.is.bean.chat.WatchesChatMessageBodyText;
import com.example.is.bean.chat.WatchesChatMessageBodyVoice;
import com.xckj.base.base.IBaseModel;
import java.util.ArrayList;
import java.util.Map;

public class WatchChatModel implements IWatchesChatModel {
    @Override // com.example.is.model.IWatchesChatModel
    public void getWatchesChatData(String str, Map<String, Object> map, IBaseModel.IBaseCallBackWithListResult<WatchesChatMessage> iBaseCallBackWithListResult) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 20; i++) {
            WatchesChatMessage watchesChatMessage = new WatchesChatMessage();
            if (i % 2 == 0) {
                watchesChatMessage.setId(String.valueOf(i));
                watchesChatMessage.setAuthorId("68_0057");
                watchesChatMessage.setAuthorNick("曹健强教师");
                watchesChatMessage.setAuthorPhoto("http://ceshiyun.ispt.com.cn/isschool/data/isschooldb000002/photo/teacher/1231.jpg?rand=1641898818");
                watchesChatMessage.setReceiverId("1_1118");
                watchesChatMessage.setReceiverNick("张阳教师");
                watchesChatMessage.setReceiverPhoto("http://ceshiyun.ispt.com.cn/isschool/data/isschooldb000002/photo/teacher/6086.jpg?rand=1641898818");
                watchesChatMessage.setDirect(WatchesChatMessage.Direct.RECEIVE);
                watchesChatMessage.setType(WatchesChatMessage.Type.TXT);
                WatchesChatMessageBodyText watchesChatMessageBodyText = new WatchesChatMessageBodyText();
                watchesChatMessageBodyText.setTextContent("啊哈哈哈哈哈" + i);
                watchesChatMessage.setMsgBody(watchesChatMessageBodyText);
            } else {
                watchesChatMessage.setId(String.valueOf(i));
                watchesChatMessage.setReceiverId("68_0057");
                watchesChatMessage.setReceiverNick("曹健强教师");
                watchesChatMessage.setReceiverPhoto("http://ceshiyun.ispt.com.cn/isschool/data/isschooldb000002/photo/teacher/1231.jpg?rand=1641898818");
                watchesChatMessage.setAuthorId("1_1118");
                watchesChatMessage.setAuthorNick("张阳教师");
                watchesChatMessage.setAuthorPhoto("http://ceshiyun.ispt.com.cn/isschool/data/isschooldb000002/photo/teacher/6086.jpg?rand=1641898818");
                watchesChatMessage.setDirect(WatchesChatMessage.Direct.SEND);
                watchesChatMessage.setType(WatchesChatMessage.Type.VOICE);
                WatchesChatMessageBodyVoice watchesChatMessageBodyVoice = new WatchesChatMessageBodyVoice();
                watchesChatMessageBodyVoice.setVoiceLength(4000L);
                watchesChatMessageBodyVoice.setVoiceLocalPath("/storage/emulated/0/ispt/e8d0f4b3235bc15b8b7bebd26da68b0d/audio/b3235b20220117T134220.amr");
                watchesChatMessageBodyVoice.setVoiceUrl("");
                watchesChatMessage.setMsgBody(watchesChatMessageBodyVoice);
            }
            arrayList.add(watchesChatMessage);
        }
        iBaseCallBackWithListResult.onSuccess(arrayList);
    }
}