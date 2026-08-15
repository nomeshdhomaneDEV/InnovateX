package com.nomesh.autoassist.ApiClass;

public class ApiConstants {
    // Base URL for the Spring Boot backend
    // 10.0.2.2 is used for Android emulator to access localhost
    public static final String BASE_URL = "http://10.0.2.2:8080/api";

    // Authentication Endpoints
    public static final String LOGIN_URL = BASE_URL + "/auth/login";
    public static final String REGISTER_URL = BASE_URL + "/auth/register";

    // Provider Endpoints
    public static final String NEARBY_PROVIDERS_URL = BASE_URL + "/providers/nearby";
    public static final String SMART_MATCH_URL = BASE_URL + "/matching";

    // Assistance Request Endpoints
    public static final String ASSISTANCE_URL = BASE_URL + "/assistance";
    public static final String ASSISTANCE_REQUEST = BASE_URL + "/assistance";
    public static final String REQUEST_HELP_URL = BASE_URL + "/assistance";
    public static final String TRACKING_URL = BASE_URL + "/assistance/";
    public static final String RATE_SERVICE_URL = BASE_URL + "/ratings";

    // User Profile Endpoints
    public static final String PROFILE_URL = BASE_URL + "/users";
    public static final String VEHICLES_URL = BASE_URL + "/vehicles";
    
    // Notifications and History
    public static final String NOTIFICATIONS_URL = BASE_URL + "/notifications";
    public static final String HISTORY_URL = BASE_URL + "/assistance/user";

    // Support
    public static final String SUPPORT_URL = BASE_URL + "/support";
}
