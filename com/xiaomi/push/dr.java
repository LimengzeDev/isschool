package com.xiaomi.push;

import android.content.Context;
import java.util.List;

public class dr extends com.xiaomi.clientreport.processor.a {
    public dr(Context context) {
        super(context);
    }

    @Override // com.xiaomi.clientreport.processor.a
    public void a(List<String> list) {
        dt.a(this.a, list);
    }
}