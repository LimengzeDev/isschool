package com.hyphenate.chat;

import android.os.Parcel;
import android.os.Parcelable;
import com.hyphenate.chat.adapter.message.EMATextMessageBody;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class EMTextMessageBody extends EMMessageBody implements Parcelable {
    public static final Parcelable.Creator<EMTextMessageBody> CREATOR = new Parcelable.Creator<EMTextMessageBody>() { // from class: com.hyphenate.chat.EMTextMessageBody.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EMTextMessageBody createFromParcel(Parcel parcel) {
            return new EMTextMessageBody(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EMTextMessageBody[] newArray(int i) {
            return new EMTextMessageBody[i];
        }
    };

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static class EMTranslationInfo {
        public String languageCode;
        public String translationText;

        public EMTranslationInfo(String str, String str2) {
            this.languageCode = str;
            this.translationText = str2;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.hyphenate.chat.adapter.message.EMATextMessageBody] */
    private EMTextMessageBody(Parcel parcel) {
        this.emaObject = new EMATextMessageBody(parcel.readString());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public EMTextMessageBody(EMATextMessageBody eMATextMessageBody) {
        this.emaObject = eMATextMessageBody;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.hyphenate.chat.adapter.message.EMATextMessageBody] */
    public EMTextMessageBody(String str) {
        this.emaObject = new EMATextMessageBody(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getMessage() {
        return ((EMATextMessageBody) this.emaObject).text();
    }

    public List<String> getTargetLanguages() {
        return ((EMATextMessageBody) this.emaObject).getTargetLanguages();
    }

    public List<EMTranslationInfo> getTranslations() {
        Map<String, String> translations = ((EMATextMessageBody) this.emaObject).getTranslations();
        ArrayList arrayList = new ArrayList();
        for (String str : translations.keySet()) {
            arrayList.add(new EMTranslationInfo(str, translations.get(str)));
        }
        return arrayList;
    }

    public void setMessage(String str) {
        ((EMATextMessageBody) this.emaObject).setText(str);
    }

    public void setTargetLanguages(List<String> list) {
        ((EMATextMessageBody) this.emaObject).setTargetLanguages(list);
    }

    public String toString() {
        return "txt:\"" + ((EMATextMessageBody) this.emaObject).text() + "\"";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(((EMATextMessageBody) this.emaObject).text());
    }
}