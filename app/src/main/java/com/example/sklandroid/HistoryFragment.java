package com.example.sklandroid;

import android.os.Bundle;
import android.view.*;
import androidx.fragment.app.Fragment;

public class HistoryFragment extends Fragment {
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_history, container, false);
    }
}
