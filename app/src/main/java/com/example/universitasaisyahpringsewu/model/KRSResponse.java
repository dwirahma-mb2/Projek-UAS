package com.example.universitasaisyahpringsewu.model;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class KRSResponse {

    @SerializedName("error")
    private boolean error;

    @SerializedName("data")
    private List<KRS> data;

    public boolean isError() {
        return error;
    }

    public List<KRS> getData() {
        return data;
    }
}