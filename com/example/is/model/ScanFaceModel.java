package com.example.is.model;

import com.example.is.R;
import com.example.is.bean.jsonbean.ScanFaceJsonBean;
import com.example.is.model.IScanFaceModel;
import com.example.is.utils.net.http.ISHttpUtils;
import com.google.gson.Gson;
import com.xckj.httplibrary.CommonHttpCallback;
import java.util.Map;

public class ScanFaceModel implements IScanFaceModel {
    @Override // com.example.is.model.IScanFaceModel
    public void requestGetScanFace(String str, Map<String, Object> map, final IScanFaceModel.ICallBackWithBeanResultAndToastMsg iCallBackWithBeanResultAndToastMsg) {
        ISHttpUtils.post(str, null, map, new CommonHttpCallback<String>() { // from class: com.example.is.model.ScanFaceModel.1
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str2) {
                ScanFaceJsonBean scanFaceJsonBean = (ScanFaceJsonBean) new Gson().fromJson(str2, ScanFaceJsonBean.class);
                if (scanFaceJsonBean == null || scanFaceJsonBean.getList() == null || scanFaceJsonBean.getList().size() <= 0) {
                    iCallBackWithBeanResultAndToastMsg.onFail(R.string.scan_face_no_face);
                } else {
                    iCallBackWithBeanResultAndToastMsg.onSuccess(scanFaceJsonBean);
                }
            }

            public void onFail(String str2, String str3) {
                iCallBackWithBeanResultAndToastMsg.onFail(str2);
            }

            public void onFail(int i, String str2) {
                iCallBackWithBeanResultAndToastMsg.onFail(i);
            }
        }, new Object[0]);
    }
}