package com.example.hw04_gymlog_v300;


import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.Espresso.openActionBarOverflowOrOptionsMenu;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import android.content.Context;

import androidx.test.core.app.ActivityScenario;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class espressoTest {
    @Test
    public void test() {
        ActivityScenario.launch(LoginActivity.class);

        onView(withId(R.id.userNameLoginEditText)).perform(replaceText("admin1"), closeSoftKeyboard());
        onView(withId(R.id.passwordLoginEditText)).perform(replaceText("admin1"), closeSoftKeyboard());
        onView(withId(R.id.loginButton)).perform(click());

        onView(withId(R.id.exerciseInputEditText)).perform(replaceText("Bench"), closeSoftKeyboard());
        onView(withId(R.id.weightInputEditText)).perform(replaceText("135"), closeSoftKeyboard());
        onView(withId(R.id.repInputEditText)).perform(replaceText("8"), closeSoftKeyboard());
        onView(withId(R.id.logButton)).perform(click());

        onView(withText("Bench")).check(matches(isDisplayed()));

        Context context = ApplicationProvider.getApplicationContext();
        openActionBarOverflowOrOptionsMenu(context);
        onView(withText("admin1")).perform(click());
        onView(withText("Logout?")).perform(click());

        onView(withId(R.id.userNameLoginEditText)).perform(replaceText("admin1"), closeSoftKeyboard());
        onView(withId(R.id.passwordLoginEditText)).perform(replaceText("admin1"), closeSoftKeyboard());
        onView(withId(R.id.loginButton)).perform(click());

        onView(withText("Bench")).check(matches(isDisplayed()));
    }
}
