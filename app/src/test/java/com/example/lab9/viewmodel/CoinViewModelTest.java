package com.example.lab9.viewmodel;

import static org.junit.Assert.assertNotNull;
import static org.mockito.Mockito.mock;

import android.app.Application;
import androidx.arch.core.executor.testing.InstantTaskExecutorRule;

import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TestRule;

public class CoinViewModelTest {

    @Rule
    public TestRule instantTaskExecutorRule = new InstantTaskExecutorRule();

    private CoinViewModel viewModel;

    @Before
    public void setup() {
        // Создаем мок приложения
        Application application = mock(Application.class);
        viewModel = new CoinViewModel(application);
    }

    @Test
    public void testGetCoinsLiveData() {
        // Проверяем, что метод возвращает объект LiveData (не null)
        assertNotNull(viewModel.getAllCoins());
    }
}