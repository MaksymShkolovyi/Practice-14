package semester1.practice14;

import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Objects;
import java.util.Properties;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BinaryOperator;
import java.util.function.Predicate;

public class Practice14 {

    static long naiveFibCalls = 0;
    static long memoFibCalls = 0;

    public static void main(String[] args) {
        task1();  task2();  task3();  task4();  task5(); task6();  task7();  task8();  task9();  task10(); task11(); task12(); task13(); task14(); task15(); task16(); task17(); task18(); task19(); task20();
        task21(); task22(); task23(); task24(); task25(); task26(); task27(); task28(); task29(); task30(); task31(); task32(); task33(); task34(); task35(); task36(); task37(); task38(); task39(); task40();
    }

    static void task1() {
        System.out.println("Завдання 1");
        String[] cities = {"Київ", "Львів", "Одеса", "Дніпро", "Харків", "Вінниця"};
        int[] populations = {2950, 720, 1010, 980, 1420, 370};
        Map<String, Integer> hashMap = new HashMap<>();
        Map<String, Integer> linkedMap = new LinkedHashMap<>();
        Map<String, Integer> treeMap = new TreeMap<>();
        for (int i = 0; i < cities.length; i++) {
            hashMap.put(cities[i], populations[i]);
            linkedMap.put(cities[i], populations[i]);
            treeMap.put(cities[i], populations[i]);
        }
        System.out.println("HashMap:       " + hashMap);
        System.out.println("LinkedHashMap: " + linkedMap);
        System.out.println("TreeMap:       " + treeMap);
    }

    static void task2() {
        System.out.println("Завдання 2");
        LinkedHashMap<String, Double> items = new LinkedHashMap<>();
        items.put("Ноутбук", 32000.0);
        items.put("Миша", 450.0);
        items.put("Клавіатура", 1200.0);
        items.put("Монітор", 9500.0);
        items.put("Навушники", 2500.0);
        System.out.println("Назви товарів (keySet):");
        Iterator<String> keyIt = items.keySet().iterator();
        while (keyIt.hasNext()) {
            System.out.println("- " + keyIt.next());
        }
        double total = 0;
        Iterator<Double> valueIt = items.values().iterator();
        while (valueIt.hasNext()) {
            total += valueIt.next();
        }
        System.out.printf(Locale.US, "Сумарна вартість (values): %.2f грн%n", total);
        String expensiveName = "";
        double expensivePrice = -1;
        Iterator<Map.Entry<String, Double>> entryIt = items.entrySet().iterator();
        while (entryIt.hasNext()) {
            Map.Entry<String, Double> entry = entryIt.next();
            if (entry.getValue() > expensivePrice) {
                expensivePrice = entry.getValue();
                expensiveName = entry.getKey();
            }
        }
        System.out.println("Найдорожчий товар (entrySet): " + expensiveName + " - " + expensivePrice + " грн");
        Object asObject = items;
        System.out.println("map instanceof Map: " + (asObject instanceof Map));
        System.out.println("map instanceof Collection: " + (asObject instanceof Collection));
        Collection<Double> valuesView = items.values();
        System.out.println("Collection<Double> можна отримати лише через values(): " + valuesView.size() + " елементів");
    }

    static void task3() {
        System.out.println("Завдання 3");
        Map<String, String> accessMap = new LinkedHashMap<>(16, 0.75f, true);
        accessMap.put("home", "Головна");
        accessMap.put("catalog", "Каталог");
        accessMap.put("cart", "Кошик");
        accessMap.put("profile", "Профіль");
        System.out.println("Початковий порядок: " + accessMap.keySet());
        accessMap.get("home");
        accessMap.get("catalog");
        System.out.println("Після get(home) і get(catalog): " + accessMap.keySet());
        System.out.println("Найстаріший елемент: " + accessMap.keySet().iterator().next());
    }

