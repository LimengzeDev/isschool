package com.monitor.utils;

import android.app.Fragment;
import android.os.Bundle;

public class StatedFragment extends Fragment {
    public final int MESSAGE_NOT_VIP_STOP = 2000;
    public final int MESSAGE_REFRESH_PLAY_RIGHT = 2001;
    Bundle savedState;

    protected void onFirstTimeLaunched() {
    }

    protected void onRestoreState(Bundle bundle) {
    }

    protected void onSaveState(Bundle bundle) {
    }

    public StatedFragment() {
        setArguments(new Bundle());
    }

    public static StatedFragment newInstance(Bundle bundle) {
        StatedFragment statedFragment = new StatedFragment();
        statedFragment.setArguments(bundle);
        return statedFragment;
    }

    @Override // android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (restoreStateFromArguments()) {
            return;
        }
        onFirstTimeLaunched();
    }

    @Override // android.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        saveStateToArguments();
    }

    @Override // android.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        saveStateToArguments();
    }

    private void saveStateToArguments() {
        Bundle arguments;
        if (getView() != null) {
            this.savedState = saveState();
        }
        if (this.savedState == null || (arguments = getArguments()) == null) {
            return;
        }
        arguments.putBundle("internalSavedViewState8954201239547", this.savedState);
    }

    private boolean restoreStateFromArguments() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.savedState = arguments.getBundle("internalSavedViewState8954201239547");
        }
        if (this.savedState != null) {
            restoreState();
            return true;
        }
        return false;
    }

    private void restoreState() {
        Bundle bundle = this.savedState;
        if (bundle != null) {
            onRestoreState(bundle);
        }
    }

    private Bundle saveState() {
        Bundle bundle = new Bundle();
        onSaveState(bundle);
        return bundle;
    }
}