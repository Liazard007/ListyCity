package com.example.listycity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This is a class that keeps track of a list of city objects
 */
public class CityList {
    private List<City> cities = new ArrayList<>();
    /**
     * This adds a city to the list if the city does not exist
     * @param city
     * This is a candidate city to add
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }
    /**
     * This returns a sorted list of cities
     * @return
     * Return the sorted list
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     * This checks if a city exists in the list
     * @param city
     * This is the city we are checking for
     * @return
     * Returns true if the city exists
     */
    public boolean hasCity(City city) {
        return this.getCities().contains(city);
    }

    /**
     * This adds a city to the list if the city does not exist
     * @param city
     * This is the city to remove
     * @return
     * returns an exception if the city doesn't exist, otherwise returns null
     * @throws Exception
     * throws an exception if the city is not in the list
     */
    public Exception removeCity(City city) throws Exception {
        for(int i = 0;i < this.cities.size();i++) {
            if(this.cities.get(i).getCityName() == city.getCityName() && this.cities.get(i).getProvinceName() == city.getProvinceName()) {
                this.cities.remove(i);
                return null;
            }
        }

        throw new Exception("City does not exist");
    }

    /**
     * This gets the amount of cities in the city list
     * @return
     * returns the amount of cities
     */
    public int getCityCounty() {
        return this.cities.size();
    }
}