    static void task4() {
        System.out.println("Завдання 4");
        LinkedHashMap<Integer, String> cache = new LinkedHashMap<>(16, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<Integer, String> eldest) {
                return size() > 3;
            }
        };
        cache.put(1, "Один");
        cache.put(2, "Два");
        cache.put(3, "Три");
        System.out.println("Кеш після додавання 1, 2, 3: " + cache);
        cache.get(1);
        System.out.println("Кеш після get(1): " + cache);
        cache.put(4, "Чотири");
        System.out.println("Кеш після додавання 4: " + cache);
        System.out.println("Ключ 2 витіснено: " + !cache.containsKey(2));
        System.out.println("Ключ 1 залишився: " + cache.containsKey(1));
    }

    static void task5() {
        System.out.println("Завдання 5");
        NavigableMap<Integer, String> timeline = new TreeMap<>();
        timeline.put(1996, "Java 1.0");
        timeline.put(2004, "Java 5 (Generics)");
        timeline.put(2014, "Java 8 (Lambdas)");
        timeline.put(2018, "Java 11 LTS");
        timeline.put(2021, "Java 17 LTS");
        timeline.put(2023, "Java 21 LTS");
        System.out.println("Перший ключ: " + timeline.firstKey() + " -> " + timeline.get(timeline.firstKey()));
        System.out.println("Останній ключ: " + timeline.lastKey() + " -> " + timeline.get(timeline.lastKey()));
        System.out.println("floorKey(2015): " + timeline.floorKey(2015));
        System.out.println("ceilingKey(2015): " + timeline.ceilingKey(2015));
        System.out.println("Зріз 2004..2021: " + timeline.subMap(2004, true, 2021, true));
    }

    static void task6() {
        System.out.println("Завдання 6");
        TreeMap<Integer, String> leaderboard = new TreeMap<>(Collections.reverseOrder());
        leaderboard.put(2450, "Олена");
        leaderboard.put(1800, "Іван");
        leaderboard.put(2000, "Марія");
        leaderboard.put(1500, "Тарас");
        leaderboard.put(900, "Софія");
        System.out.println("Таблиця лідерів:");
        Iterator<Map.Entry<Integer, String>> it = leaderboard.entrySet().iterator();
        int place = 1;
        while (it.hasNext()) {
            Map.Entry<Integer, String> entry = it.next();
            System.out.println(place + ". " + entry.getValue() + " - " + entry.getKey());
            place++;
        }
        NavigableMap<Integer, String> range = leaderboard.subMap(2000, true, 1500, true);
        System.out.println("Бали від 2000 до 1500: " + range);
        TreeMap<String, Integer> byLength = new TreeMap<>(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()));
        String[] words = {"tree", "map", "java", "set", "queue", "list", "hash"};
        for (int i = 0; i < words.length; i++) {
            byLength.put(words[i], words[i].length());
        }
        System.out.println("Сортування за довжиною, потім за алфавітом: " + byLength);
    }

    static void task7() {
        System.out.println("Завдання 7");
        HashMap<String, Integer> scores = new HashMap<>();
        scores.put("Анна", 85);
        scores.put("Богдан", 72);
        scores.put("Віра", 91);
        scores.put("Денис", 64);
        System.out.println("Бал Анни: " + scores.getOrDefault("Анна", 0));
        System.out.println("Бал Тараса: " + scores.getOrDefault("Тарас", 0));
        scores.putIfAbsent("Резерв", 50);
        scores.putIfAbsent("Анна", 10);
        System.out.println("Після putIfAbsent: " + scores);
        HashMap<String, ArrayList<Integer>> grades = new HashMap<>();
        grades.computeIfAbsent("Анна", k -> new ArrayList<>()).add(90);
        grades.computeIfAbsent("Анна", k -> new ArrayList<>()).add(95);
        grades.computeIfAbsent("Богдан", k -> new ArrayList<>()).add(70);
        System.out.println("Списки оцінок: " + grades);
        scores.replaceAll((k, v) -> Math.min(100, v + 5));
        System.out.println("Після бонусу +5: " + scores);
    }

    static void task8() {
        System.out.println("Завдання 8");
        NavigableMap<Double, String> tariffs = new TreeMap<>();
        tariffs.put(99.0, "Basic");
        tariffs.put(149.0, "Lite");
        tariffs.put(249.0, "Standard");
        tariffs.put(399.0, "Plus");
        tariffs.put(599.0, "Premium");
        tariffs.put(899.0, "Ultra");
        System.out.println("Бюджетні тарифи (< 300): " + tariffs.headMap(300.0, false));
        System.out.println("Преміум-тарифи (>= 399): " + tariffs.tailMap(399.0, true));
        NavigableMap<Double, String> reversed = tariffs.descendingMap();
        System.out.println("Зворотне представлення: " + reversed);
        reversed.put(49.0, "Mini");
        reversed.remove(899.0);
        System.out.println("Оригінал після змін у descendingMap: " + tariffs);
    }

    static void task9() {
        System.out.println("Завдання 9");
        EnumMap<OrderStatus, Integer> statusStats = new EnumMap<>(OrderStatus.class);
        OrderStatus[] all = OrderStatus.values();
        for (int i = 0; i < all.length; i++) {
            statusStats.put(all[i], 0);
        }
        OrderStatus[] orders = {
                OrderStatus.NEW, OrderStatus.SHIPPED, OrderStatus.NEW, OrderStatus.DELIVERED, OrderStatus.CANCELLED,
                OrderStatus.PROCESSING, OrderStatus.DELIVERED, OrderStatus.NEW, OrderStatus.SHIPPED, OrderStatus.DELIVERED
        };
        updateStatusStats(statusStats, orders);
        Iterator<Map.Entry<OrderStatus, Integer>> it = statusStats.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<OrderStatus, Integer> entry = it.next();
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }

    static void updateStatusStats(EnumMap<OrderStatus, Integer> stats, OrderStatus[] orders) {
        for (int i = 0; i < orders.length; i++) {
            stats.put(orders[i], stats.getOrDefault(orders[i], 0) + 1);
        }
    }

    static void task10() {
        System.out.println("Завдання 10");
        EnumMap<DayOfWeek, ArrayList<String>> schedule = new EnumMap<>(DayOfWeek.class);
        addLesson(schedule, DayOfWeek.WEDNESDAY, "Java");
        addLesson(schedule, DayOfWeek.MONDAY, "SQL");
        addLesson(schedule, DayOfWeek.FRIDAY, "Алгоритми");
        addLesson(schedule, DayOfWeek.MONDAY, "Математика");
        addLesson(schedule, DayOfWeek.WEDNESDAY, "Англійська");
        Iterator<Map.Entry<DayOfWeek, ArrayList<String>>> it = schedule.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<DayOfWeek, ArrayList<String>> entry = it.next();
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }

    static void addLesson(EnumMap<DayOfWeek, ArrayList<String>> schedule, DayOfWeek day, String subject) {
        schedule.computeIfAbsent(day, d -> new ArrayList<>()).add(subject);
    }

    static void task11() {
        System.out.println("Завдання 11");
        testNullSupport();
    }

    public static void testNullSupport() {
        System.out.printf("%-20s | %-12s | %-12s%n", "Реалізація", "null-ключ", "null-значення");
        System.out.println("---------------------+--------------+--------------");
        System.out.printf("%-20s | %-12s | %-12s%n", "HashMap",
                nullKeyResult(new HashMap<String, String>(), "v"),
                nullValueResult(new HashMap<String, String>(), "k"));
        System.out.printf("%-20s | %-12s | %-12s%n", "TreeMap",
                nullKeyResult(new TreeMap<String, String>(), "v"),
                nullValueResult(new TreeMap<String, String>(), "k"));
        System.out.printf("%-20s | %-12s | %-12s%n", "EnumMap",
                nullKeyResult(new EnumMap<OrderStatus, String>(OrderStatus.class), "v"),
                nullValueResult(new EnumMap<OrderStatus, String>(OrderStatus.class), OrderStatus.NEW));
        System.out.printf("%-20s | %-12s | %-12s%n", "ConcurrentHashMap",
                nullKeyResult(new ConcurrentHashMap<String, String>(), "v"),
                nullValueResult(new ConcurrentHashMap<String, String>(), "k"));
    }

    static <K, V> String nullKeyResult(Map<K, V> map, V value) {
        try {
            map.put(null, value);
            return "дозволено";
        } catch (NullPointerException e) {
            return "NPE";
        }
    }

    static <K, V> String nullValueResult(Map<K, V> map, K key) {
        try {
            map.put(key, null);
            return "дозволено";
        } catch (NullPointerException e) {
            return "NPE";
        }
    }

    static void task12() {
        System.out.println("Завдання 12");
        ConcurrentHashMap<String, Integer> wordFreq = new ConcurrentHashMap<>();
        String[] tags = {"java", "map", "generics", "java", "big-o", "map", "java"};
        System.out.println("putIfAbsent(kotlin, 1) -> " + wordFreq.putIfAbsent("kotlin", 1));
        System.out.println("putIfAbsent(kotlin, 99) -> " + wordFreq.putIfAbsent("kotlin", 99));
        System.out.println("Значення kotlin: " + wordFreq.get("kotlin"));
        for (int i = 0; i < tags.length; i++) {
            wordFreq.merge(tags[i], 1, Integer::sum);
        }
        System.out.println("Після merge: " + wordFreq);
        wordFreq.compute("java", (k, v) -> v == null ? 0 : v * 10);
        System.out.println("Після compute(java, v * 10): " + wordFreq.get("java"));
    }

    static void task13() {
        System.out.println("Завдання 13");
        Properties settings = new Properties();
        settings.setProperty("db.host", "localhost");
        settings.setProperty("db.port", "5432");
        settings.setProperty("app.mode", "dev");
        System.out.println("db.host = " + settings.getProperty("db.host", "unknown"));
        System.out.println("db.user = " + settings.getProperty("db.user", "anonymous"));
        String firstKey = new String("KEY");
        String secondKey = new String("KEY");
        HashMap<String, String> normalMap = new HashMap<>();
        IdentityHashMap<String, String> identityMap = new IdentityHashMap<>();
        normalMap.put(firstKey, "one");
        normalMap.put(secondKey, "two");
        identityMap.put(firstKey, "one");
        identityMap.put(secondKey, "two");
        System.out.println("Розмір HashMap: " + normalMap.size());
        System.out.println("Розмір IdentityHashMap: " + identityMap.size());
        WeakHashMap<String, String> weakMap = new WeakHashMap<>();
        String strongKey = new String("strong");
        weakMap.put(new String("temp"), "без сильного посилання");
        weakMap.put("literal", "рядок із String Pool");
        weakMap.put(strongKey, "є сильне посилання");
        System.out.println("WeakHashMap до GC: " + weakMap.size());
        System.gc();
        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            System.out.println("Очікування перервано");
        }
        System.out.println("WeakHashMap після GC: " + weakMap.size());
        System.out.println("Ключ strong живий: " + weakMap.containsKey(strongKey));
        System.out.println("Літерал literal живий: " + weakMap.containsKey("literal"));
    }

    static void task14() {
        System.out.println("Завдання 14");
        Hashtable<String, Integer> hashtable = new Hashtable<>();
        ConcurrentHashMap<String, Integer> concurrentMap = new ConcurrentHashMap<>();
        System.out.println("Hashtable: null-ключ -> " + nullKeyResult(hashtable, 1));
        System.out.println("Hashtable: null-значення -> " + nullValueResult(hashtable, "k"));
        System.out.println("ConcurrentHashMap: null-ключ -> " + nullKeyResult(concurrentMap, 1));
        System.out.println("ConcurrentHashMap: null-значення -> " + nullValueResult(concurrentMap, "k"));
        long hashtableNanos = benchmarkPutGet(new Hashtable<String, Integer>(), 100000);
        long concurrentNanos = benchmarkPutGet(new ConcurrentHashMap<String, Integer>(), 100000);
        System.out.printf(Locale.US, "Hashtable: %.3f мс%n", hashtableNanos / 1_000_000.0);
        System.out.printf(Locale.US, "ConcurrentHashMap: %.3f мс%n", concurrentNanos / 1_000_000.0);
    }

    static long benchmarkPutGet(Map<String, Integer> map, int count) {
        long checksum = 0;
        long start = System.nanoTime();
        for (int i = 0; i < count; i++) {
            map.put("key" + i, i);
        }
        for (int i = 0; i < count; i++) {
            checksum += map.get("key" + i);
        }
        long elapsed = System.nanoTime() - start;
        if (checksum < 0) {
            System.out.println("Контрольна сума: " + checksum);
        }
        return elapsed;
    }

    static void task15() {
        System.out.println("Завдання 15");
        ConcurrentHashMap<String, Integer> endpointHits = new ConcurrentHashMap<>();
        HitCounterThread[] threads = new HitCounterThread[4];
        for (int i = 0; i < threads.length; i++) {
            threads[i] = new HitCounterThread(endpointHits, 10000);
            threads[i].start();
        }
        for (int i = 0; i < threads.length; i++) {
            try {
                threads[i].join();
            } catch (InterruptedException e) {
                System.out.println("Потік " + i + " перервано");
            }
        }
        System.out.println("Фінальне значення /api/orders: " + endpointHits.get("/api/orders"));
        System.out.println("Очікувалось 40000, втрат немає: " + (endpointHits.get("/api/orders") == 40000));
    }

    static void task16() {
        System.out.println("Завдання 16");
        HashMap<MutableKey, String> map = new HashMap<>();
        MutableKey key = new MutableKey("A1");
        map.put(key, "дані користувача");
        System.out.println("До зміни ключа: " + map.get(key));
        key.setCode("B2");
        System.out.println("Після setCode(B2), get(key): " + map.get(key));
        System.out.println("get(new MutableKey(A1)): " + map.get(new MutableKey("A1")));
        System.out.println("get(new MutableKey(B2)): " + map.get(new MutableKey("B2")));
        System.out.println("Розмір мапи: " + map.size());
        HashMap<ProductKey, String> safeMap = new HashMap<>();
        safeMap.put(new ProductKey("A1"), "дані товару");
        System.out.println("record як ключ, get(new ProductKey(A1)): " + safeMap.get(new ProductKey("A1")));
    }

    static void task17() {
        System.out.println("Завдання 17");
        Repository<Integer, String> students = new Repository<>();
        students.save(101, "Олена Шевченко");
        students.save(102, "Іван Мельник");
        students.save(103, "Марія Коваль");
        students.save(null, "Без ідентифікатора");
        students.save(104, null);
        System.out.println("Студент 102: " + students.findById(102));
        System.out.println("Студент 999: " + students.findById(999));
        System.out.println("Видалено 103: " + students.deleteById(103));
        System.out.println("Видалено 103 ще раз: " + students.deleteById(103));
        Map<Integer, String> snapshot = students.findAllSnapshot();
        snapshot.clear();
        System.out.println("Після clear() копії у репозиторії: " + students.findAllSnapshot());
        Repository<String, Double> rates = new Repository<>();
        rates.save("USD", 41.2);
        rates.save("EUR", 44.8);
        rates.save("GBP", 52.1);
        System.out.println("Курс EUR: " + rates.findById("EUR"));
        System.out.println("Усі курси: " + rates.findAllSnapshot());
    }

    static void task18() {
        System.out.println("Завдання 18");
        Map<String, String> groupByStudent = new LinkedHashMap<>();
        groupByStudent.put("Анна", "ІПЗ-11");
        groupByStudent.put("Богдан", "ІПЗ-12");
        groupByStudent.put("Віра", "ІПЗ-11");
        groupByStudent.put("Денис", "ІПЗ-12");
        System.out.println("Вихідна мапа: " + groupByStudent);
        System.out.println("Інвертована мапа: " + invertMap(groupByStudent));
    }

    public static <K, V> Map<V, List<K>> invertMap(Map<K, V> source) {
        Map<V, List<K>> result = new LinkedHashMap<>();
        Iterator<Map.Entry<K, V>> it = source.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> entry = it.next();
            if (!result.containsKey(entry.getValue())) {
                result.put(entry.getValue(), new ArrayList<>());
            }
            result.get(entry.getValue()).add(entry.getKey());
        }
        return result;
    }

    static void task19() {
        System.out.println("Завдання 19");
        Map<String, Integer> byName = new HashMap<>();
        byName.put("Олена", 90);
        byName.put("Іван", 75);
        byName.put("Марія", 88);
        byName.put("Богдан", 60);
        System.out.println("sortByKey (String): " + sortByKey(byName));
        System.out.println("findMaxKey (String): " + findMaxKey(byName));
        Map<Integer, String> byYear = new HashMap<>();
        byYear.put(2021, "Java 17");
        byYear.put(2014, "Java 8");
        byYear.put(2023, "Java 21");
        byYear.put(2004, "Java 5");
        System.out.println("sortByKey (Integer): " + sortByKey(byYear));
        System.out.println("findMaxKey (Integer): " + findMaxKey(byYear));
    }

    public static <K extends Comparable<K>, V> TreeMap<K, V> sortByKey(Map<K, V> input) {
        return new TreeMap<>(input);
    }

    public static <K extends Comparable<K>, V> K findMaxKey(Map<K, V> map) {
        K max = null;
        Iterator<K> it = map.keySet().iterator();
        while (it.hasNext()) {
            K key = it.next();
            if (max == null || key.compareTo(max) > 0) {
                max = key;
            }
        }
        return max;
    }

    static void task20() {
        System.out.println("Завдання 20");
        Map<String, Integer> sales = new LinkedHashMap<>();
        sales.put("Ноутбуки", 12);
        sales.put("Миші", 85);
        sales.put("Монітори", 30);
        System.out.println("Продажі, сума: " + sumValues(sales) + " шт.");
        System.out.println("Найбільше продається: " + findKeyWithMaxValue(sales));
        Map<Integer, Double> transactions = new LinkedHashMap<>();
        transactions.put(1001, 1250.5);
        transactions.put(1002, 480.0);
        transactions.put(1003, 3200.75);
        System.out.println("Транзакції, сума: " + sumValues(transactions) + " грн");
        System.out.println("Найбільша транзакція: " + findKeyWithMaxValue(transactions));
        Map<String, Long> views = new LinkedHashMap<>();
        views.put("/home", 1500000L);
        views.put("/api", 9800000L);
        System.out.printf(Locale.US, "Перегляди, сума: %.0f%n", sumValues(views));
    }

    public static <K, V extends Number> double sumValues(Map<K, V> map) {
        double sum = 0;
        Iterator<V> it = map.values().iterator();
        while (it.hasNext()) {
            sum += it.next().doubleValue();
        }
        return sum;
    }

    public static <K, V extends Number> K findKeyWithMaxValue(Map<K, V> map) {
        K bestKey = null;
        double bestValue = -Double.MAX_VALUE;
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> entry = it.next();
            if (entry.getValue().doubleValue() > bestValue) {
                bestValue = entry.getValue().doubleValue();
                bestKey = entry.getKey();
            }
        }
        return bestKey;
    }

    static void task21() {
        System.out.println("Завдання 21");
        FrequencyCounter<String> wordCounter = new FrequencyCounter<>();
        String[] words = "map java map list java map set".split(" ");
        for (int i = 0; i < words.length; i++) {
            wordCounter.record(words[i]);
        }
        System.out.println("Кількість слова map: " + wordCounter.getCount("map"));
        System.out.println("Кількість слова rust: " + wordCounter.getCount("rust"));
        System.out.println("Найчастіше слово: " + wordCounter.getMostFrequent());
        System.out.println("Відсортовані частоти слів: " + FrequencyCounter.toSortedMap(wordCounter));
        FrequencyCounter<Character> charCounter = new FrequencyCounter<>();
        String sentence = "hello world";
        for (int i = 0; i < sentence.length(); i++) {
            if (sentence.charAt(i) != ' ') {
                charCounter.record(sentence.charAt(i));
            }
        }
        System.out.println("Найчастіший символ: " + charCounter.getMostFrequent());
        System.out.println("Відсортовані частоти символів: " + FrequencyCounter.toSortedMap(charCounter));
    }

    static void task22() {
        System.out.println("Завдання 22");
        Map<String, Integer> stock = new LinkedHashMap<>();
        stock.put("Яблука", 15);
        stock.put("Груші", 8);
        Map<Integer, Double> prices = new LinkedHashMap<>();
        prices.put(1, 19.99);
        prices.put(2, 5.5);
        EnumMap<DayOfWeek, Long> visits = new EnumMap<>(DayOfWeek.class);
        visits.put(DayOfWeek.MONDAY, 120L);
        visits.put(DayOfWeek.FRIDAY, 340L);
        printNumericMap(stock);
        printNumericMap(prices);
        printNumericMap(visits);
        Map<Object, Number> target = new HashMap<>();
        copyEntries(stock, target);
        System.out.println("Map<String, Integer> скопійовано у Map<Object, Number>: " + target);
    }

    public static void printNumericMap(Map<?, ? extends Number> map) {
        Iterator<? extends Map.Entry<?, ? extends Number>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<?, ? extends Number> entry = it.next();
            System.out.println(entry.getKey() + " -> " + entry.getValue().doubleValue());
        }
    }

    public static <K, V> void copyEntries(Map<? extends K, ? extends V> source, Map<? super K, ? super V> target) {
        Iterator<? extends Map.Entry<? extends K, ? extends V>> it = source.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<? extends K, ? extends V> entry = it.next();
            target.put(entry.getKey(), entry.getValue());
        }
    }

    static void task23() {
        System.out.println("Завдання 23");
        Map<String, Integer> firstStock = new LinkedHashMap<>();
        firstStock.put("Яблука", 50);
        firstStock.put("Груші", 30);
        Map<String, Integer> secondStock = new LinkedHashMap<>();
        secondStock.put("Груші", 15);
        secondStock.put("Ківі", 25);
        System.out.println("Злиття кількостей (сума): " + mergeMaps(firstStock, secondStock, Integer::sum));
        Map<String, String> firstTags = new LinkedHashMap<>();
        firstTags.put("Java", "мова");
        firstTags.put("Map", "словник");
        Map<String, String> secondTags = new LinkedHashMap<>();
        secondTags.put("Map", "ключ-значення");
        secondTags.put("Set", "множина");
        System.out.println("Злиття описів: " + mergeMaps(firstTags, secondTags, (a, b) -> a + ", " + b));
        System.out.println("Вихідні мапи не змінились: " + firstStock + " " + firstTags);
    }

    public static <K, V> Map<K, V> mergeMaps(Map<K, V> first, Map<K, V> second, BinaryOperator<V> resolver) {
        Map<K, V> result = new LinkedHashMap<>(first);
        Iterator<Map.Entry<K, V>> it = second.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> entry = it.next();
            result.merge(entry.getKey(), entry.getValue(), resolver);
        }
        return result;
    }

    static void task24() {
        System.out.println("Завдання 24");
        Map<String, Double> prices = new LinkedHashMap<>();
        prices.put("Ноутбук", 32000.0);
        prices.put("Миша", 450.0);
        prices.put("Монітор", 9500.0);
        prices.put("Кабель", 120.0);
        Map<String, Double> expensive = filterMap(prices, e -> e.getValue() > 500.0);
        System.out.println("Товари дорожчі за 500 грн: " + expensive);
        System.out.println("Вихідна мапа не змінилась: " + prices);
        Map<Integer, String> names = new LinkedHashMap<>();
        names.put(1, "один");
        names.put(2, "два");
        names.put(3, "три");
        names.put(4, "чотири");
        Map<Integer, String> evenKeys = filterMap(names, e -> e.getKey() % 2 == 0);
        System.out.println("Парні ключі: " + evenKeys);
        System.out.println("Вихідна мапа не змінилась: " + names);
    }

    public static <K, V> Map<K, V> filterMap(Map<K, V> source, Predicate<Map.Entry<K, V>> condition) {
        Map<K, V> result = new LinkedHashMap<>();
        Iterator<Map.Entry<K, V>> it = source.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> entry = it.next();
            if (condition.test(entry)) {
                result.put(entry.getKey(), entry.getValue());
            }
        }
        return result;
    }

    static void task25() {
        System.out.println("Завдання 25");
        int size = 5000;
        int[] nums = new int[size];
        for (int i = 0; i < size; i++) {
            nums[i] = i;
        }
        int target = nums[size - 2] + nums[size - 1];
        int[] naive = twoSumNaive(nums, target);
        int[] fast = twoSumFast(nums, target);
        System.out.println("Масив: " + size + " елементів, шукана сума: " + target);
        System.out.println("twoSumNaive: індекси " + naive[0] + " і " + naive[1] + ", операцій: " + naive[2]);
        System.out.println("twoSumFast:  індекси " + fast[0] + " і " + fast[1] + ", операцій: " + fast[2]);
        System.out.printf(Locale.US, "Різниця в кількості операцій: у %.0f разів%n", (double) naive[2] / fast[2]);
    }

    public static int[] twoSumNaive(int[] nums, int target) {
        int operations = 0;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                operations++;
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j, operations};
                }
            }
        }
        return new int[]{-1, -1, operations};
    }

    public static int[] twoSumFast(int[] nums, int target) {
        HashMap<Integer, Integer> seen = new HashMap<>();
        int operations = 0;
        for (int i = 0; i < nums.length; i++) {
            operations++;
            int need = target - nums[i];
            if (seen.containsKey(need)) {
                return new int[]{seen.get(need), i, operations};
            }
            seen.put(nums[i], i);
        }
        return new int[]{-1, -1, operations};
    }

    static void task26() {
        System.out.println("Завдання 26");
        int size = 50000;
        int queriesPerGroup = 5000;
        ArrayList<Integer> list = new ArrayList<>();
        HashMap<Integer, Boolean> map = new HashMap<>();
        for (int i = 0; i < size; i++) {
            list.add(i);
            map.put(i, true);
        }
        int foundInList = 0;
        long listStart = System.nanoTime();
        for (int q = 0; q < queriesPerGroup; q++) {
            if (list.contains(25000 + q)) {
                foundInList++;
            }
            if (list.contains(size + q)) {
                foundInList++;
            }
        }
        long listNanos = System.nanoTime() - listStart;
        int foundInMap = 0;
        long mapStart = System.nanoTime();
        for (int q = 0; q < queriesPerGroup; q++) {
            if (map.containsKey(25000 + q)) {
                foundInMap++;
            }
            if (map.containsKey(size + q)) {
                foundInMap++;
            }
        }
        long mapNanos = System.nanoTime() - mapStart;
        System.out.println("Пошуків: " + (queriesPerGroup * 2) + ", знайдено в ArrayList: " + foundInList + ", у HashMap: " + foundInMap);
        System.out.printf(Locale.US, "ArrayList.contains(): %.3f мс%n", listNanos / 1_000_000.0);
        System.out.printf(Locale.US, "HashMap.containsKey(): %.3f мс%n", mapNanos / 1_000_000.0);
        System.out.printf(Locale.US, "Прискорення: у %.1f раза (O(m * n) проти O(m))%n", (double) listNanos / Math.max(mapNanos, 1));
    }

    static void task27() {
        System.out.println("Завдання 27");
        int size = 20000;
        int[] idsA = new int[size];
        int[] idsB = new int[size];
        for (int i = 0; i < size; i++) {
            idsA[i] = i * 2;
            idsB[i] = i * 3;
        }
        int naiveMatches = 0;
        long naiveStart = System.nanoTime();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (idsA[i] == idsB[j]) {
                    naiveMatches++;
                }
            }
        }
        long naiveNanos = System.nanoTime() - naiveStart;
        int fastMatches = 0;
        long fastStart = System.nanoTime();
        HashSet<Integer> setA = new HashSet<>();
        for (int i = 0; i < size; i++) {
            setA.add(idsA[i]);
        }
        for (int j = 0; j < size; j++) {
            if (setA.contains(idsB[j])) {
                fastMatches++;
            }
        }
        long fastNanos = System.nanoTime() - fastStart;
        System.out.println("Спільних ID (вкладений цикл): " + naiveMatches);
        System.out.println("Спільних ID (HashSet): " + fastMatches);
        System.out.println("Результати збігаються: " + (naiveMatches == fastMatches));
        System.out.printf(Locale.US, "Вкладений цикл O(n * m): %.3f мс%n", naiveNanos / 1_000_000.0);
        System.out.printf(Locale.US, "HashSet O(n + m): %.3f мс%n", fastNanos / 1_000_000.0);
        System.out.printf(Locale.US, "Прискорення: у %.0f разів%n", (double) naiveNanos / Math.max(fastNanos, 1));
    }

    static void task28() {
        System.out.println("Завдання 28");
        int count = 100000;
        HashMap<Integer, Integer> hashMap = new HashMap<>();
        TreeMap<Integer, Integer> treeMap = new TreeMap<>();
        long hashPutStart = System.nanoTime();
        for (int i = 0; i < count; i++) {
            hashMap.put(i, i * 2);
        }
        long hashPutNanos = System.nanoTime() - hashPutStart;
        long treePutStart = System.nanoTime();
        for (int i = 0; i < count; i++) {
            treeMap.put(i, i * 2);
        }
        long treePutNanos = System.nanoTime() - treePutStart;
        long hashChecksum = 0;
        long hashGetStart = System.nanoTime();
        for (int i = 0; i < count; i++) {
            hashChecksum += hashMap.get(i);
        }
        long hashGetNanos = System.nanoTime() - hashGetStart;
        long treeChecksum = 0;
        long treeGetStart = System.nanoTime();
        for (int i = 0; i < count; i++) {
            treeChecksum += treeMap.get(i);
        }
        long treeGetNanos = System.nanoTime() - treeGetStart;
        System.out.println("Контрольні суми однакові: " + (hashChecksum == treeChecksum));
        System.out.printf(Locale.US, "HashMap put: %.3f мс, get: %.3f мс%n", hashPutNanos / 1_000_000.0, hashGetNanos / 1_000_000.0);
        System.out.printf(Locale.US, "TreeMap put: %.3f мс, get: %.3f мс%n", treePutNanos / 1_000_000.0, treeGetNanos / 1_000_000.0);
        long rangeStart = System.nanoTime();
        int treeRangeSize = treeMap.subMap(40000, true, 40100, true).size();
        long treeRangeNanos = System.nanoTime() - rangeStart;
        int hashRangeSize = 0;
        rangeStart = System.nanoTime();
        Iterator<Integer> keyIt = hashMap.keySet().iterator();
        while (keyIt.hasNext()) {
            int key = keyIt.next();
            if (key >= 40000 && key <= 40100) {
                hashRangeSize++;
            }
        }
        long hashRangeNanos = System.nanoTime() - rangeStart;
        System.out.printf(Locale.US, "Діапазон 40000..40100: TreeMap %d ключів за %.3f мс, HashMap %d ключів за %.3f мс%n",
                treeRangeSize, treeRangeNanos / 1_000_000.0, hashRangeSize, hashRangeNanos / 1_000_000.0);
    }

    static void task29() {
        System.out.println("Завдання 29");
        String[][] pairs = {{"listen", "silent"}, {"літо", "тіло"}, {"hello", "world"}, {"abc", "abcc"}};
        for (int i = 0; i < pairs.length; i++) {
            System.out.println(pairs[i][0] + " і " + pairs[i][1] + " анаграми: " + areAnagrams(pairs[i][0], pairs[i][1]));
        }
    }

    public static boolean areAnagrams(String a, String b) {
        if (a.length() != b.length()) {
            return false;
        }
        HashMap<Character, Integer> counters = new HashMap<>();
        for (int i = 0; i < a.length(); i++) {
            char c = a.charAt(i);
            counters.put(c, counters.getOrDefault(c, 0) + 1);
        }
        for (int i = 0; i < b.length(); i++) {
            char c = b.charAt(i);
            counters.put(c, counters.getOrDefault(c, 0) - 1);
        }
        Iterator<Integer> it = counters.values().iterator();
        while (it.hasNext()) {
            if (it.next() != 0) {
                return false;
            }
        }
        return true;
    }

    static void task30() {
        System.out.println("Завдання 30");
        int n = 35;
        naiveFibCalls = 0;
        long naiveStart = System.nanoTime();
        long naiveResult = fibNaive(n);
        long naiveNanos = System.nanoTime() - naiveStart;
        memoFibCalls = 0;
        long memoStart = System.nanoTime();
        long memoResult = fibMemo(n, new HashMap<Integer, Long>());
        long memoNanos = System.nanoTime() - memoStart;
        System.out.println("fibNaive(" + n + ") = " + naiveResult + ", викликів: " + naiveFibCalls);
        System.out.printf(Locale.US, "Час наївного методу: %.3f мс%n", naiveNanos / 1_000_000.0);
        System.out.println("fibMemo(" + n + ") = " + memoResult + ", викликів: " + memoFibCalls);
        System.out.printf(Locale.US, "Час мемоїзації: %.3f мс%n", memoNanos / 1_000_000.0);
        System.out.println("Результати збігаються: " + (naiveResult == memoResult));
    }

    static long fibNaive(int n) {
        naiveFibCalls++;
        if (n <= 1) {
            return n;
        }
        return fibNaive(n - 1) + fibNaive(n - 2);
    }

    static long fibMemo(int n, Map<Integer, Long> cache) {
        memoFibCalls++;
        if (n <= 1) {
            return n;
        }
        if (cache.containsKey(n)) {
            return cache.get(n);
        }
        long result = fibMemo(n - 1, cache) + fibMemo(n - 2, cache);
        cache.put(n, result);
        return result;
    }

    static void task31() {
        System.out.println("Завдання 31");
        String[] tests = {"abacabad", "swiss", "aabb", "a"};
        for (int i = 0; i < tests.length; i++) {
            System.out.println("\"" + tests[i] + "\" -> " + findFirstUniqueChar(tests[i]));
        }
    }

    public static Character findFirstUniqueChar(String text) {
        LinkedHashMap<Character, Integer> counts = new LinkedHashMap<>();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            counts.put(c, counts.getOrDefault(c, 0) + 1);
        }
        Iterator<Map.Entry<Character, Integer>> it = counts.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Character, Integer> entry = it.next();
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }
        return null;
    }

    static void task32() {
        System.out.println("Завдання 32");
        HashMap<Integer, String> map = new HashMap<>();
        for (int i = 0; i < 50000; i++) {
            map.put(i, "VAL-" + i);
        }
        int foundByKey = 0;
        long keyStart = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            if (map.containsKey(49000 + i)) {
                foundByKey++;
            }
        }
        long keyNanos = System.nanoTime() - keyStart;
        int foundByValue = 0;
        long valueStart = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            if (map.containsValue("VAL-" + (49000 + i))) {
                foundByValue++;
            }
        }
        long valueNanos = System.nanoTime() - valueStart;
        System.out.println("Знайдено через containsKey: " + foundByKey + ", через containsValue: " + foundByValue);
        System.out.printf(Locale.US, "1000 викликів containsKey (O(1)): %.3f мс%n", keyNanos / 1_000_000.0);
        System.out.printf(Locale.US, "1000 викликів containsValue (O(n)): %.3f мс%n", valueNanos / 1_000_000.0);
        System.out.printf(Locale.US, "containsValue повільніший у %.0f разів%n", (double) valueNanos / Math.max(keyNanos, 1));
        int[] sorted = new int[1000000];
        for (int i = 0; i < sorted.length; i++) {
            sorted[i] = i * 2;
        }
        int target = sorted[sorted.length - 1];
        int linearIterations = 0;
        int linearIndex = -1;
        for (int i = 0; i < sorted.length; i++) {
            linearIterations++;
            if (sorted[i] == target) {
                linearIndex = i;
                break;
            }
        }
        int binaryIterations = 0;
        int low = 0;
        int high = sorted.length - 1;
        int binaryIndex = -1;
        while (low <= high) {
            binaryIterations++;
            int mid = (low + high) / 2;
            if (sorted[mid] == target) {
                binaryIndex = mid;
                break;
            } else if (sorted[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        System.out.println("Лінійний пошук: індекс " + linearIndex + ", ітерацій: " + linearIterations);
        System.out.println("Власний бінарний пошук: індекс " + binaryIndex + ", ітерацій: " + binaryIterations);
        System.out.println("Arrays.binarySearch: індекс " + Arrays.binarySearch(sorted, target));
    }

    static void task33() {
        System.out.println("Завдання 33");
        LinkedHashMap<Integer, String> documents = new LinkedHashMap<>();
        documents.put(1, "Java is a programming language");
        documents.put(2, "Maps store key value pairs in Java");
        documents.put(3, "HashMap is a fast map");
        documents.put(4, "Python is also a programming language");
        HashMap<String, Set<Integer>> index = buildInvertedIndex(documents);
        String[] queries = {"java", "is", "programming", "map", "rust"};
        for (int i = 0; i < queries.length; i++) {
            System.out.println("Слово \"" + queries[i] + "\" зустрічається в документах: " + searchWord(index, queries[i]));
        }
        System.out.println("Розмір індексу: " + index.size() + " слів");
    }

    static HashMap<String, Set<Integer>> buildInvertedIndex(Map<Integer, String> documents) {
        HashMap<String, Set<Integer>> index = new HashMap<>();
        Iterator<Map.Entry<Integer, String>> it = documents.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, String> entry = it.next();
            String[] words = entry.getValue().toLowerCase().split(" ");
            for (int i = 0; i < words.length; i++) {
                if (!index.containsKey(words[i])) {
                    index.put(words[i], new TreeSet<>());
                }
                index.get(words[i]).add(entry.getKey());
            }
        }
        return index;
    }

    static Set<Integer> searchWord(HashMap<String, Set<Integer>> index, String word) {
        return index.getOrDefault(word.toLowerCase(), new TreeSet<>());
    }

    static void task34() {
        System.out.println("Завдання 34");
        SimpleLruCache<Integer, String> cache = new SimpleLruCache<>(3);
        int[] requests = {1, 2, 1, 3, 1, 2};
        for (int i = 0; i < requests.length; i++) {
            String value = cache.fetch(requests[i]);
            if (value == null) {
                cache.put(requests[i], "дані-" + requests[i]);
                System.out.println("Запит " + requests[i] + ": промах, кеш " + cache);
            } else {
                System.out.println("Запит " + requests[i] + ": влучання (" + value + "), кеш " + cache);
            }
        }
        System.out.println("Влучань: " + cache.getHits() + ", промахів: " + cache.getMisses());
        System.out.printf(Locale.US, "Cache Hit Rate: %.1f%%%n", cache.getHitRate());
    }

    static void task35() {
        System.out.println("Завдання 35");
        EnumMap<Department, TreeMap<String, Double>> staff = new EnumMap<>(Department.class);
        Department[] departments = Department.values();
        for (int i = 0; i < departments.length; i++) {
            staff.put(departments[i], new TreeMap<>());
        }
        addEmployee(staff, Department.ENGINEERING, "Коваль", 85000.0);
        addEmployee(staff, Department.MARKETING, "Петренко", 58000.0);
        addEmployee(staff, Department.ENGINEERING, "Бойко", 92000.0);
        addEmployee(staff, Department.DESIGN, "Мельник", 64000.0);
        addEmployee(staff, Department.ENGINEERING, "Андрієнко", 78000.0);
        addEmployee(staff, Department.MARKETING, "Іваненко", 61000.0);
        addEmployee(staff, Department.DESIGN, "Шевчук", 70000.0);
        addEmployee(staff, Department.MARKETING, "Гнатюк", 55000.0);
        double companyBudget = 0;
        Iterator<Map.Entry<Department, TreeMap<String, Double>>> it = staff.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Department, TreeMap<String, Double>> entry = it.next();
            double payroll = 0;
            System.out.println(entry.getKey() + ":");
            Iterator<Map.Entry<String, Double>> employeeIt = entry.getValue().entrySet().iterator();
            while (employeeIt.hasNext()) {
                Map.Entry<String, Double> employee = employeeIt.next();
                System.out.printf(Locale.US, "  %s - %.2f грн%n", employee.getKey(), employee.getValue());
                payroll += employee.getValue();
            }
            System.out.printf(Locale.US, "  Фонд оплати праці: %.2f грн%n", payroll);
            companyBudget += payroll;
        }
        System.out.printf(Locale.US, "Загальний бюджет компанії: %.2f грн%n", companyBudget);
    }

    static void addEmployee(EnumMap<Department, TreeMap<String, Double>> staff, Department department, String surname, double salary) {
        staff.get(department).put(surname, salary);
    }

    static void task36() {
        System.out.println("Завдання 36");
        LinkedHashMap<String, Integer> activeSessions = new LinkedHashMap<>();
        activeSessions.put("tok-1", 45);
        activeSessions.put("tok-2", 10);
        activeSessions.put("tok-3", 5);
        activeSessions.put("tok-4", 90);
        activeSessions.put("tok-5", 25);
        activeSessions.put("tok-6", 31);
        System.out.println("Сесії: " + activeSessions);
        LinkedHashMap<String, Integer> copy = new LinkedHashMap<>(activeSessions);
        try {
            for (String k : copy.keySet()) {
                if (copy.get(k) > 30) {
                    copy.remove(k);
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("Спіймано ConcurrentModificationException: remove(k) всередині for-each ламає обхід");
        }
        Iterator<Map.Entry<String, Integer>> it = activeSessions.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Integer> entry = it.next();
            if (entry.getValue() > 30) {
                System.out.println("Видалено прострочену сесію: " + entry.getKey());
                it.remove();
            }
        }
        System.out.println("Сесії після очищення: " + activeSessions);
    }

    static void task37() {
        System.out.println("Завдання 37");
        HashMap<String, Double> productPrices = new HashMap<>();
        TreeMap<Double, List<String>> priceIndex = new TreeMap<>();
        addProduct(productPrices, priceIndex, "SKU-1", 299.0);
        addProduct(productPrices, priceIndex, "SKU-2", 750.0);
        addProduct(productPrices, priceIndex, "SKU-3", 1200.0);
        addProduct(productPrices, priceIndex, "SKU-4", 750.0);
        addProduct(productPrices, priceIndex, "SKU-5", 2300.0);
        addProduct(productPrices, priceIndex, "SKU-6", 500.0);
        System.out.println("Ціна SKU-3: " + productPrices.get("SKU-3"));
        System.out.println("Ціна SKU-9: " + productPrices.get("SKU-9"));
        System.out.println("Індекс цін: " + priceIndex);
        NavigableMap<Double, List<String>> range = priceIndex.subMap(500.0, true, 1500.0, true);
        ArrayList<String> inRange = new ArrayList<>();
        Iterator<List<String>> it = range.values().iterator();
        while (it.hasNext()) {
            inRange.addAll(it.next());
        }
        System.out.println("Товари в діапазоні 500..1500 грн: " + inRange);
    }

    static void addProduct(HashMap<String, Double> prices, TreeMap<Double, List<String>> index, String sku, double price) {
        if (prices.containsKey(sku)) {
            double oldPrice = prices.get(sku);
            index.get(oldPrice).remove(sku);
            if (index.get(oldPrice).isEmpty()) {
                index.remove(oldPrice);
            }
        }
        prices.put(sku, price);
        if (!index.containsKey(price)) {
            index.put(price, new ArrayList<>());
        }
        index.get(price).add(sku);
    }

    static void task38() {
        System.out.println("Завдання 38");
        List<String> words = List.of("eat", "tea", "tan", "ate", "nat", "bat", "tab");
        Map<String, List<String>> groups = groupAnagrams(words);
        Iterator<Map.Entry<String, List<String>>> it = groups.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, List<String>> entry = it.next();
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
        System.out.println("Груп анаграм: " + groups.size());
        System.out.println("Складність: O(n * k log k), де n = " + words.size() + ", k = 3");
    }

    public static Map<String, List<String>> groupAnagrams(List<String> words) {
        HashMap<String, List<String>> groups = new HashMap<>();
        for (int i = 0; i < words.size(); i++) {
            char[] chars = words.get(i).toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            groups.computeIfAbsent(key, k -> new ArrayList<>()).add(words.get(i));
        }
        return groups;
    }

    static void task39() {
        System.out.println("Завдання 39");
        ConfigHub hub = new ConfigHub();
        hub.setConfig(Environment.DEV, "db.host", "localhost");
        hub.setConfig(Environment.DEV, "debug", "true");
        hub.setConfig(Environment.STAGE, "db.host", "stage.db.internal");
        hub.setConfig(Environment.PROD, "db.host", "prod.db.internal");
        hub.setConfig(Environment.PROD, "debug", "false");
        hub.setConfig(null, "key", "value");
        hub.setConfig(Environment.DEV, null, "value");
        hub.setConfig(Environment.DEV, "key", null);
        Environment[] environments = Environment.values();
        for (int i = 0; i < environments.length; i++) {
            System.out.println(environments[i] + ": db.host = " + hub.getConfig(environments[i], "db.host", "не задано")
                    + ", debug = " + hub.getConfig(environments[i], "debug", "не задано"));
        }
        Properties devProps = hub.exportAsProperties(Environment.DEV);
        devProps.setProperty("db.host", "hacked");
        System.out.println("DEV у хабі після зміни копії: " + hub.getConfig(Environment.DEV, "db.host", "не задано"));
        hub.setConfig(Environment.DEV, "db.host", "dev-server");
        System.out.println("PROD після зміни DEV: " + hub.getConfig(Environment.PROD, "db.host", "не задано"));
        System.out.println("Ізоляція DEV і PROD збережена: "
                + !hub.getConfig(Environment.DEV, "db.host", "").equals(hub.getConfig(Environment.PROD, "db.host", "")));
    }

    static void task40() {
        System.out.println("Завдання 40");
        System.out.println("Усі класи практичної №14 компілюються та виводять результат.");
        System.out.println("Далі виконайте у терміналі в корені проєкту:");
        System.out.println("mvn clean test-compile");
        System.out.println("git status");
        System.out.println("git add src/main/java/semester1/practice14/");
        System.out.println("git commit -m \"feat(practice14): complete 40 tasks on Map hierarchy, Generics and Big-O complexity\"");
        System.out.println("git push origin main");
    }
}

