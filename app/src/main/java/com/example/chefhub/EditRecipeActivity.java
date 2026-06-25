package com.example.chefhub;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;

public class EditRecipeActivity
        extends AppCompatActivity {

    EditText etTitle,
            etIngredients,
            etSteps,
            etCookingTime;

    Button btnUpdate;

    String recipeId;

    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(
                R.layout.activity_edit_recipe);

        db = FirebaseFirestore.getInstance();

        recipeId =
                getIntent()
                        .getStringExtra(
                                "recipeId");

        etTitle =
                findViewById(R.id.etTitle);

        etIngredients =
                findViewById(
                        R.id.etIngredients);

        etSteps =
                findViewById(R.id.etSteps);

        etCookingTime =
                findViewById(
                        R.id.etCookingTime);

        btnUpdate =
                findViewById(R.id.btnUpdate);

        loadRecipe();

        btnUpdate.setOnClickListener(v -> {

            db.collection("recipes")
                    .document(recipeId)
                    .update(
                            "title",
                            etTitle.getText()
                                    .toString(),

                            "ingredients",
                            etIngredients.getText()
                                    .toString(),

                            "steps",
                            etSteps.getText()
                                    .toString(),

                            "cookingTime",
                            etCookingTime.getText()
                                    .toString()
                    )
                    .addOnSuccessListener(
                            unused -> {

                                Toast.makeText(
                                                this,
                                                "Recipe Updated",
                                                Toast.LENGTH_SHORT)
                                        .show();

                                finish();
                            });
        });
    }

    private void loadRecipe() {

        db.collection("recipes")
                .document(recipeId)
                .get()
                .addOnSuccessListener(document -> {

                    etTitle.setText(
                            document.getString(
                                    "title"));

                    etIngredients.setText(
                            document.getString(
                                    "ingredients"));

                    etSteps.setText(
                            document.getString(
                                    "steps"));

                    etCookingTime.setText(
                            document.getString(
                                    "cookingTime"));

                });
    }
}