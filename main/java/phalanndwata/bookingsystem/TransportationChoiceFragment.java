package phalanndwata.bookingsystem;

import android.app.Fragment;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class TransportationChoiceFragment extends Fragment
{
    private String sTripInfo;
    @Override
    public View onCreateView(LayoutInflater inflater,ViewGroup container, Bundle savedInstanceState)
    {
        return inflater.inflate(R.layout.fragment_transportation_choice,container,false);
    }

    @Override
    public void onStart()
    {
        super.onStart();
        RadioGroup rgTravelChoice=getActivity().findViewById(R.id.rgTravelChoice);
        rgTravelChoice.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener()
        {
            @Override
            public void onCheckedChanged(RadioGroup radioGroup, int i)
            {
                RadioButton rad1=getActivity().findViewById(R.id.rad1);
                ImageView imgvTransportation =getActivity().findViewById(R.id.imgvTransportation);
                if(rad1.isChecked())
                {
                    imgvTransportation.setImageResource(R.mipmap.travel_bus);
                }
                else
                {
                    imgvTransportation.setImageResource(R.mipmap.travel_plane);
                }
            }
        });
        sTripInfo=getArguments().getString("TripInfo");
        TextView lblTripInfo=getActivity().findViewById(R.id.lblTicketInfo);
        lblTripInfo.setText(sTripInfo);

    }
}