class ConfigHub {
    private final EnumMap<Environment, ConcurrentHashMap<String, String>> configs = new EnumMap<>(Environment.class);

    public ConfigHub() {
        Environment[] environments = Environment.values();
        for (int i = 0; i < environments.length; i++) {
            this.configs.put(environments[i], new ConcurrentHashMap<>());
        }
    }

    public void setConfig(Environment env, String key, String value) {
        if (env == null || key == null || key.isBlank() || value == null) {
            return;
        }
        this.configs.get(env).put(key, value);
    }

    public String getConfig(Environment env, String key, String fallback) {
        if (env == null || key == null) {
            return fallback;
        }
        return this.configs.get(env).getOrDefault(key, fallback);
    }

    public Properties exportAsProperties(Environment env) {
        Properties result = new Properties();
        if (env == null) {
            return result;
        }
        Iterator<Map.Entry<String, String>> it = this.configs.get(env).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, String> entry = it.next();
            result.setProperty(entry.getKey(), entry.getValue());
        }
        return result;
    }
}

enum Department {
    ENGINEERING, DESIGN, MARKETING
}

enum Environment {
    DEV, STAGE, PROD
}

class FrequencyCounter<T> {
    private final Map<T, Integer> counts = new HashMap<>();

    public void record(T item) {
        this.counts.merge(item, 1, Integer::sum);
    }

