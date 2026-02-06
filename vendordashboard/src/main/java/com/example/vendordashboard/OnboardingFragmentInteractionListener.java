package com.example.vendordashboard;

public interface OnboardingFragmentInteractionListener {
    void goToNextPage();
    void goToPreviousPage();
    void skipToPage(int pageIndex);
    void completeOnboarding();

}

