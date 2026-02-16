package auca.ac.rw.restaurant.controller;

import auca.ac.rw.restaurant.model.MenuItem;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/menu")
public class MenuController {

    private List<MenuItem> menu = new ArrayList<>();


    public MenuController() {
        menu.add(new MenuItem(1L, "Spring Rolls", "Crispy veggie rolls", 5.0, "Appetizer", true));
        menu.add(new MenuItem(2L, "Caesar Salad", "Romaine with parmesan", 7.5, "Appetizer", true));
        menu.add(new MenuItem(3L, "Grilled Salmon", "With asparagus", 18.0, "Main Course", true));
        menu.add(new MenuItem(4L, "Steak Frites", "Ribeye with fries", 22.0, "Main Course", true));
        menu.add(new MenuItem(5L, "Mushroom Risotto", "Creamy arborio rice", 16.0, "Main Course", false));
        menu.add(new MenuItem(6L, "Cheesecake", "New York style", 6.0, "Dessert", true));
        menu.add(new MenuItem(7L, "Chocolate Cake", "Molten lava center", 8.0, "Dessert", true));
        menu.add(new MenuItem(8L, "Lemon Iced Tea", "House blend", 3.0, "Beverage", true));
    }


    @GetMapping
    public List<MenuItem> getAllMenu() {
        return menu;
    }


    @GetMapping("/{id}")
    public ResponseEntity<MenuItem> getItemById(@PathVariable Long id) {
        for (MenuItem item : menu) {
            if (item.getId().equals(id)) return new ResponseEntity<>(item, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }


    @GetMapping("/category/{category}")
    public List<MenuItem> getByCategory(@PathVariable String category) {
        List<MenuItem> results = new ArrayList<>();
        for (MenuItem item : menu) {
            if (item.getCategory().equalsIgnoreCase(category)) results.add(item);
        }
        return results;
    }


    @GetMapping("/available")
    public List<MenuItem> getAvailableItems(@RequestParam(defaultValue = "true") boolean available) {
        List<MenuItem> results = new ArrayList<>();
        for (MenuItem item : menu) {
            if (item.isAvailable() == available) results.add(item);
        }
        return results;
    }


    @GetMapping("/search")
    public List<MenuItem> searchByName(@RequestParam String name) {
        List<MenuItem> results = new ArrayList<>();
        for (MenuItem item : menu) {
            if (item.getName().toLowerCase().contains(name.toLowerCase())) results.add(item);
        }
        return results;
    }


    @PostMapping
    public ResponseEntity<MenuItem> addMenuItem(@RequestBody MenuItem item) {
        menu.add(item);
        return new ResponseEntity<>(item, HttpStatus.CREATED);
    }


    @PutMapping("/{id}/availability")
    public ResponseEntity<MenuItem> toggleAvailability(@PathVariable Long id) {
        for (MenuItem item : menu) {
            if (item.getId().equals(id)) {
                item.setAvailable(!item.isAvailable()); // Flip true to false
                return new ResponseEntity<>(item, HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Long id) {
        boolean removed = menu.removeIf(item -> item.getId().equals(id));
        return removed ? new ResponseEntity<>(HttpStatus.NO_CONTENT) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
