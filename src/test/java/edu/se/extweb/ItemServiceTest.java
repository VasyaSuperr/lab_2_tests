package edu.se.extweb;

import edu.se.extweb.model.Item;
import edu.se.extweb.request.ItemCreateRequest;
import edu.se.extweb.service.ItemService;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


@SpringBootTest
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class ItemServiceTest {


    @Autowired
    private ItemService underTest;

    private List<Item> items = new ArrayList<>();

    @BeforeEach
    void setUp() {
        underTest.deleteAll();
        items = createTestItems(30);
        underTest.createAll(items);
    }

    @AfterEach
    void tearsDown() {
        // underTest.deleteAll(); // закоментовано для збереження тестових даних у базі після запуску
    }

    @Test
    void whenGetAllItemsListThenSizeIs30() {
        int size = underTest.getAll().size();
        assertEquals(30, size);
    }

    private List<Item> createTestItems(int count) {
        List<Item> items = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            items.add(new Item(
                    "Passenger " + i,
                    "CODE-" + i,
                    "Generated item description " + i
            ));
        }
        return items;
    }
}
