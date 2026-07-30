package com.Restaurant.online_Restaurant.Model;


public class CategoryDTO {


    private String category;

    private String imageUrl;



    public CategoryDTO(
            String category,
            String imageUrl
    ){

        this.category = category;
        this.imageUrl = imageUrl;

    }



    public String getCategory(){

        return category;

    }



    public String getImageUrl(){

        return imageUrl;

    }


}