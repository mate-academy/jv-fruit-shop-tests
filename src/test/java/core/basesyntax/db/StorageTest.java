
package core.basesyntax.db;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Map;
import org.junit.jupiter.api.Test;

class StorageTest {

    @Test
    void put_validFruit_shouldSaveQuantity() {
        Storage.put("testStorageApple", 100);

        assertEquals(100, Storage.get("testStorageApple"));
    }

    @Test
    void put_existingFruit_shouldUpdateQuantity() {
        Storage.put("testStorageBanana", 50);

        Storage.put("testStorageBanana", 80);

        assertEquals(80, Storage.get("testStorageBanana"));
    }

    @Test
    void put_zeroQuantity_shouldSaveZero() {
        Storage.put("testStorageOrange", 0);

        assertEquals(0, Storage.get("testStorageOrange"));
    }

    @Test
    void put_nullFruit_shouldThrowException() {
        assertThrows(
                IllegalArgumentException.class,
                () -> Storage.put(null, 10)
        );
    }

    @Test
    void put_blankFruit_shouldThrowException() {
        assertThrows(
                IllegalArgumentException.class,
                () -> Storage.put(" ", 10)
        );
    }

    @Test
    void put_negativeQuantity_shouldThrowException() {
        assertThrows(
                IllegalArgumentException.class,
                () -> Storage.put("testStoragePear", -10)
        );
    }

    @Test
    void get_existingFruit_shouldReturnQuantity() {
        Storage.put("testStorageGrape", 25);

        assertEquals(25, Storage.get("testStorageGrape"));
    }

    @Test
    void get_unknownFruit_shouldReturnZero() {
        assertEquals(0, Storage.get("testStorageUnknown"));
    }

    @Test
    void get_nullFruit_shouldThrowException() {
        assertThrows(
                IllegalArgumentException.class,
                () -> Storage.get(null)
        );
    }

    @Test
    void get_blankFruit_shouldThrowException() {
        assertThrows(
                IllegalArgumentException.class,
                () -> Storage.get(" ")
        );
    }

    @Test
    void getStorage_shouldReturnCopyOfStorage() {
        Storage.put("testStorageCherry", 40);

        Map<String, Integer> storageCopy = Storage.getStorage();

        storageCopy.put("testStorageCherry", 100);
        storageCopy.put("testStorageNewFruit", 50);

        assertEquals(40, Storage.get("testStorageCherry"));
        assertEquals(0, Storage.get("testStorageNewFruit"));
    }

    @Test
    void getStorage_shouldReturnAllStoredFruits() {
        Storage.put("testStorageMango", 60);

        Map<String, Integer> storage = Storage.getStorage();

        assertTrue(storage.containsKey("testStorageMango"));
        assertEquals(60, storage.get("testStorageMango"));
    }
}
