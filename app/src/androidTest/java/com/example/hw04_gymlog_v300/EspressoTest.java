package com.example.hw04_gymlog_v300;


import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.matcher.ViewMatchers.withId;


import androidx.test.core.app.ActivityScenario;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class EspressoTest {
    @Test
    public void test() {
        ActivityScenario.launch(LoginActivity.class);
        onView(withId(R.id.userNameLoginEditText)).perform(typeText("admin1"), click());
        onView(withId(R.id.passwordLoginEditText)).perform(typeText("admin1"), click());
        onView(withId(R.id.loginButton)).perform(click());
    }
}
