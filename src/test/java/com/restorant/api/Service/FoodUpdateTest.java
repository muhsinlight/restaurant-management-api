package com.restorant.api.Service;

import com.restorant.api.Controller.FoodController;
import com.restorant.api.Model.Food;
import com.restorant.api.Repository.FoodRepository;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class FoodUpdateTest {
    private final FoodRepository repository = mock(FoodRepository.class);
    private final FoodController controller = new FoodController(new FoodServiceImpl(repository));

    @Test
    void updatesThePathIdAndReturnsTheSavedFood() {
        Food existing = new Food(7, "Soup", 50, "Hot", "Starter");
        Food request = new Food(99, "Tomato soup", 60, null, null);
        when(repository.findById(7)).thenReturn(Optional.of(existing));
        when(repository.save(existing)).thenReturn(existing);

        var response = controller.updateFood(7, request);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertSame(existing, response.getBody().getData());
        assertEquals(7, existing.getId());
        assertEquals("Tomato soup", existing.getName());
        assertEquals(60, existing.getPrice());
        verify(repository, never()).findById(99);
    }

    @Test
    void returnsNotFoundWithoutSavingWhenThePathIdDoesNotExist() {
        when(repository.findById(8)).thenReturn(Optional.empty());

        var response = controller.updateFood(8, new Food());

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        verify(repository, never()).save(any(Food.class));
    }
}
