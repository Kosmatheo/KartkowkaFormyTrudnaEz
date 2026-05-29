package com.example.formkartkowka;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private RadioButton Matma , aplikacje , wf;
    private Spinner spinnerRodzaj;
    private CheckBox checkCzyLiczone;
    private EditText Waga , DataEditMies , DataEditDay;
    private Button Dodaj;
    private ListView ListView;
    private ArrayList<Wydarzenie> ListaWydarzen;
    private ArrayAdapter<Wydarzenie> adapt;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        ListView = findViewById(R.id.listview);
        ListaWydarzen = new ArrayList<>();
        adapt = new ArrayAdapter<Wydarzenie>(this , android.R.layout.simple_list_item_1 , ListaWydarzen);
        ListView.setAdapter(adapt);
        Matma = findViewById(R.id.matma);
        aplikacje = findViewById(R.id.apki);
        wf = findViewById(R.id.wf);
        spinnerRodzaj = findViewById(R.id.spinner);
        checkCzyLiczone = findViewById(R.id.checkBox);
        Waga = findViewById(R.id.waga);
        DataEditMies = findViewById(R.id.datamies);
        DataEditDay = findViewById(R.id.datadzien);
        Dodaj = findViewById(R.id.dodaj);

        Dodaj.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        int roznica = 0;

                        if(!ListaWydarzen.isEmpty()){
                            for(int i = 0 ; i < ListaWydarzen.size() ; i++){
                                if((ListaWydarzen.get(i).getDataDni().equals(DataEditDay.getText().toString()) && ListaWydarzen.get(i).getDataMies().equals(DataEditMies.getText().toString()))){
                                    //nie dodawaj
                                }
                                else{
                                    if(ListaWydarzen.get(i).getDataMies().equals(DataEditMies.getText().toString())){
                                        if(Integer.parseInt(ListaWydarzen.get(i).getDataDni()) > Integer.parseInt(DataEditDay.getText().toString())){
                                            roznica = Integer.parseInt(ListaWydarzen.get(i).getDataDni()) - Integer.parseInt(DataEditDay.getText().toString());
                                        }
                                        else{
                                            roznica = Integer.parseInt(DataEditDay.getText().toString()) - Integer.parseInt(ListaWydarzen.get(i).getDataDni());
                                        }
                                    }
                                    else if(Integer.parseInt( ListaWydarzen.get(i).getDataMies()) > Integer.parseInt(DataEditMies.getText().toString())){
                                        int czesc1 = Integer.parseInt( ListaWydarzen.get(i).getDataDni());
                                        int czesc2 = 30 - Integer.parseInt( DataEditDay.getText().toString());
                                        roznica = czesc1 + czesc2;

                                    }
                                    else{
                                        int czesc1 =  30 - Integer.parseInt( ListaWydarzen.get(i).getDataDni());
                                        int czesc2 = Integer.parseInt( DataEditDay.getText().toString());
                                        roznica = czesc1 + czesc2;
                                    }

                                }
                            }
                            if(roznica > 7 || !checkCzyLiczone.isChecked()){
                                Dodaj();
                            }
                        }
                        else{
                            Dodaj();
                        }

                        adapt.notifyDataSetChanged();
                    }
                }
        );
    }
    public void Dodaj(){
        String przedmiot;
        int waga = Integer.parseInt( Waga.getText().toString());
        if(Matma.isChecked()){
            przedmiot = "Matematyka";
        }
        else if(aplikacje.isChecked()){
            przedmiot = "Aplikacje internetowe";
        }
        else{
            przedmiot = "Wf";
        }
        ListaWydarzen.add( new Wydarzenie(przedmiot , spinnerRodzaj.getSelectedItem().toString() , checkCzyLiczone.isChecked() ,waga , DataEditDay.getText().toString() ,  DataEditMies.getText().toString()));
    }

}