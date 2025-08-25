package phalanndwata.bookingsystem;

import android.app.Activity;
import android.app.FragmentManager;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class TransportationActivity extends Activity
{
    String sTripInfo;
    String sAdults;
    String sChildren;
    String sInfants;
    String sReturnTrip;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_transportation);

        sTripInfo=getIntent().getStringExtra("TripInfo");
        sAdults=getIntent().getStringExtra("NoOfAdults");
        sChildren=getIntent().getStringExtra("NoOfChildren");
        sInfants =getIntent().getStringExtra("NoOfInfants");
        sReturnTrip=getIntent().getStringExtra("ReturnTrip");

        Bundle IntentData=new Bundle();
        IntentData.putString("ReturnTrip",sReturnTrip);
        IntentData.putString("TripInfo",sTripInfo);
        IntentData.putString("NoOfAdults",sAdults);
        IntentData.putString("NoOfChildren",sChildren);
        IntentData.putString("NoOfInfants",sInfants);

        TransportationChoiceFragment tcFrag=new TransportationChoiceFragment();
        TransportationFragment tFrag=new TransportationFragment();

        tcFrag.setArguments(IntentData);
        tFrag.setArguments(IntentData);

        FragmentManager manager =getFragmentManager();
        manager.beginTransaction().replace(R.id.llTransportationChoice,tcFrag).commit();
        manager.beginTransaction().replace(R.id.llTransportation,tFrag).commit();

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.transportation_activity), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

    }
}
