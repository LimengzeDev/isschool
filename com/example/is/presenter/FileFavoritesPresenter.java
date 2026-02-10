package com.example.is.presenter;

import com.example.is.bean.jsonbean.GeiFileFavoritesJsonBean;
import com.example.is.model.FileFavoritesModel;
import com.example.is.model.IFileFavoritesModel;
import com.example.is.view.IFileFavoritesView;
import com.xckj.base.base.BasePresenter;
import com.xckj.base.base.IBaseModel;
import java.util.ArrayList;
import java.util.Map;

public class FileFavoritesPresenter extends BasePresenter<IFileFavoritesView> {
    IFileFavoritesModel model = new FileFavoritesModel();
    private IBaseModel.IBaseCallBackWithListResult<GeiFileFavoritesJsonBean.FileJsonBean> getFavoritesCallBack = new IBaseModel.IBaseCallBackWithListResult<GeiFileFavoritesJsonBean.FileJsonBean>() { // from class: com.example.is.presenter.FileFavoritesPresenter.1
        public void onSuccess(ArrayList<GeiFileFavoritesJsonBean.FileJsonBean> arrayList) {
            if (FileFavoritesPresenter.this.isViewAttached()) {
                ((IFileFavoritesView) FileFavoritesPresenter.this.getView()).hideLoading();
                ((IFileFavoritesView) FileFavoritesPresenter.this.getView()).RefreshComplete();
                ((IFileFavoritesView) FileFavoritesPresenter.this.getView()).refreshList(arrayList);
            }
        }

        public void onFail() {
            if (FileFavoritesPresenter.this.isViewAttached()) {
                ((IFileFavoritesView) FileFavoritesPresenter.this.getView()).hideLoading();
                ((IFileFavoritesView) FileFavoritesPresenter.this.getView()).RefreshComplete();
                ((IFileFavoritesView) FileFavoritesPresenter.this.getView()).showToastMsg(2131821063);
            }
        }
    };

    public void payToCreateOrder(String str, Map<String, Object> map) {
        if (isViewAttached()) {
            ((IFileFavoritesView) getView()).showLoading(2131821266, false);
            this.model.getFavoritesList(str, map, this.getFavoritesCallBack);
        }
    }
}