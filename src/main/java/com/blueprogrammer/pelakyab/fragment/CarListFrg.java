package com.blueprogrammer.pelakyab.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.blueprogrammer.newfichear.DatabaseHelper;
import com.blueprogrammer.pelakyab.R;
import com.blueprogrammer.pelakyab.adapter.CarListAdapter;
import com.blueprogrammer.pelakyab.model.CarModel;
import com.blueprogrammer.utils.SharedHelper;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

/**
 * A fragment representing a list of Items.
 * <p/>
 * Activities containing this fragment MUST implement the {@link OnListFragmentInteractionListener}
 * interface.
 */
public class CarListFrg extends Fragment {


  // TODO: Customize parameter argument names
  private static final String ARG_COLUMN_COUNT = "column-count";
  // TODO: Customize parameters
  private int mColumnCount = 1;
  private OnListFragmentInteractionListener mListener;
  private RecyclerView recyclerView;
  private ScrollView relEmpty;
  private FloatingActionButton fab, fabs;

  /**
   * Mandatory empty constructor for the fragment manager to instantiate the
   * fragment (e.g. upon screen orientation changes).
   */
  public CarListFrg() {
  }

  // TODO: Customize parameter initialization
  @SuppressWarnings("unused")
  public static CarListFrg newInstance(int columnCount) {
    CarListFrg fragment = new CarListFrg();
    Bundle args = new Bundle();
    args.putInt(ARG_COLUMN_COUNT, columnCount);
    fragment.setArguments(args);
    return fragment;
  }

  @Override
  public void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);

       /* if (getArguments() != null) {
            mColumnCount = getArguments().getInt(ARG_COLUMN_COUNT);
        }*/
  }

  @Override
  public View onCreateView(LayoutInflater inflater, ViewGroup container,
                           Bundle savedInstanceState) {
    View view = inflater.inflate(R.layout.carlist_items, container, false);
    initView(view);

    DatabaseHelper db = new DatabaseHelper(getContext());
    Context context = view.getContext();
    recyclerView.setLayoutManager(new LinearLayoutManager(context));
    FragmentManager fragmentManager = getActivity().getSupportFragmentManager();
    List<CarModel> allCarModel = db.getAllCars();
    if (allCarModel.isEmpty()) {
      recyclerView.setVisibility(View.GONE);
      relEmpty.setVisibility(View.VISIBLE);
    }
    else {
      recyclerView.setVisibility(View.VISIBLE);
      relEmpty.setVisibility(View.GONE);
    }
    final CarListAdapter adapter = new CarListAdapter(allCarModel, mListener, fragmentManager, getActivity());
    recyclerView.setAdapter(adapter);
    adapter.registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() {
      @Override
      public void onChanged() {
        super.onChanged();
        checkEmpty();
      }

      @Override
      public void onItemRangeInserted(int positionStart, int itemCount) {
        super.onItemRangeInserted(positionStart, itemCount);
        checkEmpty();
      }

      @Override
      public void onItemRangeRemoved(int positionStart, int itemCount) {
        super.onItemRangeRemoved(positionStart, itemCount);
        checkEmpty();
      }

      void checkEmpty() {
        relEmpty.setVisibility(adapter.getItemCount() == 0 ? View.VISIBLE : View.GONE);
      }
    });
        /*fabAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FragmentManager fragmentManager = getActivity().getSupportFragmentManager();
                AddCarFrg fragment = new AddCarFrg();
                FragmentTransaction transaction = fragmentManager.beginTransaction();
                transaction.setCustomAnimations(R.anim.push_up_in, R.anim.push_up_out);
                transaction.replace(R.id.frame_container, fragment, "AddCarFrg");
                transaction.commit();
            }
        });*/
    recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
      @Override
      public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
        super.onScrolled(recyclerView, dx, dy);
        if (dy > 0 && fabs.getVisibility() == View.VISIBLE) {
          fabs.hide();
        } else if (dy < 0 && fabs.getVisibility() != View.VISIBLE) {
          fabs.show();
        }
      }
    });

    fabs.setOnClickListener(new View.OnClickListener() {
      @Override
      public void onClick(View v) {
        FragmentManager fragmentManager = getActivity().getSupportFragmentManager();
        AddCarFrg fragment = new AddCarFrg();
        FragmentTransaction transaction = fragmentManager.beginTransaction();
        transaction.setCustomAnimations(R.anim.push_up_in, R.anim.push_up_out);
        transaction.replace(R.id.frame_container, fragment, "AddCarFrg");
        SharedHelper.setBackFragName(requireContext(), "CarListFrg");
        getActivity().setTitle(R.string.addcar);
        transaction.commit();
      }
    });

    return view;
  }


  @Override
  public void onAttach(Context context) {
    super.onAttach(context);
        /*if (context instanceof OnListFragmentInteractionListener) {
            mListener = (OnListFragmentInteractionListener) context;
        } else {
            throw new RuntimeException(context.toString()
                    + " must implement OnListFragmentInteractionListener");
        }*/
  }

  @Override
  public void onDetach() {
    super.onDetach();
    mListener = null;
  }

  private void initView(View view) {
    recyclerView = view.findViewById(R.id.list);
    relEmpty = view.findViewById(R.id.rel_empty);
    //fabAdd = view.findViewById(R.id.fabAdd);
    fabs = view.findViewById(R.id.fabs);
  }

  /**
   * This interface must be implemented by activities that contain this
   * fragment to allow an interaction in this fragment to be communicated
   * to the activity and potentially other fragments contained in that
   * activity.
   * <p/>
   * See the Android Training lesson <a href=
   * "http://developer.android.com/training/basics/fragments/communicating.html"
   * >Communicating with Other Fragments</a> for more information.
   */
  public interface OnListFragmentInteractionListener {
    // TODO: Update argument type and name
    void onListFragmentInteraction(CarModel item);
  }
}
