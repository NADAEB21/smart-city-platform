package com.smartcity.city_utility_service;

public final class UtilityConstants {
    // The Single Source of Truth for the Namespace
    public static final String NAMESPACE_URI = "http://smartcity.com/utility/schemas";

    // Private constructor to prevent instantiation (Standard Utility Class pattern)
    private UtilityConstants() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

}
