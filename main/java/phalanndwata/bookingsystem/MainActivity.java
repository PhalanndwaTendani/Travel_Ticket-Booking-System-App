package phalanndwata.bookingsystem;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends Activity
{
    private Button btnBooking;
    private RadioGroup rgTrip;
    private EditText txtDepartFrom;
    private EditText txtReturnFrom;
    private EditText txtDepartDate;
    private EditText txtReturnDate;
    private EditText txtDepartTime;
    private EditText txtReturnTime;
    private EditText txtNumOfAdults;
    private EditText txtNumOfChildren;
    private EditText txtNumOfInfants;
    private boolean isReturnTrip=true;
    String strTripInfo;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnBooking=findViewById(R.id.btnBooking);

        rgTrip =findViewById(R.id.rgTrip);

        txtDepartFrom=findViewById(R.id.txtDepartFrom);
        txtReturnFrom=findViewById(R.id.txtReturnFrom);

        txtDepartDate=findViewById(R.id.txtDepartDate);
        txtReturnDate=findViewById(R.id.ReturnDate);

        txtDepartTime=findViewById(R.id.txtDepartTime);
        txtReturnTime=findViewById(R.id.txtReturnTime);

        txtNumOfAdults=findViewById(R.id.txtNumOfAdults);
        txtNumOfChildren=findViewById(R.id.txtNumOfChildren);
        txtNumOfInfants=findViewById(R.id.txtNumOfInfants);

        rgTrip.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener()
        {
            @Override
            public void onCheckedChanged(RadioGroup radioGroup, int i)
            {
                RadioButton radReturnTrip=findViewById(R.id.radReturnTrip);
                RadioButton radOneWay=findViewById(R.id.radOneWay);

                LinearLayout llReturnTexts=findViewById(R.id.llReturnTexts);
                LinearLayout llReturnLables=findViewById(R.id.lblReturnLables);

                if(radReturnTrip.isChecked())
                {
                    llReturnLables.setVisibility(View.VISIBLE);
                    llReturnTexts.setVisibility(View.VISIBLE);
                }
                else
                {
                    llReturnLables.setVisibility(View.GONE);
                    llReturnTexts.setVisibility(View.GONE);
                    isReturnTrip=false;
                }
            }
        });

        btnBooking.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View view)
            {
                String sDepartFrom=txtDepartFrom.getText().toString();
                String sDepartDate=txtDepartDate.getText().toString();
                String sDepartTime=txtDepartTime.getText().toString();

                String sReturnFrom=txtReturnFrom.getText().toString();
                String sReturnDate=txtReturnDate.getText().toString();
                String sReturnTime=txtReturnTime.getText().toString();

                String sAdults=txtNumOfAdults.getText().toString();
                String sChildren=txtNumOfChildren.getText().toString();
                String sInfants=txtNumOfInfants.getText().toString();

                if(isReturnTrip)
                {
                    if ((!sDepartFrom.isEmpty()) && (!sDepartDate.isEmpty()) && (!sDepartTime.isEmpty()) && (
                            !sReturnFrom.isEmpty()) && (!sReturnDate.isEmpty()) && (!sReturnTime.isEmpty()))
                    {
                        String sReturnTrip = "true";
                        strTripInfo = "Return trip departing from " + sDepartFrom + " On " + sDepartDate +
                                " at " + sDepartTime + " returning from " + sReturnFrom + " on " + sReturnDate +
                                " at " + sReturnTime;

                        Intent data1 = new Intent("phalanndwata.bookingsystem.TransportationActivity");
                        data1.putExtra("ReturnTrip", sReturnTrip);
                        data1.putExtra("TripInfo", strTripInfo);
                        data1.putExtra("NoOfAdults", sAdults);
                        data1.putExtra("NoOfChildren", sChildren);
                        data1.putExtra("NoOfInfants", sInfants);
                        startActivity(data1);
                    }
                    else
                    {
                        Toast.makeText(getApplicationContext(), "Please fill all the spaces", Toast.LENGTH_LONG).show();
                    }
                }
                else
                {
                    if((!sDepartFrom.isEmpty())&&(!sDepartDate.isEmpty())&&(!sDepartTime.isEmpty()))
                    {
                        strTripInfo="One way trip departing from " +sDepartFrom+" on " +sDepartDate +" at "
                            +sDepartTime;

                        Intent data2=new Intent("phalanndwata.bookingsystem.TransportationActivity");
                        data2.putExtra("TripInfo",strTripInfo);
                        data2.putExtra("NoOfAdults",sAdults);
                        data2.putExtra("NoOfChildren",sChildren);
                        data2.putExtra("NoOfInfants",sInfants);
                        startActivity(data2);
                    }
                    else
                    {
                     Toast.makeText(getApplicationContext(),"Please fill in all the spaces",Toast.LENGTH_LONG).show();
                    }
                }

            }
        });
    }
}