    public int getCount(T item) {
        return this.counts.getOrDefault(item, 0);
    }

    public T getMostFrequent() {
        T best = null;
        int bestCount = 0;
        Iterator<Map.Entry<T, Integer>> it = this.counts.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<T, Integer> entry = it.next();
            if (entry.getValue() > bestCount) {
                bestCount = entry.getValue();
                best = entry.getKey();
            }
        }
        return best;
    }

    public static <E extends Comparable<E>> TreeMap<E, Integer> toSortedMap(FrequencyCounter<E> counter) {
        return new TreeMap<>(counter.counts);
    }
}

class HitCounterThread extends Thread {
    private final ConcurrentHashMap<String, Integer> hits;
    private final int times;

    public HitCounterThread(ConcurrentHashMap<String, Integer> hits, int times) {
        this.hits = hits;
        this.times = Math.max(0, times);
    }

    @Override
    public void run() {
        for (int i = 0; i < this.times; i++) {
            this.hits.merge("/api/orders", 1, Integer::sum);
        }
    }
}

class MutableKey {
    private String code;

    public MutableKey(String code) {
        this.code = code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MutableKey other)) {
            return false;
        }
        return Objects.equals(this.code, other.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code);
    }
}

enum OrderStatus {
    NEW, PROCESSING, SHIPPED, DELIVERED, CANCELLED
}

