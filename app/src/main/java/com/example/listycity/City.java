package com.example.listycity;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable<City> {
    /**
     * The name of the city
     */
    private String city;
    
    /**
     * The name of the province
     */
    private String province;

    /**
     * Constructor for City
     * @param city
     *        The name of the city
     * @param province
     *        The name of the province
     */
    City(String city, String province){
        this.city = city;
        this.province = province;
    }

    /**
     * Gets the city name
     * @return
     *        Returns the city name
     */
    String getCityName(){
        return this.city;
    }

    /**
     * Gets the province name
     * @return
     *        Returns the province name
     */
    String getProvinceName(){
        return this.province;
    }

    /**
     * Compares this city with another city based on city name
     * @param o
     *        The object to be compared
     * @return
     *        A negative integer, zero, or a positive integer as this city
     *        is less than, equal to, or greater than the specified city
     */
    @Override
    public int compareTo(City o) {
        return this.city.compareTo(o.getCityName());
    }

    /**
     * Checks if two cities are equal based on city name and province name
     * @param o
     *        The object to compare with
     * @return
     *        True if the cities are equal, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        City city1 = (City) o;
        return city.equals(city1.city) && province.equals(city1.province);
    }

    /**
     * Generates hash code for the city
     * @return
     *        Hash code based on city name and province name
     */
    @Override
    public int hashCode() {
        int result = city.hashCode();
        result = 31 * result + province.hashCode();
        return result;
    }
}
