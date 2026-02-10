package com.example.is.utils.ui;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.bumptech.glide.Glide;
import com.example.is.ISApplication;
import com.example.is.ISUrlConstant;
import com.example.is.R;
import com.example.is.bean.jsonbean.PayChatJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.utils.net.http.ISHttpUtils;
import com.example.is.utils.tool.DataHolder;
import com.google.gson.Gson;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.httplibrary.CommonHttpCallback;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;

public class PopupViewPagerUtil {
    private static PopupViewPagerUtil popupWebviewUtil = new PopupViewPagerUtil();
    private TextView cancelBtn;
    private TextView gotoPayBtn;
    private View.OnClickListener listener;
    private Dialog popupWebviewDialog;

    private PopupViewPagerUtil() {
    }

    public static PopupViewPagerUtil getInstance() {
        return popupWebviewUtil;
    }

    public void showPop(final Activity activity, ArrayList<String> arrayList) {
        if (activity == null) {
            return;
        }
        final LoginResultInfoBean loginInfo = ((ISApplication) activity.getApplication()).getLoginInfo();
        AlertDialog.Builder builder = new AlertDialog.Builder(activity, 2131886361);
        View inflate = LayoutInflater.from(activity).inflate(R.layout.popup_view_pager_util, (ViewGroup) null);
        ViewPager viewPager = (ViewPager) inflate.findViewById(R.id.view_pager_content);
        TextView textView = (TextView) inflate.findViewById(R.id.iv_close_btn);
        this.gotoPayBtn = (TextView) inflate.findViewById(R.id.btn_goto_pay);
        this.cancelBtn = (TextView) inflate.findViewById(R.id.btn_cancel_pay);
        ((WindowManager) activity.getSystemService("window")).getDefaultDisplay().getHeight();
        int width = ((WindowManager) activity.getSystemService("window")).getDefaultDisplay().getWidth();
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewPager.getLayoutParams();
        layoutParams.width = (int) (width * 0.8d);
        layoutParams.height = (int) (layoutParams.width * 1.2459016393442623d);
        viewPager.setLayoutParams(layoutParams);
        viewPager.setBackgroundResource(2131100165);
        addViewPagerDots((LinearLayout) inflate.findViewById(R.id.llGuideGroup), viewPager, arrayList.size());
        viewPager.setAdapter(new PopPagerAdapter(activity, arrayList));
        Dialog dialog = this.popupWebviewDialog;
        if (dialog != null && dialog.isShowing()) {
            this.popupWebviewDialog.dismiss();
        }
        AlertDialog show = builder.show();
        this.popupWebviewDialog = show;
        Window window = show.getWindow();
        Objects.requireNonNull(window);
        window.setBackgroundDrawableResource(2131100165);
        this.popupWebviewDialog.setContentView(inflate);
        this.popupWebviewDialog.getWindow().getAttributes();
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.utils.ui.PopupViewPagerUtil.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (PopupViewPagerUtil.this.popupWebviewDialog == null || !PopupViewPagerUtil.this.popupWebviewDialog.isShowing()) {
                    return;
                }
                PopupViewPagerUtil.this.popupWebviewDialog.dismiss();
            }
        });
        this.gotoPayBtn.setText(activity.getString(R.string.btn_pay_for_chat, new Object[]{loginInfo.getChatPayMoney()}));
        this.gotoPayBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.utils.ui.PopupViewPagerUtil$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PopupViewPagerUtil.this.m322lambda$showPop$0$comexampleisutilsuiPopupViewPagerUtil(loginInfo, activity, view);
            }
        });
        this.cancelBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.utils.ui.PopupViewPagerUtil$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PopupViewPagerUtil.this.m323lambda$showPop$1$comexampleisutilsuiPopupViewPagerUtil(view);
            }
        });
        this.popupWebviewDialog.setCanceledOnTouchOutside(false);
        if (this.popupWebviewDialog.isShowing()) {
            return;
        }
        this.popupWebviewDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$showPop$0$com-example-is-utils-ui-PopupViewPagerUtil  reason: not valid java name */
    public /* synthetic */ void m322lambda$showPop$0$comexampleisutilsuiPopupViewPagerUtil(LoginResultInfoBean loginResultInfoBean, final Activity activity, final View view) {
        HashMap hashMap = new HashMap();
        hashMap.put("sl_id", loginResultInfoBean.getSchoolID());
        hashMap.put("userid", loginResultInfoBean.getUserID());
        ISHttpUtils.get(loginResultInfoBean.getSchoolIp() + ISUrlConstant.PAY_CHAT_ORDER_DETAIL, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.utils.ui.PopupViewPagerUtil.2
            public void onCancelled() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str) {
                DataHolder.getInstance().setPayChatJsonBean((PayChatJsonBean) new Gson().fromJson(str, PayChatJsonBean.class));
                if (PopupViewPagerUtil.this.listener != null) {
                    PopupViewPagerUtil.this.listener.onClick(view);
                }
            }

            public void onFail(String str, String str2) {
                ToastUtil.showToast(activity, (int) R.string.toast_create_order_failed);
            }

            public void onFail(int i, String str) {
                ToastUtil.showToast(activity, (int) R.string.toast_create_order_failed);
            }

            public void onFinish() {
                if (PopupViewPagerUtil.this.popupWebviewDialog == null || !PopupViewPagerUtil.this.popupWebviewDialog.isShowing()) {
                    return;
                }
                PopupViewPagerUtil.this.popupWebviewDialog.dismiss();
            }
        }, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$showPop$1$com-example-is-utils-ui-PopupViewPagerUtil  reason: not valid java name */
    public /* synthetic */ void m323lambda$showPop$1$comexampleisutilsuiPopupViewPagerUtil(View view) {
        Dialog dialog = this.popupWebviewDialog;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        this.popupWebviewDialog.dismiss();
    }

    public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        Dialog dialog = this.popupWebviewDialog;
        if (dialog != null) {
            dialog.setOnDismissListener(onDismissListener);
        }
    }

    public void setBtnClickListener(View.OnClickListener onClickListener) {
        this.listener = onClickListener;
    }

    public void hidePop() {
        Dialog dialog = this.popupWebviewDialog;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        this.popupWebviewDialog.dismiss();
    }

    public EventViewPagerChangeListener addViewPagerDots(LinearLayout linearLayout, ViewPager viewPager, int i) {
        if (linearLayout == null || viewPager == null || i < 1) {
            return null;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(15, 15);
        layoutParams.leftMargin = 5;
        layoutParams.rightMargin = 5;
        int i2 = 0;
        while (i2 < i) {
            ImageView imageView = new ImageView(linearLayout.getContext());
            imageView.setLayoutParams(layoutParams);
            imageView.setBackgroundResource(i2 == 0 ? R.drawable.dot_focused : R.drawable.dot_normal);
            linearLayout.addView(imageView);
            i2++;
        }
        EventViewPagerChangeListener eventViewPagerChangeListener = new EventViewPagerChangeListener(linearLayout);
        viewPager.addOnPageChangeListener(eventViewPagerChangeListener);
        return eventViewPagerChangeListener;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class PopPagerAdapter extends PagerAdapter {
        public ArrayList<String> imgUrlList;
        public Context mContext;
        public ArrayList<View> viewList = new ArrayList<>();

        @Override // androidx.viewpager.widget.PagerAdapter
        public CharSequence getPageTitle(int i) {
            return "";
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }

        public PopPagerAdapter(Context context, ArrayList<String> arrayList) {
            this.imgUrlList = arrayList;
            this.mContext = context;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.imgUrlList.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView(this.viewList.get(i));
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(Object obj) {
            return super.getItemPosition(obj);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i) {
            View inflate;
            if (this.viewList.size() <= i || this.viewList.get(i) == null) {
                inflate = LayoutInflater.from(this.mContext).inflate(R.layout.layout_pop_view_pager, (ViewGroup) null);
                this.viewList.add(i, inflate);
            } else {
                inflate = this.viewList.get(i);
            }
            viewGroup.addView(inflate);
            Glide.with(this.mContext).load(this.imgUrlList.get(i)).asBitmap().error((int) R.drawable.chat_pay_error).fitCenter().into((ImageView) inflate.findViewById(2131362281));
            return inflate;
        }
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class EventViewPagerChangeListener implements ViewPager.OnPageChangeListener {
        int currentItem;
        LinearLayout llGuideGroup;
        int oldEventPosition;

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
        }

        public EventViewPagerChangeListener(LinearLayout linearLayout) {
            this.llGuideGroup = linearLayout;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i) {
            this.llGuideGroup.getChildAt(this.oldEventPosition).setBackgroundResource(R.drawable.dot_normal);
            this.llGuideGroup.getChildAt(i).setBackgroundResource(R.drawable.dot_focused);
            this.oldEventPosition = i;
            this.currentItem = i;
        }
    }
}