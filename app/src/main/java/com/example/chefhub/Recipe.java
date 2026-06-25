package com.example.chefhub;

public class Recipe {

    private String recipeId;
    private String userId;
    private String title;
    private String ingredients;
    private String steps;
    private String cookingTime;
    private String imageUrl;
    private String audioUrl;

    // Empty constructor required for Firestore
    public Recipe() {
    }

    // Full constructor
    public Recipe(String recipeId,
                  String userId,
                  String title,
                  String ingredients,
                  String steps,
                  String cookingTime,
                  String imageUrl,
                  String audioUrl) {

        this.recipeId = recipeId;
        this.userId = userId;
        this.title = title;
        this.ingredients = ingredients;
        this.steps = steps;
        this.cookingTime = cookingTime;
        this.imageUrl = imageUrl;
        this.audioUrl = audioUrl;
    }

    // Getters

    public String getRecipeId() {
        return recipeId;
    }

    public String getUserId() {
        return userId;
    }

    public String getTitle() {
        return title;
    }

    public String getIngredients() {
        return ingredients;
    }

    public String getSteps() {
        return steps;
    }

    public String getCookingTime() {
        return cookingTime;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public String getAudioUrl() {
        return audioUrl;
    }

    // Setters

    public void setRecipeId(String recipeId) {
        this.recipeId = recipeId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setIngredients(String ingredients) {
        this.ingredients = ingredients;
    }

    public void setSteps(String steps) {
        this.steps = steps;
    }

    public void setCookingTime(String cookingTime) {
        this.cookingTime = cookingTime;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public void setAudioUrl(String audioUrl) {
        this.audioUrl = audioUrl;
    }
}
