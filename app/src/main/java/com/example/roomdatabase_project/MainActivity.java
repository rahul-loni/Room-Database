package com.example.roomdatabase_project;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MainActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        EditText txt_name=findViewById(R.id.editName);
        EditText txt_age=findViewById(R.id.editAge);
        Button btn=findViewById(R.id.btnAdd);

        RecyclerView recyclerView=findViewById(R.id.recyclerView);

        //Click Button and save items in Database

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = txt_name.getText().toString();
                String ageStr = txt_age.getText().toString();

                if (!name.isEmpty() && !ageStr.isEmpty()) {
                    int age = Integer.parseInt(ageStr);
                    Entity entity = new Entity(name, age);
                    EntityDao.insert(entity);

//                    List<User> updatedList = userDao.getAllUsers();
//                    adapter.setUsers(updatedList);
                    txt_name.setText("");
                    txt_age.setText("");
                }
            }

        });
    }
}