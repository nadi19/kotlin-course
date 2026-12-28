package lessons.lesson30.homeworks


import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
/*
================================================================================
ЗАДАНИЕ (закомментировано)
================================================================================

Скопируй к себе класс и напиши по несколько unit тестов на каждый метод,
чтобы проверить его работоспособность. Найди с помощью тестов ошибки в коде
и исправь их. Должно получиться по меньшей мере 12 тестов.

class InventoryManager(private val capacity: Int) {

    private val items = mutableMapOf<String, Int>()

    /**
     * Метод возвращает количество инвентаря. Если наименования нет, возвращает 0
     */
    fun getItemCount(itemName: String): Int {
        return items.getValue(itemName)
    }

    /**
     * Добавляет инвентарь в хранилище к существующему.
     * @param itemName название инвентаря
     * @param quantity количество инвентаря
     * @throws IllegalStateException в случае, если допустимое количество может быть превышено
     */
    fun addItem(itemName: String, quantity: Int) {
        items[itemName] = quantity
    }

    /**
     * Удаляет инвентарь из хранилища
     * @param itemName название инвентаря
     * @param quantity количество инвентаря для удаления
     * @return true если удаление произошло и false если удаление невозможно, например нет наименования или нужного количества
     */
    fun removeItem(itemName: String, quantity: Int): Boolean {
        val currentQuantity = items[itemName]
        if (currentQuantity == null || quantity < currentQuantity) {
            return true
        }
        items[itemName] = quantity - currentQuantity
        return false
    }

    /**
     * Проверяет, что количество объектов в инвентаре с учётом добавляющихся не превысит допустимого количества
     * @param itemsForAdding количество объектов для добавления
     * @throws IllegalStateException в случае, если допустимое количество может быть превышено
     */
    private fun checkCapacity(itemsForAdding: Int) {
        check(capacity - items.values.sum() >= itemsForAdding) {
            "Количество инвентаря не должно превышать $capacity единиц"
        }
    }
}

================================================================================
НАЙДЕННЫЕ ОШИБКИ (закомментировано)
================================================================================

1. getItemCount: items.getValue(itemName) бросает NoSuchElementException для
   отсутствующего ключа, хотя по документации должен возвращать 0.
   Исправление: items[itemName] ?: 0

2. addItem: items[itemName] = quantity перезаписывает значение, а не добавляет
   к существующему. Также не вызывается checkCapacity, поэтому лимит не
   проверяется.
   Исправление: require(quantity > 0); checkCapacity(quantity);
               items[itemName] = (items[itemName] ?: 0) + quantity

3. removeItem: условие quantity < currentQuantity инвертировано (при попытке
   удалить меньше, чем есть, возвращает true без удаления). Вычитание
   перепутано: quantity - currentQuantity вместо currentQuantity - quantity.
   Не проверяется quantity <= 0.
   Исправление: if (quantity <= 0) return false
               val currentQuantity = items[itemName] ?: return false
               if (currentQuantity < quantity) return false
               val remaining = currentQuantity - quantity
               if (remaining == 0) items.remove(itemName)
               else items[itemName] = remaining
               return true

4. checkCapacity: приватный метод нигде не вызывался — «мёртвый код».
   Исправление: вызов в addItem.

================================================================================
ИСПРАВЛЕННЫЙ КЛАСС
================================================================================
*/



class InventoryManager(private val capacity: Int) {

    private val items = mutableMapOf<String, Int>()

    /**
     * Метод возвращает количество инвентаря. Если наименования нет, возвращает 0
     */
    fun getItemCount(itemName: String): Int {
        return items[itemName] ?: 0
    }

    /**
     * Добавляет инвентарь в хранилище к существующему.
     * @param itemName название инвентаря
     * @param quantity количество инвентаря
     * @throws IllegalStateException в случае, если допустимое количество может быть превышено
     */
    fun addItem(itemName: String, quantity: Int) {
        require(quantity > 0) { "Количество должно быть положительным" }
        checkCapacity(quantity)
        items[itemName] = (items[itemName] ?: 0) + quantity
    }

    /**
     * Удаляет инвентарь из хранилища
     * @param itemName название инвентаря
     * @param quantity количество инвентаря для удаления
     * @return true если удаление произошло и false если удаление невозможно, например нет наименования или нужного количества
     */
    fun removeItem(itemName: String, quantity: Int): Boolean {
        if (quantity <= 0) return false
        val currentQuantity = items[itemName] ?: return false
        if (currentQuantity < quantity) return false
        val remaining = currentQuantity - quantity
        if (remaining == 0) {
            items.remove(itemName)
        } else {
            items[itemName] = remaining
        }
        return true
    }

