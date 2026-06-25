package com.example.chefhub;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;

public class AddRecipeActivity extends AppCompatActivity {

    private EditText etTitle, etIngredients, etSteps, etCookingTime;
    private Button btnSave, btnTakePhoto;
    private ImageView imgRecipe;

    private FirebaseFirestore db;
    private FirebaseStorage storage;
    private StorageReference storageRef;

    private Uri imageUri;

    private static final int CAMERA_REQUEST = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_recipe);

        db = FirebaseFirestore.getInstance();
        storage = FirebaseStorage.getInstance();
        storageRef = storage.getReference();

        etTitle = findViewById(R.id.etTitle);
        etIngredients = findViewById(R.id.etIngredients);
        etSteps = findViewById(R.id.etSteps);
        etCookingTime = findViewById(R.id.etCookingTime);

        imgRecipe = findViewById(R.id.imgRecipe);

        btnSave = findViewById(R.id.btnSave);
        btnTakePhoto = findViewById(R.id.btnTakePhoto);

        btnTakePhoto.setOnClickListener(v -> {

            Intent cameraIntent =
                    new Intent(MediaStore.ACTION_IMAGE_CAPTURE);

            startActivityForResult(cameraIntent, CAMERA_REQUEST);

        });

        btnSave.setOnClickListener(v -> {

            if (imageUri == null) {

                Toast.makeText(this,
                        "Please take a photo first",
                        Toast.LENGTH_SHORT).show();

                return;
            }

            uploadImageAndSaveRecipe();

        });
    }

    @Override
    protected void onActivityResult(int requestCode,
                                    int resultCode,
                                    @Nullable Intent data) {

        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == CAMERA_REQUEST
                && resultCode == RESULT_OK
                && data != null) {

            Bitmap photo =
                    (Bitmap) data.getExtras().get("data");

            imgRecipe.setImageBitmap(photo);

            imageUri = getImageUri(this, photo);

        }
    }

    private Uri getImageUri(Context context, Bitmap bitmap) {

        ByteArrayOutputStream bytes =
                new ByteArrayOutputStream();

        bitmap.compress(
                Bitmap.CompressFormat.JPEG,
                100,
                bytes);

        String path =
                MediaStore.Images.Media.insertImage(
                        context.getContentResolver(),
                        bitmap,
                        "RecipeImage",
                        null);

        return Uri.parse(path);
    }

    private void uploadImageAndSaveRecipe() {

        String imageName =
                System.currentTimeMillis() + ".jpg";

        StorageReference imageRef =
                storageRef.child("recipe_images/" + imageName);

        imageRef.putFile(imageUri)
                .addOnSuccessListener(taskSnapshot ->

                        imageRef.getDownloadUrl()
                                .addOnSuccessListener(uri ->

                                        saveRecipe(uri.toString())

                                )

                )
                .addOnFailureListener(e ->

                        Toast.makeText(this,
                                e.getMessage(),
                                Toast.LENGTH_SHORT).show()

                );

    }

    private void saveRecipe(String imageUrl) {

        String recipeId =
                db.collection("recipes")
                        .document()
                        .getId();

        HashMap<String, Object> recipe =
                new HashMap<>();

        recipe.put("recipeId", recipeId);
        recipe.put("title", etTitle.getText().toString());
        recipe.put("ingredients", etIngredients.getText().toString());
        recipe.put("steps", etSteps.getText().toString());
        recipe.put("cookingTime", etCookingTime.getText().toString());
        recipe.put("imageUrl", imageUrl);
        recipe.put("userId",
                FirebaseAuth.getInstance()
                        .getCurrentUser()
                        .getUid());

        db.collection("recipes")
                .document(recipeId)
                .set(recipe)
                .addOnSuccessListener(unused -> {

                    Toast.makeText(this,
                            "Recipe Added Successfully",
                            Toast.LENGTH_SHORT).show();

                    finish();

                })
                .addOnFailureListener(e ->

                        Toast.makeText(this,
                                e.getMessage(),
                                Toast.LENGTH_SHORT).show()

                );
    }
}