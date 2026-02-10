package com.xckj.fileselectorlibrary.selector;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.FileUtils;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.customView.IconFontTextView;
import com.xckj.fileselectorlibrary.R;
import com.xckj.fileselectorlibrary.model.FileInfo;
import com.xckj.fileselectorlibrary.utils.FileSelectorUtil;
import java.io.File;
import java.io.FileFilter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

public class FileSelectorView extends ListView {
    private Comparator<FileItem> comparator;
    private Comparator<FileItem> defaultComparator;
    private FileAdapter fileAdapter;
    private FileFilter fileFilter;
    private FileIconCreator fileIconCreator;
    private List<FileItem> fileItemList;
    private String fileSelectType;
    private OnFileSelectedListener fileSelectedListener;
    private String fileSuffixType;
    private int iconSize;
    private boolean isGetDataing;
    private Handler mHandler;
    private File markFile;
    private ProgressDialog progressDialog;
    private int textColor;
    private float textSize;

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface FileIconCreator {
        Drawable getIcon(File file);
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface OnFileSelectedListener {
        void onFilePathChanged(File file);

        void onSelected(FileInfo fileInfo);
    }

    public FileSelectorView(Context context) {
        this(context, null, 0);
    }

    public FileSelectorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FileSelectorView(final Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.fileItemList = new ArrayList();
        this.textColor = -2013265920;
        this.textSize = 16.0f;
        this.iconSize = 100;
        this.isGetDataing = false;
        this.mHandler = new Handler() { // from class: com.xckj.fileselectorlibrary.selector.FileSelectorView.3
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 12323) {
                    FileSelectorView.this.fileAdapter.notifyDataSetChanged();
                    File file = (File) message.obj;
                    if (FileSelectorView.this.fileSelectedListener != null) {
                        FileSelectorView.this.fileSelectedListener.onFilePathChanged(file);
                    }
                    FileSelectorView.this.progressDialog.dismiss();
                    FileSelectorView.this.isGetDataing = false;
                }
                super.handleMessage(message);
            }
        };
        FileAdapter fileAdapter = new FileAdapter();
        this.fileAdapter = fileAdapter;
        setAdapter((ListAdapter) fileAdapter);
        this.fileIconCreator = new DefaultFileIconCreator(getContext());
        FolderFirstComparator folderFirstComparator = new FolderFirstComparator();
        this.defaultComparator = folderFirstComparator;
        this.comparator = folderFirstComparator;
        updateCurrentDirectory(Environment.getExternalStorageDirectory());
        setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.xckj.fileselectorlibrary.selector.FileSelectorView.1
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j) {
                FileItem fileItem = (FileItem) FileSelectorView.this.fileItemList.get(i2);
                if (fileItem.isBackFileItem()) {
                    FileSelectorView fileSelectorView = FileSelectorView.this;
                    fileSelectorView.updateCurrentDirectory(fileSelectorView.markFile.getParentFile());
                } else if (fileItem.getFile().isDirectory()) {
                    FileSelectorView.this.updateCurrentDirectory(fileItem.getFile());
                } else if (FileSelectorUtil.maxSelectCount <= 1) {
                    if (FileSelectorView.this.fileSelectedListener != null) {
                        FileInfo fileInfo = new FileInfo();
                        fileInfo.setFileName(fileItem.getFile().getName());
                        fileInfo.setFilePath(fileItem.getFile().getPath());
                        fileInfo.setFileSize(fileItem.getFile().length());
                        FileSelectorView.this.fileSelectedListener.onSelected(fileInfo);
                    }
                } else {
                    if (!fileItem.isSelect()) {
                        if (FileSelectorUtil.getFileInfoCount() >= FileSelectorUtil.maxSelectCount) {
                            ToastUtil.showToast(context, R.string.select_max_tips);
                            return;
                        }
                        fileItem.setSelect(true);
                        FileInfo fileInfo2 = new FileInfo();
                        fileInfo2.setFileName(fileItem.getFile().getName());
                        fileInfo2.setFilePath(fileItem.getFile().getPath());
                        fileInfo2.setFileSize(fileItem.getFile().length());
                        fileInfo2.setIsSelect(1);
                        FileSelectorUtil.addFileInfo(fileInfo2);
                    } else {
                        fileItem.setSelect(false);
                        FileSelectorUtil.removeFileInfo(fileItem.getFile().getAbsolutePath());
                    }
                    FileSelectorView.this.fileAdapter.notifyDataSetChanged();
                    FileSelectorView.this.getContext().sendBroadcast(new Intent(FileSelectorUtil.RECEIVER_CHANGE_SELECT_NUM));
                }
            }
        });
    }

    public void updateCurrentDirectory() {
        updateCurrentDirectory(this.markFile);
    }

    public void updateCurrentDirectory(final File file) {
        if (file == null || this.isGetDataing) {
            return;
        }
        this.isGetDataing = true;
        if (this.progressDialog == null) {
            this.progressDialog = new ProgressDialog(getContext(), 3);
        }
        this.progressDialog.setMessage(getContext().getString(R.string.loading));
        this.progressDialog.setCancelable(false);
        this.progressDialog.show();
        new Thread(new Runnable() { // from class: com.xckj.fileselectorlibrary.selector.FileSelectorView.2
            @Override // java.lang.Runnable
            public synchronized void run() {
                File[] listFiles;
                FileSelectorView.this.markFile = file;
                ArrayList arrayList = new ArrayList();
                File[] listFiles2 = file.listFiles(FileSelectorView.this.fileFilter);
                if (!file.getAbsolutePath().equals(Environment.getExternalStorageDirectory().getAbsolutePath())) {
                    FileItem fileItem = new FileItem(null, true);
                    fileItem.setChildNum(-1);
                    arrayList.add(0, fileItem);
                }
                if (listFiles2 != null) {
                    for (File file2 : listFiles2) {
                        FileItem fileItem2 = new FileItem(file2);
                        if (file2.isDirectory() && (listFiles = file2.listFiles()) != null) {
                            fileItem2.setChildNum(listFiles.length);
                        }
                        if (FileSelectorView.this.setFileFilterView(fileItem2)) {
                            arrayList.add(fileItem2);
                        }
                        if (FileSelectorUtil.maxSelectCount > 1) {
                            fileItem2.setSelect(false);
                            Iterator<FileInfo> it = FileSelectorUtil.getFileInfoData().iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (it.next().getFilePath().equals(fileItem2.getFile().getAbsolutePath())) {
                                        fileItem2.setSelect(true);
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            }
                        } else {
                            fileItem2.setSelect(false);
                        }
                    }
                }
                Collections.sort(arrayList, FileSelectorView.this.comparator);
                FileSelectorView.this.fileItemList.clear();
                FileSelectorView.this.fileItemList.addAll(arrayList);
                Message obtainMessage = FileSelectorView.this.mHandler.obtainMessage();
                obtainMessage.obj = file;
                obtainMessage.what = 12323;
                FileSelectorView.this.mHandler.sendMessage(obtainMessage);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public class FileAdapter extends BaseAdapter {
        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return null;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return 0L;
        }

        private FileAdapter() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return FileSelectorView.this.fileItemList.size();
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = View.inflate(FileSelectorView.this.getContext(), R.layout.item_file, null);
                ViewHolder viewHolder = new ViewHolder();
                viewHolder.layout = view;
                viewHolder.fileIcon = (ImageView) view.findViewById(R.id.file_icon);
                viewHolder.filePath = (TextView) view.findViewById(R.id.file_path);
                viewHolder.directoryIcon = (IconFontTextView) view.findViewById(R.id.file_directory_icon);
                viewHolder.fileChildNumView = (TextView) view.findViewById(R.id.file_child_num);
                viewHolder.fileChildUnitView = (TextView) view.findViewById(R.id.file_child_num_unit);
                viewHolder.fileCreateTimeView = (TextView) view.findViewById(R.id.tv_file_time);
                viewHolder.fileSizeView = (TextView) view.findViewById(R.id.tv_file_size);
                viewHolder.checkView = (CheckBox) view.findViewById(R.id.check_file_cb);
                view.setTag(viewHolder);
            }
            FileSelectorView.this.refreshData((ViewHolder) view.getTag(), i);
            return view;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshData(ViewHolder viewHolder, int i) {
        FileItem fileItem = this.fileItemList.get(i);
        if (fileItem.getFile() != null || !fileItem.isBackFileItem()) {
            if (fileItem.getFile() == null || !fileItem.getFile().isDirectory()) {
                viewHolder.fileIcon.setImageDrawable(this.fileIconCreator.getIcon(fileItem.getFile()));
                viewHolder.directoryIcon.setVisibility(8);
                viewHolder.fileCreateTimeView.setVisibility(0);
                viewHolder.fileSizeView.setVisibility(0);
                if (fileItem.getFile() != null) {
                    viewHolder.fileSizeView.setText(FileSelectorUtil.FormetFileSize(fileItem.getFile().length()));
                    viewHolder.fileCreateTimeView.setText(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(fileItem.getFile().lastModified())));
                }
                if (FileSelectorUtil.maxSelectCount > 1) {
                    viewHolder.checkView.setVisibility(0);
                    viewHolder.checkView.setChecked(false);
                    Iterator<FileInfo> it = FileSelectorUtil.getFileInfoData().iterator();
                    while (it.hasNext()) {
                        if (fileItem.getFile().getAbsolutePath().equals(it.next().getFilePath())) {
                            viewHolder.checkView.setChecked(fileItem.isSelect());
                        }
                    }
                } else {
                    viewHolder.checkView.setVisibility(8);
                }
            } else {
                viewHolder.layout.setVisibility(0);
                viewHolder.fileIcon.setImageDrawable(this.fileIconCreator.getIcon(fileItem.getFile()));
                viewHolder.directoryIcon.setVisibility(0);
                viewHolder.fileCreateTimeView.setVisibility(8);
                viewHolder.fileSizeView.setVisibility(8);
                viewHolder.checkView.setVisibility(8);
            }
        } else {
            viewHolder.layout.setVisibility(0);
            viewHolder.fileIcon.setImageResource(R.drawable.is_folder_back);
            viewHolder.directoryIcon.setVisibility(8);
            viewHolder.fileCreateTimeView.setVisibility(8);
            viewHolder.fileSizeView.setVisibility(8);
            viewHolder.checkView.setVisibility(8);
        }
        if (fileItem.isBackFileItem()) {
            viewHolder.filePath.setText("...");
        } else {
            viewHolder.filePath.setText(fileItem.getFileName());
        }
        if (fileItem.getChildNum() < 0 || fileItem.getFile() == null) {
            viewHolder.fileChildNumView.setVisibility(8);
            viewHolder.fileChildUnitView.setVisibility(8);
            return;
        }
        viewHolder.fileChildNumView.setVisibility(0);
        viewHolder.fileChildUnitView.setVisibility(0);
        viewHolder.fileChildNumView.setText(String.valueOf(fileItem.getChildNum()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean setFileFilterView(FileItem fileItem) {
        if (fileItem.getFile().isHidden()) {
            return false;
        }
        boolean z = true;
        if (!(fileItem.getFile() == null && fileItem.isBackFileItem()) && (fileItem.getFile() == null || !fileItem.getFile().isDirectory())) {
            if (IsStringUtil.isEmpty(this.fileSelectType)) {
                this.fileSelectType = FileSelectorUtil.FILE_SELECT_TYPE_ALL;
            }
            if (IsStringUtil.isEmpty(this.fileSuffixType)) {
                this.fileSuffixType = FileSelectorUtil.FILE_SELECT_TYPE_ALL;
            }
            String lowerCase = fileItem.getFileName().toLowerCase();
            String str = this.fileSelectType;
            char c = 65535;
            switch (str.hashCode()) {
                case 42:
                    if (str.equals(FileSelectorUtil.FILE_SELECT_TYPE_ALL)) {
                        c = 4;
                        break;
                    }
                    break;
                case 93166550:
                    if (str.equals(FileSelectorUtil.FILE_SELECT_TYPE_AUDIO)) {
                        c = 3;
                        break;
                    }
                    break;
                case 100313435:
                    if (str.equals("image")) {
                        c = 0;
                        break;
                    }
                    break;
                case 112202875:
                    if (str.equals("video")) {
                        c = 2;
                        break;
                    }
                    break;
                case 861720859:
                    if (str.equals(FileSelectorUtil.FILE_SELECT_TYPE_DOCUMENT)) {
                        c = 1;
                        break;
                    }
                    break;
            }
            if (c == 0 ? !FileUtils.isBitmapFile(lowerCase) : !(c == 1 ? FileUtils.isDocumentFile(lowerCase) : c == 2 ? FileUtils.isVideoFile(lowerCase) : c != 3 || FileUtils.isAudioFile(lowerCase))) {
                z = false;
            }
            if (this.fileSuffixType.equals(FileSelectorUtil.FILE_SELECT_TYPE_ALL) || fileItem.getFileName().endsWith(this.fileSuffixType)) {
                return z;
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class ViewHolder {
        private CheckBox checkView;
        private IconFontTextView directoryIcon;
        private TextView fileChildNumView;
        private TextView fileChildUnitView;
        private TextView fileCreateTimeView;
        private ImageView fileIcon;
        private TextView filePath;
        private TextView fileSizeView;
        private View layout;

        private ViewHolder() {
        }
    }

    public void setOnFileSelectedListener(OnFileSelectedListener onFileSelectedListener) {
        this.fileSelectedListener = onFileSelectedListener;
    }

    public OnFileSelectedListener getFileSelectedListener() {
        return this.fileSelectedListener;
    }

    public void setFileFilter(FileFilter fileFilter) {
        this.fileFilter = fileFilter;
        updateCurrentDirectory();
    }

    public FileFilter getFileFilter() {
        return this.fileFilter;
    }

    public void setCurrentDirectory(File file) {
        if (file.isDirectory()) {
            updateCurrentDirectory(file);
        } else {
            updateCurrentDirectory(file.getParentFile());
        }
    }

    public void setSelectFilter(String str) {
        if (!IsStringUtil.isEmpty(str) && str.contains("/")) {
            String[] split = str.split("/");
            if (split.length >= 2) {
                this.fileSelectType = split[0];
                this.fileSuffixType = split[1];
            }
        }
        if (IsStringUtil.isEmpty(this.fileSelectType)) {
            this.fileSelectType = FileSelectorUtil.FILE_SELECT_TYPE_ALL;
        }
    }

    public File getCurrentDirectory() {
        return this.markFile;
    }

    public void setFileIconCreator(FileIconCreator fileIconCreator) {
        this.fileIconCreator = fileIconCreator;
        if (fileIconCreator == null) {
            this.fileIconCreator = new DefaultFileIconCreator(getContext());
        }
    }

    public FileIconCreator getFileIconCreator() {
        return this.fileIconCreator;
    }

    public void setTextColor(int i) {
        this.textColor = i;
        this.fileAdapter.notifyDataSetChanged();
    }

    public int getTextColor() {
        return this.textColor;
    }

    public void setTextSize(float f) {
        if (f > 0.0f) {
            this.textSize = f;
            this.fileAdapter.notifyDataSetChanged();
        }
    }

    public float getTextSize() {
        return this.textSize;
    }

    public void setIconSize(int i) {
        if (i > 0) {
            this.iconSize = i;
            this.fileAdapter.notifyDataSetChanged();
        }
    }

    public int getIconSize() {
        return this.iconSize;
    }

    public void setFileSortComparator(Comparator<FileItem> comparator) {
        this.comparator = comparator;
        if (comparator == null) {
            this.comparator = this.defaultComparator;
        }
        updateCurrentDirectory();
        this.fileAdapter.notifyDataSetChanged();
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class FileAscSortComparator implements Comparator<FileItem> {
        @Override // java.util.Comparator
        public int compare(FileItem fileItem, FileItem fileItem2) {
            if (fileItem.isBackFileItem() || fileItem2.isBackFileItem()) {
                return 1;
            }
            return fileItem.getFile().getName().compareToIgnoreCase(fileItem2.getFile().getName());
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class FileDesSortComparator implements Comparator<FileItem> {
        @Override // java.util.Comparator
        public int compare(FileItem fileItem, FileItem fileItem2) {
            if (fileItem.isBackFileItem() || fileItem2.isBackFileItem()) {
                return 1;
            }
            return fileItem2.getFile().getName().compareTo(fileItem.getFile().getName());
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class FolderFirstComparator implements Comparator<FileItem> {
        @Override // java.util.Comparator
        public int compare(FileItem fileItem, FileItem fileItem2) {
            if (fileItem.getFile() == null) {
                return -1;
            }
            if (fileItem2.getFile() == null) {
                return 1;
            }
            if (fileItem.getFile().isDirectory()) {
                if (fileItem2.getFile().isDirectory()) {
                    return fileItem.getFile().getName().compareTo(fileItem2.getFile().getName());
                }
                return -1;
            } else if (fileItem.getFile().isFile()) {
                if (fileItem2.getFile().isDirectory()) {
                    return 1;
                }
                return fileItem.getFile().getName().compareTo(fileItem2.getFile().getName());
            } else {
                return 0;
            }
        }
    }
}