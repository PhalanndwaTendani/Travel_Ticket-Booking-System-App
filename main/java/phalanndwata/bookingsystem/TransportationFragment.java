package phalanndwata.bookingsystem;

import android.app.Fragment;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;


public class TransportationFragment extends Fragment
{
    private Button btnCalculatePrice;
    private TextView lblPriceInfo;
    private RadioGroup rgTravelChoice;
    private RadioButton radTravelChoice;
    private String sReturnTrip;
    private String sNoOfAdults;
    private String sNoOfChildren;
    private String sNoOfInfants;
    private int iNoOfAdults;
    private int iNoOfChildren;
    private int iNoOfInfants;
    private int iBusFare=600;
    private int iPlaneFare=800;
    private boolean isReturnTrip;


    @Override
    public View onCreateView(LayoutInflater inflater,ViewGroup container, Bundle savedInstanceState)
    {
        return inflater.inflate(R.layout.fragment_transportation,container,false);
    }

    @Override
    public void onStart()
    {
        super.onStart();

        btnCalculatePrice=getActivity().findViewById(R.id.btnTicketPrice);
        rgTravelChoice=getActivity().findViewById(R.id.rgTravelChoice);
        lblPriceInfo=getActivity().findViewById(R.id.lblPriceInfo);

        sReturnTrip= getArguments().getString("ReturnTrip","true");
        sNoOfAdults= getArguments().getString("NoOfAdults","0");
        sNoOfChildren= getArguments().getString("NoOfChildren","0");
        sNoOfInfants=getArguments().getString("NoOfInfants","0");

        iNoOfAdults=Integer.parseInt(sNoOfAdults);
        iNoOfChildren=Integer.parseInt(sNoOfChildren);
        iNoOfInfants=Integer.parseInt(sNoOfInfants);

        btnCalculatePrice.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View view)
            {
                int iSelectedTransportation=rgTravelChoice.getCheckedRadioButtonId();
                radTravelChoice =getActivity().findViewById(iSelectedTransportation);
                String sTransportChoice=radTravelChoice.getText().toString();

                if(sReturnTrip.equals("true"))
                {
                    if(sTransportChoice.equals("Bus"))
                    {
                        int iTotalBusPrice=2*(iBusFare *iNoOfAdults+(iBusFare-(iNoOfChildren*(iBusFare/100*10))));
                        int iTotalNoOfPpl=iNoOfAdults+iNoOfChildren+iNoOfInfants;

                        lblPriceInfo.setText(radTravelChoice.getText() + " ticket price R" + iTotalBusPrice + " for " + iTotalNoOfPpl
                            + " passengers, including " + iNoOfAdults + " adult(s), " + iNoOfChildren + " children and " + iNoOfInfants
                            + " infants.");
                    }
                    else {
                        int iTotalPlanePrice = 2 * (iPlaneFare * iNoOfAdults +
                                (iPlaneFare - (iNoOfChildren * (iPlaneFare / 100 * 10))));
                        int iTotalNoOfPpl = iNoOfAdults + iNoOfChildren +
                                iNoOfInfants;
                        lblPriceInfo.setText(radTravelChoice.getText() + " ticket price R" + iTotalPlanePrice + " for " + iTotalNoOfPpl
                                + " passengers, including " + iNoOfAdults + " adult(s), " + iNoOfChildren + " children and " + iNoOfInfants
                                + " infants.");
                    }
                }
                else
                {
                    if (sTransportChoice.equals("Bus")) {
                        int iTotalBusPrice = iBusFare * iNoOfAdults + (iBusFare -
                                (iNoOfChildren * (iBusFare / 100 * 10)));
                        int iTotalNoOfPpl = iNoOfAdults + iNoOfChildren +
                                iNoOfInfants;
                        lblPriceInfo.setText(radTravelChoice.getText() + " ticket price R" + iTotalBusPrice + " for " + iTotalNoOfPpl
                                + " passengers, including " + iNoOfAdults + " adult(s), " + iNoOfChildren + " children and " + iNoOfInfants
                                + " infants.");
                    } else {
                        int iTotalPlanePrice = iPlaneFare * iNoOfAdults +
                                (iPlaneFare - (iNoOfChildren * (iPlaneFare / 100 * 10)));
                        int iTotalNoOfPpl = iNoOfAdults + iNoOfChildren +
                                iNoOfInfants;
                        lblPriceInfo.setText(radTravelChoice.getText() + " ticket price R" + iTotalPlanePrice + " for " + iTotalNoOfPpl
                                + " passengers, including " + iNoOfAdults + " adult(s), " + iNoOfChildren + " children and " + iNoOfInfants
                                + " infants.");
                    }
                }
            }
        });
    }
}