    /**
     * Проверяет, что количество объектов в инвентаре с учётом добавляющихся не превысит допустимого количества
     * @param itemsForAdding количество объектов для добавления
     * @throws IllegalStateException в случае, если допустимое количество может быть превышено
     */
    private fun checkCapacity(itemsForAdding: Int) {
        check(capacity - items.values.sum() >= itemsForAdding) {
            "Количество инвентаря не должно превышать $capacity единиц"
        }
    }
}

/*
================================================================================
ТЕСТЫ (14 тестов)
================================================================================
*/



class InventoryManagerTest {

    private lateinit var inventory: InventoryManager

    @BeforeEach
    fun setUp() {
        inventory = InventoryManager(capacity = 100)
    }

    // ---------- getItemCount ----------

    @Test
    fun `shouldReturnZeroWhenItemNotPresent`() {
        assertEquals(0, inventory.getItemCount("nonexistent"))
    }

    @Test
    fun `shouldReturnCountAfterAddingItem`() {
        inventory.addItem("apple", 5)
        assertEquals(5, inventory.getItemCount("apple"))
    }

    @Test
    fun `shouldReturnSumAfterAddingSameItemTwice`() {
        inventory.addItem("apple", 5)
        inventory.addItem("apple", 3)
        assertEquals(8, inventory.getItemCount("apple"))
    }

    // ---------- addItem ----------

    @Test
    fun `shouldAddNewItemToEmptyInventory`() {
        inventory.addItem("banana", 10)
        assertEquals(10, inventory.getItemCount("banana"))
    }

    @Test
    fun `shouldThrowWhenCapacityExceeded`() {
        inventory.addItem("apple", 60)
        assertThrows<IllegalStateException> {
            inventory.addItem("banana", 50)
        }
    }

    @Test
    fun `shouldAllowAddingUpToExactCapacity`() {
        inventory.addItem("apple", 100)
        assertEquals(100, inventory.getItemCount("apple"))
    }

    @Test
    fun `shouldThrowWhenQuantityIsNotPositive`() {
        assertThrows<IllegalArgumentException> {
            inventory.addItem("apple", 0)
        }
        assertThrows<IllegalArgumentException> {
            inventory.addItem("apple", -5)
        }
    }

    // ---------- removeItem ----------

    @Test
    fun `shouldReturnFalseWhenItemNotPresent`() {
        assertFalse(inventory.removeItem("nonexistent", 1))
    }

    @Test
    fun `shouldReturnFalseWhenRemovingMoreThanAvailable`() {
        inventory.addItem("apple", 5)
        assertFalse(inventory.removeItem("apple", 10))
        assertEquals(5, inventory.getItemCount("apple"))
    }

    @Test
    fun `shouldRemovePartialQuantityAndReturnTrue`() {
        inventory.addItem("apple", 10)
        assertTrue(inventory.removeItem("apple", 4))
        assertEquals(6, inventory.getItemCount("apple"))
    }

    @Test
    fun `shouldRemoveAllQuantityAndReturnTrue`() {
        inventory.addItem("apple", 10)
        assertTrue(inventory.removeItem("apple", 10))
        assertEquals(0, inventory.getItemCount("apple"))
    }

    @Test
    fun `shouldReturnFalseWhenQuantityIsNotPositive`() {
        inventory.addItem("apple", 10)
        assertFalse(inventory.removeItem("apple", 0))
        assertFalse(inventory.removeItem("apple", -3))
        assertEquals(10, inventory.getItemCount("apple"))
    }

    // ---------- Комбинированные сценарии ----------

    @Test
    fun `shouldFreeCapacityAfterRemoval`() {
        inventory.addItem("apple", 80)
        assertTrue(inventory.removeItem("apple", 50))
        // теперь занято 30, можно добавить 70
        inventory.addItem("banana", 70)
        assertEquals(70, inventory.getItemCount("banana"))
    }

    @Test
    fun `shouldMaintainIndependentCountsForDifferentItems`() {
        inventory.addItem("apple", 10)
        inventory.addItem("banana", 20)
        inventory.removeItem("apple", 10)
        assertEquals(0, inventory.getItemCount("apple"))
        assertEquals(20, inventory.getItemCount("banana"))
    }
}