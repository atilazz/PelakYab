package com.blueprogrammer.pelakyab;

import android.content.Context;
import android.graphics.PointF;
import android.util.AttributeSet;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;


public class RtlLinearLayoutManager extends LinearLayoutManager {

	public RtlLinearLayoutManager(Context context) {
        super(context);
    }

    public RtlLinearLayoutManager(Context context, int orientation, boolean reverseLayout) {
        super(context, orientation, reverseLayout);
    }

    public RtlLinearLayoutManager(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }

    @Override
    protected boolean isLayoutRTL(){
        return true;
    }
    @Override
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state,
                                       int position) {
        RecyclerView.SmoothScroller smoothScroller = new TopSnappedSmoothScroller(recyclerView.getContext());
        smoothScroller.setTargetPosition(position);
        startSmoothScroll(smoothScroller);
    }
    
    class TopSnappedSmoothScroller extends LinearSmoothScroller {
	    public TopSnappedSmoothScroller(Context context) {
	        super(context);
	
	    }
	
	    @Override
	    public PointF computeScrollVectorForPosition(int targetPosition) {
	        return RtlLinearLayoutManager.this
	                .computeScrollVectorForPosition(targetPosition);
	    }
	
	    @Override
	    protected int getVerticalSnapPreference() {
	        return SNAP_TO_START;
	    }
	}

    
}
	