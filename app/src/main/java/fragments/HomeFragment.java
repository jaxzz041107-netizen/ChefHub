package fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.chefhub.R;
import com.example.chefhub.Recipe;
import com.example.chefhub.RecipeAdapter;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;

public class HomeFragment extends Fragment {

    private RecyclerView recyclerRecipes;
    private ArrayList<Recipe> recipeList;
    private RecipeAdapter adapter;
    private FirebaseFirestore db;

    public HomeFragment() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        return inflater.inflate(R.layout.fragment_home,
                container,
                false);
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);

        recyclerRecipes = view.findViewById(R.id.recyclerRecipes);

        recyclerRecipes.setLayoutManager(
                new LinearLayoutManager(getContext()));

        recipeList = new ArrayList<>();

        adapter = new RecipeAdapter(recipeList, getContext());

        recyclerRecipes.setAdapter(adapter);

        db = FirebaseFirestore.getInstance();

        loadRecipes();
    }

    private void loadRecipes() {

        db.collection("recipes")
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {

                    recipeList.clear();

                    for (var doc : queryDocumentSnapshots.getDocuments()) {

                        Recipe recipe = doc.toObject(Recipe.class);

                        if (recipe != null) {
                            recipeList.add(recipe);
                        }
                    }

                    adapter.notifyDataSetChanged();

                });
    }
}