record ProductKey(String code) {
}

class Repository<K, V> {
    private final Map<K, V> storage = new LinkedHashMap<>();

    public void save(K id, V entity) {
        if (id != null && entity != null) {
            this.storage.put(id, entity);
        }
    }

    public V findById(K id) {
        return this.storage.get(id);
    }

    public boolean deleteById(K id) {
        return this.storage.remove(id) != null;
    }

    public Map<K, V> findAllSnapshot() {
        return new LinkedHashMap<>(this.storage);
    }
}

class SimpleLruCache<K, V> extends LinkedHashMap<K, V> {
    private final int maxCapacity;
    private int hits;
    private int misses;

    public SimpleLruCache(int maxCapacity) {
        super(16, 0.75f, true);
        this.maxCapacity = Math.max(1, maxCapacity);
        this.hits = 0;
        this.misses = 0;
    }

    public V fetch(K key) {
        if (this.containsKey(key)) {
            this.hits++;
        } else {
            this.misses++;
        }
        return this.get(key);
    }

    public int getHits() {
        return hits;
    }

    public int getMisses() {
        return misses;
    }

    public double getHitRate() {
        int total = this.hits + this.misses;
        if (total == 0) {
            return 0.0;
        }
        return this.hits * 100.0 / total;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return size() > this.maxCapacity;
    }
}
