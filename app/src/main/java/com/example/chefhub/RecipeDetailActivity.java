package com.example.chefhub;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;

public class RecipeDetailActivity
        extends AppCompatActivity {

    TextView txtTitle,
            txtIngredients,
            txtSteps,
            txtCookingTime;

    Button btnEdit,
            btnDelete;

    String recipeId;

    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(
                R.layout.activity_recipe_detail);

        db = FirebaseFirestore.getInstance();

        recipeId =
                getIntent().getStringExtra(
                        "recipeId");

        txtTitle =
                findViewById(R.id.txtTitle);

        txtIngredients =
                findViewById(R.id.txtIngredients);

        txtSteps =
                findViewById(R.id.txtSteps);

        txtCookingTime =
                findViewById(R.id.txtCookingTime);

        btnEdit =
                findViewById(R.id.btnEdit);

        btnDelete =
                findViewById(R.id.btnDelete);

        loadRecipe();

        btnEdit.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            this,
                            EditRecipeActivity.class);

            intent.putExtra(
                    "recipeId",
                    recipeId);

            startActivity(intent);

        });

        btnDelete.setOnClickListener(v -> {

            db.collection("recipes")
                    .document(recipeId)
                    .delete()
                    .addOnSuccessListener(unused -> {

                        Toast.makeText(
                                        this,
                                        "Recipe Deleted",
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

                    txtTitle.setText(
                            document.getString(
                                    "title"));

                    txtIngredients.setText(
                            "Ingredients:\n\n" +
                                    document.getString(
                                            "ingredients"));

                    txtSteps.setText(
                            "Steps:\n\n" +
                                    document.getString(
                                            "steps"));

                    txtCookingTime.setText(
                            "Cooking Time: " +
                                    document.getString(
                                            "cookingTime"));

                });
    }
}