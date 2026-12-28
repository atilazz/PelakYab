package com.blueprogrammer.pelakyab.adapter;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.RecyclerView;

import com.blueprogrammer.newfichear.DatabaseHelper;
import com.blueprogrammer.pelakyab.R;
import com.blueprogrammer.pelakyab.fragment.AddCarFrg;
import com.blueprogrammer.pelakyab.fragment.CarListFrg;
import com.blueprogrammer.pelakyab.fragment.KhalafiFrg1;
import com.blueprogrammer.pelakyab.fragment.NomreManfiFrg1;
import com.blueprogrammer.pelakyab.model.CarModel;
import com.blueprogrammer.utils.PelakyabConstants;
import com.blueprogrammer.utils.SharedHelper;

import java.util.List;

public class CarListAdapter extends RecyclerView.Adapter<CarListAdapter.ViewHolder> {

    private final List<CarModel> mValues;
    private final CarListFrg.OnListFragmentInteractionListener mListener;
    private final FragmentManager frgManager;
    private Context context;
    private Activity actio;



    public CarListAdapter(List<CarModel> items, CarListFrg.OnListFragmentInteractionListener listener, FragmentManager frgM, Activity act) {
        mValues = items;
        mListener = listener;
        frgManager = frgM;
        actio = act;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.car_layuot, parent, false);
        context = parent.getContext();
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(final ViewHolder holder, final int position) {
        holder.mItem = mValues.get(position);

        holder.cardtitle.setText(context.getResources().getString(R.string.hint_name)+" : "+ holder.mItem.getName());
        holder.cardtitle.setTag(holder.mItem.getId());
        holder.txtpelak.setText(holder.mItem.getPelak().replace("/", " "));

        holder.btncarDelete.setOnClickListener(v -> PelakyabConstants.showMessageOKCancel(v.getContext(), context.getString(R.string.youwantdeletethiscar),
                (dialog, which) -> {
                    DatabaseHelper db = new DatabaseHelper(v.getContext());
                    db.deleteCar(Integer.parseInt(holder.cardtitle.getTag().toString()));
                    mValues.remove(position);
                    notifyItemRemoved(position);
                    notifyItemRangeChanged(position, getItemCount() - position);
                }, (dialog, which) -> dialog.dismiss()));
        holder.btncarEdit.setOnClickListener(v -> {
            AddCarFrg fragment = new AddCarFrg();
            Bundle args = new Bundle();
            args.putString("type", "Edit");
            args.putSerializable("data", mValues.get(position));
            fragment.setArguments(args);
            FragmentTransaction transaction = frgManager.beginTransaction();
            transaction.setCustomAnimations(R.anim.push_up_in, R.anim.push_up_out);
            transaction.replace(R.id.frame_container, fragment, "Editcar");
            SharedHelper.setBackFragName(v.getContext(), "CarListFrg");
            actio.setTitle(R.string.addcar);
            transaction.commit();
        });
        holder.btngetnomre.setOnClickListener(v -> {
            NomreManfiFrg1 fragment = new NomreManfiFrg1();
            Bundle args = new Bundle();
            args.putString("nomre", mValues.get(position).getShGovahi());
            fragment.setArguments(args);
            FragmentTransaction transaction = frgManager.beginTransaction();
            transaction.setCustomAnimations(R.anim.push_up_in, R.anim.push_up_out);
            transaction.replace(R.id.frame_container, fragment, "CarlistManfi");
            SharedHelper.setBackFragName(v.getContext(), "NomreManfiFrg1");
            actio.setTitle(R.string.nomremanfi);
            transaction.commit();
        });
        holder.btngetkhalafi.setOnClickListener(v -> {
            KhalafiFrg1 fragment = new KhalafiFrg1();
            Bundle args = new Bundle();
            args.putString("khalafi", mValues.get(position).getShBarcode());
            fragment.setArguments(args);
            FragmentTransaction transaction = frgManager.beginTransaction();
            transaction.setCustomAnimations(R.anim.push_up_in, R.anim.push_up_out);
            transaction.replace(R.id.frame_container, fragment, "CarlistKhalafi");
            SharedHelper.setBackFragName(v.getContext(), "KhalafiFrg1");
            transaction.commit();
            actio.setTitle(R.string.khalafi);
        });
    }

    @Override
    public int getItemCount() {
        return mValues.size();
    }



    public class ViewHolder extends RecyclerView.ViewHolder {
        private CardView cardView;
        private ImageView carlogo;
        private TextView cardtitle;
        private Button btncarDelete;
        private Button btncarEdit;
        private TextView txtpelak;
        private Button btngetnomre;
        private Button btngetkhalafi;

        public CarModel mItem;

        public ViewHolder(View view) {
            super(view);
            initView(view);
            PelakyabConstants.overrideFonts(view, "fonts/vazir.ttf");
        }

        private void initView(View view) {
            cardView = view.findViewById(R.id.card_view);
            carlogo = view.findViewById(R.id.carlogo);
            cardtitle = view.findViewById(R.id.cardtitle);
            btncarDelete = view.findViewById(R.id.btncarDelete);
            btncarEdit = view.findViewById(R.id.btncarEdit);
            txtpelak = view.findViewById(R.id.txtpelak);
            btngetnomre = view.findViewById(R.id.btngetnomre);
            btngetkhalafi = view.findViewById(R.id.btngetkhalafi);
        }

    }
}
