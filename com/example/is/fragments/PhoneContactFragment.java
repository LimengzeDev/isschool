package com.example.is.fragments;

import android.app.AlertDialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.activities.myis.ISFirstWebviewActivity;
import com.example.is.activities.myis.PhonePersonMVPActivity;
import com.example.is.adapter.ContactGroupAdapter;
import com.example.is.adapter.ContactSchoolAdapter;
import com.example.is.adapter.SortAdapter;
import com.example.is.bean.jsonbean.PhoneGroupJsonBean;
import com.example.is.bean.jsonbean.PhoneSchoolJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.bean.setting.PersonBean;
import com.example.is.presenter.PhonePersonPresenter;
import com.example.is.utils.pinyin.PersonBeanComparator;
import com.example.is.utils.ui.SideBar;
import com.example.is.view.IPhonePersonView;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.Utils.ui.customView.EdittextWithClearBtn;
import com.xckj.base.Utils.ui.customView.ISSwipeRefreshLayout;
import com.xckj.base.base.BaseMVPFragment;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import net.sourceforge.pinyin4j.format.exception.BadHanyuPinyinOutputFormatCombination;

public class PhoneContactFragment extends BaseMVPFragment<IPhonePersonView, PhonePersonPresenter> implements IPhonePersonView {
    private List<PersonBean> PersonList;
    private SortAdapter adapter;
    private ImageButton backImg;
    private ImageButton groupImg;
    private TextView groupSelect;
    private RelativeLayout layout;
    private EdittextWithClearBtn mSearchEditText;
    private View mView;
    private String navicolor;
    private PopupWindow popupWindow;
    private ISSwipeRefreshLayout refreshView;
    private String schoolId;
    private String schoolIp;
    private String schoolName;
    private TextView schoolSelect;
    private String selectSchoolId;
    private SideBar sideBar;
    private ListView sortListView;
    private TextView titleView;
    private String userId;
    private String userNmae;
    private String userType;
    public PersonBeanComparator comparator = new PersonBeanComparator();
    private String nowGroup = "全部";
    private int nowGroupIndex = 0;
    String SchoolUrl = "";
    String GroupUrl = "";
    String personListUrl = "";
    private boolean isNewData = false;
    private boolean needTitle = false;
    private boolean needBack = false;

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mView = layoutInflater.inflate(R.layout.fragment_phone_contact, viewGroup, false);
        findViews();
        initData(bundle);
        initViews();
        return this.mView;
    }

    public void onResume() {
        if (!this.isNewData) {
            this.isNewData = true;
            showLoading(2131821266, false);
            getPhonePerson();
        }
        super.onResume();
    }

    public void onPause() {
        super.onPause();
    }

    public void onHiddenChanged(boolean z) {
        if (!z) {
            if (!this.isNewData) {
                this.isNewData = true;
                showLoading(2131821266, false);
                getPhonePerson();
            }
        } else {
            this.mSearchEditText.setText("");
            this.isNewData = false;
        }
        super.onHiddenChanged(z);
    }

    private void findViews() {
        this.layout = (RelativeLayout) this.mView.findViewById(R.id.web_title_layout);
        this.titleView = (TextView) this.mView.findViewById(2131362902);
        this.backImg = (ImageButton) this.mView.findViewById(2131362903);
        this.groupImg = (ImageButton) this.mView.findViewById(2131362559);
        this.sideBar = (SideBar) this.mView.findViewById(R.id.sild_bar);
        this.mSearchEditText = this.mView.findViewById(R.id.input_filter_edit);
        this.sortListView = (ListView) this.mView.findViewById(R.id.listview_user_list);
        this.refreshView = this.mView.findViewById(R.id.swipe_fresh);
        this.schoolSelect = (TextView) this.mView.findViewById(R.id.schoolSelect);
        this.groupSelect = (TextView) this.mView.findViewById(R.id.groupSelect);
    }

    private void initViews() {
        this.titleView.setText(getNowGroup());
        this.backImg.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.fragments.PhoneContactFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PhoneContactFragment.this.getActivity().finish();
            }
        });
        if (this.needTitle) {
            this.layout.setVisibility(0);
            if (this.needBack) {
                this.backImg.setVisibility(0);
            } else {
                this.backImg.setVisibility(4);
            }
        } else {
            this.layout.setVisibility(8);
        }
        this.groupImg.setVisibility(8);
        this.groupImg.setBackgroundResource(R.drawable.android_btn_opt);
        this.groupImg.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.fragments.PhoneContactFragment.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        });
        StatusBarUtil.initSystemBar(getActivity(), this.layout);
        String str = this.navicolor;
        if (str != null && str.contains("0x")) {
            this.navicolor = this.navicolor.replace("0x", "#");
        } else {
            this.layout.setBackgroundColor(UIUtils.getColor(getActivity(), (int) R.color.zhuangtailan));
        }
        this.refreshView.setOnChildScrollUpCallback(new SwipeRefreshLayout.OnChildScrollUpCallback() { // from class: com.example.is.fragments.PhoneContactFragment.3
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnChildScrollUpCallback
            public boolean canChildScrollUp(SwipeRefreshLayout swipeRefreshLayout, View view) {
                return PhoneContactFragment.this.sortListView.getScrollY() > 0;
            }
        });
        this.refreshView.setColorSchemeResources(new int[]{R.color.zhuangtailan});
        this.refreshView.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.example.is.fragments.PhoneContactFragment.4
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public void onRefresh() {
                PhoneContactFragment.this.getPhonePerson();
            }
        });
        this.sideBar.setOnTouchingLetterChangedListener(new SideBar.OnTouchingLetterChangedListener() { // from class: com.example.is.fragments.PhoneContactFragment.5
            @Override // com.example.is.utils.ui.SideBar.OnTouchingLetterChangedListener
            public void onTouchingLetterChanged(String str2) {
                int positionForSection = PhoneContactFragment.this.adapter.getPositionForSection(str2.charAt(0));
                if (positionForSection != -1) {
                    PhoneContactFragment.this.sortListView.setSelection(positionForSection);
                }
            }
        });
        this.sortListView.setSelector(new ColorDrawable(0));
        this.sortListView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.example.is.fragments.PhoneContactFragment.6
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            }
        });
        this.sortListView.setOnScrollListener(new AbsListView.OnScrollListener() { // from class: com.example.is.fragments.PhoneContactFragment.7
            private int firstVisibleItem;

            @Override // android.widget.AbsListView.OnScrollListener
            public void onScrollStateChanged(AbsListView absListView, int i) {
                if (i != 0 || this.firstVisibleItem != 0) {
                    PhoneContactFragment.this.refreshView.setEnabled(false);
                } else {
                    PhoneContactFragment.this.refreshView.setEnabled(true);
                }
            }

            @Override // android.widget.AbsListView.OnScrollListener
            public void onScroll(AbsListView absListView, int i, int i2, int i3) {
                this.firstVisibleItem = i;
            }
        });
        this.mSearchEditText.addTextChangedListener(new TextWatcher() { // from class: com.example.is.fragments.PhoneContactFragment.8
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                if (i == 0 && i3 == 0 && i2 == 0) {
                    return;
                }
                try {
                    PhoneContactFragment.this.filerData(charSequence.toString());
                } catch (BadHanyuPinyinOutputFormatCombination e) {
                    e.printStackTrace();
                }
            }
        });
    }

    private void initData(Bundle bundle) {
        if (bundle != null) {
            this.schoolIp = String.valueOf(bundle.get("schoolIP"));
            this.schoolId = String.valueOf(bundle.get("schoolID"));
            this.schoolId = String.valueOf(bundle.get("schoolName"));
            this.userId = String.valueOf(bundle.get("userID"));
            this.userNmae = String.valueOf(bundle.get("userName"));
            this.userType = String.valueOf(bundle.get("userType"));
            this.navicolor = String.valueOf(bundle.get("navicolor"));
            this.selectSchoolId = String.valueOf(bundle.get("selectSchoolId"));
            this.needTitle = ((Boolean) bundle.get("needTitle")).booleanValue();
            this.needBack = ((Boolean) bundle.get("needBack")).booleanValue();
        } else {
            LoginResultInfoBean loginInfo = ((ISApplication) getActivity().getApplication()).getLoginInfo();
            if (loginInfo != null) {
                this.schoolIp = loginInfo.getSchoolIp();
                this.schoolId = loginInfo.getSchoolID();
                this.schoolName = loginInfo.getSchoolName();
                this.userId = loginInfo.getUserID();
                this.userNmae = loginInfo.getUserName();
                this.userType = loginInfo.getUserType();
                this.navicolor = loginInfo.getNavicolor();
            }
            if (getArguments() != null) {
                this.selectSchoolId = getArguments().getString("selectSchoolId");
                this.needTitle = getArguments().getBoolean("needTitle", false);
                this.needBack = getArguments().getBoolean("needBack", false);
            }
        }
        this.SchoolUrl = this.schoolIp + getString(R.string.method_get_phone_school);
        this.GroupUrl = this.schoolIp + getString(R.string.method_get_phone_group);
        this.personListUrl = this.schoolIp + getString(R.string.method_get_phone_person_list);
        if (this.schoolId.contains("edu")) {
            HashMap hashMap = new HashMap();
            hashMap.put("sl_id", this.schoolId);
            hashMap.put("userID", this.userId);
            if (!IsStringUtil.isEmpty(this.selectSchoolId)) {
                hashMap.put("select_slid", this.selectSchoolId);
            }
            ((PhonePersonPresenter) this.p).getPhoneSchool(this.SchoolUrl, hashMap);
            return;
        }
        setPhoneSchool(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getPhonePerson() {
        HashMap hashMap = new HashMap();
        hashMap.put("sl_id", this.schoolId);
        hashMap.put("userID", this.userId);
        hashMap.put("subject", this.nowGroup);
        if (!IsStringUtil.isEmpty(this.selectSchoolId)) {
            hashMap.put("select_slid", this.selectSchoolId);
        }
        ((PhonePersonPresenter) this.p).getPhonePerson(this.personListUrl, hashMap);
    }

    public void onSaveInstanceState(Bundle bundle) {
        bundle.putString("schoolIP", this.schoolIp);
        bundle.putString("schoolID", this.schoolId);
        bundle.putString("schoolName", this.schoolName);
        bundle.putString("userID", this.userId);
        bundle.putString("userName", this.userNmae);
        bundle.putString("userType", this.userType);
        bundle.putString("navicolor", this.navicolor);
        bundle.putString("selectSchoolId", this.selectSchoolId);
        super.onSaveInstanceState(bundle);
    }

    private int getListHeight(ListView listView) {
        ListAdapter adapter = listView.getAdapter();
        if (adapter == null) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < adapter.getCount(); i2++) {
            View view = adapter.getView(i2, null, listView);
            view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            i += view.getMeasuredHeight();
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void filerData(String str) throws BadHanyuPinyinOutputFormatCombination {
        boolean z;
        List<PersonBean> list = this.PersonList;
        if (list == null || list.size() <= 0) {
            showToastMsg(R.string.no_more_contacts);
            return;
        }
        List<PersonBean> arrayList = new ArrayList<>();
        if (IsStringUtil.isEmpty(str)) {
            for (PersonBean personBean : this.PersonList) {
                personBean.setShowNumber(0);
            }
            arrayList = this.PersonList;
            this.sideBar.setVisibility(0);
        } else {
            arrayList.clear();
            for (PersonBean personBean2 : this.PersonList) {
                ArrayList<String> nameArray = personBean2.getNameArray();
                String phone1 = personBean2.getPhone1();
                String phone2 = personBean2.getPhone2();
                String shortPhone = personBean2.getShortPhone();
                Iterator<String> it = nameArray.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    if (next.contains(str) || next.contains(str.toUpperCase())) {
                        z = true;
                        break;
                    }
                    while (it.hasNext()) {
                    }
                }
                z = false;
                if (z) {
                    personBean2.setShowNumber(0);
                    arrayList.add(personBean2);
                } else if (!IsStringUtil.isEmpty(phone1) && phone1.contains(str)) {
                    arrayList.add(personBean2);
                    personBean2.setShowNumber(1);
                } else if (!IsStringUtil.isEmpty(phone2) && phone2.contains(str)) {
                    personBean2.setShowNumber(2);
                    arrayList.add(personBean2);
                } else if (!IsStringUtil.isEmpty(shortPhone) && shortPhone.contains(str)) {
                    personBean2.setShowNumber(3);
                    arrayList.add(personBean2);
                }
            }
            this.sideBar.setVisibility(4);
        }
        Collections.sort(arrayList, this.comparator);
        this.adapter.updateListView(arrayList);
    }

    @Override // com.example.is.view.IPhonePersonView
    public void setPhoneSchool(final ArrayList<PhoneSchoolJsonBean> arrayList) {
        if (arrayList == null || arrayList.size() <= 0) {
            arrayList = new ArrayList<>();
            arrayList.add(new PhoneSchoolJsonBean(this.schoolName, this.schoolId));
        }
        this.schoolSelect.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.fragments.PhoneContactFragment.9
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                final AlertDialog create = new AlertDialog.Builder(PhoneContactFragment.this.getActivity(), 2131886361).create();
                View inflate = LayoutInflater.from(PhoneContactFragment.this.getActivity()).inflate(R.layout.dialog_school_group, (ViewGroup) null);
                ListView listView = (ListView) inflate.findViewById(R.id.lv_data);
                ContactSchoolAdapter contactSchoolAdapter = new ContactSchoolAdapter(PhoneContactFragment.this.getActivity(), 0, arrayList);
                contactSchoolAdapter.setDropDownViewResource(R.layout.layout_spinner_item);
                listView.setAdapter((ListAdapter) contactSchoolAdapter);
                listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.example.is.fragments.PhoneContactFragment.9.1
                    @Override // android.widget.AdapterView.OnItemClickListener
                    public void onItemClick(AdapterView<?> adapterView, View view2, int i, long j) {
                        PhoneContactFragment.this.selectSchoolId = ((PhoneSchoolJsonBean) arrayList.get(i)).getSchoolId();
                        PhoneContactFragment.this.nowGroup = "全部";
                        HashMap hashMap = new HashMap();
                        hashMap.put("sl_id", PhoneContactFragment.this.schoolId);
                        hashMap.put("userID", PhoneContactFragment.this.userId);
                        if (!IsStringUtil.isEmpty(PhoneContactFragment.this.selectSchoolId)) {
                            hashMap.put("select_slid", PhoneContactFragment.this.selectSchoolId);
                        }
                        ((PhonePersonPresenter) PhoneContactFragment.this.p).getPhoneGroup(PhoneContactFragment.this.GroupUrl, hashMap);
                        PhoneContactFragment.this.getPhonePerson();
                        create.dismiss();
                    }
                });
                ((ImageView) inflate.findViewById(2131362314)).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.fragments.PhoneContactFragment.9.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        create.dismiss();
                    }
                });
                ((TextView) inflate.findViewById(2131362055)).setText(R.string.inputSchoolPrompt);
                Window window = create.getWindow();
                if (window != null) {
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    attributes.height = UIUtils.dp2px(PhoneContactFragment.this.getActivity(), 20);
                    window.setAttributes(attributes);
                }
                create.setCancelable(true);
                create.show();
                create.setContentView(inflate);
            }
        });
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                break;
            } else if (this.schoolId.equals(arrayList.get(i2).getSchoolId())) {
                i = i2;
                break;
            } else {
                i2++;
            }
        }
        this.schoolSelect.setEnabled(true);
        this.schoolSelect.setText(arrayList.get(i).getSchoolName());
        HashMap hashMap = new HashMap();
        hashMap.put("sl_id", this.schoolId);
        hashMap.put("userID", this.userId);
        if (!IsStringUtil.isEmpty(this.selectSchoolId)) {
            hashMap.put("select_slid", this.selectSchoolId);
        }
        ((PhonePersonPresenter) this.p).getPhoneGroup(this.GroupUrl, hashMap);
        getPhonePerson();
    }

    @Override // com.example.is.view.IPhonePersonView
    public void setPhoneGroup(final ArrayList<PhoneGroupJsonBean> arrayList) {
        this.groupSelect.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.fragments.PhoneContactFragment.10
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                final int i = PhoneContactFragment.this.nowGroupIndex;
                PhoneContactFragment.this.nowGroupIndex = 0;
                final AlertDialog create = new AlertDialog.Builder(PhoneContactFragment.this.getActivity(), 2131886361).create();
                View inflate = LayoutInflater.from(PhoneContactFragment.this.getActivity()).inflate(R.layout.dialog_school_group, (ViewGroup) null);
                final TextView textView = (TextView) inflate.findViewById(2131362055);
                ListView listView = (ListView) inflate.findViewById(R.id.lv_data);
                ContactGroupAdapter contactGroupAdapter = new ContactGroupAdapter(PhoneContactFragment.this.getActivity(), 0, arrayList);
                contactGroupAdapter.setDropDownViewResource(R.layout.layout_spinner_item);
                listView.setAdapter((ListAdapter) contactGroupAdapter);
                listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.example.is.fragments.PhoneContactFragment.10.1
                    @Override // android.widget.AdapterView.OnItemClickListener
                    public void onItemClick(AdapterView<?> adapterView, View view2, int i2, long j) {
                        create.dismiss();
                        if (PhoneContactFragment.this.getActivity() != null && (PhoneContactFragment.this.getActivity() instanceof PhonePersonMVPActivity)) {
                            textView.setText(String.valueOf(((PhoneGroupJsonBean) arrayList.get(i2)).getSj_Name()));
                        }
                        if ("电话簿".equals(String.valueOf(((PhoneGroupJsonBean) arrayList.get(i2)).getSj_Name()))) {
                            FragmentActivity activity = PhoneContactFragment.this.getActivity();
                            ISFirstWebviewActivity.startActvityWithViewName(activity, "addressNew.view", "?sl_id=" + PhoneContactFragment.this.schoolId + "&userID=" + PhoneContactFragment.this.userId + "&userName=" + PhoneContactFragment.this.userNmae + "&select_slid=" + PhoneContactFragment.this.selectSchoolId + "&userType=" + PhoneContactFragment.this.userType, "");
                            PhoneContactFragment.this.groupSelect.setText(((PhoneGroupJsonBean) arrayList.get(i)).getSj_Name());
                            return;
                        }
                        PhoneContactFragment.this.nowGroup = String.valueOf(((PhoneGroupJsonBean) arrayList.get(i2)).getSj_Name());
                        HashMap hashMap = new HashMap();
                        hashMap.put("sl_id", PhoneContactFragment.this.schoolId);
                        hashMap.put("userID", PhoneContactFragment.this.userId);
                        hashMap.put("subject", PhoneContactFragment.this.nowGroup);
                        if (!IsStringUtil.isEmpty(PhoneContactFragment.this.selectSchoolId)) {
                            hashMap.put("select_slid", PhoneContactFragment.this.selectSchoolId);
                        }
                        ((PhonePersonPresenter) PhoneContactFragment.this.p).getPhonePerson(PhoneContactFragment.this.personListUrl, hashMap);
                        PhoneContactFragment.this.groupSelect.setText(((PhoneGroupJsonBean) arrayList.get(i2)).getSj_Name());
                    }
                });
                ((ImageView) inflate.findViewById(2131362314)).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.fragments.PhoneContactFragment.10.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        create.dismiss();
                    }
                });
                textView.setText(R.string.inputGroupPrompt);
                Window window = create.getWindow();
                if (window != null) {
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    attributes.height = UIUtils.dp2px(PhoneContactFragment.this.getActivity(), 20);
                    window.setAttributes(attributes);
                }
                create.setCancelable(true);
                create.show();
                create.setContentView(inflate);
            }
        });
        this.groupSelect.setText(arrayList.get(this.nowGroupIndex).getSj_Name());
    }

    @Override // com.example.is.view.IPhonePersonView
    public void setPhonePersonList(ArrayList<PersonBean> arrayList) {
        this.PersonList = arrayList;
        if (arrayList == null || arrayList.size() <= 0) {
            showToastMsg(R.string.toast_have_not_data);
        }
        Collections.sort(this.PersonList, this.comparator);
        SortAdapter sortAdapter = new SortAdapter(getActivity(), this.PersonList, this.schoolIp);
        this.adapter = sortAdapter;
        this.sortListView.setAdapter((ListAdapter) sortAdapter);
        ArrayList<String> arrayList2 = new ArrayList<>();
        Character ch = null;
        Iterator<PersonBean> it = arrayList.iterator();
        while (it.hasNext()) {
            Character valueOf = Character.valueOf(it.next().getSortLetters().charAt(0));
            if (ch == null || !valueOf.equals(ch)) {
                arrayList2.add(String.valueOf(valueOf));
                ch = valueOf;
            }
        }
        this.sideBar.setListData(arrayList2);
        this.sideBar.invalidate();
    }

    @Override // com.example.is.view.IPhonePersonView
    public void finishRefreshing() {
        this.refreshView.setRefreshing(false);
    }

    /* renamed from: createPersenter */
    public PhonePersonPresenter m308createPersenter() {
        return new PhonePersonPresenter();
    }

    public String getNowGroup() {
        return this.nowGroup;
    }
}